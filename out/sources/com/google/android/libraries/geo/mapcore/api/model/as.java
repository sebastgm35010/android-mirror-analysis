package com.google.android.libraries.geo.mapcore.api.model;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final z f3661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3664d;

    public as(z zVar, int i7, int i8, float f7) {
        this.f3661a = zVar;
        this.f3662b = i7;
        this.f3663c = i8;
        this.f3664d = f7;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final int c() {
        return 4;
    }

    public final void d(z zVar) {
        zVar.U(this.f3661a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof as) {
            as asVar = (as) obj;
            if (asVar.f3661a.equals(this.f3661a) && asVar.f3662b == this.f3662b && asVar.f3663c == this.f3663c && asVar.f3664d == this.f3664d) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z g() {
        return j(3);
    }

    public final int hashCode() {
        return ((((((this.f3661a.hashCode() + 31) * 31) + this.f3662b) * 31) + this.f3663c) * 31) + ((int) (this.f3664d * 1000.0f));
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z j(int i7) {
        if (i7 > 3) {
            throw new ArrayIndexOutOfBoundsException();
        }
        z zVar = new z();
        if (i7 == 0) {
            zVar.J((-this.f3662b) / 2, (-this.f3663c) / 2);
        } else if (i7 == 1) {
            zVar.J((-this.f3662b) / 2, this.f3663c / 2);
        } else if (i7 == 2) {
            zVar.J(this.f3662b / 2, this.f3663c / 2);
        } else if (i7 == 3) {
            zVar.J(this.f3662b / 2, (-this.f3663c) / 2);
        }
        z zVar2 = this.f3661a;
        zVar.S(Math.toRadians(-this.f3664d));
        return zVar2.u(zVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final boolean k(z zVar) {
        int i7;
        z zVar2 = new z();
        zVar2.U(this.f3661a);
        zVar2.S(Math.toRadians(this.f3664d));
        int i8 = zVar2.f3783a;
        int i9 = this.f3662b / 2;
        int i10 = i8 - i9;
        int i11 = i8 + i9;
        int i12 = zVar2.f3784b;
        int i13 = this.f3663c / 2;
        int i14 = i12 + i13;
        int i15 = i12 - i13;
        zVar.S(Math.toRadians(this.f3664d));
        int i16 = zVar.f3783a;
        return i16 >= i10 && i16 <= i11 && (i7 = zVar.f3784b) <= i14 && i7 >= i15;
    }

    public final String toString() {
        return "Center: " + String.valueOf(this.f3661a) + " Bearing: " + this.f3664d + " Dimensions: " + this.f3662b + "x" + this.f3663c;
    }
}
