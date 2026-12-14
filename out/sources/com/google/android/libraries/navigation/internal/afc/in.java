package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class in {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ iq f19982g;

    public in(iq iqVar) {
        this.f19982g = iqVar;
        this.f19977b = 0;
        this.f19978c = iqVar.f19989e;
        this.f19979d = 0;
        this.f19980e = iqVar.f19988d;
        this.f19981f = false;
    }

    public abstract in a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final in e() {
        int i7;
        int i8 = this.f19978c;
        int i9 = this.f19977b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        in inVarA = a(i9, i10, this.f19980e);
        this.f19977b = i10;
        this.f19980e = false;
        this.f19981f = true;
        return inVarA;
    }

    public final long estimateSize() {
        if (!this.f19981f) {
            return this.f19982g.f19992h - this.f19979d;
        }
        iq iqVar = this.f19982g;
        return Math.min(iqVar.f19992h - this.f19979d, ((long) ((((double) iqVar.q()) / ((double) this.f19982g.f19989e)) * ((double) (this.f19978c - this.f19977b)))) + (this.f19980e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19980e) {
            this.f19980e = false;
            this.f19979d++;
            c(obj, this.f19982g.f19989e);
        }
        Object[] objArr = this.f19982g.f19985a;
        while (true) {
            int i7 = this.f19977b;
            if (i7 >= this.f19978c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f19979d++;
            }
            this.f19977b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19980e) {
            this.f19980e = false;
            this.f19979d++;
            c(obj, this.f19982g.f19989e);
            return true;
        }
        Object[] objArr = this.f19982g.f19985a;
        while (true) {
            int i7 = this.f19977b;
            if (i7 >= this.f19978c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f19979d++;
                this.f19977b = i8;
                c(obj, i7);
                return true;
            }
            this.f19977b = i8;
        }
    }

    public in(iq iqVar, int i7, int i8, boolean z6) {
        this.f19982g = iqVar;
        this.f19979d = 0;
        this.f19977b = i7;
        this.f19978c = i8;
        this.f19980e = z6;
        this.f19981f = true;
    }
}
