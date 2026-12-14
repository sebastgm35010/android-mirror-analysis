package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class CacheFactory implements CacheFactoryInterface {
    protected long peer;

    private static class CacheFactoryPeerCleaner implements Runnable {
        private long peer;

        public CacheFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CacheFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected CacheFactory(long j7) {
        setPeer(j7);
    }

    @NonNull
    public static native CacheHandle build(@NonNull TilesConfig tilesConfig, @NonNull ConfigHandle configHandle, @Nullable HistoryRecorderHandle historyRecorderHandle);

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new CacheFactoryPeerCleaner(j7));
    }
}
