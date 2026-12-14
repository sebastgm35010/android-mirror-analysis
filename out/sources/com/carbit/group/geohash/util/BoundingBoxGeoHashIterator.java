package com.carbit.group.geohash.util;

import androidx.annotation.NonNull;
import com.carbit.group.geohash.GeoHash;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public class BoundingBoxGeoHashIterator implements Iterator<GeoHash> {
    private TwoGeoHashBoundingBox boundingBox;
    private GeoHash current;

    public BoundingBoxGeoHashIterator(@NonNull TwoGeoHashBoundingBox twoGeoHashBoundingBox) {
        this.boundingBox = twoGeoHashBoundingBox;
        this.current = twoGeoHashBoundingBox.getBottomLeft();
    }

    public TwoGeoHashBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.current.compareTo(this.boundingBox.getTopRight()) <= 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public GeoHash next() {
        GeoHash geoHash = this.current;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.current = geoHash.next();
        while (hasNext() && !this.boundingBox.getBoundingBox().contains(this.current.getPoint())) {
            this.current = this.current.next();
        }
        return geoHash;
    }
}
