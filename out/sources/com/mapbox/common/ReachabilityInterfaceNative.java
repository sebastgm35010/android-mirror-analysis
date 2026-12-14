package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
final class ReachabilityInterfaceNative implements ReachabilityInterface {
    protected long peer;

    private static class ReachabilityInterfacePeerCleaner implements Runnable {
        private long peer;

        public ReachabilityInterfacePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReachabilityInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public ReachabilityInterfaceNative(long j7) {
        this.peer = j7;
        CleanerService.register(this, new ReachabilityInterfacePeerCleaner(j7));
    }

    protected static native void cleanNativePeer(long j7);

    @Override // com.mapbox.common.ReachabilityInterface
    public native long addListener(@NonNull ReachabilityChanged reachabilityChanged);

    @Override // com.mapbox.common.ReachabilityInterface
    @NonNull
    public native NetworkStatus currentNetworkStatus();

    @Override // com.mapbox.common.ReachabilityInterface
    public native boolean isReachable();

    @Override // com.mapbox.common.ReachabilityInterface
    public native boolean removeListener(long j7);

    @Override // com.mapbox.common.ReachabilityInterface
    @Deprecated
    public native void start();

    @Override // com.mapbox.common.ReachabilityInterface
    @Deprecated
    public native void stop();
}
