package com.mapbox.maps.plugin.annotation.generated;

import androidx.annotation.ColorInt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationManager;
import com.mapbox.maps.plugin.annotation.AnnotationType;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001ABE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0002\u0010\nJ\u001a\u00108\u001a\u0004\u0018\u00010\u00022\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020@H\u0016R.\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00128G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R(\u0010!\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R(\u0010$\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R*\u0010'\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00128G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R(\u0010*\u001a\u0004\u0018\u00010\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR(\u0010-\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011R(\u00100\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u0011R$\u00103\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006B"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/CircleAnnotation;", "Lcom/mapbox/maps/plugin/annotation/Annotation;", "Lcom/mapbox/geojson/Point;", "id", "", "annotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "jsonObject", "Lcom/google/gson/JsonObject;", "geometry", "(JLcom/mapbox/maps/plugin/annotation/AnnotationManager;Lcom/google/gson/JsonObject;Lcom/mapbox/geojson/Point;)V", EasyDriveProp.VALUE, "", "circleBlur", "getCircleBlur", "()Ljava/lang/Double;", "setCircleBlur", "(Ljava/lang/Double;)V", "", "circleColorInt", "getCircleColorInt", "()Ljava/lang/Integer;", "setCircleColorInt", "(Ljava/lang/Integer;)V", "", "circleColorString", "getCircleColorString", "()Ljava/lang/String;", "setCircleColorString", "(Ljava/lang/String;)V", "circleOpacity", "getCircleOpacity", "setCircleOpacity", "circleRadius", "getCircleRadius", "setCircleRadius", "circleSortKey", "getCircleSortKey", "setCircleSortKey", "circleStrokeColorInt", "getCircleStrokeColorInt", "setCircleStrokeColorInt", "circleStrokeColorString", "getCircleStrokeColorString", "setCircleStrokeColorString", "circleStrokeOpacity", "getCircleStrokeOpacity", "setCircleStrokeOpacity", "circleStrokeWidth", "getCircleStrokeWidth", "setCircleStrokeWidth", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "getPoint", "()Lcom/mapbox/geojson/Point;", "setPoint", "(Lcom/mapbox/geojson/Point;)V", "getOffsetGeometry", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "moveDistancesObject", "Lcom/mapbox/android/gestures/MoveDistancesObject;", "getType", "Lcom/mapbox/maps/plugin/annotation/AnnotationType;", "setUsedDataDrivenProperties", "", "Companion", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CircleAnnotation extends Annotation<Point> {

    @NotNull
    public static final String ID_KEY = "CircleAnnotation";

    @NotNull
    private final AnnotationManager<Point, CircleAnnotation, ?, ?, ?, ?, ?> annotationManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleAnnotation(long j7, @NotNull AnnotationManager<Point, CircleAnnotation, ?, ?, ?, ?, ?> annotationManager, @NotNull JsonObject jsonObject, @NotNull Point geometry) {
        super(j7, jsonObject, geometry);
        Intrinsics.j(annotationManager, "annotationManager");
        Intrinsics.j(jsonObject, "jsonObject");
        Intrinsics.j(geometry, "geometry");
        this.annotationManager = annotationManager;
        jsonObject.addProperty(ID_KEY, Long.valueOf(j7));
    }

    @Nullable
    public final Double getCircleBlur() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @ColorInt
    @Nullable
    public final Integer getCircleColorInt() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR);
        if (jsonElement == null) {
            return null;
        }
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        Integer numRgbaToColor = colorUtils.rgbaToColor(asString);
        if (numRgbaToColor == null) {
            return null;
        }
        return Integer.valueOf(numRgbaToColor.intValue());
    }

    @Nullable
    public final String getCircleColorString() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsString().toString();
    }

    @Nullable
    public final Double getCircleOpacity() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final Double getCircleRadius() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final Double getCircleSortKey() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @ColorInt
    @Nullable
    public final Integer getCircleStrokeColorInt() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR);
        if (jsonElement == null) {
            return null;
        }
        ColorUtils colorUtils = ColorUtils.INSTANCE;
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        Integer numRgbaToColor = colorUtils.rgbaToColor(asString);
        if (numRgbaToColor == null) {
            return null;
        }
        return Integer.valueOf(numRgbaToColor.intValue());
    }

    @Nullable
    public final String getCircleStrokeColorString() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsString().toString();
    }

    @Nullable
    public final Double getCircleStrokeOpacity() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final Double getCircleStrokeWidth() {
        JsonElement jsonElement = getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @NotNull
    public final Point getPoint() {
        return getGeometry();
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    @NotNull
    public AnnotationType getType() {
        return AnnotationType.CircleAnnotation;
    }

    public final void setCircleBlur(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR);
        }
    }

    public final void setCircleColorInt(@ColorInt @Nullable Integer num) {
        if (num != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR, ColorUtils.INSTANCE.colorToRgbaString(num.intValue()));
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR);
        }
    }

    public final void setCircleColorString(@Nullable String str) {
        if (str != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR, str);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR);
        }
    }

    public final void setCircleOpacity(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY);
        }
    }

    public final void setCircleRadius(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS);
        }
    }

    public final void setCircleSortKey(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY);
        }
    }

    public final void setCircleStrokeColorInt(@ColorInt @Nullable Integer num) {
        if (num != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR, ColorUtils.INSTANCE.colorToRgbaString(num.intValue()));
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR);
        }
    }

    public final void setCircleStrokeColorString(@Nullable String str) {
        if (str != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR, str);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR);
        }
    }

    public final void setCircleStrokeOpacity(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY);
        }
    }

    public final void setCircleStrokeWidth(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH, d7);
        } else {
            getJsonObject().remove(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH);
        }
    }

    public final void setPoint(@NotNull Point value) {
        Intrinsics.j(value, "value");
        setGeometry(value);
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    public void setUsedDataDrivenProperties() {
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_SORT_KEY);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_BLUR);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_COLOR);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_OPACITY);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_RADIUS);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_COLOR);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY) != null) {
            this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_OPACITY);
        }
        if (getJsonObject().get(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH) == null) {
            return;
        }
        this.annotationManager.enableDataDrivenProperty(CircleAnnotationOptions.PROPERTY_CIRCLE_STROKE_WIDTH);
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    @Nullable
    public Point getOffsetGeometry(@NotNull MapCameraManagerDelegate mapCameraManagerDelegate, @NotNull MoveDistancesObject moveDistancesObject) {
        Intrinsics.j(mapCameraManagerDelegate, "mapCameraManagerDelegate");
        Intrinsics.j(moveDistancesObject, "moveDistancesObject");
        Point pointCoordinateForPixel = mapCameraManagerDelegate.coordinateForPixel(new ScreenCoordinate(moveDistancesObject.getCurrentX(), moveDistancesObject.getCurrentY()));
        if (pointCoordinateForPixel.latitude() > 85.05112877980659d || pointCoordinateForPixel.latitude() < -85.05112877980659d) {
            return null;
        }
        return pointCoordinateForPixel;
    }
}
