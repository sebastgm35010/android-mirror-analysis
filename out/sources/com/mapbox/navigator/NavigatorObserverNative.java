package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class NavigatorObserverNative implements NavigatorObserver {
    protected long peer;

    private static class NavigatorObserverPeerCleaner implements Runnable {
        private long peer;

        public NavigatorObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigatorObserverNative.cleanNativePeer(this.peer);
        }
    }

    public NavigatorObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new NavigatorObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.NavigatorObserver
    public native void onStatus(@NonNull NavigationStatusOrigin navigationStatusOrigin, @NonNull NavigationStatus navigationStatus);
}
