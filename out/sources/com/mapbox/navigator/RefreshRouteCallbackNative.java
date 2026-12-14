package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class RefreshRouteCallbackNative implements RefreshRouteCallback {
    private long peer;

    private static class RefreshRouteCallbackPeerCleaner implements Runnable {
        private long peer;

        public RefreshRouteCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RefreshRouteCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RefreshRouteCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RefreshRouteCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RefreshRouteCallback
    public native void run(@NonNull Expected<String, RefreshRouteResult> expected);
}
