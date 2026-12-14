package com.google.android.libraries.navigation.internal.sh;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.yu.co;
import com.google.android.libraries.navigation.internal.yu.cp;

/* JADX INFO: loaded from: classes4.dex */
final class t implements com.google.android.libraries.navigation.internal.rc.j, com.google.android.libraries.navigation.internal.rc.o, com.google.android.libraries.navigation.internal.rc.s, com.google.android.libraries.navigation.internal.rc.t, com.google.android.libraries.navigation.internal.rc.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f35586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rg.b f35587b;

    public t(u uVar) {
        this.f35586a = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.j
    public final void a(com.google.android.libraries.navigation.internal.sn.m mVar) {
        this.f35586a.f35600m = true;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.w
    public final void av(com.google.android.libraries.navigation.internal.sn.m mVar, int i7, boolean z6) {
        if (z6) {
            this.f35586a.d(mVar.a(), mVar.c(), this.f35587b);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.s
    public final void b(int i7) {
        aa aaVar = this.f35586a.f35592e;
        if (aaVar == null || i7 != 2) {
            return;
        }
        aaVar.f35405b.c();
        z zVar = (z) aaVar.f35404a.aN(aaVar.f35406c);
        if (zVar != null) {
            zVar.c();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.t
    public final void c(com.google.android.libraries.navigation.internal.sn.m mVar, boolean z6) {
        bn bnVar;
        com.google.android.libraries.navigation.internal.di.o oVar;
        com.google.android.libraries.navigation.internal.rg.b bVarC = mVar.c();
        bd bdVar = bVarC.f34054b;
        bn bnVar2 = bVarC.f34055c;
        if (!z6) {
            this.f35586a.d(mVar.a(), mVar.c(), this.f35587b);
        }
        aj ajVar = this.f35586a.f35590c;
        if (ajVar == null || bnVar2 == null) {
            return;
        }
        if (bdVar == null || (bnVar = ajVar.f35445a) == null || bnVar2.N != bnVar || bnVar2.f21043k >= bdVar.f20983k.e() || (oVar = ajVar.f35448d) == null) {
            ajVar.f35449e = false;
        } else {
            boolean z7 = oVar.e(ajVar.f35445a.f21035c) <= 100.0f;
            if (ajVar.f35449e && z7) {
                bn bnVar3 = ajVar.f35445a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - ajVar.f35446b;
                int i7 = bnVar3.f21046n;
                co coVar = (co) cp.f41164a.q();
                if (!coVar.f15117b.G()) {
                    coVar.x();
                }
                bi biVar = coVar.f15117b;
                cp cpVar = (cp) biVar;
                cpVar.f41166b |= 1;
                cpVar.f41167c = i7;
                int i8 = ajVar.f35447c;
                if (i7 != i8) {
                    if (!biVar.G()) {
                        coVar.x();
                    }
                    cp cpVar2 = (cp) coVar.f15117b;
                    cpVar2.f41166b |= 2;
                    cpVar2.f41168d = i8;
                }
                if (!coVar.f15117b.G()) {
                    coVar.x();
                }
                bi biVar2 = coVar.f15117b;
                cp cpVar3 = (cp) biVar2;
                cpVar3.f41166b |= 4;
                cpVar3.f41169e = (int) (jElapsedRealtime / 1000);
                int i9 = bnVar3.f21044l;
                if (!biVar2.G()) {
                    coVar.x();
                }
                cp cpVar4 = (cp) coVar.f15117b;
                cpVar4.f41166b |= 8;
                cpVar4.f41170f = i9;
                ajVar.f35450f.add((cp) coVar.v());
            }
            ajVar.f35449e = false;
            if (z7 && bnVar2.f21044l >= 300) {
                double dA = bdVar.a(ajVar.f35445a.f21043k);
                double dI = ((double) bdVar.i()) - bdVar.a(bnVar2.f21043k);
                if (dA > 1000.0d && dI > 1000.0d) {
                    ajVar.f35449e = true;
                    bn bnVar4 = bnVar2.N;
                    ajVar.f35447c = (int) Math.round((bnVar4 != null ? bdVar.f(bdVar.a(bnVar4.f21043k)) : 0.0d) - bdVar.f(bdVar.a(bnVar2.f21043k)));
                    ajVar.f35446b = SystemClock.elapsedRealtime();
                }
            }
        }
        ajVar.f35445a = bnVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.o
    public final void j(com.google.android.libraries.navigation.internal.sn.m mVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        this.f35587b = mVar.c();
    }
}
