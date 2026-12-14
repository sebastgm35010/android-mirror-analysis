package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class OfflineRegionManager implements OfflineRegionManagerInterface {
    protected long peer;

    private static class OfflineRegionManagerPeerCleaner implements Runnable {
        private long peer;

        public OfflineRegionManagerPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineRegionManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineRegionManager(@NonNull ResourceOptions resourceOptions) {
        initialize(resourceOptions);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull ResourceOptions resourceOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new OfflineRegionManagerPeerCleaner(j7));
    }

    @Override // com.mapbox.maps.OfflineRegionManagerInterface
    public native void createOfflineRegion(@NonNull OfflineRegionGeometryDefinition offlineRegionGeometryDefinition, @NonNull OfflineRegionCreateCallback offlineRegionCreateCallback);

    @Override // com.mapbox.maps.OfflineRegionManagerInterface
    public native void createOfflineRegion(@NonNull OfflineRegionTilePyramidDefinition offlineRegionTilePyramidDefinition, @NonNull OfflineRegionCreateCallback offlineRegionCreateCallback);

    @Override // com.mapbox.maps.OfflineRegionManagerInterface
    public native void getOfflineRegions(@NonNull OfflineRegionCallback offlineRegionCallback);

    @Override // com.mapbox.maps.OfflineRegionManagerInterface
    public native void mergeOfflineDatabase(@NonNull String str, @NonNull OfflineDatabaseMergeCallback offlineDatabaseMergeCallback);

    @Override // com.mapbox.maps.OfflineRegionManagerInterface
    public native void setOfflineMapboxTileCountLimit(long j7);

    protected OfflineRegionManager(long j7) {
        setPeer(j7);
    }
}
