package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;

/* JADX INFO: loaded from: classes5.dex */
final class SetRouteCallbackNative implements SetRouteCallback {
    private long peer;

    private static class SetRouteCallbackPeerCleaner implements Runnable {
        private long peer;

        public SetRouteCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            SetRouteCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private SetRouteCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new SetRouteCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.SetRouteCallback
    public native void run(@NonNull Expected<String, SetRoutesResult> expected);
}
