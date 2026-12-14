package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes3.dex */
final class FetchTileFunctionCallbackNative implements FetchTileFunctionCallback {
    private long peer;

    private static class FetchTileFunctionCallbackPeerCleaner implements Runnable {
        private long peer;

        public FetchTileFunctionCallbackPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FetchTileFunctionCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private FetchTileFunctionCallbackNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new FetchTileFunctionCallbackPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.maps.FetchTileFunctionCallback
    public native void run(@NonNull CanonicalTileID canonicalTileID);
}
