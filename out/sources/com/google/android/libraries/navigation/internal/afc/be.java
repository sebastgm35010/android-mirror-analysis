package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class be {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19641c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    fz f19644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bi f19645g;

    public be(bi biVar) {
        this.f19645g = biVar;
        this.f19640b = biVar.f19658e;
        this.f19642d = biVar.f19661h;
        this.f19643e = biVar.f19657d;
    }

    public abstract void aR(Object obj, int i7);

    public final int d() {
        int i7;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19642d--;
        if (this.f19643e) {
            this.f19643e = false;
            int i8 = this.f19645g.f19658e;
            this.f19641c = i8;
            return i8;
        }
        Object[] objArr = this.f19645g.f19654a;
        do {
            i7 = this.f19640b - 1;
            this.f19640b = i7;
            if (i7 < 0) {
                this.f19641c = Integer.MIN_VALUE;
                Object obj = this.f19644f.get((-i7) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                int i9 = this.f19645g.f19656c;
                while (true) {
                    int i10 = iE & i9;
                    if (obj.equals(objArr[i10])) {
                        return i10;
                    }
                    iE = i10 + 1;
                    i9 = this.f19645g.f19656c;
                }
            }
        } while (objArr[i7] == null);
        this.f19641c = i7;
        return i7;
    }

    public final void forEachRemaining(Object obj) {
        int i7;
        if (this.f19643e) {
            this.f19643e = false;
            int i8 = this.f19645g.f19658e;
            this.f19641c = i8;
            aR(obj, i8);
            this.f19642d--;
        }
        Object[] objArr = this.f19645g.f19654a;
        while (this.f19642d != 0) {
            int i9 = this.f19640b - 1;
            this.f19640b = i9;
            if (i9 < 0) {
                this.f19641c = Integer.MIN_VALUE;
                Object obj2 = this.f19644f.get((-i9) - 1);
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj2.hashCode());
                int i10 = this.f19645g.f19656c;
                while (true) {
                    i7 = iE & i10;
                    if (obj2.equals(objArr[i7])) {
                        break;
                    }
                    iE = i7 + 1;
                    i10 = this.f19645g.f19656c;
                }
                aR(obj, i7);
                this.f19642d--;
            } else if (objArr[i9] != null) {
                this.f19641c = i9;
                aR(obj, i9);
                this.f19642d--;
            }
        }
    }

    public final boolean hasNext() {
        return this.f19642d != 0;
    }

    public void remove() {
        Object obj;
        int i7 = this.f19641c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        bi biVar = this.f19645g;
        int i8 = biVar.f19658e;
        if (i7 == i8) {
            biVar.f19657d = false;
            biVar.f19654a[i8] = null;
        } else {
            int i9 = this.f19640b;
            if (i9 < 0) {
                biVar.b(this.f19644f.set((-i9) - 1, null));
                this.f19641c = -1;
                return;
            }
            Object[] objArr = biVar.f19654a;
            loop0: while (true) {
                int i10 = this.f19645g.f19656c & (i7 + 1);
                while (true) {
                    obj = objArr[i10];
                    if (obj != null) {
                        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                        int i11 = this.f19645g.f19656c;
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
                    if (this.f19644f == null) {
                        this.f19644f = new fz((byte[]) null);
                    }
                    this.f19644f.add(objArr[i10]);
                }
                objArr[i7] = obj;
                float[] fArr = this.f19645g.f19655b;
                fArr[i7] = fArr[i10];
                i7 = i10;
            }
            objArr[i7] = null;
        }
        this.f19645g.f19661h--;
        this.f19641c = -1;
    }
}
