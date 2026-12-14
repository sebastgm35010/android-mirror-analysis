package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class jj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20014c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f20016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    kt f20017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ jn f20018g;

    public jj(jn jnVar) {
        this.f20018g = jnVar;
        this.f20013b = jnVar.f20031e;
        this.f20015d = jnVar.f20034h;
        this.f20016e = jnVar.f20030d;
    }

    public abstract void a(Object obj, int i7);

    public final int c() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f20015d--;
        if (this.f20016e) {
            this.f20016e = false;
            int i8 = this.f20018g.f20031e;
            this.f20014c = i8;
            return i8;
        }
        Object[] objArr = this.f20018g.f20027a;
        do {
            i7 = this.f20013b - 1;
            this.f20013b = i7;
            if (i7 < 0) {
                this.f20014c = Integer.MIN_VALUE;
                Object obj = this.f20017f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                int i9 = this.f20018g.f20029c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj == objArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f20018g.f20029c;
                }
            }
        } while (objArr[i7] == null);
        this.f20014c = i7;
        return i7;
    }

    public final void d(Object obj) {
        int i7;
        if (this.f20016e) {
            this.f20016e = false;
            int i8 = this.f20018g.f20031e;
            this.f20014c = i8;
            a(obj, i8);
            this.f20015d--;
        }
        Object[] objArr = this.f20018g.f20027a;
        while (this.f20015d != 0) {
            int i9 = this.f20013b - 1;
            this.f20013b = i9;
            if (i9 < 0) {
                this.f20014c = Integer.MIN_VALUE;
                Object obj2 = this.f20017f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj2));
                int i10 = this.f20018g.f20029c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2 == objArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f20018g.f20029c;
                }
                a(obj, i7);
                this.f20015d--;
            } else if (objArr[i9] != null) {
                this.f20014c = i9;
                a(obj, i9);
                this.f20015d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f20015d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f20014c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        jn jnVar = this.f20018g;
        int i8 = jnVar.f20031e;
        if (i7 == i8) {
            jnVar.f20030d = false;
            jnVar.f20027a[i8] = null;
            jnVar.f20028b[i8] = null;
        } else {
            int i9 = this.f20013b;
            if (i9 < 0) {
                jnVar.remove(this.f20017f.set((-i9) - 1, null));
                this.f20014c = -1;
                return;
            }
            Object[] objArr = jnVar.f20027a;
            loop0: while (true) {
                int i10 = this.f20018g.f20029c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                        int i11 = this.f20018g.f20029c;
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
                    if (this.f20017f == null) {
                        this.f20017f = new kt((byte[]) null);
                    }
                    this.f20017f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                Object[] objArr2 = this.f20018g.f20028b;
                objArr2[i7] = objArr2[i10];
                i7 = i10;
            }
            objArr[i7] = null;
            this.f20018g.f20028b[i7] = null;
        }
        this.f20018g.f20034h--;
        this.f20014c = -1;
    }
}
