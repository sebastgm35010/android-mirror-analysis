package com.mapbox.maps;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewAnnotationOptions implements Serializable {

    @Nullable
    private final Boolean allowOverlap;

    @Nullable
    private final ViewAnnotationAnchor anchor;

    @Nullable
    private final String associatedFeatureId;

    @Nullable
    private final Geometry geometry;

    @Nullable
    private final Integer height;

    @Nullable
    private final Integer offsetX;

    @Nullable
    private final Integer offsetY;

    @Nullable
    private final Boolean selected;

    @Nullable
    private final Boolean visible;

    @Nullable
    private final Integer width;

    public static final class Builder {

        @Nullable
        private Boolean allowOverlap;

        @Nullable
        private ViewAnnotationAnchor anchor;

        @Nullable
        private String associatedFeatureId;

        @Nullable
        private Geometry geometry;

        @Nullable
        private Integer height;

        @Nullable
        private Integer offsetX;

        @Nullable
        private Integer offsetY;

        @Nullable
        private Boolean selected;

        @Nullable
        private Boolean visible;

        @Nullable
        private Integer width;

        public Builder allowOverlap(@Nullable Boolean bool) {
            this.allowOverlap = bool;
            return this;
        }

        public Builder anchor(@Nullable ViewAnnotationAnchor viewAnnotationAnchor) {
            this.anchor = viewAnnotationAnchor;
            return this;
        }

        public Builder associatedFeatureId(@Nullable String str) {
            this.associatedFeatureId = str;
            return this;
        }

        public ViewAnnotationOptions build() {
            return new ViewAnnotationOptions(this.geometry, this.associatedFeatureId, this.width, this.height, this.allowOverlap, this.visible, this.anchor, this.offsetX, this.offsetY, this.selected);
        }

        public Builder geometry(@Nullable Geometry geometry) {
            this.geometry = geometry;
            return this;
        }

        public Builder height(@Nullable Integer num) {
            this.height = num;
            return this;
        }

        public Builder offsetX(@Nullable Integer num) {
            this.offsetX = num;
            return this;
        }

        public Builder offsetY(@Nullable Integer num) {
            this.offsetY = num;
            return this;
        }

        public Builder selected(@Nullable Boolean bool) {
            this.selected = bool;
            return this;
        }

        public Builder visible(@Nullable Boolean bool) {
            this.visible = bool;
            return this;
        }

        public Builder width(@Nullable Integer num) {
            this.width = num;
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
        if (obj == null || ViewAnnotationOptions.class != obj.getClass()) {
            return false;
        }
        ViewAnnotationOptions viewAnnotationOptions = (ViewAnnotationOptions) obj;
        return Objects.equals(this.geometry, viewAnnotationOptions.geometry) && Objects.equals(this.associatedFeatureId, viewAnnotationOptions.associatedFeatureId) && Objects.equals(this.width, viewAnnotationOptions.width) && Objects.equals(this.height, viewAnnotationOptions.height) && Objects.equals(this.allowOverlap, viewAnnotationOptions.allowOverlap) && Objects.equals(this.visible, viewAnnotationOptions.visible) && Objects.equals(this.anchor, viewAnnotationOptions.anchor) && Objects.equals(this.offsetX, viewAnnotationOptions.offsetX) && Objects.equals(this.offsetY, viewAnnotationOptions.offsetY) && Objects.equals(this.selected, viewAnnotationOptions.selected);
    }

    @Nullable
    public Boolean getAllowOverlap() {
        return this.allowOverlap;
    }

    @Nullable
    public ViewAnnotationAnchor getAnchor() {
        return this.anchor;
    }

    @Nullable
    public String getAssociatedFeatureId() {
        return this.associatedFeatureId;
    }

    @Nullable
    public Geometry getGeometry() {
        return this.geometry;
    }

    @Nullable
    public Integer getHeight() {
        return this.height;
    }

    @Nullable
    public Integer getOffsetX() {
        return this.offsetX;
    }

    @Nullable
    public Integer getOffsetY() {
        return this.offsetY;
    }

    @Nullable
    public Boolean getSelected() {
        return this.selected;
    }

    @Nullable
    public Boolean getVisible() {
        return this.visible;
    }

    @Nullable
    public Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Objects.hash(this.geometry, this.associatedFeatureId, this.width, this.height, this.allowOverlap, this.visible, this.anchor, this.offsetX, this.offsetY, this.selected);
    }

    public Builder toBuilder() {
        return new Builder().geometry(this.geometry).associatedFeatureId(this.associatedFeatureId).width(this.width).height(this.height).allowOverlap(this.allowOverlap).visible(this.visible).anchor(this.anchor).offsetX(this.offsetX).offsetY(this.offsetY).selected(this.selected);
    }

    public String toString() {
        return "[geometry: " + RecordUtils.fieldToString(this.geometry) + ", associatedFeatureId: " + RecordUtils.fieldToString(this.associatedFeatureId) + ", width: " + RecordUtils.fieldToString(this.width) + ", height: " + RecordUtils.fieldToString(this.height) + ", allowOverlap: " + RecordUtils.fieldToString(this.allowOverlap) + ", visible: " + RecordUtils.fieldToString(this.visible) + ", anchor: " + RecordUtils.fieldToString(this.anchor) + ", offsetX: " + RecordUtils.fieldToString(this.offsetX) + ", offsetY: " + RecordUtils.fieldToString(this.offsetY) + ", selected: " + RecordUtils.fieldToString(this.selected) + "]";
    }

    private ViewAnnotationOptions(@Nullable Geometry geometry, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable ViewAnnotationAnchor viewAnnotationAnchor, @Nullable Integer num3, @Nullable Integer num4, @Nullable Boolean bool3) {
        this.geometry = geometry;
        this.associatedFeatureId = str;
        this.width = num;
        this.height = num2;
        this.allowOverlap = bool;
        this.visible = bool2;
        this.anchor = viewAnnotationAnchor;
        this.offsetX = num3;
        this.offsetY = num4;
        this.selected = bool3;
    }
}
