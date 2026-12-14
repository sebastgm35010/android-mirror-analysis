package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class RerouteControllerInterfaceNative implements RerouteControllerInterface {
    protected long peer;

    private static class RerouteControllerInterfacePeerCleaner implements Runnable {
        private long peer;

        public RerouteControllerInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RerouteControllerInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public RerouteControllerInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new RerouteControllerInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.navigator.RerouteControllerInterface
    public native void cancel();

    @Override // com.mapbox.navigator.RerouteControllerInterface
    public native void reroute(@NonNull String str, @NonNull RerouteCallback rerouteCallback);
}
