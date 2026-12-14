package com.mapbox.navigation.base.internal.utils;

import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.RouterOrigin;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0005¨\u0006\b"}, d2 = {"internalWaypoints", "", "Lcom/mapbox/navigation/base/internal/route/Waypoint;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "mapToNativeRouteOrigin", "Lcom/mapbox/navigator/RouterOrigin;", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "mapToSdkRouteOrigin", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouterExKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RouterOrigin.values().length];
            iArr[RouterOrigin.ONLINE.ordinal()] = 1;
            iArr[RouterOrigin.ONBOARD.ordinal()] = 2;
            iArr[RouterOrigin.CUSTOM.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final List<Waypoint> internalWaypoints(@NotNull NavigationRoute navigationRoute) {
        Intrinsics.j(navigationRoute, "<this>");
        return navigationRoute.getNativeWaypoints$libnavigation_base_release();
    }

    @NotNull
    public static final RouterOrigin mapToNativeRouteOrigin(@NotNull com.mapbox.navigation.base.route.RouterOrigin routerOrigin) {
        Intrinsics.j(routerOrigin, "<this>");
        if (Intrinsics.e(routerOrigin, com.mapbox.navigation.base.route.RouterOrigin.Offboard.INSTANCE)) {
            return RouterOrigin.ONLINE;
        }
        if (Intrinsics.e(routerOrigin, com.mapbox.navigation.base.route.RouterOrigin.Onboard.INSTANCE)) {
            return RouterOrigin.ONBOARD;
        }
        if (routerOrigin instanceof com.mapbox.navigation.base.route.RouterOrigin.Custom) {
            return RouterOrigin.CUSTOM;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final com.mapbox.navigation.base.route.RouterOrigin mapToSdkRouteOrigin(@NotNull RouterOrigin routerOrigin) {
        Intrinsics.j(routerOrigin, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[routerOrigin.ordinal()];
        if (i7 == 1) {
            return com.mapbox.navigation.base.route.RouterOrigin.Offboard.INSTANCE;
        }
        if (i7 == 2) {
            return com.mapbox.navigation.base.route.RouterOrigin.Onboard.INSTANCE;
        }
        if (i7 == 3) {
            return new com.mapbox.navigation.base.route.RouterOrigin.Custom();
        }
        throw new NoWhenBranchMatchedException();
    }
}
