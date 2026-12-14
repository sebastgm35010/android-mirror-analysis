package com.mapbox.navigation.ui.maps;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.data.MapboxNavigationViewportDataSource;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/NavigationCameraConfig;", "", "()V", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "getNavigationCamera", "()Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "setNavigationCamera", "(Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)V", "switchToIdleOnMapGesture", "", "getSwitchToIdleOnMapGesture", "()Z", "setSwitchToIdleOnMapGesture", "(Z)V", "viewportDataSource", "Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "getViewportDataSource", "()Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "setViewportDataSource", "(Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class NavigationCameraConfig {

    @Nullable
    private NavigationCamera navigationCamera;
    private boolean switchToIdleOnMapGesture;

    @Nullable
    private MapboxNavigationViewportDataSource viewportDataSource;

    @Nullable
    public final NavigationCamera getNavigationCamera() {
        return this.navigationCamera;
    }

    public final boolean getSwitchToIdleOnMapGesture() {
        return this.switchToIdleOnMapGesture;
    }

    @Nullable
    public final MapboxNavigationViewportDataSource getViewportDataSource() {
        return this.viewportDataSource;
    }

    public final void setNavigationCamera(@Nullable NavigationCamera navigationCamera) {
        this.navigationCamera = navigationCamera;
    }

    public final void setSwitchToIdleOnMapGesture(boolean z6) {
        this.switchToIdleOnMapGesture = z6;
    }

    public final void setViewportDataSource(@Nullable MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource) {
        this.viewportDataSource = mapboxNavigationViewportDataSource;
    }
}
