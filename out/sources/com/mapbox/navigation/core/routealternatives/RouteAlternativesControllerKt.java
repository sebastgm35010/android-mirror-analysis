package com.mapbox.navigation.core.routealternatives;

import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.RouteAlternative;
import com.mapbox.navigator.RouteIntersection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002\u001a\f\u0010\u0005\u001a\u00020\b*\u00020\tH\u0002¨\u0006\n"}, d2 = {"mapToMetadata", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "Lcom/mapbox/navigator/RouteAlternative;", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "mapToPlatform", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteInfo;", "Lcom/mapbox/navigator/AlternativeRouteInfo;", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;", "Lcom/mapbox/navigator/RouteIntersection;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouteAlternativesControllerKt {
    @NotNull
    public static final AlternativeRouteMetadata mapToMetadata(@NotNull RouteAlternative routeAlternative, @NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(routeAlternative, "<this>");
        Intrinsics.j(navigationRoute, "navigationRoute");
        RouteIntersection alternativeRouteFork = routeAlternative.getAlternativeRouteFork();
        Intrinsics.i(alternativeRouteFork, "alternativeRouteFork");
        AlternativeRouteIntersection alternativeRouteIntersectionMapToPlatform = mapToPlatform(alternativeRouteFork);
        RouteIntersection mainRouteFork = routeAlternative.getMainRouteFork();
        Intrinsics.i(mainRouteFork, "mainRouteFork");
        AlternativeRouteIntersection alternativeRouteIntersectionMapToPlatform2 = mapToPlatform(mainRouteFork);
        com.mapbox.navigator.AlternativeRouteInfo infoFromFork = routeAlternative.getInfoFromFork();
        Intrinsics.i(infoFromFork, "infoFromFork");
        AlternativeRouteInfo alternativeRouteInfoMapToPlatform = mapToPlatform(infoFromFork);
        com.mapbox.navigator.AlternativeRouteInfo infoFromStart = routeAlternative.getInfoFromStart();
        Intrinsics.i(infoFromStart, "infoFromStart");
        return new AlternativeRouteMetadata(navigationRoute, alternativeRouteIntersectionMapToPlatform, alternativeRouteIntersectionMapToPlatform2, alternativeRouteInfoMapToPlatform, mapToPlatform(infoFromStart), routeAlternative.getId());
    }

    private static final AlternativeRouteIntersection mapToPlatform(RouteIntersection routeIntersection) {
        Point location = routeIntersection.getLocation();
        Intrinsics.i(location, "location");
        return new AlternativeRouteIntersection(location, routeIntersection.getGeometryIndex(), routeIntersection.getSegmentIndex(), routeIntersection.getLegIndex());
    }

    private static final AlternativeRouteInfo mapToPlatform(com.mapbox.navigator.AlternativeRouteInfo alternativeRouteInfo) {
        return new AlternativeRouteInfo(alternativeRouteInfo.getDistance(), alternativeRouteInfo.getDuration());
    }
}
