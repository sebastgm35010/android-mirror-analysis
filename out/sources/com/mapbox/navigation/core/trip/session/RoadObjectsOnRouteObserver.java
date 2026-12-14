package com.mapbox.navigation.core.trip.session;

import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "use #NavigationRoute.upcomingRoadObject instead")
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/RoadObjectsOnRouteObserver;", "", "onNewRoadObjectsOnTheRoute", "", "roadObjects", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RoadObjectsOnRouteObserver {
    @Deprecated(message = "use #NavigationRoute.upcomingRoadObject instead")
    void onNewRoadObjectsOnTheRoute(@NotNull List<UpcomingRoadObject> roadObjects);
}
