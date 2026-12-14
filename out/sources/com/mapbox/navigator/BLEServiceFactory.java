package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public final class BLEServiceFactory {
    protected long peer;

    private static class BLEServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public BLEServiceFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            BLEServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected BLEServiceFactory(long j7) {
        setPeer(j7);
    }

    @NonNull
    public static native BLEService bleService();

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new BLEServiceFactoryPeerCleaner(j7));
    }

    public static native void setUserDefined(@Nullable BLEService bLEService);
}
