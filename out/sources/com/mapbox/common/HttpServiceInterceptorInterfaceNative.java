package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class HttpServiceInterceptorInterfaceNative implements HttpServiceInterceptorInterface {
    protected long peer;

    private static class HttpServiceInterceptorInterfacePeerCleaner implements Runnable {
        private long peer;

        public HttpServiceInterceptorInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpServiceInterceptorInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public HttpServiceInterceptorInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new HttpServiceInterceptorInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NonNull
    public native DownloadOptions onDownload(@NonNull DownloadOptions downloadOptions);

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NonNull
    public native HttpRequest onRequest(@NonNull HttpRequest httpRequest);

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NonNull
    public native HttpResponse onResponse(@NonNull HttpResponse httpResponse);
}
