package com.google.android.libraries.navigation.internal.ps;

import androidx.core.math.MathUtils;
import com.google.android.libraries.navigation.internal.yc.lc;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bx implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.d f32588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.ap f32592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.z f32593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.geo.mapcore.api.model.z f32594j;

    public bx(int i7, int i8, int i9, com.google.android.libraries.navigation.internal.pb.d dVar) {
        this.f32585a = i7;
        this.f32586b = i8;
        this.f32587c = i9;
        this.f32588d = dVar;
        this.f32591g = 18 - i7;
        int i10 = 1073741824 >> i7;
        this.f32589e = (i8 * i10) - 536870912;
        this.f32590f = -((i10 * (i9 + 1)) - 536870912);
        this.f32592h = null;
        this.f32594j = null;
        this.f32593i = null;
    }

    public static bx f(int i7, int i8, int i9) {
        int i10 = 0;
        if (i7 <= 0) {
            return new bx(0, 0, 0);
        }
        if (i7 > 30) {
            i7 = 30;
        }
        int i11 = 30 - i7;
        int i12 = -MathUtils.clamp(i9, -536870912, 536870912);
        int i13 = (i8 + 536870912) >> i11;
        int i14 = 1 << i7;
        if (i13 < 0) {
            i13 += i14;
        } else if (i13 >= i14) {
            i13 -= i14;
        }
        int i15 = (i12 + 536870912) >> i11;
        if (i15 >= 0) {
            i10 = i15 >= i14 ? i14 - 1 : i15;
        }
        return new bx(i7, i13, i10);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[LOOP:7: B:42:0x00a5->B:43:0x00a7, LOOP_END] */
    public static boolean j(com.google.android.libraries.geo.mapcore.api.model.bl blVar, int i7, List list, com.google.android.libraries.geo.mapcore.api.model.bl blVar2) {
        int i8;
        int i9;
        if (i7 < 0) {
            return true;
        }
        int iClamp = MathUtils.clamp(blVar.f3729b.f3784b, -536870912, 536870912);
        bx bxVarF = f(i7, blVar.f3729b.f3783a, blVar.f3730c.f3784b);
        int i10 = bxVarF.f32586b;
        int i11 = bxVarF.f32587c;
        bx bxVarF2 = f(i7, blVar.f3730c.f3783a - 1, iClamp + 1);
        int i12 = bxVarF2.f32586b;
        int i13 = bxVarF2.f32587c;
        int i14 = 1 << i7;
        int i15 = ((i10 > i12 ? (i14 - i10) + i12 : i12 - i10) + 1) * ((i13 - i11) + 1);
        if (i15 < 0) {
            return true;
        }
        int i16 = 0;
        if (i15 > 100000) {
            return false;
        }
        if (i15 == 0) {
            list.add(bxVarF);
        } else if (i10 > i12) {
            for (int i17 = i10; i17 < i14; i17++) {
                for (int i18 = i11; i18 <= i13; i18++) {
                    list.add(new bx(i7, i17, i18));
                }
            }
            while (i16 <= i12) {
                for (int i19 = i11; i19 <= i13; i19++) {
                    list.add(new bx(i7, i16, i19));
                }
                i16++;
            }
        } else if (i10 != i12) {
            while (i8 <= i12) {
                while (i9 <= i13) {
                    list.add(new bx(i7, i8, i9));
                }
            }
        } else if (blVar.f3730c.f3784b - blVar.f3729b.f3784b > 536870912 || blVar.f3728a.e() > 536870912) {
            while (i16 < i14) {
                for (int i20 = i11; i20 <= i13; i20++) {
                    list.add(new bx(i7, i16, i20));
                }
                i16++;
            }
        } else {
            for (i8 = i10; i8 <= i12; i8++) {
                for (i9 = i11; i9 <= i13; i9++) {
                    list.add(new bx(i7, i8, i9));
                }
            }
        }
        if (blVar2 != null) {
            int i21 = 30 - i7;
            int i22 = 1073741824 >> i7;
            blVar2.f3728a.o((i10 << i21) - 536870912, ((-(i13 << i21)) + 536870912) - i22, ((i12 << i21) - 536870912) + i22, (-(i11 << i21)) + 536870912);
            blVar2.b(blVar2.f3728a);
        }
        return true;
    }

    public final int a() {
        return 1073741824 >> this.f32585a;
    }

    public final synchronized com.google.android.libraries.geo.mapcore.api.model.z b() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32593i;
        if (zVar != null) {
            return zVar;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        int i7 = this.f32585a;
        int i8 = (1073741824 >> i7) >> 1;
        zVar2.J(this.f32589e + i8, this.f32590f + i8);
        this.f32593i = zVar2;
        return zVar2;
    }

    public final synchronized com.google.android.libraries.geo.mapcore.api.model.z c() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32594j;
        if (zVar != null) {
            return zVar;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVarC = e().f3650a.C(b());
        this.f32594j = zVarC;
        return zVarC;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        bx bxVar = (bx) obj;
        return com.google.android.libraries.navigation.internal.yc.cg.f39791b.c(this.f32585a, bxVar.f32585a).c(this.f32586b, bxVar.f32586b).c(this.f32587c, bxVar.f32587c).f(this.f32588d, bxVar.f32588d, lc.f40119a.aw()).a();
    }

    public final com.google.android.libraries.geo.mapcore.api.model.ap d() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z(this.f32589e, this.f32590f);
        int i7 = this.f32590f;
        int i8 = 1073741824 >> this.f32585a;
        return new com.google.android.libraries.geo.mapcore.api.model.ap(zVar, new com.google.android.libraries.geo.mapcore.api.model.z(this.f32589e + i8, i7 + i8));
    }

    public final synchronized com.google.android.libraries.geo.mapcore.api.model.ap e() {
        com.google.android.libraries.geo.mapcore.api.model.ap apVar = this.f32592h;
        if (apVar != null) {
            return apVar;
        }
        com.google.android.libraries.geo.mapcore.api.model.ap apVarD = d();
        this.f32592h = apVarD;
        return apVarD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        if (this.f32586b == bxVar.f32586b && this.f32587c == bxVar.f32587c && this.f32585a == bxVar.f32585a) {
            return com.google.android.libraries.navigation.internal.ya.am.a(this.f32588d, bxVar.f32588d);
        }
        return false;
    }

    public final bx g(com.google.android.libraries.navigation.internal.pb.d dVar) {
        return new bx(this.f32585a, this.f32586b, this.f32587c, dVar);
    }

    public final bx h(int i7) {
        int i8 = this.f32585a - i7;
        if (i8 <= 0) {
            return this;
        }
        int i9 = this.f32586b;
        return new bx(i7, i9 >> i8, this.f32587c >> i8, this.f32588d);
    }

    public final int hashCode() {
        int i7 = this.f32585a;
        com.google.android.libraries.navigation.internal.pb.d dVar = this.f32588d;
        int i8 = (((i7 * 31) + this.f32586b) * 31) + this.f32587c;
        return dVar != null ? (i8 * 31) + dVar.hashCode() : i8;
    }

    public final void i(com.google.android.libraries.geo.mapcore.api.model.ap apVar) {
        int i7 = this.f32589e;
        int i8 = this.f32590f;
        int i9 = 1073741824 >> this.f32585a;
        apVar.o(i7, i8, i7 + i9, i9 + i8);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f32585a);
        sb.append(",");
        sb.append(this.f32586b);
        sb.append(",");
        sb.append(this.f32587c);
        sb.append(",");
        Object obj = this.f32588d;
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append("]");
        return sb.toString();
    }

    public bx(int i7, int i8, int i9) {
        this(i7, i8, i9, null);
    }
}
