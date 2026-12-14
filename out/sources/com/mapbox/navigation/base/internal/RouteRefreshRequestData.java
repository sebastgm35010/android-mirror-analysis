package com.mapbox.navigation.base.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/base/internal/RouteRefreshRequestData;", "", "legIndex", "", "routeGeometryIndex", "legGeometryIndex", "experimentalProperties", "", "", "(IILjava/lang/Integer;Ljava/util/Map;)V", "getExperimentalProperties", "()Ljava/util/Map;", "getLegGeometryIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLegIndex", "()I", "getRouteGeometryIndex", "equals", "", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteRefreshRequestData {

    @NotNull
    private final Map<String, String> experimentalProperties;

    @Nullable
    private final Integer legGeometryIndex;
    private final int legIndex;
    private final int routeGeometryIndex;

    public RouteRefreshRequestData(int i7, int i8, @Nullable Integer num, @NotNull Map<String, String> experimentalProperties) {
        Intrinsics.j(experimentalProperties, "experimentalProperties");
        this.legIndex = i7;
        this.routeGeometryIndex = i8;
        this.legGeometryIndex = num;
        this.experimentalProperties = experimentalProperties;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteRefreshRequestData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.internal.RouteRefreshRequestData");
        }
        RouteRefreshRequestData routeRefreshRequestData = (RouteRefreshRequestData) other;
        return this.legIndex == routeRefreshRequestData.legIndex && this.routeGeometryIndex == routeRefreshRequestData.routeGeometryIndex && Intrinsics.e(this.legGeometryIndex, routeRefreshRequestData.legGeometryIndex) && Intrinsics.e(this.experimentalProperties, routeRefreshRequestData.experimentalProperties);
    }

    @NotNull
    public final Map<String, String> getExperimentalProperties() {
        return this.experimentalProperties;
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
        int i7 = ((this.legIndex * 31) + this.routeGeometryIndex) * 31;
        Integer num = this.legGeometryIndex;
        return ((i7 + (num == null ? 0 : num.intValue())) * 31) + this.experimentalProperties.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteRefreshRequestData(legIndex=" + this.legIndex + ", routeGeometryIndex=" + this.routeGeometryIndex + ", legGeometryIndex=" + this.legGeometryIndex + ", experimentalProperties=" + this.experimentalProperties + ')';
    }
}
