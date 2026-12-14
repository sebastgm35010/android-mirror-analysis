package com.mapbox.navigation.ui.maps;

import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.plugin.animation.MapAnimationOptions;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/RecenterButtonConfig;", "", "()V", "animationOptions", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "getAnimationOptions", "()Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "setAnimationOptions", "(Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;)V", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "getCameraOptions", "()Lcom/mapbox/maps/CameraOptions;", "setCameraOptions", "(Lcom/mapbox/maps/CameraOptions;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RecenterButtonConfig {

    @Nullable
    private MapAnimationOptions animationOptions;

    @NotNull
    private CameraOptions cameraOptions;

    public RecenterButtonConfig() {
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().zoom(Double.valueOf(15.0d)).build();
        Intrinsics.i(cameraOptionsBuild, "Builder()\n        .zoom(15.0)\n        .build()");
        this.cameraOptions = cameraOptionsBuild;
    }

    @Nullable
    public final MapAnimationOptions getAnimationOptions() {
        return this.animationOptions;
    }

    @NotNull
    public final CameraOptions getCameraOptions() {
        return this.cameraOptions;
    }

    public final void setAnimationOptions(@Nullable MapAnimationOptions mapAnimationOptions) {
        this.animationOptions = mapAnimationOptions;
    }

    public final void setCameraOptions(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "<set-?>");
        this.cameraOptions = cameraOptions;
    }
}
