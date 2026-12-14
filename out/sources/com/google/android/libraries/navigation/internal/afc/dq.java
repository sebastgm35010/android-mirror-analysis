package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class dq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19749c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fz f19752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ du f19753g;

    public dq(du duVar) {
        this.f19753g = duVar;
        this.f19748b = duVar.f19766f;
        this.f19750d = duVar.f19769i;
        this.f19751e = duVar.f19765e;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19750d--;
        if (this.f19751e) {
            this.f19751e = false;
            int i8 = this.f19753g.f19766f;
            this.f19749c = i8;
            return i8;
        }
        Object[] objArr = this.f19753g.f19762b;
        do {
            i7 = this.f19748b - 1;
            this.f19748b = i7;
            if (i7 < 0) {
                this.f19749c = Integer.MIN_VALUE;
                Object obj = this.f19752f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                int i9 = this.f19753g.f19764d;
                while (true) {
                    int i10 = iE & i9;
                    if (obj.equals(objArr[i10])) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19753g.f19764d;
                }
            }
        } while (objArr[i7] == null);
        this.f19749c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19751e) {
            this.f19751e = false;
            int i8 = this.f19753g.f19766f;
            this.f19749c = i8;
            a(obj, i8);
            this.f19750d--;
        }
        Object[] objArr = this.f19753g.f19762b;
        while (this.f19750d != 0) {
            int i9 = this.f19748b - 1;
            this.f19748b = i9;
            if (i9 < 0) {
                this.f19749c = Integer.MIN_VALUE;
                Object obj2 = this.f19752f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj2.hashCode());
                int i10 = this.f19753g.f19764d;
                while (true) {
                    i7 = iE & i10;
                    if (obj2.equals(objArr[i7])) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19753g.f19764d;
                }
                a(obj, i7);
                this.f19750d--;
            } else if (objArr[i9] != null) {
                this.f19749c = i9;
                a(obj, i9);
                this.f19750d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19750d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f19749c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        du duVar = this.f19753g;
        int i8 = duVar.f19766f;
        if (i7 == i8) {
            duVar.f19765e = false;
            duVar.f19762b[i8] = null;
        } else {
            int i9 = this.f19748b;
            if (i9 < 0) {
                duVar.c(this.f19752f.set((-i9) - 1, null));
                this.f19749c = -1;
                return;
            }
            Object[] objArr = duVar.f19762b;
            loop0: while (true) {
                int i10 = this.f19753g.f19764d & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                        int i11 = this.f19753g.f19764d;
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
                    if (this.f19752f == null) {
                        this.f19752f = new fz((byte[]) null);
                    }
                    this.f19752f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                long[] jArr = this.f19753g.f19763c;
                jArr[i7] = jArr[i10];
                i7 = i10;
            }
            objArr[i7] = null;
        }
        this.f19753g.f19769i--;
        this.f19749c = -1;
    }
}
