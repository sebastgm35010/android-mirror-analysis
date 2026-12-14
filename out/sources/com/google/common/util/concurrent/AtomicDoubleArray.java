package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.ImmutableLongArray;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(int i7) {
        this.longs = new AtomicLongArray(i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        ImmutableLongArray.Builder builder = ImmutableLongArray.builder();
        for (int i8 = 0; i8 < i7; i8++) {
            builder.add(Double.doubleToRawLongBits(objectInputStream.readDouble()));
        }
        this.longs = new AtomicLongArray(builder.build().toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i7 = 0; i7 < length; i7++) {
            objectOutputStream.writeDouble(get(i7));
        }
    }

    @CanIgnoreReturnValue
    public double addAndGet(int i7, double d7) {
        long j7;
        double dLongBitsToDouble;
        do {
            j7 = this.longs.get(i7);
            dLongBitsToDouble = Double.longBitsToDouble(j7) + d7;
        } while (!this.longs.compareAndSet(i7, j7, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(int i7, double d7, double d8) {
        return this.longs.compareAndSet(i7, Double.doubleToRawLongBits(d7), Double.doubleToRawLongBits(d8));
    }

    public final double get(int i7) {
        return Double.longBitsToDouble(this.longs.get(i7));
    }

    @CanIgnoreReturnValue
    public final double getAndAdd(int i7, double d7) {
        long j7;
        double dLongBitsToDouble;
        do {
            j7 = this.longs.get(i7);
            dLongBitsToDouble = Double.longBitsToDouble(j7);
        } while (!this.longs.compareAndSet(i7, j7, Double.doubleToRawLongBits(dLongBitsToDouble + d7)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(int i7, double d7) {
        return Double.longBitsToDouble(this.longs.getAndSet(i7, Double.doubleToRawLongBits(d7)));
    }

    public final void lazySet(int i7, double d7) {
        this.longs.lazySet(i7, Double.doubleToRawLongBits(d7));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i7, double d7) {
        this.longs.set(i7, Double.doubleToRawLongBits(d7));
    }

    public String toString() {
        int length = length();
        int i7 = length - 1;
        if (i7 == -1) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(length * 19);
        sb.append('[');
        int i8 = 0;
        while (true) {
            sb.append(Double.longBitsToDouble(this.longs.get(i8)));
            if (i8 == i7) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(',');
            sb.append(' ');
            i8++;
        }
    }

    public final boolean weakCompareAndSet(int i7, double d7, double d8) {
        return this.longs.weakCompareAndSet(i7, Double.doubleToRawLongBits(d7), Double.doubleToRawLongBits(d8));
    }

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i7 = 0; i7 < length; i7++) {
            jArr[i7] = Double.doubleToRawLongBits(dArr[i7]);
        }
        this.longs = new AtomicLongArray(jArr);
    }
}
