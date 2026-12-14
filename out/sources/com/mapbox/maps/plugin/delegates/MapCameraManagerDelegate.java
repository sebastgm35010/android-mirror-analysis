package com.mapbox.maps.plugin.delegates;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraBounds;
import com.mapbox.maps.CameraBoundsOptions;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.CoordinateBoundsZoom;
import com.mapbox.maps.CoordinateInfo;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.FreeCameraOptions;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J7\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H&J=\u0010\u0010\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u0017J7\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0007H&J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020#H&J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u0012H&J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020%0\u00122\f\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u0012H&J\b\u0010)\u001a\u00020*H&J\u0010\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020#H&J\b\u0010-\u001a\u00020.H&J\u0018\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020#H&J\b\u00102\u001a\u000203H&J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u0013H&J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020#0\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H&J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:082\u0006\u0010;\u001a\u00020<H&J\u0010\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020\u0007H&J\u0010\u0010=\u001a\u00020*2\u0006\u0010?\u001a\u000203H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006@"}, d2 = {"Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "", "cameraState", "Lcom/mapbox/maps/CameraState;", "getCameraState", "()Lcom/mapbox/maps/CameraState;", "cameraForCoordinateBounds", "Lcom/mapbox/maps/CameraOptions;", "bounds", "Lcom/mapbox/maps/CoordinateBounds;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "(Lcom/mapbox/maps/CoordinateBounds;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForCoordinates", "coordinates", "", "Lcom/mapbox/geojson/Point;", "camera", "box", "Lcom/mapbox/maps/ScreenBox;", "(Ljava/util/List;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "cameraForGeometry", "geometry", "Lcom/mapbox/geojson/Geometry;", "(Lcom/mapbox/geojson/Geometry;Lcom/mapbox/maps/EdgeInsets;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/maps/CameraOptions;", "coordinateBoundsForCamera", "coordinateBoundsForCameraUnwrapped", "coordinateBoundsZoomForCamera", "Lcom/mapbox/maps/CoordinateBoundsZoom;", "coordinateBoundsZoomForCameraUnwrapped", "coordinateForPixel", "pixel", "Lcom/mapbox/maps/ScreenCoordinate;", "coordinateInfoForPixel", "Lcom/mapbox/maps/CoordinateInfo;", "coordinatesForPixels", "pixels", "coordinatesInfoForPixels", "dragEnd", "", "dragStart", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "getBounds", "Lcom/mapbox/maps/CameraBounds;", "getDragCameraOptions", "fromPoint", "toPoint", "getFreeCameraOptions", "Lcom/mapbox/maps/FreeCameraOptions;", "pixelForCoordinate", "coordinate", "pixelsForCoordinates", "setBounds", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "options", "Lcom/mapbox/maps/CameraBoundsOptions;", "setCamera", "cameraOptions", "freeCameraOptions", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapCameraManagerDelegate {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CameraOptions cameraForCoordinateBounds$default(MapCameraManagerDelegate mapCameraManagerDelegate, CoordinateBounds coordinateBounds, EdgeInsets edgeInsets, Double d7, Double d8, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForCoordinateBounds");
            }
            if ((i7 & 2) != 0) {
                edgeInsets = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
            }
            if ((i7 & 4) != 0) {
                d7 = null;
            }
            if ((i7 & 8) != 0) {
                d8 = null;
            }
            return mapCameraManagerDelegate.cameraForCoordinateBounds(coordinateBounds, edgeInsets, d7, d8);
        }

        public static /* synthetic */ CameraOptions cameraForCoordinates$default(MapCameraManagerDelegate mapCameraManagerDelegate, List list, EdgeInsets edgeInsets, Double d7, Double d8, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForCoordinates");
            }
            if ((i7 & 2) != 0) {
                edgeInsets = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
            }
            if ((i7 & 4) != 0) {
                d7 = null;
            }
            if ((i7 & 8) != 0) {
                d8 = null;
            }
            return mapCameraManagerDelegate.cameraForCoordinates(list, edgeInsets, d7, d8);
        }

        public static /* synthetic */ CameraOptions cameraForGeometry$default(MapCameraManagerDelegate mapCameraManagerDelegate, Geometry geometry, EdgeInsets edgeInsets, Double d7, Double d8, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cameraForGeometry");
            }
            if ((i7 & 2) != 0) {
                edgeInsets = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);
            }
            if ((i7 & 4) != 0) {
                d7 = null;
            }
            if ((i7 & 8) != 0) {
                d8 = null;
            }
            return mapCameraManagerDelegate.cameraForGeometry(geometry, edgeInsets, d7, d8);
        }
    }

    @NotNull
    CameraOptions cameraForCoordinateBounds(@NotNull CoordinateBounds bounds, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch);

    @NotNull
    CameraOptions cameraForCoordinates(@NotNull List<Point> coordinates, @NotNull CameraOptions camera, @NotNull ScreenBox box);

    @NotNull
    CameraOptions cameraForCoordinates(@NotNull List<Point> coordinates, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch);

    @NotNull
    CameraOptions cameraForGeometry(@NotNull Geometry geometry, @NotNull EdgeInsets padding, @Nullable Double bearing, @Nullable Double pitch);

    @NotNull
    CoordinateBounds coordinateBoundsForCamera(@NotNull CameraOptions camera);

    @NotNull
    CoordinateBounds coordinateBoundsForCameraUnwrapped(@NotNull CameraOptions camera);

    @NotNull
    CoordinateBoundsZoom coordinateBoundsZoomForCamera(@NotNull CameraOptions camera);

    @NotNull
    CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(@NotNull CameraOptions camera);

    @NotNull
    Point coordinateForPixel(@NotNull ScreenCoordinate pixel);

    @NotNull
    CoordinateInfo coordinateInfoForPixel(@NotNull ScreenCoordinate pixel);

    @NotNull
    List<Point> coordinatesForPixels(@NotNull List<ScreenCoordinate> pixels);

    @NotNull
    List<CoordinateInfo> coordinatesInfoForPixels(@NotNull List<ScreenCoordinate> pixels);

    void dragEnd();

    void dragStart(@NotNull ScreenCoordinate point);

    @NotNull
    CameraBounds getBounds();

    @NotNull
    CameraState getCameraState();

    @NotNull
    CameraOptions getDragCameraOptions(@NotNull ScreenCoordinate fromPoint, @NotNull ScreenCoordinate toPoint);

    @NotNull
    FreeCameraOptions getFreeCameraOptions();

    @NotNull
    ScreenCoordinate pixelForCoordinate(@NotNull Point coordinate);

    @NotNull
    List<ScreenCoordinate> pixelsForCoordinates(@NotNull List<Point> coordinates);

    @NotNull
    Expected<String, None> setBounds(@NotNull CameraBoundsOptions options);

    void setCamera(@NotNull CameraOptions cameraOptions);

    void setCamera(@NotNull FreeCameraOptions freeCameraOptions);
}
