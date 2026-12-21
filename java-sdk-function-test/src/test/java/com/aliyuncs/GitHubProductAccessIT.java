package com.aliyuncs;

import com.aliyuncs.cdn.model.v20180510.DescribeCdnCertificateDetailRequest;
import com.aliyuncs.cloudapi.model.v20160714.DescribeApisRequest;
import com.aliyuncs.ecs.model.v20140526.DescribeInstancesRequest;
import com.aliyuncs.ecs.model.v20140526.DescribeInstancesResponse;
import com.aliyuncs.exceptions.ClientException;
import com.aliyuncs.http.ProtocolType;
import org.junit.Assert;
import org.junit.Test;

/** Manual permission checks. Each service must return its expected result, never a RAM denial. */
public class GitHubProductAccessIT extends LiveProductSupport {
    @Test
    public void ecsDescribeInstances() throws ClientException {
        DescribeInstancesRequest request = new DescribeInstancesRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setSysEndpoint("ecs-cn-hangzhou.aliyuncs.com");
        request.setInstanceName(SESSION);
        DescribeInstancesResponse response = client.getAcsResponse(request);
        Assert.assertTrue(response.getTotalCount() >= 0);
        Assert.assertNotNull(response.getInstances());
    }

    @Test
    public void apiGatewayDescribeApis() throws ClientException {
        DescribeApisRequest request = new DescribeApisRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setApiName(SESSION);
        Assert.assertNotNull(client.getAcsResponse(request).getRequestId());
    }

    @Test
    public void cdnDescribeMissingCertificate() throws ClientException {
        DescribeCdnCertificateDetailRequest request = new DescribeCdnCertificateDetailRequest();
        request.setSysProtocol(ProtocolType.HTTPS);
        request.setCertName(SESSION);
        try {
            client.getAcsResponse(request);
            Assert.fail("Expected a missing test certificate");
        } catch (ClientException e) {
            // The service spells this code "InvaildParameter". A denial is not the expected error.
            if (!"InvaildParameter".equals(e.getErrCode())) {
                throw e;
            }
            Assert.assertTrue("Unexpected CDN message", "The parameter you provided is invalid.".equals(e.getErrMsg()));
        }
    }
}
