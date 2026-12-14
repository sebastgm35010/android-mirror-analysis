package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class LongArray {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values;

    public LongArray() {
        this(32);
    }

    public void add(long j7) {
        int i7 = this.size;
        long[] jArr = this.values;
        if (i7 == jArr.length) {
            this.values = Arrays.copyOf(jArr, i7 * 2);
        }
        long[] jArr2 = this.values;
        int i8 = this.size;
        this.size = i8 + 1;
        jArr2[i8] = j7;
    }

    public long get(int i7) {
        if (i7 >= 0 && i7 < this.size) {
            return this.values[i7];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i7 + ", size is " + this.size);
    }

    public int size() {
        return this.size;
    }

    public long[] toArray() {
        return Arrays.copyOf(this.values, this.size);
    }

    public LongArray(int i7) {
        this.values = new long[i7];
    }
}
