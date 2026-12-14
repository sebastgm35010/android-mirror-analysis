package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class em {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19464c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fv f19467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ eq f19468g;

    public em(eq eqVar) {
        this.f19468g = eqVar;
        this.f19463b = eqVar.f19481e;
        this.f19465d = eqVar.f19484h;
        this.f19466e = eqVar.f19480d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19465d--;
        if (this.f19466e) {
            this.f19466e = false;
            int i8 = this.f19468g.f19481e;
            this.f19464c = i8;
            return i8;
        }
        long[] jArr = this.f19468g.f19477a;
        do {
            i7 = this.f19463b - 1;
            this.f19463b = i7;
            if (i7 < 0) {
                this.f19464c = Integer.MIN_VALUE;
                long jM = this.f19467f.m((-i7) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i9 = this.f19468g.f19479c;
                while (true) {
                    int i10 = iG & i9;
                    if (jM == jArr[i10]) {
                        return i10;
                    }
                    iG = i10 + 1;
                    i9 = this.f19468g.f19479c;
                }
            }
        } while (jArr[i7] == 0);
        this.f19464c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19466e) {
            this.f19466e = false;
            int i8 = this.f19468g.f19481e;
            this.f19464c = i8;
            a(obj, i8);
            this.f19465d--;
        }
        long[] jArr = this.f19468g.f19477a;
        while (this.f19465d != 0) {
            int i9 = this.f19463b - 1;
            this.f19463b = i9;
            if (i9 < 0) {
                this.f19464c = Integer.MIN_VALUE;
                long jM = this.f19467f.m((-i9) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i10 = this.f19468g.f19479c;
                while (true) {
                    i7 = iG & i10;
                    if (jM == jArr[i7]) {
                        break;
                    }
                    iG = i7 + 1;
                    i10 = this.f19468g.f19479c;
                }
                a(obj, i7);
                this.f19465d--;
            } else if (jArr[i9] != 0) {
                this.f19464c = i9;
                a(obj, i9);
                this.f19465d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19465d != 0;
    }

    public void remove() {
        int i7;
        long j7;
        int i8 = this.f19464c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        eq eqVar = this.f19468g;
        int i9 = eqVar.f19481e;
        if (i8 == i9) {
            eqVar.f19480d = false;
            eqVar.f19478b[i9] = null;
        } else {
            int i10 = this.f19463b;
            if (i10 < 0) {
                eqVar.b(this.f19467f.m((-i10) - 1));
                this.f19464c = -1;
                return;
            }
            long[] jArr = eqVar.f19477a;
            loop0: while (true) {
                int i11 = i8 + 1;
                int i12 = this.f19468g.f19479c;
                while (true) {
                    i7 = i12 & i11;
                    j7 = jArr[i7];
                    if (j7 != 0) {
                        eq eqVar2 = this.f19468g;
                        int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                        i11 = eqVar2.f19479c;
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
                    if (this.f19467f == null) {
                        this.f19467f = new fv(2);
                    }
                    this.f19467f.c(jArr[i7]);
                }
                jArr[i8] = j7;
                Object[] objArr = this.f19468g.f19478b;
                objArr[i8] = objArr[i7];
                i8 = i7;
            }
            jArr[i8] = 0;
            this.f19468g.f19478b[i8] = null;
        }
        this.f19468g.f19484h--;
        this.f19464c = -1;
    }
}
