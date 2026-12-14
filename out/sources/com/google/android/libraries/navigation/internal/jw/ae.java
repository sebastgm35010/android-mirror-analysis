package com.google.android.libraries.navigation.internal.jw;

import android.accounts.Account;
import androidx.core.util.Consumer;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.bx;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ys.bk;
import com.google.android.libraries.navigation.internal.ys.cd;
import com.google.android.libraries.navigation.internal.ys.ce;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yu.bs;
import com.google.android.libraries.navigation.internal.yu.dq;
import com.google.android.libraries.navigation.internal.yu.dr;
import com.google.android.libraries.navigation.internal.yu.ds;
import com.google.android.libraries.navigation.internal.yu.dt;
import com.google.android.libraries.navigation.internal.yu.ej;
import com.google.android.libraries.navigation.internal.yw.ao;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements com.google.android.libraries.navigation.internal.jp.n, com.google.android.libraries.navigation.internal.ih.e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f27073i = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.jw.ae");
    private String A;
    private int C;
    private final com.google.android.libraries.navigation.internal.aff.a D;
    private final com.google.android.libraries.navigation.internal.gb.k E;
    private final g I;
    private final com.google.android.libraries.navigation.internal.aei.a J;
    private final com.google.android.libraries.navigation.internal.aei.a K;
    private final com.google.android.libraries.navigation.internal.jn.e L;
    private final com.google.android.libraries.navigation.internal.ay.c M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f27074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f27075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f27076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f27077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f27078e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f27082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hp.q f27083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bl f27084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ki.a f27085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jn.a f27086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f27087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jy.z f27089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Executor f27090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Executor f27091s;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private cf f27097y;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ad f27092t = new ad(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f27093u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f27094v = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f27079f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f27080g = new ArrayList();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final h f27095w = new h();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Object f27096x = new Object();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Set f27098z = new LinkedHashSet();
    private int B = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.fz.h f27081h = com.google.android.libraries.navigation.internal.fz.h.f24612e;
    private final com.google.android.libraries.navigation.internal.nh.t F = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.jw.v
        @Override // com.google.android.libraries.navigation.internal.nh.t
        public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
            com.google.android.libraries.navigation.internal.fz.h hVarC = com.google.android.libraries.navigation.internal.fz.h.c((Account) mVar.c());
            ae aeVar = this.f27187a;
            if (hVarC.equals(aeVar.f27081h)) {
                return;
            }
            ar.k(!hVarC.aj());
            com.google.android.libraries.navigation.internal.fz.h hVar = aeVar.f27081h;
            aeVar.f27081h = hVarC;
            boolean zB = hVarC.b();
            boolean zAj = hVar.aj();
            boolean zB2 = hVar.b();
            if (!zAj && !zB2) {
                if (zB) {
                    aeVar.q(hVar, hVar, true, true, com.google.android.libraries.navigation.internal.ys.p.Ca, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                    return;
                } else {
                    aeVar.q(hVar, hVar, true, true, com.google.android.libraries.navigation.internal.ys.p.Cb, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                    return;
                }
            }
            if (zB2) {
                aeVar.q(com.google.android.libraries.navigation.internal.fz.h.f24611d, hVarC, true, true, com.google.android.libraries.navigation.internal.ys.p.BZ, com.google.android.libraries.navigation.internal.ya.a.f39427a);
                return;
            }
            ar.k(zAj);
            if (zB) {
                aeVar.q(com.google.android.libraries.navigation.internal.fz.h.f24611d, com.google.android.libraries.navigation.internal.fz.h.f24612e, true, false, null, com.google.android.libraries.navigation.internal.ya.a.f39427a);
            } else if (hVarC.g()) {
                aeVar.q(hVarC, com.google.android.libraries.navigation.internal.fz.h.f24612e, false, false, null, com.google.android.libraries.navigation.internal.ya.a.f39427a);
            } else {
                ((com.google.android.libraries.navigation.internal.dq.c) aeVar.f27077d.a()).f();
                aeVar.q(com.google.android.libraries.navigation.internal.fz.h.f24611d, hVarC, true, true, com.google.android.libraries.navigation.internal.ys.p.BY, an.i(ej.SIGNED_OUT_AS_UNKNOWN));
            }
        }
    };
    private final ConcurrentLinkedQueue G = new ConcurrentLinkedQueue();
    private final ConcurrentLinkedQueue H = new ConcurrentLinkedQueue();

    public ae(com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.aff.a aVar, final com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, bl blVar, an anVar, com.google.android.libraries.navigation.internal.hp.q qVar, com.google.android.libraries.navigation.internal.jn.a aVar5, com.google.android.libraries.navigation.internal.aei.a aVar6, final com.google.android.libraries.navigation.internal.hh.d dVar, com.google.android.libraries.navigation.internal.jn.e eVar2, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.jy.z zVar, com.google.android.libraries.navigation.internal.aei.a aVar8, com.google.android.libraries.navigation.internal.ay.c cVar, Executor executor, Executor executor2, com.google.android.libraries.navigation.internal.aei.a aVar9) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapEnvironmentImpl - createUserEvent3Reporter");
        try {
            this.f27084l = blVar;
            this.f27077d = aVar3;
            this.f27075b = bVar;
            this.f27082j = eVar;
            this.D = aVar;
            this.f27076c = aVar4;
            this.f27083k = qVar;
            this.f27085m = (com.google.android.libraries.navigation.internal.ki.a) anVar.f();
            this.f27086n = aVar5;
            this.f27087o = aVar6;
            this.L = eVar2;
            this.f27088p = aVar7;
            this.f27089q = zVar;
            this.I = new g();
            this.J = aVar8;
            this.f27078e = new f();
            this.M = cVar;
            this.f27090r = executor;
            this.f27091s = executor2;
            this.K = aVar9;
            this.E = new com.google.android.libraries.navigation.internal.gb.k(20, com.google.android.libraries.navigation.internal.gb.h.PREFETCH_UPGRADES, fVar);
            this.f27074a = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.jw.aa
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    t tVar = new t(((com.google.android.libraries.navigation.internal.hi.d) aVar2.a()).c(), dVar, this.f27067a.f27078e);
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl() - read shared preferences");
                    try {
                        tVar.f27182d.set(tVar.f27179a.getInt("activationId", 1));
                        tVar.f27183e.set(tVar.f27179a.getInt("sequenceId", (int) (Math.random() * 1.073741824E9d)));
                        tVar.f27185g = tVar.f27179a.getString("previousClientEventId", null);
                        String string = tVar.f27179a.getString("baseEventId", t.a());
                        tVar.f27186h = string;
                        if (com.google.android.libraries.navigation.internal.js.a.b(string) == null) {
                            tVar.f27186h = t.a();
                        }
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl() - debug setup");
                        try {
                            tVar.f27184f.clear();
                            com.google.android.libraries.navigation.internal.hh.d dVar2 = tVar.f27180b;
                            if (dVar2 != null) {
                                String name = t.class.getName();
                                Objects.requireNonNull(tVar.f27181c);
                                dVar2.f25852a.put(name, new com.google.android.libraries.navigation.internal.hh.a());
                            }
                            if (dVarB3 != null) {
                                Trace.endSection();
                            }
                            return tVar;
                        } catch (Throwable th) {
                            if (dVarB3 != null) {
                                try {
                                    Trace.endSection();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                }
            });
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:6:0x0012, B:9:0x0019, B:11:0x0029, B:13:0x004a, B:14:0x0053, B:22:0x006d, B:27:0x0090, B:12:0x0033, B:15:0x0054, B:16:0x005a, B:18:0x0060, B:21:0x006c), top: B:34:0x0008, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0033 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:6:0x0012, B:9:0x0019, B:11:0x0029, B:13:0x004a, B:14:0x0053, B:22:0x006d, B:27:0x0090, B:12:0x0033, B:15:0x0054, B:16:0x005a, B:18:0x0060, B:21:0x006c), top: B:34:0x0008, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[Catch: all -> 0x006a, LOOP:0: B:16:0x005a->B:18:0x0060, LOOP_END, TryCatch #2 {all -> 0x006a, blocks: (B:15:0x0054, B:16:0x005a, B:18:0x0060, B:21:0x006c), top: B:37:0x0054, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:4:0x0008, B:6:0x0012, B:9:0x0019, B:11:0x0029, B:13:0x004a, B:14:0x0053, B:22:0x006d, B:27:0x0090, B:12:0x0033, B:15:0x0054, B:16:0x005a, B:18:0x0060, B:21:0x006c), top: B:34:0x0008, inners: #2 }] */
    private final com.google.android.libraries.navigation.internal.jp.e s(final com.google.android.libraries.navigation.internal.jp.d dVar, final com.google.android.libraries.navigation.internal.ju.ac acVar, final com.google.android.libraries.navigation.internal.ju.ab abVar) {
        com.google.android.libraries.navigation.internal.jp.e eVarB;
        cf cfVar;
        Iterator it;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.logUiInteractionInternal");
        if (dVar == null) {
            try {
                if (ao.AUTOMATED.equals(acVar.f26957a)) {
                    ar.q(abVar);
                    ar.o(abVar.k(), "Invalid UE3 params: %s", abVar);
                    cfVar = abVar.f26946f;
                    if (cfVar != null) {
                        ar.o(!(cfVar instanceof ce), "logUiInteraction is called with Request Type: %s. Use logRequest instead.", cfVar);
                    } else {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(734)).p("Attempted to log interaction without VE type.");
                    }
                    final u uVarX = x(this.f27081h, null);
                    synchronized (this.f27094v) {
                        try {
                            it = this.f27094v.iterator();
                            while (it.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.jp.l) it.next()).a();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    this.f27090r.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.z
                        @Override // java.lang.Runnable
                        public final void run() {
                            ae aeVar = this.f27196a;
                            com.google.android.libraries.navigation.internal.ju.ac acVar2 = acVar;
                            com.google.android.libraries.navigation.internal.ju.ab abVar2 = abVar;
                            u uVar = uVarX;
                            try {
                                if (!ao.AUTOMATED.equals(acVar2.f26957a)) {
                                    ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) aeVar.f27076c.a()).a(com.google.android.libraries.navigation.internal.kd.e.f27487a)).a();
                                }
                                cf cfVar2 = abVar2.f26946f;
                                if (cfVar2 != null) {
                                    f fVar = aeVar.f27078e;
                                    int iA = cfVar2.a();
                                    long epochMilli = aeVar.f27075b.g().toEpochMilli();
                                    synchronized (fVar.f27133a) {
                                        fVar.f27133a.add(new a(iA, epochMilli));
                                    }
                                }
                                com.google.android.libraries.navigation.internal.jp.d dVar2 = dVar;
                                com.google.android.libraries.navigation.internal.ju.r rVar = dVar2 != null ? dVar2.f26925b : null;
                                com.google.android.libraries.navigation.internal.jv.q qVar = new com.google.android.libraries.navigation.internal.jv.q();
                                qVar.f27042a = acVar2;
                                qVar.f27049h = ((b) uVar).f27130f;
                                qVar.f27043b = abVar2.j();
                                qVar.f27047f = null;
                                qVar.f27048g = false;
                                qVar.b(abVar2.f());
                                if (rVar != null) {
                                    com.google.android.libraries.navigation.internal.yw.a aVar = (com.google.android.libraries.navigation.internal.yw.a) com.google.android.libraries.navigation.internal.yw.b.f42047a.q();
                                    com.google.android.libraries.navigation.internal.yw.d dVarC = rVar.a().c();
                                    if (dVarC != null) {
                                        if (!aVar.f15117b.G()) {
                                            aVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.yw.b bVar = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                        bVar.f42057j = dVarC;
                                        bVar.f42049b |= 2048;
                                    }
                                    cd cdVarB = rVar.b().b();
                                    if (!aVar.f15117b.G()) {
                                        aVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.yw.b bVar2 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                    cdVarB.getClass();
                                    bVar2.f42051d = cdVarB;
                                    bVar2.f42049b |= 4;
                                    if (rVar.c().g()) {
                                        int iIntValue = ((Integer) rVar.c().c()).intValue();
                                        if (!aVar.f15117b.G()) {
                                            aVar.x();
                                        }
                                        com.google.android.libraries.navigation.internal.yw.b bVar3 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                        bVar3.f42049b |= 8;
                                        bVar3.f42052e = iIntValue;
                                    }
                                    com.google.android.libraries.navigation.internal.yw.b bVar4 = (com.google.android.libraries.navigation.internal.yw.b) aVar.v();
                                    qVar.f27045d = ((bVar4.f42049b & 4) == 0 ? "0" : "2").concat(String.valueOf(com.google.android.libraries.navigation.internal.yq.g.f40602e.f().i(bVar4.m())));
                                } else {
                                    qVar.f27045d = abVar2.f26944d;
                                    qVar.f27044c = abVar2.f26945e;
                                    qVar.f27046e = abVar2.f26946f;
                                }
                                aeVar.p(qVar.a(), uVar);
                                synchronized (aeVar.f27079f) {
                                    try {
                                        Iterator it2 = aeVar.f27079f.iterator();
                                        while (it2.hasNext()) {
                                            ((com.google.android.libraries.navigation.internal.jp.k) it2.next()).a();
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                aeVar.r(th3, "Failed to log interaction");
                            }
                        }
                    });
                    eVarB = com.google.android.libraries.navigation.internal.jp.e.b(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK, ((b) uVarX).f27127c, abVar.f26946f);
                } else {
                    eVarB = com.google.android.libraries.navigation.internal.jp.e.f26927a;
                }
            } catch (Throwable th2) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } else {
            ar.q(abVar);
            ar.o(abVar.k(), "Invalid UE3 params: %s", abVar);
            cfVar = abVar.f26946f;
            if (cfVar != null) {
                ar.o(!(cfVar instanceof ce), "logUiInteraction is called with Request Type: %s. Use logRequest instead.", cfVar);
            } else {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.h(com.google.android.libraries.navigation.internal.ye.an.FULL)).F(734)).p("Attempted to log interaction without VE type.");
            }
            final u uVarX2 = x(this.f27081h, null);
            synchronized (this.f27094v) {
                it = this.f27094v.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.jp.l) it.next()).a();
                }
                this.f27090r.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ae aeVar = this.f27196a;
                        com.google.android.libraries.navigation.internal.ju.ac acVar2 = acVar;
                        com.google.android.libraries.navigation.internal.ju.ab abVar2 = abVar;
                        u uVar = uVarX2;
                        try {
                            if (!ao.AUTOMATED.equals(acVar2.f26957a)) {
                                ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) aeVar.f27076c.a()).a(com.google.android.libraries.navigation.internal.kd.e.f27487a)).a();
                            }
                            cf cfVar2 = abVar2.f26946f;
                            if (cfVar2 != null) {
                                f fVar = aeVar.f27078e;
                                int iA = cfVar2.a();
                                long epochMilli = aeVar.f27075b.g().toEpochMilli();
                                synchronized (fVar.f27133a) {
                                    fVar.f27133a.add(new a(iA, epochMilli));
                                }
                            }
                            com.google.android.libraries.navigation.internal.jp.d dVar2 = dVar;
                            com.google.android.libraries.navigation.internal.ju.r rVar = dVar2 != null ? dVar2.f26925b : null;
                            com.google.android.libraries.navigation.internal.jv.q qVar = new com.google.android.libraries.navigation.internal.jv.q();
                            qVar.f27042a = acVar2;
                            qVar.f27049h = ((b) uVar).f27130f;
                            qVar.f27043b = abVar2.j();
                            qVar.f27047f = null;
                            qVar.f27048g = false;
                            qVar.b(abVar2.f());
                            if (rVar != null) {
                                com.google.android.libraries.navigation.internal.yw.a aVar = (com.google.android.libraries.navigation.internal.yw.a) com.google.android.libraries.navigation.internal.yw.b.f42047a.q();
                                com.google.android.libraries.navigation.internal.yw.d dVarC = rVar.a().c();
                                if (dVarC != null) {
                                    if (!aVar.f15117b.G()) {
                                        aVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.yw.b bVar = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                    bVar.f42057j = dVarC;
                                    bVar.f42049b |= 2048;
                                }
                                cd cdVarB = rVar.b().b();
                                if (!aVar.f15117b.G()) {
                                    aVar.x();
                                }
                                com.google.android.libraries.navigation.internal.yw.b bVar2 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                cdVarB.getClass();
                                bVar2.f42051d = cdVarB;
                                bVar2.f42049b |= 4;
                                if (rVar.c().g()) {
                                    int iIntValue = ((Integer) rVar.c().c()).intValue();
                                    if (!aVar.f15117b.G()) {
                                        aVar.x();
                                    }
                                    com.google.android.libraries.navigation.internal.yw.b bVar3 = (com.google.android.libraries.navigation.internal.yw.b) aVar.f15117b;
                                    bVar3.f42049b |= 8;
                                    bVar3.f42052e = iIntValue;
                                }
                                com.google.android.libraries.navigation.internal.yw.b bVar4 = (com.google.android.libraries.navigation.internal.yw.b) aVar.v();
                                qVar.f27045d = ((bVar4.f42049b & 4) == 0 ? "0" : "2").concat(String.valueOf(com.google.android.libraries.navigation.internal.yq.g.f40602e.f().i(bVar4.m())));
                            } else {
                                qVar.f27045d = abVar2.f26944d;
                                qVar.f27044c = abVar2.f26945e;
                                qVar.f27046e = abVar2.f26946f;
                            }
                            aeVar.p(qVar.a(), uVar);
                            synchronized (aeVar.f27079f) {
                                try {
                                    Iterator it2 = aeVar.f27079f.iterator();
                                    while (it2.hasNext()) {
                                        ((com.google.android.libraries.navigation.internal.jp.k) it2.next()).a();
                                    }
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            aeVar.r(th5, "Failed to log interaction");
                        }
                    }
                });
                eVarB = com.google.android.libraries.navigation.internal.jp.e.b(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK, ((b) uVarX2).f27127c, abVar.f26946f);
            }
        }
        if (dVarB != null) {
            Trace.endSection();
        }
        return eVarB;
    }

    private final void t(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.ju.g gVar = new com.google.android.libraries.navigation.internal.ju.g();
        gVar.b(pVar);
        y(hVar, gVar.a());
    }

    private final void u(boolean z6) {
        w();
        if (z6) {
            bx bxVarB = bx.b(((com.google.android.libraries.navigation.internal.ig.aa) this.D).a().f16558s);
            if (bxVarB == null) {
                bxVarB = bx.UNKNOWN_UE3_REPORTER_FLUSH_STRATEGY;
            }
            if (bxVarB == bx.WAIT_ON_UI_THREAD) {
                Executor executor = this.f27090r;
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.ac
                    @Override // java.lang.Runnable
                    public final void run() {
                        countDownLatch.countDown();
                    }
                });
                try {
                    countDownLatch.await(2500L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 742)).p("Waiting for logging queue interrupted");
                }
            }
        }
        this.f27089q.d();
    }

    private final void v(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar) {
        this.f27089q.a(hVar, cVar);
    }

    private final void w() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.flushImpressionsInternal");
        try {
            synchronized (this.f27096x) {
                try {
                    ((com.google.android.libraries.navigation.internal.ig.aa) this.D).a();
                    cf cfVar = this.f27097y;
                    if (cfVar != null) {
                        com.google.android.libraries.navigation.internal.ju.ab.c(cfVar);
                    }
                    this.A = null;
                    this.B = -1;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = this.G.iterator();
            while (it.hasNext()) {
                if (((o) ((WeakReference) it.next()).get()) != null) {
                    o.a();
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0006, B:5:0x0011, B:7:0x0017, B:9:0x001b, B:11:0x0024, B:14:0x002c, B:16:0x003c, B:17:0x0048, B:18:0x0057, B:21:0x005b, B:23:0x0061, B:25:0x0066, B:26:0x0068, B:27:0x0072, B:38:0x009b, B:43:0x00a9, B:29:0x0075, B:34:0x0088, B:36:0x008f, B:37:0x009a), top: B:54:0x0006, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0006, B:5:0x0011, B:7:0x0017, B:9:0x001b, B:11:0x0024, B:14:0x002c, B:16:0x003c, B:17:0x0048, B:18:0x0057, B:21:0x005b, B:23:0x0061, B:25:0x0066, B:26:0x0068, B:27:0x0072, B:38:0x009b, B:43:0x00a9, B:29:0x0075, B:34:0x0088, B:36:0x008f, B:37:0x009a), top: B:54:0x0006, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0048 A[Catch: all -> 0x0029, TryCatch #2 {all -> 0x0029, blocks: (B:3:0x0006, B:5:0x0011, B:7:0x0017, B:9:0x001b, B:11:0x0024, B:14:0x002c, B:16:0x003c, B:17:0x0048, B:18:0x0057, B:21:0x005b, B:23:0x0061, B:25:0x0066, B:26:0x0068, B:27:0x0072, B:38:0x009b, B:43:0x00a9, B:29:0x0075, B:34:0x0088, B:36:0x008f, B:37:0x009a), top: B:54:0x0006, inners: #1 }] */
    private final u x(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar) {
        String strC;
        String str;
        int i7;
        String str2;
        com.google.android.libraries.navigation.internal.jp.b bVar;
        al alVarD;
        List listI;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.issueUe3EventBaseParams");
        try {
            Integer numA = this.f27095w.a();
            int andIncrement = 0;
            String str3 = null;
            if (cVar != null) {
                strC = cVar.f();
                if (strC != null) {
                    if (cVar instanceof com.google.android.libraries.navigation.internal.jv.g) {
                        com.google.android.libraries.navigation.internal.jv.g gVar = (com.google.android.libraries.navigation.internal.jv.g) cVar;
                        if (gVar.q()) {
                            andIncrement = gVar.n();
                        } else {
                            listI = bj.b(':').i(strC);
                            if (listI.size() <= 2) {
                                throw new IllegalArgumentException(String.format("%s is incorrectly formatted. It should be formatted as \"message:id\", where \"message\" is a server-generated event ID and \"id\" is the decimal expression of the sequenceId.", strC));
                            }
                            andIncrement = Integer.parseInt((String) listI.get(1));
                        }
                    } else {
                        listI = bj.b(':').i(strC);
                        if (listI.size() <= 2) {
                            throw new IllegalArgumentException(String.format("%s is incorrectly formatted. It should be formatted as \"message:id\", where \"message\" is a server-generated event ID and \"id\" is the decimal expression of the sequenceId.", strC));
                        }
                        andIncrement = Integer.parseInt((String) listI.get(1));
                    }
                }
            } else {
                strC = null;
            }
            if (cVar != null && (alVarD = cVar.d()) != null && (2 & alVarD.f13176b) != 0) {
                str3 = alVarD.f13178d;
            }
            t tVar = (t) this.f27074a.a();
            synchronized (this.f27074a) {
                if (strC == null) {
                    try {
                        andIncrement = tVar.f27183e.getAndIncrement();
                        strC = com.google.android.libraries.navigation.internal.js.a.c(tVar.f27186h, andIncrement);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                str = strC;
                i7 = andIncrement;
                if (str3 == null) {
                    String str4 = tVar.f27185g;
                    tVar.f27185g = str;
                    str2 = str4;
                } else {
                    str2 = str3;
                }
                bVar = new com.google.android.libraries.navigation.internal.jp.b(this.f27075b.c());
            }
            b bVar2 = new b(hVar, i7, str, str2, numA, bVar);
            if (dVarB != null) {
                Trace.endSection();
            }
            return bVar2;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    private final com.google.android.libraries.navigation.internal.jp.f y(com.google.android.libraries.navigation.internal.fz.h hVar, final com.google.android.libraries.navigation.internal.ju.w wVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.logRequestInternal");
        try {
            final u uVarX = x(hVar, null);
            this.f27090r.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.x
                @Override // java.lang.Runnable
                public final void run() {
                    ae aeVar = this.f27191a;
                    u uVar = uVarX;
                    com.google.android.libraries.navigation.internal.ju.w wVar2 = wVar;
                    try {
                        com.google.android.libraries.navigation.internal.jv.q qVar = new com.google.android.libraries.navigation.internal.jv.q();
                        qVar.f27042a = new com.google.android.libraries.navigation.internal.ju.ac(ao.AUTOMATED);
                        qVar.f27049h = ((b) uVar).f27130f;
                        qVar.f27046e = ((com.google.android.libraries.navigation.internal.ju.h) wVar2).f26973a;
                        com.google.android.libraries.navigation.internal.ys.bj bjVar = (com.google.android.libraries.navigation.internal.ys.bj) bk.f40756a.q();
                        bs bsVar = ((com.google.android.libraries.navigation.internal.ju.h) wVar2).f26974b;
                        if (bsVar != null) {
                            if (!bjVar.f15117b.G()) {
                                bjVar.x();
                            }
                            bk bkVar = (bk) bjVar.f15117b;
                            bkVar.f40761e = bsVar;
                            bkVar.f40758b |= 1024;
                            qVar.b((bk) bjVar.v());
                        }
                        com.google.android.libraries.navigation.internal.jv.r rVarA = qVar.a();
                        ak akVar = (ak) al.f13174a.q();
                        int i7 = ((com.google.android.libraries.navigation.internal.ys.p) ((com.google.android.libraries.navigation.internal.ju.h) wVar2).f26973a).f40853a;
                        if (!akVar.f15117b.G()) {
                            akVar.x();
                        }
                        al alVar = (al) akVar.f15117b;
                        alVar.f13176b |= 64;
                        alVar.f13179e = i7;
                        rVarA.i((al) akVar.v());
                        aeVar.p(rVarA, uVar);
                        synchronized (aeVar.f27080g) {
                            try {
                                Iterator it = aeVar.f27080g.iterator();
                                while (it.hasNext()) {
                                    ((com.google.android.libraries.navigation.internal.jp.m) it.next()).a();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        aeVar.r(th2, "Failed to log request");
                    }
                }
            });
            com.google.android.libraries.navigation.internal.jp.f fVarB = com.google.android.libraries.navigation.internal.jp.f.b(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK, ((b) uVarX).f27127c);
            if (dVarB != null) {
                Trace.endSection();
            }
            return fVarB;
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

    @Override // com.google.android.libraries.navigation.internal.ih.e
    public final void a(com.google.android.libraries.navigation.internal.za.e eVar) {
        g gVar = this.I;
        synchronized (gVar) {
            for (int i7 = 0; i7 < eVar.b(); i7++) {
                try {
                    gVar.f27135a.add(Integer.valueOf(eVar.a(i7)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final int b(com.google.android.libraries.navigation.internal.jo.a aVar) {
        ar.q(aVar);
        return ((t) this.f27074a.a()).f27183e.getAndIncrement();
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final com.google.android.libraries.navigation.internal.jp.e c(com.google.android.libraries.navigation.internal.jp.d dVar, com.google.android.libraries.navigation.internal.ju.ab abVar) {
        return s(dVar, new com.google.android.libraries.navigation.internal.ju.ac(ao.TAP), abVar);
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final com.google.android.libraries.navigation.internal.jp.e d(com.google.android.libraries.navigation.internal.jp.d dVar, com.google.android.libraries.navigation.internal.ju.ac acVar, com.google.android.libraries.navigation.internal.ju.ab abVar) {
        return s(dVar, acVar, abVar);
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final com.google.android.libraries.navigation.internal.js.c e(final com.google.android.libraries.navigation.internal.jv.c cVar) {
        com.google.android.libraries.navigation.internal.fz.h hVar = this.f27081h;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.logInternal");
        try {
            final u uVarX = x(hVar, cVar);
            this.f27090r.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.w
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f27188a.p(cVar, uVarX);
                    } catch (Throwable unused) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 735)).p("Failed to log event");
                    }
                }
            });
            com.google.android.libraries.navigation.internal.js.c cVar2 = (com.google.android.libraries.navigation.internal.js.c) com.google.android.libraries.navigation.internal.js.c.b(((b) uVarX).f27127c).c();
            if (dVarB != null) {
                Trace.endSection();
            }
            return cVar2;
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

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final com.google.android.libraries.navigation.internal.js.c f(com.google.android.libraries.navigation.internal.ju.ad adVar) {
        cf cfVarA = adVar.a();
        ar.q(cfVarA);
        com.google.android.libraries.navigation.internal.ju.x xVar = (com.google.android.libraries.navigation.internal.ju.x) adVar;
        if (xVar.f27000b == null) {
            xVar.f27000b = Integer.valueOf(((t) this.f27074a.a()).f27182d.getAndIncrement());
        }
        com.google.android.libraries.navigation.internal.js.c cVarE = e(new com.google.android.libraries.navigation.internal.jv.m(adVar, this.f27075b));
        com.google.android.libraries.navigation.internal.ki.a aVar = this.f27085m;
        if (aVar != null) {
            cfVarA.a();
            aVar.a();
        }
        if (!com.google.android.libraries.navigation.internal.ju.ad.f26959c.contains(adVar.a())) {
            synchronized (this.f27096x) {
                try {
                    if (!am.a(this.f27097y, cfVarA)) {
                        if (this.f27097y != null) {
                            this.f27098z.clear();
                        }
                        this.f27097y = cfVarA;
                    }
                    if (this.A == null) {
                        t tVar = (t) this.f27074a.a();
                        int andIncrement = tVar.f27183e.getAndIncrement();
                        this.B = andIncrement;
                        this.A = com.google.android.libraries.navigation.internal.js.a.c(tVar.f27186h, andIncrement);
                        this.f27075b.c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f fVar = this.f27078e;
            int iA = cfVarA.a();
            long epochMilli = this.f27075b.g().toEpochMilli();
            synchronized (fVar.f27134b) {
                fVar.f27134b.add(new a(iA, epochMilli));
            }
        }
        return cVarE;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final String g() {
        t tVar = (t) this.f27074a.a();
        return com.google.android.libraries.navigation.internal.js.a.c(tVar.f27186h, tVar.f27183e.getAndIncrement());
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void h(com.google.android.libraries.navigation.internal.jo.a aVar, com.google.android.libraries.navigation.internal.ju.ab abVar) {
        ar.q(aVar);
        synchronized (this.f27096x) {
            this.f27098z.add(abVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void i(com.google.android.libraries.navigation.internal.jo.a aVar, com.google.android.libraries.navigation.internal.ju.ab abVar, int i7) {
        ar.q(aVar);
        synchronized (this.f27093u) {
            try {
                Iterator it = this.f27093u.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.jp.j) it.next()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void j(com.google.android.libraries.navigation.internal.ju.t tVar) {
        String str = e(new com.google.android.libraries.navigation.internal.jv.k(this.f27075b, tVar)).f26936a;
        ar.k(tVar.f26993c == null);
        tVar.f26993c = str;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void k() {
        com.google.android.libraries.navigation.internal.mz.i.b();
        if (this.C == 0) {
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f27082j;
            ad adVar = this.f27092t;
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.jp.i.class, new af(com.google.android.libraries.navigation.internal.jp.i.class, adVar, ap.DANGEROUS_PUBLISHER_THREAD));
            eVar.c(adVar, fvVar.a());
            ((com.google.android.libraries.navigation.internal.dq.c) this.f27077d.a()).d().e(this.F, this.f27084l);
            this.f27089q.c();
        }
        this.C++;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void l() {
        com.google.android.libraries.navigation.internal.mz.i.b();
        int i7 = this.C;
        if (i7 <= 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f27073i.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(String.format("startCount value is %s, and it should not be negative. Make sure you have started the UE3 reporter first before stopping it.", Integer.valueOf(i7))))).F((char) 740)).o();
            return;
        }
        int i8 = i7 - 1;
        this.C = i8;
        if (i8 == 0) {
            com.google.android.libraries.navigation.internal.jv.g gVar = new com.google.android.libraries.navigation.internal.jv.g(this.f27075b.c());
            p(gVar, x(this.f27081h, gVar));
            this.f27082j.e(this.f27092t);
            ((com.google.android.libraries.navigation.internal.dq.c) this.f27077d.a()).d().h(this.F);
            u(true);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void m(ez ezVar, String str) {
        if (this.E.e(str) != null) {
            return;
        }
        this.E.m(str, ezVar);
        com.google.android.libraries.navigation.internal.jv.n nVar = new com.google.android.libraries.navigation.internal.jv.n(ezVar, str, this.f27075b);
        nVar.i(null);
        e(nVar);
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void n(com.google.android.libraries.navigation.internal.ju.w wVar) {
        y(this.f27081h, wVar);
    }

    @Override // com.google.android.libraries.navigation.internal.jp.n
    public final void o(Throwable th) {
        com.google.android.libraries.navigation.internal.yu.f fVar = (com.google.android.libraries.navigation.internal.yu.f) com.google.android.libraries.navigation.internal.yu.g.f41355a.q();
        String name = th.getClass().getName();
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        bi biVar = fVar.f15117b;
        com.google.android.libraries.navigation.internal.yu.g gVar = (com.google.android.libraries.navigation.internal.yu.g) biVar;
        gVar.f41357b |= 1;
        gVar.f41358c = name;
        if (!biVar.G()) {
            fVar.x();
        }
        com.google.android.libraries.navigation.internal.yu.g gVar2 = (com.google.android.libraries.navigation.internal.yu.g) fVar.f15117b;
        gVar2.f41357b |= 4;
        gVar2.f41360e = true;
        com.google.android.libraries.navigation.internal.na.p pVar = ((com.google.android.libraries.navigation.internal.na.i) this.f27087o.a()).a().f29182d;
        if (pVar == null) {
            pVar = com.google.android.libraries.navigation.internal.na.p.f29209a;
        }
        if (pVar.f29223n) {
            ds dsVar = (ds) dt.f41281a.q();
            dq dqVarA = com.google.android.libraries.navigation.internal.kb.o.a(th);
            if (!dsVar.f15117b.G()) {
                dsVar.x();
            }
            dt dtVar = (dt) dsVar.f15117b;
            dr drVar = (dr) dqVarA.v();
            drVar.getClass();
            dtVar.f41284c = drVar;
            dtVar.f41283b |= 1;
            while (th != null) {
                th = th.getCause();
                if (th != null) {
                    dq dqVarA2 = com.google.android.libraries.navigation.internal.kb.o.a(th);
                    if (!dsVar.f15117b.G()) {
                        dsVar.x();
                    }
                    dt dtVar2 = (dt) dsVar.f15117b;
                    dr drVar2 = (dr) dqVarA2.v();
                    drVar2.getClass();
                    bz bzVar = dtVar2.f41285d;
                    if (!bzVar.c()) {
                        dtVar2.f41285d = bi.y(bzVar);
                    }
                    dtVar2.f41285d.add(drVar2);
                }
            }
            if (!fVar.f15117b.G()) {
                fVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.g gVar3 = (com.google.android.libraries.navigation.internal.yu.g) fVar.f15117b;
            dt dtVar3 = (dt) dsVar.v();
            dtVar3.getClass();
            gVar3.f41361f = dtVar3;
            gVar3.f41357b |= 8;
        }
        try {
            boolean zB = this.f27083k.b();
            if (!fVar.f15117b.G()) {
                fVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.g gVar4 = (com.google.android.libraries.navigation.internal.yu.g) fVar.f15117b;
            gVar4.f41357b |= 2;
            gVar4.f41359d = zB;
        } catch (com.google.android.libraries.navigation.internal.hp.p unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 739)).p("Unable to determine if app is in foreground");
        }
        com.google.android.libraries.navigation.internal.yu.e eVar = (com.google.android.libraries.navigation.internal.yu.e) com.google.android.libraries.navigation.internal.yu.i.f41388a.q();
        com.google.android.libraries.navigation.internal.aef.f fVar2 = com.google.android.libraries.navigation.internal.aef.f.APP_CRASHED;
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        bi biVar2 = eVar.f15117b;
        com.google.android.libraries.navigation.internal.yu.i iVar = (com.google.android.libraries.navigation.internal.yu.i) biVar2;
        iVar.f41391c = fVar2.M;
        iVar.f41390b |= 1;
        if (!biVar2.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.yu.i iVar2 = (com.google.android.libraries.navigation.internal.yu.i) eVar.f15117b;
        com.google.android.libraries.navigation.internal.yu.g gVar5 = (com.google.android.libraries.navigation.internal.yu.g) fVar.v();
        gVar5.getClass();
        iVar2.f41392d = gVar5;
        iVar2.f41390b |= 128;
        com.google.android.libraries.navigation.internal.jv.a aVar = new com.google.android.libraries.navigation.internal.jv.a(this.f27075b, (com.google.android.libraries.navigation.internal.yu.i) eVar.v());
        p(aVar, x(this.f27081h, aVar));
        u(false);
    }

    public final void p(com.google.android.libraries.navigation.internal.jv.c cVar, u uVar) {
        String str;
        com.google.android.libraries.navigation.internal.za.e eVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.logImmediately");
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("UserEvent3ReporterAsyncImpl.processEventForSending");
            try {
                if (((b) uVar).f27125a.g()) {
                    cVar.g();
                }
                Integer num = ((b) uVar).f27129e;
                if (num != null) {
                    cVar.m(num.intValue());
                }
                cVar.h(((b) uVar).f27127c);
                al alVarD = cVar.d();
                if (alVarD == null) {
                    alVarD = al.f13174a;
                }
                int i7 = alVarD.f13176b;
                if ((i7 & 1) == 0 || ((i7 & 2) == 0 && ((b) uVar).f27128d != null)) {
                    bb bbVar = (bb) alVarD.H(5);
                    bbVar.z(alVarD);
                    ak akVar = (ak) bbVar;
                    if ((alVarD.f13176b & 1) == 0) {
                        String str2 = ((b) uVar).f27127c;
                        if (!akVar.f15117b.G()) {
                            akVar.x();
                        }
                        al alVar = (al) akVar.f15117b;
                        alVar.f13176b |= 1;
                        alVar.f13177c = str2;
                    }
                    if ((alVarD.f13176b & 2) == 0 && (str = ((b) uVar).f27128d) != null) {
                        if (!akVar.f15117b.G()) {
                            akVar.x();
                        }
                        al alVar2 = (al) akVar.f15117b;
                        alVar2.f13176b |= 2;
                        alVar2.f13178d = str;
                    }
                    alVarD = (al) akVar.v();
                }
                if (cVar instanceof com.google.android.libraries.navigation.internal.jv.g) {
                    final com.google.android.libraries.navigation.internal.jv.g gVar = (com.google.android.libraries.navigation.internal.jv.g) cVar;
                    gVar.u(((b) uVar).f27126b);
                    gVar.r((com.google.android.libraries.navigation.internal.ys.d) this.f27088p.a());
                    com.google.android.libraries.navigation.internal.hp.n.a(com.google.android.libraries.navigation.internal.ay.c.a(), new Consumer() { // from class: com.google.android.libraries.navigation.internal.jw.ab
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj) {
                            gVar.s((com.google.android.libraries.navigation.internal.yu.m) obj);
                        }
                    });
                    gVar.o(((com.google.android.libraries.navigation.internal.jp.h) this.J.a()).a());
                    g gVar2 = this.I;
                    synchronized (gVar2) {
                        try {
                            if (gVar2.f27135a.isEmpty()) {
                                eVar = com.google.android.libraries.navigation.internal.za.e.f42210a;
                            } else {
                                int size = gVar2.f27135a.size();
                                int[] iArr = new int[size];
                                Iterator it = gVar2.f27135a.iterator();
                                int i8 = 0;
                                while (it.hasNext()) {
                                    iArr[i8] = ((Integer) it.next()).intValue();
                                    i8++;
                                }
                                gVar2.f27135a.clear();
                                Arrays.sort(iArr);
                                eVar = size == 0 ? com.google.android.libraries.navigation.internal.za.e.f42210a : new com.google.android.libraries.navigation.internal.za.e(Arrays.copyOf(iArr, size));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    gVar.t(eVar.f());
                }
                cVar.i(alVarD);
                cVar.j(((com.google.android.libraries.navigation.internal.gq.b) this.K.a()).f25111a);
                if (dVarB2 != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.navigation.internal.fz.h hVar = ((b) uVar).f27125a;
                ((t) this.f27074a.a()).b();
                if (hVar.aj()) {
                    this.H.add(cVar);
                } else {
                    v(hVar, cVar);
                }
                this.f27086n.a();
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th2) {
                if (dVarB2 != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    public final void q(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.fz.h hVar2, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.ys.p pVar, an anVar) {
        ar.k(!hVar.aj());
        com.google.android.libraries.navigation.internal.jv.c cVar = (com.google.android.libraries.navigation.internal.jv.c) this.H.poll();
        while (cVar != null) {
            ej ejVar = (ej) anVar.f();
            if (ejVar != null && (cVar instanceof com.google.android.libraries.navigation.internal.jv.g)) {
                ((com.google.android.libraries.navigation.internal.jv.g) cVar).v(ejVar);
            }
            v(hVar, cVar);
            cVar = (com.google.android.libraries.navigation.internal.jv.c) this.H.poll();
        }
        if (z6) {
            w();
        }
        if (pVar != null && !hVar2.aj() && hVar2.equals(hVar)) {
            t(hVar2, pVar);
        }
        if (z7) {
            this.f27095w.b(Integer.valueOf(((t) this.f27074a.a()).f27183e.getAndIncrement()));
        }
        if (pVar == null || hVar2.aj() || hVar2.equals(hVar)) {
            return;
        }
        t(hVar2, pVar);
    }

    public final void r(final Throwable th, final String str) {
        this.f27091s.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.jw.y
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.ya.bx.c(th);
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(738)).p(str);
            }
        });
    }
}
