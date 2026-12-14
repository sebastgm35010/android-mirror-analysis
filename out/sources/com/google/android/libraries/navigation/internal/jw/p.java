package com.google.android.libraries.navigation.internal.jw;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.cf;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class p extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f27152d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.jw.p");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.n f27154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f27155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f27156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ju.ad f27157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.js.c f27158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f27159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f27160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jq.a f27161l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.js.c f27163n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ju.r f27165p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("loggedImpressionsCache")
    final LinkedHashMap f27153c = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f27162m = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27164o = false;

    public p(com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.ju.ad adVar, com.google.android.libraries.navigation.internal.js.c cVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f27157h = adVar;
        this.f27158i = cVar;
        this.f27159j = bVar.c();
        this.f27154e = nVar;
        this.f27155f = bVar;
        this.f27156g = aVar;
        com.google.android.libraries.navigation.internal.js.c cVarA = cVar.a(nVar.b(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK));
        this.f27163n = cVarA;
        this.f27165p = com.google.android.libraries.navigation.internal.ju.r.e(cVarA, 0, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        this.f27160k = true;
        this.f27161l = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x001b, B:11:0x0033, B:29:0x006c, B:31:0x007c, B:32:0x0083, B:34:0x0085, B:36:0x008b, B:38:0x009a, B:39:0x00af, B:37:0x008e, B:15:0x003a, B:17:0x0046, B:28:0x0067, B:20:0x004b, B:22:0x0054, B:25:0x0061, B:24:0x005e), top: B:50:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0085 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x001b, B:11:0x0033, B:29:0x006c, B:31:0x007c, B:32:0x0083, B:34:0x0085, B:36:0x008b, B:38:0x009a, B:39:0x00af, B:37:0x008e, B:15:0x003a, B:17:0x0046, B:28:0x0067, B:20:0x004b, B:22:0x0054, B:25:0x0061, B:24:0x005e), top: B:50:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x001b, B:11:0x0033, B:29:0x006c, B:31:0x007c, B:32:0x0083, B:34:0x0085, B:36:0x008b, B:38:0x009a, B:39:0x00af, B:37:0x008e, B:15:0x003a, B:17:0x0046, B:28:0x0067, B:20:0x004b, B:22:0x0054, B:25:0x0061, B:24:0x005e), top: B:50:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:9:0x001b, B:11:0x0033, B:29:0x006c, B:31:0x007c, B:32:0x0083, B:34:0x0085, B:36:0x008b, B:38:0x009a, B:39:0x00af, B:37:0x008e, B:15:0x003a, B:17:0x0046, B:28:0x0067, B:20:0x004b, B:22:0x0054, B:25:0x0061, B:24:0x005e), top: B:50:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    private final com.google.android.libraries.navigation.internal.jp.d f(com.google.android.libraries.navigation.internal.ju.ab abVar, an anVar) {
        i iVar;
        com.google.android.libraries.navigation.internal.ju.r rVar;
        com.google.android.libraries.navigation.internal.jp.d dVarA;
        com.google.android.libraries.navigation.internal.ju.r rVar2;
        com.google.android.libraries.navigation.internal.ju.r rVar3;
        cf cfVar;
        an anVarI;
        cf cfVar2;
        int iA;
        if (!abVar.k()) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f27152d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(String.format("Invalid Ue3LoggingCommonParams: %s, see http://go/gmm-logging-errors#general-validity.", abVar)))).F((char) 731)).o();
            return com.google.android.libraries.navigation.internal.jp.d.f26924a;
        }
        if (anVar.g()) {
            com.google.android.libraries.navigation.internal.jn.d.g((View) anVar.c(), abVar);
        }
        d.a(abVar);
        synchronized (this.f27153c) {
            try {
                int size = this.f27162m.size() + 1;
                long jC = this.f27155f.c();
                long j7 = this.f27159j;
                if (anVar.g()) {
                    ViewParent parent = ((View) anVar.c()).getParent();
                    while (true) {
                        if (parent != null) {
                            if ((parent instanceof View) && (dVarA = com.google.android.libraries.navigation.internal.jn.d.a((View) parent)) != null) {
                                if (this.f27158i.equals(dVarA.f26926c)) {
                                    com.google.android.libraries.navigation.internal.ju.r rVar4 = dVarA.f26925b;
                                    if (rVar4 != null) {
                                        rVar2 = rVar4;
                                    }
                                }
                                iVar = new i(abVar, jC, j7, size, rVar2);
                                rVar3 = (com.google.android.libraries.navigation.internal.ju.r) this.f27153c.get(iVar);
                                if (rVar3 != null) {
                                    return new com.google.android.libraries.navigation.internal.jp.d(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK, rVar3, this);
                                }
                                com.google.android.libraries.navigation.internal.js.c cVar = this.f27163n;
                                cfVar = abVar.f26946f;
                                if (cfVar == null) {
                                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                                } else {
                                    anVarI = an.i(Integer.valueOf(cfVar.a()));
                                }
                                com.google.android.libraries.navigation.internal.ju.r rVarE = com.google.android.libraries.navigation.internal.ju.r.e(cVar, size, anVarI);
                                this.f27153c.put(iVar, rVarE);
                                this.f27162m.add(iVar);
                                com.google.android.libraries.navigation.internal.jp.n nVar = this.f27154e;
                                com.google.android.libraries.navigation.internal.jo.a aVar = com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK;
                                nVar.h(aVar, abVar);
                                cfVar2 = ((com.google.android.libraries.navigation.internal.ju.x) this.f27157h).f26999a.f26946f;
                                if (cfVar2 != null) {
                                    iA = cfVar2.a();
                                } else {
                                    iA = -1;
                                }
                                this.f27154e.i(aVar, abVar, iA);
                                return new com.google.android.libraries.navigation.internal.jp.d(aVar, rVarE, this);
                            }
                            parent = parent.getParent();
                        }
                        rVar = this.f27165p;
                    }
                } else {
                    rVar = this.f27165p;
                }
                rVar2 = rVar;
                iVar = new i(abVar, jC, j7, size, rVar2);
                rVar3 = (com.google.android.libraries.navigation.internal.ju.r) this.f27153c.get(iVar);
                if (rVar3 != null) {
                    return new com.google.android.libraries.navigation.internal.jp.d(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK, rVar3, this);
                }
                com.google.android.libraries.navigation.internal.js.c cVar2 = this.f27163n;
                cfVar = abVar.f26946f;
                if (cfVar == null) {
                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                } else {
                    anVarI = an.i(Integer.valueOf(cfVar.a()));
                }
                com.google.android.libraries.navigation.internal.ju.r rVarE2 = com.google.android.libraries.navigation.internal.ju.r.e(cVar2, size, anVarI);
                this.f27153c.put(iVar, rVarE2);
                this.f27162m.add(iVar);
                com.google.android.libraries.navigation.internal.jp.n nVar2 = this.f27154e;
                com.google.android.libraries.navigation.internal.jo.a aVar2 = com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK;
                nVar2.h(aVar2, abVar);
                cfVar2 = ((com.google.android.libraries.navigation.internal.ju.x) this.f27157h).f26999a.f26946f;
                if (cfVar2 != null) {
                    iA = cfVar2.a();
                } else {
                    iA = -1;
                }
                this.f27154e.i(aVar2, abVar, iA);
                return new com.google.android.libraries.navigation.internal.jp.d(aVar2, rVarE2, this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jp.g
    public final com.google.android.libraries.navigation.internal.jp.d a(View view) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        com.google.android.libraries.navigation.internal.ju.ab abVarC = com.google.android.libraries.navigation.internal.jn.d.c(view);
        ar.q(abVarC);
        return f(abVarC, an.i(view));
    }

    @Override // com.google.android.libraries.navigation.internal.jp.g
    public final com.google.android.libraries.navigation.internal.jp.d b(com.google.android.libraries.navigation.internal.ju.ab abVar) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        return f(abVar, com.google.android.libraries.navigation.internal.ya.a.f39427a);
    }

    @Override // com.google.android.libraries.navigation.internal.jw.k, com.google.android.libraries.navigation.internal.jp.g
    public final com.google.android.libraries.navigation.internal.jq.a c() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.g
    public final com.google.android.libraries.navigation.internal.js.c d() {
        return this.f27158i;
    }

    @Override // com.google.android.libraries.navigation.internal.jp.g
    public final void e() {
        com.google.android.libraries.navigation.internal.jv.s sVar;
        ak akVar;
        synchronized (this.f27153c) {
            try {
                if (this.f27162m.isEmpty()) {
                    return;
                }
                synchronized (this.f27153c) {
                    try {
                        com.google.android.libraries.navigation.internal.ju.ab abVar = ((com.google.android.libraries.navigation.internal.ju.x) this.f27157h).f26999a;
                        d.a(abVar);
                        sVar = new com.google.android.libraries.navigation.internal.jv.s(this.f27162m, an.h(abVar), this.f27155f, this.f27159j, this.f27156g, this.f27164o);
                        String str = this.f27163n.f26936a;
                        if (str.isEmpty()) {
                            ((com.google.android.libraries.navigation.internal.ye.h) f27152d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(732)).p("Error encoding event id during impression flushing");
                        } else {
                            sVar.h(str);
                        }
                        com.google.android.libraries.navigation.internal.yw.d dVarA = com.google.android.libraries.navigation.internal.js.a.a(this.f27163n.f26936a);
                        ar.q(dVarA);
                        sVar.u(((Long) ((dVarA.f42061b & 2) != 0 ? an.i(Long.valueOf(dVarA.f42063d)) : com.google.android.libraries.navigation.internal.ya.a.f39427a).e(0L)).intValue());
                        String str2 = this.f27164o ? ((com.google.android.libraries.navigation.internal.ju.c) this.f27165p).f26962a.f26936a : this.f27158i.f26936a;
                        if (sVar.d() == null) {
                            akVar = (ak) al.f13174a.q();
                        } else {
                            al alVarD = sVar.d();
                            bb bbVar = (bb) alVarD.H(5);
                            bbVar.z(alVarD);
                            akVar = (ak) bbVar;
                        }
                        if (!akVar.f15117b.G()) {
                            akVar.x();
                        }
                        al alVar = (al) akVar.f15117b;
                        al alVar2 = al.f13174a;
                        alVar.f13176b |= 2;
                        alVar.f13178d = str2;
                        sVar.i((al) akVar.v());
                        this.f27162m = new ArrayList();
                        this.f27153c.clear();
                        this.f27163n = this.f27158i.a(this.f27154e.b(com.google.android.libraries.navigation.internal.jo.a.I_AM_THE_FRAMEWORK));
                        this.f27164o = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f27154e.e(sVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
