package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class cr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19371c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fv f19374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cv f19375g;

    public cr(cv cvVar) {
        this.f19375g = cvVar;
        this.f19370b = cvVar.f19388f;
        this.f19372d = cvVar.f19391i;
        this.f19373e = cvVar.f19387e;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19372d--;
        if (this.f19373e) {
            this.f19373e = false;
            int i8 = this.f19375g.f19388f;
            this.f19371c = i8;
            return i8;
        }
        long[] jArr = this.f19375g.f19384b;
        do {
            i7 = this.f19370b - 1;
            this.f19370b = i7;
            if (i7 < 0) {
                this.f19371c = Integer.MIN_VALUE;
                long jM = this.f19374f.m((-i7) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i9 = this.f19375g.f19386d;
                while (true) {
                    int i10 = iG & i9;
                    if (jM == jArr[i10]) {
                        return i10;
                    }
                    iG = i10 + 1;
                    i9 = this.f19375g.f19386d;
                }
            }
        } while (jArr[i7] == 0);
        this.f19371c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19373e) {
            this.f19373e = false;
            int i8 = this.f19375g.f19388f;
            this.f19371c = i8;
            a(obj, i8);
            this.f19372d--;
        }
        long[] jArr = this.f19375g.f19384b;
        while (this.f19372d != 0) {
            int i9 = this.f19370b - 1;
            this.f19370b = i9;
            if (i9 < 0) {
                this.f19371c = Integer.MIN_VALUE;
                long jM = this.f19374f.m((-i9) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i10 = this.f19375g.f19386d;
                while (true) {
                    i7 = iG & i10;
                    if (jM == jArr[i7]) {
                        break;
                    }
                    iG = i7 + 1;
                    i10 = this.f19375g.f19386d;
                }
                a(obj, i7);
                this.f19372d--;
            } else if (jArr[i9] != 0) {
                this.f19371c = i9;
                a(obj, i9);
                this.f19372d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19372d != 0;
    }

    public void remove() {
        int i7;
        long j7;
        int i8 = this.f19371c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        cv cvVar = this.f19375g;
        if (i8 == cvVar.f19388f) {
            cvVar.f19387e = false;
        } else {
            int i9 = this.f19370b;
            if (i9 < 0) {
                cvVar.c(this.f19374f.m((-i9) - 1));
                this.f19371c = -1;
                return;
            }
            long[] jArr = cvVar.f19384b;
            loop0: while (true) {
                int i10 = i8 + 1;
                int i11 = this.f19375g.f19386d;
                while (true) {
                    i7 = i11 & i10;
                    j7 = jArr[i7];
                    if (j7 != 0) {
                        cv cvVar2 = this.f19375g;
                        int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                        i10 = cvVar2.f19386d;
                        int i12 = iG & i10;
                        if (i8 > i7) {
                            if (i8 >= i12 && i12 > i7) {
                                break;
                            } else {
                                i11 = i7 + 1;
                            }
                        } else if (i8 >= i12 || i12 > i7) {
                            break;
                        } else {
                            i11 = i7 + 1;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i7 < i8) {
                    if (this.f19374f == null) {
                        this.f19374f = new fv(2);
                    }
                    this.f19374f.c(jArr[i7]);
                }
                jArr[i8] = j7;
                long[] jArr2 = this.f19375g.f19385c;
                jArr2[i8] = jArr2[i7];
                i8 = i7;
            }
            jArr[i8] = 0;
        }
        this.f19375g.f19391i--;
        this.f19371c = -1;
    }
}
