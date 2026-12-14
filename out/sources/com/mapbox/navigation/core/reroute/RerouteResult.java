package com.mapbox.navigation.core.reroute;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.RouterOrigin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/core/reroute/RerouteResult;", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "initialLegIndex", "", "origin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "(Ljava/util/List;ILcom/mapbox/navigation/base/route/RouterOrigin;)V", "getInitialLegIndex", "()I", "getOrigin", "()Lcom/mapbox/navigation/base/route/RouterOrigin;", "getRoutes", "()Ljava/util/List;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RerouteResult {
    private final int initialLegIndex;

    @NotNull
    private final RouterOrigin origin;

    @NotNull
    private final List<NavigationRoute> routes;

    public RerouteResult(@NotNull List<NavigationRoute> routes, int i7, @NotNull RouterOrigin origin) {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(origin, "origin");
        this.routes = routes;
        this.initialLegIndex = i7;
        this.origin = origin;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RerouteResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.reroute.RerouteResult");
        }
        RerouteResult rerouteResult = (RerouteResult) other;
        return Intrinsics.e(this.routes, rerouteResult.routes) && this.initialLegIndex == rerouteResult.initialLegIndex && Intrinsics.e(this.origin, rerouteResult.origin);
    }

    public final int getInitialLegIndex() {
        return this.initialLegIndex;
    }

    @NotNull
    public final RouterOrigin getOrigin() {
        return this.origin;
    }

    @NotNull
    public final List<NavigationRoute> getRoutes() {
        return this.routes;
    }

    public int hashCode() {
        return (((this.routes.hashCode() * 31) + this.initialLegIndex) * 31) + this.origin.hashCode();
    }

    @NotNull
    public String toString() {
        return "RerouteResult(routes=" + this.routes + ", initialLegIndex=" + this.initialLegIndex + ", origin=" + this.origin + ')';
    }
}
