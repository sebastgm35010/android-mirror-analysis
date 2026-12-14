package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class MapOptions implements Serializable {

    @Nullable
    private final ConstrainMode constrainMode;

    @Nullable
    private final ContextMode contextMode;

    @Nullable
    private final Boolean crossSourceCollisions;

    @Nullable
    private final GlyphsRasterizationOptions glyphsRasterizationOptions;

    @Nullable
    private final Boolean optimizeForTerrain;

    @Nullable
    private final NorthOrientation orientation;
    private final float pixelRatio;

    @Nullable
    private final Size size;

    @Nullable
    private final ViewportMode viewportMode;

    public static final class Builder {

        @Nullable
        private ConstrainMode constrainMode;

        @Nullable
        private ContextMode contextMode;

        @Nullable
        private Boolean crossSourceCollisions;

        @Nullable
        private GlyphsRasterizationOptions glyphsRasterizationOptions;

        @Nullable
        private Boolean optimizeForTerrain;

        @Nullable
        private NorthOrientation orientation;
        private float pixelRatio = 1.0f;

        @Nullable
        private Size size;

        @Nullable
        private ViewportMode viewportMode;

        public MapOptions build() {
            return new MapOptions(this.contextMode, this.constrainMode, this.viewportMode, this.orientation, this.crossSourceCollisions, this.optimizeForTerrain, this.size, this.pixelRatio, this.glyphsRasterizationOptions);
        }

        public Builder constrainMode(@Nullable ConstrainMode constrainMode) {
            this.constrainMode = constrainMode;
            return this;
        }

        public Builder contextMode(@Nullable ContextMode contextMode) {
            this.contextMode = contextMode;
            return this;
        }

        public Builder crossSourceCollisions(@Nullable Boolean bool) {
            this.crossSourceCollisions = bool;
            return this;
        }

        public Builder glyphsRasterizationOptions(@Nullable GlyphsRasterizationOptions glyphsRasterizationOptions) {
            this.glyphsRasterizationOptions = glyphsRasterizationOptions;
            return this;
        }

        public Builder optimizeForTerrain(@Nullable Boolean bool) {
            this.optimizeForTerrain = bool;
            return this;
        }

        public Builder orientation(@Nullable NorthOrientation northOrientation) {
            this.orientation = northOrientation;
            return this;
        }

        public Builder pixelRatio(float f7) {
            this.pixelRatio = f7;
            return this;
        }

        public Builder size(@Nullable Size size) {
            this.size = size;
            return this;
        }

        public Builder viewportMode(@Nullable ViewportMode viewportMode) {
            this.viewportMode = viewportMode;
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
        if (obj == null || MapOptions.class != obj.getClass()) {
            return false;
        }
        MapOptions mapOptions = (MapOptions) obj;
        return Objects.equals(this.contextMode, mapOptions.contextMode) && Objects.equals(this.constrainMode, mapOptions.constrainMode) && Objects.equals(this.viewportMode, mapOptions.viewportMode) && Objects.equals(this.orientation, mapOptions.orientation) && Objects.equals(this.crossSourceCollisions, mapOptions.crossSourceCollisions) && Objects.equals(this.optimizeForTerrain, mapOptions.optimizeForTerrain) && Objects.equals(this.size, mapOptions.size) && Double.compare((double) this.pixelRatio, (double) mapOptions.pixelRatio) == 0 && Objects.equals(this.glyphsRasterizationOptions, mapOptions.glyphsRasterizationOptions);
    }

    @Nullable
    public ConstrainMode getConstrainMode() {
        return this.constrainMode;
    }

    @Nullable
    public ContextMode getContextMode() {
        return this.contextMode;
    }

    @Nullable
    public Boolean getCrossSourceCollisions() {
        return this.crossSourceCollisions;
    }

    @Nullable
    public GlyphsRasterizationOptions getGlyphsRasterizationOptions() {
        return this.glyphsRasterizationOptions;
    }

    @Nullable
    public Boolean getOptimizeForTerrain() {
        return this.optimizeForTerrain;
    }

    @Nullable
    public NorthOrientation getOrientation() {
        return this.orientation;
    }

    public float getPixelRatio() {
        return this.pixelRatio;
    }

    @Nullable
    public Size getSize() {
        return this.size;
    }

    @Nullable
    public ViewportMode getViewportMode() {
        return this.viewportMode;
    }

    public int hashCode() {
        return Objects.hash(this.contextMode, this.constrainMode, this.viewportMode, this.orientation, this.crossSourceCollisions, this.optimizeForTerrain, this.size, Float.valueOf(this.pixelRatio), this.glyphsRasterizationOptions);
    }

    public Builder toBuilder() {
        return new Builder().contextMode(this.contextMode).constrainMode(this.constrainMode).viewportMode(this.viewportMode).orientation(this.orientation).crossSourceCollisions(this.crossSourceCollisions).optimizeForTerrain(this.optimizeForTerrain).size(this.size).pixelRatio(this.pixelRatio).glyphsRasterizationOptions(this.glyphsRasterizationOptions);
    }

    public String toString() {
        return "[contextMode: " + RecordUtils.fieldToString(this.contextMode) + ", constrainMode: " + RecordUtils.fieldToString(this.constrainMode) + ", viewportMode: " + RecordUtils.fieldToString(this.viewportMode) + ", orientation: " + RecordUtils.fieldToString(this.orientation) + ", crossSourceCollisions: " + RecordUtils.fieldToString(this.crossSourceCollisions) + ", optimizeForTerrain: " + RecordUtils.fieldToString(this.optimizeForTerrain) + ", size: " + RecordUtils.fieldToString(this.size) + ", pixelRatio: " + RecordUtils.fieldToString(Float.valueOf(this.pixelRatio)) + ", glyphsRasterizationOptions: " + RecordUtils.fieldToString(this.glyphsRasterizationOptions) + "]";
    }

    private MapOptions(@Nullable ContextMode contextMode, @Nullable ConstrainMode constrainMode, @Nullable ViewportMode viewportMode, @Nullable NorthOrientation northOrientation, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Size size, float f7, @Nullable GlyphsRasterizationOptions glyphsRasterizationOptions) {
        this.contextMode = contextMode;
        this.constrainMode = constrainMode;
        this.viewportMode = viewportMode;
        this.orientation = northOrientation;
        this.crossSourceCollisions = bool;
        this.optimizeForTerrain = bool2;
        this.size = size;
        this.pixelRatio = f7;
        this.glyphsRasterizationOptions = glyphsRasterizationOptions;
    }

    private MapOptions(@Nullable ContextMode contextMode, @Nullable ConstrainMode constrainMode, @Nullable ViewportMode viewportMode, @Nullable NorthOrientation northOrientation, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Size size, @Nullable GlyphsRasterizationOptions glyphsRasterizationOptions) {
        this.contextMode = contextMode;
        this.constrainMode = constrainMode;
        this.viewportMode = viewportMode;
        this.orientation = northOrientation;
        this.crossSourceCollisions = bool;
        this.optimizeForTerrain = bool2;
        this.size = size;
        this.glyphsRasterizationOptions = glyphsRasterizationOptions;
        this.pixelRatio = 1.0f;
    }
}
