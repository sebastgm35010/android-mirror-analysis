package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class FallbackVersionsObserverNative implements FallbackVersionsObserver {
    protected long peer;

    private static class FallbackVersionsObserverPeerCleaner implements Runnable {
        private long peer;

        public FallbackVersionsObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            FallbackVersionsObserverNative.cleanNativePeer(this.peer);
        }
    }

    public FallbackVersionsObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new FallbackVersionsObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.FallbackVersionsObserver
    public native void onCanReturnToLatest(@NonNull String str);

    @Override // com.mapbox.navigator.FallbackVersionsObserver
    public native void onFallbackVersionsFound(@NonNull List<String> list);
}
