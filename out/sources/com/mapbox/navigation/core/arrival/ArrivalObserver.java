package com.mapbox.navigation.core.arrival;

import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/arrival/ArrivalObserver;", "", "onFinalDestinationArrival", "", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "onNextRouteLegStart", "routeLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "onWaypointArrival", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ArrivalObserver {
    void onFinalDestinationArrival(@NotNull RouteProgress routeProgress);

    void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress);

    void onWaypointArrival(@NotNull RouteProgress routeProgress);
}
