package com.aliyuncs.coverage.model.v1;

import com.aliyuncs.CommonResponse;
import com.aliyuncs.RpcAcsRequest;

public final class ProductRequest extends RpcAcsRequest<CommonResponse> {
    public ProductRequest() {
        super("Fixture", "2026-01-01", "Describe");
    }

    @Override
    public Class<CommonResponse> getResponseClass() {
        return CommonResponse.class;
    }
}
