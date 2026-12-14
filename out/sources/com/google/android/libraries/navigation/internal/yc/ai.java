package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
abstract class ai extends aq implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient lh f39730a = g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient long f39731b;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        this.f39730a = g();
        for (int i8 = 0; i8 < i7; i8++) {
            a(objectInputStream.readObject(), objectInputStream.readInt());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(m().size());
        for (kp kpVar : m()) {
            objectOutputStream.writeObject(kpVar.b());
            objectOutputStream.writeInt(kpVar.a());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public int a(Object obj, int i7) {
        long j7;
        if (i7 == 0) {
            return b(obj);
        }
        com.google.android.libraries.navigation.internal.ya.ar.d(i7 > 0, "occurrences cannot be negative: %s", i7);
        int iE = this.f39730a.e(obj);
        if (iE != -1) {
            long j8 = i7;
            int iC = this.f39730a.c(iE);
            long j9 = ((long) iC) + j8;
            com.google.android.libraries.navigation.internal.ya.ar.e(j9 <= 2147483647L, "too many occurrences: %s", j9);
            this.f39730a.p(iE, (int) j9);
            this.f39731b += j8;
            return iC;
        }
        lh lhVar = this.f39730a;
        bo.b(i7, "count");
        long[] jArr = lhVar.f40132f;
        Object[] objArr = lhVar.f40127a;
        int[] iArr = lhVar.f40128b;
        int iB = ed.b(obj);
        int iD = lhVar.d() & iB;
        int i8 = lhVar.f40129c;
        int[] iArr2 = lhVar.f40131e;
        int i9 = iArr2[iD];
        if (i9 != -1) {
            while (true) {
                long j10 = jArr[i9];
                if (lh.b(j10) == iB && com.google.android.libraries.navigation.internal.ya.am.a(obj, objArr[i9])) {
                    j7 = i7;
                    int i10 = iArr[i9];
                    iArr[i9] = i7;
                } else {
                    int i11 = (int) j10;
                    if (i11 == -1) {
                        jArr[i9] = lh.j(j10, i8);
                        break;
                    }
                    i9 = i11;
                }
                this.f39731b += j7;
                return 0;
            }
        }
        iArr2[iD] = i8;
        if (i8 == Integer.MAX_VALUE) {
            throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
        }
        long j11 = i7;
        int i12 = i8 + 1;
        int length = lhVar.f40132f.length;
        if (i12 > length) {
            int iMax = Math.max(1, length >>> 1) + length;
            if (iMax < 0) {
                iMax = Integer.MAX_VALUE;
            }
            if (iMax != length) {
                lhVar.o(iMax);
            }
        }
        lhVar.m(i8, obj, i7, iB);
        lhVar.f40129c = i12;
        if (i8 >= lhVar.f40134h) {
            int length2 = lhVar.f40131e.length;
            int i13 = length2 + length2;
            if (length2 >= 1073741824) {
                lhVar.f40134h = Integer.MAX_VALUE;
            } else {
                int i14 = ((int) (i13 * lhVar.f40133g)) + 1;
                int[] iArrQ = lh.q(i13);
                long[] jArr2 = lhVar.f40132f;
                int length3 = iArrQ.length - 1;
                for (int i15 = 0; i15 < lhVar.f40129c; i15++) {
                    int iB2 = lh.b(jArr2[i15]);
                    int i16 = iB2 & length3;
                    int i17 = iArrQ[i16];
                    iArrQ[i16] = i15;
                    jArr2[i15] = (((long) i17) & 4294967295L) | (((long) iB2) << 32);
                }
                lhVar.f40134h = i14;
                lhVar.f40131e = iArrQ;
            }
        }
        lhVar.f40130d++;
        j7 = j11;
        this.f39731b += j7;
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.kq
    public final int b(Object obj) {
        lh lhVar = this.f39730a;
        int iE = lhVar.e(obj);
        if (iE == -1) {
            return 0;
        }
        return lhVar.f40128b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final int c() {
        return this.f39730a.f40129c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f39730a.l();
        this.f39731b = 0L;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public int d(Object obj, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.d(true, "occurrences cannot be negative: %s", i7);
        int iE = this.f39730a.e(obj);
        if (iE == -1) {
            return 0;
        }
        int iC = this.f39730a.c(iE);
        if (iC > i7) {
            this.f39730a.p(iE, iC - i7);
        } else {
            this.f39730a.i(iE);
            i7 = iC;
        }
        this.f39731b -= (long) i7;
        return iC;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final Iterator e() {
        return new af(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq
    public final Iterator f() {
        return new ag(this);
    }

    public abstract lh g();

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public final void h(Object obj) {
        bo.d(0, "count");
        this.f39731b += (long) (-this.f39730a.h(obj, ed.b(obj)));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aq, com.google.android.libraries.navigation.internal.yc.kq
    public final boolean i(Object obj, int i7) {
        bo.d(i7, "oldCount");
        bo.d(0, "newCount");
        int iE = this.f39730a.e(obj);
        if (iE == -1) {
            return i7 == 0;
        }
        if (this.f39730a.c(iE) != i7) {
            return false;
        }
        this.f39730a.i(iE);
        this.f39731b -= (long) i7;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return kw.a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.android.libraries.navigation.internal.yc.kq
    public int size() {
        return com.google.android.libraries.navigation.internal.za.i.e(this.f39731b);
    }
}
