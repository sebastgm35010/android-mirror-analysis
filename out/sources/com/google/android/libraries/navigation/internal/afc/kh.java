package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class kh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f20060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f20062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f20063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ kk f20064g;

    public kh(kk kkVar) {
        this.f20064g = kkVar;
        this.f20059b = 0;
        this.f20060c = kkVar.f20071e;
        this.f20061d = 0;
        this.f20062e = kkVar.f20070d;
        this.f20063f = false;
    }

    public abstract kh a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final kh d() {
        int i7;
        int i8 = this.f20060c;
        int i9 = this.f20059b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        kh khVarA = a(i9, i10, this.f20062e);
        this.f20059b = i10;
        this.f20062e = false;
        this.f20063f = true;
        return khVarA;
    }

    public final void e(Object obj) {
        if (this.f20062e) {
            this.f20062e = false;
            this.f20061d++;
            c(obj, this.f20064g.f20071e);
        }
        Object[] objArr = this.f20064g.f20067a;
        while (true) {
            int i7 = this.f20059b;
            if (i7 >= this.f20060c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f20061d++;
            }
            this.f20059b++;
        }
    }

    public final long estimateSize() {
        if (!this.f20063f) {
            return this.f20064g.f20074h - this.f20061d;
        }
        kk kkVar = this.f20064g;
        return Math.min(kkVar.f20074h - this.f20061d, ((long) ((((double) kkVar.e()) / ((double) this.f20064g.f20071e)) * ((double) (this.f20060c - this.f20059b)))) + (this.f20062e ? 1L : 0L));
    }

    public final boolean f(Object obj) {
        if (this.f20062e) {
            this.f20062e = false;
            this.f20061d++;
            c(obj, this.f20064g.f20071e);
            return true;
        }
        Object[] objArr = this.f20064g.f20067a;
        while (true) {
            int i7 = this.f20059b;
            if (i7 >= this.f20060c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f20061d++;
                this.f20059b = i8;
                c(obj, i7);
                return true;
            }
            this.f20059b = i8;
        }
    }

    public kh(kk kkVar, int i7, int i8, boolean z6) {
        this.f20064g = kkVar;
        this.f20061d = 0;
        this.f20059b = i7;
        this.f20060c = i8;
        this.f20062e = z6;
        this.f20063f = true;
    }
}
