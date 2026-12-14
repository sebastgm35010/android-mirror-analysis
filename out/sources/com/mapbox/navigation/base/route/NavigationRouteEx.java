package com.mapbox.navigation.base.route;

import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.directions.v5.models.StepIntersection;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.mapbox.bindgen.DataRef;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.base.internal.route.RouteCompatibilityCache;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteMissingConditionsCheck;
import com.mapbox.navigator.RouteInterface;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a \u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u0002\u001a\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\f\u001a\u00020\rH\u0002\u001a \u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0014H\u0002\u001a\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007*\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0010*\u00020\u0016H\u0000\u001a\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00140\u0007\u001a\f\u0010\u0018\u001a\u00020\u0014*\u00020\u0001H\u0007\u001a$\u0010\u0018\u001a\u00020\u0014*\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000\u001a\u0012\u0010\u0018\u001a\u00020\u0014*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c\u001a$\u0010\u0018\u001a\u00020\u0014*\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u001eH\u0000\u001a\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007*\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007*\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001c\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006%"}, d2 = {"fakeDirectionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getFakeDirectionsRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "fakeDirectionsRoute$delegate", "Lkotlin/Lazy;", "buildWaypointsFromLegs", "", "Lcom/mapbox/api/directions/v5/models/DirectionsWaypoint;", "routeLegs", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "buildWaypointsFromOptions", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "getDirectionsRoute", "response", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "routeIndex", "", "cache", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "toDirectionsResponse", "Lcom/mapbox/bindgen/DataRef;", "toDirectionsRoutes", "toNavigationRoute", "sdkRouteParser", "Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "useCache", "", "Lcom/mapbox/navigator/RouteInterface;", "responseTimeElapsedSeconds", "", "directionsResponse", "optimiseDirectionsResponse", "toNavigationRoutes", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "NavigationRouteEx")
public final class NavigationRouteEx {

    @NotNull
    private static final Lazy fakeDirectionsRoute$delegate = LazyKt__LazyJVMKt.b(new Function0<DirectionsRoute>() { // from class: com.mapbox.navigation.base.route.NavigationRouteEx$fakeDirectionsRoute$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DirectionsRoute invoke() {
            StepIntersection.Builder builder = StepIntersection.builder();
            Double dValueOf = Double.valueOf(0.0d);
            StepIntersection stepIntersectionBuild = builder.rawLocation(new double[]{0.0d, 0.0d}).build();
            Intrinsics.i(stepIntersectionBuild, "builder()\n        .rawLo…0, 0.0))\n        .build()");
            DirectionsRoute directionsRouteBuild = DirectionsRoute.builder().distance(dValueOf).duration(dValueOf).legs(e.e(RouteLeg.builder().steps(e.e(LegStep.builder().distance(0.0d).duration(0.0d).mode("fake").maneuver(StepManeuver.builder().rawLocation(new double[]{0.0d, 0.0d}).type(StepManeuver.END_OF_ROAD).build()).weight(0.0d).geometry(LineString.fromLngLats((List<Point>) f.n(Point.fromLngLat(0.0d, 0.0d), Point.fromLngLat(0.0d, 0.0d))).toPolyline(6)).intersections(e.e(stepIntersectionBuild)).build())).build())).build();
            Intrinsics.i(directionsRouteBuild, "builder()\n        .dista…akeLegs)\n        .build()");
            return directionsRouteBuild;
        }
    });

    private static final List<DirectionsWaypoint> buildWaypointsFromLegs(List<? extends RouteLeg> list) {
        if (list == null) {
            return null;
        }
        List<? extends RouteLeg> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        int i7 = 0;
        for (Object obj : list2) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            final List<LegStep> listSteps = ((RouteLeg) obj).steps();
            if (listSteps == null) {
                return null;
            }
            Function1<Integer, DirectionsWaypoint> function1 = new Function1<Integer, DirectionsWaypoint>() { // from class: com.mapbox.navigation.base.route.NavigationRouteEx$buildWaypointsFromLegs$1$getWaypointForStepIndex$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return invoke(((Number) obj2).intValue());
                }

                @Nullable
                public final DirectionsWaypoint invoke(int i9) {
                    StepManeuver stepManeuverManeuver;
                    Point pointLocation;
                    LegStep legStep = (LegStep) CollectionsKt___CollectionsKt.j0(listSteps, i9);
                    if (legStep == null || (stepManeuverManeuver = legStep.maneuver()) == null || (pointLocation = stepManeuverManeuver.location()) == null) {
                        return null;
                    }
                    return DirectionsWaypoint.builder().name("").rawLocation(new double[]{pointLocation.longitude(), pointLocation.latitude()}).build();
                }
            };
            ArrayList arrayList2 = new ArrayList();
            if (i7 == 0) {
                DirectionsWaypoint directionsWaypoint = (DirectionsWaypoint) function1.invoke(0);
                if (directionsWaypoint == null) {
                    return null;
                }
                arrayList2.add(directionsWaypoint);
            }
            DirectionsWaypoint directionsWaypoint2 = (DirectionsWaypoint) function1.invoke(Integer.valueOf(f.m(listSteps)));
            if (directionsWaypoint2 == null) {
                return null;
            }
            arrayList2.add(directionsWaypoint2);
            arrayList.add(arrayList2);
            i7 = i8;
        }
        return g.x(arrayList);
    }

    private static final List<DirectionsWaypoint> buildWaypointsFromOptions(RouteOptions routeOptions) {
        List<Integer> listWaypointIndicesList = routeOptions.waypointIndicesList();
        List<Point> listCoordinatesList = routeOptions.coordinatesList();
        Intrinsics.i(listCoordinatesList, "routeOptions.coordinatesList()");
        ArrayList<Point> arrayList = new ArrayList();
        int i7 = 0;
        for (Object obj : listCoordinatesList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            if (listWaypointIndicesList == null || listWaypointIndicesList.contains(Integer.valueOf(i7))) {
                arrayList.add(obj);
            }
            i7 = i8;
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        for (Point point : arrayList) {
            arrayList2.add(DirectionsWaypoint.builder().name("").rawLocation(new double[]{point.longitude(), point.latitude()}).build());
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<NavigationRoute> cache(List<NavigationRoute> list) {
        RouteCompatibilityCache.INSTANCE.cacheCreationResult(list);
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectionsRoute getDirectionsRoute(DirectionsResponse directionsResponse, int i7, RouteOptions routeOptions) {
        DirectionsRoute directionsRouteBuild = directionsResponse.routes().get(i7).toBuilder().requestUuid(directionsResponse.uuid()).routeIndex(String.valueOf(i7)).routeOptions(routeOptions).build();
        Intrinsics.i(directionsRouteBuild, "response.routes()[routeI…Options)\n        .build()");
        return directionsRouteBuild;
    }

    private static final DirectionsRoute getFakeDirectionsRoute() {
        return (DirectionsRoute) fakeDirectionsRoute$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public static final DirectionsResponse toDirectionsResponse(@NotNull DataRef dataRef) {
        Intrinsics.j(dataRef, "<this>");
        ByteBuffer buffer = dataRef.getBuffer();
        Intrinsics.i(buffer, "buffer");
        InputStreamReader inputStreamReader = new InputStreamReader(new ByteBufferBackedInputStream(buffer));
        try {
            DirectionsResponse directionsResponseFromJson = DirectionsResponse.fromJson(inputStreamReader);
            CloseableKt.a(inputStreamReader, null);
            Intrinsics.i(directionsResponseFromJson, "reader.use { reader ->\n …se.fromJson(reader)\n    }");
            return directionsResponseFromJson;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.a(inputStreamReader, th);
                throw th2;
            }
        }
    }

    @NotNull
    public static final List<DirectionsRoute> toDirectionsRoutes(@NotNull List<NavigationRoute> list) {
        Intrinsics.j(list, "<this>");
        List<NavigationRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            DirectionsRoute directionsRoute = ((NavigationRoute) it.next()).getDirectionsRoute();
            DirectionsRouteMissingConditionsCheck.INSTANCE.checkDirectionsRoute$libnavigation_base_release(directionsRoute);
            arrayList.add(directionsRoute);
        }
        return arrayList;
    }

    @Deprecated(message = "NavigationRoute requires routerOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "toNavigationRoute(routerOrigin)", imports = {}))
    @NotNull
    public static final NavigationRoute toNavigationRoute(@NotNull DirectionsRoute directionsRoute) {
        Intrinsics.j(directionsRoute, "<this>");
        return toNavigationRoute(directionsRoute, SDKRouteParser.INSTANCE.getDefault(), (RouterOrigin) new RouterOrigin.Custom(), true);
    }

    @Deprecated(message = "NavigationRoute requires routerOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "toNavigationRoutes(routerOrigin)", imports = {}))
    @NotNull
    public static final List<NavigationRoute> toNavigationRoutes(@NotNull List<? extends DirectionsRoute> list) {
        Intrinsics.j(list, "<this>");
        List<? extends DirectionsRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toNavigationRoute((DirectionsRoute) it.next(), new RouterOrigin.Custom()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationRoute cache(NavigationRoute navigationRoute) {
        RouteCompatibilityCache.INSTANCE.cacheCreationResult(e.e(navigationRoute));
        return navigationRoute;
    }

    @NotNull
    public static final NavigationRoute toNavigationRoute(@NotNull DirectionsRoute directionsRoute, @NotNull RouterOrigin routerOrigin) {
        Intrinsics.j(directionsRoute, "<this>");
        Intrinsics.j(routerOrigin, "routerOrigin");
        return toNavigationRoute(directionsRoute, SDKRouteParser.INSTANCE.getDefault(), routerOrigin, true);
    }

    @NotNull
    public static final NavigationRoute toNavigationRoute(@NotNull DirectionsRoute directionsRoute, @NotNull SDKRouteParser sdkRouteParser, @NotNull RouterOrigin routerOrigin, boolean z6) {
        NavigationRoute navigationRoute;
        Intrinsics.j(directionsRoute, "<this>");
        Intrinsics.j(sdkRouteParser, "sdkRouteParser");
        Intrinsics.j(routerOrigin, "routerOrigin");
        DirectionsRouteMissingConditionsCheck.INSTANCE.checkDirectionsRoute$libnavigation_base_release(directionsRoute);
        if (z6 && (navigationRoute = RouteCompatibilityCache.INSTANCE.getFor(directionsRoute)) != null) {
            return navigationRoute;
        }
        RouteOptions routeOptions = directionsRoute.routeOptions();
        if (routeOptions != null) {
            String strRouteIndex = directionsRoute.routeIndex();
            Integer numValueOf = strRouteIndex == null ? null : Integer.valueOf(Integer.parseInt(strRouteIndex));
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                int i7 = iIntValue + 1;
                DirectionsRoute[] directionsRouteArr = new DirectionsRoute[i7];
                int i8 = 0;
                while (i8 < i7) {
                    directionsRouteArr[i8] = i8 != iIntValue ? getFakeDirectionsRoute().toBuilder().routeIndex(String.valueOf(i8)).build() : directionsRoute;
                    i8++;
                }
                List<DirectionsWaypoint> listBuildWaypointsFromLegs = buildWaypointsFromLegs(directionsRoute.legs());
                if (listBuildWaypointsFromLegs == null) {
                    listBuildWaypointsFromLegs = buildWaypointsFromOptions(routeOptions);
                }
                DirectionsResponse response = DirectionsResponse.builder().routes(ArraysKt___ArraysKt.z0(directionsRouteArr)).code("Ok").waypoints(listBuildWaypointsFromLegs).uuid(directionsRoute.requestUuid()).build();
                NavigationRoute.Companion companion = NavigationRoute.INSTANCE;
                Intrinsics.i(response, "response");
                return companion.create$libnavigation_base_release(response, routeOptions, sdkRouteParser, routerOrigin, null).get(iIntValue);
            }
            throw new IllegalArgumentException("Provided DirectionsRoute has to have #routeIndex property set.\nIf the route was generated independently of Nav SDK,\nrebuild the object and assign the index based on the position in the response collection.".toString());
        }
        throw new IllegalArgumentException("Provided DirectionsRoute has to have #routeOptions property set.\nIf the route was generated independently of Nav SDK,\nrebuild the object and assign the options based on the used request URL.".toString());
    }

    @NotNull
    public static final List<NavigationRoute> toNavigationRoutes(@NotNull List<? extends DirectionsRoute> list, @NotNull RouterOrigin routerOrigin) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(routerOrigin, "routerOrigin");
        List<? extends DirectionsRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toNavigationRoute((DirectionsRoute) it.next(), routerOrigin));
        }
        return arrayList;
    }

    @NotNull
    public static final NavigationRoute toNavigationRoute(@NotNull RouteInterface routeInterface, long j7, @NotNull DirectionsResponse directionsResponse, boolean z6) {
        Intrinsics.j(routeInterface, "<this>");
        Intrinsics.j(directionsResponse, "directionsResponse");
        List<DirectionsRoute> listRoutes = directionsResponse.routes();
        Intrinsics.i(listRoutes, "directionsResponse.routes()");
        DirectionsRoute directionsRoute = (DirectionsRoute) CollectionsKt___CollectionsKt.j0(listRoutes, routeInterface.getRouteIndex());
        Integer numRefreshTtl = directionsRoute == null ? null : DirectionsRouteEx.refreshTtl(directionsRoute);
        RouteOptions routeOptionsFromUrl = RouteOptions.fromUrl(new URL(routeInterface.getRequestUri()));
        Intrinsics.i(routeOptionsFromUrl, "fromUrl(URL(requestUri))");
        DirectionsResponse response = z6 ? directionsResponse.toBuilder().routes(f.k()).build() : directionsResponse;
        int routeIndex = routeInterface.getRouteIndex();
        DirectionsRoute directionsRoute2 = getDirectionsRoute(directionsResponse, routeInterface.getRouteIndex(), routeOptionsFromUrl);
        Long lValueOf = numRefreshTtl != null ? Long.valueOf(((long) numRefreshTtl.intValue()) + j7) : null;
        Intrinsics.i(response, "response");
        return cache(new NavigationRoute(response, routeIndex, routeOptionsFromUrl, directionsRoute2, routeInterface, lValueOf));
    }
}
