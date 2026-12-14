package com.mapbox.navigation.base.internal.route;

import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.DirectionsJsonObject;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.api.directions.v5.models.Incident;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.Time;
import com.mapbox.navigator.RouteInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.collections.t;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010\u000b\u001a2\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0002\u001a\u0018\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007\u001a=\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007¢\u0006\u0002\u0010\u001f\u001a\n\u0010 \u001a\u00020!*\u00020\u0004\u001a\n\u0010\"\u001a\u00020#*\u00020\u0004\u001a\n\u0010$\u001a\u00020\u0004*\u00020\u0004\u001a\u0089\u0001\u0010%\u001a\u00020\u0004*\u00020\u00042\u0006\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\b2\u0010\u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010\r2\u0016\u0010*\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020+\u0018\u00010\r\u0018\u00010\r2\u0016\u0010,\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020-\u0018\u00010\r\u0018\u00010\r2\u0010\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010/\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0002\u00100\u001a\"\u00101\u001a\u00020\u0004*\u00020#2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00102\u001a\u00020!\u001a\u001e\u00103\u001a\u00020\u0004*\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u001c2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007\u001a*\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040\r*\b\u0012\u0004\u0012\u00020\u00130\r2\u0006\u0010\u0002\u001a\u00020\u001c2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0007\u001aM\u00105\u001a\u00020\u0004*\u00020\u00042\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001307¢\u0006\u0002\b82\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020:07¢\u0006\u0002\b82\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010<\u001a\u0019\u0010=\u001a\u00020\u0004*\u00020\u00042\b\u0010;\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010>\u001a1\u0010?\u001a\u00020@*\u00020@2\u0014\u0010A\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020C\u0018\u00010B2\b\u0010D\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010E\u001a.\u0010F\u001a\u00020@*\u00020@2\u000e\u0010G\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010\r2\u0010\u0010.\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rH\u0002\u001a*\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\r*\b\u0012\u0004\u0012\u00020J0\r2\u0006\u0010K\u001a\u00020\u00132\b\u0010L\u001a\u0004\u0018\u00010)H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0015\u0010\u0002\u001a\u00020\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006M"}, d2 = {"ROUTE_REFRESH_LOG_CATEGORY", "", "routerOrigin", "Lcom/mapbox/navigator/RouterOrigin;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "getRouterOrigin", "(Lcom/mapbox/navigation/base/route/NavigationRoute;)Lcom/mapbox/navigator/RouterOrigin;", "adjustedIndex", "", "offsetIndex", "originalIndex", "(ILjava/lang/Integer;)I", "buildNewWaypoints", "", "Lcom/mapbox/api/directions/v5/models/DirectionsWaypoint;", "oldWaypoints", "updatedWaypoints", "createNavigationRoute", "directionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "sdkRouteParser", "Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "createNavigationRoutes", "directionsResponse", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeParser", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "responseTimeElapsedSeconds", "", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;Lcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigation/base/internal/SDKRouteParser;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/Long;)Ljava/util/List;", SDKConfigParams.KEY_IS_EXPIRED, "", "nativeRoute", "Lcom/mapbox/navigator/RouteInterface;", "refreshNativePeer", "refreshRoute", "initialLegIndex", "currentLegGeometryIndex", "legAnnotations", "Lcom/mapbox/api/directions/v5/models/LegAnnotation;", "incidents", "Lcom/mapbox/api/directions/v5/models/Incident;", "closures", "Lcom/mapbox/api/directions/v5/models/Closure;", Constants.RouteResponse.KEY_WAYPOINTS, "refreshTtl", "(Lcom/mapbox/navigation/base/route/NavigationRoute;ILjava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;JLjava/lang/Integer;)Lcom/mapbox/navigation/base/route/NavigationRoute;", "toNavigationRoute", "optimiseDirectionsResponseStructure", "toTestNavigationRoute", "toTestNavigationRoutes", "update", "directionsRouteBlock", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "directionsResponseBlock", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse$Builder;", "newExpirationTimeElapsedSeconds", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;)Lcom/mapbox/navigation/base/route/NavigationRoute;", "updateExpirationTime", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Ljava/lang/Long;)Lcom/mapbox/navigation/base/route/NavigationRoute;", "updateRefreshTtl", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute$Builder;", "oldUnrecognizedProperties", "", "Lcom/google/gson/JsonElement;", "newRefreshTtl", "(Lcom/mapbox/api/directions/v5/models/DirectionsRoute$Builder;Ljava/util/Map;Ljava/lang/Integer;)Lcom/mapbox/api/directions/v5/models/DirectionsRoute$Builder;", "updateRouteDurationBasedOnLegsDurationAndChargeTime", "updateLegs", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "updateSteps", "Lcom/mapbox/api/directions/v5/models/LegStep;", PlaceTypes.ROUTE, "mergedAnnotation", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "NavigationRouteEx")
public final class NavigationRouteEx {

    @NotNull
    private static final String ROUTE_REFRESH_LOG_CATEGORY = "RouteRefresh";

    private static final int adjustedIndex(int i7, Integer num) {
        return i7 + (num == null ? 0 : num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List<DirectionsWaypoint> buildNewWaypoints(List<? extends DirectionsWaypoint> list, List<? extends DirectionsWaypoint> list2) {
        if (list == 0 || list2 == null) {
            return list;
        }
        List<? extends DirectionsWaypoint> list3 = list;
        ArrayList arrayList = new ArrayList(g.v(list3, 10));
        int i7 = 0;
        for (Object obj : list3) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            DirectionsWaypoint directionsWaypoint = (DirectionsWaypoint) obj;
            DirectionsWaypoint directionsWaypoint2 = (DirectionsWaypoint) CollectionsKt___CollectionsKt.j0(list2, i7);
            if (directionsWaypoint2 != null) {
                directionsWaypoint = directionsWaypoint2;
            }
            arrayList.add(directionsWaypoint);
            i7 = i8;
        }
        return arrayList;
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    public static final NavigationRoute createNavigationRoute(@NotNull DirectionsRoute directionsRoute, @NotNull SDKRouteParser sdkRouteParser) {
        Intrinsics.j(directionsRoute, "directionsRoute");
        Intrinsics.j(sdkRouteParser, "sdkRouteParser");
        return toTestNavigationRoute(directionsRoute, new RouterOrigin.Custom(), sdkRouteParser);
    }

    @VisibleForTesting
    @NotNull
    public static final List<NavigationRoute> createNavigationRoutes(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions, @NotNull SDKRouteParser routeParser, @NotNull RouterOrigin routerOrigin, @Nullable Long l6) {
        Intrinsics.j(directionsResponse, "directionsResponse");
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(routeParser, "routeParser");
        Intrinsics.j(routerOrigin, "routerOrigin");
        return NavigationRoute.INSTANCE.create$libnavigation_base_release(directionsResponse, routeOptions, routeParser, routerOrigin, l6);
    }

    @NotNull
    public static final com.mapbox.navigator.RouterOrigin getRouterOrigin(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        com.mapbox.navigator.RouterOrigin routerOrigin = navigationRoute.getNativeRoute().getRouterOrigin();
        Intrinsics.i(routerOrigin, "nativeRoute.routerOrigin");
        return routerOrigin;
    }

    public static final boolean isExpired(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        Long expirationTimeElapsedSeconds = navigationRoute.getExpirationTimeElapsedSeconds();
        if (expirationTimeElapsedSeconds == null) {
            return false;
        }
        return Time.SystemClockImpl.INSTANCE.seconds() >= expirationTimeElapsedSeconds.longValue();
    }

    @NotNull
    public static final RouteInterface nativeRoute(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        return navigationRoute.getNativeRoute();
    }

    @NotNull
    public static final NavigationRoute refreshNativePeer(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        return NavigationRoute.copy$libnavigation_base_release$default(navigationRoute, null, null, 0, null, null, null, 63, null);
    }

    @WorkerThread
    @NotNull
    public static final NavigationRoute refreshRoute(@NotNull final NavigationRoute navigationRoute, int i7, @Nullable Integer num, @Nullable List<? extends LegAnnotation> list, @Nullable List<? extends List<? extends Incident>> list2, @Nullable List<? extends List<? extends Closure>> list3, @Nullable final List<? extends DirectionsWaypoint> list4, long j7, @Nullable final Integer num2) {
        final ArrayList arrayList;
        List<Double> listDuration;
        Double dValueOf;
        List list5;
        ArrayList arrayList2;
        List list6;
        ArrayList arrayList3;
        char c7;
        Intrinsics.j(navigationRoute, "<this>");
        List<RouteLeg> listLegs = navigationRoute.getDirectionsRoute().legs();
        if (listLegs == null) {
            arrayList = null;
        } else {
            List<RouteLeg> list7 = listLegs;
            char c8 = '\n';
            arrayList = new ArrayList(g.v(list7, 10));
            int i8 = 0;
            for (Object obj : list7) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    f.u();
                }
                RouteLeg routeLegBuild = (RouteLeg) obj;
                if (i8 < i7) {
                    c7 = c8;
                } else {
                    LegAnnotation legAnnotation = list == 0 ? null : (LegAnnotation) CollectionsKt___CollectionsKt.j0(list, i8);
                    int iIntValue = (i8 != i7 || num == null) ? 0 : num.intValue();
                    LegAnnotation refreshedAnnotations = AnnotationsRefresher.INSTANCE.getRefreshedAnnotations(routeLegBuild.annotation(), legAnnotation, iIntValue);
                    RouteLeg.Builder builder = routeLegBuild.toBuilder();
                    if (refreshedAnnotations == null || (listDuration = refreshedAnnotations.duration()) == null) {
                        dValueOf = null;
                    } else {
                        double dDoubleValue = 0;
                        for (Double it : listDuration) {
                            Intrinsics.i(it, "it");
                            dDoubleValue += it.doubleValue();
                        }
                        dValueOf = Double.valueOf(dDoubleValue);
                    }
                    if (dValueOf == null) {
                        dValueOf = routeLegBuild.duration();
                    }
                    RouteLeg.Builder builderAnnotation = builder.duration(dValueOf).annotation(refreshedAnnotations);
                    if (list2 == null || (list5 = (List) CollectionsKt___CollectionsKt.j0(list2, i8)) == null) {
                        arrayList2 = null;
                    } else {
                        List<Incident> list8 = list5;
                        arrayList2 = new ArrayList(g.v(list8, 10));
                        for (Incident incident : list8) {
                            arrayList2.add(incident.toBuilder().geometryIndexStart(Integer.valueOf(adjustedIndex(iIntValue, incident.geometryIndexStart()))).geometryIndexEnd(Integer.valueOf(adjustedIndex(iIntValue, incident.geometryIndexEnd()))).build());
                        }
                    }
                    RouteLeg.Builder builderIncidents = builderAnnotation.incidents(arrayList2);
                    if (list3 == null || (list6 = (List) CollectionsKt___CollectionsKt.j0(list3, i8)) == null) {
                        arrayList3 = null;
                        c7 = '\n';
                    } else {
                        List<Closure> list9 = list6;
                        c7 = '\n';
                        arrayList3 = new ArrayList(g.v(list9, 10));
                        for (Closure closure : list9) {
                            arrayList3.add(closure.toBuilder().geometryIndexStart(Integer.valueOf(adjustedIndex(iIntValue, closure.geometryIndexStart()))).geometryIndexEnd(Integer.valueOf(adjustedIndex(iIntValue, closure.geometryIndexEnd()))).build());
                        }
                    }
                    RouteLeg.Builder builderClosures = builderIncidents.closures(arrayList3);
                    List<LegStep> listSteps = routeLegBuild.steps();
                    routeLegBuild = builderClosures.steps(listSteps == null ? null : updateSteps(listSteps, navigationRoute.getDirectionsRoute(), refreshedAnnotations)).build();
                }
                arrayList.add(routeLegBuild);
                c8 = c7;
                i8 = i9;
            }
        }
        Function1<DirectionsRoute, DirectionsRoute> function1 = new Function1<DirectionsRoute, DirectionsRoute>() { // from class: com.mapbox.navigation.base.internal.route.NavigationRouteEx$refreshRoute$directionsRouteBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final DirectionsRoute invoke(@NotNull DirectionsRoute directionsRoute) {
                Intrinsics.j(directionsRoute, "$this$null");
                DirectionsRoute.Builder builderWaypoints = directionsRoute.toBuilder().legs(arrayList).waypoints(NavigationRouteEx.buildNewWaypoints(directionsRoute.waypoints(), list4));
                Intrinsics.i(builderWaypoints, "toBuilder()\n            ….waypoints(), waypoints))");
                DirectionsRoute directionsRouteBuild = NavigationRouteEx.updateRefreshTtl(NavigationRouteEx.updateRouteDurationBasedOnLegsDurationAndChargeTime(builderWaypoints, arrayList, NavigationRouteEx.buildNewWaypoints(navigationRoute.getWaypoints(), list4)), directionsRoute.getUnrecognizedJsonProperties(), num2).build();
                Intrinsics.i(directionsRouteBuild, "toBuilder()\n            …Ttl)\n            .build()");
                return directionsRouteBuild;
            }
        };
        Function1<DirectionsResponse.Builder, DirectionsResponse.Builder> function2 = new Function1<DirectionsResponse.Builder, DirectionsResponse.Builder>() { // from class: com.mapbox.navigation.base.internal.route.NavigationRouteEx$refreshRoute$directionsResponseBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final DirectionsResponse.Builder invoke(@NotNull DirectionsResponse.Builder builder2) {
                Intrinsics.j(builder2, "$this$null");
                DirectionsResponse.Builder builderWaypoints = builder2.waypoints(NavigationRouteEx.buildNewWaypoints(navigationRoute.getDirectionsResponse().waypoints(), list4));
                Intrinsics.i(builderWaypoints, "waypoints(buildNewWaypoi….waypoints(), waypoints))");
                return builderWaypoints;
            }
        };
        Long lValueOf = num2 == null ? null : Long.valueOf(((long) num2.intValue()) + j7);
        if (lValueOf == null) {
            lValueOf = navigationRoute.getExpirationTimeElapsedSeconds();
        }
        return update(navigationRoute, function1, function2, lValueOf);
    }

    @NotNull
    public static final NavigationRoute toNavigationRoute(@NotNull RouteInterface routeInterface, long j7, @NotNull DirectionsResponse directionsResponse, boolean z6) {
        Intrinsics.j(routeInterface, "<this>");
        Intrinsics.j(directionsResponse, "directionsResponse");
        return com.mapbox.navigation.base.route.NavigationRouteEx.toNavigationRoute(routeInterface, j7, directionsResponse, z6);
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    public static final NavigationRoute toTestNavigationRoute(@NotNull DirectionsRoute directionsRoute, @NotNull RouterOrigin routerOrigin, @NotNull SDKRouteParser sdkRouteParser) {
        Intrinsics.j(directionsRoute, "<this>");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(sdkRouteParser, "sdkRouteParser");
        return com.mapbox.navigation.base.route.NavigationRouteEx.toNavigationRoute(directionsRoute, sdkRouteParser, routerOrigin, false);
    }

    public static /* synthetic */ NavigationRoute toTestNavigationRoute$default(DirectionsRoute directionsRoute, RouterOrigin routerOrigin, SDKRouteParser sDKRouteParser, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            sDKRouteParser = SDKRouteParser.INSTANCE.getDefault();
        }
        return toTestNavigationRoute(directionsRoute, routerOrigin, sDKRouteParser);
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    public static final List<NavigationRoute> toTestNavigationRoutes(@NotNull List<? extends DirectionsRoute> list, @NotNull RouterOrigin routerOrigin, @NotNull SDKRouteParser sdkRouteParser) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Intrinsics.j(sdkRouteParser, "sdkRouteParser");
        List<? extends DirectionsRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toTestNavigationRoute((DirectionsRoute) it.next(), routerOrigin, sdkRouteParser));
        }
        return arrayList;
    }

    public static /* synthetic */ List toTestNavigationRoutes$default(List list, RouterOrigin routerOrigin, SDKRouteParser sDKRouteParser, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            sDKRouteParser = SDKRouteParser.INSTANCE.getDefault();
        }
        return toTestNavigationRoutes(list, routerOrigin, sDKRouteParser);
    }

    @NotNull
    public static final NavigationRoute update(@NotNull NavigationRoute navigationRoute, @NotNull Function1<? super DirectionsRoute, ? extends DirectionsRoute> directionsRouteBlock, @NotNull Function1<? super DirectionsResponse.Builder, ? extends DirectionsResponse.Builder> directionsResponseBlock, @Nullable Long l6) {
        Intrinsics.j(navigationRoute, "<this>");
        Intrinsics.j(directionsRouteBlock, "directionsRouteBlock");
        Intrinsics.j(directionsResponseBlock, "directionsResponseBlock");
        DirectionsRoute directionsRoute = (DirectionsRoute) directionsRouteBlock.invoke(navigationRoute.getDirectionsRoute());
        DirectionsResponse.Builder builder = navigationRoute.getDirectionsResponse().toBuilder();
        Intrinsics.i(builder, "directionsResponse.toBuilder()");
        DirectionsResponse directionsResponseBuild = ((DirectionsResponse.Builder) directionsResponseBlock.invoke(builder)).build();
        Intrinsics.i(directionsResponseBuild, "build()");
        return NavigationRoute.copy$libnavigation_base_release$default(navigationRoute, directionsResponseBuild, directionsRoute, 0, null, null, l6, 28, null);
    }

    public static /* synthetic */ NavigationRoute update$default(NavigationRoute navigationRoute, Function1 function1, Function1 function2, Long l6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            l6 = navigationRoute.getExpirationTimeElapsedSeconds();
        }
        return update(navigationRoute, function1, function2, l6);
    }

    @NotNull
    public static final NavigationRoute updateExpirationTime(@NotNull NavigationRoute navigationRoute, @Nullable Long l6) {
        Intrinsics.j(navigationRoute, "<this>");
        navigationRoute.setExpirationTimeElapsedSeconds$libnavigation_base_release(l6);
        return navigationRoute;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectionsRoute.Builder updateRefreshTtl(DirectionsRoute.Builder builder, Map<String, ? extends JsonElement> map, Integer num) {
        if (num != null) {
            if (map == null) {
                map = t.i();
            }
            Map mapY = t.y(map);
            mapY.put(Constants.RouteResponse.KEY_REFRESH_TTL, new JsonPrimitive(num));
            Unit unit = Unit.f48771a;
            DirectionsJsonObject.Builder builderUnrecognizedJsonProperties = builder.unrecognizedJsonProperties(mapY);
            Intrinsics.i(builderUnrecognizedJsonProperties, "{\n        unrecognizedJs…        }\n        )\n    }");
            return (DirectionsRoute.Builder) builderUnrecognizedJsonProperties;
        }
        if (map == null || map.isEmpty()) {
            return builder;
        }
        Map mapY2 = t.y(map);
        mapY2.remove(Constants.RouteResponse.KEY_REFRESH_TTL);
        Unit unit2 = Unit.f48771a;
        DirectionsJsonObject.Builder builderUnrecognizedJsonProperties2 = builder.unrecognizedJsonProperties(mapY2);
        Intrinsics.i(builderUnrecognizedJsonProperties2, "{\n            unrecogniz…}\n            )\n        }");
        return (DirectionsRoute.Builder) builderUnrecognizedJsonProperties2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectionsRoute.Builder updateRouteDurationBasedOnLegsDurationAndChargeTime(DirectionsRoute.Builder builder, List<? extends RouteLeg> list, List<? extends DirectionsWaypoint> list2) {
        Map<String, JsonElement> unrecognizedJsonProperties;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        if (list == null) {
            return builder;
        }
        Iterator<? extends RouteLeg> it = list.iterator();
        double asDouble = 0.0d;
        while (it.hasNext()) {
            Double dDuration = it.next().duration();
            if (dDuration == null) {
                return builder;
            }
            asDouble += dDuration.doubleValue();
        }
        if (list2 != null) {
            for (DirectionsWaypoint directionsWaypoint : list2) {
                if (directionsWaypoint != null && (unrecognizedJsonProperties = directionsWaypoint.getUnrecognizedJsonProperties()) != null && (jsonElement = unrecognizedJsonProperties.get(TtmlNode.TAG_METADATA)) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("charge_time")) != null) {
                    asDouble += jsonElement2.getAsDouble();
                }
            }
        }
        builder.duration(Double.valueOf(asDouble));
        return builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final List<LegStep> updateSteps(List<? extends LegStep> list, DirectionsRoute directionsRoute, LegAnnotation legAnnotation) {
        List<Double> listDuration = legAnnotation == null ? null : legAnnotation.duration();
        if (listDuration == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int i8 = 0;
        for (Object obj : list) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            LegStep legStep = (LegStep) obj;
            int size = DecodeUtils.stepGeometryToPoints(directionsRoute, legStep).size();
            if (size < 2) {
                LoggerProviderKt.logE("step at " + i7 + " has less than 2 points, unable to update duration", ROUTE_REFRESH_LOG_CATEGORY);
                return list;
            }
            int i10 = size - 1;
            LegStep legStepBuild = legStep.toBuilder().duration(CollectionsKt___CollectionsKt.L0(CollectionsKt___CollectionsKt.M0(CollectionsKt___CollectionsKt.a0(listDuration, i8), i10))).build();
            Intrinsics.i(legStepBuild, "step.toBuilder().duration(updatedDuration).build()");
            arrayList.add(legStepBuild);
            i8 += i10;
            i7 = i9;
        }
        return arrayList;
    }
}
