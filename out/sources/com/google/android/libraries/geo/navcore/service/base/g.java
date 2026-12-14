package com.google.android.libraries.geo.navcore.service.base;

import android.app.Application;
import android.content.Context;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.rw.r;
import com.google.android.libraries.navigation.internal.sa.ag;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.ru.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.b f5362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.k f5363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag f5364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f5365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bz.a f5366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f5367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.p003if.h f5368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f5369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.rl.f f5370j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f5371k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vk.a f5372l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f5373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ru.b f5374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ru.b f5375o;

    public g(Application application, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ir.b bVar, com.google.android.libraries.navigation.internal.rc.k kVar, ag agVar, com.google.android.libraries.navigation.internal.ru.b bVar2, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.ru.b bVar3, com.google.android.libraries.navigation.internal.bz.a aVar2, com.google.android.libraries.navigation.internal.kc.b bVar4, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.vk.a aVar3, Executor executor) {
        this.f5361a = application;
        this.f5373m = eVar;
        this.f5362b = bVar;
        this.f5363c = kVar;
        this.f5364d = agVar;
        this.f5374n = bVar2;
        this.f5365e = aVar;
        this.f5375o = bVar3;
        this.f5366f = aVar2;
        this.f5367g = bVar4;
        this.f5368h = hVar;
        this.f5372l = aVar3;
        this.f5369i = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.a
    public final void a() {
        fv fvVar = new fv();
        ap apVar = ap.NAVIGATION_INTERNAL;
        fvVar.b(com.google.android.libraries.navigation.internal.rw.q.class, new i(0, com.google.android.libraries.navigation.internal.rw.q.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new i(1, com.google.android.libraries.navigation.internal.di.p.class, this, apVar));
        fvVar.b(r.class, new i(2, r.class, this, apVar));
        this.f5373m.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ru.a
    public final void b() {
        this.f5373m.e(this);
    }

    public final void c(com.google.android.libraries.navigation.internal.ru.c cVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationModeController.prepareToNavigate");
        try {
            f(false);
            ar.k(this.f5370j == null);
            this.f5370j = cVar.f34812a;
            com.google.android.libraries.navigation.internal.rl.f fVar = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
            int iOrdinal = cVar.f34812a.ordinal();
            if (iOrdinal == 0) {
                this.f5375o.a(cVar);
                com.google.android.libraries.navigation.internal.di.o oVar = this.f5371k;
                if (oVar != null) {
                    ((com.google.android.libraries.navigation.internal.ry.a) this.f5365e.a()).c(oVar);
                }
            } else if (iOrdinal == 1) {
                this.f5374n.a(cVar);
                com.google.android.libraries.navigation.internal.di.o oVar2 = this.f5371k;
                if (oVar2 != null) {
                    this.f5363c.a(oVar2);
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void d(al alVar) {
        com.google.android.libraries.navigation.internal.rt.d dVar = new com.google.android.libraries.navigation.internal.rt.d(com.google.android.libraries.navigation.internal.rt.c.a(com.google.android.libraries.navigation.internal.rz.d.d(alVar)));
        c(new com.google.android.libraries.navigation.internal.ru.c(com.google.android.libraries.navigation.internal.rl.f.FREE_NAV, dVar.b().a(), dVar));
        ((com.google.android.libraries.navigation.internal.ry.a) this.f5365e.a()).d(dVar.b());
    }

    public final void e(com.google.android.libraries.navigation.internal.re.e eVar, List list, x xVar, com.google.android.libraries.navigation.internal.rt.d dVar) {
        c(new com.google.android.libraries.navigation.internal.ru.c(com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV, eVar.f34025d.f20980h, dVar));
        int iIndexOf = list.indexOf(eVar);
        ar.b(iIndexOf >= 0, "selectedGuider must be in guider list");
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.libraries.navigation.internal.re.e) it.next()).f34025d);
        }
        this.f5364d.v(be.h(iIndexOf, arrayList), null, false);
    }

    public final void f(boolean z6) {
        if (this.f5370j == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.rl.f fVar = com.google.android.libraries.navigation.internal.rl.f.FREE_NAV;
        int iOrdinal = this.f5370j.ordinal();
        if (iOrdinal == 0) {
            this.f5375o.b(z6);
        } else if (iOrdinal == 1) {
            this.f5364d.w();
            this.f5374n.b(z6);
        }
        this.f5370j = null;
        this.f5373m.a(new com.google.android.libraries.navigation.internal.rw.l());
    }
}
