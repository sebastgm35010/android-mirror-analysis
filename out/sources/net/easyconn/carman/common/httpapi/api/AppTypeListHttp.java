package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.request.CategoryRequest;
import net.easyconn.carman.common.httpapi.response.WhiteAndBlackAppListResponse;

/* JADX INFO: loaded from: classes7.dex */
public class AppTypeListHttp extends HttpApiBase<CategoryRequest, WhiteAndBlackAppListResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "third-party-apps";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    public Class<WhiteAndBlackAppListResponse> getClazz() {
        return WhiteAndBlackAppListResponse.class;
    }
}
