package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class bf {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ bi f19651g;

    public bf(bi biVar) {
        this.f19651g = biVar;
        this.f19646b = 0;
        this.f19647c = biVar.f19658e;
        this.f19648d = 0;
        this.f19649e = biVar.f19657d;
        this.f19650f = false;
    }

    public abstract bf aS(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final bf d() {
        int i7;
        int i8 = this.f19647c;
        int i9 = this.f19646b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        bf bfVarAS = aS(i9, i10, this.f19649e);
        this.f19646b = i10;
        this.f19649e = false;
        this.f19650f = true;
        return bfVarAS;
    }

    public final long estimateSize() {
        if (!this.f19650f) {
            return this.f19651g.f19661h - this.f19648d;
        }
        bi biVar = this.f19651g;
        return Math.min(biVar.f19661h - this.f19648d, ((long) ((((double) biVar.s()) / ((double) this.f19651g.f19658e)) * ((double) (this.f19647c - this.f19646b)))) + (this.f19649e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19649e) {
            this.f19649e = false;
            this.f19648d++;
            c(obj, this.f19651g.f19658e);
        }
        Object[] objArr = this.f19651g.f19654a;
        while (true) {
            int i7 = this.f19646b;
            if (i7 >= this.f19647c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f19648d++;
            }
            this.f19646b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19649e) {
            this.f19649e = false;
            this.f19648d++;
            c(obj, this.f19651g.f19658e);
            return true;
        }
        Object[] objArr = this.f19651g.f19654a;
        while (true) {
            int i7 = this.f19646b;
            if (i7 >= this.f19647c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f19648d++;
                this.f19646b = i8;
                c(obj, i7);
                return true;
            }
            this.f19646b = i8;
        }
    }

    public bf(bi biVar, int i7, int i8, boolean z6) {
        this.f19651g = biVar;
        this.f19648d = 0;
        this.f19646b = i7;
        this.f19647c = i8;
        this.f19649e = z6;
        this.f19650f = true;
    }
}
