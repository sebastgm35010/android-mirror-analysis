package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class bv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19104c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    de f19107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bz f19108g;

    public bv(bz bzVar) {
        this.f19108g = bzVar;
        this.f19103b = bzVar.f19121e;
        this.f19105d = bzVar.f19124h;
        this.f19106e = bzVar.f19120d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19105d--;
        if (this.f19106e) {
            this.f19106e = false;
            int i8 = this.f19108g.f19121e;
            this.f19104c = i8;
            return i8;
        }
        int[] iArr = this.f19108g.f19117a;
        do {
            i7 = this.f19103b - 1;
            this.f19103b = i7;
            if (i7 < 0) {
                this.f19104c = Integer.MIN_VALUE;
                int iN = this.f19107f.n((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i9 = this.f19108g.f19119c;
                while (true) {
                    int i10 = iE & i9;
                    if (iN == iArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19108g.f19119c;
                }
            }
        } while (iArr[i7] == 0);
        this.f19104c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19106e) {
            this.f19106e = false;
            int i8 = this.f19108g.f19121e;
            this.f19104c = i8;
            a(obj, i8);
            this.f19105d--;
        }
        int[] iArr = this.f19108g.f19117a;
        while (this.f19105d != 0) {
            int i9 = this.f19103b - 1;
            this.f19103b = i9;
            if (i9 < 0) {
                this.f19104c = Integer.MIN_VALUE;
                int iN = this.f19107f.n((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i10 = this.f19108g.f19119c;
                while (true) {
                    i7 = iE & i10;
                    if (iN == iArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19108g.f19119c;
                }
                a(obj, i7);
                this.f19105d--;
            } else if (iArr[i9] != 0) {
                this.f19104c = i9;
                a(obj, i9);
                this.f19105d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19105d != 0;
    }

    public void remove() {
        int i7;
        int i8 = this.f19104c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        bz bzVar = this.f19108g;
        int i9 = bzVar.f19121e;
        if (i8 == i9) {
            bzVar.f19120d = false;
            bzVar.f19118b[i9] = null;
        } else {
            int i10 = this.f19103b;
            if (i10 < 0) {
                bzVar.b(this.f19107f.n((-i10) - 1));
                this.f19104c = -1;
                return;
            }
            int[] iArr = bzVar.f19117a;
            loop0: while (true) {
                int i11 = this.f19108g.f19119c & (i8 + 1);
                while (true) {
                    i7 = iArr[i11];
                    if (i7 != 0) {
                        bz bzVar2 = this.f19108g;
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                        int i12 = bzVar2.f19119c;
                        int i13 = iE & i12;
                        if (i8 > i11) {
                            if (i8 >= i13 && i13 > i11) {
                                break;
                            } else {
                                i11 = (i11 + 1) & i12;
                            }
                        } else if (i8 >= i13 || i13 > i11) {
                            break;
                        } else {
                            i11 = (i11 + 1) & i12;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i11 < i8) {
                    if (this.f19107f == null) {
                        this.f19107f = new de(2);
                    }
                    this.f19107f.c(iArr[i11]);
                }
                iArr[i8] = i7;
                Object[] objArr = this.f19108g.f19118b;
                objArr[i8] = objArr[i11];
                i8 = i11;
            }
            iArr[i8] = 0;
            this.f19108g.f19118b[i8] = null;
        }
        this.f19108g.f19124h--;
        this.f19104c = -1;
    }
}
