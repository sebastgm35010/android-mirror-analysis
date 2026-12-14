package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.ProductRightsRequest;
import net.easyconn.carman.common.httpapi.response.BaseResponse;

/* JADX INFO: loaded from: classes7.dex */
public class ProductRightsHttp extends HttpCommonApi<ProductRightsRequest, BaseResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "carbit-link-purchase";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<BaseResponse> getClazz() {
        return BaseResponse.class;
    }
}
