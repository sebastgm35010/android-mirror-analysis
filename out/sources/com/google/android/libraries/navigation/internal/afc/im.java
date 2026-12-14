package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class im {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19972c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    kt f19975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ iq f19976g;

    public im(iq iqVar) {
        this.f19976g = iqVar;
        this.f19971b = iqVar.f19989e;
        this.f19973d = iqVar.f19992h;
        this.f19974e = iqVar.f19988d;
    }

    public abstract void a(Object obj, int i7);

    public final int c() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19973d--;
        if (this.f19974e) {
            this.f19974e = false;
            int i8 = this.f19976g.f19989e;
            this.f19972c = i8;
            return i8;
        }
        Object[] objArr = this.f19976g.f19985a;
        do {
            i7 = this.f19971b - 1;
            this.f19971b = i7;
            if (i7 < 0) {
                this.f19972c = Integer.MIN_VALUE;
                Object obj = this.f19975f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                int i9 = this.f19976g.f19987c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj == objArr[i10]) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19976g.f19987c;
                }
            }
        } while (objArr[i7] == null);
        this.f19972c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19974e) {
            this.f19974e = false;
            int i8 = this.f19976g.f19989e;
            this.f19972c = i8;
            a(obj, i8);
            this.f19973d--;
        }
        Object[] objArr = this.f19976g.f19985a;
        while (this.f19973d != 0) {
            int i9 = this.f19971b - 1;
            this.f19971b = i9;
            if (i9 < 0) {
                this.f19972c = Integer.MIN_VALUE;
                Object obj2 = this.f19975f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj2));
                int i10 = this.f19976g.f19987c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2 == objArr[i7]) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19976g.f19987c;
                }
                a(obj, i7);
                this.f19973d--;
            } else if (objArr[i9] != null) {
                this.f19972c = i9;
                a(obj, i9);
                this.f19973d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19973d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f19972c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        iq iqVar = this.f19976g;
        int i8 = iqVar.f19989e;
        if (i7 == i8) {
            iqVar.f19988d = false;
            iqVar.f19985a[i8] = null;
        } else {
            int i9 = this.f19971b;
            if (i9 < 0) {
                iqVar.b(this.f19975f.set((-i9) - 1, null));
                this.f19972c = -1;
                return;
            }
            Object[] objArr = iqVar.f19985a;
            loop0: while (true) {
                int i10 = this.f19976g.f19987c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(System.identityHashCode(obj));
                        int i11 = this.f19976g.f19987c;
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
                    if (this.f19975f == null) {
                        this.f19975f = new kt((byte[]) null);
                    }
                    this.f19975f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                int[] iArr = this.f19976g.f19986b;
                iArr[i7] = iArr[i10];
                i7 = i10;
            }
            objArr[i7] = null;
        }
        this.f19976g.f19992h--;
        this.f19972c = -1;
    }
}
