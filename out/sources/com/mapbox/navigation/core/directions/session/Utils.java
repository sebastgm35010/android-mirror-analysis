package com.mapbox.navigation.core.directions.session;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.SetRoutes;
import com.mapbox.navigation.core.trip.session.NativeSetRouteValue;
import com.mapbox.navigator.RouteAlternative;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/Utils;", "", "()V", "INVALID_ROUTE_REASON", "", "createDirectionsSessionRoutes", "Lcom/mapbox/navigation/core/directions/session/DirectionsSessionRoutes;", "inputRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "processedRoutes", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteValue;", "setRoutesInfo", "Lcom/mapbox/navigation/core/SetRoutes;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Utils {

    @NotNull
    public static final Utils INSTANCE = new Utils();

    @NotNull
    private static final String INVALID_ROUTE_REASON = "Route is invalid for navigation";

    private Utils() {
    }

    @NotNull
    public final DirectionsSessionRoutes createDirectionsSessionRoutes(@NotNull List<NavigationRoute> inputRoutes, @NotNull NativeSetRouteValue processedRoutes, @NotNull SetRoutes setRoutesInfo) {
        Intrinsics.j(inputRoutes, "inputRoutes");
        Intrinsics.j(processedRoutes, "processedRoutes");
        Intrinsics.j(setRoutesInfo, "setRoutesInfo");
        List listA0 = CollectionsKt___CollectionsKt.a0(inputRoutes, 1);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA0) {
            NavigationRoute navigationRoute = (NavigationRoute) obj;
            List<RouteAlternative> nativeAlternatives = processedRoutes.getNativeAlternatives();
            if (!(nativeAlternatives instanceof Collection) || !nativeAlternatives.isEmpty()) {
                Iterator<T> it = nativeAlternatives.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.e(((RouteAlternative) it.next()).getRoute().getRouteId(), navigationRoute.getId())) {
                            arrayList.add(obj);
                            break;
                        }
                    }
                }
            }
            arrayList2.add(obj);
        }
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
        List list2 = (List) pair.getSecond();
        List listA1 = CollectionsKt___CollectionsKt.A0(f.o(CollectionsKt___CollectionsKt.i0(processedRoutes.getRoutes())), list);
        List list3 = list2;
        ArrayList arrayList3 = new ArrayList(g.v(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new IgnoredRoute((NavigationRoute) it2.next(), INVALID_ROUTE_REASON));
        }
        return new DirectionsSessionRoutes(listA1, arrayList3, setRoutesInfo);
    }
}
