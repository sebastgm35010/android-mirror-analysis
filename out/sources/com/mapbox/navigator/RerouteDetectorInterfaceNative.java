package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RerouteDetectorInterfaceNative implements RerouteDetectorInterface {
    protected long peer;

    private static class RerouteDetectorInterfacePeerCleaner implements Runnable {
        private long peer;

        public RerouteDetectorInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RerouteDetectorInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RerouteDetectorInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RerouteDetectorInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RerouteDetectorInterface
    public native void forceReroute();

    @Override // com.mapbox.navigator.RerouteDetectorInterface
    public native void forceReroute(@NonNull ForceRerouteCallback forceRerouteCallback);

    @Override // com.mapbox.navigator.RerouteDetectorInterface
    public native boolean isReroute();
}
