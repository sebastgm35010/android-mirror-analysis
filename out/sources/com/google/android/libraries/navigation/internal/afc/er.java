package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class er {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19808d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ et f19811g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19807c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f19809e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f19810f = 0;

    protected er(et etVar) {
        this.f19811g = etVar;
        this.f19808d = etVar.f19817e;
    }

    private final void b() {
        int i7;
        if (this.f19810f >= 0) {
            return;
        }
        if (this.f19807c == -1) {
            i7 = 0;
        } else {
            if (this.f19808d != -1) {
                int i8 = this.f19811g.f19817e;
                this.f19810f = 1;
                while (i8 != this.f19807c) {
                    i8 = (int) this.f19811g.f19819g[i8];
                    this.f19810f++;
                }
                return;
            }
            i7 = this.f19811g.f19823k;
        }
        this.f19810f = i7;
    }

    public static final void f() {
        throw new UnsupportedOperationException();
    }

    public static final void g() {
        throw new UnsupportedOperationException();
    }

    public abstract void a(Object obj, int i7);

    public final int c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19808d;
        this.f19809e = i7;
        this.f19808d = (int) this.f19811g.f19819g[i7];
        this.f19807c = i7;
        int i8 = this.f19810f;
        if (i8 >= 0) {
            this.f19810f = i8 + 1;
        }
        return i7;
    }

    public final int d() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19807c;
        this.f19809e = i7;
        this.f19807c = (int) (this.f19811g.f19819g[i7] >>> 32);
        this.f19808d = i7;
        int i8 = this.f19810f;
        if (i8 >= 0) {
            this.f19810f = i8 - 1;
        }
        return i7;
    }

    public final void e(Object obj) {
        while (hasNext()) {
            int i7 = this.f19808d;
            this.f19809e = i7;
            this.f19808d = (int) this.f19811g.f19819g[i7];
            this.f19807c = i7;
            int i8 = this.f19810f;
            if (i8 >= 0) {
                this.f19810f = i8 + 1;
            }
            a(obj, i7);
        }
    }

    public final boolean hasNext() {
        return this.f19808d != -1;
    }

    public final boolean hasPrevious() {
        return this.f19807c != -1;
    }

    public final int nextIndex() {
        b();
        return this.f19810f;
    }

    public final int previousIndex() {
        b();
        return this.f19810f - 1;
    }

    public void remove() {
        Object obj;
        et etVar;
        b();
        int i7 = this.f19809e;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        int i8 = this.f19807c;
        if (i7 == i8) {
            this.f19810f--;
            i8 = (int) (this.f19811g.f19819g[i7] >>> 32);
            this.f19807c = i8;
        } else {
            this.f19808d = (int) this.f19811g.f19819g[i7];
        }
        et etVar2 = this.f19811g;
        etVar2.f19823k--;
        if (i8 == -1) {
            etVar2.f19817e = this.f19808d;
        } else {
            long[] jArr = etVar2.f19819g;
            long j7 = jArr[i8];
            jArr[i8] = j7 ^ (((((long) this.f19808d) & 4294967295L) ^ j7) & 4294967295L);
        }
        int i9 = this.f19808d;
        if (i9 == -1) {
            etVar2.f19818f = i8;
        } else {
            long[] jArr2 = etVar2.f19819g;
            long j8 = jArr2[i9];
            jArr2[i9] = ((((4294967295L & ((long) i8)) << 32) ^ j8) & (-4294967296L)) ^ j8;
        }
        this.f19809e = -1;
        int i10 = etVar2.f19820h;
        if (i7 == i10) {
            etVar2.f19816d = false;
            etVar2.f19813a[i10] = null;
            etVar2.f19814b[i10] = null;
            return;
        }
        Object[] objArr = etVar2.f19813a;
        while (true) {
            int i11 = this.f19811g.f19815c & (i7 + 1);
            while (true) {
                obj = objArr[i11];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    etVar = this.f19811g;
                    int i12 = etVar.f19815c;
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
                    this.f19811g.f19814b[i7] = null;
                    return;
                }
            }
            objArr[i7] = obj;
            Object[] objArr2 = etVar.f19814b;
            objArr2[i7] = objArr2[i11];
            if (this.f19808d == i11) {
                this.f19808d = i7;
            }
            if (this.f19807c == i11) {
                this.f19807c = i7;
            }
            etVar.n(i11, i7);
            i7 = i11;
        }
    }
}
