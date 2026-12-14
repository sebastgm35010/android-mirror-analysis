package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class bq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19326c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fv f19329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bu f19330g;

    public bq(bu buVar) {
        this.f19330g = buVar;
        this.f19325b = buVar.f19343e;
        this.f19327d = buVar.f19346h;
        this.f19328e = buVar.f19342d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19327d--;
        if (this.f19328e) {
            this.f19328e = false;
            int i8 = this.f19330g.f19343e;
            this.f19326c = i8;
            return i8;
        }
        long[] jArr = this.f19330g.f19339a;
        do {
            i7 = this.f19325b - 1;
            this.f19325b = i7;
            if (i7 < 0) {
                this.f19326c = Integer.MIN_VALUE;
                long jM = this.f19329f.m((-i7) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i9 = this.f19330g.f19341c;
                while (true) {
                    int i10 = iG & i9;
                    if (jM == jArr[i10]) {
                        return i10;
                    }
                    iG = i10 + 1;
                    i9 = this.f19330g.f19341c;
                }
            }
        } while (jArr[i7] == 0);
        this.f19326c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19328e) {
            this.f19328e = false;
            int i8 = this.f19330g.f19343e;
            this.f19326c = i8;
            a(obj, i8);
            this.f19327d--;
        }
        long[] jArr = this.f19330g.f19339a;
        while (this.f19327d != 0) {
            int i9 = this.f19325b - 1;
            this.f19325b = i9;
            if (i9 < 0) {
                this.f19326c = Integer.MIN_VALUE;
                long jM = this.f19329f.m((-i9) - 1);
                int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(jM);
                int i10 = this.f19330g.f19341c;
                while (true) {
                    i7 = iG & i10;
                    if (jM == jArr[i7]) {
                        break;
                    }
                    iG = i7 + 1;
                    i10 = this.f19330g.f19341c;
                }
                a(obj, i7);
                this.f19327d--;
            } else if (jArr[i9] != 0) {
                this.f19326c = i9;
                a(obj, i9);
                this.f19327d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19327d != 0;
    }

    public void remove() {
        int i7;
        long j7;
        int i8 = this.f19326c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        bu buVar = this.f19330g;
        if (i8 == buVar.f19343e) {
            buVar.f19342d = false;
        } else {
            int i9 = this.f19325b;
            if (i9 < 0) {
                buVar.b(this.f19329f.m((-i9) - 1));
                this.f19326c = -1;
                return;
            }
            long[] jArr = buVar.f19339a;
            loop0: while (true) {
                int i10 = i8 + 1;
                int i11 = this.f19330g.f19341c;
                while (true) {
                    i7 = i11 & i10;
                    j7 = jArr[i7];
                    if (j7 != 0) {
                        bu buVar2 = this.f19330g;
                        int iG = (int) com.google.android.libraries.navigation.internal.aew.e.g(j7);
                        i10 = buVar2.f19341c;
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
                    if (this.f19329f == null) {
                        this.f19329f = new fv(2);
                    }
                    this.f19329f.c(jArr[i7]);
                }
                jArr[i8] = j7;
                int[] iArr = this.f19330g.f19340b;
                iArr[i8] = iArr[i7];
                i8 = i7;
            }
            jArr[i8] = 0;
        }
        this.f19330g.f19346h--;
        this.f19326c = -1;
    }
}
