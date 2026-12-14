package com.carbit.group.geohash.util;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.BoundingBox;
import com.carbit.group.geohash.GeoHash;

/* JADX INFO: loaded from: classes3.dex */
public class TwoGeoHashBoundingBox {
    private GeoHash bottomLeft;
    private BoundingBox boundingBox;
    private GeoHash topRight;

    public TwoGeoHashBoundingBox(@NonNull GeoHash geoHash, @NonNull GeoHash geoHash2) {
        if (geoHash.significantBits() != geoHash2.significantBits()) {
            throw new IllegalArgumentException("Does it make sense to iterate between hashes that have different precisions?");
        }
        this.bottomLeft = GeoHash.fromLongValue(geoHash.longValue(), geoHash.significantBits());
        this.topRight = GeoHash.fromLongValue(geoHash2.longValue(), geoHash2.significantBits());
        BoundingBox boundingBox = this.bottomLeft.getBoundingBox();
        this.boundingBox = boundingBox;
        boundingBox.expandToInclude(this.topRight.getBoundingBox());
    }

    public static TwoGeoHashBoundingBox fromBase32(@NonNull String str) {
        String strSubstring = str.substring(0, 7);
        String strSubstring2 = str.substring(7);
        GeoHash geoHashFromGeohashString = GeoHash.fromGeohashString(strSubstring);
        GeoHash geoHashFromGeohashString2 = GeoHash.fromGeohashString(strSubstring2);
        if (geoHashFromGeohashString == null || geoHashFromGeohashString2 == null) {
            return null;
        }
        return new TwoGeoHashBoundingBox(geoHashFromGeohashString, geoHashFromGeohashString2);
    }

    public static TwoGeoHashBoundingBox withBitPrecision(@NonNull BoundingBox boundingBox, int i7) {
        return new TwoGeoHashBoundingBox(GeoHash.withBitPrecision(boundingBox.getMinLat(), boundingBox.getMinLon(), i7), GeoHash.withBitPrecision(boundingBox.getMaxLat(), boundingBox.getMaxLon(), i7));
    }

    public static TwoGeoHashBoundingBox withCharacterPrecision(@NonNull BoundingBox boundingBox, int i7) {
        return new TwoGeoHashBoundingBox(GeoHash.withCharacterPrecision(boundingBox.getMinLat(), boundingBox.getMinLon(), i7), GeoHash.withCharacterPrecision(boundingBox.getMaxLat(), boundingBox.getMaxLon(), i7));
    }

    public GeoHash getBottomLeft() {
        return this.bottomLeft;
    }

    public BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    public GeoHash getTopRight() {
        return this.topRight;
    }

    @NonNull
    public String toBase32() {
        return this.bottomLeft.toBase32() + this.topRight.toBase32();
    }
}
