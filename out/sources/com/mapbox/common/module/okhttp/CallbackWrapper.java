package com.mapbox.common.module.okhttp;

import androidx.annotation.NonNull;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import javax.net.ssl.SSLException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
class CallbackWrapper implements Callback {
    private final Call call;
    private final RequestCallback callback;
    private final long id;
    private HttpRequestError requestError;
    private final MapboxOkHttpService service;

    interface RequestCallback {
        void onFailure(@NonNull HttpRequestError httpRequestError);

        void onResponse(@NonNull Call call, @NonNull Response response) throws IOException;
    }

    CallbackWrapper(@NonNull MapboxOkHttpService mapboxOkHttpService, long j7, @NonNull Call call, @NonNull RequestCallback requestCallback) {
        this.service = mapboxOkHttpService;
        this.id = j7;
        this.call = call;
        this.callback = requestCallback;
    }

    public void cancel() {
        this.requestError = new HttpRequestError(HttpRequestErrorType.REQUEST_CANCELLED, "Request cancelled");
        this.call.cancel();
    }

    @Override // okhttp3.Callback
    public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
        HttpRequestError httpRequestError;
        if (!call.getCanceled() || (httpRequestError = this.requestError) == null) {
            HttpRequestErrorType httpRequestErrorType = HttpRequestErrorType.OTHER_ERROR;
            if ((iOException instanceof UnknownHostException) || (iOException instanceof SSLException) || (iOException instanceof UnknownServiceException) || (iOException instanceof SocketException) || (iOException instanceof ProtocolException)) {
                httpRequestErrorType = HttpRequestErrorType.CONNECTION_ERROR;
            }
            if (iOException instanceof InterruptedIOException) {
                httpRequestErrorType = HttpRequestErrorType.REQUEST_TIMED_OUT;
            }
            this.callback.onFailure(new HttpRequestError(httpRequestErrorType, String.valueOf(iOException.getMessage())));
        } else {
            this.callback.onFailure(httpRequestError);
        }
        this.service.removeCall(this.id);
    }

    @Override // okhttp3.Callback
    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
        this.callback.onResponse(call, response);
        this.service.removeCall(this.id);
    }

    public void cancel(HttpRequestError httpRequestError) {
        this.requestError = httpRequestError;
        this.call.cancel();
    }
}
