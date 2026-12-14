package com.google.android.libraries.navigation.internal.sc;

import android.content.Context;
import androidx.tracing.Trace;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.aco.ky;
import com.google.android.libraries.navigation.internal.aco.lf;
import com.google.android.libraries.navigation.internal.aco.lh;
import com.google.android.libraries.navigation.internal.aco.lq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.hn;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.bs.ba;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.cc;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yu.cg;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ae {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35152e = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sc.ae");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final at f35153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final be f35154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bs.ac f35155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cg f35156d;

    public ae(ad adVar) {
        at atVar = adVar.f35148a;
        ar.r(atVar, "status");
        this.f35153a = atVar;
        be beVar = adVar.f35149b;
        ar.r(beVar, MapExtensionsKt.ROUTES_SOURCE);
        this.f35154b = beVar;
        this.f35155c = adVar.f35150c;
        this.f35156d = adVar.f35151d;
    }

    public static er a(id idVar, Context context) {
        com.google.android.libraries.navigation.internal.ado.h hVar = idVar.f17199f;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.ado.h.f15459a;
        }
        com.google.android.libraries.navigation.internal.ado.d dVar = hVar.f15465f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.ado.d.f15449a;
        }
        com.google.android.libraries.geo.mapcore.api.model.r rVar = null;
        if (dVar != null) {
            int i7 = dVar.f15451b;
            if ((i7 & 1) != 0 && (i7 & 2) != 0) {
                rVar = new com.google.android.libraries.geo.mapcore.api.model.r(((double) dVar.f15452c) * 1.0E-7d, ((double) dVar.f15453d) * 1.0E-7d);
            }
        }
        hn hnVar = idVar.f17196c;
        if (hnVar == null) {
            hnVar = hn.f17108a;
        }
        em emVar = new em();
        for (lq lqVar : hnVar.f17111c) {
            lh lhVarB = lh.b(lqVar.f14472k);
            if (lhVarB == null) {
                lhVarB = lh.ENTITY_TYPE_DEFAULT;
            }
            if (lhVarB == lh.ENTITY_TYPE_MY_LOCATION && (lqVar.f14463b & 8) == 0 && rVar != null) {
                com.google.android.libraries.navigation.internal.acn.z zVarB = rVar.b();
                lf lfVar = (lf) lq.f14461a.r(lqVar);
                if (!lfVar.f15117b.G()) {
                    lfVar.x();
                }
                lq lqVar2 = (lq) lfVar.f15117b;
                zVarB.getClass();
                lqVar2.f14467f = zVarB;
                lqVar2.f14463b |= 8;
                lqVar = (lq) lfVar.v();
            }
            emVar.h(com.google.android.libraries.navigation.internal.bs.cg.N(lqVar, context));
        }
        return emVar.g();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX WARN: Code duplicated, block: B:12:0x003d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091 A[LOOP:1: B:28:0x008d->B:30:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x005f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static ae c(id idVar, final long j7, final com.google.android.libraries.navigation.internal.bs.ac acVar, final Context context, final boolean z6, final int i7) {
        er erVarA;
        lr lrVar;
        hn hnVar;
        bz bzVar;
        final cc[] ccVarArr;
        int i8;
        hn hnVar2;
        final hn hnVar3;
        final em emVar;
        com.google.android.libraries.navigation.internal.ya.aa aaVar;
        int iB;
        int iC;
        ArrayList arrayList;
        int i9;
        Object objA;
        int i10;
        com.google.android.libraries.navigation.internal.acn.z zVar;
        ad adVar = new ad();
        if (acVar == null) {
            adVar.f35148a = at.NO_ROUTES_FOUND;
        } else {
            adVar.f35150c = acVar;
            if ((acVar.f20880b.f17092b & 8) != 0) {
                adVar.f35148a = acVar.g();
                if (acVar.m()) {
                    erVarA = a(idVar, context);
                    lrVar = (lr) erVarA;
                    if (lrVar.f40144c >= 2) {
                        hnVar = idVar.f17196c;
                        if (hnVar == null) {
                            hnVar = hn.f17108a;
                        }
                        bzVar = hnVar.f17117i;
                        ccVarArr = new cc[bzVar.size()];
                        for (i8 = 0; i8 < bzVar.size(); i8++) {
                            zVar = ((ky) bzVar.get(i8)).f14411d;
                            if (zVar == null) {
                                zVar = com.google.android.libraries.navigation.internal.acn.z.f13326a;
                            }
                            ccVarArr[i8] = cc.d(com.google.android.libraries.geo.mapcore.api.model.r.a(zVar), ((ky) bzVar.get(i8)).f14410c);
                        }
                        hnVar2 = idVar.f17196c;
                        if (hnVar2 == null) {
                            hnVar2 = hn.f17108a;
                        }
                        hnVar3 = hnVar2;
                        emVar = new em();
                        if (acVar.d() == hnVar3.f17111c.size()) {
                            for (i10 = 0; i10 < lrVar.f40144c; i10++) {
                                emVar.h(com.google.android.libraries.navigation.internal.bw.k.a(acVar.k(), context, (com.google.android.libraries.navigation.internal.bs.cg) erVarA.get(i10), acVar.h(i10)));
                            }
                        }
                        aaVar = new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.sc.ac
                            @Override // com.google.android.libraries.navigation.internal.ya.aa
                            public final Object a(Object obj) {
                                int iIntValue = ((Integer) obj).intValue();
                                Context context2 = context;
                                com.google.android.libraries.navigation.internal.bs.ac acVar2 = acVar;
                                int i11 = i7;
                                long j8 = j7;
                                cc[] ccVarArr2 = ccVarArr;
                                er erVarG = emVar.g();
                                er erVarP = er.p(ccVarArr2);
                                boolean z7 = z6;
                                hv hvVar = hnVar3.f17115g;
                                if (hvVar == null) {
                                    hvVar = hv.f17144a;
                                }
                                hv hvVar2 = hvVar;
                                com.google.android.libraries.navigation.internal.ye.j jVar = bd.f20973a;
                                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RouteDescription.fromDirections()");
                                try {
                                    ba baVarAb = bd.ab(acVar2, j8, 0L, iIntValue, context2, i11, erVarG, erVarP, z7, hvVar2);
                                    bd bdVar = baVarAb == null ? null : new bd(baVarAb);
                                    if (dVarB != null) {
                                        Trace.endSection();
                                    }
                                    return bdVar;
                                } catch (Throwable th) {
                                    if (dVarB != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            }
                        };
                        if (acVar.l()) {
                            iB = acVar.b();
                        } else {
                            iB = -1;
                        }
                        iC = acVar.c();
                        arrayList = new ArrayList();
                        for (i9 = 0; i9 < iC; i9++) {
                            objA = aaVar.a(Integer.valueOf(i9));
                            if (objA != null) {
                                arrayList.add(objA);
                            } else if (i9 < iB) {
                                iB--;
                            } else if (i9 == iB) {
                                ((com.google.android.libraries.navigation.internal.ye.h) f35152e.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1609)).p("Selected trip returned from the server is not renderable");
                            }
                        }
                        if (iB < 0) {
                            iB = 0;
                        }
                        adVar.f35149b = be.i(iB, (bd[]) arrayList.toArray(new bd[0]));
                    }
                } else {
                    acVar.g().name();
                }
            } else {
                erVarA = a(idVar, context);
                lrVar = (lr) erVarA;
                if (lrVar.f40144c >= 2) {
                    hnVar = idVar.f17196c;
                    if (hnVar == null) {
                        hnVar = hn.f17108a;
                    }
                    bzVar = hnVar.f17117i;
                    ccVarArr = new cc[bzVar.size()];
                    while (i8 < bzVar.size()) {
                        zVar = ((ky) bzVar.get(i8)).f14411d;
                        if (zVar == null) {
                            zVar = com.google.android.libraries.navigation.internal.acn.z.f13326a;
                        }
                        ccVarArr[i8] = cc.d(com.google.android.libraries.geo.mapcore.api.model.r.a(zVar), ((ky) bzVar.get(i8)).f14410c);
                    }
                    hnVar2 = idVar.f17196c;
                    if (hnVar2 == null) {
                        hnVar2 = hn.f17108a;
                    }
                    hnVar3 = hnVar2;
                    emVar = new em();
                    if (acVar.d() == hnVar3.f17111c.size()) {
                        while (i10 < lrVar.f40144c) {
                            emVar.h(com.google.android.libraries.navigation.internal.bw.k.a(acVar.k(), context, (com.google.android.libraries.navigation.internal.bs.cg) erVarA.get(i10), acVar.h(i10)));
                        }
                    }
                    aaVar = new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.sc.ac
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            int iIntValue = ((Integer) obj).intValue();
                            Context context2 = context;
                            com.google.android.libraries.navigation.internal.bs.ac acVar2 = acVar;
                            int i11 = i7;
                            long j8 = j7;
                            cc[] ccVarArr2 = ccVarArr;
                            er erVarG = emVar.g();
                            er erVarP = er.p(ccVarArr2);
                            boolean z7 = z6;
                            hv hvVar = hnVar3.f17115g;
                            if (hvVar == null) {
                                hvVar = hv.f17144a;
                            }
                            hv hvVar2 = hvVar;
                            com.google.android.libraries.navigation.internal.ye.j jVar = bd.f20973a;
                            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RouteDescription.fromDirections()");
                            try {
                                ba baVarAb = bd.ab(acVar2, j8, 0L, iIntValue, context2, i11, erVarG, erVarP, z7, hvVar2);
                                bd bdVar = baVarAb == null ? null : new bd(baVarAb);
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                                return bdVar;
                            } catch (Throwable th) {
                                if (dVarB != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    };
                    if (acVar.l()) {
                        iB = acVar.b();
                    } else {
                        iB = -1;
                    }
                    iC = acVar.c();
                    arrayList = new ArrayList();
                    while (i9 < iC) {
                        objA = aaVar.a(Integer.valueOf(i9));
                        if (objA != null) {
                            arrayList.add(objA);
                        } else if (i9 < iB) {
                            iB--;
                        } else if (i9 == iB) {
                            ((com.google.android.libraries.navigation.internal.ye.h) f35152e.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1609)).p("Selected trip returned from the server is not renderable");
                        }
                    }
                    if (iB < 0) {
                        iB = 0;
                    }
                    adVar.f35149b = be.i(iB, (bd[]) arrayList.toArray(new bd[0]));
                }
            }
        }
        return new ae(adVar);
    }

    public final boolean b() {
        return this.f35153a == at.SUCCESS;
    }
}
