package com.google.android.libraries.navigation.internal.py;

import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.acg.au;
import com.google.android.libraries.navigation.internal.acg.av;
import com.google.android.libraries.navigation.internal.acg.ax;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class u implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ w f33005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ v f33006b;

    public u(v vVar, w wVar) {
        this.f33005a = wVar;
        this.f33006b = vVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        if (oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25214b) || oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25216d) || oVar.equals(com.google.android.libraries.navigation.internal.gs.o.f25223k)) {
            bz bzVar = ((com.google.android.libraries.navigation.internal.acg.aj) iVar.f25156a).f12583c;
        }
        this.f33006b.d(this.f33005a, oVar);
        v vVar = this.f33006b;
        com.google.android.libraries.navigation.internal.pv.a.a(vVar.f33010c, v.a(this.f33005a), iVar, oVar.e());
        v vVar2 = this.f33006b;
        vVar2.f33008a.add(oVar.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        ax axVar = (ax) obj;
        new ArrayList();
        try {
            w wVar = this.f33005a;
            ar.g(axVar.f12674b.size() == ((aa) wVar).f32957a.size(), "The received painted region list does not contain same number of painted regions as expected. Expected: (%s) Received: (%s)", ((aa) wVar).f32957a.size(), axVar.f12674b.size());
            ArrayList<ao> arrayList = new ArrayList();
            for (int i7 = 0; i7 < axVar.f12674b.size(); i7++) {
                av avVar = (av) axVar.f12674b.get(i7);
                int iB = au.b(avVar.f12663c);
                if (iB == 0) {
                    iB = au.f12651a;
                }
                int i8 = iB;
                if (i8 == au.f12653c || i8 == au.f12654d) {
                    int iB2 = au.b(avVar.f12663c);
                    if (iB2 == 0) {
                        iB2 = au.f12651a;
                    }
                    au.a(iB2);
                    if (iB2 == 0) {
                        throw null;
                    }
                    ((aa) wVar).f32957a.get(i7);
                }
                com.google.android.libraries.navigation.internal.acg.aj ajVar = ((aa) wVar).f32958b;
                if (ajVar == null) {
                    throw new IllegalArgumentException("A paint request template not found for given tile type: ".concat(String.valueOf(((aa) wVar).f32962f.name())));
                }
                arrayList.add(new ao((z) ((aa) wVar).f32957a.get(i7), new ab(avVar, i8, ((aa) wVar).f32961e, ((aa) wVar).f32960d, er.o(ajVar.f12590j))));
            }
            v vVar = this.f33006b;
            for (ao aoVar : arrayList) {
                z zVar = (z) aoVar.f39444a;
                final ab abVar = (ab) aoVar.f39445b;
                Iterator it = vVar.b(zVar.h()).iterator();
                while (it.hasNext()) {
                    final com.google.android.libraries.navigation.internal.qd.t tVar = (com.google.android.libraries.navigation.internal.qd.t) ((z) it.next()).c();
                    tVar.f33586b.f33254l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.s
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            tVar.b(abVar);
                        }
                    });
                }
            }
            v vVar2 = this.f33006b;
            w wVar2 = this.f33005a;
            com.google.android.libraries.navigation.internal.kc.a aVar = vVar2.f33010c;
            an anVarA = v.a(wVar2);
            com.google.android.libraries.navigation.internal.kd.ao aoVar2 = com.google.android.libraries.navigation.internal.kd.ao.SUCCESS;
            com.google.android.libraries.navigation.internal.pv.a.a(aVar, anVarA, iVar, aoVar2);
            this.f33006b.f33008a.add(aoVar2);
        } catch (IllegalArgumentException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1067)).p("Received error in parsing the Paint tile response. Error:");
            v vVar3 = this.f33006b;
            w wVar3 = this.f33005a;
            com.google.android.libraries.navigation.internal.gs.o oVarB = com.google.android.libraries.navigation.internal.gs.o.b(e7);
            vVar3.d(wVar3, oVarB);
            com.google.android.libraries.navigation.internal.pv.a.a(this.f33006b.f33010c, v.a(this.f33005a), iVar, oVarB.e());
            this.f33006b.f33008a.add(oVarB.e());
        }
    }
}
