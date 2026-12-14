package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CameraManager extends StyleManager implements CameraManagerInterface {

    private static class CameraManagerPeerCleaner implements Runnable {
        private long peer;

        public CameraManagerPeerCleaner(long j7) {
            this.peer = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraManager.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    protected CameraManager(long j7) {
        super(0L);
        setPeer(j7);
    }

    protected static native void cleanNativePeer(long j7);

    private void setPeer(long j7) {
        this.peer = j7;
        if (j7 == 0) {
            return;
        }
        CleanerService.register(this, new CameraManagerPeerCleaner(j7));
    }

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraOptions cameraForCoordinateBounds(@NonNull CoordinateBounds coordinateBounds, @NonNull EdgeInsets edgeInsets, @Nullable Double d7, @Nullable Double d8);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraOptions cameraForCoordinates(@NonNull List<Point> list, @NonNull CameraOptions cameraOptions, @NonNull ScreenBox screenBox);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraOptions cameraForCoordinates(@NonNull List<Point> list, @NonNull EdgeInsets edgeInsets, @Nullable Double d7, @Nullable Double d8);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraOptions cameraForGeometry(@NonNull Geometry geometry, @NonNull EdgeInsets edgeInsets, @Nullable Double d7, @Nullable Double d8);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CoordinateBounds coordinateBoundsForCamera(@NonNull CameraOptions cameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CoordinateBounds coordinateBoundsForCameraUnwrapped(@NonNull CameraOptions cameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CoordinateBoundsZoom coordinateBoundsZoomForCamera(@NonNull CameraOptions cameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CoordinateBoundsZoom coordinateBoundsZoomForCameraUnwrapped(@NonNull CameraOptions cameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native Point coordinateForPixel(@NonNull ScreenCoordinate screenCoordinate);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CoordinateInfo coordinateInfoForPixel(@NonNull ScreenCoordinate screenCoordinate);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native List<Point> coordinatesForPixels(@NonNull List<ScreenCoordinate> list);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native List<CoordinateInfo> coordinatesInfoForPixels(@NonNull List<ScreenCoordinate> list);

    @Override // com.mapbox.maps.CameraManagerInterface
    public native void dragEnd();

    @Override // com.mapbox.maps.CameraManagerInterface
    public native void dragStart(@NonNull ScreenCoordinate screenCoordinate);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraBounds getBounds();

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraState getCameraState();

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native CameraOptions getDragCameraOptions(@NonNull ScreenCoordinate screenCoordinate, @NonNull ScreenCoordinate screenCoordinate2);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native FreeCameraOptions getFreeCameraOptions();

    @Override // com.mapbox.maps.CameraManagerInterface
    public native boolean getRenderWorldCopies();

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native ScreenCoordinate pixelForCoordinate(@NonNull Point point);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native List<ScreenCoordinate> pixelsForCoordinates(@NonNull List<Point> list);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native Expected<String, None> setBounds(@NonNull CameraBoundsOptions cameraBoundsOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    public native void setCamera(@NonNull CameraOptions cameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    public native void setCamera(@NonNull FreeCameraOptions freeCameraOptions);

    @Override // com.mapbox.maps.CameraManagerInterface
    public native void setRenderWorldCopies(boolean z6);

    @Override // com.mapbox.maps.CameraManagerInterface
    @NonNull
    public native List<CanonicalTileID> tileCover(@NonNull TileCoverOptions tileCoverOptions, @Nullable CameraOptions cameraOptions);
}
