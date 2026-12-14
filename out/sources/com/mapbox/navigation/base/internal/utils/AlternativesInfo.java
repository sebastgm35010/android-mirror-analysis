package com.mapbox.navigation.base.internal.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/internal/utils/AlternativesInfo;", "", "routeResponseInfo", "Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "userTriggeredAlternativesRefresh", "", "(Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;Z)V", "getRouteResponseInfo", "()Lcom/mapbox/navigation/base/internal/utils/RouteResponseInfo;", "getUserTriggeredAlternativesRefresh", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AlternativesInfo {

    @NotNull
    private final RouteResponseInfo routeResponseInfo;
    private final boolean userTriggeredAlternativesRefresh;

    public AlternativesInfo(@NotNull RouteResponseInfo routeResponseInfo, boolean z6) {
        Intrinsics.j(routeResponseInfo, "routeResponseInfo");
        this.routeResponseInfo = routeResponseInfo;
        this.userTriggeredAlternativesRefresh = z6;
    }

    public static /* synthetic */ AlternativesInfo copy$default(AlternativesInfo alternativesInfo, RouteResponseInfo routeResponseInfo, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            routeResponseInfo = alternativesInfo.routeResponseInfo;
        }
        if ((i7 & 2) != 0) {
            z6 = alternativesInfo.userTriggeredAlternativesRefresh;
        }
        return alternativesInfo.copy(routeResponseInfo, z6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RouteResponseInfo getRouteResponseInfo() {
        return this.routeResponseInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getUserTriggeredAlternativesRefresh() {
        return this.userTriggeredAlternativesRefresh;
    }

    @NotNull
    public final AlternativesInfo copy(@NotNull RouteResponseInfo routeResponseInfo, boolean userTriggeredAlternativesRefresh) {
        Intrinsics.j(routeResponseInfo, "routeResponseInfo");
        return new AlternativesInfo(routeResponseInfo, userTriggeredAlternativesRefresh);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlternativesInfo)) {
            return false;
        }
        AlternativesInfo alternativesInfo = (AlternativesInfo) other;
        return Intrinsics.e(this.routeResponseInfo, alternativesInfo.routeResponseInfo) && this.userTriggeredAlternativesRefresh == alternativesInfo.userTriggeredAlternativesRefresh;
    }

    @NotNull
    public final RouteResponseInfo getRouteResponseInfo() {
        return this.routeResponseInfo;
    }

    public final boolean getUserTriggeredAlternativesRefresh() {
        return this.userTriggeredAlternativesRefresh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.routeResponseInfo.hashCode() * 31;
        boolean z6 = this.userTriggeredAlternativesRefresh;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode + r6;
    }

    @NotNull
    public String toString() {
        return "AlternativesInfo(routeResponseInfo=" + this.routeResponseInfo + ", userTriggeredAlternativesRefresh=" + this.userTriggeredAlternativesRefresh + ')';
    }
}
