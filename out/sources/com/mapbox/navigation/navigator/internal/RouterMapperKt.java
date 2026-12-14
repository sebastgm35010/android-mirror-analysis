package com.mapbox.navigation.navigator.internal;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.RoutingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006¨\u0006\u0007"}, d2 = {"mapToDirectionsResponse", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "mapToRoutingMode", "Lcom/mapbox/navigator/RoutingMode;", "", "libnavigator_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouterMapperKt {
    @NotNull
    public static final DirectionsResponse mapToDirectionsResponse(@NotNull List<NavigationRoute> list) {
        Intrinsics.j(list, "<this>");
        NavigationRoute navigationRoute = (NavigationRoute) CollectionsKt___CollectionsKt.i0(list);
        if (navigationRoute == null) {
            throw new IllegalStateException("List of NavigationRoute mustn't be empty");
        }
        DirectionsResponse.Builder builder = navigationRoute.getDirectionsResponse().toBuilder();
        List<NavigationRoute> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((NavigationRoute) it.next()).getDirectionsRoute());
        }
        DirectionsResponse directionsResponseBuild = builder.routes(arrayList).build();
        Intrinsics.i(directionsResponseBuild, "primaryRoute.directionsR…Route })\n        .build()");
        return directionsResponseBuild;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static final RoutingMode mapToRoutingMode(@NotNull String str) {
        Intrinsics.j(str, "<this>");
        switch (str.hashCode()) {
            case -1040922121:
                if (str.equals(DirectionsCriteria.PROFILE_DRIVING_TRAFFIC)) {
                    return RoutingMode.DRIVING_TRAFFIC;
                }
                break;
            case 1118815609:
                if (str.equals("walking")) {
                    return RoutingMode.WALKING;
                }
                break;
            case 1227428899:
                if (str.equals("cycling")) {
                    return RoutingMode.CYCLING;
                }
                break;
            case 1920367559:
                if (str.equals("driving")) {
                    return RoutingMode.DRIVING;
                }
                break;
        }
        throw new IllegalArgumentException(Intrinsics.s("Invalid routing profile: ", str));
    }
}
