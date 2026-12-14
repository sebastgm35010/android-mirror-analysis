package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.TilesetDescriptor;

/* JADX INFO: loaded from: classes5.dex */
public class TilesetDescriptorFactory implements TilesetDescriptorFactoryInterface {
    protected long peer;

    private static class TilesetDescriptorFactoryPeerCleaner implements Runnable {
        private long peer;

        public TilesetDescriptorFactoryPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TilesetDescriptorFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    protected TilesetDescriptorFactory(long j7) {
        setPeer(j7);
    }

    @NonNull
    public static native TilesetDescriptor build(@NonNull String str, @NonNull String str2);

    protected static native void cleanNativePeer(long j7);

    @NonNull
    public static native TilesetDescriptor getLatest(@NonNull CacheHandle cacheHandle);

    @NonNull
    public static native TilesetDescriptor getSpecificVersion(@NonNull CacheHandle cacheHandle, @NonNull String str);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new TilesetDescriptorFactoryPeerCleaner(j7));
    }
}
