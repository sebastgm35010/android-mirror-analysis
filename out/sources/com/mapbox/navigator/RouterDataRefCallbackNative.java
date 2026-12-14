package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class RouterDataRefCallbackNative implements RouterDataRefCallback {
    private long peer;

    private static class RouterDataRefCallbackPeerCleaner implements Runnable {
        private long peer;

        public RouterDataRefCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouterDataRefCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RouterDataRefCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RouterDataRefCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RouterDataRefCallback
    public native void run(@NonNull Expected<RouterError, DataRef> expected, @NonNull RouterOrigin routerOrigin);
}
