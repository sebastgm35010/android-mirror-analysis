package com.google.android.libraries.navigation.internal.afc;

/* JADX INFO: loaded from: classes4.dex */
abstract class jk {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f20019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f20020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f20021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f20022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f20023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ jn f20024g;

    public jk(jn jnVar) {
        this.f20024g = jnVar;
        this.f20019b = 0;
        this.f20020c = jnVar.f20031e;
        this.f20021d = 0;
        this.f20022e = jnVar.f20030d;
        this.f20023f = false;
    }

    public abstract jk a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final jk d() {
        int i7;
        int i8 = this.f20020c;
        int i9 = this.f20019b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        jk jkVarA = a(i9, i10, this.f20022e);
        this.f20019b = i10;
        this.f20022e = false;
        this.f20023f = true;
        return jkVarA;
    }

    public final void e(Object obj) {
        if (this.f20022e) {
            this.f20022e = false;
            this.f20021d++;
            c(obj, this.f20024g.f20031e);
        }
        Object[] objArr = this.f20024g.f20027a;
        while (true) {
            int i7 = this.f20019b;
            if (i7 >= this.f20020c) {
                return;
            }
            if (objArr[i7] != null) {
                c(obj, i7);
                this.f20021d++;
            }
            this.f20019b++;
        }
    }

    public final long estimateSize() {
        if (!this.f20023f) {
            return this.f20024g.f20034h - this.f20021d;
        }
        jn jnVar = this.f20024g;
        return Math.min(jnVar.f20034h - this.f20021d, ((long) ((((double) jnVar.e()) / ((double) this.f20024g.f20031e)) * ((double) (this.f20020c - this.f20019b)))) + (this.f20022e ? 1L : 0L));
    }

    public final boolean f(Object obj) {
        if (this.f20022e) {
            this.f20022e = false;
            this.f20021d++;
            c(obj, this.f20024g.f20031e);
            return true;
        }
        Object[] objArr = this.f20024g.f20027a;
        while (true) {
            int i7 = this.f20019b;
            if (i7 >= this.f20020c) {
                return false;
            }
            int i8 = i7 + 1;
            if (objArr[i7] != null) {
                this.f20021d++;
                this.f20019b = i8;
                c(obj, i7);
                return true;
            }
            this.f20019b = i8;
        }
    }

    public jk(jn jnVar, int i7, int i8, boolean z6) {
        this.f20024g = jnVar;
        this.f20021d = 0;
        this.f20019b = i7;
        this.f20020c = i8;
        this.f20022e = z6;
        this.f20023f = true;
    }
}
