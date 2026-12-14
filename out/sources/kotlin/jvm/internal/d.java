package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.DoubleIterator;

/* JADX INFO: loaded from: classes7.dex */
final class d extends DoubleIterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double[] f49145b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f49146f0;

    public d(double[] array) {
        Intrinsics.j(array, "array");
        this.f49145b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49146f0 < this.f49145b.length;
    }

    @Override // kotlin.collections.DoubleIterator
    public double nextDouble() {
        try {
            double[] dArr = this.f49145b;
            int i7 = this.f49146f0;
            this.f49146f0 = i7 + 1;
            return dArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f49146f0--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }
}
