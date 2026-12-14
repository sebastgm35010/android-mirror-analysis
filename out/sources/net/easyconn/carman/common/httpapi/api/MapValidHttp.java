package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.MapValidRequest;
import net.easyconn.carman.common.httpapi.response.MapValidResponse;

/* JADX INFO: loaded from: classes7.dex */
public class MapValidHttp extends HttpCommonApi<MapValidRequest, MapValidResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "mapbox-order";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<MapValidResponse> getClazz() {
        return MapValidResponse.class;
    }
}
