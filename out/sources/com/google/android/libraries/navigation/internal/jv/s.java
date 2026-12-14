package com.google.android.libraries.navigation.internal.jv;

import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.bf;
import com.google.android.libraries.navigation.internal.aef.bg;
import com.google.android.libraries.navigation.internal.aef.lb;
import com.google.android.libraries.navigation.internal.aef.lc;
import com.google.android.libraries.navigation.internal.aef.mj;
import com.google.android.libraries.navigation.internal.aef.mk;
import com.google.android.libraries.navigation.internal.aef.ml;
import com.google.android.libraries.navigation.internal.aef.mm;
import com.google.android.libraries.navigation.internal.ig.aa;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.ae;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.es;
import com.google.android.libraries.navigation.internal.yc.et;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ys.by;
import com.google.android.libraries.navigation.internal.ys.cb;
import com.google.android.libraries.navigation.internal.ys.cd;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yu.at;
import com.google.android.libraries.navigation.internal.yu.au;
import com.google.android.libraries.navigation.internal.yu.en;
import com.google.android.libraries.navigation.internal.yu.eo;
import com.google.android.libraries.navigation.internal.yu.ep;
import com.google.android.libraries.navigation.internal.yu.eq;
import j$.time.Duration;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final an f27060a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f27061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f27063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f27064g;

    public s(List list, an anVar, com.google.android.libraries.navigation.internal.mb.b bVar, long j7, com.google.android.libraries.navigation.internal.aff.a aVar, boolean z6) {
        super(bVar.c());
        this.f27061d = list;
        this.f27062e = aVar;
        this.f27060a = anVar;
        this.f27063f = j7;
        this.f27064g = z6;
    }

    private static ez w(List list) {
        ev evVar = new ev();
        for (int i7 = 0; i7 < list.size(); i7++) {
            evVar.e(Integer.valueOf(((com.google.android.libraries.navigation.internal.jw.i) list.get(i7)).f27139c), Integer.valueOf(i7));
        }
        return evVar.d();
    }

    private static void x(ml mlVar, Iterable iterable, Map map) {
        if (go.h(iterable)) {
            return;
        }
        cb cbVar = ((mm) mlVar.f15117b).f17616c;
        if (cbVar == null) {
            cbVar = cb.f40803a;
        }
        by byVar = (by) cb.f40803a.r(cbVar);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) map.get(Integer.valueOf(((com.google.android.libraries.navigation.internal.jw.i) it.next()).f27139c));
            ar.q(num);
            byVar.a(num.intValue());
        }
        cb cbVar2 = (cb) byVar.v();
        if (!mlVar.f15117b.G()) {
            mlVar.x();
        }
        mm mmVar = (mm) mlVar.f15117b;
        cbVar2.getClass();
        mmVar.f17616c = cbVar2;
        mmVar.f17615b |= 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.jv.g, com.google.android.libraries.navigation.internal.jv.c
    public final synchronized void b(lb lbVar) {
        try {
            super.b(lbVar);
            long j7 = this.f27063f;
            if (j7 != -1) {
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar = (lc) lbVar.f15117b;
                lc lcVar2 = lc.f17489a;
                lcVar.f17491b |= 1;
                lcVar.f17493d = j7;
            }
            es esVar = new es();
            for (com.google.android.libraries.navigation.internal.jw.i iVar : this.f27061d) {
                com.google.android.libraries.navigation.internal.ju.r rVar = iVar.f27140d;
                String strF = f();
                ar.q(strF);
                if (rVar.f(strF) && !rVar.g()) {
                    esVar.b(Integer.valueOf(rVar.d()), iVar);
                }
            }
            et etVarA = esVar.a();
            if (!this.f27064g) {
                ak akVarC = c();
                int i7 = com.google.android.libraries.navigation.internal.ys.p.aV.f40853a;
                if (!akVarC.f15117b.G()) {
                    akVarC.x();
                }
                al alVar = (al) akVarC.f15117b;
                al alVar2 = al.f13174a;
                alVar.f13176b |= 64;
                alVar.f13179e = i7;
                al alVar3 = (al) akVarC.v();
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar3 = (lc) lbVar.f15117b;
                lc lcVar4 = lc.f17489a;
                alVar3.getClass();
                lcVar3.f17495f = alVar3;
                lcVar3.f17491b |= 4;
                em emVar = new em();
                an anVar = this.f27060a;
                by byVarA = ae.a(anVar.g() ? (ab) anVar.c() : ab.c(com.google.android.libraries.navigation.internal.adz.k.f15918a), Duration.ZERO, 0);
                ez ezVarW = w(this.f27061d);
                for (int i8 = 0; i8 < this.f27061d.size(); i8++) {
                    com.google.android.libraries.navigation.internal.jw.i iVar2 = (com.google.android.libraries.navigation.internal.jw.i) this.f27061d.get(i8);
                    ml mlVarA = iVar2.a();
                    x(mlVarA, etVarA.c(Integer.valueOf(iVar2.f27139c)), ezVarW);
                    emVar.h((mm) mlVarA.v());
                    com.google.android.libraries.navigation.internal.ju.r rVar2 = iVar2.f27140d;
                    String strF2 = f();
                    ar.q(strF2);
                    if (!rVar2.f(strF2) || rVar2.g()) {
                        byVarA.a(i8);
                    }
                }
                cb cbVar = (cb) byVarA.v();
                ml mlVar = (ml) mm.f17613a.q();
                if (!mlVar.f15117b.G()) {
                    mlVar.x();
                }
                mm mmVar = (mm) mlVar.f15117b;
                cbVar.getClass();
                mmVar.f17616c = cbVar;
                mmVar.f17615b |= 1;
                emVar.h((mm) mlVar.v());
                er erVarG = emVar.g();
                if (!lbVar.f15117b.G()) {
                    lbVar.x();
                }
                lc lcVar5 = (lc) lbVar.f15117b;
                bz bzVar = lcVar5.f17496g;
                if (!bzVar.c()) {
                    lcVar5.f17496g = bi.y(bzVar);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(erVarG, lcVar5.f17496g);
                return;
            }
            ak akVarC2 = c();
            int i9 = com.google.android.libraries.navigation.internal.ys.p.aW.f40853a;
            if (!akVarC2.f15117b.G()) {
                akVarC2.x();
            }
            al alVar4 = (al) akVarC2.f15117b;
            al alVar5 = al.f13174a;
            alVar4.f13176b |= 64;
            alVar4.f13179e = i9;
            al alVar6 = (al) akVarC2.v();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar6 = (lc) lbVar.f15117b;
            lc lcVar7 = lc.f17489a;
            alVar6.getClass();
            lcVar6.f17495f = alVar6;
            lcVar6.f17491b |= 4;
            em emVar2 = new em();
            for (com.google.android.libraries.navigation.internal.jw.i iVar3 : this.f27061d) {
                com.google.android.libraries.navigation.internal.ju.r rVar3 = iVar3.f27140d;
                String strF3 = f();
                ar.q(strF3);
                if (!rVar3.f(strF3)) {
                    bf bfVar = (bf) bg.f16467a.q();
                    com.google.android.libraries.navigation.internal.ju.r rVar4 = iVar3.f27140d;
                    mj mjVar = (mj) mk.f17607a.q();
                    com.google.android.libraries.navigation.internal.yw.d dVarC = rVar4.a().c();
                    if (dVarC != null) {
                        if (!mjVar.f15117b.G()) {
                            mjVar.x();
                        }
                        mk mkVar = (mk) mjVar.f15117b;
                        mkVar.f17610c = dVarC;
                        mkVar.f17609b |= 1;
                    }
                    cd cdVarB = rVar4.b().b();
                    if (!mjVar.f15117b.G()) {
                        mjVar.x();
                    }
                    mk mkVar2 = (mk) mjVar.f15117b;
                    cdVarB.getClass();
                    mkVar2.f17611d = cdVarB;
                    mkVar2.f17609b |= 2;
                    mk mkVar3 = (mk) mjVar.v();
                    if (!bfVar.f15117b.G()) {
                        bfVar.x();
                    }
                    bg bgVar = (bg) bfVar.f15117b;
                    mkVar3.getClass();
                    bgVar.f16470c = mkVar3;
                    bgVar.f16469b |= 1;
                    em emVar3 = new em();
                    em emVar4 = new em();
                    ArrayDeque arrayDeque = new ArrayDeque();
                    arrayDeque.push(iVar3);
                    while (!arrayDeque.isEmpty()) {
                        com.google.android.libraries.navigation.internal.jw.i iVar4 = (com.google.android.libraries.navigation.internal.jw.i) arrayDeque.pop();
                        emVar4.h(iVar4);
                        arrayDeque.addAll(etVarA.c(Integer.valueOf(iVar4.f27139c)));
                    }
                    er erVarG2 = emVar4.g();
                    ez ezVarW2 = w(erVarG2);
                    int i10 = ((lr) erVarG2).f40144c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        com.google.android.libraries.navigation.internal.jw.i iVar5 = (com.google.android.libraries.navigation.internal.jw.i) erVarG2.get(i11);
                        ml mlVarA2 = iVar5.a();
                        x(mlVarA2, etVarA.c(Integer.valueOf(iVar5.f27139c)), ezVarW2);
                        emVar3.h((mm) mlVarA2.v());
                    }
                    er erVarG3 = emVar3.g();
                    if (!bfVar.f15117b.G()) {
                        bfVar.x();
                    }
                    bg bgVar2 = (bg) bfVar.f15117b;
                    bz bzVar2 = bgVar2.f16471d;
                    if (!bzVar2.c()) {
                        bgVar2.f16471d = bi.y(bzVar2);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(erVarG3, bgVar2.f16471d);
                    emVar2.h((bg) bfVar.v());
                }
            }
            er erVarG4 = emVar2.g();
            if (!lbVar.f15117b.G()) {
                lbVar.x();
            }
            lc lcVar8 = (lc) lbVar.f15117b;
            bz bzVar3 = lcVar8.f17498i;
            if (!bzVar3.c()) {
                lcVar8.f17498i = bi.y(bzVar3);
            }
            com.google.android.libraries.navigation.internal.adh.b.n(erVarG4, lcVar8.f17498i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jv.g
    public final synchronized void y(at atVar) {
        cf cfVar;
        try {
            super.y(atVar);
            if (((aa) this.f27062e).a().f16553n) {
                return;
            }
            ep epVar = (ep) com.google.android.libraries.navigation.internal.yu.es.f41350a.q();
            for (com.google.android.libraries.navigation.internal.jw.i iVar : this.f27061d) {
                ab abVar = iVar.f27137a;
                eq eqVar = (eq) com.google.android.libraries.navigation.internal.yu.er.f41341a.q();
                String str = abVar.f26945e;
                if (str != null) {
                    if (!eqVar.f15117b.G()) {
                        eqVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yu.er erVar = (com.google.android.libraries.navigation.internal.yu.er) eqVar.f15117b;
                    erVar.f41343b |= 1;
                    erVar.f41344c = str;
                }
                cf cfVar2 = abVar.f26946f;
                if (cfVar2 != null) {
                    int iA = cfVar2.a();
                    if (!eqVar.f15117b.G()) {
                        eqVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yu.er erVar2 = (com.google.android.libraries.navigation.internal.yu.er) eqVar.f15117b;
                    erVar2.f41343b |= 4;
                    erVar2.f41347f = iA;
                }
                String str2 = abVar.f26944d;
                if (str2 != null && !str2.isEmpty()) {
                    en enVar = (en) eo.f41335a.q();
                    if (!enVar.f15117b.G()) {
                        enVar.x();
                    }
                    eo eoVar = (eo) enVar.f15117b;
                    eoVar.f41337b |= 2;
                    eoVar.f41338c = str2;
                    if (!eqVar.f15117b.G()) {
                        eqVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yu.er erVar3 = (com.google.android.libraries.navigation.internal.yu.er) eqVar.f15117b;
                    eo eoVar2 = (eo) enVar.v();
                    eoVar2.getClass();
                    bz bzVar = erVar3.f41345d;
                    if (!bzVar.c()) {
                        erVar3.f41345d = bi.y(bzVar);
                    }
                    erVar3.f41345d.add(eoVar2);
                }
                com.google.android.libraries.navigation.internal.ys.bi biVarE = abVar.e();
                if (biVarE != null) {
                    if (!eqVar.f15117b.G()) {
                        eqVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yu.er erVar4 = (com.google.android.libraries.navigation.internal.yu.er) eqVar.f15117b;
                    erVar4.f41348g = biVarE;
                    erVar4.f41343b |= 8;
                }
                long j7 = iVar.f27138b;
                if (!eqVar.f15117b.G()) {
                    eqVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.er erVar5 = (com.google.android.libraries.navigation.internal.yu.er) eqVar.f15117b;
                erVar5.f41343b |= 2;
                erVar5.f41346e = j7;
                if (!epVar.f15117b.G()) {
                    epVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.es esVar = (com.google.android.libraries.navigation.internal.yu.es) epVar.f15117b;
                com.google.android.libraries.navigation.internal.yu.er erVar6 = (com.google.android.libraries.navigation.internal.yu.er) eqVar.v();
                erVar6.getClass();
                bz bzVar2 = esVar.f41352b;
                if (!bzVar2.c()) {
                    esVar.f41352b = bi.y(bzVar2);
                }
                esVar.f41352b.add(erVar6);
            }
            an anVar = this.f27060a;
            if (anVar.g() && (cfVar = ((ab) anVar.c()).f26946f) != null) {
                by byVar = (by) cb.f40803a.q();
                int iA2 = cfVar.a();
                if (!byVar.f15117b.G()) {
                    byVar.x();
                }
                cb cbVar = (cb) byVar.f15117b;
                cbVar.f40805b |= 1;
                cbVar.f40806c = iA2;
                if (!epVar.f15117b.G()) {
                    epVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.es esVar2 = (com.google.android.libraries.navigation.internal.yu.es) epVar.f15117b;
                cb cbVar2 = (cb) byVar.v();
                cbVar2.getClass();
                bz bzVar3 = esVar2.f41353c;
                if (!bzVar3.c()) {
                    esVar2.f41353c = bi.y(bzVar3);
                }
                esVar2.f41353c.add(cbVar2);
            }
            if (!atVar.f15117b.G()) {
                atVar.x();
            }
            au auVar = (au) atVar.f15117b;
            com.google.android.libraries.navigation.internal.yu.es esVar3 = (com.google.android.libraries.navigation.internal.yu.es) epVar.v();
            au auVar2 = au.f41011a;
            esVar3.getClass();
            auVar.f41023l = esVar3;
            auVar.f41013b |= 8192;
        } catch (Throwable th) {
            throw th;
        }
    }
}
