package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class RefreshAlternativesCallbackNative implements RefreshAlternativesCallback {
    private long peer;

    private static class RefreshAlternativesCallbackPeerCleaner implements Runnable {
        private long peer;

        public RefreshAlternativesCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RefreshAlternativesCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private RefreshAlternativesCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RefreshAlternativesCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RefreshAlternativesCallback
    public native void run(@NonNull Expected<String, List<RouteAlternative>> expected);
}
