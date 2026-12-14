package com.google.android.libraries.navigation.internal.bt;

import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.acn.z;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.eo;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.kl;
import com.google.android.libraries.navigation.internal.aef.kn;
import com.google.android.libraries.navigation.internal.aef.ko;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.afa.er;
import com.google.android.libraries.navigation.internal.bs.as;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.za.p;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f21212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bg f21213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f21215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f21216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f21217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final er f21218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.yc.er f21219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f21220i;

    /* JADX WARN: Code duplicated, block: B:119:0x02e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x02d9 A[SYNTHETIC] */
    public b(bd bdVar, bg bgVar, com.google.android.libraries.navigation.internal.bq.e eVar, ig igVar, com.google.android.libraries.navigation.internal.bq.d dVar, com.google.android.libraries.navigation.internal.l.a aVar, Integer num, Integer num2) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        ArrayList arrayList;
        b bVar;
        dVar = dVar;
        this.f21220i = new ArrayList();
        ar.r(bdVar, PlaceTypes.ROUTE);
        this.f21212a = bdVar;
        this.f21214c = eVar.f20726e;
        this.f21213b = bgVar;
        this.f21215d = num;
        this.f21216e = num2;
        al alVar = bdVar.f20980h;
        this.f21217f = bdVar.L();
        de deVar = new de(bdVar.n());
        boolean z6 = false;
        deVar.c(0);
        for (bn bnVar : bdVar.Y()) {
            deVar.c(bnVar.f21043k);
        }
        this.f21218g = deVar;
        al alVar2 = bdVar.f20980h;
        if ((alVar2 == al.TRANSIT || alVar2 == al.BIKESHARING) && bdVar.k() != 0) {
            ArrayList arrayList2 = new ArrayList(bdVar.f20977e.b());
            de deVar2 = new de();
            arrayList2.add(deVar2);
            as[] asVarArr = bdVar.f20977e.f21097b;
            int length = asVarArr.length;
            int i7 = 0;
            boolean z7 = true;
            while (i7 < length) {
                as asVar = asVarArr[i7];
                int iA = asVar.a();
                if (!z7) {
                    deVar2.c(asVar.b(0).b(0, 0, -12345).f21043k);
                    deVar2 = new de(iA);
                    arrayList2.add(deVar2);
                }
                for (int i8 = 1; i8 < iA; i8++) {
                    deVar2.c(asVar.b(i8).b(0, 0, -12345).f21043k);
                }
                i7++;
                z7 = false;
            }
            deVar2.c(bdVar.f20983k.e() - 1);
            erVarO = com.google.android.libraries.navigation.internal.yc.er.o(arrayList2);
        } else {
            int i9 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
            erVarO = lr.f40142a;
        }
        this.f21219h = erVarO;
        switch (alVar) {
            case DRIVE:
            case TWO_WHEELER:
            case TAXI:
            case TAXICAB:
                ArrayList arrayList3 = new ArrayList();
                if (igVar == null) {
                    bVar = this;
                    arrayList = arrayList3;
                } else {
                    Iterator it = igVar.f14156e.iterator();
                    while (it.hasNext()) {
                        ej ejVar = (ej) it.next();
                        ko koVar = null;
                        if (dVar == null) {
                            ((h) c.f21221a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('[')).p("iconManager is empty.");
                        } else {
                            int i10 = ejVar.f13730b;
                            if ((i10 & 16384) == 0 || (65536 & i10) == 0 || (i10 & 131072) == 0) {
                                ((h) c.f21221a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('Z')).p("Traffic incident notice missing ID or icon, ignoring.");
                            } else {
                                long jB = p.b(ejVar.f13748t);
                                com.google.android.libraries.navigation.internal.bq.a aVar2 = com.google.android.libraries.navigation.internal.bq.a.INCIDENT_LIGHT;
                                ah ahVar = ejVar.f13750v;
                                String strE = dVar.e((ahVar == null ? ah.f13348a : ahVar).f13352d, aVar2, z6);
                                ah ahVar2 = ejVar.f13751w;
                                String strE2 = dVar.e((ahVar2 == null ? ah.f13348a : ahVar2).f13352d, aVar2, z6);
                                if (strE != null && strE2 != null) {
                                    dm dmVarB = dm.b(ejVar.f13749u);
                                    dmVarB = dmVarB == null ? dm.INCIDENT_OTHER : dmVarB;
                                    z zVar = ejVar.f13746r;
                                    r rVarA = r.a(zVar == null ? z.f13326a : zVar);
                                    z zVar2 = ejVar.f13747s;
                                    r rVarA2 = r.a(zVar2 == null ? z.f13326a : zVar2);
                                    int i11 = ejVar.f13731c;
                                    int i12 = (i11 == 18 ? (eo) ejVar.f13732d : eo.f13777a).f13780c;
                                    int i13 = (i11 == 18 ? (eo) ejVar.f13732d : eo.f13777a).f13781d;
                                    String str = ejVar.f13736h;
                                    String str2 = ejVar.f13738j;
                                    fr frVar = ejVar.f13753y;
                                    frVar = frVar == null ? fr.f13888a : frVar;
                                    ar.q(dmVarB);
                                    com.google.android.libraries.navigation.internal.aeg.z zVarD = rVarA.d();
                                    com.google.android.libraries.navigation.internal.aeg.z zVarD2 = rVarA2.d();
                                    kn knVar = (kn) com.google.android.libraries.navigation.internal.sx.e.f36244c.get(dmVarB);
                                    knVar = knVar == null ? kn.INCIDENT_OTHER : knVar;
                                    kl klVar = (kl) ko.f17431a.q();
                                    if (!klVar.f15117b.G()) {
                                        klVar.x();
                                    }
                                    bi biVar = klVar.f15117b;
                                    ko koVar2 = (ko) biVar;
                                    koVar2.f17433b |= 1;
                                    koVar2.f17434c = jB;
                                    if (!biVar.G()) {
                                        klVar.x();
                                    }
                                    bi biVar2 = klVar.f15117b;
                                    ko koVar3 = (ko) biVar2;
                                    koVar3.f17435d = knVar.C;
                                    koVar3.f17433b |= 2;
                                    if (!biVar2.G()) {
                                        klVar.x();
                                    }
                                    ko koVar4 = (ko) klVar.f15117b;
                                    zVarD.getClass();
                                    koVar4.f17436e = zVarD;
                                    koVar4.f17433b |= 4;
                                    if (!klVar.f15117b.G()) {
                                        klVar.x();
                                    }
                                    ko koVar5 = (ko) klVar.f15117b;
                                    zVarD2.getClass();
                                    koVar5.f17437f = zVarD2;
                                    koVar5.f17433b |= 8;
                                    if (!klVar.f15117b.G()) {
                                        klVar.x();
                                    }
                                    bi biVar3 = klVar.f15117b;
                                    ko koVar6 = (ko) biVar3;
                                    koVar6.f17433b |= 16;
                                    koVar6.f17438g = i12;
                                    if (!biVar3.G()) {
                                        klVar.x();
                                    }
                                    bi biVar4 = klVar.f15117b;
                                    ko koVar7 = (ko) biVar4;
                                    koVar7.f17433b |= 32;
                                    koVar7.f17439h = i13;
                                    if (!biVar4.G()) {
                                        klVar.x();
                                    }
                                    bi biVar5 = klVar.f15117b;
                                    ko koVar8 = (ko) biVar5;
                                    koVar8.f17433b |= 512;
                                    koVar8.f17443l = strE;
                                    if (!biVar5.G()) {
                                        klVar.x();
                                    }
                                    bi biVar6 = klVar.f15117b;
                                    ko koVar9 = (ko) biVar6;
                                    koVar9.f17433b |= 1024;
                                    koVar9.f17444m = strE2;
                                    if (!biVar6.G()) {
                                        klVar.x();
                                    }
                                    ko koVar10 = (ko) klVar.f15117b;
                                    str2.getClass();
                                    koVar10.f17433b |= 64;
                                    koVar10.f17440i = str2;
                                    if (!klVar.f15117b.G()) {
                                        klVar.x();
                                    }
                                    ko koVar11 = (ko) klVar.f15117b;
                                    str.getClass();
                                    koVar11.f17433b |= 2048;
                                    koVar11.f17445n = str;
                                    if (!klVar.f15117b.G()) {
                                        klVar.x();
                                    }
                                    ko koVar12 = (ko) klVar.f15117b;
                                    frVar.getClass();
                                    koVar12.f17447p = frVar;
                                    koVar12.f17433b |= 8192;
                                    koVar = (ko) klVar.v();
                                }
                            }
                            if (koVar != null) {
                                ArrayList arrayList4 = arrayList3;
                                arrayList4.add(koVar);
                                arrayList3 = arrayList4;
                                z6 = false;
                            } else {
                                arrayList3 = arrayList3;
                                z6 = false;
                            }
                        }
                        if (koVar != null) {
                            ArrayList arrayList5 = arrayList3;
                            arrayList5.add(koVar);
                            arrayList3 = arrayList5;
                            z6 = false;
                        } else {
                            arrayList3 = arrayList3;
                            z6 = false;
                        }
                    }
                    arrayList = arrayList3;
                    bVar = this;
                }
                bVar.f21220i = arrayList;
                return;
            case BICYCLE:
            case WALK:
            case TRANSIT:
            case FLY:
            case BIKESHARING:
                return;
            case MIXED:
            default:
                throw new UnsupportedOperationException("Unsupported travel mode: ".concat(String.valueOf(alVar)));
        }
    }
}
