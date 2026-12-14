package com.google.android.libraries.navigation.internal.tx;

import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.libraries.navigation.internal.aco.ix;
import com.google.android.libraries.navigation.internal.aco.jd;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ti.q;
import com.google.android.libraries.navigation.internal.ti.r;
import com.google.android.libraries.navigation.internal.to.aa;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.to.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f36976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f36977b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s f36981f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rn.a f36983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.to.d f36984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f36985j = new f(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f36982g = new d(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f36978c = new e(this);

    public g(com.google.android.libraries.navigation.internal.to.d dVar, com.google.android.libraries.navigation.internal.rn.a aVar, Executor executor, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f36984i = dVar;
        this.f36983h = aVar;
        this.f36976a = executor;
        this.f36977b = eVar;
    }

    private static r j(bd bdVar, jd jdVar) {
        int i7 = jdVar.f14239c;
        return new r(bdVar, i7, jdVar.f14240d + i7);
    }

    public final void a(s sVar) {
        if ((sVar == null || !sVar.d()) && (sVar instanceof com.google.android.libraries.navigation.internal.sn.k)) {
            com.google.android.libraries.navigation.internal.sn.k kVar = (com.google.android.libraries.navigation.internal.sn.k) sVar;
            ix ixVarJ = kVar.j();
            ArrayList arrayList = new ArrayList();
            if (ixVarJ.f14212e) {
                be<bd> beVarH = kVar.h();
                if (beVarH != null) {
                    for (bd bdVar : beVarH) {
                        arrayList.add(new r(bdVar, 0, bdVar.H));
                    }
                }
            } else {
                bd bdVarG = kVar.g();
                if (bdVarG != null && (ixVarJ.f14209b & 1) != 0) {
                    jd jdVar = ixVarJ.f14210c;
                    if (jdVar == null) {
                        jdVar = jd.f14236a;
                    }
                    arrayList.add(j(bdVarG, jdVar));
                }
                bd bdVarF = kVar.f();
                if (bdVarF != null && (ixVarJ.f14209b & 2) != 0) {
                    jd jdVar2 = ixVarJ.f14211d;
                    if (jdVar2 == null) {
                        jdVar2 = jd.f14236a;
                    }
                    arrayList.add(j(bdVarF, jdVar2));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            com.google.android.libraries.navigation.internal.to.d dVar = this.f36984i;
            boolean zK = kVar.k();
            r[] rVarArr = (r[]) arrayList.toArray(new r[0]);
            aa aaVar = (aa) dVar;
            com.google.android.libraries.navigation.internal.ej.c cVar = aaVar.f36655b;
            q.a aVar = new q.a(aaVar.f36655b.f23963c);
            aVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.INSPECT_ROUTE_SECTION;
            aVar.f36640g = aaVar.f36655b.f23963c;
            aVar.f36639f.i(rVarArr);
            aVar.f36629e = zK ? com.google.android.libraries.navigation.internal.tl.c.NORTH_UP : null;
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(aVar.a());
            aaVar.q();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        this.f36980e = true;
        fv fvVar = new fv();
        f fVar = this.f36985j;
        fvVar.b(com.google.android.libraries.navigation.internal.sp.b.class, new i(com.google.android.libraries.navigation.internal.sp.b.class, fVar, ap.UI_THREAD));
        this.f36977b.c(fVar, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        i();
        this.f36977b.e(this.f36985j);
        this.f36980e = false;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void ax(Configuration configuration) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void az(Bundle bundle) {
    }

    public final void b(s sVar) {
        s sVar2 = this.f36981f;
        if (sVar2 == null && sVar == null) {
            return;
        }
        if (sVar2 instanceof com.google.android.libraries.navigation.internal.sn.k) {
            this.f36984i.a();
        }
        aa aaVar = (aa) this.f36984i;
        aaVar.f36655b.f23962b = sVar;
        aaVar.q();
        this.f36981f = sVar;
        a(sVar);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void d(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void e() {
    }

    public final void i() {
        if (this.f36979d) {
            this.f36979d = false;
            this.f36983h.d(this.f36978c);
            this.f36977b.e(this.f36982g);
        }
    }
}
