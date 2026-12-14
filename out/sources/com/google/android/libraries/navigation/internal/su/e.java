package com.google.android.libraries.navigation.internal.su;

import android.app.Application;
import com.google.android.libraries.navigation.internal.acn.bc;
import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hn;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.bs.ba;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.ze.an;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.t;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f36178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f36179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f36180c;

    public e(Application application, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f36178a = application;
        this.f36180c = executor;
        this.f36179b = bVar;
    }

    public final bh a(final List list, final eh ehVar, final com.google.android.libraries.navigation.internal.abn.b bVar, final id idVar, final ij ijVar, final int i7, final cg[] cgVarArr, final boolean z6, final long j7) {
        if (list.isEmpty()) {
            return ax.g(new a(com.google.android.libraries.navigation.internal.yu.cg.NO_PATH_FOUND));
        }
        com.google.android.libraries.navigation.internal.fb.a aVar = (com.google.android.libraries.navigation.internal.fb.a) list.get(0);
        t tVar = new t() { // from class: com.google.android.libraries.navigation.internal.su.b
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final bh a(Object obj) {
                ((h) j.f40274b.F((char) 1780)).p("OfflineAsyncRerouter#getReroute failed");
                List list2 = list;
                return this.f36163a.a(list2.subList(1, list2.size()), ehVar, bVar, idVar, ijVar, i7, cgVarArr, z6, j7);
            }
        };
        bh bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(an.q(aVar.a(bVar, ehVar, idVar, ijVar, i7)), new aa() { // from class: com.google.android.libraries.navigation.internal.su.c
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                ij ijVar2 = (ij) obj;
                hp hpVar = ijVar2.f17219c;
                if (((hpVar == null ? hp.f17126a : hpVar).f17128b & 1) != 0) {
                    if (hpVar == null) {
                        hpVar = hp.f17126a;
                    }
                    hl hlVar = hpVar.f17129c;
                    if (hlVar == null) {
                        hlVar = hl.f17090a;
                    }
                    at atVarB = at.b(hlVar.f17097g);
                    if (atVarB == null) {
                        atVarB = at.SUCCESS;
                    }
                    if (atVarB == at.SUCCESS) {
                        id idVar2 = idVar;
                        cg[] cgVarArr2 = cgVarArr;
                        e eVar = this.f36173a;
                        ac acVar = new ac(ijVar2);
                        int i8 = bc.f13231c;
                        er erVarP = er.p(cgVarArr2);
                        hn hnVar = idVar2.f17196c;
                        if (hnVar == null) {
                            hnVar = hn.f17108a;
                        }
                        hv hvVar = hnVar.f17115g;
                        if (hvVar == null) {
                            hvVar = hv.f17144a;
                        }
                        hv hvVar2 = hvVar;
                        Application application = eVar.f36178a;
                        boolean z7 = z6;
                        long j8 = j7;
                        j jVar = bd.f20973a;
                        ba baVarAb = bd.ab(acVar, j8, 0L, 0, application, i8, erVarP, lr.f40142a, z7, hvVar2);
                        if (baVarAb == null) {
                            throw new d();
                        }
                        baVarAb.A = com.google.android.libraries.navigation.internal.bs.bc.REROUTING;
                        return new a(new bd(baVarAb));
                    }
                }
                throw new d();
            }
        }, this.f36180c);
        com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
        return com.google.android.libraries.navigation.internal.ze.c.i(com.google.android.libraries.navigation.internal.ze.c.i(bhVarH, com.google.android.libraries.navigation.internal.ez.a.class, tVar, acVar), d.class, tVar, acVar);
    }
}
