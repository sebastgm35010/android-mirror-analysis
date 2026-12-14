package com.mapbox.navigation.core.trip.session;

import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigator.RouteAlternative;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/NativeSetRouteValue;", "Lcom/mapbox/navigation/core/trip/session/NativeSetRouteResult;", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "nativeAlternatives", "Lcom/mapbox/navigator/RouteAlternative;", "(Ljava/util/List;Ljava/util/List;)V", "getNativeAlternatives", "()Ljava/util/List;", "getRoutes", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NativeSetRouteValue extends NativeSetRouteResult {

    @NotNull
    private final List<RouteAlternative> nativeAlternatives;

    @NotNull
    private final List<NavigationRoute> routes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NativeSetRouteValue(@NotNull List<NavigationRoute> routes, @NotNull List<? extends RouteAlternative> nativeAlternatives) {
        super(null);
        Intrinsics.j(routes, "routes");
        Intrinsics.j(nativeAlternatives, "nativeAlternatives");
        this.routes = routes;
        this.nativeAlternatives = nativeAlternatives;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NativeSetRouteValue.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.trip.session.NativeSetRouteValue");
        }
        NativeSetRouteValue nativeSetRouteValue = (NativeSetRouteValue) other;
        return Intrinsics.e(this.routes, nativeSetRouteValue.routes) && Intrinsics.e(this.nativeAlternatives, nativeSetRouteValue.nativeAlternatives);
    }

    @NotNull
    public final List<RouteAlternative> getNativeAlternatives() {
        return this.nativeAlternatives;
    }

    @NotNull
    public final List<NavigationRoute> getRoutes() {
        return this.routes;
    }

    public int hashCode() {
        return (this.routes.hashCode() * 31) + this.nativeAlternatives.hashCode();
    }

    @NotNull
    public String toString() {
        return "NativeSetRouteValue(routes=" + this.routes + ", nativeAlternatives=" + this.nativeAlternatives + ')';
    }
}
