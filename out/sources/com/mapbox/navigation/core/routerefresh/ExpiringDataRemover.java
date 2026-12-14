package com.mapbox.navigation.core.routerefresh;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.Incident;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.navigation.base.internal.route.NavigationRouteEx;
import com.mapbox.navigation.base.internal.time.TimeParserKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.internal.RouteProgressData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routerefresh/ExpiringDataRemover;", "", "localDateProvider", "Lkotlin/Function0;", "Ljava/util/Date;", "(Lkotlin/jvm/functions/Function0;)V", "removeExpiredDataFromLeg", "Lcom/mapbox/api/directions/v5/models/RouteLeg;", "leg", "removeExpiringDataFromRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", PlaceTypes.ROUTE, "currentLegIndex", "", "removeExpiringDataFromRoutesProgressData", "Lcom/mapbox/navigation/core/routerefresh/RoutesRefresherResult;", "routesRefresherResult", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExpiringDataRemover {

    @NotNull
    private final Function0<Date> localDateProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public ExpiringDataRemover(@NotNull Function0<? extends Date> localDateProvider) {
        Intrinsics.j(localDateProvider, "localDateProvider");
        this.localDateProvider = localDateProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RouteLeg removeExpiredDataFromLeg(RouteLeg leg) {
        ArrayList arrayList;
        ArrayList arrayList2;
        LegAnnotation legAnnotationBuild;
        LegAnnotation legAnnotationAnnotation = leg.annotation();
        RouteLeg.Builder builder = leg.toBuilder();
        ArrayList arrayList3 = null;
        if (legAnnotationAnnotation == null) {
            legAnnotationBuild = null;
        } else {
            LegAnnotation.Builder builder2 = legAnnotationAnnotation.toBuilder();
            List<String> listCongestion = legAnnotationAnnotation.congestion();
            if (listCongestion == null) {
                arrayList = null;
            } else {
                List<String> list = listCongestion;
                arrayList = new ArrayList(g.v(list, 10));
                for (String str : list) {
                    arrayList.add("unknown");
                }
            }
            LegAnnotation.Builder builderCongestion = builder2.congestion(arrayList);
            List<Integer> listCongestionNumeric = legAnnotationAnnotation.congestionNumeric();
            if (listCongestionNumeric == null) {
                arrayList2 = null;
            } else {
                List<Integer> list2 = listCongestionNumeric;
                arrayList2 = new ArrayList(g.v(list2, 10));
                for (Integer num : list2) {
                    arrayList2.add(null);
                }
            }
            legAnnotationBuild = builderCongestion.congestionNumeric(arrayList2).build();
        }
        RouteLeg.Builder builderAnnotation = builder.annotation(legAnnotationBuild);
        List<Incident> listIncidents = leg.incidents();
        if (listIncidents != null) {
            arrayList3 = new ArrayList();
            for (Object obj : listIncidents) {
                Date iSO8601DateToLocalTimeOrNull = TimeParserKt.parseISO8601DateToLocalTimeOrNull(((Incident) obj).endTime());
                if (iSO8601DateToLocalTimeOrNull == null || iSO8601DateToLocalTimeOrNull.compareTo((Date) this.localDateProvider.invoke()) > 0) {
                    arrayList3.add(obj);
                }
            }
        }
        RouteLeg routeLegBuild = builderAnnotation.incidents(arrayList3).build();
        Intrinsics.i(routeLegBuild, "leg.toBuilder()\n        …   )\n            .build()");
        return routeLegBuild;
    }

    private final NavigationRoute removeExpiringDataFromRoute(NavigationRoute route, final int currentLegIndex) {
        final List<RouteLeg> listLegs = route.getDirectionsRoute().legs();
        return NavigationRouteEx.update$default(route, new Function1<DirectionsRoute, DirectionsRoute>() { // from class: com.mapbox.navigation.core.routerefresh.ExpiringDataRemover$removeExpiringDataFromRoute$directionsRouteBlock$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final DirectionsRoute invoke(@NotNull DirectionsRoute directionsRoute) {
                ArrayList arrayList;
                Intrinsics.j(directionsRoute, "$this$null");
                DirectionsRoute.Builder builder = directionsRoute.toBuilder();
                List<RouteLeg> list = listLegs;
                if (list == null) {
                    arrayList = null;
                } else {
                    List<RouteLeg> list2 = list;
                    int i7 = currentLegIndex;
                    ExpiringDataRemover expiringDataRemover = this;
                    ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
                    int i8 = 0;
                    for (Object obj : list2) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            f.u();
                        }
                        RouteLeg leg = (RouteLeg) obj;
                        if (i8 >= i7) {
                            Intrinsics.i(leg, "leg");
                            leg = expiringDataRemover.removeExpiredDataFromLeg(leg);
                        }
                        arrayList2.add(leg);
                        i8 = i9;
                    }
                    arrayList = arrayList2;
                }
                DirectionsRoute directionsRouteBuild = builder.legs(arrayList).build();
                Intrinsics.i(directionsRouteBuild, "toBuilder().legs(\n      …  }\n            ).build()");
                return directionsRouteBuild;
            }
        }, new Function1<DirectionsResponse.Builder, DirectionsResponse.Builder>() { // from class: com.mapbox.navigation.core.routerefresh.ExpiringDataRemover.removeExpiringDataFromRoute.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final DirectionsResponse.Builder invoke(@NotNull DirectionsResponse.Builder update) {
                Intrinsics.j(update, "$this$update");
                return update;
            }
        }, null, 4, null);
    }

    @NotNull
    public final RoutesRefresherResult removeExpiringDataFromRoutesProgressData(@NotNull RoutesRefresherResult routesRefresherResult) {
        Intrinsics.j(routesRefresherResult, "routesRefresherResult");
        NavigationRoute navigationRouteRemoveExpiringDataFromRoute = removeExpiringDataFromRoute(routesRefresherResult.getPrimaryRouteRefresherResult().getRoute(), routesRefresherResult.getPrimaryRouteRefresherResult().getRouteProgressData().getLegIndex());
        List<RouteRefresherResult<RouteProgressData>> alternativesRouteRefresherResults = routesRefresherResult.getAlternativesRouteRefresherResults();
        ArrayList arrayList = new ArrayList(g.v(alternativesRouteRefresherResults, 10));
        Iterator<T> it = alternativesRouteRefresherResults.iterator();
        while (it.hasNext()) {
            RouteRefresherResult routeRefresherResult = (RouteRefresherResult) it.next();
            NavigationRoute route = routeRefresherResult.getRoute();
            RouteProgressData routeProgressData = (RouteProgressData) routeRefresherResult.getRouteProgressData();
            arrayList.add(new RouteRefresherResult(removeExpiringDataFromRoute(route, routeProgressData == null ? 0 : routeProgressData.getLegIndex()), routeRefresherResult.getRouteProgressData(), routeRefresherResult.getStatus()));
        }
        return new RoutesRefresherResult(new RouteRefresherResult(navigationRouteRemoveExpiringDataFromRoute, routesRefresherResult.getPrimaryRouteRefresherResult().getRouteProgressData(), routesRefresherResult.getPrimaryRouteRefresherResult().getStatus()), arrayList);
    }
}
