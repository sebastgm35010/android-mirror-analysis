package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.location.NavigationLocationProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/LocationPuckComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "locationComponentPlugin", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;", "locationPuck", "Lcom/mapbox/maps/plugin/LocationPuck;", "locationProvider", "Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;Lcom/mapbox/maps/plugin/LocationPuck;Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationPuckComponent extends UIComponent {

    @NotNull
    private final LocationComponentPlugin locationComponentPlugin;

    @NotNull
    private final NavigationLocationProvider locationProvider;

    @NotNull
    private final LocationPuck locationPuck;

    public LocationPuckComponent(@NotNull LocationComponentPlugin locationComponentPlugin, @NotNull LocationPuck locationPuck, @NotNull NavigationLocationProvider locationProvider) {
        Intrinsics.j(locationComponentPlugin, "locationComponentPlugin");
        Intrinsics.j(locationPuck, "locationPuck");
        Intrinsics.j(locationProvider, "locationProvider");
        this.locationComponentPlugin = locationComponentPlugin;
        this.locationPuck = locationPuck;
        this.locationProvider = locationProvider;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        LocationComponentPlugin locationComponentPlugin = this.locationComponentPlugin;
        if (!Intrinsics.e(locationComponentPlugin.getLocationProvider(), this.locationProvider)) {
            locationComponentPlugin.setLocationProvider(this.locationProvider);
        }
        locationComponentPlugin.setLocationPuck(this.locationPuck);
        locationComponentPlugin.setEnabled(true);
    }
}
