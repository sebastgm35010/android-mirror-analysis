package net.easyconn.carman.common.httpapi.api;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.request.AuthorizationDeviceRequest;
import net.easyconn.carman.common.httpapi.response.AuthorizationDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class AuthorizationDeviceHttp extends HttpCommonApi<AuthorizationDeviceRequest, AuthorizationDeviceResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return "carbit-link-purchase";
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected Class<AuthorizationDeviceResponse> getClazz() {
        return AuthorizationDeviceResponse.class;
    }
}
