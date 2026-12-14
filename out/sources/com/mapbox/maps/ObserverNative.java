package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes3.dex */
final class ObserverNative implements Observer {
    protected long peer;

    private static class ObserverPeerCleaner implements Runnable {
        private long peer;

        public ObserverPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ObserverNative.cleanNativePeer(this.peer);
        }
    }

    public ObserverNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ObserverPeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.maps.Observer
    public native void notify(@NonNull Event event);
}
