package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class TimedValueQueue<V> {
    private static final int INITIAL_BUFFER_SIZE = 10;
    private int first;
    private int size;
    private long[] timestamps;
    private V[] values;

    public TimedValueQueue() {
        this(10);
    }

    private void addUnchecked(long j7, V v6) {
        int i7 = this.first;
        int i8 = this.size;
        V[] vArr = this.values;
        int length = (i7 + i8) % vArr.length;
        this.timestamps[length] = j7;
        vArr[length] = v6;
        this.size = i8 + 1;
    }

    private void clearBufferOnTimeDiscontinuity(long j7) {
        int i7 = this.size;
        if (i7 > 0) {
            if (j7 <= this.timestamps[((this.first + i7) - 1) % this.values.length]) {
                clear();
            }
        }
    }

    private void doubleCapacityIfFull() {
        int length = this.values.length;
        if (this.size < length) {
            return;
        }
        int i7 = length * 2;
        long[] jArr = new long[i7];
        V[] vArr = (V[]) newArray(i7);
        int i8 = this.first;
        int i9 = length - i8;
        System.arraycopy(this.timestamps, i8, jArr, 0, i9);
        System.arraycopy(this.values, this.first, vArr, 0, i9);
        int i10 = this.first;
        if (i10 > 0) {
            System.arraycopy(this.timestamps, 0, jArr, i9, i10);
            System.arraycopy(this.values, 0, vArr, i9, this.first);
        }
        this.timestamps = jArr;
        this.values = vArr;
        this.first = 0;
    }

    private static <V> V[] newArray(int i7) {
        return (V[]) new Object[i7];
    }

    @Nullable
    private V popFirst() {
        Assertions.checkState(this.size > 0);
        V[] vArr = this.values;
        int i7 = this.first;
        V v6 = vArr[i7];
        vArr[i7] = null;
        this.first = (i7 + 1) % vArr.length;
        this.size--;
        return v6;
    }

    public synchronized void add(long j7, V v6) {
        clearBufferOnTimeDiscontinuity(j7);
        doubleCapacityIfFull();
        addUnchecked(j7, v6);
    }

    public synchronized void clear() {
        this.first = 0;
        this.size = 0;
        Arrays.fill(this.values, (Object) null);
    }

    @Nullable
    public synchronized V poll(long j7) {
        return poll(j7, false);
    }

    @Nullable
    public synchronized V pollFirst() {
        return this.size == 0 ? null : popFirst();
    }

    @Nullable
    public synchronized V pollFloor(long j7) {
        return poll(j7, true);
    }

    public synchronized int size() {
        return this.size;
    }

    public TimedValueQueue(int i7) {
        this.timestamps = new long[i7];
        this.values = (V[]) newArray(i7);
    }

    @Nullable
    private V poll(long j7, boolean z6) {
        V vPopFirst = null;
        long j8 = Long.MAX_VALUE;
        while (this.size > 0) {
            long j9 = j7 - this.timestamps[this.first];
            if (j9 < 0 && (z6 || (-j9) >= j8)) {
                break;
            }
            vPopFirst = popFirst();
            j8 = j9;
        }
        return vPopFirst;
    }
}
