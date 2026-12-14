package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.SpecialTrialRequest;
import net.easyconn.carman.common.httpapi.response.SpecialTrialResponse;

/* JADX INFO: loaded from: classes7.dex */
public class SpecialTrialHttp extends HttpCommonApi<SpecialTrialRequest, SpecialTrialResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "mapbox-order";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<SpecialTrialResponse> getClazz() {
        return SpecialTrialResponse.class;
    }
}
