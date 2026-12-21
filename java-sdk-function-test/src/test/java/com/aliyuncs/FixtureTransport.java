package com.aliyuncs;

import com.aliyuncs.http.CallBack;
import com.aliyuncs.http.FormatType;
import com.aliyuncs.http.HttpClientConfig;
import com.aliyuncs.http.HttpClientType;
import com.aliyuncs.http.HttpRequest;
import com.aliyuncs.http.HttpResponse;
import com.aliyuncs.http.IHttpClient;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Future;

/** Keep signing, endpoint resolution and unmarshalling in the SDK. Never forward product calls. */
final class FixtureTransport extends IHttpClient {
    private final boolean invalidSecret;

    FixtureTransport(HttpClientConfig config, boolean invalidSecret) {
        this.clientConfig = config;
        this.invalidSecret = invalidSecret;
    }

    @Override
    public HttpResponse syncInvoke(HttpRequest request) throws IOException {
        URL url = new URL(request.getSysUrl());
        String host = url.getHost();
        if (clientConfig.getReadTimeoutMillis() == 1 || Integer.valueOf(1).equals(request.getSysReadTimeout())) {
            throw new SocketTimeoutException("Read timed out");
        }
        if (clientConfig.getConnectionTimeoutMillis() == 1) {
            if (clientConfig.getClientType() == HttpClientType.Compatible) {
                throw new SocketTimeoutException("Connect timed out");
            }
            throw new ConnectException("Connect timed out");
        }
        if (host.contains("cn-ningbo") || host.contains("location-on-mars")
                || host.endsWith(".endpoint") || host.equalsIgnoreCase("www.serverUnreachableTest.com")) {
            throw new ConnectException("Unknown endpoint");
        }

        Map<String, String> query = new HashMap<String, String>();
        if (url.getQuery() != null) {
            for (String item : url.getQuery().split("&")) {
                String[] pair = item.split("=", 2);
                if (pair.length == 2) {
                    query.put(pair[0], URLDecoder.decode(pair[1], "UTF-8"));
                }
            }
        }
        if ("BadAccessKeyId".equals(query.get("AccessKeyId"))) {
            return error("InvalidAccessKeyId.NotFound", "Invalid test key");
        }
        if (invalidSecret) {
            return error("SignatureDoesNotMatch", "string to sign is:" + ((AcsRequest<?>) request).strToSign);
        }
        String action = query.get("Action");
        if (action == null) {
            action = request.getHeaderValue("x-acs-action");
        }
        if ("DescribeEndpoints".equals(action)) {
            return endpoints(query);
        }
        if ("AssumeRole".equals(action)) {
            return ok("{\"Credentials\":{\"AccessKeyId\":\"session\",\"AccessKeySecret\":\"fixture\","
                    + "\"SecurityToken\":\"fixture-token\",\"Expiration\":\"2099-01-01T00:00:00Z\"}}");
        }
        if ("GetCallerIdentity".equals(action)) {
            if (!"fixture-token".equals(query.get("SecurityToken"))) {
                throw new AssertionError("Missing session token");
            }
            return ok("{\"RequestId\":\"fixture\",\"IdentityType\":\"AssumedRoleUser\","
                    + "\"Arn\":\"acs:sts::123:assumed-role/test/alice_test\"}");
        }
        if ("DescribeInstances".equals(action) || "DescribeAccessPoints".equals(action)) {
            return ok("{\"TotalCount\":0,\"Instances\":{\"Instance\":[]}}");
        }
        if ("DescribeRegions".equals(action)) {
            return ok("{\"Regions\":{\"Region\":[{\"RegionId\":\"cn-hangzhou\"}]}}");
        }
        if ("ListAccessKeys".equals(action)) {
            return ok("{\"AccessKeys\":{\"AccessKey\":[{\"AccessKeyId\":\"fixture\"}]}}");
        }
        if ("DescribeCdnCertificateDetail".equals(action)) {
            return error("InvaildParameter", "The parameter you provided is invalid.");
        }
        if ("AddSmsSign".equals(action)) {
            return error("MissingSignName", "SignName is mandatory for this action.");
        }
        if ("actionError".equals(action)) {
            return error("InvalidParameter", "The specified parameter \"Action or Version\" is not valid.");
        }
        if (url.getPath().contains("/instances/ff/")) {
            return error("InstanceNotExist", "The specified instance does not exist.");
        }
        if (url.getPath().contains("/text/scan")) {
            return ok("{\"code\":200,\"msg\":\"OK\"}");
        }
        if ("DescribeApis".equals(action)
                || "QuerySendDetails".equals(action) || "/resource_types".equals(url.getPath())) {
            return ok("{\"RequestId\":\"fixture\"}");
        }
        throw new AssertionError("Missing fixture for " + action + " " + url.getPath());
    }

    private HttpResponse endpoints(Map<String, String> query) {
        String service = query.get("ServiceCode");
        String type = query.get("Type");
        if ("mars".equals(query.get("Id"))) {
            return error("InvalidRegionId", "The specified region does not exist.");
        }
        if ("InvalidProductCode".equals(service)) {
            return error("Illegal Parameter", "Please check the parameters");
        }
        if ("ram".equals(service) && "openAPI".equals(type)) {
            return ok("{\"Success\":true,\"Endpoints\":{\"Endpoint\":[]}}");
        }
        String host = "ram".equals(service) ? "ram-share.aliyuncs.com" :
                "ecs".equals(service) ? "ecs-cn-hangzhou.aliyuncs.com" : service + ".example.invalid";
        return ok("{\"Success\":true,\"Endpoints\":{\"Endpoint\":[{\"Endpoint\":\"" + host
                + "\",\"SerivceCode\":\"" + service + "\",\"Type\":\"" + type + "\"}]}}");
    }

    private HttpResponse error(String code, String message) {
        Map<String, String> fields = new HashMap<String, String>();
        fields.put("Code", code);
        fields.put("Message", message);
        fields.put("RequestId", "fixture");
        HttpResponse response = ok(new Gson().toJson(fields));
        response.setStatus(400);
        return response;
    }

    private HttpResponse ok(String body) {
        HttpResponse response = new HttpResponse();
        response.setStatus(200);
        response.setHttpContent(body.getBytes(java.nio.charset.StandardCharsets.UTF_8), "UTF-8", FormatType.JSON);
        return response;
    }

    public Future<HttpResponse> asyncInvoke(HttpRequest request, CallBack callback) {
        throw new UnsupportedOperationException("Unexpected async request");
    }

    protected void init(HttpClientConfig config) {}
    public boolean isSingleton() { return false; }
    public void ignoreSSLCertificate() {}
    public void restoreSSLCertificate() {}
    public void close() {}
}
