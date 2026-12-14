package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.response.DrivingAppListResponse;

/* JADX INFO: loaded from: classes7.dex */
public class DrivingAppListHttp extends HttpApiBase<Object, DrivingAppListResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "twin-space-v2";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    public Class<DrivingAppListResponse> getClazz() {
        return DrivingAppListResponse.class;
    }
}
