package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.maps.MapView;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationBasicGesturesHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/NavigationCameraGestureComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "mapView", "Lcom/mapbox/maps/MapView;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "(Lcom/mapbox/maps/MapView;Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)V", "gesturesHandler", "Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationBasicGesturesHandler;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationCameraGestureComponent extends UIComponent {

    @NotNull
    private final NavigationBasicGesturesHandler gesturesHandler;

    @NotNull
    private final MapView mapView;

    public NavigationCameraGestureComponent(@NotNull MapView mapView, @NotNull NavigationCamera navigationCamera) {
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(navigationCamera, "navigationCamera");
        this.mapView = mapView;
        this.gesturesHandler = new NavigationBasicGesturesHandler(navigationCamera);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        CameraAnimationsUtils.getCamera(this.mapView).addCameraAnimationsLifecycleListener(this.gesturesHandler);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        CameraAnimationsUtils.getCamera(this.mapView).removeCameraAnimationsLifecycleListener(this.gesturesHandler);
    }
}
