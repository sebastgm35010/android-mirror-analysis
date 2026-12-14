package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class cf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19685c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fz f19688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cj f19689g;

    public cf(cj cjVar) {
        this.f19689g = cjVar;
        this.f19684b = cjVar.f19702e;
        this.f19686d = cjVar.f19705h;
        this.f19687e = cjVar.f19701d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19686d--;
        if (this.f19687e) {
            this.f19687e = false;
            int i8 = this.f19689g.f19702e;
            this.f19685c = i8;
            return i8;
        }
        Object[] objArr = this.f19689g.f19698a;
        do {
            i7 = this.f19684b - 1;
            this.f19684b = i7;
            if (i7 < 0) {
                this.f19685c = Integer.MIN_VALUE;
                Object obj = this.f19688f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                int i9 = this.f19689g.f19700c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj.equals(objArr[i10])) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19689g.f19700c;
                }
            }
        } while (objArr[i7] == null);
        this.f19685c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19687e) {
            this.f19687e = false;
            int i8 = this.f19689g.f19702e;
            this.f19685c = i8;
            a(obj, i8);
            this.f19686d--;
        }
        Object[] objArr = this.f19689g.f19698a;
        while (this.f19686d != 0) {
            int i9 = this.f19684b - 1;
            this.f19684b = i9;
            if (i9 < 0) {
                this.f19685c = Integer.MIN_VALUE;
                Object obj2 = this.f19688f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj2.hashCode());
                int i10 = this.f19689g.f19700c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2.equals(objArr[i7])) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19689g.f19700c;
                }
                a(obj, i7);
                this.f19686d--;
            } else if (objArr[i9] != null) {
                this.f19685c = i9;
                a(obj, i9);
                this.f19686d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19686d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f19685c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        cj cjVar = this.f19689g;
        int i8 = cjVar.f19702e;
        if (i7 == i8) {
            cjVar.f19701d = false;
            cjVar.f19698a[i8] = null;
        } else {
            int i9 = this.f19684b;
            if (i9 < 0) {
                cjVar.b(this.f19688f.set((-i9) - 1, null));
                this.f19685c = -1;
                return;
            }
            Object[] objArr = cjVar.f19698a;
            loop0: while (true) {
                int i10 = this.f19689g.f19700c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                        int i11 = this.f19689g.f19700c;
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
                    if (this.f19688f == null) {
                        this.f19688f = new fz((byte[]) null);
                    }
                    this.f19688f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                int[] iArr = this.f19689g.f19699b;
                iArr[i7] = iArr[i10];
                i7 = i10;
            }
            objArr[i7] = null;
        }
        this.f19689g.f19705h--;
        this.f19685c = -1;
    }
}
