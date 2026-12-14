package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class bc {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19070d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ be f19073g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19069c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f19071e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f19072f = 0;

    protected bc(be beVar) {
        this.f19073g = beVar;
        this.f19070d = beVar.f19079e;
    }

    private final void a() {
        int i7;
        if (this.f19072f >= 0) {
            return;
        }
        if (this.f19069c == -1) {
            i7 = 0;
        } else {
            if (this.f19070d != -1) {
                int i8 = this.f19073g.f19079e;
                this.f19072f = 1;
                while (i8 != this.f19069c) {
                    i8 = (int) this.f19073g.f19081g[i8];
                    this.f19072f++;
                }
                return;
            }
            i7 = this.f19073g.f19085k;
        }
        this.f19072f = i7;
    }

    public static final void i() {
        throw new UnsupportedOperationException();
    }

    public static final void j() {
        throw new UnsupportedOperationException();
    }

    public abstract void aM(Object obj, int i7);

    public final void forEachRemaining(Object obj) {
        while (hasNext()) {
            int i7 = this.f19070d;
            this.f19071e = i7;
            this.f19070d = (int) this.f19073g.f19081g[i7];
            this.f19069c = i7;
            int i8 = this.f19072f;
            if (i8 >= 0) {
                this.f19072f = i8 + 1;
            }
            aM(obj, i7);
        }
    }

    public final int g() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19070d;
        this.f19071e = i7;
        this.f19070d = (int) this.f19073g.f19081g[i7];
        this.f19069c = i7;
        int i8 = this.f19072f;
        if (i8 >= 0) {
            this.f19072f = i8 + 1;
        }
        return i7;
    }

    public final int h() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19069c;
        this.f19071e = i7;
        this.f19069c = (int) (this.f19073g.f19081g[i7] >>> 32);
        this.f19070d = i7;
        int i8 = this.f19072f;
        if (i8 >= 0) {
            this.f19072f = i8 - 1;
        }
        return i7;
    }

    public final boolean hasNext() {
        return this.f19070d != -1;
    }

    public final boolean hasPrevious() {
        return this.f19069c != -1;
    }

    public final int nextIndex() {
        a();
        return this.f19072f;
    }

    public final int previousIndex() {
        a();
        return this.f19072f - 1;
    }

    public void remove() {
        int i7;
        be beVar;
        a();
        int i8 = this.f19071e;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        int i9 = this.f19069c;
        if (i8 == i9) {
            this.f19072f--;
            i9 = (int) (this.f19073g.f19081g[i8] >>> 32);
            this.f19069c = i9;
        } else {
            this.f19070d = (int) this.f19073g.f19081g[i8];
        }
        be beVar2 = this.f19073g;
        beVar2.f19085k--;
        if (i9 == -1) {
            beVar2.f19079e = this.f19070d;
        } else {
            long[] jArr = beVar2.f19081g;
            long j7 = jArr[i9];
            jArr[i9] = j7 ^ (((((long) this.f19070d) & 4294967295L) ^ j7) & 4294967295L);
        }
        int i10 = this.f19070d;
        if (i10 == -1) {
            beVar2.f19080f = i9;
        } else {
            long[] jArr2 = beVar2.f19081g;
            long j8 = jArr2[i10];
            jArr2[i10] = ((((4294967295L & ((long) i9)) << 32) ^ j8) & (-4294967296L)) ^ j8;
        }
        this.f19071e = -1;
        int i11 = beVar2.f19082h;
        if (i8 == i11) {
            beVar2.f19078d = false;
            beVar2.f19076b[i11] = null;
            return;
        }
        int[] iArr = beVar2.f19075a;
        while (true) {
            int i12 = this.f19073g.f19077c & (i8 + 1);
            while (true) {
                i7 = iArr[i12];
                if (i7 != 0) {
                    beVar = this.f19073g;
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(i7);
                    int i13 = beVar.f19077c;
                    int i14 = iE & i13;
                    if (i8 > i12) {
                        if (i8 >= i14 && i14 > i12) {
                            break;
                        } else {
                            i12 = (i12 + 1) & i13;
                        }
                    } else if (i8 >= i14 || i14 > i12) {
                        break;
                    } else {
                        i12 = (i12 + 1) & i13;
                    }
                } else {
                    iArr[i8] = 0;
                    this.f19073g.f19076b[i8] = null;
                    return;
                }
            }
            iArr[i8] = i7;
            Object[] objArr = beVar.f19076b;
            objArr[i8] = objArr[i12];
            if (this.f19070d == i12) {
                this.f19070d = i8;
            }
            if (this.f19069c == i12) {
                this.f19069c = i8;
            }
            beVar.y(i12, i8);
            i8 = i12;
        }
    }
}
