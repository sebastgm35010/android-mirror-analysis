package com.google.android.libraries.navigation.internal.afa;

/* JADX INFO: loaded from: classes4.dex */
abstract class cv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f19150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f19151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19152e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f19153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ cy f19154g;

    public cv(cy cyVar) {
        this.f19154g = cyVar;
        this.f19149b = 0;
        this.f19150c = cyVar.f19161e;
        this.f19151d = 0;
        this.f19152e = cyVar.f19160d;
        this.f19153f = false;
    }

    public abstract cv a(int i7, int i8, boolean z6);

    public abstract void c(Object obj, int i7);

    public final cv e() {
        int i7;
        int i8 = this.f19150c;
        int i9 = this.f19149b;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        cv cvVarA = a(i9, i10, this.f19152e);
        this.f19149b = i10;
        this.f19152e = false;
        this.f19153f = true;
        return cvVarA;
    }

    public final long estimateSize() {
        if (!this.f19153f) {
            return this.f19154g.f19164h - this.f19151d;
        }
        cy cyVar = this.f19154g;
        return Math.min(cyVar.f19164h - this.f19151d, ((long) ((((double) cyVar.j()) / ((double) this.f19154g.f19161e)) * ((double) (this.f19150c - this.f19149b)))) + (this.f19152e ? 1L : 0L));
    }

    public final void forEachRemaining(Object obj) {
        if (this.f19152e) {
            this.f19152e = false;
            this.f19151d++;
            c(obj, this.f19154g.f19161e);
        }
        int[] iArr = this.f19154g.f19157a;
        while (true) {
            int i7 = this.f19149b;
            if (i7 >= this.f19150c) {
                return;
            }
            if (iArr[i7] != 0) {
                c(obj, i7);
                this.f19151d++;
            }
            this.f19149b++;
        }
    }

    public final boolean tryAdvance(Object obj) {
        if (this.f19152e) {
            this.f19152e = false;
            this.f19151d++;
            c(obj, this.f19154g.f19161e);
            return true;
        }
        int[] iArr = this.f19154g.f19157a;
        while (true) {
            int i7 = this.f19149b;
            if (i7 >= this.f19150c) {
                return false;
            }
            int i8 = i7 + 1;
            if (iArr[i7] != 0) {
                this.f19151d++;
                this.f19149b = i8;
                c(obj, i7);
                return true;
            }
            this.f19149b = i8;
        }
    }

    public cv(cy cyVar, int i7, int i8, boolean z6) {
        this.f19154g = cyVar;
        this.f19151d = 0;
        this.f19149b = i7;
        this.f19150c = i8;
        this.f19152e = z6;
        this.f19153f = true;
    }
}
