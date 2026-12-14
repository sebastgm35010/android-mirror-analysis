package com.mapbox.navigation.core.history.model;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.history.model.HistoryWaypoint, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryWaypoint;", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "isSilent", "", "(Lcom/mapbox/geojson/Point;Z)V", "()Z", "getPoint", "()Lcom/mapbox/geojson/Point;", "equals", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ActiveGuidanceOptionsWaypoint {
    private final boolean isSilent;

    @NotNull
    private final Point point;

    public ActiveGuidanceOptionsWaypoint(@NotNull Point point, boolean z6) {
        Intrinsics.j(point, "point");
        this.point = point;
        this.isSilent = z6;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ActiveGuidanceOptionsWaypoint.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.history.model.HistoryWaypoint");
        }
        ActiveGuidanceOptionsWaypoint activeGuidanceOptionsWaypoint = (ActiveGuidanceOptionsWaypoint) other;
        return Intrinsics.e(this.point, activeGuidanceOptionsWaypoint.point) && this.isSilent == activeGuidanceOptionsWaypoint.isSilent;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        return (this.point.hashCode() * 31) + Boolean.hashCode(this.isSilent);
    }

    /* JADX INFO: renamed from: isSilent, reason: from getter */
    public final boolean getIsSilent() {
        return this.isSilent;
    }

    @NotNull
    public String toString() {
        return "ActiveGuidanceOptionsWaypoint(point=" + this.point + ", isSilent=" + this.isSilent + ')';
    }
}
