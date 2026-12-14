package net.easyconn.carman.common.httpapi.api;

import net.easyconn.carman.common.httpapi.HttpCommonApi;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.request.LoginRequest;
import net.easyconn.carman.common.httpapi.response.LoginResponse;

/* JADX INFO: loaded from: classes7.dex */
public class Login extends HttpCommonApi<LoginRequest, LoginResponse> {
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public String getApiName() {
        return HttpConstants.LOGIN;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected Class<LoginResponse> getClazz() {
        return LoginResponse.class;
    }
}
