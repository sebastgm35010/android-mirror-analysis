package com.mapbox.maps.plugin.locationcomponent;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.ContextBinder;
import com.mapbox.maps.plugin.LifecyclePlugin;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.MapStyleObserverPlugin;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000bH&J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\rH&¨\u0006\u0016"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;", "Lcom/mapbox/maps/plugin/MapPlugin;", "Lcom/mapbox/maps/plugin/MapStyleObserverPlugin;", "Lcom/mapbox/maps/plugin/LifecyclePlugin;", "Lcom/mapbox/maps/plugin/ContextBinder;", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettingsInterface;", "addOnIndicatorBearingChangedListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "addOnIndicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "getLocationProvider", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "isLocatedAt", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "Lcom/mapbox/maps/plugin/locationcomponent/PuckLocatedAtPointListener;", "removeOnIndicatorBearingChangedListener", "removeOnIndicatorPositionChangedListener", "setLocationProvider", "locationProvider", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationComponentPlugin extends MapPlugin, MapStyleObserverPlugin, LifecyclePlugin, ContextBinder, LocationComponentSettingsInterface {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void cleanup(@NotNull LocationComponentPlugin locationComponentPlugin) {
            Intrinsics.j(locationComponentPlugin, "this");
            MapPlugin.DefaultImpls.cleanup(locationComponentPlugin);
        }

        public static void initialize(@NotNull LocationComponentPlugin locationComponentPlugin) {
            Intrinsics.j(locationComponentPlugin, "this");
            MapPlugin.DefaultImpls.initialize(locationComponentPlugin);
        }

        public static void onDelegateProvider(@NotNull LocationComponentPlugin locationComponentPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(locationComponentPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            MapPlugin.DefaultImpls.onDelegateProvider(locationComponentPlugin, delegateProvider);
        }

        public static void onStart(@NotNull LocationComponentPlugin locationComponentPlugin) {
            Intrinsics.j(locationComponentPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStart(locationComponentPlugin);
        }

        public static void onStop(@NotNull LocationComponentPlugin locationComponentPlugin) {
            Intrinsics.j(locationComponentPlugin, "this");
            LifecyclePlugin.DefaultImpls.onStop(locationComponentPlugin);
        }
    }

    void addOnIndicatorBearingChangedListener(@NotNull OnIndicatorBearingChangedListener listener);

    void addOnIndicatorPositionChangedListener(@NotNull OnIndicatorPositionChangedListener listener);

    @Nullable
    LocationProvider getLocationProvider();

    void isLocatedAt(@NotNull Point point, @NotNull PuckLocatedAtPointListener listener);

    void removeOnIndicatorBearingChangedListener(@NotNull OnIndicatorBearingChangedListener listener);

    void removeOnIndicatorPositionChangedListener(@NotNull OnIndicatorPositionChangedListener listener);

    void setLocationProvider(@NotNull LocationProvider locationProvider);
}
