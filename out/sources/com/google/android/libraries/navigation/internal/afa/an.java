package com.google.android.libraries.navigation.internal.afa;

/* JADX INFO: loaded from: classes4.dex */
abstract class an {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ aq f19044g;

    public an(aq aqVar) {
        this.f19044g = aqVar;
        this.f19039b = 0;
        this.f19040c = aqVar.f19051e;
        this.f19041d = 0;
        this.f19042e = aqVar.f19050d;
        this.f19043f = false;
    }

    public abstract an a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final an e() {
        int i7;
        int i8 = this.f19040c;
        int i9 = this.f19039b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        an anVarA = a(i9, i10, this.f19042e);
        this.f19039b = i10;
        this.f19042e = false;
        this.f19043f = true;
        return anVarA;
    }

    public final long estimateSize() {
        if (!this.f19043f) {
            return this.f19044g.f19054h - this.f19041d;
        }
        aq aqVar = this.f19044g;
        return Math.min(aqVar.f19054h - this.f19041d, ((long) ((((double) aqVar.u()) / ((double) this.f19044g.f19051e)) * ((double) (this.f19040c - this.f19039b)))) + (this.f19042e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19042e) {
            this.f19042e = false;
            this.f19041d++;
            c(obj, this.f19044g.f19051e);
        }
        int[] iArr = this.f19044g.f19047a;
        while (true) {
            int i7 = this.f19039b;
            if (i7 >= this.f19040c) {
                return;
            }
            if (iArr[i7] != 0) {
                c(obj, i7);
                this.f19041d++;
            }
            this.f19039b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19042e) {
            this.f19042e = false;
            this.f19041d++;
            c(obj, this.f19044g.f19051e);
            return true;
        }
        int[] iArr = this.f19044g.f19047a;
        while (true) {
            int i7 = this.f19039b;
            if (i7 >= this.f19040c) {
                return false;
            }
            int i8 = i7 + 1;
            if (iArr[i7] != 0) {
                this.f19041d++;
                this.f19039b = i8;
                c(obj, i7);
                return true;
            }
            this.f19039b = i8;
        }
    }

    public an(aq aqVar, int i7, int i8, boolean z6) {
        this.f19044g = aqVar;
        this.f19041d = 0;
        this.f19039b = i7;
        this.f19040c = i8;
        this.f19042e = z6;
        this.f19043f = true;
    }
}
