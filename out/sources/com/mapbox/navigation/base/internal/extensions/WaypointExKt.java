package com.mapbox.navigation.base.internal.extensions;

import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0002\u0010\u0006\u001a\n\u0010\u0007\u001a\u00020\b*\u00020\u0004\u001a\n\u0010\t\u001a\u00020\b*\u00020\u0004\u001a\n\u0010\n\u001a\u00020\b*\u00020\u0004¨\u0006\u000b"}, d2 = {"indexOfNextRequestedCoordinate", "", Constants.RouteResponse.KEY_WAYPOINTS, "", "Lcom/mapbox/navigation/base/internal/route/Waypoint;", "remainingWaypoints", "(Ljava/util/List;I)Ljava/lang/Integer;", "isLegWaypoint", "", "isRequestedWaypoint", "isServerAddedWaypoint", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class WaypointExKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Waypoint.InternalType.values().length];
            iArr[Waypoint.InternalType.Regular.ordinal()] = 1;
            iArr[Waypoint.InternalType.Silent.ordinal()] = 2;
            iArr[Waypoint.InternalType.EvChargingUser.ordinal()] = 3;
            iArr[Waypoint.InternalType.EvChargingServer.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public static final Integer indexOfNextRequestedCoordinate(@NotNull List<Waypoint> waypoints, int i7) {
        Intrinsics.j(waypoints, "waypoints");
        if (i7 > waypoints.size()) {
            return null;
        }
        int size = waypoints.size() - i7;
        int i8 = 0;
        int i9 = 0;
        for (Object obj : waypoints) {
            int i10 = i8 + 1;
            if (i8 < 0) {
                f.u();
            }
            if (isRequestedWaypoint((Waypoint) obj)) {
                if (i8 >= size) {
                    return Integer.valueOf(i9);
                }
                i9++;
            }
            i8 = i10;
        }
        return null;
    }

    public static final boolean isLegWaypoint(@NotNull Waypoint waypoint) {
        Intrinsics.j(waypoint, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[waypoint.getInternalType().ordinal()];
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        if (i7 == 3 || i7 == 4) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean isRequestedWaypoint(@NotNull Waypoint waypoint) {
        Intrinsics.j(waypoint, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[waypoint.getInternalType().ordinal()];
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            return true;
        }
        if (i7 == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean isServerAddedWaypoint(@NotNull Waypoint waypoint) {
        Intrinsics.j(waypoint, "<this>");
        return waypoint.getInternalType() == Waypoint.InternalType.EvChargingServer;
    }
}
