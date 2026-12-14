package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class fl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19505c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fv f19508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ fp f19509g;

    public fl(fp fpVar) {
        this.f19509g = fpVar;
        this.f19504b = fpVar.f19522e;
        this.f19506d = fpVar.f19525h;
        this.f19507e = fpVar.f19521d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19506d--;
        if (this.f19507e) {
            this.f19507e = false;
            int i8 = this.f19509g.f19522e;
            this.f19505c = i8;
            return i8;
        }
        long[] jArr = this.f19509g.f19518a;
        do {
            i7 = this.f19504b - 1;
            this.f19504b = i7;
            if (i7 < 0) {
                this.f19505c = Integer.MIN_VALUE;
                long jM = this.f19508f.m((-i7) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i9 = this.f19509g.f19520c;
                while (true) {
                    int i10 = iG & i9;
                    if (jM == jArr[i10]) {
                        return i10;
                    }
                    iG = i10 + 1;
                    i9 = this.f19509g.f19520c;
                }
            }
        } while (jArr[i7] == 0);
        this.f19505c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19507e) {
            this.f19507e = false;
            int i8 = this.f19509g.f19522e;
            this.f19505c = i8;
            a(obj, i8);
            this.f19506d--;
        }
        long[] jArr = this.f19509g.f19518a;
        while (this.f19506d != 0) {
            int i9 = this.f19504b - 1;
            this.f19504b = i9;
            if (i9 < 0) {
                this.f19505c = Integer.MIN_VALUE;
                long jM = this.f19508f.m((-i9) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i10 = this.f19509g.f19520c;
                while (true) {
                    i7 = iG & i10;
                    if (jM == jArr[i7]) {
                        break;
                    }
                    iG = i7 + 1;
                    i10 = this.f19509g.f19520c;
                }
                a(obj, i7);
                this.f19506d--;
            } else if (jArr[i9] != 0) {
                this.f19505c = i9;
                a(obj, i9);
                this.f19506d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19506d != 0;
    }

    public void remove() {
        int i7;
        long j7;
        int i8 = this.f19505c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        fp fpVar = this.f19509g;
        int i9 = fpVar.f19522e;
        if (i8 == i9) {
            fpVar.f19521d = false;
            fpVar.f19519b[i9] = null;
        } else {
            int i10 = this.f19504b;
            if (i10 < 0) {
                fpVar.b(this.f19508f.m((-i10) - 1));
                this.f19505c = -1;
                return;
            }
            long[] jArr = fpVar.f19518a;
            loop0: while (true) {
                int i11 = i8 + 1;
                int i12 = this.f19509g.f19520c;
                while (true) {
                    i7 = i12 & i11;
                    j7 = jArr[i7];
                    if (j7 != 0) {
                        fp fpVar2 = this.f19509g;
                        int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                        i11 = fpVar2.f19520c;
                        int i13 = iG & i11;
                        if (i8 > i7) {
                            if (i8 >= i13 && i13 > i7) {
                                break;
                            } else {
                                i12 = i7 + 1;
                            }
                        } else if (i8 >= i13 || i13 > i7) {
                            break;
                        } else {
                            i12 = i7 + 1;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i7 < i8) {
                    if (this.f19508f == null) {
                        this.f19508f = new fv(2);
                    }
                    this.f19508f.c(jArr[i7]);
                }
                jArr[i8] = j7;
                Object[] objArr = this.f19509g.f19519b;
                objArr[i8] = objArr[i7];
                i8 = i7;
            }
            jArr[i8] = 0;
            this.f19509g.f19519b[i8] = null;
        }
        this.f19509g.f19525h--;
        this.f19505c = -1;
    }
}
