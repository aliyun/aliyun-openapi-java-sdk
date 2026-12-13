package com.aliyuncs.auth.signers;

import com.aliyuncs.auth.AlibabaCloudCredentials;
import com.aliyuncs.auth.Signer;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import static com.aliyuncs.auth.AcsURLEncoder.hexEncode;

/** Stateless V4 HMAC implementation. Signing keys are derived for each request. */
public class HmacV4Signer extends Signer {

    public static final String SIGN_PREFIX = "aliyun_v4";
    public static final String REQUEST_SCOPE = SIGN_PREFIX + "_request";


    public byte[] getSigningKey(String secret, String date, String region, String product) {
        byte[] key = hmac(date, utf8(SIGN_PREFIX + secret));
        key = hmac(region, key);
        key = hmac(product, key);
        return hmac(REQUEST_SCOPE, key);
    }

    public String signString(String stringToSign, byte[] signingKey) {
        return hexEncode(hmac(stringToSign, signingKey));
    }

    @Override
    public String signString(String stringToSign, String accessKeySecret) {
        return signString(stringToSign, utf8(accessKeySecret));
    }

    @Override
    public String signString(String stringToSign, AlibabaCloudCredentials credentials) {
        return signString(stringToSign, credentials.getAccessKeySecret());
    }

    private byte[] hmac(String value, byte[] key) {
        byte[] input = utf8(value);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key, "HmacSHA256"));
            return mac.doFinal(input);
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Unable to calculate signature V4 HMAC", e);
        }
    }

    private static byte[] utf8(String value) {
        try {
            return value.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }

    @Override
    public byte[] hash(byte[] raw) throws NoSuchAlgorithmException {
        if (raw == null) {
            return null;
        }
        return MessageDigest.getInstance("SHA-256").digest(raw);
    }

    @Override
    public String getSignerName() {
        return "ACS4-HMAC-SHA256";
    }

    @Override
    public String getSignerVersion() {
        return "4.0";
    }

    @Override
    public String getSignerType() {
        return null;
    }

    @Override
    public String getContent() {
        return "x-acs-content-sha256";
    }
}
