package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class gs implements gw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19900b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ gt f19903e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19899a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19901c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19902d = 0;

    public gs(gt gtVar) {
        this.f19903e = gtVar;
        this.f19900b = gtVar.f19908d;
    }

    private final void a() {
        int i7;
        if (this.f19902d >= 0) {
            return;
        }
        if (this.f19899a == -1) {
            i7 = 0;
        } else {
            if (this.f19900b != -1) {
                int i8 = this.f19903e.f19908d;
                this.f19902d = 1;
                while (i8 != this.f19899a) {
                    i8 = (int) this.f19903e.f19910f[i8];
                    this.f19902d++;
                }
                return;
            }
            i7 = this.f19903e.f19914j;
        }
        this.f19902d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        gv.a();
    }

    @Override // java.util.Iterator
    public final void forEachRemaining(Consumer consumer) {
        gt gtVar = this.f19903e;
        Object[] objArr = gtVar.f19905a;
        long[] jArr = gtVar.f19910f;
        while (true) {
            int i7 = this.f19900b;
            if (i7 == -1) {
                return;
            }
            this.f19901c = i7;
            this.f19900b = (int) jArr[i7];
            this.f19899a = i7;
            int i8 = this.f19902d;
            if (i8 >= 0) {
                this.f19902d = i8 + 1;
            }
            consumer.accept(objArr[i7]);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19900b != -1;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19899a != -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19900b;
        this.f19901c = i7;
        gt gtVar = this.f19903e;
        this.f19900b = (int) gtVar.f19910f[i7];
        this.f19899a = i7;
        int i8 = this.f19902d;
        if (i8 >= 0) {
            this.f19902d = i8 + 1;
        }
        return gtVar.f19905a[i7];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return this.f19902d;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19899a;
        this.f19901c = i7;
        gt gtVar = this.f19903e;
        this.f19899a = (int) (gtVar.f19910f[i7] >>> 32);
        this.f19900b = i7;
        int i8 = this.f19902d;
        if (i8 >= 0) {
            this.f19902d = i8 - 1;
        }
        return gtVar.f19905a[i7];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return this.f19902d - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        Object obj;
        gt gtVar;
        a();
        int i7 = this.f19901c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        int i8 = this.f19899a;
        if (i7 == i8) {
            this.f19902d--;
            i8 = (int) (this.f19903e.f19910f[i7] >>> 32);
            this.f19899a = i8;
        } else {
            this.f19900b = (int) this.f19903e.f19910f[i7];
        }
        gt gtVar2 = this.f19903e;
        gtVar2.f19914j--;
        if (i8 == -1) {
            gtVar2.f19908d = this.f19900b;
        } else {
            long[] jArr = gtVar2.f19910f;
            long j7 = jArr[i8];
            jArr[i8] = j7 ^ (((((long) this.f19900b) & 4294967295L) ^ j7) & 4294967295L);
        }
        int i9 = this.f19900b;
        if (i9 == -1) {
            gtVar2.f19909e = i8;
        } else {
            long[] jArr2 = gtVar2.f19910f;
            long j8 = jArr2[i9];
            jArr2[i9] = ((((4294967295L & ((long) i8)) << 32) ^ j8) & (-4294967296L)) ^ j8;
        }
        this.f19901c = -1;
        int i10 = gtVar2.f19911g;
        if (i7 == i10) {
            gtVar2.f19907c = false;
            gtVar2.f19905a[i10] = null;
            return;
        }
        Object[] objArr = gtVar2.f19905a;
        while (true) {
            int i11 = this.f19903e.f19906b & (i7 + 1);
            while (true) {
                obj = objArr[i11];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    gtVar = this.f19903e;
                    int i12 = gtVar.f19906b;
                    int i13 = iE & i12;
                    if (i7 > i11) {
                        if (i7 >= i13 && i13 > i11) {
                            break;
                        } else {
                            i11 = (i11 + 1) & i12;
                        }
                    } else if (i7 >= i13 || i13 > i11) {
                        break;
                    } else {
                        i11 = (i11 + 1) & i12;
                    }
                } else {
                    objArr[i7] = null;
                    return;
                }
            }
            objArr[i7] = obj;
            if (this.f19900b == i11) {
                this.f19900b = i7;
            }
            if (this.f19899a == i11) {
                this.f19899a = i7;
            }
            gtVar.i(i11, i7);
            i7 = i11;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        gv.c();
    }
}
