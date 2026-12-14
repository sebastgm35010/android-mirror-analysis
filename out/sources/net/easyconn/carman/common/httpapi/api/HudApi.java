package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.HudRequest;
import net.easyconn.carman.common.httpapi.response.HudResponse;

/* JADX INFO: loaded from: classes7.dex */
public class HudApi extends HttpCommonApi<HudRequest, HudResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "hud";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<HudResponse> getClazz() {
        return HudResponse.class;
    }
}
