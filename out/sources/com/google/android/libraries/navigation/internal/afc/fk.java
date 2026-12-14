package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class fk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19843c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fz f19846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ fo f19847g;

    public fk(fo foVar) {
        this.f19847g = foVar;
        this.f19842b = foVar.f19860e;
        this.f19844d = foVar.f19863h;
        this.f19845e = foVar.f19859d;
    }

    public abstract void a(Object obj, int i7);

    public final int b() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19844d--;
        if (this.f19845e) {
            this.f19845e = false;
            int i8 = this.f19847g.f19860e;
            this.f19843c = i8;
            return i8;
        }
        Object[] objArr = this.f19847g.f19856a;
        do {
            i7 = this.f19842b - 1;
            this.f19842b = i7;
            if (i7 < 0) {
                this.f19843c = Integer.MIN_VALUE;
                Object obj = this.f19846f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                int i9 = this.f19847g.f19858c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj.equals(objArr[i10])) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19847g.f19858c;
                }
            }
        } while (objArr[i7] == null);
        this.f19843c = i7;
        return i7;
    }

    public final void c(Object obj) {
        int i7;
        if (this.f19845e) {
            this.f19845e = false;
            int i8 = this.f19847g.f19860e;
            this.f19843c = i8;
            a(obj, i8);
            this.f19844d--;
        }
        Object[] objArr = this.f19847g.f19856a;
        while (this.f19844d != 0) {
            int i9 = this.f19842b - 1;
            this.f19842b = i9;
            if (i9 < 0) {
                this.f19843c = Integer.MIN_VALUE;
                Object obj2 = this.f19846f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj2.hashCode());
                int i10 = this.f19847g.f19858c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2.equals(objArr[i7])) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19847g.f19858c;
                }
                a(obj, i7);
                this.f19844d--;
            } else if (objArr[i9] != null) {
                this.f19843c = i9;
                a(obj, i9);
                this.f19844d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19844d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f19843c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        fo foVar = this.f19847g;
        int i8 = foVar.f19860e;
        if (i7 == i8) {
            foVar.f19859d = false;
            foVar.f19856a[i8] = null;
            foVar.f19857b[i8] = null;
        } else {
            int i9 = this.f19842b;
            if (i9 < 0) {
                foVar.remove(this.f19846f.set((-i9) - 1, null));
                this.f19843c = -1;
                return;
            }
            Object[] objArr = foVar.f19856a;
            loop0: while (true) {
                int i10 = this.f19847g.f19858c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                        int i11 = this.f19847g.f19858c;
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
                    if (this.f19846f == null) {
                        this.f19846f = new fz((byte[]) null);
                    }
                    this.f19846f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                Object[] objArr2 = this.f19847g.f19857b;
                objArr2[i7] = objArr2[i10];
                i7 = i10;
            }
            objArr[i7] = null;
            this.f19847g.f19857b[i7] = null;
        }
        this.f19847g.f19863h--;
        this.f19843c = -1;
    }
}
