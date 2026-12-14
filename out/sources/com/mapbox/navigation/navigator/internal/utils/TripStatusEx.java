package com.mapbox.navigation.navigator.internal.utils;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.navigation.base.internal.extensions.WaypointExKt;
import com.mapbox.navigation.base.internal.route.LegWaypointFactory;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.LegWaypoint;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.navigator.internal.TripStatus;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0005\u001a\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u00052\u0006\u0010\b\u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"INDEX_OF_INITIAL_LEG_TARGET", "", "normalizeNextWaypointIndex", "nextWaypointIndex", "calculateRemainingWaypoints", "Lcom/mapbox/navigation/navigator/internal/TripStatus;", "getCurrentLegDestination", "Lcom/mapbox/navigation/base/route/LegWaypoint;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavigator_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "TripStatusEx")
public final class TripStatusEx {
    private static final int INDEX_OF_INITIAL_LEG_TARGET = 1;

    public static final int calculateRemainingWaypoints(@NotNull TripStatus tripStatus) {
        Intrinsics.j(tripStatus, "<this>");
        NavigationRoute route = tripStatus.getRoute();
        List<Waypoint> listInternalWaypoints = route == null ? null : RouterExKt.internalWaypoints(route);
        if (listInternalWaypoints != null) {
            return listInternalWaypoints.size() - normalizeNextWaypointIndex(tripStatus.getNavigationStatus().getNextWaypointIndex());
        }
        return 0;
    }

    @Nullable
    public static final LegWaypoint getCurrentLegDestination(@NotNull TripStatus tripStatus, @NotNull NavigationRoute route) {
        Object next;
        String str;
        Intrinsics.j(tripStatus, "<this>");
        Intrinsics.j(route, "route");
        Iterator it = CollectionsKt___CollectionsKt.a0(RouterExKt.internalWaypoints(route), normalizeNextWaypointIndex(tripStatus.getNavigationStatus().getNextWaypointIndex())).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!WaypointExKt.isLegWaypoint((Waypoint) next));
        Waypoint waypoint = (Waypoint) next;
        if (waypoint == null) {
            return null;
        }
        int type = waypoint.getType();
        if (type == 1) {
            str = LegWaypoint.REGULAR;
        } else if (type == 3) {
            str = LegWaypoint.EV_CHARGING_ADDED;
        } else {
            if (type != 4) {
                throw new IllegalArgumentException(waypoint + " is not a leg waypoint");
            }
            str = LegWaypoint.EV_CHARGING_USER_PROVIDED;
        }
        return LegWaypointFactory.INSTANCE.createLegWaypoint(waypoint.getLocation(), waypoint.getName(), waypoint.getTarget(), str, waypoint.getMetadata());
    }

    private static final int normalizeNextWaypointIndex(int i7) {
        return Math.max(1, i7);
    }
}
