package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ak f3635a = new ak(new int[0], 0, 0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f3636g = new ah();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3641f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f3642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile ap f3643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile float f3644j;

    public ak(int[] iArr, int i7, int i8, int i9) {
        this.f3641f = 0.0f;
        this.f3637b = iArr;
        this.f3640e = i7;
        this.f3638c = i8;
        this.f3639d = i9;
        this.f3644j = -1.0f;
    }

    public static ak k(com.google.android.libraries.navigation.internal.aco.ab abVar) {
        int iMin = Math.min(abVar.f13333b.size(), abVar.f13334c.size());
        int[] iArr = new int[iMin + iMin];
        z zVar = new z();
        int iD = 0;
        int iA = 0;
        for (int i7 = 0; i7 < iMin; i7++) {
            iD += abVar.f13333b.d(i7);
            iA = g.a(iA, abVar.f13334c.d(i7));
            zVar.M(iD, iA);
            int i8 = i7 + i7;
            iArr[i8] = zVar.f3783a;
            iArr[i8 + 1] = zVar.f3784b;
        }
        return new ak(iArr, 0, 0, 0);
    }

    public static ak l(List list) {
        int size = list.size();
        int[] iArr = new int[size + size];
        for (int i7 = 0; i7 < list.size(); i7++) {
            int i8 = i7 + i7;
            iArr[i8] = ((z) list.get(i7)).f3783a;
            iArr[i8 + 1] = ((z) list.get(i7)).f3784b;
        }
        return new ak(iArr, 0, 0, 0);
    }

    public static ak m(ak akVar, int i7, int i8) {
        int i9 = i8 - i7;
        int i10 = i9 + i9;
        int[] iArr = new int[i10];
        System.arraycopy(akVar.f3637b, i7 + i7, iArr, 0, i10);
        return new ak(iArr, akVar.f3640e, akVar.f3638c, akVar.f3639d, akVar.f3641f);
    }

    private static int u(int i7, int i8, int i9) {
        return (i8 < 0 ? i7 >> (-i8) : i7 << i8) + i9;
    }

    public final float a() {
        float fC = 0.0f;
        if (this.f3644j < 0.0f) {
            int iE = e() - 1;
            for (int i7 = 0; i7 < iE; i7++) {
                fC += c(i7);
            }
            this.f3644j = fC;
        }
        return this.f3644j;
    }

    public final float b(int i7) {
        int[] iArr = this.f3637b;
        int i8 = i7 + i7;
        return aa.b(iArr[i8 + 2] - iArr[i8], iArr[i8 + 3] - iArr[i8 + 1]);
    }

    public final float c(int i7) {
        int[] iArr = this.f3637b;
        int i8 = i7 + i7;
        int i9 = iArr[i8] - iArr[i8 + 2];
        int i10 = iArr[i8 + 1] - iArr[i8 + 3];
        int i11 = this.f3640e;
        return (float) Math.hypot(u(i9, i11, 0), u(i10, i11, 0));
    }

    public final float d(int i7) {
        int[] iArr = this.f3637b;
        int i8 = i7 + i7;
        int i9 = iArr[i8] - iArr[i8 + 2];
        int i10 = iArr[i8 + 1];
        int i11 = iArr[i8 + 3];
        int i12 = i10 - i11;
        int i13 = (i10 + i11) / 2;
        int i14 = this.f3640e;
        return (float) (Math.hypot(u(i9, i14, 0), u(i12, i14, 0)) / z.f(z.c(u(i13, i14, 0))));
    }

    public final int e() {
        return this.f3637b.length >> 1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ak) {
            ak akVar = (ak) obj;
            if (this.f3640e == akVar.f3640e && this.f3638c == akVar.f3638c && this.f3639d == akVar.f3639d && Arrays.equals(this.f3637b, akVar.f3637b)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i7) {
        return u(this.f3637b[i7 + i7 + 1], this.f3640e, this.f3639d);
    }

    public final int g(float f7, z zVar) {
        if (f7 <= 0.0f) {
            t(0, zVar);
            return 0;
        }
        int iE = e();
        int i7 = iE - 1;
        if (f7 >= 1.0f) {
            int i8 = iE - 2;
            t(i7, zVar);
            return i8;
        }
        float fA = a() * f7;
        z[] zVarArr = (z[]) f3636g.get();
        com.google.android.libraries.navigation.internal.ya.ar.q(zVarArr);
        int i9 = 0;
        while (i9 < i7) {
            int i10 = i9 + 1;
            float fC = c(i9);
            if (fC >= fA) {
                z zVar2 = zVarArr[0];
                z zVar3 = zVarArr[1];
                t(i9, zVar2);
                t(i10, zVar3);
                z.H(zVar2, zVar3, fA / fC, zVar);
                return i9;
            }
            fA -= fC;
            i9 = i10;
        }
        int i11 = iE - 2;
        t(i7, zVar);
        return i11;
    }

    public final int h(float f7, int i7, int i8, z zVar, z zVar2, z zVar3, z zVar4, boolean[] zArr) {
        int i9;
        t(i7, zVar);
        t(i8, zVar2);
        int i10 = i7 + 1;
        float f8 = f7;
        int i11 = -1;
        int i12 = i10;
        while (true) {
            i9 = i8 - 1;
            if (i12 > i9) {
                break;
            }
            t(i12, zVar4);
            float fK = z.k(zVar, zVar2, zVar4, zVar3);
            if (fK > f8) {
                f8 = fK;
            }
            if (fK > f8) {
                i11 = i12;
            }
            i12++;
        }
        if (i11 < 0) {
            return 0;
        }
        zArr[i11] = true;
        int iH = i11 > i10 ? h(f7, i7, i11, zVar, zVar2, zVar3, zVar4, zArr) + 1 : 1;
        return i11 < i9 ? iH + h(f7, i11, i8, zVar, zVar2, zVar3, zVar4, zArr) : iH;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3637b) + this.f3640e + (this.f3638c * 31) + (this.f3639d * 961);
    }

    public final z i() {
        int[] iArr = this.f3637b;
        int length = iArr.length;
        int i7 = iArr[length - 2];
        int i8 = this.f3640e;
        return new z(u(i7, i8, this.f3638c), u(iArr[length - 1], i8, this.f3639d), 0);
    }

    public final z j(int i7) {
        int[] iArr = this.f3637b;
        int i8 = i7 + i7;
        int i9 = iArr[i8];
        int i10 = this.f3640e;
        return new z(u(i9, i10, this.f3638c), u(iArr[i8 + 1], i10, this.f3639d), 0);
    }

    public final ap n() {
        ap apVar;
        if (this.f3643i == null) {
            if (e() > 0) {
                apVar = ap.m(this);
                com.google.android.libraries.navigation.internal.ya.ar.q(apVar);
            } else {
                apVar = new ap(new z(), new z());
            }
            this.f3643i = apVar;
        }
        return this.f3643i;
    }

    public final com.google.android.libraries.navigation.internal.aco.ab o() {
        final com.google.android.libraries.navigation.internal.aco.aa aaVar = (com.google.android.libraries.navigation.internal.aco.aa) com.google.android.libraries.navigation.internal.aco.ab.f13331a.q();
        r(new aj() { // from class: com.google.android.libraries.geo.mapcore.api.model.af
            @Override // com.google.android.libraries.geo.mapcore.api.model.aj
            public final void a(int i7, int i8) {
                ak akVar = ak.f3635a;
                com.google.android.libraries.navigation.internal.aco.aa aaVar2 = aaVar;
                if (!aaVar2.f15117b.G()) {
                    aaVar2.x();
                }
                com.google.android.libraries.navigation.internal.aco.ab abVar = (com.google.android.libraries.navigation.internal.aco.ab) aaVar2.f15117b;
                com.google.android.libraries.navigation.internal.aco.ab abVar2 = com.google.android.libraries.navigation.internal.aco.ab.f13331a;
                bq bqVar = abVar.f13333b;
                if (!bqVar.c()) {
                    abVar.f13333b = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
                }
                abVar.f13333b.h(i7);
                if (!aaVar2.f15117b.G()) {
                    aaVar2.x();
                }
                com.google.android.libraries.navigation.internal.aco.ab abVar3 = (com.google.android.libraries.navigation.internal.aco.ab) aaVar2.f15117b;
                bq bqVar2 = abVar3.f13334c;
                if (!bqVar2.c()) {
                    abVar3.f13334c = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar2);
                }
                abVar3.f13334c.h(i8);
            }
        });
        return (com.google.android.libraries.navigation.internal.aco.ab) aaVar.v();
    }

    public final synchronized List p() {
        try {
            if (this.f3642h == null) {
                ArrayList arrayListE = ht.e(e());
                for (int i7 = 0; i7 < e(); i7++) {
                    arrayListE.add(j(i7));
                }
                this.f3642h = arrayListE;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3642h;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00f3  */
    public final List q(int i7) {
        int i8;
        boolean z6;
        int i9 = 1073741824;
        com.google.android.libraries.navigation.internal.ya.ar.b(i7 <= n().f3650a.f3783a && i7 + 1073741824 >= n().f3651b.f3783a, "The entire polyline's x coordinates should lie in [splitX, splitX + Model.WORLD_WIDTH]");
        if (e() < 2) {
            return ht.d(this);
        }
        ArrayList arrayList = new ArrayList();
        ai aiVar = new ai(e());
        z zVarJ = j(0);
        aiVar.c(zVarJ);
        z zVar = new z();
        aiVar.f3629b = this.f3641f;
        double dH = 0.0d;
        int i10 = 1;
        while (i10 < e()) {
            t(i10, zVar);
            int i11 = zVar.f3783a;
            int i12 = zVarJ.f3783a;
            if (i11 < i12) {
                int i13 = (i11 - i12) + i9;
                if (i13 < i12 - i11) {
                    int i14 = (i7 + i9) - i12;
                    int i15 = zVar.f3784b;
                    int i16 = zVarJ.f3784b;
                    int iRound = i16 + ((int) Math.round((((double) (i15 - i16)) * ((double) i14)) / ((double) i13)));
                    z zVar2 = new z(i7 + 1073741823, iRound);
                    aiVar = aiVar;
                    aiVar.c(zVar2);
                    double dH2 = dH + ((double) zVarJ.h(zVar2));
                    arrayList.add(aiVar.a());
                    aiVar.b();
                    aiVar.f3629b = (float) dH2;
                    z zVar3 = new z(i7, iRound);
                    aiVar.c(zVar3);
                    dH = dH2 + ((double) zVar3.h(zVar));
                    z6 = true;
                } else {
                    z6 = false;
                }
            } else if (i11 <= i12 || (i8 = (i12 - i11) + i9) >= i11 - i12) {
                z6 = false;
            } else {
                int i17 = zVar.f3784b;
                int i18 = zVarJ.f3784b;
                int iRound2 = i18 + ((int) Math.round((((double) (i17 - i18)) * ((double) (i12 - i7))) / ((double) i8)));
                z zVar4 = new z(i7, iRound2);
                aiVar.c(zVar4);
                double dH3 = dH + ((double) zVarJ.h(zVar4));
                arrayList.add(aiVar.a());
                aiVar.b();
                aiVar.f3629b = (float) dH3;
                z zVar5 = new z(i7 + 1073741823, iRound2);
                aiVar.c(zVar5);
                dH = dH3 + ((double) zVar5.h(zVar));
                z6 = true;
            }
            if (!z6) {
                dH += (double) zVarJ.h(zVar);
            }
            zVarJ.U(zVar);
            aiVar.c(zVar);
            i10++;
            i9 = 1073741824;
        }
        arrayList.add(aiVar.a());
        return arrayList;
    }

    public final void r(aj ajVar) {
        List listP = p();
        int size = listP.size();
        int i7 = 0;
        double d7 = 0.0d;
        double d8 = 0.0d;
        while (i7 < size) {
            z zVar = (z) listP.get(i7);
            double dB = zVar.b() * 1.0E7d;
            double d9 = 1.0E7d * zVar.d();
            ajVar.a((int) Math.round(dB - d7), (int) Math.round(d9 - d8));
            i7++;
            d7 = dB;
            d8 = d9;
        }
    }

    public final void s(float f7, bg bgVar) {
        z zVarC;
        float fA = a();
        float fA2 = a() / 2.0f;
        if (fA2 < f7) {
            zVarC = j(1).C(j(0));
        } else {
            float f8 = (fA2 + f7) / fA;
            float f9 = (fA2 - f7) / fA;
            z zVar = new z();
            z zVar2 = new z();
            g(f8, zVar);
            g(f9, zVar2);
            zVarC = zVar.C(zVar2);
        }
        bgVar.f3713b = zVarC.f3783a;
        bgVar.f3714c = zVarC.f3784b;
        bg.m(bgVar, bgVar);
        bg.n(bgVar, bgVar);
    }

    public final void t(int i7, z zVar) {
        int[] iArr = this.f3637b;
        int i8 = i7 + i7;
        int i9 = iArr[i8];
        int i10 = this.f3640e;
        zVar.f3783a = u(i9, i10, this.f3638c);
        zVar.f3784b = u(iArr[i8 + 1], i10, this.f3639d);
        zVar.f3785c = 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Polyline{");
        for (int i7 = 0; i7 < this.f3637b.length; i7 += 2) {
            if (i7 > 0) {
                sb.append(SearchAddress.SEPARATOR);
            }
            sb.append("(");
            sb.append(this.f3637b[i7]);
            sb.append(SearchAddress.SEPARATOR);
            sb.append(this.f3637b[i7 + 1]);
            sb.append(")");
        }
        sb.append('}');
        return sb.toString();
    }

    public ak(int[] iArr, int i7, int i8, int i9, float f7) {
        this(iArr, i7, i8, i9);
        this.f3641f = f7;
    }
}
