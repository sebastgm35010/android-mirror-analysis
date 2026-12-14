package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class TilesetDescriptorOptions implements Serializable {
    private final byte maxZoom;
    private final byte minZoom;
    private final float pixelRatio;

    @Nullable
    private final StylePackLoadOptions stylePackOptions;

    @NonNull
    private final String styleURI;

    public static final class Builder {
        private byte maxZoom;
        private byte minZoom;
        private float pixelRatio = 1.0f;

        @Nullable
        private StylePackLoadOptions stylePackOptions;

        @NonNull
        private String styleURI;

        public TilesetDescriptorOptions build() {
            if (this.styleURI != null) {
                return new TilesetDescriptorOptions(this.styleURI, this.minZoom, this.maxZoom, this.pixelRatio, this.stylePackOptions);
            }
            throw new NullPointerException("styleURI shouldn't be null");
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

        public Builder stylePackOptions(@Nullable StylePackLoadOptions stylePackLoadOptions) {
            this.stylePackOptions = stylePackLoadOptions;
            return this;
        }

        public Builder styleURI(@NonNull String str) {
            this.styleURI = str;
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
        if (obj == null || TilesetDescriptorOptions.class != obj.getClass()) {
            return false;
        }
        TilesetDescriptorOptions tilesetDescriptorOptions = (TilesetDescriptorOptions) obj;
        return Objects.equals(this.styleURI, tilesetDescriptorOptions.styleURI) && this.minZoom == tilesetDescriptorOptions.minZoom && this.maxZoom == tilesetDescriptorOptions.maxZoom && Double.compare((double) this.pixelRatio, (double) tilesetDescriptorOptions.pixelRatio) == 0 && Objects.equals(this.stylePackOptions, tilesetDescriptorOptions.stylePackOptions);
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

    @Nullable
    public StylePackLoadOptions getStylePackOptions() {
        return this.stylePackOptions;
    }

    @NonNull
    public String getStyleURI() {
        return this.styleURI;
    }

    public int hashCode() {
        return Objects.hash(this.styleURI, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), Float.valueOf(this.pixelRatio), this.stylePackOptions);
    }

    public Builder toBuilder() {
        return new Builder().styleURI(this.styleURI).minZoom(this.minZoom).maxZoom(this.maxZoom).pixelRatio(this.pixelRatio).stylePackOptions(this.stylePackOptions);
    }

    public String toString() {
        return "[styleURI: " + RecordUtils.fieldToString(this.styleURI) + ", minZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", stylePackOptions: " + RecordUtils.fieldToString(this.stylePackOptions) + "]";
    }

    private TilesetDescriptorOptions(@NonNull String str, byte b7, byte b8, float f7, @Nullable StylePackLoadOptions stylePackLoadOptions) {
        this.styleURI = str;
        this.minZoom = b7;
        this.maxZoom = b8;
        this.pixelRatio = f7;
        this.stylePackOptions = stylePackLoadOptions;
    }

    private TilesetDescriptorOptions(@NonNull String str, byte b7, byte b8, @Nullable StylePackLoadOptions stylePackLoadOptions) {
        this.styleURI = str;
        this.minZoom = b7;
        this.maxZoom = b8;
        this.stylePackOptions = stylePackLoadOptions;
        this.pixelRatio = 1.0f;
    }
}
