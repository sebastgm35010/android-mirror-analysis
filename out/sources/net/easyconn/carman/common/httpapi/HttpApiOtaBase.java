package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MD5Utils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpApiOtaBase<R, T> extends HttpCommonApi<R, T> {
    private static final String HEAD_URL = "/api/pkg/";

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getSign() {
        String str = HEAD_URL + getApiName();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        L.v("HttpApiBase", "Sign:" + (getToken() + f2.a.g(x.a()) + "abc123" + str + jCurrentTimeMillis));
        return MD5Utils.Md5(getToken() + f2.a.g(x.a()) + "abc123" + str + jCurrentTimeMillis).toUpperCase() + "," + jCurrentTimeMillis;
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getURL() {
        return Config.get().getEnvironment().h() + HEAD_URL + getApiName();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public boolean isOTACorrelation() {
        return true;
    }
}
