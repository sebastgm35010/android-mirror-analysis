package com.mapbox.navigation.core.routealternatives;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.navigation.base.route.RouterOrigin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/RouteAlternativesError;", "", CrashHianalyticsData.MESSAGE, "", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "throwable", "", "(Ljava/lang/String;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getRouterOrigin", "()Lcom/mapbox/navigation/base/route/RouterOrigin;", "getThrowable", "()Ljava/lang/Throwable;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteAlternativesError {

    @NotNull
    private final String message;

    @Nullable
    private final RouterOrigin routerOrigin;

    @Nullable
    private final Throwable throwable;

    public RouteAlternativesError(@NotNull String message, @Nullable RouterOrigin routerOrigin, @Nullable Throwable th) {
        Intrinsics.j(message, "message");
        this.message = message;
        this.routerOrigin = routerOrigin;
        this.throwable = th;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteAlternativesError.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.routealternatives.RouteAlternativesError");
        }
        RouteAlternativesError routeAlternativesError = (RouteAlternativesError) other;
        return Intrinsics.e(this.routerOrigin, routeAlternativesError.routerOrigin) && Intrinsics.e(this.message, routeAlternativesError.message) && Intrinsics.e(this.throwable, routeAlternativesError.throwable);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final RouterOrigin getRouterOrigin() {
        return this.routerOrigin;
    }

    @Nullable
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        RouterOrigin routerOrigin = this.routerOrigin;
        int iHashCode = (((routerOrigin != null ? routerOrigin.hashCode() : 0) * 31) + this.message.hashCode()) * 31;
        Throwable th = this.throwable;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RouteAlternativesError(routerOrigin=" + this.routerOrigin + ", message='" + this.message + "', throwable=" + this.throwable + ')';
    }

    public /* synthetic */ RouteAlternativesError(String str, RouterOrigin routerOrigin, Throwable th, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : routerOrigin, (i7 & 4) != 0 ? null : th);
    }
}
