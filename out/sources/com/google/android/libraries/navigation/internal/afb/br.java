package com.google.android.libraries.navigation.internal.afb;

/* JADX INFO: loaded from: classes4.dex */
abstract class br {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bu f19336g;

    public br(bu buVar) {
        this.f19336g = buVar;
        this.f19331b = 0;
        this.f19332c = buVar.f19343e;
        this.f19333d = 0;
        this.f19334e = buVar.f19342d;
        this.f19335f = false;
    }

    public abstract br a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final br e() {
        int i7;
        int i8 = this.f19332c;
        int i9 = this.f19331b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        br brVarA = a(i9, i10, this.f19334e);
        this.f19331b = i10;
        this.f19334e = false;
        this.f19335f = true;
        return brVarA;
    }

    public final long estimateSize() {
        if (!this.f19335f) {
            return this.f19336g.f19346h - this.f19333d;
        }
        bu buVar = this.f19336g;
        return Math.min(buVar.f19346h - this.f19333d, ((long) ((((double) buVar.u()) / ((double) this.f19336g.f19343e)) * ((double) (this.f19332c - this.f19331b)))) + (this.f19334e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19334e) {
            this.f19334e = false;
            this.f19333d++;
            c(obj, this.f19336g.f19343e);
        }
        long[] jArr = this.f19336g.f19339a;
        while (true) {
            int i7 = this.f19331b;
            if (i7 >= this.f19332c) {
                return;
            }
            if (jArr[i7] != 0) {
                c(obj, i7);
                this.f19333d++;
            }
            this.f19331b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19334e) {
            this.f19334e = false;
            this.f19333d++;
            c(obj, this.f19336g.f19343e);
            return true;
        }
        long[] jArr = this.f19336g.f19339a;
        while (true) {
            int i7 = this.f19331b;
            if (i7 >= this.f19332c) {
                return false;
            }
            int i8 = i7 + 1;
            if (jArr[i7] != 0) {
                this.f19333d++;
                this.f19331b = i8;
                c(obj, i7);
                return true;
            }
            this.f19331b = i8;
        }
    }

    public br(bu buVar, int i7, int i8, boolean z6) {
        this.f19336g = buVar;
        this.f19333d = 0;
        this.f19331b = i7;
        this.f19332c = i8;
        this.f19334e = z6;
        this.f19335f = true;
    }
}
