package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
abstract class cs {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cv f19381g;

    public cs(cv cvVar) {
        this.f19381g = cvVar;
        this.f19376b = 0;
        this.f19377c = cvVar.f19388f;
        this.f19378d = 0;
        this.f19379e = cvVar.f19387e;
        this.f19380f = false;
    }

    public abstract cs a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final cs e() {
        int i7;
        int i8 = this.f19377c;
        int i9 = this.f19376b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        cs csVarA = a(i9, i10, this.f19379e);
        this.f19376b = i10;
        this.f19379e = false;
        this.f19380f = true;
        return csVarA;
    }

    public final long estimateSize() {
        if (!this.f19380f) {
            return this.f19381g.f19391i - this.f19378d;
        }
        cv cvVar = this.f19381g;
        return Math.min(cvVar.f19391i - this.f19378d, ((long) ((((double) cvVar.v()) / ((double) this.f19381g.f19388f)) * ((double) (this.f19377c - this.f19376b)))) + (this.f19379e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19379e) {
            this.f19379e = false;
            this.f19378d++;
            c(obj, this.f19381g.f19388f);
        }
        long[] jArr = this.f19381g.f19384b;
        while (true) {
            int i7 = this.f19376b;
            if (i7 >= this.f19377c) {
                return;
            }
            if (jArr[i7] != 0) {
                c(obj, i7);
                this.f19378d++;
            }
            this.f19376b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19379e) {
            this.f19379e = false;
            this.f19378d++;
            c(obj, this.f19381g.f19388f);
            return true;
        }
        long[] jArr = this.f19381g.f19384b;
        while (true) {
            int i7 = this.f19376b;
            if (i7 >= this.f19377c) {
                return false;
            }
            int i8 = i7 + 1;
            if (jArr[i7] != 0) {
                this.f19378d++;
                this.f19376b = i8;
                c(obj, i7);
                return true;
            }
            this.f19376b = i8;
        }
    }

    public cs(cv cvVar, int i7, int i8, boolean z6) {
        this.f19381g = cvVar;
        this.f19378d = 0;
        this.f19376b = i7;
        this.f19377c = i8;
        this.f19379e = z6;
        this.f19380f = true;
    }
}
