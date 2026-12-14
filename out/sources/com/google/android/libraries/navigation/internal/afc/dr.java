package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class dr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ du f19759g;

    public dr(du duVar) {
        this.f19759g = duVar;
        this.f19754b = 0;
        this.f19755c = duVar.f19766f;
        this.f19756d = 0;
        this.f19757e = duVar.f19765e;
        this.f19758f = false;
    }

    public abstract dr a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final dr e() {
        int i7;
        int i8 = this.f19755c;
        int i9 = this.f19754b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        dr drVarA = a(i9, i10, this.f19757e);
        this.f19754b = i10;
        this.f19757e = false;
        this.f19758f = true;
        return drVarA;
    }

    public final long estimateSize() {
        if (!this.f19758f) {
            return this.f19759g.f19769i - this.f19756d;
        }
        du duVar = this.f19759g;
        return Math.min(duVar.f19769i - this.f19756d, ((long) ((((double) duVar.p()) / ((double) this.f19759g.f19766f)) * ((double) (this.f19755c - this.f19754b)))) + (this.f19757e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19757e) {
            this.f19757e = false;
            this.f19756d++;
            c(obj, this.f19759g.f19766f);
        }
        Object[] objArr = this.f19759g.f19762b;
        while (true) {
            int i7 = this.f19754b;
            if (i7 >= this.f19755c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f19756d++;
            }
            this.f19754b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19757e) {
            this.f19757e = false;
            this.f19756d++;
            c(obj, this.f19759g.f19766f);
            return true;
        }
        Object[] objArr = this.f19759g.f19762b;
        while (true) {
            int i7 = this.f19754b;
            if (i7 >= this.f19755c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f19756d++;
                this.f19754b = i8;
                c(obj, i7);
                return true;
            }
            this.f19754b = i8;
        }
    }

    public dr(du duVar, int i7, int i8, boolean z6) {
        this.f19759g = duVar;
        this.f19756d = 0;
        this.f19754b = i7;
        this.f19755c = i8;
        this.f19757e = z6;
        this.f19758f = true;
    }
}
