package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bl extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ap f3728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f3729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f3730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3731d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile z f3734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile z f3735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile z f3736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile z f3737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile z f3738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile z f3739m;

    public bl(ap apVar) {
        z zVar = new z();
        this.f3729b = zVar;
        z zVar2 = new z();
        this.f3730c = zVar2;
        h(zVar, zVar2, apVar);
    }

    private final void h(z zVar, z zVar2, ap apVar) {
        this.f3728a = apVar;
        z zVar3 = apVar.f3650a;
        int i7 = zVar3.f3783a;
        z zVar4 = apVar.f3651b;
        if (i7 < 0) {
            this.f3731d = -i7;
        } else {
            int i8 = zVar4.f3783a;
            if (i8 > 1073741824) {
                this.f3731d = 1073741824 - i8;
            }
        }
        zVar3.O(zVar);
        zVar4.O(zVar2);
        this.f3740e = zVar.f3783a > zVar2.f3783a;
        int i9 = zVar3.f3783a;
        int i10 = this.f3731d;
        this.f3732f = i9 + i10;
        this.f3733g = zVar4.f3783a + i10;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final int a() {
        return this.f3740e ? 6 : 4;
    }

    public final void b(ap apVar) {
        h(this.f3729b, this.f3730c, apVar);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final z c(int i7) {
        if (i7 == 0) {
            if (this.f3734h == null) {
                this.f3734h = new z(this.f3730c.f3783a, this.f3729b.f3784b);
            }
            return this.f3734h;
        }
        if (i7 == 1) {
            return this.f3730c;
        }
        if (i7 != 2) {
            if (i7 == 3) {
                return this.f3729b;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        if (this.f3735i == null) {
            this.f3735i = new z(this.f3729b.f3783a, this.f3730c.f3784b);
        }
        return this.f3735i;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final bl d() {
        return this;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final void e(int i7, z[] zVarArr) {
        if (!this.f3740e) {
            zVarArr[0] = c(i7);
            zVarArr[1] = c((i7 + 1) % 4);
            return;
        }
        if (i7 == 0) {
            zVarArr[0] = c(0);
            zVarArr[1] = c(1);
            return;
        }
        if (i7 == 1) {
            zVarArr[0] = c(1);
            if (this.f3736j == null) {
                this.f3736j = new z(-536870913, this.f3730c.f3784b);
            }
            zVarArr[1] = this.f3736j;
            return;
        }
        if (i7 == 2) {
            if (this.f3737k == null) {
                this.f3737k = new z(536870912, this.f3730c.f3784b);
            }
            zVarArr[0] = this.f3737k;
            zVarArr[1] = c(2);
            return;
        }
        if (i7 == 3) {
            zVarArr[0] = c(2);
            zVarArr[1] = c(3);
            return;
        }
        if (i7 == 4) {
            zVarArr[0] = c(3);
            if (this.f3738l == null) {
                this.f3738l = new z(536870912, this.f3729b.f3784b);
            }
            zVarArr[1] = this.f3738l;
            return;
        }
        if (i7 != 5) {
            return;
        }
        if (this.f3739m == null) {
            this.f3739m = new z(-536870913, this.f3729b.f3784b);
        }
        zVarArr[0] = this.f3739m;
        zVarArr[1] = c(0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bl)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        bl blVar = (bl) obj;
        return this.f3729b.equals(blVar.f3729b) && this.f3730c.equals(blVar.f3730c) && this.f3728a.equals(blVar.f3728a);
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final boolean g(z zVar) {
        int i7;
        int i8 = (zVar.f3783a + this.f3731d) & 1073741823;
        return i8 >= this.f3732f && i8 <= this.f3733g && (i7 = zVar.f3784b) >= this.f3729b.f3784b && i7 <= this.f3730c.f3784b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3729b, this.f3730c, this.f3728a});
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final boolean j(aq aqVar) {
        if (!this.f3740e) {
            return this.f3728a.b(aqVar);
        }
        if (!(aqVar instanceof ap)) {
            return super.j(aqVar);
        }
        z zVar = this.f3729b;
        int i7 = zVar.f3784b;
        ap apVar = (ap) aqVar;
        z zVar2 = apVar.f3651b;
        if (i7 > zVar2.f3784b) {
            return false;
        }
        z zVar3 = this.f3730c;
        int i8 = zVar3.f3784b;
        z zVar4 = apVar.f3650a;
        if (i8 < zVar4.f3784b) {
            return false;
        }
        int i9 = zVar.f3783a;
        int i10 = zVar2.f3783a;
        return (i9 <= i10 && zVar4.f3783a < 536870912) || (i10 >= -536870912 && zVar3.f3783a >= zVar4.f3783a);
    }

    public final String toString() {
        z zVar = this.f3730c;
        return "[" + this.f3729b.toString() + "," + zVar.toString() + "]";
    }
}
