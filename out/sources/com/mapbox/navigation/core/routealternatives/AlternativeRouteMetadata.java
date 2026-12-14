package com.mapbox.navigation.core.routealternatives;

import com.mapbox.navigation.base.route.NavigationRoute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\u000bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteMetadata;", "", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "forkIntersectionOfAlternativeRoute", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;", "forkIntersectionOfPrimaryRoute", "infoFromFork", "Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteInfo;", "infoFromStartOfPrimary", "alternativeId", "", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteInfo;Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteInfo;I)V", "getAlternativeId$annotations", "()V", "getAlternativeId", "()I", "getForkIntersectionOfAlternativeRoute", "()Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteIntersection;", "getForkIntersectionOfPrimaryRoute", "getInfoFromFork", "()Lcom/mapbox/navigation/core/routealternatives/AlternativeRouteInfo;", "getInfoFromStartOfPrimary", "getNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AlternativeRouteMetadata {
    private final int alternativeId;

    @NotNull
    private final AlternativeRouteIntersection forkIntersectionOfAlternativeRoute;

    @NotNull
    private final AlternativeRouteIntersection forkIntersectionOfPrimaryRoute;

    @NotNull
    private final AlternativeRouteInfo infoFromFork;

    @NotNull
    private final AlternativeRouteInfo infoFromStartOfPrimary;

    @NotNull
    private final NavigationRoute navigationRoute;

    public AlternativeRouteMetadata(@NotNull NavigationRoute navigationRoute, @NotNull AlternativeRouteIntersection forkIntersectionOfAlternativeRoute, @NotNull AlternativeRouteIntersection forkIntersectionOfPrimaryRoute, @NotNull AlternativeRouteInfo infoFromFork, @NotNull AlternativeRouteInfo infoFromStartOfPrimary, int i7) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        Intrinsics.j(forkIntersectionOfAlternativeRoute, "forkIntersectionOfAlternativeRoute");
        Intrinsics.j(forkIntersectionOfPrimaryRoute, "forkIntersectionOfPrimaryRoute");
        Intrinsics.j(infoFromFork, "infoFromFork");
        Intrinsics.j(infoFromStartOfPrimary, "infoFromStartOfPrimary");
        this.navigationRoute = navigationRoute;
        this.forkIntersectionOfAlternativeRoute = forkIntersectionOfAlternativeRoute;
        this.forkIntersectionOfPrimaryRoute = forkIntersectionOfPrimaryRoute;
        this.infoFromFork = infoFromFork;
        this.infoFromStartOfPrimary = infoFromStartOfPrimary;
        this.alternativeId = i7;
    }

    @Deprecated(message = "This value can change on each route reset and shouldn't be used.")
    public static /* synthetic */ void getAlternativeId$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AlternativeRouteMetadata.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.routealternatives.AlternativeRouteMetadata");
        }
        AlternativeRouteMetadata alternativeRouteMetadata = (AlternativeRouteMetadata) other;
        return Intrinsics.e(this.navigationRoute.getId(), alternativeRouteMetadata.navigationRoute.getId()) && Intrinsics.e(this.forkIntersectionOfAlternativeRoute, alternativeRouteMetadata.forkIntersectionOfAlternativeRoute) && Intrinsics.e(this.forkIntersectionOfPrimaryRoute, alternativeRouteMetadata.forkIntersectionOfPrimaryRoute) && Intrinsics.e(this.infoFromFork, alternativeRouteMetadata.infoFromFork) && Intrinsics.e(this.infoFromStartOfPrimary, alternativeRouteMetadata.infoFromStartOfPrimary) && this.alternativeId == alternativeRouteMetadata.alternativeId;
    }

    public final int getAlternativeId() {
        return this.alternativeId;
    }

    @NotNull
    public final AlternativeRouteIntersection getForkIntersectionOfAlternativeRoute() {
        return this.forkIntersectionOfAlternativeRoute;
    }

    @NotNull
    public final AlternativeRouteIntersection getForkIntersectionOfPrimaryRoute() {
        return this.forkIntersectionOfPrimaryRoute;
    }

    @NotNull
    public final AlternativeRouteInfo getInfoFromFork() {
        return this.infoFromFork;
    }

    @NotNull
    public final AlternativeRouteInfo getInfoFromStartOfPrimary() {
        return this.infoFromStartOfPrimary;
    }

    @NotNull
    public final NavigationRoute getNavigationRoute() {
        return this.navigationRoute;
    }

    public int hashCode() {
        return (((((((((this.navigationRoute.getId().hashCode() * 31) + this.forkIntersectionOfAlternativeRoute.hashCode()) * 31) + this.forkIntersectionOfPrimaryRoute.hashCode()) * 31) + this.infoFromFork.hashCode()) * 31) + this.infoFromStartOfPrimary.hashCode()) * 31) + Integer.hashCode(this.alternativeId);
    }

    @NotNull
    public String toString() {
        return "AlternativeRouteMetadata(navigationRouteId=" + this.navigationRoute.getId() + ", forkIntersectionOfAlternativeRoute=" + this.forkIntersectionOfAlternativeRoute + ", forkIntersectionOfPrimaryRoute=" + this.forkIntersectionOfPrimaryRoute + ", infoFromFork=" + this.infoFromFork + ", infoFromStartOfPrimary=" + this.infoFromStartOfPrimary + ", alternativeId=" + this.alternativeId + ')';
    }
}
