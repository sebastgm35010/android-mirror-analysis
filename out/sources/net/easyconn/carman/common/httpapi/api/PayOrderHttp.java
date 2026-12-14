package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.PayOrderRequest;
import net.easyconn.carman.common.httpapi.response.PayOrderResponse;

/* JADX INFO: loaded from: classes7.dex */
public class PayOrderHttp extends HttpCommonApi<PayOrderRequest, PayOrderResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "mapbox-order";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<PayOrderResponse> getClazz() {
        return PayOrderResponse.class;
    }
}
