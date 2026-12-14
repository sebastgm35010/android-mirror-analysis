package com.mapbox.navigation.core.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/internal/RouteProgressData;", "", "legIndex", "", "routeGeometryIndex", "legGeometryIndex", "(IILjava/lang/Integer;)V", "getLegGeometryIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLegIndex", "()I", "getRouteGeometryIndex", "component1", "component2", "component3", "copy", "(IILjava/lang/Integer;)Lcom/mapbox/navigation/core/internal/RouteProgressData;", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RouteProgressData {

    @Nullable
    private final Integer legGeometryIndex;
    private final int legIndex;
    private final int routeGeometryIndex;

    public RouteProgressData(int i7, int i8, @Nullable Integer num) {
        this.legIndex = i7;
        this.routeGeometryIndex = i8;
        this.legGeometryIndex = num;
    }

    public static /* synthetic */ RouteProgressData copy$default(RouteProgressData routeProgressData, int i7, int i8, Integer num, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = routeProgressData.legIndex;
        }
        if ((i9 & 2) != 0) {
            i8 = routeProgressData.routeGeometryIndex;
        }
        if ((i9 & 4) != 0) {
            num = routeProgressData.legGeometryIndex;
        }
        return routeProgressData.copy(i7, i8, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRouteGeometryIndex() {
        return this.routeGeometryIndex;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getLegGeometryIndex() {
        return this.legGeometryIndex;
    }

    @NotNull
    public final RouteProgressData copy(int legIndex, int routeGeometryIndex, @Nullable Integer legGeometryIndex) {
        return new RouteProgressData(legIndex, routeGeometryIndex, legGeometryIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteProgressData)) {
            return false;
        }
        RouteProgressData routeProgressData = (RouteProgressData) other;
        return this.legIndex == routeProgressData.legIndex && this.routeGeometryIndex == routeProgressData.routeGeometryIndex && Intrinsics.e(this.legGeometryIndex, routeProgressData.legGeometryIndex);
    }

    @Nullable
    public final Integer getLegGeometryIndex() {
        return this.legGeometryIndex;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    public final int getRouteGeometryIndex() {
        return this.routeGeometryIndex;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.legIndex) * 31) + Integer.hashCode(this.routeGeometryIndex)) * 31;
        Integer num = this.legGeometryIndex;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "RouteProgressData(legIndex=" + this.legIndex + ", routeGeometryIndex=" + this.routeGeometryIndex + ", legGeometryIndex=" + this.legGeometryIndex + ')';
    }
}
