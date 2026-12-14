package com.mapbox.maps.plugin.annotation.generated;

import androidx.annotation.ColorInt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import com.mapbox.maps.MapboxAnnotationException;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationManager;
import com.mapbox.maps.plugin.annotation.AnnotationOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 82\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0004J8\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2&\u0010#\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030$H\u0016J\b\u0010%\u001a\u0004\u0018\u00010\u0006J\u0006\u0010&\u001a\u00020\u001fJ\b\u0010'\u001a\u0004\u0018\u00010\u0002J\u0012\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0)J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0006J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u001fJ\u0010\u0010/\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u000200J\u000e\u0010/\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u00101\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u00102\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u000200J\u000e\u00102\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u00103\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u00104\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u000eJ\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0002J\u001a\u00106\u001a\u00020\u00002\u0012\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0)R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\n\"\u0004\b\u0016\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\fR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationOptions;", "Lcom/mapbox/maps/plugin/annotation/AnnotationOptions;", "Lcom/mapbox/geojson/Polygon;", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotation;", "()V", "data", "Lcom/google/gson/JsonElement;", "fillColor", "", "getFillColor", "()Ljava/lang/String;", "setFillColor", "(Ljava/lang/String;)V", "fillOpacity", "", "getFillOpacity", "()Ljava/lang/Double;", "setFillOpacity", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "fillOutlineColor", "getFillOutlineColor", "setFillOutlineColor", "fillPattern", "getFillPattern", "setFillPattern", "fillSortKey", "getFillSortKey", "setFillSortKey", "geometry", "isDraggable", "", "build", "id", "", "annotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "getData", "getDraggable", "getGeometry", "getPoints", "", "Lcom/mapbox/geojson/Point;", "withData", "jsonElement", "withDraggable", "draggable", "withFillColor", "", "withFillOpacity", "withFillOutlineColor", "withFillPattern", "withFillSortKey", "withGeometry", "withPoints", "points", "Companion", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PolygonAnnotationOptions implements AnnotationOptions<Polygon, PolygonAnnotation> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PROPERTY_FILL_COLOR = "fill-color";

    @NotNull
    public static final String PROPERTY_FILL_OPACITY = "fill-opacity";

    @NotNull
    public static final String PROPERTY_FILL_OUTLINE_COLOR = "fill-outline-color";

    @NotNull
    public static final String PROPERTY_FILL_PATTERN = "fill-pattern";

    @NotNull
    public static final String PROPERTY_FILL_SORT_KEY = "fill-sort-key";

    @NotNull
    private static final String PROPERTY_IS_DRAGGABLE = "is-draggable";

    @Nullable
    private JsonElement data;

    @Nullable
    private String fillColor;

    @Nullable
    private Double fillOpacity;

    @Nullable
    private String fillOutlineColor;

    @Nullable
    private String fillPattern;

    @Nullable
    private Double fillSortKey;

    @Nullable
    private Polygon geometry;
    private boolean isDraggable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationOptions$Companion;", "", "()V", "PROPERTY_FILL_COLOR", "", "PROPERTY_FILL_OPACITY", "PROPERTY_FILL_OUTLINE_COLOR", "PROPERTY_FILL_PATTERN", "PROPERTY_FILL_SORT_KEY", "PROPERTY_IS_DRAGGABLE", "fromFeature", "Lcom/mapbox/maps/plugin/annotation/generated/PolygonAnnotationOptions;", "feature", "Lcom/mapbox/geojson/Feature;", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final PolygonAnnotationOptions fromFeature(@NotNull Feature feature) {
            Intrinsics.j(feature, "feature");
            if (feature.geometry() == null) {
                throw new MapboxAnnotationException("geometry field is required");
            }
            if (!(feature.geometry() instanceof Polygon)) {
                return null;
            }
            PolygonAnnotationOptions polygonAnnotationOptions = new PolygonAnnotationOptions();
            Geometry geometry = feature.geometry();
            if (geometry == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Polygon");
            }
            polygonAnnotationOptions.geometry = (Polygon) geometry;
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY)) {
                polygonAnnotationOptions.setFillSortKey(Double.valueOf(feature.getProperty(PolygonAnnotationOptions.PROPERTY_FILL_SORT_KEY).getAsDouble()));
            }
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_FILL_COLOR)) {
                polygonAnnotationOptions.setFillColor(feature.getProperty(PolygonAnnotationOptions.PROPERTY_FILL_COLOR).getAsString());
            }
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY)) {
                polygonAnnotationOptions.setFillOpacity(Double.valueOf(feature.getProperty(PolygonAnnotationOptions.PROPERTY_FILL_OPACITY).getAsDouble()));
            }
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR)) {
                polygonAnnotationOptions.setFillOutlineColor(feature.getProperty(PolygonAnnotationOptions.PROPERTY_FILL_OUTLINE_COLOR).getAsString());
            }
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN)) {
                polygonAnnotationOptions.setFillPattern(feature.getProperty(PolygonAnnotationOptions.PROPERTY_FILL_PATTERN).getAsString());
            }
            if (feature.hasProperty(PolygonAnnotationOptions.PROPERTY_IS_DRAGGABLE)) {
                polygonAnnotationOptions.isDraggable = feature.getProperty(PolygonAnnotationOptions.PROPERTY_IS_DRAGGABLE).getAsBoolean();
            }
            return polygonAnnotationOptions;
        }

        private Companion() {
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    public /* bridge */ /* synthetic */ Annotation build(long j7, AnnotationManager annotationManager) {
        return build(j7, (AnnotationManager<Polygon, PolygonAnnotation, ?, ?, ?, ?, ?>) annotationManager);
    }

    @Nullable
    public final JsonElement getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: getDraggable, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    @Nullable
    public final String getFillColor() {
        return this.fillColor;
    }

    @Nullable
    public final Double getFillOpacity() {
        return this.fillOpacity;
    }

    @Nullable
    public final String getFillOutlineColor() {
        return this.fillOutlineColor;
    }

    @Nullable
    public final String getFillPattern() {
        return this.fillPattern;
    }

    @Nullable
    public final Double getFillSortKey() {
        return this.fillSortKey;
    }

    @Nullable
    public final Polygon getGeometry() {
        return this.geometry;
    }

    @NotNull
    public final List<List<Point>> getPoints() {
        Polygon polygon = this.geometry;
        List<List<Point>> listCoordinates = polygon == null ? null : polygon.coordinates();
        if (listCoordinates != null) {
            return listCoordinates;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.List<com.mapbox.geojson.Point>>");
    }

    public final void setFillColor(@Nullable String str) {
        this.fillColor = str;
    }

    public final void setFillOpacity(@Nullable Double d7) {
        this.fillOpacity = d7;
    }

    public final void setFillOutlineColor(@Nullable String str) {
        this.fillOutlineColor = str;
    }

    public final void setFillPattern(@Nullable String str) {
        this.fillPattern = str;
    }

    public final void setFillSortKey(@Nullable Double d7) {
        this.fillSortKey = d7;
    }

    @NotNull
    public final PolygonAnnotationOptions withData(@NotNull JsonElement jsonElement) {
        Intrinsics.j(jsonElement, "jsonElement");
        this.data = jsonElement;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withDraggable(boolean draggable) {
        this.isDraggable = draggable;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillColor(@NotNull String fillColor) {
        Intrinsics.j(fillColor, "fillColor");
        this.fillColor = fillColor;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillOpacity(double fillOpacity) {
        this.fillOpacity = Double.valueOf(fillOpacity);
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillOutlineColor(@NotNull String fillOutlineColor) {
        Intrinsics.j(fillOutlineColor, "fillOutlineColor");
        this.fillOutlineColor = fillOutlineColor;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillPattern(@NotNull String fillPattern) {
        Intrinsics.j(fillPattern, "fillPattern");
        this.fillPattern = fillPattern;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillSortKey(double fillSortKey) {
        this.fillSortKey = Double.valueOf(fillSortKey);
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withGeometry(@NotNull Polygon geometry) {
        Intrinsics.j(geometry, "geometry");
        this.geometry = geometry;
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withPoints(@NotNull List<? extends List<Point>> points) {
        Intrinsics.j(points, "points");
        this.geometry = Polygon.fromLngLats((List<List<Point>>) points);
        return this;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    @NotNull
    public PolygonAnnotation build(long id, @NotNull AnnotationManager<Polygon, PolygonAnnotation, ?, ?, ?, ?, ?> annotationManager) {
        Intrinsics.j(annotationManager, "annotationManager");
        if (this.geometry == null) {
            throw new MapboxAnnotationException("geometry field is required");
        }
        JsonObject jsonObject = new JsonObject();
        Double d7 = this.fillSortKey;
        if (d7 != null) {
            jsonObject.addProperty(PROPERTY_FILL_SORT_KEY, Double.valueOf(d7.doubleValue()));
        }
        String str = this.fillColor;
        if (str != null) {
            jsonObject.addProperty(PROPERTY_FILL_COLOR, str);
        }
        Double d8 = this.fillOpacity;
        if (d8 != null) {
            jsonObject.addProperty(PROPERTY_FILL_OPACITY, Double.valueOf(d8.doubleValue()));
        }
        String str2 = this.fillOutlineColor;
        if (str2 != null) {
            jsonObject.addProperty(PROPERTY_FILL_OUTLINE_COLOR, str2);
        }
        String str3 = this.fillPattern;
        if (str3 != null) {
            jsonObject.addProperty(PROPERTY_FILL_PATTERN, str3);
        }
        Polygon polygon = this.geometry;
        Intrinsics.g(polygon);
        PolygonAnnotation polygonAnnotation = new PolygonAnnotation(id, annotationManager, jsonObject, polygon);
        polygonAnnotation.setDraggable(this.isDraggable);
        polygonAnnotation.setData(this.data);
        return polygonAnnotation;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillColor(@ColorInt int fillColor) {
        this.fillColor = ColorUtils.INSTANCE.colorToRgbaString(fillColor);
        return this;
    }

    @NotNull
    public final PolygonAnnotationOptions withFillOutlineColor(@ColorInt int fillOutlineColor) {
        this.fillOutlineColor = ColorUtils.INSTANCE.colorToRgbaString(fillOutlineColor);
        return this;
    }
}
