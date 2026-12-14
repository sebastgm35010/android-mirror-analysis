package com.google.android.libraries.navigation.internal.afa;

/* JADX INFO: loaded from: classes4.dex */
abstract class bw {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bz f19114g;

    public bw(bz bzVar) {
        this.f19114g = bzVar;
        this.f19109b = 0;
        this.f19110c = bzVar.f19121e;
        this.f19111d = 0;
        this.f19112e = bzVar.f19120d;
        this.f19113f = false;
    }

    public abstract bw a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final bw e() {
        int i7;
        int i8 = this.f19110c;
        int i9 = this.f19109b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        bw bwVarA = a(i9, i10, this.f19112e);
        this.f19109b = i10;
        this.f19112e = false;
        this.f19113f = true;
        return bwVarA;
    }

    public final long estimateSize() {
        if (!this.f19113f) {
            return this.f19114g.f19124h - this.f19111d;
        }
        bz bzVar = this.f19114g;
        return Math.min(bzVar.f19124h - this.f19111d, ((long) ((((double) bzVar.h()) / ((double) this.f19114g.f19121e)) * ((double) (this.f19110c - this.f19109b)))) + (this.f19112e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19112e) {
            this.f19112e = false;
            this.f19111d++;
            c(obj, this.f19114g.f19121e);
        }
        int[] iArr = this.f19114g.f19117a;
        while (true) {
            int i7 = this.f19109b;
            if (i7 >= this.f19110c) {
                return;
            }
            if (iArr[i7] != 0) {
                c(obj, i7);
                this.f19111d++;
            }
            this.f19109b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19112e) {
            this.f19112e = false;
            this.f19111d++;
            c(obj, this.f19114g.f19121e);
            return true;
        }
        int[] iArr = this.f19114g.f19117a;
        while (true) {
            int i7 = this.f19109b;
            if (i7 >= this.f19110c) {
                return false;
            }
            int i8 = i7 + 1;
            if (iArr[i7] != 0) {
                this.f19111d++;
                this.f19109b = i8;
                c(obj, i7);
                return true;
            }
            this.f19109b = i8;
        }
    }

    public bw(bz bzVar, int i7, int i8, boolean z6) {
        this.f19114g = bzVar;
        this.f19111d = 0;
        this.f19109b = i7;
        this.f19110c = i8;
        this.f19112e = z6;
        this.f19113f = true;
    }
}
