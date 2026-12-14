package com.mapbox.maps.plugin.animation;

import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapOptions;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Size;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapTransformDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\rJ%\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0001¢\u0006\u0002\b$J\n\u0010%\u001a\u00020\u0007*\u00020\u0007J\u0014\u0010&\u001a\u00020'*\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0002J\u0014\u0010)\u001a\u00020'*\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0002J\u0014\u0010*\u001a\u00020'*\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\n*\u00020+2\u0006\u0010,\u001a\u00020+J\u0012\u0010\u000e\u001a\u00020\n*\u00020\n2\u0006\u0010,\u001a\u00020\nJ\n\u0010-\u001a\u00020\u0007*\u00020\u0007J\n\u0010.\u001a\u00020\u0007*\u00020\u0007J\n\u0010/\u001a\u00020\r*\u00020\rJ\n\u00100\u001a\u00020\u0007*\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraTransform;", "", "()V", "DEGREES_MAX", "", "LONGITUDE_MAX", "PRECISION", "", "angleBetween", "p1", "Lcom/mapbox/maps/ScreenCoordinate;", "p2", "calculateLatLngMoveBy", "Lcom/mapbox/geojson/Point;", "offset", "cameraState", "Lcom/mapbox/maps/CameraState;", "mapTransformDelegate", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "calculateScaleBy", "amount", "currentZoom", "getMapCenter", "edgeInsets", "Lcom/mapbox/maps/EdgeInsets;", "mapSize", "Lcom/mapbox/maps/Size;", "unwrapForShortestPath", TtmlNode.START, TtmlNode.END, "wrap", EasyDriveProp.VALUE, "min", "max", "wrap$plugin_animation_publicRelease", "deg2rad", "eq", "", "other", "ge", "less", "Lcom/mapbox/maps/MercatorCoordinate;", "arg", "rad2deg", "scaleZoom", "wrapCoordinate", "zoomScale", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CameraTransform {
    private static final int DEGREES_MAX = 360;

    @NotNull
    public static final CameraTransform INSTANCE = new CameraTransform();
    private static final int LONGITUDE_MAX = 180;
    private static final double PRECISION = 1.0E-6d;

    private CameraTransform() {
    }

    private final boolean eq(double d7, double d8) {
        return Math.abs(d7 - d8) < PRECISION;
    }

    private final boolean ge(double d7, double d8) {
        return d7 - d8 > PRECISION || eq(d7, d8);
    }

    private final boolean less(double d7, double d8) {
        return d7 - d8 < -1.0E-6d;
    }

    public final double angleBetween(@NotNull ScreenCoordinate p6, @NotNull ScreenCoordinate p7) {
        Intrinsics.j(p6, "p1");
        Intrinsics.j(p7, "p2");
        return Math.atan2((p6.getX() * p7.getY()) - (p6.getY() * p7.getX()), (p6.getX() * p7.getX()) + (p6.getY() * p7.getY()));
    }

    @NotNull
    public final Point calculateLatLngMoveBy(@NotNull ScreenCoordinate offset, @NotNull CameraState cameraState, @NotNull MapTransformDelegate mapTransformDelegate, @NotNull MapCameraManagerDelegate mapCameraManagerDelegate) {
        Intrinsics.j(offset, "offset");
        Intrinsics.j(cameraState, "cameraState");
        Intrinsics.j(mapTransformDelegate, "mapTransformDelegate");
        Intrinsics.j(mapCameraManagerDelegate, "mapCameraManagerDelegate");
        MapOptions mapOptions = mapTransformDelegate.getMapOptions();
        EdgeInsets padding = cameraState.getPadding();
        Intrinsics.i(padding, "cameraState.padding");
        Size size = mapOptions.getSize();
        Intrinsics.g(size);
        Intrinsics.i(size, "mapOptions.size!!");
        ScreenCoordinate mapCenter = getMapCenter(padding, size);
        return mapCameraManagerDelegate.coordinateForPixel(new ScreenCoordinate(mapCenter.getX() - offset.getX(), mapCenter.getY() - offset.getY()));
    }

    public final double calculateScaleBy(double amount, double currentZoom) {
        return kotlin.math.c.a(amount) + currentZoom;
    }

    public final double deg2rad(double d7) {
        return (d7 * 3.141592653589793d) / 180.0d;
    }

    @NotNull
    public final ScreenCoordinate getMapCenter(@NotNull EdgeInsets edgeInsets, @NotNull Size mapSize) {
        Intrinsics.j(edgeInsets, "edgeInsets");
        Intrinsics.j(mapSize, "mapSize");
        return new ScreenCoordinate((((((double) mapSize.getWidth()) - edgeInsets.getLeft()) - edgeInsets.getRight()) / 2.0d) + edgeInsets.getLeft(), (((((double) mapSize.getHeight()) - edgeInsets.getTop()) - edgeInsets.getBottom()) / 2.0d) + edgeInsets.getTop());
    }

    @NotNull
    public final ScreenCoordinate offset(@NotNull MercatorCoordinate mercatorCoordinate, @NotNull MercatorCoordinate arg) {
        Intrinsics.j(mercatorCoordinate, "<this>");
        Intrinsics.j(arg, "arg");
        return new ScreenCoordinate(mercatorCoordinate.getX() - arg.getX(), mercatorCoordinate.getY() - arg.getY());
    }

    public final double rad2deg(double d7) {
        return (d7 * 180.0d) / 3.141592653589793d;
    }

    public final double scaleZoom(double d7) {
        return kotlin.math.c.a(d7);
    }

    @NotNull
    public final Point unwrapForShortestPath(@NotNull Point start, @NotNull Point end) {
        Intrinsics.j(start, "start");
        Intrinsics.j(end, "end");
        double dAbs = Math.abs(end.longitude() - start.longitude());
        if (dAbs <= 180.0d || dAbs >= 360.0d) {
            return start;
        }
        double dLongitude = start.longitude();
        if (start.longitude() > 0.0d && end.longitude() < 0.0d) {
            dLongitude -= (double) DEGREES_MAX;
        } else if (start.longitude() < 0.0d && end.longitude() > 0.0d) {
            dLongitude += (double) DEGREES_MAX;
        }
        Point pointFromLngLat = Point.fromLngLat(dLongitude, start.latitude());
        Intrinsics.i(pointFromLngLat, "fromLngLat(lon, start.latitude())");
        return pointFromLngLat;
    }

    @VisibleForTesting(otherwise = 2)
    public final double wrap$plugin_animation_publicRelease(double value, double min, double max) {
        if (eq(value, max)) {
            return min;
        }
        if (ge(value, min) && less(value, max)) {
            return value;
        }
        double d7 = max - min;
        double d8 = ((value - min) % d7) + min;
        return value < min ? d8 + d7 : d8;
    }

    @NotNull
    public final Point wrapCoordinate(@NotNull Point point) {
        Intrinsics.j(point, "<this>");
        double dWrap$plugin_animation_publicRelease = wrap$plugin_animation_publicRelease(point.longitude(), -180.0d, 180.0d);
        if (Double.isNaN(dWrap$plugin_animation_publicRelease)) {
            Point pointFromLngLat = Point.fromLngLat(point.longitude(), point.latitude());
            Intrinsics.i(pointFromLngLat, "fromLngLat(this.longitude(), this.latitude())");
            return pointFromLngLat;
        }
        Point pointFromLngLat2 = Point.fromLngLat(dWrap$plugin_animation_publicRelease, point.latitude());
        Intrinsics.i(pointFromLngLat2, "fromLngLat(lng, this.latitude())");
        return pointFromLngLat2;
    }

    public final double zoomScale(double d7) {
        return Math.pow(2.0d, d7);
    }

    @NotNull
    public final ScreenCoordinate offset(@NotNull ScreenCoordinate screenCoordinate, @NotNull ScreenCoordinate arg) {
        Intrinsics.j(screenCoordinate, "<this>");
        Intrinsics.j(arg, "arg");
        return new ScreenCoordinate(screenCoordinate.getX() - arg.getX(), screenCoordinate.getY() - arg.getY());
    }
}
