package com.google.android.libraries.navigation.internal.pf;

import android.os.SystemClock;
import android.util.Log;
import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
final class bu implements Callable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bk f31572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.by f31573e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bq f31576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ct f31577i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f31569a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f31570b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f31571c = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Semaphore f31575g = new Semaphore(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile com.google.android.libraries.navigation.internal.ze.by f31574f = null;

    public bu(bq bqVar, ct ctVar, com.google.android.libraries.navigation.internal.ze.bk bkVar, Executor executor) {
        this.f31576h = bqVar;
        this.f31577i = ctVar;
        this.f31572d = bkVar;
        com.google.android.libraries.navigation.internal.ze.by byVar = new com.google.android.libraries.navigation.internal.ze.by();
        this.f31573e = byVar;
        com.google.android.libraries.navigation.internal.io.n.a(byVar, executor);
    }

    final synchronized void a() {
        this.f31571c = true;
        notifyAll();
    }

    final synchronized void b() {
        this.f31570b = true;
        notifyAll();
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        boolean z6;
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        boolean zC;
        while (true) {
            List<bp> list = null;
            if (this.f31570b) {
                break;
            }
            long jC = Long.MAX_VALUE;
            while (!this.f31570b) {
                long jA = this.f31576h.f31540u.a();
                if (this.f31571c) {
                    bq bqVar = this.f31576h;
                    synchronized (bqVar.f31521b) {
                        ArrayList arrayList = bqVar.f31523d;
                        bqVar.f31523d = bqVar.f31522c;
                        bqVar.f31522c = arrayList;
                        arrayList.clear();
                    }
                    int size = bqVar.f31523d.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        bqVar.f31531l = true;
                        br brVar = (br) bqVar.f31523d.get(i7);
                        int i8 = brVar.f31555b;
                        int i9 = i8 - 1;
                        if (i8 == 0) {
                            throw null;
                        }
                        if (i9 != 0) {
                            if (i9 == 1) {
                                if (bqVar.f31529j.remove(brVar.f31554a)) {
                                    brVar.f31554a.d(bqVar);
                                } else {
                                    ((com.google.android.libraries.navigation.internal.ye.h) bq.f31520a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(890)).s("Failed to remove LabelSource: %s", brVar.f31554a);
                                }
                            }
                        } else if (bqVar.f31529j.contains(brVar.f31554a)) {
                            ((com.google.android.libraries.navigation.internal.ye.h) bq.f31520a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(889)).s("LabelSource is already added: %s", brVar.f31554a);
                        } else {
                            bqVar.f31529j.add(brVar.f31554a);
                            brVar.f31554a.aa(bqVar);
                        }
                        brVar.a();
                        bqVar.f31528i.g(brVar);
                    }
                    bqVar.f31523d.clear();
                    int size2 = bqVar.f31529j.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size2) {
                            jC = jA;
                            break;
                        }
                        cs csVar = (cs) bqVar.f31529j.get(i10);
                        if (csVar instanceof eq) {
                            eq eqVar = (eq) csVar;
                            if (eqVar.Z() != com.google.android.libraries.navigation.internal.acg.an.GMM_INDOOR && eqVar.f()) {
                                if (jC != Long.MAX_VALUE) {
                                    break;
                                }
                                jC = ((long) this.f31576h.f31539t.c()) + jA;
                                break;
                            }
                        }
                        i10++;
                    }
                    this.f31571c = false;
                }
                long jB = com.google.android.libraries.navigation.internal.za.k.b(jC - jA, 0L, 2147483647L);
                if (jB == 0) {
                    break;
                }
                synchronized (this) {
                    if (!this.f31571c && !this.f31570b) {
                        try {
                            wait(jB);
                        } catch (InterruptedException e7) {
                            Thread.currentThread().interrupt();
                            throw new RuntimeException(e7);
                        }
                    }
                }
            }
            if (this.f31570b) {
                break;
            }
            try {
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelControllerImpl.runLabelPlacement");
                try {
                    this.f31575g.acquireUninterruptibly();
                    bq bqVar2 = this.f31576h;
                    ct ctVar = this.f31577i;
                    com.google.android.libraries.navigation.internal.qj.c.f33754e.f();
                    bqVar2.f31533n.b();
                    synchronized (bqVar2) {
                        try {
                            bt btVar = bqVar2.f31525f;
                            z6 = btVar.f31563h;
                            btVar.f31563h = false;
                            com.google.android.libraries.navigation.internal.pk.g gVar = bqVar2.f31534o;
                            ((com.google.android.libraries.navigation.internal.ow.cq) gVar).f30528b = ((com.google.android.libraries.navigation.internal.ow.cq) gVar).f30527a.r();
                            com.google.android.libraries.navigation.internal.ps.v vVar = ((com.google.android.libraries.navigation.internal.ow.cq) gVar).f30528b;
                            if (vVar != null) {
                                bqVar2.f31525f.f31562g = vVar.f32777b;
                            }
                            bt btVar2 = bqVar2.f31526g;
                            bt btVar3 = bqVar2.f31525f;
                            btVar2.f31556a = btVar3.f31556a;
                            btVar2.f31557b = btVar3.f31557b;
                            btVar2.f31564i = btVar3.f31564i;
                            btVar2.f31558c = btVar3.f31558c;
                            btVar2.f31559d = btVar3.f31559d;
                            btVar2.f31560e = btVar3.f31560e;
                            btVar2.f31561f = btVar3.f31561f;
                            btVar2.f31562g = btVar3.f31562g;
                            btVar2.f31568m = null;
                            btVar2.f31565j = btVar3.f31565j;
                            btVar2.f31566k = btVar3.f31566k;
                            btVar2.f31567l = btVar3.f31567l;
                            btVar3.f31567l = bqVar2.f31524e.a();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    bv bvVar = (bv) bqVar2.f31532m.get();
                    com.google.android.libraries.navigation.internal.ya.ar.q(bvVar);
                    com.google.android.libraries.navigation.internal.oj.t tVar = bvVar.f31578a;
                    if (bqVar2.f31530k) {
                        com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("LabelControllerImpl.runLabelPlacement - gatherOps");
                        try {
                            if (bqVar2.f31531l) {
                                cr crVar = bqVar2.f31527h;
                                crVar.f31651a.f31801a.clear();
                                crVar.f31654d.clear();
                                crVar.f31655e.clear();
                                crVar.f31652b.clear();
                                crVar.f31653c.clear();
                                crVar.f31656f.clear();
                                Iterator it = bqVar2.f31529j.iterator();
                                while (it.hasNext()) {
                                    ((cs) it.next()).Y(bqVar2.f31527h);
                                }
                                bqVar2.f31531l = false;
                            }
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                            com.google.android.libraries.navigation.internal.ol.d dVar = bqVar2.f31526g.f31556a;
                            com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
                            tVar.z(dVar);
                            bt btVar4 = bqVar2.f31526g;
                            tVar.A(btVar4.f31558c, btVar4.f31559d);
                            tVar.d(bqVar2.f31526g.f31557b);
                            com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("LabelControllerImpl.runLabelPlacement - onLabelingBegin");
                            try {
                                com.google.android.libraries.navigation.internal.ps.aq aqVar = bqVar2.f31526g.f31562g;
                                synchronized (bqVar2.f31536q) {
                                    erVarO = com.google.android.libraries.navigation.internal.yc.er.o(bqVar2.f31536q);
                                }
                                int size3 = erVarO.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    ((com.google.android.libraries.navigation.internal.nu.ac) erVarO.get(i11)).a(tVar, aqVar);
                                }
                                if (dVarB3 != null) {
                                    Trace.endSection();
                                }
                                cr crVar2 = bqVar2.f31527h;
                                bt btVar5 = bqVar2.f31526g;
                                ctVar.b(tVar, crVar2, btVar5.f31561f, btVar5.f31562g, z6, null, btVar5.f31565j);
                                bq.a aVar = bqVar2.f31533n;
                                synchronized (aVar) {
                                    try {
                                        cz czVar = ((ec) ctVar).f31753d;
                                        com.google.android.libraries.navigation.internal.nh.p pVar = czVar.f31684c;
                                        Boolean bool = Boolean.FALSE;
                                        pVar.c(bool);
                                        czVar.f31685d.c(bool);
                                        aVar.f31549c = false;
                                        aVar.f31548b = false;
                                        aVar.f31552f.c(Boolean.valueOf(aVar.c()));
                                        if (!aVar.f31550d.isEmpty()) {
                                            list = aVar.f31550d;
                                            aVar.f31550d = new ArrayList();
                                        }
                                        zC = aVar.c();
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                if (list != null) {
                                    for (bp bpVar : list) {
                                        bpVar.f31519b.execute(bpVar.f31518a);
                                    }
                                }
                                if (zC) {
                                    synchronized (bqVar2.f31535p) {
                                        try {
                                            Iterator it2 = bqVar2.f31535p.iterator();
                                            while (it2.hasNext()) {
                                                ((com.google.android.libraries.navigation.internal.nu.ab) it2.next()).W();
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    com.google.android.libraries.navigation.internal.kb.l lVar = bqVar2.f31526g.f31567l;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(lVar);
                                    lVar.a();
                                    if (Log.isLoggable("LabelingMetrics", 2)) {
                                        SystemClock.elapsedRealtime();
                                    }
                                    ((ec) ctVar).f31755f = false;
                                }
                                ((ec) ctVar).f31753d.e();
                            } catch (Throwable th4) {
                                if (dVarB3 != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th5) {
                                        th4.addSuppressed(th5);
                                    }
                                }
                                throw th4;
                            }
                        } catch (Throwable th6) {
                            if (dVarB2 != null) {
                                try {
                                    Trace.endSection();
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                }
                            }
                            throw th6;
                        }
                    } else {
                        ctVar.a();
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    this.f31575g.release();
                } catch (Throwable th8) {
                    if (dVarB != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th9) {
                            th8.addSuppressed(th9);
                        }
                    }
                    throw th8;
                }
            } catch (Throwable th10) {
                this.f31575g.release();
                throw th10;
            }
        }
        return null;
    }
}
