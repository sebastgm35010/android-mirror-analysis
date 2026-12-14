package com.google.android.libraries.navigation.internal.rm;

import android.content.Context;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.aco.dv;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.iv;
import com.google.android.libraries.navigation.internal.aco.iy;
import com.google.android.libraries.navigation.internal.aco.iz;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.bu.s;
import com.google.android.libraries.navigation.internal.sn.y;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.google.android.libraries.navigation.internal.uu.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uu.d f34199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uu.g f34200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fu.a f34201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rn.a f34203f;

    public o(com.google.android.libraries.navigation.internal.uu.d dVar, com.google.android.libraries.navigation.internal.uu.g gVar, Context context, com.google.android.libraries.navigation.internal.fu.a aVar, com.google.android.libraries.navigation.internal.rn.a aVar2) {
        this.f34199b = dVar;
        this.f34200c = gVar;
        this.f34198a = context;
        ar.q(aVar);
        this.f34201d = aVar;
        this.f34203f = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void a() {
        if (this.f34202e) {
            this.f34203f.a();
            this.f34202e = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void b() {
        this.f34201d.a();
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void c() {
        this.f34201d.b();
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void d(r rVar) {
        this.f34201d.c(new r(rVar.f3765a, rVar.f3766b));
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void e() {
        try {
            bd bdVar = this.f34199b.b().f34124e;
            if (bdVar != null) {
                iv ivVar = (iv) je.f14241a.q();
                dv dvVar = (dv) ej.f13728a.q();
                fn fnVar = fn.INCIDENT;
                if (!dvVar.f15117b.G()) {
                    dvVar.x();
                }
                ej ejVar = (ej) dvVar.f15117b;
                ejVar.f13735g = fnVar.L;
                ejVar.f13730b |= 8;
                dvVar.c(s.a("Test prompt title"));
                dvVar.d(s.a("Test subtitle"));
                if (!ivVar.f15117b.G()) {
                    ivVar.x();
                }
                je jeVar = (je) ivVar.f15117b;
                ej ejVar2 = (ej) dvVar.v();
                ejVar2.getClass();
                jeVar.f14250i = ejVar2;
                jeVar.f14243b |= 32;
                x xVarV = x.v("\b\u0001");
                if (!ivVar.f15117b.G()) {
                    ivVar.x();
                }
                je jeVar2 = (je) ivVar.f15117b;
                jeVar2.f14243b |= 8;
                jeVar2.f14248g = xVarV;
                com.google.android.libraries.navigation.internal.aco.k kVar = (com.google.android.libraries.navigation.internal.aco.k) com.google.android.libraries.navigation.internal.aco.n.f14512a.q();
                if (!kVar.f15117b.G()) {
                    kVar.x();
                }
                com.google.android.libraries.navigation.internal.aco.n.c((com.google.android.libraries.navigation.internal.aco.n) kVar.f15117b);
                ivVar.c(kVar);
                iy iyVar = (iy) iz.f14214a.q();
                if (!iyVar.f15117b.G()) {
                    iyVar.x();
                }
                iz izVar = (iz) iyVar.f15117b;
                izVar.f14216b |= 1;
                izVar.f14217c = 3;
                if (!ivVar.f15117b.G()) {
                    ivVar.x();
                }
                je jeVar3 = (je) ivVar.f15117b;
                iz izVar2 = (iz) iyVar.v();
                izVar2.getClass();
                jeVar3.f14252k = izVar2;
                jeVar3.f14243b |= 128;
                this.f34203f.b(new y((je) ivVar.v(), be.g(bdVar), System.currentTimeMillis()));
                this.f34202e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(com.google.android.libraries.navigation.internal.rl.e eVar, com.google.android.libraries.navigation.internal.uu.h hVar) {
        bd bdVar = eVar.f34124e;
        ar.q(bdVar);
        this.f34201d.d(bdVar, hVar.f37793a, 0.0d);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void g(com.google.android.libraries.navigation.internal.uu.h hVar) {
        com.google.android.libraries.navigation.internal.rl.e eVarB = this.f34199b.b();
        if (eVarB.d()) {
            f(eVarB, hVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized void h() {
        this.f34201d.g();
        this.f34201d.c(null);
    }

    @Override // com.google.android.libraries.navigation.internal.uu.i
    public final synchronized com.google.android.libraries.navigation.internal.uv.b i(List list, hv hvVar, long j7, com.google.android.libraries.navigation.internal.uu.h hVar) {
        com.google.android.libraries.navigation.internal.uv.b bVarA;
        try {
            ar.r(list, "Tried to set a null destination list.");
            ar.b(!list.isEmpty(), "Tried to set an empty destination list.");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ar.r((cg) it.next(), "Tried to set a null destination.");
            }
            ar.r(hvVar, "Tried to set null options. Use TactileOptionsUtils.createDefaultOptions() instead.");
            er erVarO = er.o(list);
            bVarA = com.google.android.libraries.navigation.internal.uv.b.a();
            n nVar = new n(this, hVar, bVarA);
            ArrayList arrayList = new ArrayList(erVarO.size());
            arrayList.addAll(erVarO);
            this.f34200c.c(arrayList, lr.f40142a, hvVar, j7, nVar, null, null);
        } catch (Throwable th) {
            throw th;
        }
        return bVarA;
    }
}
