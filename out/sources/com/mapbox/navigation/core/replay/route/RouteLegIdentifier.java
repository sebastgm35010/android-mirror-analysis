package com.mapbox.navigation.core.replay.route;

import androidx.mediarouter.media.MediaRouteProviderProtocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/replay/route/RouteLegIdentifier;", "", MediaRouteProviderProtocol.CLIENT_DATA_ROUTE_ID, "", "legIndex", "", "(Ljava/lang/String;I)V", "getLegIndex", "()I", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class RouteLegIdentifier {
    private final int legIndex;

    @NotNull
    private final String routeId;

    public RouteLegIdentifier(@NotNull String routeId, int i7) {
        Intrinsics.j(routeId, "routeId");
        this.routeId = routeId;
        this.legIndex = i7;
    }

    public static /* synthetic */ RouteLegIdentifier copy$default(RouteLegIdentifier routeLegIdentifier, String str, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = routeLegIdentifier.routeId;
        }
        if ((i8 & 2) != 0) {
            i7 = routeLegIdentifier.legIndex;
        }
        return routeLegIdentifier.copy(str, i7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final RouteLegIdentifier copy(@NotNull String routeId, int legIndex) {
        Intrinsics.j(routeId, "routeId");
        return new RouteLegIdentifier(routeId, legIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLegIdentifier)) {
            return false;
        }
        RouteLegIdentifier routeLegIdentifier = (RouteLegIdentifier) other;
        return Intrinsics.e(this.routeId, routeLegIdentifier.routeId) && this.legIndex == routeLegIdentifier.legIndex;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    @NotNull
    public final String getRouteId() {
        return this.routeId;
    }

    public int hashCode() {
        return (this.routeId.hashCode() * 31) + Integer.hashCode(this.legIndex);
    }

    @NotNull
    public String toString() {
        return "RouteLegIdentifier(routeId=" + this.routeId + ", legIndex=" + this.legIndex + ')';
    }
}
