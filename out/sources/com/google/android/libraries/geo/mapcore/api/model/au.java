package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ak f3665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3667c;

    public au(ak akVar, int i7, int i8) {
        this.f3665a = akVar;
        this.f3666b = i7;
        this.f3667c = i8;
    }

    public final int a() {
        return this.f3667c - this.f3666b;
    }

    public final z b(int i7) {
        return this.f3665a.j(this.f3666b + i7);
    }

    public final ak c() {
        return ak.m(this.f3665a, this.f3666b, this.f3667c);
    }

    public final ap d() {
        z zVarJ = this.f3665a.j(this.f3666b);
        int i7 = zVarJ.f3783a;
        int i8 = zVarJ.f3784b;
        int i9 = i7;
        int i10 = i8;
        for (int i11 = this.f3666b + 1; i11 < this.f3667c; i11++) {
            this.f3665a.t(i11, zVarJ);
            int i12 = zVarJ.f3783a;
            if (i12 < i7) {
                i7 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
            int i13 = zVarJ.f3784b;
            if (i13 < i10) {
                i10 = i13;
            }
            if (i13 > i8) {
                i8 = i13;
            }
        }
        zVarJ.J(i7, i10);
        return new ap(zVarJ, new z(i9, i8));
    }

    public final void e(int i7, z zVar) {
        this.f3665a.t(this.f3666b + i7, zVar);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof au) {
            au auVar = (au) obj;
            if (auVar.f3666b == this.f3666b && auVar.f3667c == this.f3667c && auVar.f3665a.equals(this.f3665a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3666b + 31) * 31) + this.f3667c) * 31) + this.f3665a.hashCode();
    }

    public final String toString() {
        return "[(" + this.f3666b + "," + this.f3667c + "," + String.valueOf(this.f3665a) + "]";
    }

    public au(au auVar, int i7, int i8) {
        this.f3665a = auVar.f3665a;
        this.f3666b = i7 + auVar.f3666b;
        this.f3667c = i8 + auVar.f3666b;
    }
}
