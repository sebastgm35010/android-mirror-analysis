package com.google.android.libraries.navigation.internal.rk;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bv;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34103k = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.rk.p");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bd f34105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rl.d f34106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bc f34107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f34108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.m f34109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Executor f34110g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34113j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bc.e f34114l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public be f34104a = be.f21000c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f34112i = new m(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final br f34116n = new n(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f34115m = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.d f34111h = new o(this);

    public p(com.google.android.libraries.navigation.internal.bc.e eVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.nh.m mVar, Executor executor) {
        this.f34114l = eVar;
        this.f34108e = fVar;
        this.f34109f = mVar;
        this.f34110g = executor;
    }

    public final void a() {
        bd bdVar = this.f34105b;
        if (bdVar == null || this.f34104a.equals(be.f21000c)) {
            this.f34114l.a();
            return;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RouteRenderer.drawOrClearCurrentRoute");
        try {
            com.google.android.libraries.navigation.internal.bw.d dVarO = com.google.android.libraries.navigation.internal.bw.h.O();
            dVarO.u(this.f34104a);
            dVarO.C(com.google.android.libraries.navigation.internal.bt.d.f21233a);
            dVarO.m(bdVar.G());
            dVarO.k(new bv(bb.SHOW_ALL));
            dVarO.l(this.f34116n);
            if (this.f34115m) {
                dVarO.x(true);
                dVarO.q(true);
            }
            com.google.android.libraries.navigation.internal.rl.d dVar = this.f34106c;
            if (dVar != null) {
                dVarO.s(((com.google.android.libraries.navigation.internal.rl.b) dVar).f34119a ? com.google.android.libraries.navigation.internal.bw.e.NONE : com.google.android.libraries.navigation.internal.bw.e.FIRST_DESTINATION);
            }
            this.f34114l.c(dVarO.G());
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

    public final void b(bc bcVar) {
        if (this.f34107d != bcVar) {
            this.f34107d = bcVar;
            this.f34114l.b(((n) this.f34116n).a());
        }
    }
}
