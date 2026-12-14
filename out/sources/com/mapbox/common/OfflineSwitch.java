package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;

/* JADX INFO: loaded from: classes5.dex */
public class OfflineSwitch {
    protected long peer;

    private static class OfflineSwitchPeerCleaner implements Runnable {
        private long peer;

        public OfflineSwitchPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineSwitch.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    protected OfflineSwitch(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native OfflineSwitch getInstance();

    public static native void reset();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new OfflineSwitchPeerCleaner(j7));
    }

    public native boolean isMapboxStackConnected();

    public native void registerObserver(@NonNull OfflineSwitchObserver offlineSwitchObserver);

    public native void setMapboxStackConnected(boolean z6);

    public native void unregisterObserver(@NonNull OfflineSwitchObserver offlineSwitchObserver);
}
