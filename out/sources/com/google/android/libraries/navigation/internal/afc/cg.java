package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class cg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cj f19695g;

    public cg(cj cjVar) {
        this.f19695g = cjVar;
        this.f19690b = 0;
        this.f19691c = cjVar.f19702e;
        this.f19692d = 0;
        this.f19693e = cjVar.f19701d;
        this.f19694f = false;
    }

    public abstract cg a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final cg e() {
        int i7;
        int i8 = this.f19691c;
        int i9 = this.f19690b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        cg cgVarA = a(i9, i10, this.f19693e);
        this.f19690b = i10;
        this.f19693e = false;
        this.f19694f = true;
        return cgVarA;
    }

    public final long estimateSize() {
        if (!this.f19694f) {
            return this.f19695g.f19705h - this.f19692d;
        }
        cj cjVar = this.f19695g;
        return Math.min(cjVar.f19705h - this.f19692d, ((long) ((((double) cjVar.q()) / ((double) this.f19695g.f19702e)) * ((double) (this.f19691c - this.f19690b)))) + (this.f19693e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19693e) {
            this.f19693e = false;
            this.f19692d++;
            c(obj, this.f19695g.f19702e);
        }
        Object[] objArr = this.f19695g.f19698a;
        while (true) {
            int i7 = this.f19690b;
            if (i7 >= this.f19691c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f19692d++;
            }
            this.f19690b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19693e) {
            this.f19693e = false;
            this.f19692d++;
            c(obj, this.f19695g.f19702e);
            return true;
        }
        Object[] objArr = this.f19695g.f19698a;
        while (true) {
            int i7 = this.f19690b;
            if (i7 >= this.f19691c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f19692d++;
                this.f19690b = i8;
                c(obj, i7);
                return true;
            }
            this.f19690b = i8;
        }
    }

    public cg(cj cjVar, int i7, int i8, boolean z6) {
        this.f19695g = cjVar;
        this.f19692d = 0;
        this.f19690b = i7;
        this.f19691c = i8;
        this.f19693e = z6;
        this.f19694f = true;
    }
}
