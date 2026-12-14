package com.carbit.group.geohash.queries;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.BoundingBox;
import com.carbit.group.geohash.GeoHash;
import com.carbit.group.geohash.WGS84Point;
import com.carbit.group.geohash.util.VincentyGeodesy;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeoHashCircleQuery implements GeoHashQuery, Serializable {
    private static final long serialVersionUID = 1263295371663796291L;
    private WGS84Point center;
    private GeoHashBoundingBoxQuery query;
    private double radius;

    public GeoHashCircleQuery(@NonNull WGS84Point wGS84Point, double d7) {
        this.radius = d7;
        this.center = wGS84Point;
        this.query = new GeoHashBoundingBoxQuery(new BoundingBox(VincentyGeodesy.moveInDirection(VincentyGeodesy.moveInDirection(wGS84Point, 0.0d, d7), 90.0d, d7), VincentyGeodesy.moveInDirection(VincentyGeodesy.moveInDirection(wGS84Point, 180.0d, d7), 270.0d, d7)));
    }

    private String getRadiusString() {
        if (this.radius > 1000.0d) {
            return (this.radius / 1000.0d) + "km";
        }
        return this.radius + "m";
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    public boolean contains(@NonNull GeoHash geoHash) {
        return this.query.contains(geoHash);
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    @NonNull
    public List<GeoHash> getSearchHashes() {
        return this.query.getSearchHashes();
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    @NonNull
    public String getWktBox() {
        return this.query.getWktBox();
    }

    @NonNull
    public String toString() {
        return "Cicle Query [center=" + this.center + ", radius=" + getRadiusString() + "]";
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    public boolean contains(@NonNull WGS84Point wGS84Point) {
        return this.query.contains(wGS84Point);
    }
}
