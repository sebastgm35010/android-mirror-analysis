package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class CustomGeometrySourceOptions implements Serializable {

    @NonNull
    private final CancelTileFunctionCallback cancelTileFunction;

    @NonNull
    private final FetchTileFunctionCallback fetchTileFunction;
    private final byte maxZoom;
    private final byte minZoom;

    @NonNull
    private final TileOptions tileOptions;

    public static final class Builder {

        @NonNull
        private CancelTileFunctionCallback cancelTileFunction;

        @NonNull
        private FetchTileFunctionCallback fetchTileFunction;

        @NonNull
        private TileOptions tileOptions;
        private byte minZoom = 0;
        private byte maxZoom = 18;

        public CustomGeometrySourceOptions build() {
            if (this.fetchTileFunction == null) {
                throw new NullPointerException("fetchTileFunction shouldn't be null");
            }
            if (this.cancelTileFunction == null) {
                throw new NullPointerException("cancelTileFunction shouldn't be null");
            }
            if (this.tileOptions != null) {
                return new CustomGeometrySourceOptions(this.fetchTileFunction, this.cancelTileFunction, this.minZoom, this.maxZoom, this.tileOptions);
            }
            throw new NullPointerException("tileOptions shouldn't be null");
        }

        public Builder cancelTileFunction(@NonNull CancelTileFunctionCallback cancelTileFunctionCallback) {
            this.cancelTileFunction = cancelTileFunctionCallback;
            return this;
        }

        public Builder fetchTileFunction(@NonNull FetchTileFunctionCallback fetchTileFunctionCallback) {
            this.fetchTileFunction = fetchTileFunctionCallback;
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

        public Builder tileOptions(@NonNull TileOptions tileOptions) {
            this.tileOptions = tileOptions;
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
        if (obj == null || CustomGeometrySourceOptions.class != obj.getClass()) {
            return false;
        }
        CustomGeometrySourceOptions customGeometrySourceOptions = (CustomGeometrySourceOptions) obj;
        return Objects.equals(this.fetchTileFunction, customGeometrySourceOptions.fetchTileFunction) && Objects.equals(this.cancelTileFunction, customGeometrySourceOptions.cancelTileFunction) && this.minZoom == customGeometrySourceOptions.minZoom && this.maxZoom == customGeometrySourceOptions.maxZoom && Objects.equals(this.tileOptions, customGeometrySourceOptions.tileOptions);
    }

    @NonNull
    public CancelTileFunctionCallback getCancelTileFunction() {
        return this.cancelTileFunction;
    }

    @NonNull
    public FetchTileFunctionCallback getFetchTileFunction() {
        return this.fetchTileFunction;
    }

    public byte getMaxZoom() {
        return this.maxZoom;
    }

    public byte getMinZoom() {
        return this.minZoom;
    }

    @NonNull
    public TileOptions getTileOptions() {
        return this.tileOptions;
    }

    public int hashCode() {
        return Objects.hash(this.fetchTileFunction, this.cancelTileFunction, Byte.valueOf(this.minZoom), Byte.valueOf(this.maxZoom), this.tileOptions);
    }

    public Builder toBuilder() {
        return new Builder().fetchTileFunction(this.fetchTileFunction).cancelTileFunction(this.cancelTileFunction).minZoom(this.minZoom).maxZoom(this.maxZoom).tileOptions(this.tileOptions);
    }

    public String toString() {
        return "[fetchTileFunction: " + RecordUtils.fieldToString(this.fetchTileFunction) + ", cancelTileFunction: " + RecordUtils.fieldToString(this.cancelTileFunction) + ", minZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Byte.valueOf(this.maxZoom)) + ", tileOptions: " + RecordUtils.fieldToString(this.tileOptions) + "]";
    }

    private CustomGeometrySourceOptions(@NonNull FetchTileFunctionCallback fetchTileFunctionCallback, @NonNull CancelTileFunctionCallback cancelTileFunctionCallback, byte b7, byte b8, @NonNull TileOptions tileOptions) {
        this.fetchTileFunction = fetchTileFunctionCallback;
        this.cancelTileFunction = cancelTileFunctionCallback;
        this.minZoom = b7;
        this.maxZoom = b8;
        this.tileOptions = tileOptions;
    }

    private CustomGeometrySourceOptions(@NonNull FetchTileFunctionCallback fetchTileFunctionCallback, @NonNull CancelTileFunctionCallback cancelTileFunctionCallback, @NonNull TileOptions tileOptions) {
        this.fetchTileFunction = fetchTileFunctionCallback;
        this.cancelTileFunction = cancelTileFunctionCallback;
        this.tileOptions = tileOptions;
        this.minZoom = (byte) 0;
        this.maxZoom = (byte) 18;
    }
}
