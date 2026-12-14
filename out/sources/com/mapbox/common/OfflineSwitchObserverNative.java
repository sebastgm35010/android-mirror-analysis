package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class OfflineSwitchObserverNative implements OfflineSwitchObserver {
    protected long peer;

    private static class OfflineSwitchObserverPeerCleaner implements Runnable {
        private long peer;

        public OfflineSwitchObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineSwitchObserverNative.cleanNativePeer(this.peer);
        }
    }

    public OfflineSwitchObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new OfflineSwitchObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.OfflineSwitchObserver
    public native void statusChanged(boolean z6);
}
