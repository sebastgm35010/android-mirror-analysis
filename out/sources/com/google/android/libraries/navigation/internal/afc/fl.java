package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class fl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ fo f19853g;

    public fl(fo foVar) {
        this.f19853g = foVar;
        this.f19848b = 0;
        this.f19849c = foVar.f19860e;
        this.f19850d = 0;
        this.f19851e = foVar.f19859d;
        this.f19852f = false;
    }

    public abstract fl a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final fl d() {
        int i7;
        int i8 = this.f19849c;
        int i9 = this.f19848b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        fl flVarA = a(i9, i10, this.f19851e);
        this.f19848b = i10;
        this.f19851e = false;
        this.f19852f = true;
        return flVarA;
    }

    public final void e(Object obj) {
        if (this.f19851e) {
            this.f19851e = false;
            this.f19850d++;
            c(obj, this.f19853g.f19860e);
        }
        Object[] objArr = this.f19853g.f19856a;
        while (true) {
            int i7 = this.f19848b;
            if (i7 >= this.f19849c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f19850d++;
            }
            this.f19848b++;
        }
    }

    public final long estimateSize() {
        if (!this.f19852f) {
            return this.f19853g.f19863h - this.f19850d;
        }
        fo foVar = this.f19853g;
        return Math.min(foVar.f19863h - this.f19850d, ((long) ((((double) foVar.e()) / ((double) this.f19853g.f19860e)) * ((double) (this.f19849c - this.f19848b)))) + (this.f19851e ? 1L : 0L));
    }

    public final boolean f(Object obj) {
        if (this.f19851e) {
            this.f19851e = false;
            this.f19850d++;
            c(obj, this.f19853g.f19860e);
            return true;
        }
        Object[] objArr = this.f19853g.f19856a;
        while (true) {
            int i7 = this.f19848b;
            if (i7 >= this.f19849c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f19850d++;
                this.f19848b = i8;
                c(obj, i7);
                return true;
            }
            this.f19848b = i8;
        }
    }

    public fl(fo foVar, int i7, int i8, boolean z6) {
        this.f19853g = foVar;
        this.f19850d = 0;
        this.f19848b = i7;
        this.f19849c = i8;
        this.f19851e = z6;
        this.f19852f = true;
    }
}
