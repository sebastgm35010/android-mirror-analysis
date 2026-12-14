package com.mapbox.navigation.ui.maps.camera.transition;

import android.animation.AnimatorSet;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/transition/MapboxNavigationCameraStateTransition;", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraStateTransition;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "navigationCameraTransition", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransition;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransition;)V", "transitionToFollowing", "Landroid/animation/AnimatorSet;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "transitionOptions", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransitionOptions;", "transitionToOverview", "updateFrameForFollowing", "updateFrameForOverview", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationCameraStateTransition implements NavigationCameraStateTransition {

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private final NavigationCameraTransition navigationCameraTransition;

    public MapboxNavigationCameraStateTransition(@NotNull MapboxMap mapboxMap, @NotNull CameraAnimationsPlugin cameraPlugin, @NotNull NavigationCameraTransition navigationCameraTransition) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(cameraPlugin, "cameraPlugin");
        Intrinsics.j(navigationCameraTransition, "navigationCameraTransition");
        this.mapboxMap = mapboxMap;
        this.navigationCameraTransition = navigationCameraTransition;
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraStateTransition
    @NotNull
    public AnimatorSet transitionToFollowing(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        return this.navigationCameraTransition.transitionFromLowZoomToHighZoom(cameraOptions, transitionOptions);
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraStateTransition
    @NotNull
    public AnimatorSet transitionToOverview(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        double zoom = this.mapboxMap.getCameraState().getZoom();
        Double zoom2 = cameraOptions.getZoom();
        if (zoom2 == null) {
            zoom2 = Double.valueOf(zoom);
        }
        return zoom < zoom2.doubleValue() ? this.navigationCameraTransition.transitionFromLowZoomToHighZoom(cameraOptions, transitionOptions) : this.navigationCameraTransition.transitionFromHighZoomToLowZoom(cameraOptions, transitionOptions);
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraStateTransition
    @NotNull
    public AnimatorSet updateFrameForFollowing(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        return this.navigationCameraTransition.transitionLinear(cameraOptions, transitionOptions);
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraStateTransition
    @NotNull
    public AnimatorSet updateFrameForOverview(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        return this.navigationCameraTransition.transitionLinear(cameraOptions, transitionOptions);
    }

    public /* synthetic */ MapboxNavigationCameraStateTransition(MapboxMap mapboxMap, CameraAnimationsPlugin cameraAnimationsPlugin, NavigationCameraTransition navigationCameraTransition, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapboxMap, cameraAnimationsPlugin, (i7 & 4) != 0 ? new MapboxNavigationCameraTransition(mapboxMap, cameraAnimationsPlugin) : navigationCameraTransition);
    }
}
