package com.mapbox.maps;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"bitmap", "Landroid/graphics/Bitmap;", "Lcom/mapbox/maps/MapSnapshotInterface;", "toCameraOptions", "Lcom/mapbox/maps/CameraOptions;", "Lcom/mapbox/maps/CameraState;", "anchor", "Lcom/mapbox/maps/ScreenCoordinate;", "sdk-base_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "ExtensionUtils")
public final class ExtensionUtils {
    @NotNull
    public static final Bitmap bitmap(@NotNull MapSnapshotInterface mapSnapshotInterface) {
        Intrinsics.j(mapSnapshotInterface, "<this>");
        Image image = mapSnapshotInterface.image();
        Intrinsics.i(image, "image()");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(image.getWidth(), image.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(image.width, image.height, configBmp)");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(image.getData());
        Intrinsics.i(byteBufferWrap, "wrap(image.data)");
        bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
        return bitmapCreateBitmap;
    }

    @JvmOverloads
    @NotNull
    public static final CameraOptions toCameraOptions(@NotNull CameraState cameraState) {
        Intrinsics.j(cameraState, "<this>");
        return toCameraOptions$default(cameraState, null, 1, null);
    }

    public static /* synthetic */ CameraOptions toCameraOptions$default(CameraState cameraState, ScreenCoordinate screenCoordinate, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            screenCoordinate = null;
        }
        return toCameraOptions(cameraState, screenCoordinate);
    }

    @JvmOverloads
    @NotNull
    public static final CameraOptions toCameraOptions(@NotNull CameraState cameraState, @Nullable ScreenCoordinate screenCoordinate) {
        Intrinsics.j(cameraState, "<this>");
        if (screenCoordinate != null) {
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().anchor(screenCoordinate).padding(cameraState.getPadding()).zoom(Double.valueOf(cameraState.getZoom())).pitch(Double.valueOf(cameraState.getPitch())).bearing(Double.valueOf(cameraState.getBearing())).build();
            Intrinsics.i(cameraOptionsBuild, "{\n    CameraOptions.Buil…aring)\n      .build()\n  }");
            return cameraOptionsBuild;
        }
        CameraOptions toCameraOptions = new CameraOptions.Builder().center(cameraState.getCenter()).padding(cameraState.getPadding()).zoom(Double.valueOf(cameraState.getZoom())).pitch(Double.valueOf(cameraState.getPitch())).bearing(Double.valueOf(cameraState.getBearing())).build();
        Intrinsics.i(toCameraOptions, "toCameraOptions");
        return toCameraOptions;
    }
}
