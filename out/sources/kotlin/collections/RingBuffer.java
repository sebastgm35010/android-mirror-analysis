package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class RingBuffer extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Object[] f48848f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int f48849g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f48850h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f48851i0;

    public RingBuffer(Object[] buffer, int i7) {
        Intrinsics.j(buffer, "buffer");
        this.f48848f0 = buffer;
        if (i7 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i7).toString());
        }
        if (i7 <= buffer.length) {
            this.f48849g0 = buffer.length;
            this.f48851i0 = i7;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i7 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    public final boolean B() {
        return size() == this.f48849g0;
    }

    public final void D(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i7).toString());
        }
        if (i7 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i7 + ", size = " + size()).toString());
        }
        if (i7 > 0) {
            int i8 = this.f48850h0;
            int i9 = (i8 + i7) % this.f48849g0;
            if (i8 > i9) {
                ArraysKt___ArraysJvmKt.o(this.f48848f0, null, i8, this.f48849g0);
                ArraysKt___ArraysJvmKt.o(this.f48848f0, null, 0, i9);
            } else {
                ArraysKt___ArraysJvmKt.o(this.f48848f0, null, i8, i9);
            }
            this.f48850h0 = i9;
            this.f48851i0 = size() - i7;
        }
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: g */
    public int get_size() {
        return this.f48851i0;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i7) {
        AbstractList.INSTANCE.b(i7, size());
        return this.f48848f0[(this.f48850h0 + i7) % this.f48849g0];
    }

    @Override // kotlin.collections.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new AbstractIterator<Object>() { // from class: kotlin.collections.RingBuffer.iterator.1

            /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
            private int count;

            /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
            private int index;

            {
                this.count = RingBuffer.this.size();
                this.index = RingBuffer.this.f48850h0;
            }

            @Override // kotlin.collections.AbstractIterator
            protected void f() {
                if (this.count == 0) {
                    g();
                    return;
                }
                h(RingBuffer.this.f48848f0[this.index]);
                this.index = (this.index + 1) % RingBuffer.this.f48849g0;
                this.count--;
            }
        };
    }

    public final void m(Object obj) {
        if (B()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.f48848f0[(this.f48850h0 + size()) % this.f48849g0] = obj;
        this.f48851i0 = size() + 1;
    }

    public final RingBuffer r(int i7) {
        Object[] array;
        int i8 = this.f48849g0;
        int iJ = kotlin.ranges.d.j(i8 + (i8 >> 1) + 1, i7);
        if (this.f48850h0 == 0) {
            array = Arrays.copyOf(this.f48848f0, iJ);
            Intrinsics.i(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iJ]);
        }
        return new RingBuffer(array, size());
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.j(array, "array");
        if (array.length < size()) {
            array = Arrays.copyOf(array, size());
            Intrinsics.i(array, "copyOf(...)");
        }
        int size = size();
        int i7 = 0;
        int i8 = 0;
        for (int i9 = this.f48850h0; i8 < size && i9 < this.f48849g0; i9++) {
            array[i8] = this.f48848f0[i9];
            i8++;
        }
        while (i8 < size) {
            array[i8] = this.f48848f0[i7];
            i8++;
            i7++;
        }
        return e.f(size, array);
    }

    public RingBuffer(int i7) {
        this(new Object[i7], 0);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
