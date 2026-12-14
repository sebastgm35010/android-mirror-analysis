package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.location.NavigationLocationProvider;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/LocationComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "locationProvider", "Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "(Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;)V", "getLocationProvider", "()Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationComponent extends UIComponent {

    @NotNull
    private final NavigationLocationProvider locationProvider;

    public LocationComponent(@NotNull NavigationLocationProvider locationProvider) {
        Intrinsics.j(locationProvider, "locationProvider");
        this.locationProvider = locationProvider;
    }

    @NotNull
    public final NavigationLocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        kotlinx.coroutines.flow.e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(mapboxNavigation);
        kotlinx.coroutines.l.d(getCoroutineScope(), EmptyCoroutineContext.f48964b, null, new LocationComponent$onAttached$$inlined$observe$default$1(eVarFlowLocationMatcherResult, null, this), 2, null);
    }
}
