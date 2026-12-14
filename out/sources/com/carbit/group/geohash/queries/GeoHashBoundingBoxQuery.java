package com.carbit.group.geohash.queries;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.BoundingBox;
import com.carbit.group.geohash.GeoHash;
import com.carbit.group.geohash.WGS84Point;
import com.carbit.group.geohash.util.GeoHashSizeTable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeoHashBoundingBoxQuery implements GeoHashQuery, Serializable {
    private static final long serialVersionUID = 9223256928940522683L;
    private BoundingBox boundingBox;

    @NonNull
    private List<GeoHash> searchHashes = new ArrayList(4);

    public GeoHashBoundingBoxQuery(@NonNull BoundingBox boundingBox) {
        int iNumberOfBitsForOverlappingGeoHash = GeoHashSizeTable.numberOfBitsForOverlappingGeoHash(boundingBox);
        WGS84Point centerPoint = boundingBox.getCenterPoint();
        GeoHash geoHashWithBitPrecision = GeoHash.withBitPrecision(centerPoint.getLatitude(), centerPoint.getLongitude(), iNumberOfBitsForOverlappingGeoHash);
        if (hashFits(geoHashWithBitPrecision, boundingBox)) {
            addSearchHash(geoHashWithBitPrecision);
        } else {
            expandSearch(geoHashWithBitPrecision, boundingBox);
        }
    }

    private void addSearchHash(@NonNull GeoHash geoHash) {
        BoundingBox boundingBox = this.boundingBox;
        if (boundingBox == null) {
            this.boundingBox = new BoundingBox(geoHash.getBoundingBox());
        } else {
            boundingBox.expandToInclude(geoHash.getBoundingBox());
        }
        this.searchHashes.add(geoHash);
    }

    private void expandSearch(@NonNull GeoHash geoHash, @NonNull BoundingBox boundingBox) {
        addSearchHash(geoHash);
        for (GeoHash geoHash2 : geoHash.getAdjacent()) {
            if (geoHash2.getBoundingBox().intersects(boundingBox) && !this.searchHashes.contains(geoHash2)) {
                addSearchHash(geoHash2);
            }
        }
    }

    private boolean hashFits(@NonNull GeoHash geoHash, @NonNull BoundingBox boundingBox) {
        return geoHash.contains(boundingBox.getUpperLeft()) && geoHash.contains(boundingBox.getLowerRight());
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    public boolean contains(@NonNull GeoHash geoHash) {
        Iterator<GeoHash> it = this.searchHashes.iterator();
        while (it.hasNext()) {
            if (geoHash.within(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    @NonNull
    public List<GeoHash> getSearchHashes() {
        return this.searchHashes;
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    @NonNull
    public String getWktBox() {
        return "BOX(" + this.boundingBox.getMinLon() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.boundingBox.getMinLat() + "," + this.boundingBox.getMaxLon() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.boundingBox.getMaxLat() + ")";
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<GeoHash> it = this.searchHashes.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append("\n");
        }
        return sb.toString();
    }

    @Override // com.carbit.group.geohash.queries.GeoHashQuery
    public boolean contains(@NonNull WGS84Point wGS84Point) {
        return contains(GeoHash.withBitPrecision(wGS84Point.getLatitude(), wGS84Point.getLongitude(), 64));
    }
}
