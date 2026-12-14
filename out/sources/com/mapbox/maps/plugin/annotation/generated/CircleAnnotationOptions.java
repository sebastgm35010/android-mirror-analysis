package com.mapbox.maps.plugin.annotation.generated;

import androidx.annotation.ColorInt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxAnnotationException;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationManager;
import com.mapbox.maps.plugin.annotation.AnnotationOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 B2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001BB\u0005¢\u0006\u0002\u0010\u0004J8\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+2&\u0010,\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030-H\u0016J\b\u0010.\u001a\u0004\u0018\u00010%J\u0006\u0010/\u001a\u00020(J\b\u00100\u001a\u0004\u0018\u00010\u0002J\b\u00101\u001a\u0004\u0018\u00010\u0002J\u000e\u00102\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u00103\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u000204J\u000e\u00103\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0006J\u000e\u00106\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006J\u000e\u00107\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u00108\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u000204J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\rJ\u000e\u00109\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0006J\u000e\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020%J\u000e\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020(J\u000e\u0010?\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0002J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0002R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\nR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR\u001e\u0010!\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\nR\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/CircleAnnotationOptions;", "Lcom/mapbox/maps/plugin/annotation/AnnotationOptions;", "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/maps/plugin/annotation/generated/CircleAnnotation;", "()V", "circleBlur", "", "getCircleBlur", "()Ljava/lang/Double;", "setCircleBlur", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "circleColor", "", "getCircleColor", "()Ljava/lang/String;", "setCircleColor", "(Ljava/lang/String;)V", "circleOpacity", "getCircleOpacity", "setCircleOpacity", "circleRadius", "getCircleRadius", "setCircleRadius", "circleSortKey", "getCircleSortKey", "setCircleSortKey", "circleStrokeColor", "getCircleStrokeColor", "setCircleStrokeColor", "circleStrokeOpacity", "getCircleStrokeOpacity", "setCircleStrokeOpacity", "circleStrokeWidth", "getCircleStrokeWidth", "setCircleStrokeWidth", "data", "Lcom/google/gson/JsonElement;", "geometry", "isDraggable", "", "build", "id", "", "annotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "getData", "getDraggable", "getGeometry", "getPoint", "withCircleBlur", "withCircleColor", "", "withCircleOpacity", "withCircleRadius", "withCircleSortKey", "withCircleStrokeColor", "withCircleStrokeOpacity", "withCircleStrokeWidth", "withData", "jsonElement", "withDraggable", "draggable", "withGeometry", "withPoint", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Companion", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CircleAnnotationOptions implements AnnotationOptions<Point, CircleAnnotation> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String PROPERTY_CIRCLE_BLUR = "circle-blur";

    @NotNull
    public static final String PROPERTY_CIRCLE_COLOR = "circle-color";

    @NotNull
    public static final String PROPERTY_CIRCLE_OPACITY = "circle-opacity";

    @NotNull
    public static final String PROPERTY_CIRCLE_RADIUS = "circle-radius";

    @NotNull
    public static final String PROPERTY_CIRCLE_SORT_KEY = "circle-sort-key";

    @NotNull
    public static final String PROPERTY_CIRCLE_STROKE_COLOR = "circle-stroke-color";

    @NotNull
    public static final String PROPERTY_CIRCLE_STROKE_OPACITY = "circle-stroke-opacity";

    @NotNull
    public static final String PROPERTY_CIRCLE_STROKE_WIDTH = "circle-stroke-width";

    @NotNull
    private static final String PROPERTY_IS_DRAGGABLE = "is-draggable";

    @Nullable
    private Double circleBlur;

    @Nullable
    private String circleColor;

    @Nullable
    private Double circleOpacity;

    @Nullable
    private Double circleRadius;

    @Nullable
    private Double circleSortKey;

    @Nullable
    private String circleStrokeColor;

    @Nullable
    private Double circleStrokeOpacity;

    @Nullable
    private Double circleStrokeWidth;

    @Nullable
    private JsonElement data;

    @Nullable
    private Point geometry;
    private boolean isDraggable;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/CircleAnnotationOptions$Companion;", "", "()V", "PROPERTY_CIRCLE_BLUR", "", "PROPERTY_CIRCLE_COLOR", "PROPERTY_CIRCLE_OPACITY", "PROPERTY_CIRCLE_RADIUS", "PROPERTY_CIRCLE_SORT_KEY", "PROPERTY_CIRCLE_STROKE_COLOR", "PROPERTY_CIRCLE_STROKE_OPACITY", "PROPERTY_CIRCLE_STROKE_WIDTH", "PROPERTY_IS_DRAGGABLE", "fromFeature", "Lcom/mapbox/maps/plugin/annotation/generated/CircleAnnotationOptions;", "feature", "Lcom/mapbox/geojson/Feature;", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final CircleAnnotationOptions fromFeature(@NotNull Feature feature) {
            Intrinsics.j(feature, "feature");
            if (feature.geometry() == null) {
                throw new MapboxAnnotationException("geometry field is required");
            }
            if (!(feature.geometry() instanceof Point)) {
                return null;
            }
            CircleAnnotationOptions circleAnnotationOptions = new CircleAnnotationOptions();
            Geometry geometry = feature.geometry();
            if (geometry == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.Point");
            }
            circleAnnotationOptions.geometry = (Point) geometry;
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY)) {
                circleAnnotationOptions.setCircleSortKey(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR)) {
                circleAnnotationOptions.setCircleBlur(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR)) {
                circleAnnotationOptions.setCircleColor(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR).getAsString());
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY)) {
                circleAnnotationOptions.setCircleOpacity(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS)) {
                circleAnnotationOptions.setCircleRadius(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR)) {
                circleAnnotationOptions.setCircleStrokeColor(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR).getAsString());
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY)) {
                circleAnnotationOptions.setCircleStrokeOpacity(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH)) {
                circleAnnotationOptions.setCircleStrokeWidth(Double.valueOf(feature.getProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH).getAsDouble()));
            }
            if (feature.hasProperty(CircleAnnotationOptions.PROPERTY_IS_DRAGGABLE)) {
                circleAnnotationOptions.isDraggable = feature.getProperty(CircleAnnotationOptions.PROPERTY_IS_DRAGGABLE).getAsBoolean();
            }
            return circleAnnotationOptions;
        }

        private Companion() {
        }
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    public /* bridge */ /* synthetic */ Annotation build(long j7, AnnotationManager annotationManager) {
        return build(j7, (AnnotationManager<Point, CircleAnnotation, ?, ?, ?, ?, ?>) annotationManager);
    }

    @Nullable
    public final Double getCircleBlur() {
        return this.circleBlur;
    }

    @Nullable
    public final String getCircleColor() {
        return this.circleColor;
    }

    @Nullable
    public final Double getCircleOpacity() {
        return this.circleOpacity;
    }

    @Nullable
    public final Double getCircleRadius() {
        return this.circleRadius;
    }

    @Nullable
    public final Double getCircleSortKey() {
        return this.circleSortKey;
    }

    @Nullable
    public final String getCircleStrokeColor() {
        return this.circleStrokeColor;
    }

    @Nullable
    public final Double getCircleStrokeOpacity() {
        return this.circleStrokeOpacity;
    }

    @Nullable
    public final Double getCircleStrokeWidth() {
        return this.circleStrokeWidth;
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
    public final Point getGeometry() {
        return this.geometry;
    }

    @Nullable
    public final Point getPoint() {
        return this.geometry;
    }

    public final void setCircleBlur(@Nullable Double d7) {
        this.circleBlur = d7;
    }

    public final void setCircleColor(@Nullable String str) {
        this.circleColor = str;
    }

    public final void setCircleOpacity(@Nullable Double d7) {
        this.circleOpacity = d7;
    }

    public final void setCircleRadius(@Nullable Double d7) {
        this.circleRadius = d7;
    }

    public final void setCircleSortKey(@Nullable Double d7) {
        this.circleSortKey = d7;
    }

    public final void setCircleStrokeColor(@Nullable String str) {
        this.circleStrokeColor = str;
    }

    public final void setCircleStrokeOpacity(@Nullable Double d7) {
        this.circleStrokeOpacity = d7;
    }

    public final void setCircleStrokeWidth(@Nullable Double d7) {
        this.circleStrokeWidth = d7;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleBlur(double circleBlur) {
        this.circleBlur = Double.valueOf(circleBlur);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleColor(@NotNull String circleColor) {
        Intrinsics.j(circleColor, "circleColor");
        this.circleColor = circleColor;
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleOpacity(double circleOpacity) {
        this.circleOpacity = Double.valueOf(circleOpacity);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleRadius(double circleRadius) {
        this.circleRadius = Double.valueOf(circleRadius);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleSortKey(double circleSortKey) {
        this.circleSortKey = Double.valueOf(circleSortKey);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleStrokeColor(@NotNull String circleStrokeColor) {
        Intrinsics.j(circleStrokeColor, "circleStrokeColor");
        this.circleStrokeColor = circleStrokeColor;
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleStrokeOpacity(double circleStrokeOpacity) {
        this.circleStrokeOpacity = Double.valueOf(circleStrokeOpacity);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleStrokeWidth(double circleStrokeWidth) {
        this.circleStrokeWidth = Double.valueOf(circleStrokeWidth);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withData(@NotNull JsonElement jsonElement) {
        Intrinsics.j(jsonElement, "jsonElement");
        this.data = jsonElement;
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withDraggable(boolean draggable) {
        this.isDraggable = draggable;
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withGeometry(@NotNull Point geometry) {
        Intrinsics.j(geometry, "geometry");
        this.geometry = geometry;
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withPoint(@NotNull Point point) {
        Intrinsics.j(point, "point");
        this.geometry = point;
        return this;
    }

    @Override // com.mapbox.maps.plugin.annotation.AnnotationOptions
    @NotNull
    public CircleAnnotation build(long id, @NotNull AnnotationManager<Point, CircleAnnotation, ?, ?, ?, ?, ?> annotationManager) {
        Intrinsics.j(annotationManager, "annotationManager");
        if (this.geometry == null) {
            throw new MapboxAnnotationException("geometry field is required");
        }
        JsonObject jsonObject = new JsonObject();
        Double d7 = this.circleSortKey;
        if (d7 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_SORT_KEY, Double.valueOf(d7.doubleValue()));
        }
        Double d8 = this.circleBlur;
        if (d8 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_BLUR, Double.valueOf(d8.doubleValue()));
        }
        String str = this.circleColor;
        if (str != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_COLOR, str);
        }
        Double d9 = this.circleOpacity;
        if (d9 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_OPACITY, Double.valueOf(d9.doubleValue()));
        }
        Double d10 = this.circleRadius;
        if (d10 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_RADIUS, Double.valueOf(d10.doubleValue()));
        }
        String str2 = this.circleStrokeColor;
        if (str2 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_STROKE_COLOR, str2);
        }
        Double d11 = this.circleStrokeOpacity;
        if (d11 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_STROKE_OPACITY, Double.valueOf(d11.doubleValue()));
        }
        Double d12 = this.circleStrokeWidth;
        if (d12 != null) {
            jsonObject.addProperty(PROPERTY_CIRCLE_STROKE_WIDTH, Double.valueOf(d12.doubleValue()));
        }
        Point point = this.geometry;
        Intrinsics.g(point);
        CircleAnnotation circleAnnotation = new CircleAnnotation(id, annotationManager, jsonObject, point);
        circleAnnotation.setDraggable(this.isDraggable);
        circleAnnotation.setData(this.data);
        return circleAnnotation;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleColor(@ColorInt int circleColor) {
        this.circleColor = ColorUtils.INSTANCE.colorToRgbaString(circleColor);
        return this;
    }

    @NotNull
    public final CircleAnnotationOptions withCircleStrokeColor(@ColorInt int circleStrokeColor) {
        this.circleStrokeColor = ColorUtils.INSTANCE.colorToRgbaString(circleStrokeColor);
        return this;
    }
}
