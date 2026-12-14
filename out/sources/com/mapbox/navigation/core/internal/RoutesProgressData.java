package com.mapbox.navigation.core.internal;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/internal/RoutesProgressData;", "", "primary", "Lcom/mapbox/navigation/core/internal/RouteProgressData;", "alternatives", "", "", "(Lcom/mapbox/navigation/core/internal/RouteProgressData;Ljava/util/Map;)V", "getAlternatives", "()Ljava/util/Map;", "getPrimary", "()Lcom/mapbox/navigation/core/internal/RouteProgressData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class RoutesProgressData {

    @NotNull
    private final Map<String, RouteProgressData> alternatives;

    @NotNull
    private final RouteProgressData primary;

    public RoutesProgressData(@NotNull RouteProgressData primary, @NotNull Map<String, RouteProgressData> alternatives) {
        Intrinsics.j(primary, "primary");
        Intrinsics.j(alternatives, "alternatives");
        this.primary = primary;
        this.alternatives = alternatives;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RoutesProgressData copy$default(RoutesProgressData routesProgressData, RouteProgressData routeProgressData, Map map, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            routeProgressData = routesProgressData.primary;
        }
        if ((i7 & 2) != 0) {
            map = routesProgressData.alternatives;
        }
        return routesProgressData.copy(routeProgressData, map);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RouteProgressData getPrimary() {
        return this.primary;
    }

    @NotNull
    public final Map<String, RouteProgressData> component2() {
        return this.alternatives;
    }

    @NotNull
    public final RoutesProgressData copy(@NotNull RouteProgressData primary, @NotNull Map<String, RouteProgressData> alternatives) {
        Intrinsics.j(primary, "primary");
        Intrinsics.j(alternatives, "alternatives");
        return new RoutesProgressData(primary, alternatives);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutesProgressData)) {
            return false;
        }
        RoutesProgressData routesProgressData = (RoutesProgressData) other;
        return Intrinsics.e(this.primary, routesProgressData.primary) && Intrinsics.e(this.alternatives, routesProgressData.alternatives);
    }

    @NotNull
    public final Map<String, RouteProgressData> getAlternatives() {
        return this.alternatives;
    }

    @NotNull
    public final RouteProgressData getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        return (this.primary.hashCode() * 31) + this.alternatives.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoutesProgressData(primary=" + this.primary + ", alternatives=" + this.alternatives + ')';
    }
}
