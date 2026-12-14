package com.mapbox.navigation.core.directions.session;

import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/IgnoredRoute;", "", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "reason", "", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Ljava/lang/String;)V", "getNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getReason", "()Ljava/lang/String;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IgnoredRoute {

    @NotNull
    private final NavigationRoute navigationRoute;

    @NotNull
    private final String reason;

    public IgnoredRoute(@NotNull NavigationRoute navigationRoute, @NotNull String reason) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        Intrinsics.j(reason, "reason");
        this.navigationRoute = navigationRoute;
        this.reason = reason;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(IgnoredRoute.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.directions.session.IgnoredRoute");
        }
        IgnoredRoute ignoredRoute = (IgnoredRoute) other;
        return Intrinsics.e(this.navigationRoute, ignoredRoute.navigationRoute) && Intrinsics.e(this.reason, ignoredRoute.reason);
    }

    @NotNull
    public final NavigationRoute getNavigationRoute() {
        return this.navigationRoute;
    }

    @NotNull
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return (this.navigationRoute.hashCode() * 31) + this.reason.hashCode();
    }

    @NotNull
    public String toString() {
        return "IgnoredRoute(navigationRoute=" + this.navigationRoute + ", reason='" + this.reason + "')";
    }
}
