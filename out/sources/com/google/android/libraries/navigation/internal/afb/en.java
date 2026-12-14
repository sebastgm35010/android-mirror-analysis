package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
abstract class en {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ eq f19474g;

    public en(eq eqVar) {
        this.f19474g = eqVar;
        this.f19469b = 0;
        this.f19470c = eqVar.f19481e;
        this.f19471d = 0;
        this.f19472e = eqVar.f19480d;
        this.f19473f = false;
    }

    public abstract en a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final en e() {
        int i7;
        int i8 = this.f19470c;
        int i9 = this.f19469b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        en enVarA = a(i9, i10, this.f19472e);
        this.f19469b = i10;
        this.f19472e = false;
        this.f19473f = true;
        return enVarA;
    }

    public final long estimateSize() {
        if (!this.f19473f) {
            return this.f19474g.f19484h - this.f19471d;
        }
        eq eqVar = this.f19474g;
        return Math.min(eqVar.f19484h - this.f19471d, ((long) ((((double) eqVar.h()) / ((double) this.f19474g.f19481e)) * ((double) (this.f19470c - this.f19469b)))) + (this.f19472e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19472e) {
            this.f19472e = false;
            this.f19471d++;
            c(obj, this.f19474g.f19481e);
        }
        long[] jArr = this.f19474g.f19477a;
        while (true) {
            int i7 = this.f19469b;
            if (i7 >= this.f19470c) {
                return;
            }
            if (jArr[i7] != 0) {
                c(obj, i7);
                this.f19471d++;
            }
            this.f19469b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19472e) {
            this.f19472e = false;
            this.f19471d++;
            c(obj, this.f19474g.f19481e);
            return true;
        }
        long[] jArr = this.f19474g.f19477a;
        while (true) {
            int i7 = this.f19469b;
            if (i7 >= this.f19470c) {
                return false;
            }
            int i8 = i7 + 1;
            if (jArr[i7] != 0) {
                this.f19471d++;
                this.f19469b = i8;
                c(obj, i7);
                return true;
            }
            this.f19469b = i8;
        }
    }

    public en(eq eqVar, int i7, int i8, boolean z6) {
        this.f19474g = eqVar;
        this.f19471d = 0;
        this.f19469b = i7;
        this.f19470c = i8;
        this.f19472e = z6;
        this.f19473f = true;
    }
}
