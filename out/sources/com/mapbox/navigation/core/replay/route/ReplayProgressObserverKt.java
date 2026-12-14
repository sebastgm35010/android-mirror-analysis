package com.mapbox.navigation.core.replay.route;

import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"getCurrentRouteLegIdentifier", "Lcom/mapbox/navigation/core/replay/route/RouteLegIdentifier;", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ReplayProgressObserverKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final RouteLegIdentifier getCurrentRouteLegIdentifier(RouteProgress routeProgress) {
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        if (currentLegProgress == null) {
            return null;
        }
        return new RouteLegIdentifier(routeProgress.getNavigationRoute().getId(), currentLegProgress.getLegIndex());
    }
}
