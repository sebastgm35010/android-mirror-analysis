package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class eo implements et {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19224b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ep f19227e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19223a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19225c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19226d = 0;

    public eo(ep epVar) {
        this.f19227e = epVar;
        this.f19224b = epVar.f19231d;
    }

    private final void g() {
        int i7;
        if (this.f19226d >= 0) {
            return;
        }
        if (this.f19223a == -1) {
            i7 = 0;
        } else {
            if (this.f19224b != -1) {
                int i8 = this.f19227e.f19231d;
                this.f19226d = 1;
                while (i8 != this.f19223a) {
                    i8 = (int) this.f19227e.f19233f[i8];
                    this.f19226d++;
                }
                return;
            }
            i7 = this.f19227e.f19237j;
        }
        this.f19226d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19223a;
        this.f19225c = i7;
        ep epVar = this.f19227e;
        this.f19223a = (int) (epVar.f19233f[i7] >>> 32);
        this.f19224b = i7;
        int i8 = this.f19226d;
        if (i8 >= 0) {
            this.f19226d = i8 - 1;
        }
        return epVar.f19228a[i7];
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        d((Integer) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ Integer b() {
        return dj.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void c(int i7) {
        es.g();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void d(Integer num) {
        es.c(this, num);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void e(int i7) {
        es.i();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void f(Integer num) {
        es.e(this, num);
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19224b != -1;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19223a != -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        g();
        return this.f19226d;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19224b;
        this.f19225c = i7;
        ep epVar = this.f19227e;
        this.f19224b = (int) epVar.f19233f[i7];
        this.f19223a = i7;
        int i8 = this.f19226d;
        if (i8 >= 0) {
            this.f19226d = i8 + 1;
        }
        return epVar.f19228a[i7];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        g();
        return this.f19226d - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7;
        ep epVar;
        g();
        int i8 = this.f19225c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        int i9 = this.f19223a;
        if (i8 == i9) {
            this.f19226d--;
            i9 = (int) (this.f19227e.f19233f[i8] >>> 32);
            this.f19223a = i9;
        } else {
            this.f19224b = (int) this.f19227e.f19233f[i8];
        }
        ep epVar2 = this.f19227e;
        epVar2.f19237j--;
        if (i9 == -1) {
            epVar2.f19231d = this.f19224b;
        } else {
            long[] jArr = epVar2.f19233f;
            long j7 = jArr[i9];
            jArr[i9] = j7 ^ (((((long) this.f19224b) & 4294967295L) ^ j7) & 4294967295L);
        }
        int i10 = this.f19224b;
        if (i10 == -1) {
            epVar2.f19232e = i9;
        } else {
            long[] jArr2 = epVar2.f19233f;
            long j8 = jArr2[i10];
            jArr2[i10] = ((((4294967295L & ((long) i9)) << 32) ^ j8) & (-4294967296L)) ^ j8;
        }
        this.f19225c = -1;
        int i11 = epVar2.f19234g;
        if (i8 == i11) {
            epVar2.f19230c = false;
            epVar2.f19228a[i11] = 0;
            return;
        }
        int[] iArr = epVar2.f19228a;
        while (true) {
            int i12 = this.f19227e.f19229b & (i8 + 1);
            while (true) {
                i7 = iArr[i12];
                if (i7 != 0) {
                    epVar = this.f19227e;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                    int i13 = epVar.f19229b;
                    int i14 = iE & i13;
                    if (i8 > i12) {
                        if (i8 >= i14 && i14 > i12) {
                            break;
                        } else {
                            i12 = (i12 + 1) & i13;
                        }
                    } else if (i8 >= i14 || i14 > i12) {
                        break;
                    } else {
                        i12 = (i12 + 1) & i13;
                    }
                } else {
                    iArr[i8] = 0;
                    return;
                }
            }
            iArr[i8] = i7;
            if (this.f19224b == i12) {
                this.f19224b = i8;
            }
            if (this.f19223a == i12) {
                this.f19223a = i8;
            }
            epVar.B(i12, i8);
            i8 = i12;
        }
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Integer) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(IntConsumer intConsumer) {
        ep epVar = this.f19227e;
        int[] iArr = epVar.f19228a;
        long[] jArr = epVar.f19233f;
        while (true) {
            int i7 = this.f19224b;
            if (i7 == -1) {
                return;
            }
            this.f19225c = i7;
            this.f19224b = (int) jArr[i7];
            this.f19223a = i7;
            int i8 = this.f19226d;
            if (i8 >= 0) {
                this.f19226d = i8 + 1;
            }
            intConsumer.accept(iArr[i7]);
        }
    }
}
