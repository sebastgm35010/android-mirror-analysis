package com.google.android.libraries.navigation.internal.aaj;

import android.graphics.Point;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import com.google.android.libraries.navigation.internal.acg.ag;
import com.google.android.libraries.navigation.internal.acg.aj;
import com.google.android.libraries.navigation.internal.acg.ao;
import com.google.android.libraries.navigation.internal.acg.ap;
import com.google.android.libraries.navigation.internal.acg.ba;
import com.google.android.libraries.navigation.internal.acg.bb;
import com.google.android.libraries.navigation.internal.acg.bc;
import com.google.android.libraries.navigation.internal.acg.bd;
import com.google.android.libraries.navigation.internal.acg.br;
import com.google.android.libraries.navigation.internal.acg.bs;
import com.google.android.libraries.navigation.internal.acg.bu;
import com.google.android.libraries.navigation.internal.acg.bv;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class t {
    @VisibleForTesting
    static int a(int i7, double d7) {
        return Math.min((int) Math.ceil(((double) i7) / d7), (int) Math.floor(2048.0d / d7));
    }

    @VisibleForTesting
    static int b(double d7) {
        return (int) Math.round(d7 * 1.0E7d);
    }

    public static ao c(aj ajVar) {
        if ((ajVar.f12582b & 2) == 0) {
            return (ao) ap.f12633a.q();
        }
        ap apVar = ajVar.f12585e;
        if (apVar == null) {
            apVar = ap.f12633a;
        }
        return (ao) ap.f12633a.r(apVar);
    }

    public static String d(aj ajVar, aa aaVar, int i7, com.google.android.libraries.navigation.internal.aaf.d dVar, String str, int i8, @Nullable String str2, List list, Cif cif) {
        ag agVar = (ag) aj.f12580a.r(ajVar);
        if (!agVar.f15117b.G()) {
            agVar.x();
        }
        bi biVar = agVar.f15117b;
        ((aj) biVar).f12590j = bj.f15127a;
        if (!biVar.G()) {
            agVar.x();
        }
        aj ajVar2 = (aj) agVar.f15117b;
        bq bqVar = ajVar2.f12590j;
        if (!bqVar.c()) {
            ajVar2.f12590j = bi.w(bqVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(list, ajVar2.f12590j);
        ao aoVarC = c(ajVar);
        com.google.android.libraries.navigation.internal.acg.h hVar = ((aj) agVar.f15117b).f12587g;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.acg.h.f12837a;
        }
        com.google.android.libraries.navigation.internal.acg.g gVar = (com.google.android.libraries.navigation.internal.acg.g) com.google.android.libraries.navigation.internal.acg.h.f12837a.r(hVar);
        float f7 = (float) aaVar.f7114h;
        float f8 = i8;
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        float f9 = f7 / f8;
        com.google.android.libraries.navigation.internal.acg.h hVar2 = (com.google.android.libraries.navigation.internal.acg.h) gVar.f15117b;
        hVar2.f12839b |= 64;
        hVar2.f12840c = f9;
        com.google.android.libraries.navigation.internal.acg.h hVar3 = (com.google.android.libraries.navigation.internal.acg.h) gVar.v();
        if (!agVar.f15117b.G()) {
            agVar.x();
        }
        aj ajVar3 = (aj) agVar.f15117b;
        hVar3.getClass();
        ajVar3.f12587g = hVar3;
        ajVar3.f12582b |= 32;
        f(agVar, aaVar, i8);
        if (dVar != null) {
            h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12873a);
            com.google.android.libraries.navigation.internal.acg.bq bqVar2 = (com.google.android.libraries.navigation.internal.acg.bq) bv.f12783a.q();
            int i9 = bu.f12769m;
            if (!bqVar2.f15117b.G()) {
                bqVar2.x();
            }
            bv bvVar = (bv) bqVar2.f15117b;
            if (i9 == 0) {
                throw null;
            }
            bvVar.f12786c = i9;
            bvVar.f12785b |= 1;
            br brVar = (br) bs.f12750a.q();
            if (!brVar.f15117b.G()) {
                brVar.x();
            }
            bi biVar2 = brVar.f15117b;
            bs bsVar = (bs) biVar2;
            bsVar.f12752b |= 1;
            bsVar.f12753c = "set";
            if (!biVar2.G()) {
                brVar.x();
            }
            boolean z6 = dVar.f6492a;
            bs bsVar2 = (bs) brVar.f15117b;
            bsVar2.f12752b |= 2;
            bsVar2.f12754d = true != z6 ? "RoadmapAmbiactive" : "RoadmapAmbiactiveLowBit";
            bqVar2.d((bs) brVar.v());
            aoVarC.d((bv) bqVar2.v());
        } else {
            g(agVar, aoVarC, i7);
            if (!com.google.android.libraries.navigation.internal.aad.x.a(str2) && i7 == 1) {
                com.google.android.libraries.navigation.internal.acg.bq bqVar3 = (com.google.android.libraries.navigation.internal.acg.bq) bv.f12783a.q();
                int i10 = bu.f12760d;
                if (!bqVar3.f15117b.G()) {
                    bqVar3.x();
                }
                bv bvVar2 = (bv) bqVar3.f15117b;
                if (i10 == 0) {
                    throw null;
                }
                bvVar2.f12786c = i10;
                bvVar2.f12785b |= 1;
                br brVar2 = (br) bs.f12750a.q();
                if (!brVar2.f15117b.G()) {
                    brVar2.x();
                }
                bi biVar3 = brVar2.f15117b;
                bs bsVar3 = (bs) biVar3;
                bsVar3.f12752b = 1 | bsVar3.f12752b;
                bsVar3.f12753c = "styles";
                if (!biVar3.G()) {
                    brVar2.x();
                }
                bs bsVar4 = (bs) brVar2.f15117b;
                str2.getClass();
                bsVar4.f12752b |= 2;
                bsVar4.f12754d = str2;
                bqVar3.d((bs) brVar2.v());
                aoVarC.d((bv) bqVar3.v());
            }
        }
        ap apVar = (ap) aoVarC.v();
        if (!agVar.f15117b.G()) {
            agVar.x();
        }
        aj ajVar4 = (aj) agVar.f15117b;
        apVar.getClass();
        ajVar4.f12585e = apVar;
        ajVar4.f12582b |= 2;
        return e((aj) agVar.v(), str);
    }

    public static String e(aj ajVar, String str) {
        return str + "bpb=" + Base64.encodeToString(ajVar.m(), 10);
    }

    public static void f(ag agVar, aa aaVar, int i7) {
        int i8 = (int) aaVar.f7111e.zoom;
        bc bcVar = (bc) bd.f12687a.q();
        com.google.android.libraries.navigation.internal.acg.m mVar = (com.google.android.libraries.navigation.internal.acg.m) com.google.android.libraries.navigation.internal.acg.n.f12850a.q();
        if (!mVar.f15117b.G()) {
            mVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.n nVar = (com.google.android.libraries.navigation.internal.acg.n) mVar.f15117b;
        nVar.f12852b |= 1;
        nVar.f12853c = i8;
        ba baVar = (ba) bb.f12681a.q();
        double d7 = i7;
        int iA = a(aaVar.f7112f / i7, aaVar.f7114h / d7);
        if (!baVar.f15117b.G()) {
            baVar.x();
        }
        bb bbVar = (bb) baVar.f15117b;
        bbVar.f12683b |= 1;
        bbVar.f12684c = iA;
        int iA2 = a(aaVar.f7113g / i7, aaVar.f7114h / d7);
        if (!baVar.f15117b.G()) {
            baVar.x();
        }
        bb bbVar2 = (bb) baVar.f15117b;
        bbVar2.f12683b |= 2;
        bbVar2.f12685d = iA2;
        bb bbVar3 = (bb) baVar.v();
        if (!mVar.f15117b.G()) {
            mVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.n nVar2 = (com.google.android.libraries.navigation.internal.acg.n) mVar.f15117b;
        bbVar3.getClass();
        nVar2.f12854d = bbVar3;
        nVar2.f12852b |= 8;
        com.google.android.libraries.navigation.internal.zw.c cVar = (com.google.android.libraries.navigation.internal.zw.c) com.google.android.libraries.navigation.internal.zw.d.f42726a.q();
        LatLng latLngB = (aaVar.f7107a == aaVar.f7109c && aaVar.f7108b == aaVar.f7110d) ? aaVar.f7111e.target : aaVar.b(new Point(aaVar.f7112f / 2, aaVar.f7113g / 2));
        int iB = b(latLngB.latitude);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.zw.d dVar = (com.google.android.libraries.navigation.internal.zw.d) cVar.f15117b;
        dVar.f42728b |= 1;
        dVar.f42729c = iB;
        int iB2 = b(latLngB.longitude);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.zw.d dVar2 = (com.google.android.libraries.navigation.internal.zw.d) cVar.f15117b;
        dVar2.f42728b |= 2;
        dVar2.f42730d = iB2;
        com.google.android.libraries.navigation.internal.zw.d dVar3 = (com.google.android.libraries.navigation.internal.zw.d) cVar.v();
        if (!mVar.f15117b.G()) {
            mVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.n nVar3 = (com.google.android.libraries.navigation.internal.acg.n) mVar.f15117b;
        dVar3.getClass();
        nVar3.f12855e = dVar3;
        nVar3.f12852b |= 16;
        com.google.android.libraries.navigation.internal.acg.n nVar4 = (com.google.android.libraries.navigation.internal.acg.n) mVar.v();
        if (!bcVar.f15117b.G()) {
            bcVar.x();
        }
        bd bdVar = (bd) bcVar.f15117b;
        nVar4.getClass();
        bdVar.f12691d = nVar4;
        bdVar.f12689b |= 16;
        agVar.e((bd) bcVar.v());
    }

    public static void g(ag agVar, ao aoVar, int i7) {
        com.google.android.libraries.navigation.internal.aad.s.a(i7 != 0, "Shouldn't fetch for MAP_TYPE_NONE");
        if (i7 == 1) {
            com.google.android.libraries.navigation.internal.acg.bq bqVar = (com.google.android.libraries.navigation.internal.acg.bq) bv.f12783a.q();
            int i8 = bu.f12757a;
            if (!bqVar.f15117b.G()) {
                bqVar.x();
            }
            bv bvVar = (bv) bqVar.f15117b;
            if (i8 == 0) {
                throw null;
            }
            bvVar.f12786c = i8;
            bvVar.f12785b |= 1;
            br brVar = (br) bs.f12750a.q();
            if (!brVar.f15117b.G()) {
                brVar.x();
            }
            bs bsVar = (bs) brVar.f15117b;
            bsVar.f12752b = 1 | bsVar.f12752b;
            bsVar.f12753c = "smartmaps";
            bqVar.d((bs) brVar.v());
            aoVar.d((bv) bqVar.v());
        } else {
            if (i7 == 2) {
                h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12874b);
                return;
            }
            if (i7 == 3) {
                h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12876d);
                h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12873a);
                com.google.android.libraries.navigation.internal.acg.bq bqVar2 = (com.google.android.libraries.navigation.internal.acg.bq) bv.f12783a.q();
                int i9 = bu.A;
                if (!bqVar2.f15117b.G()) {
                    bqVar2.x();
                }
                bv bvVar2 = (bv) bqVar2.f15117b;
                if (i9 == 0) {
                    throw null;
                }
                bvVar2.f12786c = i9;
                bvVar2.f12785b |= 1;
                aoVar.d((bv) bqVar2.v());
                return;
            }
            if (i7 == 4) {
                h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12874b);
                h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12873a);
                com.google.android.libraries.navigation.internal.acg.bq bqVar3 = (com.google.android.libraries.navigation.internal.acg.bq) bv.f12783a.q();
                int i10 = bu.f12776t;
                if (!bqVar3.f15117b.G()) {
                    bqVar3.x();
                }
                bv bvVar3 = (bv) bqVar3.f15117b;
                if (i10 == 0) {
                    throw null;
                }
                bvVar3.f12786c = i10;
                bvVar3.f12785b |= 1;
                aoVar.d((bv) bqVar3.v());
                return;
            }
        }
        h(agVar, com.google.android.libraries.navigation.internal.acg.w.f12873a);
    }

    private static void h(ag agVar, int i7) {
        com.google.android.libraries.navigation.internal.acg.u uVar = (com.google.android.libraries.navigation.internal.acg.u) com.google.android.libraries.navigation.internal.acg.x.f12883a.q();
        if (!uVar.f15117b.G()) {
            uVar.x();
        }
        bi biVar = uVar.f15117b;
        com.google.android.libraries.navigation.internal.acg.x xVar = (com.google.android.libraries.navigation.internal.acg.x) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        xVar.f12886c = i8;
        xVar.f12885b |= 1;
        if (!biVar.G()) {
            uVar.x();
        }
        com.google.android.libraries.navigation.internal.acg.x xVar2 = (com.google.android.libraries.navigation.internal.acg.x) uVar.f15117b;
        xVar2.f12885b |= 4;
        xVar2.f12888e = 999999;
        agVar.d((com.google.android.libraries.navigation.internal.acg.x) uVar.v());
    }
}
