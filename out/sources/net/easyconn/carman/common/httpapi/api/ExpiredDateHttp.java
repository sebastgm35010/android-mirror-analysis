package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.ExpiredDateRequest;
import net.easyconn.carman.common.httpapi.response.ExpiredDateResponse;

/* JADX INFO: loaded from: classes7.dex */
public class ExpiredDateHttp extends HttpCommonApi<ExpiredDateRequest, ExpiredDateResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "mapbox-order";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<ExpiredDateResponse> getClazz() {
        return ExpiredDateResponse.class;
    }
}
