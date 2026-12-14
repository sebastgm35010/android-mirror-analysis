package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class ds {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19430d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ du f19433g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19429c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f19431e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f19432f = 0;

    protected ds(du duVar) {
        this.f19433g = duVar;
        this.f19430d = duVar.f19439e;
    }

    private final void b() {
        int i7;
        if (this.f19432f >= 0) {
            return;
        }
        if (this.f19429c == -1) {
            i7 = 0;
        } else {
            if (this.f19430d != -1) {
                int i8 = this.f19433g.f19439e;
                this.f19432f = 1;
                while (i8 != this.f19429c) {
                    i8 = (int) this.f19433g.f19441g[i8];
                    this.f19432f++;
                }
                return;
            }
            i7 = this.f19433g.f19445k;
        }
        this.f19432f = i7;
    }

    public static final void i() {
        throw new UnsupportedOperationException();
    }

    public static final void j() {
        throw new UnsupportedOperationException();
    }

    public abstract void aP(Object obj, int i7);

    public final void forEachRemaining(Object obj) {
        while (hasNext()) {
            int i7 = this.f19430d;
            this.f19431e = i7;
            this.f19430d = (int) this.f19433g.f19441g[i7];
            this.f19429c = i7;
            int i8 = this.f19432f;
            if (i8 >= 0) {
                this.f19432f = i8 + 1;
            }
            aP(obj, i7);
        }
    }

    public final int g() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19430d;
        this.f19431e = i7;
        this.f19430d = (int) this.f19433g.f19441g[i7];
        this.f19429c = i7;
        int i8 = this.f19432f;
        if (i8 >= 0) {
            this.f19432f = i8 + 1;
        }
        return i7;
    }

    public final int h() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19429c;
        this.f19431e = i7;
        this.f19429c = (int) (this.f19433g.f19441g[i7] >>> 32);
        this.f19430d = i7;
        int i8 = this.f19432f;
        if (i8 >= 0) {
            this.f19432f = i8 - 1;
        }
        return i7;
    }

    public final boolean hasNext() {
        return this.f19430d != -1;
    }

    public final boolean hasPrevious() {
        return this.f19429c != -1;
    }

    public final int nextIndex() {
        b();
        return this.f19432f;
    }

    public final int previousIndex() {
        b();
        return this.f19432f - 1;
    }

    public void remove() {
        long j7;
        du duVar;
        b();
        int i7 = this.f19431e;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        int i8 = this.f19429c;
        if (i7 == i8) {
            this.f19432f--;
            i8 = (int) (this.f19433g.f19441g[i7] >>> 32);
            this.f19429c = i8;
        } else {
            this.f19430d = (int) this.f19433g.f19441g[i7];
        }
        du duVar2 = this.f19433g;
        duVar2.f19445k--;
        if (i8 == -1) {
            duVar2.f19439e = this.f19430d;
        } else {
            long[] jArr = duVar2.f19441g;
            long j8 = jArr[i8];
            jArr[i8] = j8 ^ (((((long) this.f19430d) & 4294967295L) ^ j8) & 4294967295L);
        }
        int i9 = this.f19430d;
        if (i9 == -1) {
            duVar2.f19440f = i8;
        } else {
            long[] jArr2 = duVar2.f19441g;
            long j9 = jArr2[i9];
            jArr2[i9] = ((((4294967295L & ((long) i8)) << 32) ^ j9) & (-4294967296L)) ^ j9;
        }
        this.f19431e = -1;
        int i10 = duVar2.f19442h;
        if (i7 == i10) {
            duVar2.f19438d = false;
            duVar2.f19436b[i10] = null;
            return;
        }
        long[] jArr3 = duVar2.f19435a;
        while (true) {
            int i11 = this.f19433g.f19437c & (i7 + 1);
            while (true) {
                j7 = jArr3[i11];
                if (j7 != 0) {
                    duVar = this.f19433g;
                    int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                    int i12 = duVar.f19437c;
                    int i13 = iG & i12;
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
                    jArr3[i7] = 0;
                    this.f19433g.f19436b[i7] = null;
                    return;
                }
            }
            jArr3[i7] = j7;
            Object[] objArr = duVar.f19436b;
            objArr[i7] = objArr[i11];
            if (this.f19430d == i11) {
                this.f19430d = i7;
            }
            if (this.f19429c == i11) {
                this.f19429c = i7;
            }
            duVar.y(i11, i7);
            i7 = i11;
        }
    }
}
