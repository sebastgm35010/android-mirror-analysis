package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class kg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20054c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f20056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    kt f20057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ kk f20058g;

    public kg(kk kkVar) {
        this.f20058g = kkVar;
        this.f20053b = kkVar.f20071e;
        this.f20055d = kkVar.f20074h;
        this.f20056e = kkVar.f20070d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f20055d--;
        if (this.f20056e) {
            this.f20056e = false;
            int i8 = this.f20058g.f20071e;
            this.f20054c = i8;
            return i8;
        }
        Object[] objArr = this.f20058g.f20067a;
        do {
            i7 = this.f20053b - 1;
            this.f20053b = i7;
            if (i7 < 0) {
                this.f20054c = Integer.MIN_VALUE;
                Object obj = this.f20057f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                int i9 = this.f20058g.f20069c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj == objArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f20058g.f20069c;
                }
            }
        } while (objArr[i7] == null);
        this.f20054c = i7;
        return i7;
    }

    public final void c(Object obj) {
        int i7;
        if (this.f20056e) {
            this.f20056e = false;
            int i8 = this.f20058g.f20071e;
            this.f20054c = i8;
            a(obj, i8);
            this.f20055d--;
        }
        Object[] objArr = this.f20058g.f20067a;
        while (this.f20055d != 0) {
            int i9 = this.f20053b - 1;
            this.f20053b = i9;
            if (i9 < 0) {
                this.f20054c = Integer.MIN_VALUE;
                Object obj2 = this.f20057f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj2));
                int i10 = this.f20058g.f20069c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2 == objArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f20058g.f20069c;
                }
                a(obj, i7);
                this.f20055d--;
            } else if (objArr[i9] != null) {
                this.f20054c = i9;
                a(obj, i9);
                this.f20055d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f20055d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f20054c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        kk kkVar = this.f20058g;
        int i8 = kkVar.f20071e;
        if (i7 == i8) {
            kkVar.f20070d = false;
            kkVar.f20067a[i8] = null;
            kkVar.f20068b[i8] = null;
        } else {
            int i9 = this.f20053b;
            if (i9 < 0) {
                kkVar.remove(this.f20057f.set((-i9) - 1, null));
                this.f20054c = -1;
                return;
            }
            Object[] objArr = kkVar.f20067a;
            loop0: while (true) {
                int i10 = this.f20058g.f20069c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                        int i11 = this.f20058g.f20069c;
                        int i12 = iE & i11;
                        if (i7 > i10) {
                            if (i7 >= i12 && i12 > i10) {
                                break;
                            } else {
                                i10 = (i10 + 1) & i11;
                            }
                        } else if (i7 >= i12 || i12 > i10) {
                            break;
                        } else {
                            i10 = (i10 + 1) & i11;
                        }
                    } else {
                        break loop0;
                    }
                }
                if (i10 < i7) {
                    if (this.f20057f == null) {
                        this.f20057f = new kt((byte[]) null);
                    }
                    this.f20057f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                Object[] objArr2 = this.f20058g.f20068b;
                objArr2[i7] = objArr2[i10];
                i7 = i10;
            }
            objArr[i7] = null;
            this.f20058g.f20068b[i7] = null;
        }
        this.f20058g.f20074h--;
        this.f20054c = -1;
    }
}
