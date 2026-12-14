package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class RerouteCallbackNative implements RerouteCallback {
    private long peer;

    private static class RerouteCallbackPeerCleaner implements Runnable {
        private long peer;

        public RerouteCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RerouteCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RerouteCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RerouteCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RerouteCallback
    public native void run(@NonNull Expected<RerouteError, RerouteInfo> expected);
}
