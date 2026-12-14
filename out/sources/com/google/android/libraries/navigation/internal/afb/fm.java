package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
abstract class fm {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ fp f19515g;

    public fm(fp fpVar) {
        this.f19515g = fpVar;
        this.f19510b = 0;
        this.f19511c = fpVar.f19522e;
        this.f19512d = 0;
        this.f19513e = fpVar.f19521d;
        this.f19514f = false;
    }

    public abstract fm a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final fm e() {
        int i7;
        int i8 = this.f19511c;
        int i9 = this.f19510b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        fm fmVarA = a(i9, i10, this.f19513e);
        this.f19510b = i10;
        this.f19513e = false;
        this.f19514f = true;
        return fmVarA;
    }

    public final long estimateSize() {
        if (!this.f19514f) {
            return this.f19515g.f19525h - this.f19512d;
        }
        fp fpVar = this.f19515g;
        return Math.min(fpVar.f19525h - this.f19512d, ((long) ((((double) fpVar.j()) / ((double) this.f19515g.f19522e)) * ((double) (this.f19511c - this.f19510b)))) + (this.f19513e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19513e) {
            this.f19513e = false;
            this.f19512d++;
            c(obj, this.f19515g.f19522e);
        }
        long[] jArr = this.f19515g.f19518a;
        while (true) {
            int i7 = this.f19510b;
            if (i7 >= this.f19511c) {
                return;
            }
            if (jArr[i7] != 0) {
                c(obj, i7);
                this.f19512d++;
            }
            this.f19510b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19513e) {
            this.f19513e = false;
            this.f19512d++;
            c(obj, this.f19515g.f19522e);
            return true;
        }
        long[] jArr = this.f19515g.f19518a;
        while (true) {
            int i7 = this.f19510b;
            if (i7 >= this.f19511c) {
                return false;
            }
            int i8 = i7 + 1;
            if (jArr[i7] != 0) {
                this.f19512d++;
                this.f19510b = i8;
                c(obj, i7);
                return true;
            }
            this.f19510b = i8;
        }
    }

    public fm(fp fpVar, int i7, int i8, boolean z6) {
        this.f19515g = fpVar;
        this.f19512d = 0;
        this.f19510b = i7;
        this.f19511c = i8;
        this.f19513e = z6;
        this.f19514f = true;
    }
}
