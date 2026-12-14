package net.easyconn.carman.common.httpapi;

import androidx.annotation.NonNull;
import net.easyconn.carman.bridge.BuildConfigBridge;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpJApiBase<R, T> extends HttpApiBase<R, T> {
    protected static final String TAG = "HttpJApiBase";
    private static final int TIMEOUT_CONNECT_5_SECOND = 5;

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected String getBaseUrl() {
        return BuildConfigBridge.getImpl().getEnvironment().k();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected OkHttpClient getOkHttpClient() {
        return HttpApiBase.getOkHttpClient(5);
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @NonNull
    protected String getURL() {
        return getBaseUrl() + getUrlParams();
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    protected String getUrlParams() {
        return "/" + getApiName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    public void post() {
        HttpCache.CacheEntry cacheEntryTryCachedResponse = tryCachedResponse();
        if (cacheEntryTryCachedResponse == null) {
            getOkHttpClient().newCall(getRequest()).enqueue(new HttpApiBase.JsonCallback());
            return;
        }
        HttpApiBase.JsonHttpResponseListener jsonHttpResponseListener = this.mListener;
        if (jsonHttpResponseListener != 0) {
            jsonHttpResponseListener.onSuccess(cacheEntryTryCachedResponse.JSonObject, cacheEntryTryCachedResponse.RawString);
        }
    }
}
