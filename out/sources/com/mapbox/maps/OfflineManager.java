package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.Cancelable;
import com.mapbox.common.TilesetDescriptor;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class OfflineManager implements OfflineManagerInterface {
    protected long peer;

    private static class OfflineManagerPeerCleaner implements Runnable {
        private long peer;

        public OfflineManagerPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            OfflineManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public OfflineManager(@NonNull ResourceOptions resourceOptions) {
        initialize(resourceOptions);
    }

    protected static native void cleanNativePeer(long j7);

    private native void initialize(@NonNull ResourceOptions resourceOptions);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new OfflineManagerPeerCleaner(j7));
    }

    @Override // com.mapbox.maps.OfflineManagerInterface
    @NonNull
    public native TilesetDescriptor createTilesetDescriptor(@NonNull TilesetDescriptorOptions tilesetDescriptorOptions);

    @Override // com.mapbox.maps.OfflineManagerInterface
    @NonNull
    public native TilesetDescriptor createTilesetDescriptor(@NonNull TilesetDescriptorOptionsForTilesets tilesetDescriptorOptionsForTilesets);

    @Override // com.mapbox.maps.OfflineManagerInterface
    public native void getAllStylePacks(@NonNull StylePacksCallback stylePacksCallback);

    @Override // com.mapbox.maps.OfflineManagerInterface
    public native void getStylePack(@NonNull String str, @NonNull StylePackCallback stylePackCallback);

    @Override // com.mapbox.maps.OfflineManagerInterface
    public native void getStylePackMetadata(@NonNull String str, @NonNull StylePackMetadataCallback stylePackMetadataCallback);

    @Override // com.mapbox.maps.OfflineManagerInterface
    @NonNull
    public native Cancelable loadStylePack(@NonNull String str, @NonNull StylePackLoadOptions stylePackLoadOptions, @NonNull StylePackCallback stylePackCallback);

    @Override // com.mapbox.maps.OfflineManagerInterface
    @NonNull
    public native Cancelable loadStylePack(@NonNull String str, @NonNull StylePackLoadOptions stylePackLoadOptions, @NonNull StylePackLoadProgressCallback stylePackLoadProgressCallback, @NonNull StylePackCallback stylePackCallback);

    @Override // com.mapbox.maps.OfflineManagerInterface
    public native void removeStylePack(@NonNull String str);

    protected OfflineManager(long j7) {
        setPeer(j7);
    }
}
