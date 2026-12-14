package com.mapbox.maps.dsl;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a%\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"cameraOptions", "Lcom/mapbox/maps/CameraOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/CameraOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "cameraState", "Lcom/mapbox/maps/CameraState;", "sdk-base_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CameraOptionsKtxKt {
    @NotNull
    public static final CameraOptions cameraOptions(@NotNull Function1<? super CameraOptions.Builder, Unit> block) {
        Intrinsics.j(block, "block");
        CameraOptions.Builder builder = new CameraOptions.Builder();
        block.invoke(builder);
        CameraOptions cameraOptionsBuild = builder.build();
        Intrinsics.i(cameraOptionsBuild, "Builder().apply(block).build()");
        return cameraOptionsBuild;
    }

    @NotNull
    public static final CameraOptions cameraOptions(@NotNull CameraState cameraState, @NotNull Function1<? super CameraOptions.Builder, Unit> block) {
        Intrinsics.j(cameraState, "cameraState");
        Intrinsics.j(block, "block");
        CameraOptions.Builder builderPitch = new CameraOptions.Builder().padding(cameraState.getPadding()).center(cameraState.getCenter()).bearing(Double.valueOf(cameraState.getBearing())).zoom(Double.valueOf(cameraState.getZoom())).pitch(Double.valueOf(cameraState.getPitch()));
        block.invoke(builderPitch);
        CameraOptions cameraOptions = builderPitch.build();
        Intrinsics.i(cameraOptions, "cameraOptions");
        return cameraOptions;
    }
}
