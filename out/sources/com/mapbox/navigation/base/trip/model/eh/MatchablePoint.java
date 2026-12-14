package com.mapbox.navigation.base.trip.model.eh;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\nJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/MatchablePoint;", "", "roadObjectId", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "bearing", "", "(Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/Double;)V", "getBearing", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getPoint", "()Lcom/mapbox/geojson/Point;", "getRoadObjectId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/Double;)Lcom/mapbox/navigation/base/trip/model/eh/MatchablePoint;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MatchablePoint {

    @Nullable
    private final Double bearing;

    @NotNull
    private final Point point;

    @NotNull
    private final String roadObjectId;

    public MatchablePoint(@NotNull String roadObjectId, @NotNull Point point, @Nullable Double d7) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(point, "point");
        this.roadObjectId = roadObjectId;
        this.point = point;
        this.bearing = d7;
    }

    public static /* synthetic */ MatchablePoint copy$default(MatchablePoint matchablePoint, String str, Point point, Double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = matchablePoint.roadObjectId;
        }
        if ((i7 & 2) != 0) {
            point = matchablePoint.point;
        }
        if ((i7 & 4) != 0) {
            d7 = matchablePoint.bearing;
        }
        return matchablePoint.copy(str, point, d7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getBearing() {
        return this.bearing;
    }

    @NotNull
    public final MatchablePoint copy(@NotNull String roadObjectId, @NotNull Point point, @Nullable Double bearing) {
        Intrinsics.j(roadObjectId, "roadObjectId");
        Intrinsics.j(point, "point");
        return new MatchablePoint(roadObjectId, point, bearing);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchablePoint)) {
            return false;
        }
        MatchablePoint matchablePoint = (MatchablePoint) other;
        return Intrinsics.e(this.roadObjectId, matchablePoint.roadObjectId) && Intrinsics.e(this.point, matchablePoint.point) && Intrinsics.e(this.bearing, matchablePoint.bearing);
    }

    @Nullable
    public final Double getBearing() {
        return this.bearing;
    }

    @NotNull
    public final Point getPoint() {
        return this.point;
    }

    @NotNull
    public final String getRoadObjectId() {
        return this.roadObjectId;
    }

    public int hashCode() {
        int iHashCode = ((this.roadObjectId.hashCode() * 31) + this.point.hashCode()) * 31;
        Double d7 = this.bearing;
        return iHashCode + (d7 == null ? 0 : d7.hashCode());
    }

    @NotNull
    public String toString() {
        return "MatchablePoint(roadObjectId=" + this.roadObjectId + ", point=" + this.point + ", bearing=" + this.bearing + ')';
    }

    public /* synthetic */ MatchablePoint(String str, Point point, Double d7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, point, (i7 & 4) != 0 ? null : d7);
    }
}
