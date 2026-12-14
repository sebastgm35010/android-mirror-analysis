package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class cu {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19144c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    de f19147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cy f19148g;

    public cu(cy cyVar) {
        this.f19148g = cyVar;
        this.f19143b = cyVar.f19161e;
        this.f19145d = cyVar.f19164h;
        this.f19146e = cyVar.f19160d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19145d--;
        if (this.f19146e) {
            this.f19146e = false;
            int i8 = this.f19148g.f19161e;
            this.f19144c = i8;
            return i8;
        }
        int[] iArr = this.f19148g.f19157a;
        do {
            i7 = this.f19143b - 1;
            this.f19143b = i7;
            if (i7 < 0) {
                this.f19144c = Integer.MIN_VALUE;
                int iN = this.f19147f.n((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i9 = this.f19148g.f19159c;
                while (true) {
                    int i10 = iE & i9;
                    if (iN == iArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19148g.f19159c;
                }
            }
        } while (iArr[i7] == 0);
        this.f19144c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19146e) {
            this.f19146e = false;
            int i8 = this.f19148g.f19161e;
            this.f19144c = i8;
            a(obj, i8);
            this.f19145d--;
        }
        int[] iArr = this.f19148g.f19157a;
        while (this.f19145d != 0) {
            int i9 = this.f19143b - 1;
            this.f19143b = i9;
            if (i9 < 0) {
                this.f19144c = Integer.MIN_VALUE;
                int iN = this.f19147f.n((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(iN);
                int i10 = this.f19148g.f19159c;
                while (true) {
                    i7 = iE & i10;
                    if (iN == iArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19148g.f19159c;
                }
                a(obj, i7);
                this.f19145d--;
            } else if (iArr[i9] != 0) {
                this.f19144c = i9;
                a(obj, i9);
                this.f19145d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19145d != 0;
    }

    public void remove() {
        int i7;
        int i8 = this.f19144c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        cy cyVar = this.f19148g;
        int i9 = cyVar.f19161e;
        if (i8 == i9) {
            cyVar.f19160d = false;
            cyVar.f19158b[i9] = null;
        } else {
            int i10 = this.f19143b;
            if (i10 < 0) {
                cyVar.b(this.f19147f.n((-i10) - 1));
                this.f19144c = -1;
                return;
            }
            int[] iArr = cyVar.f19157a;
            loop0: while (true) {
                int i11 = this.f19148g.f19159c & (i8 + 1);
                while (true) {
                    i7 = iArr[i11];
                    if (i7 != 0) {
                        cy cyVar2 = this.f19148g;
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                        int i12 = cyVar2.f19159c;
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
                    if (this.f19147f == null) {
                        this.f19147f = new de(2);
                    }
                    this.f19147f.c(iArr[i11]);
                }
                iArr[i8] = i7;
                Object[] objArr = this.f19148g.f19158b;
                objArr[i8] = objArr[i11];
                i8 = i11;
            }
            iArr[i8] = 0;
            this.f19148g.f19158b[i8] = null;
        }
        this.f19148g.f19164h--;
        this.f19144c = -1;
    }
}
