package com.carbit.map.sdk.business;

import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&JP\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH&J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aH&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&¨\u0006\u001e"}, d2 = {"Lcom/carbit/map/sdk/business/NavigationObserver;", "", "onHudIconChanged", "", BannerComponents.ICON, "", "onHudTextChanged", "distance", "", "distanceSuffix", "road", "onNavigationInfoChanged", "arriveTime", "remainingTime", "hudRemainingTime", "remainingTimeUnit", "hudRemainingTimeUnit", "remainingDistance", "distanceUnit", "hudDistance", "hudDistanceUnit", "onNewLocationMatcherResult", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "onRouteProgressChanged", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "onRoutesChanged", "result", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface NavigationObserver {
    void onHudIconChanged(int icon);

    void onHudTextChanged(@NotNull String distance, @NotNull String distanceSuffix, @NotNull String road);

    void onNavigationInfoChanged(@NotNull String arriveTime, @NotNull String remainingTime, @NotNull String hudRemainingTime, @NotNull String remainingTimeUnit, @NotNull String hudRemainingTimeUnit, @NotNull String remainingDistance, @NotNull String distanceUnit, @NotNull String hudDistance, @NotNull String hudDistanceUnit);

    void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult);

    void onRouteProgressChanged(@NotNull RouteProgress routeProgress);

    void onRoutesChanged(@NotNull RoutesUpdatedResult result);
}
