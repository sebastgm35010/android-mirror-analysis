package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.abd.du;
import com.google.android.libraries.navigation.internal.abd.dv;
import com.google.android.libraries.navigation.internal.abd.er;
import com.google.android.libraries.navigation.internal.abd.es;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aef.dn;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bd implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ak f34990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f34991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ez f34992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f34994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f34996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final ay f34997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ay f34998j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f34999k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set f35000l;

    public bd(com.google.android.libraries.navigation.internal.ir.e eVar, ak akVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f34989a = eVar;
        this.f34990b = akVar;
        this.f34991c = dVar2;
        ev evVar = new ev();
        for (er erVar : dVar2.u().d().f10282d) {
            int i7 = erVar.f10276c;
            if (i7 >= 0 && i7 <= 100) {
                dm dmVarB = dm.b(erVar.f10275b);
                evVar.e(dmVarB == null ? dm.INCIDENT_ROAD_CLOSED : dmVarB, Integer.valueOf(i7));
            }
        }
        this.f34992d = evVar.d();
        this.f34993e = dVar;
        this.f34994f = bVar;
        this.f34999k = new hc();
        this.f35000l = new hc();
        com.google.android.libraries.navigation.internal.ya.as asVar = new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.sa.az
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                ej ejVar = (ej) obj;
                com.google.android.libraries.navigation.internal.aco.ez ezVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13835m;
                if (ezVar == null) {
                    ezVar = com.google.android.libraries.navigation.internal.aco.ez.f13801a;
                }
                return ezVar.f13807f;
            }
        };
        dv dvVar = dVar2.t().f10254d;
        this.f34997i = new ay(asVar, ez.i(da.c((dvVar == null ? dv.f10217a : dvVar).f10219b).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.sa.ba
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                du duVar = (du) obj;
                dm dmVarB2 = dm.b(duVar.f10214b);
                if (dmVarB2 == null) {
                    dmVarB2 = dm.INCIDENT_ROAD_CLOSED;
                }
                return new AbstractMap.SimpleImmutableEntry(dmVarB2, Integer.valueOf(duVar.f10215c));
            }
        })));
        com.google.android.libraries.navigation.internal.ya.as asVar2 = new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.sa.bb
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                ej ejVar = (ej) obj;
                return ((ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13824b & 8192) != 0;
            }
        };
        dv dvVar2 = dVar2.t().f10255e;
        this.f34998j = new ay(asVar2, ez.i(da.c((dvVar2 == null ? dv.f10217a : dvVar2).f10219b).d(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.sa.bc
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                du duVar = (du) obj;
                dm dmVarB2 = dm.b(duVar.f10214b);
                if (dmVarB2 == null) {
                    dmVarB2 = dm.INCIDENT_ROAD_CLOSED;
                }
                return new AbstractMap.SimpleImmutableEntry(dmVarB2, Integer.valueOf(duVar.f10215c));
            }
        })));
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        this.f34995g = 0;
        this.f34996h = 0L;
        this.f35000l.clear();
        this.f34999k.clear();
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
    }

    public final es c() {
        return this.f34991c.u().d();
    }

    public final dn d() {
        return this.f34991c.b().B();
    }
}
