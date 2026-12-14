package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.al;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f32957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.aj f32958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f32959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f32960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f32961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final an f32962f;

    /* JADX WARN: Code duplicated, block: B:16:0x005e A[EDGE_INSN: B:16:0x005e->B:32:0x00a2 BREAK  A[LOOP:1: B:24:0x0084->B:50:0x0084]] */
    public aa(List list, er erVar, y yVar, com.google.android.libraries.navigation.internal.gf.a aVar) {
        com.google.android.libraries.navigation.internal.acg.aj ajVar;
        al alVar;
        al alVar2;
        an anVarB;
        ar.b(!list.isEmpty(), "No tile requests specified when creating a batch request");
        this.f32957a = er.o(list);
        this.f32959c = erVar;
        an anVarD = ((z) list.get(0)).d();
        this.f32962f = anVarD;
        com.google.android.libraries.navigation.internal.acg.ar arVar = ((com.google.android.libraries.navigation.internal.nv.p) yVar.f33019a.a()).f().f12561c;
        Iterator it = (arVar == null ? com.google.android.libraries.navigation.internal.acg.ar.f12640a : arVar).f12643c.iterator();
        do {
            ajVar = null;
            if (!it.hasNext()) {
                alVar = null;
                break;
            }
            alVar = (al) it.next();
            anVarB = an.b(alVar.f12596c);
            if (anVarB == null) {
                anVarB = an.UNKNOWN;
            }
        } while (anVarB != anVarD);
        String str = ((com.google.android.libraries.navigation.internal.ps.b) yVar.f33020b).f32489d;
        if (str == null) {
            alVar2 = null;
            break;
        }
        Set set = (Set) ((com.google.android.libraries.navigation.internal.nv.p) yVar.f33019a.a()).d().f29659b.get(str);
        ArrayList arrayList = set == null ? null : new ArrayList(set);
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    alVar2 = null;
                    break;
                }
                alVar2 = (al) it2.next();
                an anVarB2 = an.b(alVar2.f12596c);
                if ((anVarB2 == null ? an.UNKNOWN : anVarB2) == anVarD && (alVar2.f12595b & 2) != 0) {
                    break;
                }
            }
        } else {
            alVar2 = null;
            break;
        }
        alVar = alVar2 != null ? alVar2 : alVar;
        if (alVar != null && (ajVar = alVar.f12597d) == null) {
            ajVar = com.google.android.libraries.navigation.internal.acg.aj.f12580a;
        }
        this.f32958b = ajVar;
        this.f32960d = Locale.getDefault().toLanguageTag();
        this.f32961e = aVar.a();
    }
}
