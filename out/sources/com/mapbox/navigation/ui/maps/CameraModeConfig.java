package com.mapbox.navigation.ui.maps;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/CameraModeConfig;", "", "()V", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "getNavigationCamera", "()Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "setNavigationCamera", "(Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class CameraModeConfig {

    @Nullable
    private NavigationCamera navigationCamera;

    @Nullable
    public final NavigationCamera getNavigationCamera() {
        return this.navigationCamera;
    }

    public final void setNavigationCamera(@Nullable NavigationCamera navigationCamera) {
        this.navigationCamera = navigationCamera;
    }
}
