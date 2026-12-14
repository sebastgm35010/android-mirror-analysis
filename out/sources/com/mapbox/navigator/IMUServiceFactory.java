package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public final class IMUServiceFactory {
    protected long peer;

    private static class IMUServiceFactoryPeerCleaner implements Runnable {
        private long peer;

        public IMUServiceFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            IMUServiceFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected IMUServiceFactory(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native IMUService imuService();

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new IMUServiceFactoryPeerCleaner(j7));
    }

    public static native void setUserDefined(@Nullable IMUService iMUService);
}
