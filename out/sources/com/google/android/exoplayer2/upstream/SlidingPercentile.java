package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingPercentile {
    private static final int MAX_RECYCLED_SAMPLES = 5;
    private static final int SORT_ORDER_BY_INDEX = 1;
    private static final int SORT_ORDER_BY_VALUE = 0;
    private static final int SORT_ORDER_NONE = -1;
    private final int maxWeight;
    private int nextSampleIndex;
    private int recycledSampleCount;
    private int totalWeight;
    private static final Comparator<Sample> INDEX_COMPARATOR = new Comparator() { // from class: com.google.android.exoplayer2.upstream.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.lambda$static$0((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };
    private static final Comparator<Sample> VALUE_COMPARATOR = new Comparator() { // from class: com.google.android.exoplayer2.upstream.h
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.lambda$static$1((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };
    private final Sample[] recycledSamples = new Sample[5];
    private final ArrayList<Sample> samples = new ArrayList<>();
    private int currentSortOrder = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class Sample {
        public int index;
        public float value;
        public int weight;

        private Sample() {
        }
    }

    public SlidingPercentile(int i7) {
        this.maxWeight = i7;
    }

    private void ensureSortedByIndex() {
        if (this.currentSortOrder != 1) {
            Collections.sort(this.samples, INDEX_COMPARATOR);
            this.currentSortOrder = 1;
        }
    }

    private void ensureSortedByValue() {
        if (this.currentSortOrder != 0) {
            Collections.sort(this.samples, VALUE_COMPARATOR);
            this.currentSortOrder = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$0(Sample sample, Sample sample2) {
        return sample.index - sample2.index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$static$1(Sample sample, Sample sample2) {
        return Float.compare(sample.value, sample2.value);
    }

    public void addSample(int i7, float f7) {
        Sample sample;
        ensureSortedByIndex();
        int i8 = this.recycledSampleCount;
        if (i8 > 0) {
            Sample[] sampleArr = this.recycledSamples;
            int i9 = i8 - 1;
            this.recycledSampleCount = i9;
            sample = sampleArr[i9];
        } else {
            sample = new Sample();
        }
        int i10 = this.nextSampleIndex;
        this.nextSampleIndex = i10 + 1;
        sample.index = i10;
        sample.weight = i7;
        sample.value = f7;
        this.samples.add(sample);
        this.totalWeight += i7;
        while (true) {
            int i11 = this.totalWeight;
            int i12 = this.maxWeight;
            if (i11 <= i12) {
                return;
            }
            int i13 = i11 - i12;
            Sample sample2 = this.samples.get(0);
            int i14 = sample2.weight;
            if (i14 <= i13) {
                this.totalWeight -= i14;
                this.samples.remove(0);
                int i15 = this.recycledSampleCount;
                if (i15 < 5) {
                    Sample[] sampleArr2 = this.recycledSamples;
                    this.recycledSampleCount = i15 + 1;
                    sampleArr2[i15] = sample2;
                }
            } else {
                sample2.weight = i14 - i13;
                this.totalWeight -= i13;
            }
        }
    }

    public float getPercentile(float f7) {
        ensureSortedByValue();
        float f8 = f7 * this.totalWeight;
        int i7 = 0;
        for (int i8 = 0; i8 < this.samples.size(); i8++) {
            Sample sample = this.samples.get(i8);
            i7 += sample.weight;
            if (i7 >= f8) {
                return sample.value;
            }
        }
        if (this.samples.isEmpty()) {
            return Float.NaN;
        }
        ArrayList<Sample> arrayList = this.samples;
        return arrayList.get(arrayList.size() - 1).value;
    }

    public void reset() {
        this.samples.clear();
        this.currentSortOrder = -1;
        this.nextSampleIndex = 0;
        this.totalWeight = 0;
    }
}
