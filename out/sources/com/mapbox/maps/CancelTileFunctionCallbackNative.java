package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes3.dex */
final class CancelTileFunctionCallbackNative implements CancelTileFunctionCallback {
    private long peer;

    private static class CancelTileFunctionCallbackPeerCleaner implements Runnable {
        private long peer;

        public CancelTileFunctionCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CancelTileFunctionCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private CancelTileFunctionCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new CancelTileFunctionCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.maps.CancelTileFunctionCallback
    public native void run(@NonNull CanonicalTileID canonicalTileID);
}
