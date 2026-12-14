package com.google.android.libraries.geo.mapcore.api.model;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f3650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f3651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile z f3652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile z f3653d;

    public ap(z zVar, z zVar2) {
        this.f3650a = zVar;
        this.f3651b = zVar2;
    }

    public static ap h(z zVar, int i7) {
        return new ap(new z(zVar.f3783a - i7, zVar.f3784b - i7), new z(zVar.f3783a + i7, zVar.f3784b + i7));
    }

    public static ap i(z[] zVarArr) {
        ap apVar = new ap(new z(), new z());
        apVar.p(zVarArr);
        return apVar;
    }

    public static ap m(ak akVar) {
        if (akVar.e() <= 0) {
            return null;
        }
        z zVarJ = akVar.j(0);
        int i7 = zVarJ.f3783a;
        int i8 = zVarJ.f3784b;
        int i9 = i7;
        int i10 = i8;
        for (int i11 = 1; i11 < akVar.e(); i11++) {
            akVar.t(i11, zVarJ);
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

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq, com.google.android.libraries.geo.mapcore.api.model.e
    public final ap a() {
        return this;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq, com.google.android.libraries.geo.mapcore.api.model.e
    public final boolean b(aq aqVar) {
        if (!(aqVar instanceof ap)) {
            return super.b(aqVar);
        }
        ap apVar = (ap) aqVar;
        z zVar = this.f3650a;
        int i7 = zVar.f3783a;
        z zVar2 = apVar.f3651b;
        if (i7 > zVar2.f3783a || zVar.f3784b > zVar2.f3784b) {
            return false;
        }
        z zVar3 = this.f3651b;
        int i8 = zVar3.f3783a;
        z zVar4 = apVar.f3650a;
        return i8 >= zVar4.f3783a && zVar3.f3784b >= zVar4.f3784b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final int c() {
        return 4;
    }

    public final int d() {
        return this.f3651b.f3784b - this.f3650a.f3784b;
    }

    public final int e() {
        return this.f3651b.f3783a - this.f3650a.f3783a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ap) {
            ap apVar = (ap) obj;
            if (apVar.f3651b.equals(this.f3651b) && apVar.f3650a.equals(this.f3650a)) {
                return true;
            }
        }
        return false;
    }

    public final ap f(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "distance cannot be negative: "));
        }
        z zVar = this.f3650a;
        z zVar2 = new z(zVar.f3783a - i7, zVar.f3784b - i7);
        z zVar3 = this.f3651b;
        return new ap(zVar2, new z(zVar3.f3783a + i7, zVar3.f3784b + i7));
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z g() {
        return this.f3650a;
    }

    public final int hashCode() {
        return ((this.f3651b.hashCode() + 31) * 31) + this.f3650a.hashCode();
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final z j(int i7) {
        if (i7 == 0) {
            if (this.f3652c == null) {
                this.f3652c = new z(this.f3651b.f3783a, this.f3650a.f3784b);
            }
            return this.f3652c;
        }
        if (i7 == 1) {
            return this.f3651b;
        }
        if (i7 != 2) {
            if (i7 == 3) {
                return this.f3650a;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        if (this.f3653d == null) {
            this.f3653d = new z(this.f3650a.f3783a, this.f3651b.f3784b);
        }
        return this.f3653d;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final boolean k(z zVar) {
        int i7;
        z zVar2 = this.f3650a;
        int i8 = zVar.f3783a;
        if (i8 < zVar2.f3783a) {
            return false;
        }
        z zVar3 = this.f3651b;
        return i8 <= zVar3.f3783a && (i7 = zVar.f3784b) >= zVar2.f3784b && i7 <= zVar3.f3784b;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.aq
    public final boolean l(aq aqVar) {
        ap apVarA = aqVar.a();
        z zVar = apVarA.f3650a;
        z zVar2 = this.f3650a;
        if (zVar2.f3783a > zVar.f3783a || zVar2.f3784b > zVar.f3784b) {
            return false;
        }
        z zVar3 = this.f3651b;
        z zVar4 = apVarA.f3651b;
        return zVar3.f3783a >= zVar4.f3783a && zVar3.f3784b >= zVar4.f3784b;
    }

    public final void n(z zVar, z zVar2) {
        o(zVar.f3783a, zVar.f3784b, zVar2.f3783a, zVar2.f3784b);
    }

    public final void o(int i7, int i8, int i9, int i10) {
        z zVar = this.f3650a;
        zVar.f3783a = i7;
        zVar.f3784b = i8;
        z zVar2 = this.f3651b;
        zVar2.f3783a = i9;
        zVar2.f3784b = i10;
        if (this.f3652c != null) {
            this.f3652c.f3783a = i9;
            this.f3652c.f3784b = i8;
        }
        if (this.f3653d != null) {
            this.f3653d.f3783a = i7;
            this.f3653d.f3784b = i10;
        }
    }

    public final void p(z[] zVarArr) {
        z zVar = zVarArr[0];
        int i7 = zVar.f3783a;
        int i8 = zVar.f3784b;
        int i9 = i7;
        int i10 = i8;
        int i11 = i9;
        for (int i12 = 1; i12 < zVarArr.length; i12++) {
            z zVar2 = zVarArr[i12];
            int i13 = zVar2.f3783a;
            if (i13 < i11) {
                i11 = i13;
            }
            if (i13 > i9) {
                i9 = i13;
            }
            int i14 = zVar2.f3784b;
            if (i14 < i8) {
                i8 = i14;
            }
            if (i14 > i10) {
                i10 = i14;
            }
        }
        o(i11, i8, i9, i10);
    }

    public final void q(z zVar) {
        z zVar2 = this.f3651b;
        z zVar3 = this.f3650a;
        zVar.J((zVar3.f3783a + zVar2.f3783a) / 2, (zVar3.f3784b + zVar2.f3784b) / 2);
    }

    public final String toString() {
        z zVar = this.f3651b;
        return "[" + this.f3650a.toString() + SearchAddress.SEPARATOR + zVar.toString() + "]";
    }
}
