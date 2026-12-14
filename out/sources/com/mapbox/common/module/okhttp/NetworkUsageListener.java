package com.mapbox.common.module.okhttp;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class NetworkUsageListener extends EventListener {
    public static NetworkUsageMetricCallback CALLBACK = null;
    public static final EventListener.Factory FACTORY = new EventListener.Factory() { // from class: com.mapbox.common.module.okhttp.NetworkUsageListener.1
        private final DummyEventListener dummyEventListener = new DummyEventListener();

        @Override // okhttp3.EventListener.Factory
        @NonNull
        public EventListener create(@NonNull Call call) {
            return NetworkUsageListener.CALLBACK != null ? new NetworkUsageListener() : this.dummyEventListener;
        }
    };
    private static final String TAG = "CommonNetworkUsage";
    private long bytesRequest;
    private long bytesResponse;
    private boolean reported;

    private static class DummyEventListener extends EventListener {
        private DummyEventListener() {
        }
    }

    public interface NetworkUsageMetricCallback {
        void onBytesTransferred(@NonNull String str, long j7, long j8);
    }

    private void notifyCallback(@NonNull Call call) {
        if (CALLBACK == null || this.reported) {
            return;
        }
        try {
            CALLBACK.onBytesTransferred(call.request().url().getUrl(), this.bytesRequest, this.bytesResponse);
            this.reported = true;
        } catch (NullPointerException e7) {
            Log.e(TAG, "notifyCallback failed: ", e7);
        }
    }

    @Override // okhttp3.EventListener
    public void callEnd(@NonNull Call call) {
        super.callEnd(call);
        notifyCallback(call);
    }

    @Override // okhttp3.EventListener
    public void callFailed(@NonNull Call call, @NonNull IOException iOException) {
        super.callFailed(call, iOException);
        notifyCallback(call);
    }

    @Override // okhttp3.EventListener
    public void requestBodyEnd(@NonNull Call call, long j7) {
        super.requestBodyEnd(call, j7);
        this.bytesRequest += j7;
    }

    @Override // okhttp3.EventListener
    public void requestHeadersEnd(@NonNull Call call, @NonNull Request request) {
        super.requestHeadersEnd(call, request);
        this.bytesRequest += request.headers().byteCount();
    }

    @Override // okhttp3.EventListener
    public void responseBodyEnd(@NonNull Call call, long j7) {
        super.responseBodyEnd(call, j7);
        this.bytesResponse += j7;
    }

    @Override // okhttp3.EventListener
    public void responseHeadersEnd(@NonNull Call call, @NonNull Response response) {
        super.responseHeadersEnd(call, response);
        this.bytesResponse += response.headers().byteCount();
    }

    private NetworkUsageListener() {
    }
}
