package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class CameraBoundsOptions implements Serializable {

    @Nullable
    private final CoordinateBounds bounds;

    @Nullable
    private final Double maxPitch;

    @Nullable
    private final Double maxZoom;

    @Nullable
    private final Double minPitch;

    @Nullable
    private final Double minZoom;

    public static final class Builder {

        @Nullable
        private CoordinateBounds bounds;

        @Nullable
        private Double maxPitch;

        @Nullable
        private Double maxZoom;

        @Nullable
        private Double minPitch;

        @Nullable
        private Double minZoom;

        public Builder bounds(@Nullable CoordinateBounds coordinateBounds) {
            this.bounds = coordinateBounds;
            return this;
        }

        public CameraBoundsOptions build() {
            return new CameraBoundsOptions(this.bounds, this.maxZoom, this.minZoom, this.maxPitch, this.minPitch);
        }

        public Builder maxPitch(@Nullable Double d7) {
            this.maxPitch = d7;
            return this;
        }

        public Builder maxZoom(@Nullable Double d7) {
            this.maxZoom = d7;
            return this;
        }

        public Builder minPitch(@Nullable Double d7) {
            this.minPitch = d7;
            return this;
        }

        public Builder minZoom(@Nullable Double d7) {
            this.minZoom = d7;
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
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CameraBoundsOptions cameraBoundsOptions = (CameraBoundsOptions) obj;
        return Objects.equals(this.bounds, cameraBoundsOptions.bounds) && Objects.equals(this.maxZoom, cameraBoundsOptions.maxZoom) && Objects.equals(this.minZoom, cameraBoundsOptions.minZoom) && Objects.equals(this.maxPitch, cameraBoundsOptions.maxPitch) && Objects.equals(this.minPitch, cameraBoundsOptions.minPitch);
    }

    @Nullable
    public CoordinateBounds getBounds() {
        return this.bounds;
    }

    @Nullable
    public Double getMaxPitch() {
        return this.maxPitch;
    }

    @Nullable
    public Double getMaxZoom() {
        return this.maxZoom;
    }

    @Nullable
    public Double getMinPitch() {
        return this.minPitch;
    }

    @Nullable
    public Double getMinZoom() {
        return this.minZoom;
    }

    public int hashCode() {
        return Objects.hash(this.bounds, this.maxZoom, this.minZoom, this.maxPitch, this.minPitch);
    }

    public Builder toBuilder() {
        return new Builder().bounds(this.bounds).maxZoom(this.maxZoom).minZoom(this.minZoom).maxPitch(this.maxPitch).minPitch(this.minPitch);
    }

    public String toString() {
        return "[bounds: " + RecordUtils.fieldToString(this.bounds) + ", maxZoom: " + RecordUtils.fieldToString(this.maxZoom) + ", minZoom: " + RecordUtils.fieldToString(this.minZoom) + ", maxPitch: " + RecordUtils.fieldToString(this.maxPitch) + ", minPitch: " + RecordUtils.fieldToString(this.minPitch) + "]";
    }

    private CameraBoundsOptions(@Nullable CoordinateBounds coordinateBounds, @Nullable Double d7, @Nullable Double d8, @Nullable Double d9, @Nullable Double d10) {
        this.bounds = coordinateBounds;
        this.maxZoom = d7;
        this.minZoom = d8;
        this.maxPitch = d9;
        this.minPitch = d10;
    }
}
