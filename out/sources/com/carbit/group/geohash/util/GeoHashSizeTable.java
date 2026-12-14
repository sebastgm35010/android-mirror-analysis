package com.carbit.group.geohash.util;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.BoundingBox;

/* JADX INFO: loaded from: classes3.dex */
public class GeoHashSizeTable {
    private static final int NUM_BITS = 64;
    private static final double[] dLat = new double[64];
    private static final double[] dLon = new double[64];

    static {
        for (int i7 = 0; i7 < 64; i7++) {
            dLat[i7] = dLat(i7);
            dLon[i7] = dLon(i7);
        }
    }

    protected static final double dLat(int i7) {
        return 180.0d / Math.pow(2.0d, i7 / 2);
    }

    protected static final double dLon(int i7) {
        return 360.0d / Math.pow(2.0d, (i7 + 1) / 2);
    }

    public static final int numberOfBitsForOverlappingGeoHash(@NonNull BoundingBox boundingBox) {
        double latitudeSize = boundingBox.getLatitudeSize();
        double longitudeSize = boundingBox.getLongitudeSize();
        int i7 = 63;
        while (true) {
            if ((dLat[i7] >= latitudeSize && dLon[i7] >= longitudeSize) || i7 <= 0) {
                break;
            }
            i7--;
        }
        return i7;
    }
}
