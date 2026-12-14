package com.google.common.util.concurrent;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
public class AtomicDouble extends Number implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLong value;

    public AtomicDouble(double d7) {
        this.value = new AtomicLong(Double.doubleToRawLongBits(d7));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.value = new AtomicLong();
        set(objectInputStream.readDouble());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeDouble(get());
    }

    @CanIgnoreReturnValue
    public final double addAndGet(double d7) {
        long j7;
        double dLongBitsToDouble;
        do {
            j7 = this.value.get();
            dLongBitsToDouble = Double.longBitsToDouble(j7) + d7;
        } while (!this.value.compareAndSet(j7, Double.doubleToRawLongBits(dLongBitsToDouble)));
        return dLongBitsToDouble;
    }

    public final boolean compareAndSet(double d7, double d8) {
        return this.value.compareAndSet(Double.doubleToRawLongBits(d7), Double.doubleToRawLongBits(d8));
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return get();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) get();
    }

    public final double get() {
        return Double.longBitsToDouble(this.value.get());
    }

    @CanIgnoreReturnValue
    public final double getAndAdd(double d7) {
        long j7;
        double dLongBitsToDouble;
        do {
            j7 = this.value.get();
            dLongBitsToDouble = Double.longBitsToDouble(j7);
        } while (!this.value.compareAndSet(j7, Double.doubleToRawLongBits(dLongBitsToDouble + d7)));
        return dLongBitsToDouble;
    }

    public final double getAndSet(double d7) {
        return Double.longBitsToDouble(this.value.getAndSet(Double.doubleToRawLongBits(d7)));
    }

    @Override // java.lang.Number
    public int intValue() {
        return (int) get();
    }

    public final void lazySet(double d7) {
        this.value.lazySet(Double.doubleToRawLongBits(d7));
    }

    @Override // java.lang.Number
    public long longValue() {
        return (long) get();
    }

    public final void set(double d7) {
        this.value.set(Double.doubleToRawLongBits(d7));
    }

    public String toString() {
        return Double.toString(get());
    }

    public final boolean weakCompareAndSet(double d7, double d8) {
        return this.value.weakCompareAndSet(Double.doubleToRawLongBits(d7), Double.doubleToRawLongBits(d8));
    }

    public AtomicDouble() {
        this(0.0d);
    }
}
