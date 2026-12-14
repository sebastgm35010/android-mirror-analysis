package net.easyconn.carman.common.httpapi;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.response.WhiteAppListResponse;

/* JADX INFO: loaded from: classes7.dex */
public class WhiteAppListHttp extends HttpApiBase<Object, WhiteAppListResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "twin-space";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    public Class<WhiteAppListResponse> getClazz() {
        return WhiteAppListResponse.class;
    }
}
