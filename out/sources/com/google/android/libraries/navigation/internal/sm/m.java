package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yv.ad;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.ee;
import com.google.android.libraries.navigation.internal.yv.eg;
import com.google.android.libraries.navigation.internal.yv.eh;
import com.google.android.libraries.navigation.internal.yv.ey;
import com.google.android.libraries.navigation.internal.yv.ez;
import com.google.android.libraries.navigation.internal.yv.fg;
import com.google.android.libraries.navigation.internal.yv.fh;

/* JADX INFO: loaded from: classes4.dex */
final class m implements com.google.android.libraries.navigation.internal.rc.s, com.google.android.libraries.navigation.internal.rc.o, com.google.android.libraries.navigation.internal.rc.t, com.google.android.libraries.navigation.internal.rc.w, com.google.android.libraries.navigation.internal.rc.u, com.google.android.libraries.navigation.internal.rc.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f35774a;

    public m(p pVar) {
        this.f35774a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.j
    public final void a(com.google.android.libraries.navigation.internal.sn.m mVar) {
        p pVar = this.f35774a;
        boolean zF = pVar.f35788e.f(mVar);
        if (pVar.i("onRouteCompletedSuccessfully")) {
            com.google.android.libraries.navigation.internal.yv.ac acVar = (com.google.android.libraries.navigation.internal.yv.ac) ad.f41445a.q();
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            ad adVar = (ad) acVar.v();
            adVar.getClass();
            cxVar.f41665d = adVar;
            cxVar.f41664c = 17;
            this.f35774a.f35787d.c(cvVar);
        }
        this.f35774a.f35787d.f(zF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
    
        if (r8 == 4) goto L97;
     */
    @Override // com.google.android.libraries.navigation.internal.rc.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void av(com.google.android.libraries.navigation.internal.sn.m r18, int r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.sm.m.av(com.google.android.libraries.navigation.internal.sn.m, int, boolean):void");
    }

    @Override // com.google.android.libraries.navigation.internal.rc.s
    public final void b(int i7) {
        ap.NAVIGATION_INTERNAL.f();
        if (this.f35774a.i("onRerouteRequested")) {
            ee eeVar = (ee) eh.f41776a.q();
            if (i7 == 4) {
                int i8 = eg.f41772a;
                if (!eeVar.f15117b.G()) {
                    eeVar.x();
                }
                eh ehVar = (eh) eeVar.f15117b;
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                ehVar.f41779c = i9;
                ehVar.f41778b |= 1;
            } else if (i7 == 2) {
                int i10 = eg.f41773b;
                if (!eeVar.f15117b.G()) {
                    eeVar.x();
                }
                eh ehVar2 = (eh) eeVar.f15117b;
                int i11 = i10 - 1;
                if (i10 == 0) {
                    throw null;
                }
                ehVar2.f41779c = i11;
                ehVar2.f41778b |= 1;
            } else {
                int i12 = eg.f41774c;
                if (!eeVar.f15117b.G()) {
                    eeVar.x();
                }
                eh ehVar3 = (eh) eeVar.f15117b;
                int i13 = i12 - 1;
                if (i12 == 0) {
                    throw null;
                }
                ehVar3.f41779c = i13;
                ehVar3.f41778b |= 1;
            }
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            eh ehVar4 = (eh) eeVar.v();
            ehVar4.getClass();
            cxVar.f41665d = ehVar4;
            cxVar.f41664c = 14;
            this.f35774a.f35787d.c(cvVar);
        }
        this.f35774a.f35787d.f(false);
    }

    @Override // com.google.android.libraries.navigation.internal.rc.t
    public final void c(com.google.android.libraries.navigation.internal.sn.m mVar, boolean z6) {
        ap.NAVIGATION_INTERNAL.f();
        bn bnVar = mVar.c().f34055c;
        p pVar = this.f35774a;
        boolean zF = pVar.f35788e.f(mVar);
        if (pVar.i("onStepChanged") && bnVar != null) {
            int i7 = mVar.c().f34061i - mVar.c().f34058f;
            ey eyVar = (ey) ez.f41842a.q();
            if (!eyVar.f15117b.G()) {
                eyVar.x();
            }
            ez ezVar = (ez) eyVar.f15117b;
            ezVar.f41844b |= 1;
            ezVar.f41845c = z6;
            ez ezVar2 = (ez) eyVar.v();
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            ezVar2.getClass();
            cxVar.f41665d = ezVar2;
            cxVar.f41664c = 8;
            p pVar2 = this.f35774a;
            pVar2.f35787d.d(cvVar, null, pVar2.g(i7), null, null);
        }
        this.f35774a.f35787d.f(zF);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0083  */
    /* JADX WARN: Code duplicated, block: B:22:0x0099  */
    /* JADX WARN: Code duplicated, block: B:25:0x00af  */
    @Override // com.google.android.libraries.navigation.internal.rc.u
    public final void d(com.google.android.libraries.navigation.internal.sn.m mVar) {
        n nVarA;
        bi biVar;
        bi biVar2;
        boolean zF = this.f35774a.f35788e.f(mVar);
        int i7 = mVar.a().B;
        if (this.f35774a.i("onTrafficUpdated") && i7 >= 0 && (nVarA = this.f35774a.a(i7)) != null) {
            p pVar = this.f35774a;
            ac acVar = nVarA.f35776b;
            ac acVar2 = pVar.f35790g;
            int i8 = acVar2.f35710a;
            int i9 = acVar2.f35711b;
            acVar2.c(acVar);
            this.f35774a.f35789f.c(nVarA.f35777c);
            p pVar2 = this.f35774a;
            int i10 = pVar2.f35790g.f35710a;
            pVar2.f35788e.a();
            fg fgVar = (fg) fh.f41877a.q();
            if (!fgVar.f15117b.G()) {
                fgVar.x();
            }
            int i11 = nVarA.f35779e;
            fh fhVar = (fh) fgVar.f15117b;
            fhVar.f41879b |= 8;
            fhVar.f41883f = i7;
            p pVar3 = this.f35774a;
            ac acVar3 = pVar3.f35790g;
            if (acVar3.f35710a != i8) {
                if (!fgVar.f15117b.G()) {
                    fgVar.x();
                }
                biVar = fgVar.f15117b;
                fh fhVar2 = (fh) biVar;
                fhVar2.f41879b |= 1;
                fhVar2.f41880c = i8;
                if (!biVar.G()) {
                    fgVar.x();
                }
                biVar2 = fgVar.f15117b;
                fh fhVar3 = (fh) biVar2;
                fhVar3.f41879b |= 2;
                fhVar3.f41881d = i9;
                if (!biVar2.G()) {
                    fgVar.x();
                }
                fh fhVar4 = (fh) fgVar.f15117b;
                fhVar4.f41879b |= 4;
                fhVar4.f41882e = i11;
            } else if (acVar3.f35711b != i9 + 1 || pVar3.f35788e.a() != i11) {
                if (!fgVar.f15117b.G()) {
                    fgVar.x();
                }
                biVar = fgVar.f15117b;
                fh fhVar5 = (fh) biVar;
                fhVar5.f41879b |= 1;
                fhVar5.f41880c = i8;
                if (!biVar.G()) {
                    fgVar.x();
                }
                biVar2 = fgVar.f15117b;
                fh fhVar6 = (fh) biVar2;
                fhVar6.f41879b |= 2;
                fhVar6.f41881d = i9;
                if (!biVar2.G()) {
                    fgVar.x();
                }
                fh fhVar7 = (fh) fgVar.f15117b;
                fhVar7.f41879b |= 4;
                fhVar7.f41882e = i11;
            }
            cv cvVar = (cv) cx.f41661a.q();
            if (!cvVar.f15117b.G()) {
                cvVar.x();
            }
            cx cxVar = (cx) cvVar.f15117b;
            fh fhVar8 = (fh) fgVar.v();
            fhVar8.getClass();
            cxVar.f41665d = fhVar8;
            cxVar.f41664c = 10;
            this.f35774a.f35787d.c(cvVar);
        }
        this.f35774a.f35787d.f(zF);
        this.f35774a.f35799p = false;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.o
    public final void j(com.google.android.libraries.navigation.internal.sn.m mVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        ap.NAVIGATION_INTERNAL.f();
        this.f35774a.f35788e.b(oVar);
        p pVar = this.f35774a;
        pVar.d("onGuidanceProgressed", oVar, pVar.f35788e.f(mVar));
        this.f35774a.f35804u = mVar.c();
    }
}
