package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class OfflineRegionGeometryDefinition implements Serializable {

    @NonNull
    private final Geometry geometry;

    @NonNull
    private final GlyphsRasterizationMode glyphsRasterizationMode;
    private final double maxZoom;
    private final double minZoom;
    private final float pixelRatio;

    @NonNull
    private final String styleURL;

    public static final class Builder {

        @NonNull
        private Geometry geometry;

        @NonNull
        private GlyphsRasterizationMode glyphsRasterizationMode;
        private double maxZoom;
        private double minZoom;
        private float pixelRatio;

        @NonNull
        private String styleURL;

        public OfflineRegionGeometryDefinition build() {
            if (this.styleURL == null) {
                throw new NullPointerException("styleURL shouldn't be null");
            }
            if (this.geometry == null) {
                throw new NullPointerException("geometry shouldn't be null");
            }
            if (this.glyphsRasterizationMode != null) {
                return new OfflineRegionGeometryDefinition(this.styleURL, this.geometry, this.minZoom, this.maxZoom, this.pixelRatio, this.glyphsRasterizationMode);
            }
            throw new NullPointerException("glyphsRasterizationMode shouldn't be null");
        }

        public Builder geometry(@NonNull Geometry geometry) {
            this.geometry = geometry;
            return this;
        }

        public Builder glyphsRasterizationMode(@NonNull GlyphsRasterizationMode glyphsRasterizationMode) {
            this.glyphsRasterizationMode = glyphsRasterizationMode;
            return this;
        }

        public Builder maxZoom(double d7) {
            this.maxZoom = d7;
            return this;
        }

        public Builder minZoom(double d7) {
            this.minZoom = d7;
            return this;
        }

        public Builder pixelRatio(float f7) {
            this.pixelRatio = f7;
            return this;
        }

        public Builder styleURL(@NonNull String str) {
            this.styleURL = str;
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
        if (obj == null || OfflineRegionGeometryDefinition.class != obj.getClass()) {
            return false;
        }
        OfflineRegionGeometryDefinition offlineRegionGeometryDefinition = (OfflineRegionGeometryDefinition) obj;
        return Objects.equals(this.styleURL, offlineRegionGeometryDefinition.styleURL) && Objects.equals(this.geometry, offlineRegionGeometryDefinition.geometry) && Double.compare(this.minZoom, offlineRegionGeometryDefinition.minZoom) == 0 && Double.compare(this.maxZoom, offlineRegionGeometryDefinition.maxZoom) == 0 && Double.compare((double) this.pixelRatio, (double) offlineRegionGeometryDefinition.pixelRatio) == 0 && Objects.equals(this.glyphsRasterizationMode, offlineRegionGeometryDefinition.glyphsRasterizationMode);
    }

    @NonNull
    public Geometry getGeometry() {
        return this.geometry;
    }

    @NonNull
    public GlyphsRasterizationMode getGlyphsRasterizationMode() {
        return this.glyphsRasterizationMode;
    }

    public double getMaxZoom() {
        return this.maxZoom;
    }

    public double getMinZoom() {
        return this.minZoom;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    @NonNull
    public String getStyleURL() {
        return this.styleURL;
    }

    public int hashCode() {
        return Objects.hash(this.styleURL, this.geometry, Double.valueOf(this.minZoom), Double.valueOf(this.maxZoom), Float.valueOf(this.pixelRatio), this.glyphsRasterizationMode);
    }

    public Builder toBuilder() {
        return new Builder().styleURL(this.styleURL).geometry(this.geometry).minZoom(this.minZoom).maxZoom(this.maxZoom).pixelRatio(this.pixelRatio).glyphsRasterizationMode(this.glyphsRasterizationMode);
    }

    public String toString() {
        return "[styleURL: " + RecordUtils.fieldToString(this.styleURL) + ", geometry: " + RecordUtils.fieldToString(this.geometry) + ", minZoom: " + RecordUtils.fieldToString(Double.valueOf(this.minZoom)) + ", maxZoom: " + RecordUtils.fieldToString(Double.valueOf(this.maxZoom)) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", glyphsRasterizationMode: " + RecordUtils.fieldToString(this.glyphsRasterizationMode) + "]";
    }

    private OfflineRegionGeometryDefinition(@NonNull String str, @NonNull Geometry geometry, double d7, double d8, float f7, @NonNull GlyphsRasterizationMode glyphsRasterizationMode) {
        this.styleURL = str;
        this.geometry = geometry;
        this.minZoom = d7;
        this.maxZoom = d8;
        this.pixelRatio = f7;
        this.glyphsRasterizationMode = glyphsRasterizationMode;
    }
}
