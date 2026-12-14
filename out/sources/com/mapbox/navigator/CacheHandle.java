package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class CacheHandle implements CacheHandleInterface {
    protected long peer;

    private static class CacheHandlePeerCleaner implements Runnable {
        private long peer;

        public CacheHandlePeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CacheHandle.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected CacheHandle(long j7) {
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new CacheHandlePeerCleaner(j7));
    }

    @Override // com.mapbox.navigator.CacheHandleInterface
    public native void isRoadGraphDataUpdateAvailable(@NonNull RoadGraphUpdateAvailabilityCallback roadGraphUpdateAvailabilityCallback);
}
