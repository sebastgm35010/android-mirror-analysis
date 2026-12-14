package com.mapbox.navigation.core.geodeeplink;

import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/geodeeplink/GeoDeeplink;", "", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "placeQuery", "", "(Lcom/mapbox/geojson/Point;Ljava/lang/String;)V", "getPlaceQuery", "()Ljava/lang/String;", "getPoint", "()Lcom/mapbox/geojson/Point;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GeoDeeplink {

    @Nullable
    private final String placeQuery;

    @Nullable
    private final Point point;

    public GeoDeeplink(@Nullable Point point, @Nullable String str) {
        this.point = point;
        this.placeQuery = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(GeoDeeplink.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.geodeeplink.GeoDeeplink");
        }
        GeoDeeplink geoDeeplink = (GeoDeeplink) other;
        return Intrinsics.e(this.point, geoDeeplink.point) && Intrinsics.e(this.placeQuery, geoDeeplink.placeQuery);
    }

    @Nullable
    public final String getPlaceQuery() {
        return this.placeQuery;
    }

    @Nullable
    public final Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        Point point = this.point;
        int iHashCode = (point == null ? 0 : point.hashCode()) * 31;
        String str = this.placeQuery;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GeoDeeplink(point=" + this.point + ", placeQuery=" + ((Object) this.placeQuery) + ')';
    }
}
