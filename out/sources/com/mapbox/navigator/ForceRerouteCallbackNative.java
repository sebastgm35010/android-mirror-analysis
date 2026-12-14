package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class ForceRerouteCallbackNative implements ForceRerouteCallback {
    private long peer;

    private static class ForceRerouteCallbackPeerCleaner implements Runnable {
        private long peer;

        public ForceRerouteCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ForceRerouteCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private ForceRerouteCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ForceRerouteCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.ForceRerouteCallback
    public native void run(@NonNull Expected<RerouteError, RerouteInfo> expected);
}
