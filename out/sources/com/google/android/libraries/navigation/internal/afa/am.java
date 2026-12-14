package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class am {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19034c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    de f19037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ aq f19038g;

    public am(aq aqVar) {
        this.f19038g = aqVar;
        this.f19033b = aqVar.f19051e;
        this.f19035d = aqVar.f19054h;
        this.f19036e = aqVar.f19050d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19035d--;
        if (this.f19036e) {
            this.f19036e = false;
            int i8 = this.f19038g.f19051e;
            this.f19034c = i8;
            return i8;
        }
        int[] iArr = this.f19038g.f19047a;
        do {
            i7 = this.f19033b - 1;
            this.f19033b = i7;
            if (i7 < 0) {
                this.f19034c = Integer.MIN_VALUE;
                int iN = this.f19037f.n((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i9 = this.f19038g.f19049c;
                while (true) {
                    int i10 = iE & i9;
                    if (iN == iArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19038g.f19049c;
                }
            }
        } while (iArr[i7] == 0);
        this.f19034c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19036e) {
            this.f19036e = false;
            int i8 = this.f19038g.f19051e;
            this.f19034c = i8;
            a(obj, i8);
            this.f19035d--;
        }
        int[] iArr = this.f19038g.f19047a;
        while (this.f19035d != 0) {
            int i9 = this.f19033b - 1;
            this.f19033b = i9;
            if (i9 < 0) {
                this.f19034c = Integer.MIN_VALUE;
                int iN = this.f19037f.n((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i10 = this.f19038g.f19049c;
                while (true) {
                    i7 = iE & i10;
                    if (iN == iArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19038g.f19049c;
                }
                a(obj, i7);
                this.f19035d--;
            } else if (iArr[i9] != 0) {
                this.f19034c = i9;
                a(obj, i9);
                this.f19035d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19035d != 0;
    }

    public void remove() {
        int i7;
        int i8 = this.f19034c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        aq aqVar = this.f19038g;
        if (i8 == aqVar.f19051e) {
            aqVar.f19050d = false;
        } else {
            int i9 = this.f19033b;
            if (i9 < 0) {
                aqVar.b(this.f19037f.n((-i9) - 1));
                this.f19034c = -1;
                return;
            }
            int[] iArr = aqVar.f19047a;
            loop0: while (true) {
                int i10 = this.f19038g.f19049c & (i8 + 1);
                while (true) {
                    i7 = iArr[i10];
                    if (i7 != 0) {
                        aq aqVar2 = this.f19038g;
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                        int i11 = aqVar2.f19049c;
                        int i12 = iE & i11;
                        if (i8 > i10) {
                            if (i8 >= i12 && i12 > i10) {
                                break;
                            } else {
                                i10 = (i10 + 1) & i11;
                            }
                        } else if (i8 >= i12 || i12 > i10) {
                            break;
                        } else {
                            i10 = (i10 + 1) & i11;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i10 < i8) {
                    if (this.f19037f == null) {
                        this.f19037f = new de(2);
                    }
                    this.f19037f.c(iArr[i10]);
                }
                iArr[i8] = i7;
                int[] iArr2 = this.f19038g.f19048b;
                iArr2[i8] = iArr2[i10];
                i8 = i10;
            }
            iArr[i8] = 0;
        }
        this.f19038g.f19054h--;
        this.f19034c = -1;
    }
}
