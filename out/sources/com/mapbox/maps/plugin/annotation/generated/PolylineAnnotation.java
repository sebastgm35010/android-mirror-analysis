package com.mapbox.maps.plugin.annotation.generated;

import androidx.annotation.ColorInt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.extension.style.layers.properties.generated.LineJoin;
import com.mapbox.maps.extension.style.utils.ColorUtils;
import com.mapbox.maps.plugin.annotation.Annotation;
import com.mapbox.maps.plugin.annotation.AnnotationManager;
import com.mapbox.maps.plugin.annotation.AnnotationType;
import com.mapbox.maps.plugin.annotation.ConvertUtils;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001FBE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0002\u0010\nJ\u001a\u0010=\u001a\u0004\u0018\u00010\u00022\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020EH\u0016R.\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0000\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00128G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R(\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u000b\u001a\u0004\u0018\u00010!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010\u0011R(\u0010*\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R(\u0010-\u001a\u0004\u0018\u00010\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR(\u00100\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u0010\u000f\"\u0004\b2\u0010\u0011R(\u00103\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u0010\u0011R0\u00108\u001a\b\u0012\u0004\u0012\u000207062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u000207068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006G"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/generated/PolylineAnnotation;", "Lcom/mapbox/maps/plugin/annotation/Annotation;", "Lcom/mapbox/geojson/LineString;", "id", "", "annotationManager", "Lcom/mapbox/maps/plugin/annotation/AnnotationManager;", "jsonObject", "Lcom/google/gson/JsonObject;", "geometry", "(JLcom/mapbox/maps/plugin/annotation/AnnotationManager;Lcom/google/gson/JsonObject;Lcom/mapbox/geojson/LineString;)V", EasyDriveProp.VALUE, "", "lineBlur", "getLineBlur", "()Ljava/lang/Double;", "setLineBlur", "(Ljava/lang/Double;)V", "", "lineColorInt", "getLineColorInt", "()Ljava/lang/Integer;", "setLineColorInt", "(Ljava/lang/Integer;)V", "", "lineColorString", "getLineColorString", "()Ljava/lang/String;", "setLineColorString", "(Ljava/lang/String;)V", "lineGapWidth", "getLineGapWidth", "setLineGapWidth", "Lcom/mapbox/maps/extension/style/layers/properties/generated/LineJoin;", "lineJoin", "getLineJoin", "()Lcom/mapbox/maps/extension/style/layers/properties/generated/LineJoin;", "setLineJoin", "(Lcom/mapbox/maps/extension/style/layers/properties/generated/LineJoin;)V", "lineOffset", "getLineOffset", "setLineOffset", "lineOpacity", "getLineOpacity", "setLineOpacity", "linePattern", "getLinePattern", "setLinePattern", "lineSortKey", "getLineSortKey", "setLineSortKey", "lineWidth", "getLineWidth", "setLineWidth", "", "Lcom/mapbox/geojson/Point;", "points", "getPoints", "()Ljava/util/List;", "setPoints", "(Ljava/util/List;)V", "getOffsetGeometry", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "moveDistancesObject", "Lcom/mapbox/android/gestures/MoveDistancesObject;", "getType", "Lcom/mapbox/maps/plugin/annotation/AnnotationType;", "setUsedDataDrivenProperties", "", "Companion", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PolylineAnnotation extends Annotation<LineString> {

    @NotNull
    public static final String ID_KEY = "PolylineAnnotation";

    @NotNull
    private final AnnotationManager<LineString, PolylineAnnotation, ?, ?, ?, ?, ?> annotationManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolylineAnnotation(long j7, @NotNull AnnotationManager<LineString, PolylineAnnotation, ?, ?, ?, ?, ?> annotationManager, @NotNull JsonObject jsonObject, @NotNull LineString geometry) {
        super(j7, jsonObject, geometry);
        Intrinsics.j(annotationManager, "annotationManager");
        Intrinsics.j(jsonObject, "jsonObject");
        Intrinsics.j(geometry, "geometry");
        this.annotationManager = annotationManager;
        jsonObject.addProperty(ID_KEY, Long.valueOf(j7));
    }

    @Nullable
    public final Double getLineBlur() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_BLUR);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @ColorInt
    @Nullable
    public final Integer getLineColorInt() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_COLOR);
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
    public final String getLineColorString() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_COLOR);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsString().toString();
    }

    @Nullable
    public final Double getLineGapWidth() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_GAP_WIDTH);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final LineJoin getLineJoin() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_JOIN);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        String upperCase = asString.toUpperCase(US);
        Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return LineJoin.valueOf(upperCase);
    }

    @Nullable
    public final Double getLineOffset() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_OFFSET);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final Double getLineOpacity() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_OPACITY);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final String getLinePattern() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_PATTERN);
        if (jsonElement == null) {
            return null;
        }
        return jsonElement.getAsString().toString();
    }

    @Nullable
    public final Double getLineSortKey() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_SORT_KEY);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @Nullable
    public final Double getLineWidth() {
        JsonElement jsonElement = getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_WIDTH);
        if (jsonElement == null) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.i(asString, "it.asString");
        return Double.valueOf(Double.parseDouble(asString));
    }

    @NotNull
    public final List<Point> getPoints() {
        List<Point> listCoordinates = getGeometry().coordinates();
        Intrinsics.i(listCoordinates, "geometry.coordinates()");
        return listCoordinates;
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    @NotNull
    public AnnotationType getType() {
        return AnnotationType.PolylineAnnotation;
    }

    public final void setLineBlur(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_BLUR, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_BLUR);
        }
    }

    public final void setLineColorInt(@ColorInt @Nullable Integer num) {
        if (num != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_COLOR, ColorUtils.INSTANCE.colorToRgbaString(num.intValue()));
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_COLOR);
        }
    }

    public final void setLineColorString(@Nullable String str) {
        if (str != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_COLOR, str);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_COLOR);
        }
    }

    public final void setLineGapWidth(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_GAP_WIDTH, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_GAP_WIDTH);
        }
    }

    public final void setLineJoin(@Nullable LineJoin lineJoin) {
        if (lineJoin != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_JOIN, lineJoin.getValue());
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_JOIN);
        }
    }

    public final void setLineOffset(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_OFFSET, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_OFFSET);
        }
    }

    public final void setLineOpacity(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_OPACITY, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_OPACITY);
        }
    }

    public final void setLinePattern(@Nullable String str) {
        if (str != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_PATTERN, str);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_PATTERN);
        }
    }

    public final void setLineSortKey(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_SORT_KEY, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_SORT_KEY);
        }
    }

    public final void setLineWidth(@Nullable Double d7) {
        if (d7 != null) {
            getJsonObject().addProperty(PolylineAnnotationOptions.PROPERTY_LINE_WIDTH, d7);
        } else {
            getJsonObject().remove(PolylineAnnotationOptions.PROPERTY_LINE_WIDTH);
        }
    }

    public final void setPoints(@NotNull List<Point> value) {
        Intrinsics.j(value, "value");
        LineString lineStringFromLngLats = LineString.fromLngLats(value);
        Intrinsics.i(lineStringFromLngLats, "fromLngLats(value)");
        setGeometry(lineStringFromLngLats);
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    public void setUsedDataDrivenProperties() {
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_JOIN) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_JOIN);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_SORT_KEY) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_SORT_KEY);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_BLUR) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_BLUR);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_COLOR) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_COLOR);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_GAP_WIDTH) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_GAP_WIDTH);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_OFFSET) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_OFFSET);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_OPACITY) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_OPACITY);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_PATTERN) != null) {
            this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_PATTERN);
        }
        if (getJsonObject().get(PolylineAnnotationOptions.PROPERTY_LINE_WIDTH) == null) {
            return;
        }
        this.annotationManager.enableDataDrivenProperty(PolylineAnnotationOptions.PROPERTY_LINE_WIDTH);
    }

    @Override // com.mapbox.maps.plugin.annotation.Annotation
    @Nullable
    public LineString getOffsetGeometry(@NotNull MapCameraManagerDelegate mapCameraManagerDelegate, @NotNull MoveDistancesObject moveDistancesObject) {
        Intrinsics.j(mapCameraManagerDelegate, "mapCameraManagerDelegate");
        Intrinsics.j(moveDistancesObject, "moveDistancesObject");
        List<Point> listCoordinates = getGeometry().coordinates();
        Intrinsics.i(listCoordinates, "geometry.coordinates()");
        if (listCoordinates.isEmpty()) {
            return null;
        }
        List<Point> list = listCoordinates;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Point) it.next()).longitude()));
        }
        double dX = CollectionsKt___CollectionsKt.X(arrayList);
        ArrayList arrayList2 = new ArrayList(g.v(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((Point) it2.next()).latitude()));
        }
        Point centerPoint = Point.fromLngLat(dX, CollectionsKt___CollectionsKt.X(arrayList2));
        Intrinsics.i(centerPoint, "centerPoint");
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapCameraManagerDelegate.pixelForCoordinate(centerPoint);
        MercatorCoordinate mercatorCoordinateCalculateMercatorCoordinateShift = ConvertUtils.INSTANCE.calculateMercatorCoordinateShift(centerPoint, mapCameraManagerDelegate.coordinateForPixel(new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() - ((double) moveDistancesObject.getDistanceXSinceLast()), screenCoordinatePixelForCoordinate.getY() - ((double) moveDistancesObject.getDistanceYSinceLast()))), mapCameraManagerDelegate.getCameraState().getZoom());
        ArrayList<Point> arrayList3 = new ArrayList(g.v(list, 10));
        for (Point it3 : list) {
            ConvertUtils convertUtils = ConvertUtils.INSTANCE;
            Intrinsics.i(it3, "it");
            arrayList3.add(convertUtils.shiftPointWithMercatorCoordinate(it3, mercatorCoordinateCalculateMercatorCoordinateShift, mapCameraManagerDelegate.getCameraState().getZoom()));
        }
        if (!arrayList3.isEmpty()) {
            for (Point point : arrayList3) {
                if (point.latitude() > 85.05112877980659d || point.latitude() < -85.05112877980659d) {
                    return null;
                }
            }
        }
        return LineString.fromLngLats(arrayList3);
    }
}
