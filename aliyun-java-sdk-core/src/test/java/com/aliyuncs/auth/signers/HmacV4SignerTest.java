package com.aliyuncs.auth.signers;

import com.aliyuncs.auth.BasicCredentials;
import com.aliyuncs.auth.SignatureVersion;
import com.aliyuncs.auth.Signer;
import org.junit.Assert;
import org.junit.Test;

public class HmacV4SignerTest {

    @Test
    public void rfc4231VectorWorksThroughEverySignerEntryPoint() throws Exception {
        HmacV4Signer signer = (HmacV4Signer) Signer.getSigner(new BasicCredentials("fixture-key", "Jefe"),
                SignatureVersion.V4, SignatureAlgorithm.ACS4_HMAC_SHA256);
        // RFC 4231 test case 2, independent of the SDK's key derivation implementation.
        String expected = "5bdcc146bf60754e6a042426089575c75a003f089d2739839dec58b964ec3843";
        String message = "what do ya want for nothing?";
        Assert.assertEquals(expected, signer.signString(message, "Jefe"));
        Assert.assertEquals(expected, signer.signString(message, new BasicCredentials("fixture-key", "Jefe")));
        Assert.assertEquals(expected, signer.signString(message, "Jefe".getBytes("UTF-8")));
        Assert.assertEquals("ACS4-HMAC-SHA256", signer.getSignerName());
        Assert.assertEquals("4.0", signer.getSignerVersion());
        Assert.assertNull(signer.getSignerType());
        Assert.assertEquals("x-acs-content-sha256", signer.getContent());
    }

    @Test
    public void nullPayloadAndUtf8InputsPreserveTheSignerContract() throws Exception {
        HmacV4Signer signer = new HmacV4Signer();
        Assert.assertNull(signer.hash(null));
        // Independently calculated using Python hmac/hashlib with UTF-8 inputs.
        Assert.assertEquals("ba5fa37cb64f654f67fc8b60b733fca981e30549aa5008e923062a30d2c9c491",
                signer.signString("测试 request", "fixture-密钥"));
    }
}
