package com.google.android.libraries.navigation.internal.ea;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.ow.di;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f23572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f23573b;

    public o(p pVar, z zVar) {
        this.f23572a = pVar;
        this.f23573b = zVar;
    }

    final h a() {
        z zVar = this.f23573b;
        zVar.e();
        com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) zVar.f23613a.f29669b).l(ed.f11866a, jn.WORLD_ENCODING_LAT_LNG_E7);
        abVarL.p();
        return new h(new com.google.android.libraries.navigation.internal.nt.d(abVarL));
    }

    final h b() {
        p pVar = this.f23572a;
        int i7 = pVar.f23585l;
        int i8 = pVar.f23582i;
        int i9 = pVar.f23584k;
        int i10 = pVar.f23586m;
        int i11 = pVar.f23587n;
        z zVar = this.f23573b;
        zVar.e();
        com.google.android.libraries.navigation.internal.nt.c cVarG = com.google.android.libraries.navigation.internal.nt.c.g((an) zVar.f23614b.a(i9));
        return new h(new com.google.android.libraries.navigation.internal.nt.d(((di) zVar.f23613a.f29669b).l((ed) zVar.b(cVarG, zVar.f23614b, com.google.android.libraries.navigation.internal.ed.d.f23735a, i7, i8, i9, i10, i11), jn.WORLD_ENCODING_LAT_LNG_E7)));
    }

    final m c(n nVar) {
        int iA = nVar.a(this.f23572a);
        z zVar = this.f23573b;
        x xVarA = zVar.a(iA);
        return new m(zVar.f23613a.f29668a, nVar.f23570g, xVarA.f23611a, zVar.i(xVarA, nVar.f23571h), nVar);
    }

    final void d(h hVar) {
        p pVar = this.f23572a;
        int i7 = pVar.f23585l;
        int i8 = pVar.f23582i;
        int i9 = pVar.f23584k;
        int i10 = pVar.f23586m;
        int i11 = pVar.f23587n;
        z zVar = this.f23573b;
        zVar.e();
        com.google.android.libraries.navigation.internal.nt.c cVarG = com.google.android.libraries.navigation.internal.nt.c.g((an) zVar.f23614b.a(i9));
        hVar.c(new com.google.android.libraries.navigation.internal.nt.d(((di) zVar.f23613a.f29669b).l((ed) zVar.b(cVarG, zVar.f23614b, com.google.android.libraries.navigation.internal.ed.d.f23735a, i7, i8, i9, i10, i11), jn.WORLD_ENCODING_LAT_LNG_E7)));
    }

    final void e(m mVar) {
        this.f23573b.d(mVar, mVar.f23562f.a(this.f23572a));
    }

    final void f(String str, h hVar) {
        p pVar = this.f23572a;
        int i7 = pVar.f23581h;
        int i8 = pVar.f23582i;
        int i9 = pVar.f23583j;
        z zVar = this.f23573b;
        zVar.e();
        com.google.android.libraries.navigation.internal.nt.c cVarG = com.google.android.libraries.navigation.internal.nt.c.g((an) zVar.f23614b.a(i9));
        ag agVar = zVar.f23613a.f29669b;
        v vVar = zVar.f23614b;
        Object objB = vVar.b(i7, i8);
        Object objA = vVar.a(i9);
        dw dwVarC = cVarG.c();
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar = (ed) dwVarC.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 32768;
        edVar.f11880n = c.a(5);
        dq dqVarB = cVarG.b(objA);
        Cdo cdoA = cVarG.a(objB);
        if (!cdoA.f15117b.G()) {
            cdoA.x();
        }
        dp dpVar = (dp) cdoA.f15117b;
        dp dpVar2 = dp.f11800a;
        dpVar.f11802b |= 1;
        dpVar.f11803c = str;
        dqVarB.d(cdoA);
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar3 = (ed) dwVarC.f15117b;
        dt dtVar = (dt) dqVarB.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.BOTTOM;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        dVar.f11760d = bVar.f11546j;
        dVar.f11758b |= 2;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar4 = (ed) dwVarC.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        dVar2.getClass();
        edVar4.f11871e = dVar2;
        edVar4.f11868b |= 8;
        if (!dwVarC.f15117b.G()) {
            dwVarC.x();
        }
        ed edVar5 = (ed) dwVarC.f15117b;
        edVar5.f11868b |= 128;
        edVar5.f11874h = 3;
        bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        com.google.android.libraries.navigation.internal.acj.v vVar2 = (com.google.android.libraries.navigation.internal.acj.v) com.google.android.libraries.navigation.internal.acj.x.f13031a.q();
        if (!vVar2.f15117b.G()) {
            vVar2.x();
        }
        com.google.android.libraries.navigation.internal.acj.x.c((com.google.android.libraries.navigation.internal.acj.x) vVar2.f15117b);
        dwVarC.E(bhVar, (com.google.android.libraries.navigation.internal.acj.x) vVar2.v());
        hVar.c(new com.google.android.libraries.navigation.internal.nt.d(((di) agVar).l((ed) cVarG.e(), jn.WORLD_ENCODING_LAT_LNG_E7)));
    }
}
