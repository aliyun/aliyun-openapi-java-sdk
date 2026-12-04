# Java V1 SDK 签名 V4

Java V1 SDK Core 支持通过现有客户端、请求的签名版本入口显式启用 V4。默认签名版本不变；原有 V1、V3 和自定义 signer 调用不受影响。

本次 V4 支持 `ACS4-HMAC-SHA256`，启用 V4 后无需额外指定算法。原有 V3 的 HMAC-SM3 能力保持不变。使用 AccessKey 或 STS 凭据时，签名密钥按日期、地域、产品码和 `aliyun_v4_request` 逐级派生，不缓存请求的派生密钥。V4 不支持 RSA 密钥对；Bearer、ID Token 和匿名凭据仍采用各自的认证方式。

## 客户端配置

```java
import com.aliyuncs.DefaultAcsClient;
import com.aliyuncs.auth.SignatureVersion;
import com.aliyuncs.auth.signers.SignatureAlgorithm;
import com.aliyuncs.profile.DefaultProfile;

DefaultProfile profile = DefaultProfile.getProfile("cn-hangzhou", accessKeyId, accessKeySecret);
DefaultAcsClient client = new DefaultAcsClient(profile);
client.setSignatureVersion(SignatureVersion.V4);
// 不设置算法时，V4 默认使用 HMAC-SHA256。
```

单次请求的 `setSysSignatureVersion`、`setSysSignatureAlgorithm` 优先于客户端配置。例如客户端采用 V4 时，仍可为特定请求选择原有 V3。若客户端显式配置了算法，切换到其他版本的请求也应显式选择与版本匹配的算法。

## Common RPC POST

```java
import com.aliyuncs.CommonRequest;
import com.aliyuncs.http.MethodType;
import com.aliyuncs.http.ProtocolType;

CommonRequest request = new CommonRequest();
request.setSysProduct("Ecs"); // V4 必须提供准确的产品码，并保留大小写。
request.setSysDomain("ecs.cn-hangzhou.aliyuncs.com");
request.setSysVersion("2014-05-26");
request.setSysAction("DescribeInstances");
request.setSysMethod(MethodType.POST);
request.setSysProtocol(ProtocolType.HTTPS);
request.putQueryParameter("Status", "signature-test-invalid-status");
client.getCommonResponse(request);
```

上述 Status 按 ECS 接口定义放在 Query 中。RPC POST 也支持 `putBodyParameter` 提交表单；业务参数使用哪个位置，应按具体接口定义决定。V4 不将已签名的 Query 自动搬入 Body。

## Common ROA POST（实际 JSON Body）

```java
import com.aliyuncs.http.FormatType;

CommonRequest request = new CommonRequest();
request.setSysProduct("CS");
request.setSysDomain("cs.aliyuncs.com");
request.setSysRegionId("center"); // 全局 endpoint 的签名地域，区别于接口业务参数中的地域。
request.setSysVersion("2015-12-15");
request.setSysAction("CheckServiceRole");
request.setSysUriPattern("/ram/check-service-role");
request.setSysMethod(MethodType.POST);
request.setSysProtocol(ProtocolType.HTTPS);
request.setHttpContent(
    "{\"roles\":[{\"name\":\"signature-test-no-such-service-role\"}]}".getBytes("UTF-8"),
    "UTF-8", FormatType.JSON);
client.getCommonResponse(request);
```

V4 对实际发送的 Body 字节计算内容摘要，包括原始 JSON、二进制内容，以及序列化后的表单、JSON、XML 参数。HTTP Content-MD5 仍按现有 Core 行为维护。生成的产品请求类同样可通过 `setSysSignatureVersion(SignatureVersion.V4)` 启用 V4，无需修改生成代码。

Credential scope 中的产品码区分大小写。例如 ECS 使用 `Ecs`，容器服务使用 `CS`；不能直接把 endpoint 的小写前缀作为产品码。生成的产品请求类会保留其元数据中的产品码，Common 调用需要显式提供。

显式 RegionId 会进入签名 scope。全局 endpoint（如 `cs.aliyuncs.com`）使用 `center`；若客户端 profile 配置了 `cn-hangzhou`，调用该全局 endpoint 时应在请求中覆盖为 `center`。接口中的业务地域（如 `region_id=cn-hangzhou`）仍按接口定义单独传入。

## 特殊测试环境的 EndpointSuffix

显式 RegionId 优先用于签名；RegionId 为空时，SDK 才从 endpoint 解析地域，解析失败使用 `center`。常见公有云域名及 `aliyuncs.alibaba` 内置支持。

仅当当前特殊测试环境需要通过非标准域名解析地域时，设置对应后缀。例如 endpoint 为 `ecs-vpc.test-region-1.example.test`、RegionId 未设置：

```java
client.setEndpointSuffix("example.test");
// 或按请求覆盖：request.setSysEndpointSuffix("example.test");
```

请求配置优先于客户端配置；客户端未配置时读取 `ALIBABA_CLOUD_ENDPOINT_SUFFIX`，最后使用 `aliyuncs.com`。该配置只用于 V4 签名地域推导，不改写已有 endpoint，也不改变 endpoint resolver。一般客户无需额外配置 EndpointSuffix；特殊环境 resolver 的进一步内置支持单独演进。

## 验证

```sh
mvn test -B -f aliyun-java-sdk-core/pom.xml
```

V4 测试使用虚拟凭据，覆盖独立 SHA256 向量、编码后 Query 排序、大小写请求头、RPC/ROA GET/POST、真实 Body 摘要、STS 轮换、签名版本覆盖和并发地域隔离，不依赖真实云资源。
