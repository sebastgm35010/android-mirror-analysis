package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class RouterCallbackNative implements RouterCallback {
    private long peer;

    private static class RouterCallbackPeerCleaner implements Runnable {
        private long peer;

        public RouterCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouterCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RouterCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouterCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouterCallback
    public native void run(@NonNull Expected<RouterError, String> expected, @NonNull RouterOrigin routerOrigin);
}
