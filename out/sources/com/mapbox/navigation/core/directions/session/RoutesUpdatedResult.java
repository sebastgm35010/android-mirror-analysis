package com.mapbox.navigation.core.directions.session;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00038FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "", "navigationRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "ignoredRoutes", "Lcom/mapbox/navigation/core/directions/session/IgnoredRoute;", "reason", "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getIgnoredRoutes", "()Ljava/util/List;", "getNavigationRoutes", "getReason", "()Ljava/lang/String;", MapExtensionsKt.ROUTES_SOURCE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getRoutes$annotations", "()V", "getRoutes", "routes$delegate", "Lkotlin/Lazy;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutesUpdatedResult {

    @NotNull
    private final List<IgnoredRoute> ignoredRoutes;

    @NotNull
    private final List<NavigationRoute> navigationRoutes;

    @NotNull
    private final String reason;

    /* JADX INFO: renamed from: routes$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy routes;

    public RoutesUpdatedResult(@NotNull List<NavigationRoute> navigationRoutes, @NotNull List<IgnoredRoute> ignoredRoutes, @RoutesExtra.RoutesUpdateReason @NotNull String reason) {
        Intrinsics.j(navigationRoutes, "navigationRoutes");
        Intrinsics.j(ignoredRoutes, "ignoredRoutes");
        Intrinsics.j(reason, "reason");
        this.navigationRoutes = navigationRoutes;
        this.ignoredRoutes = ignoredRoutes;
        this.reason = reason;
        this.routes = LazyKt__LazyJVMKt.b(new Function0<List<? extends DirectionsRoute>>() { // from class: com.mapbox.navigation.core.directions.session.RoutesUpdatedResult$routes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<DirectionsRoute> invoke() {
                return NavigationRouteEx.toDirectionsRoutes(this.this$0.getNavigationRoutes());
            }
        });
    }

    @Deprecated(message = "use #navigationRoutes instead", replaceWith = @ReplaceWith(expression = "navigationRoutes.toDirectionsRoutes()", imports = {"com.mapbox.navigation.base.route.toDirectionsRoutes"}))
    public static /* synthetic */ void getRoutes$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutesUpdatedResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.directions.session.RoutesUpdatedResult");
        }
        RoutesUpdatedResult routesUpdatedResult = (RoutesUpdatedResult) other;
        return Intrinsics.e(this.navigationRoutes, routesUpdatedResult.navigationRoutes) && Intrinsics.e(this.reason, routesUpdatedResult.reason);
    }

    @NotNull
    public final List<IgnoredRoute> getIgnoredRoutes() {
        return this.ignoredRoutes;
    }

    @NotNull
    public final List<NavigationRoute> getNavigationRoutes() {
        return this.navigationRoutes;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    @NotNull
    public final List<DirectionsRoute> getRoutes() {
        return (List) this.routes.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public int hashCode() {
        return (this.navigationRoutes.hashCode() * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesUpdatedResult(reason='" + this.reason + "', navigationRoutes=" + this.navigationRoutes + ", ignoredRoutes=" + this.ignoredRoutes + ')';
    }
}
