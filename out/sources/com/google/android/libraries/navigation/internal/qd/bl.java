package com.google.android.libraries.navigation.internal.qd;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ez f33405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.za.e f33407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ez f33408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.c f33410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f33411g = new HashMap();

    public bl(com.google.android.libraries.navigation.internal.acg.d dVar) {
        int iN;
        com.google.android.libraries.navigation.internal.acg.c cVarB = com.google.android.libraries.navigation.internal.acg.c.b(dVar.f12807d);
        this.f33410f = cVarB == null ? com.google.android.libraries.navigation.internal.acg.c.MULTIZOOM_STYLE_TABLE : cVarB;
        EnumMap enumMap = new EnumMap(com.google.android.libraries.navigation.internal.ps.aq.class);
        for (int i7 = 0; i7 < dVar.f12806c.size(); i7++) {
            com.google.android.libraries.navigation.internal.acg.bp bpVar = (com.google.android.libraries.navigation.internal.acg.bp) dVar.f12806c.get(i7);
            com.google.android.libraries.navigation.internal.acg.bo boVarB = com.google.android.libraries.navigation.internal.acg.bo.b(bpVar.f12748c);
            int i8 = (boVarB == null ? com.google.android.libraries.navigation.internal.acg.bo.UNKNOWN : boVarB).Y;
            com.google.android.libraries.navigation.internal.ps.aq[] aqVarArr = bn.f33420a;
            int length = aqVarArr.length;
            com.google.android.libraries.navigation.internal.ps.aq aqVar = aqVarArr[i8];
            if (aqVar != null && (bpVar.f12747b & 2) != 0) {
                com.google.android.libraries.navigation.internal.ya.ar.q(aqVar);
                enumMap.put(aqVar, bpVar.f12749d);
            }
        }
        this.f33405a = jy.b(enumMap);
        this.f33406b = dVar.f12808e;
        com.google.android.libraries.navigation.internal.acg.l lVar = dVar.f12809f;
        com.google.android.libraries.navigation.internal.adh.bq bqVar = (lVar == null ? com.google.android.libraries.navigation.internal.acg.l.f12846a : lVar).f12848b;
        com.google.android.libraries.navigation.internal.za.e eVar = com.google.android.libraries.navigation.internal.za.e.f42210a;
        this.f33407c = bqVar.isEmpty() ? com.google.android.libraries.navigation.internal.za.e.f42210a : new com.google.android.libraries.navigation.internal.za.e(com.google.android.libraries.navigation.internal.za.i.f(bqVar));
        if (dVar.G()) {
            iN = dVar.n();
        } else {
            iN = dVar.ak;
            if (iN == 0) {
                iN = dVar.n();
                dVar.ak = iN;
            }
        }
        this.f33409e = iN;
        ev evVar = new ev();
        com.google.android.libraries.navigation.internal.acg.l lVar2 = dVar.f12809f;
        for (com.google.android.libraries.navigation.internal.acg.j jVar : (lVar2 == null ? com.google.android.libraries.navigation.internal.acg.l.f12846a : lVar2).f12849c) {
            evVar.e(Integer.valueOf(jVar.f12844c), Integer.valueOf(jVar.f12845d));
        }
        this.f33408d = evVar.d();
    }
}
