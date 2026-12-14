package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class TilesetDescriptorOptionsForTilesets implements Serializable {

    @Nullable
    private final Value extraOptions;
    private final byte maxZoom;
    private final byte minZoom;
    private final float pixelRatio;

    @NonNull
    private final List<String> tilesets;

    public static final class Builder {

        @Nullable
        private Value extraOptions;
        private byte maxZoom;
        private byte minZoom;
        private float pixelRatio = 1.0f;

        @NonNull
        private List<String> tilesets;

        public TilesetDescriptorOptionsForTilesets build() {
            if (this.tilesets != null) {
                return new TilesetDescriptorOptionsForTilesets(this.tilesets, this.minZoom, this.maxZoom, this.pixelRatio, this.extraOptions);
            }
            throw new NullPointerException("tilesets shouldn't be null");
        }

        public Builder extraOptions(@Nullable Value value) {
            this.extraOptions = value;
            return this;
        }

        public Builder maxZoom(byte b7) {
            this.maxZoom = b7;
            return this;
        }

        public Builder minZoom(byte b7) {
            this.minZoom = b7;
            return this;
        }

        public Builder pixelRatio(float f7) {
            this.pixelRatio = f7;
            return this;
        }

        public Builder tilesets(@NonNull List<String> list) {
            this.tilesets = list;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TilesetDescriptorOptionsForTilesets.class != obj.getClass()) {
            return false;
        }
        TilesetDescriptorOptionsForTilesets tilesetDescriptorOptionsForTilesets = (TilesetDescriptorOptionsForTilesets) obj;
        return Objects.equals(this.tilesets, tilesetDescriptorOptionsForTilesets.tilesets) && this.minZoom == tilesetDescriptorOptionsForTilesets.minZoom && this.maxZoom == tilesetDescriptorOptionsForTilesets.maxZoom && Double.compare((double) this.pixelRatio, (double) tilesetDescriptorOptionsForTilesets.pixelRatio) == 0 && Objects.equals(this.extraOptions, tilesetDescriptorOptionsForTilesets.extraOptions);
    }

    @Nullable
    public Value getExtraOptions() {
        return this.extraOptions;
    }

    public byte getMaxZoom() {
        return this.maxZoom;
    }

    public byte getMinZoom() {
        return this.minZoom;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    @NonNull
    public List<String> getTilesets() {
        return this.tilesets;
    }

    public int hashCode() {
        return Objects.hash(this.tilesets, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), Float.valueOf(this.pixelRatio), this.extraOptions);
    }

    public Builder toBuilder() {
        return new Builder().tilesets(this.tilesets).minZoom(this.minZoom).maxZoom(this.maxZoom).pixelRatio(this.pixelRatio).extraOptions(this.extraOptions);
    }

    public String toString() {
        return "[tilesets: " + RecordUtils.fieldToString(this.tilesets) + ", minZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", extraOptions: " + RecordUtils.fieldToString(this.extraOptions) + "]";
    }

    private TilesetDescriptorOptionsForTilesets(@NonNull List<String> list, byte b7, byte b8, float f7, @Nullable Value value) {
        this.tilesets = list;
        this.minZoom = b7;
        this.maxZoom = b8;
        this.pixelRatio = f7;
        this.extraOptions = value;
    }

    private TilesetDescriptorOptionsForTilesets(@NonNull List<String> list, byte b7, byte b8, @Nullable Value value) {
        this.tilesets = list;
        this.minZoom = b7;
        this.maxZoom = b8;
        this.extraOptions = value;
        this.pixelRatio = 1.0f;
    }
}
