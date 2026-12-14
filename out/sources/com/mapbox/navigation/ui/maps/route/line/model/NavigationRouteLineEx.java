package com.mapbox.navigation.ui.maps.route.line.model;

import com.mapbox.navigation.base.route.NavigationRouteEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00020\u0004¨\u0006\u0005"}, d2 = {"toNavigationRouteLine", "Lcom/mapbox/navigation/ui/maps/route/line/model/NavigationRouteLine;", "Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLine;", "toNavigationRouteLines", "", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "NavigationRouteLineEx")
public final class NavigationRouteLineEx {
    @NotNull
    public static final NavigationRouteLine toNavigationRouteLine(@NotNull RouteLine routeLine) {
        Intrinsics.j(routeLine, "<this>");
        return new NavigationRouteLine(NavigationRouteEx.toNavigationRoute(routeLine.getRoute()), routeLine.getIdentifier());
    }

    @NotNull
    public static final List<NavigationRouteLine> toNavigationRouteLines(@NotNull List<RouteLine> list) {
        Intrinsics.j(list, "<this>");
        List<RouteLine> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toNavigationRouteLine((RouteLine) it.next()));
        }
        return arrayList;
    }
}
