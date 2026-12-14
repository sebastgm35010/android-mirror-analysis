package com.google.android.libraries.navigation.internal.bs;

import android.content.res.Resources;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aco.fw;
import com.google.android.libraries.navigation.internal.aco.gk;
import com.google.android.libraries.navigation.internal.aco.gl;
import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ji;
import com.google.android.libraries.navigation.internal.aco.jm;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f20938a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.au");

    public static bn a(int i7, bn bnVar, jm jmVar, bn bnVar2, com.google.android.libraries.geo.mapcore.api.model.ak akVar, Resources resources) {
        int iE = bnVar2 != null ? bnVar2.f21043k : akVar.e() - 1;
        com.google.android.libraries.navigation.internal.ya.ao aoVarB = b(akVar, iE);
        bm bmVarA = bnVar.a();
        bmVarA.f21013g = i7;
        ji jiVar = jmVar.f14275d;
        if (jiVar == null) {
            jiVar = ji.f14259a;
        }
        bmVarA.f21015i = resources.getString(com.google.android.libraries.navigation.internal.qa.e.f33233u, jiVar.f14262c);
        bmVarA.f21012f = akVar.j(iE);
        bmVarA.f21014h = iE;
        bmVarA.f21021o = ((Float) aoVarB.f39444a).floatValue();
        bmVarA.f21022p = ((Float) aoVarB.f39445b).floatValue();
        bmVarA.f21007a = com.google.android.libraries.navigation.internal.zp.l.DESTINATION;
        bp bpVar = bmVarA.f21030x;
        com.google.android.libraries.navigation.internal.ya.ar.q(bpVar);
        com.google.android.libraries.navigation.internal.zp.d dVar = bpVar.g().f14141f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        }
        bmVarA.f21020n = dVar.f42553c;
        return new bn(bmVarA);
    }

    static com.google.android.libraries.navigation.internal.ya.ao b(com.google.android.libraries.geo.mapcore.api.model.ak akVar, int i7) {
        float fB;
        float fB2;
        if (akVar.e() >= 2) {
            int iMin = Math.min(Math.max(0, i7), akVar.e() - 1);
            fB = iMin > 0 ? akVar.b(iMin - 1) : akVar.b(iMin);
            fB2 = iMin < akVar.e() + (-1) ? akVar.b(iMin) : akVar.b(iMin - 1);
        } else {
            fB = 0.0f;
            fB2 = 0.0f;
        }
        return new com.google.android.libraries.navigation.internal.ya.ao(Float.valueOf(fB), Float.valueOf(fB2));
    }

    public static String c(Iterable iterable) {
        String str;
        com.google.android.libraries.navigation.internal.ya.an anVarI;
        String[] strArr = new String[2];
        int i7 = gk.f13957g;
        Iterator it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            gl glVar = (gl) it.next();
            int iA = gk.a(glVar.f13980c);
            if (iA == 0) {
                iA = gk.f13951a;
            }
            if (iA == i7 && (glVar.f13979b & 2) != 0) {
                com.google.android.libraries.navigation.internal.aco.aj ajVar = glVar.f13981d;
                if (ajVar == null) {
                    ajVar = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
                }
                if (!ajVar.f13359c.isEmpty()) {
                    com.google.android.libraries.navigation.internal.aco.aj ajVar2 = glVar.f13981d;
                    if (ajVar2 == null) {
                        ajVar2 = com.google.android.libraries.navigation.internal.aco.aj.f13356a;
                    }
                    str = ajVar2.f13359c;
                    break;
                }
            }
        }
        strArr[0] = str;
        strArr[1] = com.google.android.libraries.navigation.internal.bu.s.d(iterable);
        List listAsList = Arrays.asList(strArr);
        com.google.android.libraries.navigation.internal.ya.av avVar = com.google.android.libraries.navigation.internal.ya.av.NOT_NULL;
        Iterator it2 = listAsList.iterator();
        com.google.android.libraries.navigation.internal.ya.ar.q(it2);
        while (true) {
            if (!it2.hasNext()) {
                anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                break;
            }
            Object next = it2.next();
            if (avVar.a(next)) {
                anVarI = com.google.android.libraries.navigation.internal.ya.an.i(next);
                break;
            }
        }
        String str2 = (String) anVarI.f();
        return str2 != null ? str2 : com.google.android.libraries.navigation.internal.bu.s.d(iterable);
    }

    public static void d(bm bmVar, id idVar) {
        int i7;
        int i8;
        int i9 = 0;
        if (idVar != null) {
            com.google.android.libraries.navigation.internal.aco.bm bmVar2 = idVar.f14140e;
            if (((bmVar2 == null ? com.google.android.libraries.navigation.internal.aco.bm.f13465a : bmVar2).f13467b & 1) != 0) {
                if (bmVar2 == null) {
                    bmVar2 = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
                }
                i8 = bmVar2.f13468c;
            } else {
                i8 = 0;
            }
            com.google.android.libraries.navigation.internal.zp.d dVar = idVar.f14141f;
            if (((dVar == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar).f42552b & 1) != 0) {
                if (dVar == null) {
                    dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                }
                i9 = dVar.f42553c;
            }
            i7 = i9;
            i9 = i8;
        } else {
            i7 = 0;
        }
        bmVar.f21018l = i9;
        bmVar.f21020n = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static bn[] e(as[] asVarArr, com.google.android.libraries.geo.mapcore.api.model.ak akVar, er erVar, fw fwVar) {
        bn[] bnVarArrD;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PathUtil.extractSteps()");
        try {
            for (as asVar : asVarArr) {
                com.google.android.libraries.navigation.internal.ya.ar.q(asVar);
            }
            nk it = erVar.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.ya.ar.q((cg) it.next());
            }
            com.google.android.libraries.navigation.internal.ya.ar.a(asVarArr.length == erVar.size() + (-1));
            if (akVar.e() > 0) {
                at atVarA = at.a();
                int i7 = 0;
                loop2: while (true) {
                    if (i7 >= asVarArr.length) {
                        bnVarArrD = atVarA.d();
                        break;
                    }
                    as asVar2 = asVarArr[i7];
                    i7++;
                    cg cgVar = (cg) erVar.get(i7);
                    atVarA.c();
                    for (int i8 = 0; i8 < asVar2.a(); i8++) {
                        if (!f(asVar2.b(i8), atVarA, akVar, cgVar, fwVar)) {
                            bnVarArrD = new bn[0];
                            break loop2;
                        }
                    }
                }
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) f20938a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(66)).p("polyline should have at least one vertex.");
                bnVarArrD = new bn[0];
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return bnVarArrD;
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

    public static boolean f(bp bpVar, at atVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar, cg cgVar, fw fwVar) {
        int i7;
        int iA = bpVar.a();
        int size = atVar.f20936c;
        for (int i8 = 0; i8 < iA; i8++) {
            ht htVarE = bpVar.e(i8);
            int i9 = (htVarE.f14084b & 8192) != 0 ? htVarE.f14101s : -1;
            if (i9 < 0 || i9 >= akVar.e()) {
                ((com.google.android.libraries.navigation.internal.ye.h) f20938a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(65)).t("compact_polyline_vertex_offset %d out of range [0..%d)", i9, akVar.e());
                return false;
            }
            com.google.android.libraries.navigation.internal.ya.ao aoVarB = b(akVar, i9);
            bm bmVarA = bw.a(htVarE, size, akVar.j(i9), cgVar);
            bmVarA.f21013g = atVar.f20934a.size();
            bmVarA.f21014h = i9;
            bmVarA.f21019m = atVar.f20935b;
            bmVarA.f21021o = ((Float) aoVarB.f39444a).floatValue();
            bmVarA.f21022p = ((Float) aoVarB.f39445b).floatValue();
            bmVarA.f21030x = bpVar;
            d(bmVarA, atVar.f20937d);
            if (fwVar != null && fwVar.equals(fw.TURN_BY_TURN_STEPS) && i8 == iA - 1) {
                id idVar = htVarE.f14086d;
                if (idVar == null) {
                    idVar = id.f14135a;
                }
                com.google.android.libraries.navigation.internal.aco.bm bmVar = idVar.f14140e;
                if (bmVar == null) {
                    bmVar = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
                }
                if (bmVar.f13468c == 0) {
                    bmVarA.f21007a = com.google.android.libraries.navigation.internal.zp.l.DESTINATION;
                }
            }
            bn bnVar = new bn(bmVarA);
            size += bnVar.A.size();
            atVar.f20934a.add(bnVar);
            id idVar2 = bmVarA.f21029w;
            atVar.f20937d = idVar2;
            if (idVar2 == null) {
                i7 = 0;
            } else {
                com.google.android.libraries.navigation.internal.aco.bm bmVar2 = idVar2.f14140e;
                if (bmVar2 == null) {
                    bmVar2 = com.google.android.libraries.navigation.internal.aco.bm.f13465a;
                }
                i7 = bmVar2.f13468c;
            }
            atVar.f20935b += i7;
        }
        atVar.f20936c = size;
        return true;
    }
}
