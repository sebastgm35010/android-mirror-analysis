package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.ji;
import com.google.android.libraries.navigation.internal.aco.jm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by[] f21095a;

    public ca(bd bdVar) {
        int i7;
        ji jiVar;
        boolean z6;
        com.google.android.libraries.navigation.internal.ya.ar.a(bdVar.f20980h.equals(com.google.android.libraries.navigation.internal.acv.al.TRANSIT));
        cb cbVar = bdVar.f20977e;
        int i8 = 0;
        com.google.android.libraries.navigation.internal.ya.ar.k(cbVar.f21097b.length == 1);
        as asVar = cbVar.f21097b[0];
        by[] byVarArr = new by[asVar.a()];
        int i9 = 0;
        while (i9 < asVar.a()) {
            bp bpVarB = asVar.b(i9);
            by byVar = null;
            if (bpVarB.j()) {
                ArrayList arrayList = new ArrayList();
                jm jmVarH = bpVarB.h();
                int iA = com.google.android.libraries.navigation.internal.hp.c.a(jmVarH.f14276e, -12417548);
                ji jiVar2 = jmVarH.f14274c;
                arrayList.add(jiVar2 == null ? ji.f14259a : jiVar2);
                arrayList.addAll(jmVarH.f14278g);
                ji jiVar3 = jmVarH.f14275d;
                arrayList.add(jiVar3 == null ? ji.f14259a : jiVar3);
                by byVar2 = new by();
                bz bzVarA = null;
                int i10 = i8;
                while (i10 < arrayList.size()) {
                    ji jiVar4 = (ji) arrayList.get(i10);
                    com.google.android.libraries.navigation.internal.acn.z zVar = jiVar4.f14263d;
                    zVar = zVar == null ? com.google.android.libraries.navigation.internal.acn.z.f13326a : zVar;
                    com.google.android.libraries.geo.mapcore.api.model.z zVarA = com.google.android.libraries.geo.mapcore.api.model.z.A(zVar.f13329c, zVar.f13330d);
                    ji jiVar5 = jiVar4;
                    List listAa = bdVar.aa(zVarA, zVarA.e() * 150.0d, bdVar.f20983k.e() - 1, 10);
                    if (listAa.isEmpty()) {
                        new bx(jiVar5);
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F('W')).p("Stop does not map to polyline");
                        i7 = i10;
                    } else if (bzVarA == null) {
                        i7 = i10;
                        bzVarA = byVar2.a(i10, (com.google.android.libraries.geo.mapcore.api.model.an) listAa.get(i8), arrayList.size(), bdVar, jiVar5, iA, 0.0f);
                    } else {
                        i7 = i10;
                        Iterator it = listAa.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                jiVar = jiVar5;
                                z6 = false;
                                break;
                            }
                            com.google.android.libraries.geo.mapcore.api.model.an anVar = (com.google.android.libraries.geo.mapcore.api.model.an) it.next();
                            double dB = bdVar.b(anVar);
                            jiVar = jiVar5;
                            if (dB > bzVarA.f21090c) {
                                bzVarA = byVar2.a(i7, anVar, arrayList.size(), bdVar, jiVar, iA, (float) (dB - bzVarA.f21090c));
                                z6 = true;
                                break;
                            }
                            jiVar5 = jiVar;
                        }
                        if (!z6) {
                            new bx(jiVar);
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F('V')).p("Stop maps to earlier position on polyline");
                        }
                    }
                    i10 = i7 + 1;
                    i8 = 0;
                }
                byVar = byVar2;
            }
            byVarArr[i9] = byVar;
            i9++;
            i8 = 0;
        }
        this.f21095a = byVarArr;
    }
}
