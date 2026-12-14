package com.google.android.libraries.navigation.internal.il;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.aef.y;
import com.google.android.libraries.navigation.internal.kd.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26519m;

    public i(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6, com.google.android.libraries.navigation.internal.aff.a aVar7, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aff.a aVar10, com.google.android.libraries.navigation.internal.aff.a aVar11, com.google.android.libraries.navigation.internal.aff.a aVar12, com.google.android.libraries.navigation.internal.aff.a aVar13) {
        this.f26507a = aVar;
        this.f26508b = aVar2;
        this.f26509c = aVar3;
        this.f26510d = aVar4;
        this.f26511e = aVar5;
        this.f26512f = aVar6;
        this.f26513g = aVar7;
        this.f26514h = aVar8;
        this.f26515i = aVar9;
        this.f26516j = aVar10;
        this.f26517k = aVar11;
        this.f26518l = aVar12;
        this.f26519m = aVar13;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.mz.b) this.f26508b).a();
        ((com.google.android.libraries.navigation.internal.mz.g) this.f26509c).a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f26510d.a();
        com.google.android.libraries.navigation.internal.hi.d dVar = (com.google.android.libraries.navigation.internal.hi.d) this.f26511e.a();
        com.google.android.libraries.navigation.internal.aei.a aVarC = com.google.android.libraries.navigation.internal.ael.e.c(this.f26512f);
        com.google.android.libraries.navigation.internal.aei.a aVarC2 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26513g);
        a aVarA = ((b) this.f26514h).a();
        com.google.android.libraries.navigation.internal.cm.c cVar = (com.google.android.libraries.navigation.internal.cm.c) this.f26515i.a();
        com.google.android.libraries.navigation.internal.hp.q qVarA = ((com.google.android.libraries.navigation.internal.hp.r) this.f26516j).a();
        com.google.android.libraries.navigation.internal.aei.a aVarC3 = com.google.android.libraries.navigation.internal.ael.e.c(this.f26517k);
        d dVar2 = (d) this.f26518l.a();
        com.google.android.libraries.navigation.internal.ie.c cVar2 = (com.google.android.libraries.navigation.internal.ie.c) this.f26519m.a();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("create ClientParametersManager");
        try {
            final r rVar = new r(aVarC2, dVar2, aVarA, cVar2, blVarA, cVar, dVar, aVarC, bVar, qVarA, aVarC3);
            blVarA.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.m
                /* JADX WARN: Code duplicated, block: B:77:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:90:? A[SYNTHETIC] */
                @Override // java.lang.Runnable
                public final void run() {
                    int i7;
                    final r rVar2 = rVar;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersManagerImpl.initialize");
                    try {
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersManagerImpl.loadParametersFromCache");
                        try {
                            long jC = rVar2.f26539e.c();
                            final com.google.android.libraries.navigation.internal.go.m mVarA = rVar2.f26536b.a();
                            synchronized (rVar2) {
                                try {
                                    int i8 = rVar2.f26544j;
                                    if (i8 == 3 || mVarA == null) {
                                        mVarA = com.google.android.libraries.navigation.internal.go.m.f25095a;
                                    } else {
                                        ar.a(!(i8 != 1));
                                    }
                                    y yVar = mVarA.f25101f;
                                    if (yVar == null) {
                                        yVar = y.f17677a;
                                    }
                                    String strA = aq.a(mVarA.f25098c);
                                    x xVar = yVar.f17681d;
                                    long j7 = yVar.f17682e;
                                    bz bzVar = yVar.f17680c;
                                    i7 = true != mVarA.equals(com.google.android.libraries.navigation.internal.go.m.f25095a) ? 2 : 3;
                                    rVar2.f26541g.ae(strA, xVar, j7, i7, bzVar);
                                    if (i7 == 2) {
                                        rVar2.f26542h = mVarA.f25100e;
                                    } else {
                                        rVar2.f26542h = 0L;
                                    }
                                    rVar2.f(i7);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersManagerImpl.loadParametersFromCache send broadcast");
                            try {
                                rVar2.f26545k.a(rVar2.f26541g, i7 == 3);
                                if (dVarB4 != null) {
                                    Trace.endSection();
                                }
                                final long jC2 = rVar2.f26539e.c() - jC;
                                rVar2.f26537c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.q
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        r rVar3 = rVar2;
                                        long j8 = jC2;
                                        com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("ClientParametersManagerImpl.loadParametersFromCache update metric");
                                        try {
                                            ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) rVar3.f26538d.a()).a(am.f27409d)).a(j8);
                                            an anVar = rVar3.f26541g.f26226a;
                                            try {
                                                if (rVar3.f26540f.b() && anVar.g()) {
                                                    ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.a) rVar3.f26538d.a()).a(am.f27410e)).a(((Long) anVar.c()).longValue());
                                                }
                                            } catch (com.google.android.libraries.navigation.internal.hp.p unused) {
                                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(696)).p("Unable to query process info");
                                            }
                                            if (dVarB5 != null) {
                                                Trace.endSection();
                                            }
                                        } catch (Throwable th2) {
                                            if (dVarB5 != null) {
                                                try {
                                                    Trace.endSection();
                                                } catch (Throwable th3) {
                                                    th2.addSuppressed(th3);
                                                }
                                            }
                                            throw th2;
                                        }
                                    }
                                });
                                if (dVarB3 != null) {
                                    Trace.endSection();
                                }
                                rVar2.f26537c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.il.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        r rVar3 = rVar2;
                                        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) rVar3.f26538d.a()).a(am.f27417l);
                                        com.google.android.libraries.navigation.internal.go.m mVar = mVarA;
                                        com.google.android.libraries.navigation.internal.go.m mVar2 = com.google.android.libraries.navigation.internal.go.m.f25095a;
                                        jVar.b(mVar.equals(mVar2) ? 2 : 1);
                                        try {
                                            if (rVar3.f26540f.b()) {
                                                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) rVar3.f26538d.a()).a(am.f27418m)).b(true != mVar.equals(mVar2) ? 1 : 2);
                                            }
                                        } catch (com.google.android.libraries.navigation.internal.hp.p unused) {
                                            ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.a) rVar3.f26538d.a()).a(am.f27418m)).b(0);
                                        }
                                    }
                                });
                                com.google.android.libraries.navigation.internal.xw.c.c(((com.google.android.libraries.navigation.internal.dq.c) rVar2.f26535a.a()).e(), new com.google.android.libraries.navigation.internal.io.s(new com.google.android.libraries.navigation.internal.io.q() { // from class: com.google.android.libraries.navigation.internal.il.o
                                    @Override // com.google.android.libraries.navigation.internal.io.q
                                    public final void a(Object obj) {
                                        rVar2.d(mVarA);
                                    }
                                }), ac.INSTANCE);
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th2) {
                                if (dVarB4 == null) {
                                    throw th2;
                                }
                                try {
                                    Trace.endSection();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                                if (dVarB2 != null) {
                                    throw th;
                                }
                                try {
                                    Trace.endSection();
                                    throw th;
                                } catch (Throwable th4) {
                                    th.addSuppressed(th4);
                                    throw th;
                                }
                            }
                        } catch (Throwable th5) {
                            if (dVarB3 == null) {
                                throw th5;
                            }
                            try {
                                Trace.endSection();
                                throw th5;
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                                throw th5;
                            }
                        }
                    } catch (Throwable th7) {
                        if (dVarB2 != null) {
                            throw th7;
                        }
                        Trace.endSection();
                        throw th7;
                    }
                }
            });
            if (dVarB != null) {
                Trace.endSection();
            }
            return rVar;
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
}
