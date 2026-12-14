package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;

/* JADX INFO: loaded from: classes5.dex */
public class RouterFactory implements RouterFactoryInterface {
    protected long peer;

    private static class RouterFactoryPeerCleaner implements Runnable {
        private long peer;

        public RouterFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RouterFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected RouterFactory(long j7) {
        setPeer(j7);
    }

    @NonNull
    public static native RouterInterface build(@NonNull RouterType routerType, @NonNull CacheHandle cacheHandle, @NonNull ConfigHandle configHandle, @Nullable HistoryRecorderHandle historyRecorderHandle);

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new RouterFactoryPeerCleaner(j7));
    }
}
