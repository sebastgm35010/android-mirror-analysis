package com.google.android.libraries.geo.mapcore.api.model;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Serializable {
    static final long serialVersionUID = 2026947877447454771L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f3765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f3766b;

    public r(double d7, double d8) {
        this.f3766b = (d8 < -180.0d || d8 >= 180.0d) ? ((((d8 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d : d8;
        this.f3765a = Math.max(-90.0d, Math.min(90.0d, d7));
    }

    public static r a(com.google.android.libraries.navigation.internal.acn.z zVar) {
        return new r(zVar.f13329c, zVar.f13330d);
    }

    public static boolean e(r rVar, r rVar2) {
        return (rVar == null || rVar2 == null || p.a(rVar, rVar2) >= 1.0d) ? false : true;
    }

    private static boolean f(double d7, double d8) {
        return (Double.doubleToLongBits(d7) & (-2)) == (Double.doubleToLongBits(d8) & (-2));
    }

    public final com.google.android.libraries.navigation.internal.acn.z b() {
        com.google.android.libraries.navigation.internal.acn.y yVar = (com.google.android.libraries.navigation.internal.acn.y) com.google.android.libraries.navigation.internal.acn.z.f13326a.q();
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        double d7 = this.f3765a;
        com.google.android.libraries.navigation.internal.adh.bi biVar = yVar.f15117b;
        com.google.android.libraries.navigation.internal.acn.z zVar = (com.google.android.libraries.navigation.internal.acn.z) biVar;
        zVar.f13328b |= 1;
        zVar.f13329c = d7;
        double d8 = this.f3766b;
        if (!biVar.G()) {
            yVar.x();
        }
        com.google.android.libraries.navigation.internal.acn.z zVar2 = (com.google.android.libraries.navigation.internal.acn.z) yVar.f15117b;
        zVar2.f13328b |= 2;
        zVar2.f13330d = d8;
        return (com.google.android.libraries.navigation.internal.acn.z) yVar.v();
    }

    public final com.google.android.libraries.navigation.internal.aed.b c() {
        com.google.android.libraries.navigation.internal.aed.a aVar = (com.google.android.libraries.navigation.internal.aed.a) com.google.android.libraries.navigation.internal.aed.b.f16060a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        double d7 = this.f3765a;
        com.google.android.libraries.navigation.internal.adh.bi biVar = aVar.f15117b;
        ((com.google.android.libraries.navigation.internal.aed.b) biVar).f16062b = d7;
        double d8 = this.f3766b;
        if (!biVar.G()) {
            aVar.x();
        }
        ((com.google.android.libraries.navigation.internal.aed.b) aVar.f15117b).f16063c = d8;
        return (com.google.android.libraries.navigation.internal.aed.b) aVar.v();
    }

    public final com.google.android.libraries.navigation.internal.aeg.z d() {
        com.google.android.libraries.navigation.internal.aeg.y yVar = (com.google.android.libraries.navigation.internal.aeg.y) com.google.android.libraries.navigation.internal.aeg.z.f18100a.q();
        if (!yVar.f15117b.G()) {
            yVar.x();
        }
        double d7 = this.f3765a;
        com.google.android.libraries.navigation.internal.adh.bi biVar = yVar.f15117b;
        com.google.android.libraries.navigation.internal.aeg.z zVar = (com.google.android.libraries.navigation.internal.aeg.z) biVar;
        zVar.f18102b |= 1;
        zVar.f18103c = (int) (d7 * 1000000.0d);
        double d8 = this.f3766b;
        if (!biVar.G()) {
            yVar.x();
        }
        com.google.android.libraries.navigation.internal.aeg.z zVar2 = (com.google.android.libraries.navigation.internal.aeg.z) yVar.f15117b;
        zVar2.f18102b |= 2;
        zVar2.f18104d = (int) (d8 * 1000000.0d);
        return (com.google.android.libraries.navigation.internal.aeg.z) yVar.v();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return f(this.f3765a, rVar.f3765a) && f(this.f3766b, rVar.f3766b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(Double.doubleToLongBits(this.f3765a)), Long.valueOf(Double.doubleToLongBits(this.f3766b))});
    }

    public final String toString() {
        return "lat/lng: (" + this.f3765a + "," + this.f3766b + ")";
    }

    public r() {
        this(0.0d, 0.0d);
    }
}
