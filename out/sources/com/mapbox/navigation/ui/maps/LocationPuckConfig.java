package com.mapbox.navigation.ui.maps;

import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.location.NavigationLocationProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/LocationPuckConfig;", "", "()V", "enableLocationUpdates", "", "getEnableLocationUpdates", "()Z", "setEnableLocationUpdates", "(Z)V", "locationProvider", "Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "getLocationProvider", "()Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "setLocationProvider", "(Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;)V", "locationPuck", "Lcom/mapbox/maps/plugin/LocationPuck;", "getLocationPuck", "()Lcom/mapbox/maps/plugin/LocationPuck;", "setLocationPuck", "(Lcom/mapbox/maps/plugin/LocationPuck;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class LocationPuckConfig {
    private boolean enableLocationUpdates = true;

    @Nullable
    private NavigationLocationProvider locationProvider;

    @Nullable
    private LocationPuck locationPuck;

    public final boolean getEnableLocationUpdates() {
        return this.enableLocationUpdates;
    }

    @Nullable
    public final NavigationLocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    @Nullable
    public final LocationPuck getLocationPuck() {
        return this.locationPuck;
    }

    public final void setEnableLocationUpdates(boolean z6) {
        this.enableLocationUpdates = z6;
    }

    public final void setLocationProvider(@Nullable NavigationLocationProvider navigationLocationProvider) {
        this.locationProvider = navigationLocationProvider;
    }

    public final void setLocationPuck(@Nullable LocationPuck locationPuck) {
        this.locationPuck = locationPuck;
    }
}
