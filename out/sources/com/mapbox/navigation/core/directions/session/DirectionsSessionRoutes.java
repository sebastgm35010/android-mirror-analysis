package com.mapbox.navigation.core.directions.session;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.SetRoutes;
import com.mapbox.navigation.core.internal.utils.SetRoutesExKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\bHÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/core/directions/session/DirectionsSessionRoutes;", "", "acceptedRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "ignoredRoutes", "Lcom/mapbox/navigation/core/directions/session/IgnoredRoute;", "setRoutesInfo", "Lcom/mapbox/navigation/core/SetRoutes;", "(Ljava/util/List;Ljava/util/List;Lcom/mapbox/navigation/core/SetRoutes;)V", "getAcceptedRoutes", "()Ljava/util/List;", "getIgnoredRoutes", "getSetRoutesInfo", "()Lcom/mapbox/navigation/core/SetRoutes;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toRoutesUpdatedResult", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class DirectionsSessionRoutes {

    @NotNull
    private final List<NavigationRoute> acceptedRoutes;

    @NotNull
    private final List<IgnoredRoute> ignoredRoutes;

    @NotNull
    private final SetRoutes setRoutesInfo;

    public DirectionsSessionRoutes(@NotNull List<NavigationRoute> acceptedRoutes, @NotNull List<IgnoredRoute> ignoredRoutes, @NotNull SetRoutes setRoutesInfo) {
        Intrinsics.j(acceptedRoutes, "acceptedRoutes");
        Intrinsics.j(ignoredRoutes, "ignoredRoutes");
        Intrinsics.j(setRoutesInfo, "setRoutesInfo");
        this.acceptedRoutes = acceptedRoutes;
        this.ignoredRoutes = ignoredRoutes;
        this.setRoutesInfo = setRoutesInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DirectionsSessionRoutes copy$default(DirectionsSessionRoutes directionsSessionRoutes, List list, List list2, SetRoutes setRoutes, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = directionsSessionRoutes.acceptedRoutes;
        }
        if ((i7 & 2) != 0) {
            list2 = directionsSessionRoutes.ignoredRoutes;
        }
        if ((i7 & 4) != 0) {
            setRoutes = directionsSessionRoutes.setRoutesInfo;
        }
        return directionsSessionRoutes.copy(list, list2, setRoutes);
    }

    @NotNull
    public final List<NavigationRoute> component1() {
        return this.acceptedRoutes;
    }

    @NotNull
    public final List<IgnoredRoute> component2() {
        return this.ignoredRoutes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SetRoutes getSetRoutesInfo() {
        return this.setRoutesInfo;
    }

    @NotNull
    public final DirectionsSessionRoutes copy(@NotNull List<NavigationRoute> acceptedRoutes, @NotNull List<IgnoredRoute> ignoredRoutes, @NotNull SetRoutes setRoutesInfo) {
        Intrinsics.j(acceptedRoutes, "acceptedRoutes");
        Intrinsics.j(ignoredRoutes, "ignoredRoutes");
        Intrinsics.j(setRoutesInfo, "setRoutesInfo");
        return new DirectionsSessionRoutes(acceptedRoutes, ignoredRoutes, setRoutesInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectionsSessionRoutes)) {
            return false;
        }
        DirectionsSessionRoutes directionsSessionRoutes = (DirectionsSessionRoutes) other;
        return Intrinsics.e(this.acceptedRoutes, directionsSessionRoutes.acceptedRoutes) && Intrinsics.e(this.ignoredRoutes, directionsSessionRoutes.ignoredRoutes) && Intrinsics.e(this.setRoutesInfo, directionsSessionRoutes.setRoutesInfo);
    }

    @NotNull
    public final List<NavigationRoute> getAcceptedRoutes() {
        return this.acceptedRoutes;
    }

    @NotNull
    public final List<IgnoredRoute> getIgnoredRoutes() {
        return this.ignoredRoutes;
    }

    @NotNull
    public final SetRoutes getSetRoutesInfo() {
        return this.setRoutesInfo;
    }

    public int hashCode() {
        return (((this.acceptedRoutes.hashCode() * 31) + this.ignoredRoutes.hashCode()) * 31) + this.setRoutesInfo.hashCode();
    }

    @NotNull
    public final RoutesUpdatedResult toRoutesUpdatedResult() {
        return new RoutesUpdatedResult(this.acceptedRoutes, this.ignoredRoutes, SetRoutesExKt.mapToReason(this.setRoutesInfo));
    }

    @NotNull
    public String toString() {
        return "DirectionsSessionRoutes(acceptedRoutes=" + this.acceptedRoutes + ", ignoredRoutes=" + this.ignoredRoutes + ", setRoutesInfo=" + this.setRoutesInfo + ')';
    }
}
