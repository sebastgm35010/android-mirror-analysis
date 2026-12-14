package com.google.android.libraries.navigation.internal.eh;

import android.content.Context;
import com.google.android.libraries.navigation.internal.abd.ev;
import com.google.android.libraries.navigation.internal.abd.ex;
import com.google.android.libraries.navigation.internal.abd.ez;
import com.google.android.libraries.navigation.internal.abd.fa;
import com.google.android.libraries.navigation.internal.adz.i;
import com.google.android.libraries.navigation.internal.eg.h;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.t;
import com.google.android.libraries.navigation.internal.tz.o;
import com.google.android.libraries.navigation.internal.tz.p;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f23905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public er f23906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f23908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f23909e;

    public interface a {
        b a(c cVar, boolean z6, h hVar, Context context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(c cVar, boolean z6, h hVar, Context context, o oVar, com.google.android.libraries.navigation.internal.gk.d dVar) {
        ab abVarC;
        this.f23905a = cVar;
        this.f23908d = oVar;
        this.f23909e = hVar;
        this.f23907c = context.getString(com.google.android.libraries.navigation.internal.ef.h.aZ);
        em emVar = new em();
        er erVarE = hVar.e(dVar.u().f());
        int size = erVarE.size();
        for (int i7 = 0; i7 < size; i7++) {
            final fa faVar = (fa) erVarE.get(i7);
            h hVar2 = this.f23909e;
            int iA = ev.a(faVar.f10335h);
            Integer numM = hVar2.m(iA == 0 ? ev.f10285a : iA);
            p pVarA = null;
            t tVarM = numM == null ? null : j.m(numM.intValue());
            ez ezVarB = ez.b(faVar.f10330c);
            switch ((ezVarB == null ? ez.UNKNOWN_USER_INCIDENT_TYPE : ezVarB).ordinal()) {
                case 1:
                    abVarC = ab.c(i.f15880k);
                    break;
                case 2:
                    abVarC = ab.c(i.f15884o);
                    break;
                case 3:
                    abVarC = ab.c(i.f15888s);
                    break;
                case 4:
                    abVarC = ab.c(i.f15885p);
                    break;
                case 5:
                    abVarC = ab.c(i.f15879j);
                    break;
                case 6:
                    abVarC = ab.c(i.f15886q);
                    break;
                case 7:
                    abVarC = ab.c(i.f15893x);
                    break;
                case 8:
                    abVarC = ab.c(i.f15890u);
                    break;
                case 9:
                case 11:
                case 12:
                default:
                    abVarC = null;
                    break;
                case 10:
                    abVarC = ab.c(i.f15892w);
                    break;
            }
            if (tVarM != null && abVarC != null) {
                o oVar2 = this.f23908d;
                h hVar3 = this.f23909e;
                com.google.android.libraries.navigation.internal.eg.c cVar2 = new com.google.android.libraries.navigation.internal.eg.c(hVar3, hVar3.d(faVar));
                p.a aVar = new p.a() { // from class: com.google.android.libraries.navigation.internal.eh.a
                    @Override // com.google.android.libraries.navigation.internal.tz.p.a
                    public final void a() {
                        this.f23903a.f23905a.a(faVar);
                    }
                };
                ex exVarB = ex.b(faVar.f10334g);
                cVar2.b(exVarB == null ? ex.UNKNOWN_SEVERITY : exVarB);
                pVarA = oVar2.a(cVar2, tVarM, aVar, abVarC);
            }
            if (pVarA != null) {
                emVar.h(pVarA);
            }
        }
        this.f23906b = emVar.g();
    }
}
