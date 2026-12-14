package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.aco.ik;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class be {
    public static void a(Map map, int i7, bg bgVar) {
        Integer numValueOf = Integer.valueOf(i7);
        if (!map.containsKey(numValueOf)) {
            map.put(numValueOf, bgVar);
            return;
        }
        bg bgVar2 = (bg) map.get(numValueOf);
        com.google.android.libraries.navigation.internal.ya.ar.q(bgVar2);
        f fVar = (f) bgVar;
        com.google.android.libraries.navigation.internal.ya.an anVarA = fVar.f21810a.a(bgVar2.a());
        if (fVar.f21810a.g() && bgVar2.a().g()) {
            Object objC = fVar.f21810a.c();
            ik ikVar = ik.UNKNOWN_STYLE;
            if (objC != ikVar) {
                anVarA = fVar.f21810a;
            } else if (bgVar2.a().c() != ikVar) {
                anVarA = bgVar2.a();
            }
        }
        ev evVarC = fVar.f21811b;
        if (evVarC == null) {
            evVarC = bgVar2.c();
        }
        if (fVar.f21811b != null && bgVar2.c() != null) {
            ev evVar = fVar.f21811b;
            ev evVar2 = ev.LEGEND_STYLE_UNDEFINED;
            if (evVar != evVar2) {
                evVarC = evVar;
            } else if (bgVar2.c() != evVar2) {
                evVarC = bgVar2.c();
            }
        }
        ev evVarB = fVar.f21812c;
        if (evVarB == null) {
            evVarB = bgVar2.b();
        }
        e eVar = new e();
        eVar.b(anVarA);
        eVar.f21807a = evVarC;
        eVar.f21808b = evVarB;
        map.put(numValueOf, eVar.a());
    }
}
