package com.mapbox.navigation.ui.maps;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.shield.api.MapboxRouteShieldApi;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maps/RoadNameConfig;", "", "()V", "routeShieldApi", "Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "getRouteShieldApi", "()Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;", "setRouteShieldApi", "(Lcom/mapbox/navigation/ui/shield/api/MapboxRouteShieldApi;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RoadNameConfig {

    @Nullable
    private MapboxRouteShieldApi routeShieldApi;

    @Nullable
    public final MapboxRouteShieldApi getRouteShieldApi() {
        return this.routeShieldApi;
    }

    public final void setRouteShieldApi(@Nullable MapboxRouteShieldApi mapboxRouteShieldApi) {
        this.routeShieldApi = mapboxRouteShieldApi;
    }
}
