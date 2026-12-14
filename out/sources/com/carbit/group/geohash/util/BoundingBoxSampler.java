package com.carbit.group.geohash.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.group.geohash.GeoHash;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class BoundingBoxSampler {

    @NonNull
    private Set<Integer> alreadyUsed;
    private TwoGeoHashBoundingBox boundingBox;
    private int maxSamples;

    @NonNull
    private Random rand;

    public BoundingBoxSampler(@NonNull TwoGeoHashBoundingBox twoGeoHashBoundingBox) {
        this.alreadyUsed = new HashSet();
        this.rand = new Random();
        this.boundingBox = twoGeoHashBoundingBox;
        long jStepsBetween = GeoHash.stepsBetween(twoGeoHashBoundingBox.getBottomLeft(), twoGeoHashBoundingBox.getTopRight());
        if (jStepsBetween > 2147483647L) {
            throw new IllegalArgumentException("This bounding box is too big too sample using this algorithm");
        }
        this.maxSamples = (int) jStepsBetween;
    }

    public TwoGeoHashBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @Nullable
    public GeoHash next() {
        int size = this.alreadyUsed.size();
        int i7 = this.maxSamples;
        if (size == i7) {
            return null;
        }
        int iNextInt = this.rand.nextInt(i7 + 1);
        while (this.alreadyUsed.contains(Integer.valueOf(iNextInt))) {
            iNextInt = this.rand.nextInt(this.maxSamples + 1);
        }
        this.alreadyUsed.add(Integer.valueOf(iNextInt));
        GeoHash next = this.boundingBox.getBottomLeft().next(iNextInt);
        return !this.boundingBox.getBoundingBox().contains(next.getPoint()) ? next() : next;
    }

    public BoundingBoxSampler(@NonNull TwoGeoHashBoundingBox twoGeoHashBoundingBox, long j7) {
        this(twoGeoHashBoundingBox);
        this.rand = new Random(j7);
    }
}
