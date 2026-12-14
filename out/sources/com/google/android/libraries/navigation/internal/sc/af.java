package com.google.android.libraries.navigation.internal.sc;

import android.content.Context;
import com.google.android.libraries.navigation.internal.acn.bc;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.gy;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.im;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in f35157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final in f35158b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final in f35159g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f35160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f35161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bx.c f35162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35163f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f35164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f35165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gf.a f35166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.su.e f35167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bl.q f35168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vt.a f35169m;

    static {
        in inVar = in.f17230a;
        im imVar = (im) inVar.q();
        int i7 = bc.f13231c;
        if (!imVar.f15117b.G()) {
            imVar.x();
        }
        in inVar2 = (in) imVar.f15117b;
        if (i7 == 0) {
            throw null;
        }
        inVar2.f17233c = i7;
        inVar2.f17232b |= 1;
        f35159g = (in) imVar.v();
        im imVar2 = (im) inVar.q();
        int i8 = bc.f13235g;
        if (!imVar2.f15117b.G()) {
            imVar2.x();
        }
        in inVar3 = (in) imVar2.f15117b;
        if (i8 == 0) {
            throw null;
        }
        inVar3.f17233c = i8;
        inVar3.f17232b |= 1;
        f35157a = (in) imVar2.v();
        im imVar3 = (im) inVar.q();
        int i9 = bc.f13236h;
        if (!imVar3.f15117b.G()) {
            imVar3.x();
        }
        in inVar4 = (in) imVar3.f15117b;
        if (i9 == 0) {
            throw null;
        }
        inVar4.f17233c = i9;
        inVar4.f17232b |= 1;
        f35158b = (in) imVar3.v();
    }

    public af(com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.su.e eVar, o oVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gf.a aVar3, com.google.android.libraries.navigation.internal.bx.c cVar, com.google.android.libraries.navigation.internal.bl.q qVar, com.google.android.libraries.navigation.internal.vt.a aVar4) {
        this.f35160c = bVar;
        this.f35165i = aVar;
        this.f35164h = aVar2;
        this.f35167k = eVar;
        this.f35161d = oVar;
        this.f35166j = aVar3;
        this.f35162e = cVar;
        this.f35163f = dVar.x(com.google.android.libraries.navigation.internal.hi.y.cg, false);
        this.f35168l = qVar;
        this.f35169m = aVar4;
    }

    public static boolean e(com.google.android.libraries.navigation.internal.di.o oVar) {
        if (oVar == null) {
            return true;
        }
        if (oVar.n().f22728b) {
            return false;
        }
        return !oVar.s() || oVar.f22706d > 50.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.bv.a a(com.google.android.libraries.navigation.internal.di.o oVar, bd bdVar, hv hvVar, com.google.android.libraries.navigation.internal.acr.s sVar, boolean z6, bm.a aVar, boolean z7) {
        cg cgVarM = cg.M(null, oVar.p());
        com.google.android.libraries.navigation.internal.bv.a aVar2 = new com.google.android.libraries.navigation.internal.bv.a();
        aVar2.f21307d = com.google.android.libraries.navigation.internal.sw.a.a(oVar);
        aVar2.f21308e = oVar.r();
        aVar2.f21310g = z6;
        aVar2.f21309f = aVar;
        jy jyVar = hvVar.f17150f;
        if (jyVar == null) {
            jyVar = jy.f14297a;
        }
        com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(jyVar.f14300c);
        if (alVarB == null) {
            alVarB = com.google.android.libraries.navigation.internal.acv.al.MIXED;
        }
        aVar2.f21304a = this.f35162e.a(hvVar, alVarB).a();
        aVar2.f21312i = null;
        aVar2.b(cgVarM);
        com.google.android.libraries.navigation.internal.acv.c cVar = (com.google.android.libraries.navigation.internal.acv.c) com.google.android.libraries.navigation.internal.acv.h.f14831a.q();
        int i7 = com.google.android.libraries.navigation.internal.acv.e.f14795e;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        bi biVar = cVar.f15117b;
        com.google.android.libraries.navigation.internal.acv.h hVar = (com.google.android.libraries.navigation.internal.acv.h) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        hVar.f14834c = i8;
        hVar.f14833b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.acv.g.f14809e;
        if (!biVar.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.acv.h hVar2 = (com.google.android.libraries.navigation.internal.acv.h) cVar.f15117b;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        hVar2.f14835d = i10;
        hVar2.f14833b |= 2;
        aVar2.f21306c = (com.google.android.libraries.navigation.internal.acv.h) cVar.v();
        aVar2.f21311h = z7;
        er erVarF = bdVar.F();
        for (int i11 = 1; i11 < erVarF.size(); i11++) {
            aVar2.b((cg) erVarF.get(i11));
        }
        return aVar2;
    }

    public final bh b(com.google.android.libraries.navigation.internal.di.o oVar, bd bdVar, eh ehVar, Context context, com.google.android.libraries.navigation.internal.adh.x xVar, com.google.android.libraries.navigation.internal.adh.x xVar2) {
        id idVarF = f(oVar, bdVar, xVar, xVar2, false, null, null);
        er erVarR = er.r((com.google.android.libraries.navigation.internal.fb.a) this.f35165i.a(), (com.google.android.libraries.navigation.internal.fb.a) this.f35164h.a());
        com.google.android.libraries.navigation.internal.abn.b bVarA = com.google.android.libraries.navigation.internal.fa.s.a(this.f35166j, oVar, null);
        cg[] cgVarArr = (cg[]) ae.a(idVarF, context).toArray(new cg[0]);
        com.google.android.libraries.navigation.internal.su.e eVar = this.f35167k;
        com.google.android.libraries.navigation.internal.mb.b bVar = eVar.f36179b;
        return eVar.a(erVarR, ehVar, bVarA, idVarF, bdVar.f20975c, bdVar.f20976d, cgVarArr, e(oVar), bVar.g().toEpochMilli());
    }

    public final bm.a c() {
        return com.google.android.libraries.navigation.internal.hw.c.e(this.f35169m);
    }

    public final id d(com.google.android.libraries.navigation.internal.bv.b bVar, in inVar, hx hxVar) {
        er erVarQ = er.q(gy.SVG_INCIDENT_LIGHT);
        er erVar = lr.f40142a;
        return this.f35168l.a(bVar, inVar, erVarQ, hxVar, false, false);
    }

    public final id f(com.google.android.libraries.navigation.internal.di.o oVar, bd bdVar, com.google.android.libraries.navigation.internal.adh.x xVar, com.google.android.libraries.navigation.internal.adh.x xVar2, boolean z6, EnumMap enumMap, hx hxVar) {
        com.google.android.libraries.navigation.internal.bx.b bVarA = this.f35162e.a(bdVar.N, bdVar.f20980h);
        bVarA.b(xVar);
        bVarA.f21420a = xVar2;
        bVarA.f21422c = enumMap;
        com.google.android.libraries.navigation.internal.bv.a aVarA = a(oVar, bdVar, bVarA.a(), null, z6, c(), this.f35163f);
        bdVar.f20987o.size();
        return d(aVarA.a(), f35159g, hxVar);
    }
}
