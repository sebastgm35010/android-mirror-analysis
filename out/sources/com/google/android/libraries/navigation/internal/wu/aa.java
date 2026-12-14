package com.google.android.libraries.navigation.internal.wu;

import android.os.StrictMode;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f38954a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wp.x f38955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38956c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bk f38961h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f38964k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f38962i = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38957d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f38958e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f38959f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile bj f38963j = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ag f38960g = new ag();

    public aa(com.google.android.libraries.navigation.internal.wp.x xVar, String str, String str2, Set set) {
        this.f38955b = xVar;
        this.f38956c = str;
        this.f38964k = set;
        this.f38961h = new bk(xVar, str, "");
    }

    static /* synthetic */ boolean e(List list) {
        z zVar = f38954a;
        boolean z6 = false;
        if (list != null && !list.isEmpty()) {
            for (Map.Entry entry : zVar.f39118a.entrySet()) {
                if (list.contains(((com.google.android.libraries.navigation.internal.ya.ao) entry.getKey()).f39444a)) {
                    boolean z7 = ((aa) entry.getValue()).f38959f;
                    z6 = true;
                }
            }
        }
        return z6;
    }

    public final bj a() {
        com.google.android.libraries.navigation.internal.adh.x xVar;
        bj bjVarA = this.f38963j;
        if (bjVarA == null) {
            synchronized (this.f38962i) {
                try {
                    bjVarA = this.f38963j;
                    if (bjVarA == null) {
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                        try {
                            bjVarA = this.f38961h.a();
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            final bx bxVar = this.f38955b.f38863f;
                            if (!com.google.android.libraries.navigation.internal.mv.a.b(bxVar.f39071c) && !bxVar.f39071c.getPackageName().equals("com.google.android.gms") && bxVar.a().f38937g + TimeUnit.HOURS.toMillis(24L) < System.currentTimeMillis()) {
                                com.google.android.libraries.navigation.internal.ze.bl blVar = (com.google.android.libraries.navigation.internal.ze.bl) bxVar.f39073e.a();
                                com.google.android.libraries.navigation.internal.ya.ar.q(blVar);
                                com.google.android.libraries.navigation.internal.ze.j.i(com.google.android.libraries.navigation.internal.ze.an.q(com.google.android.libraries.navigation.internal.ze.ax.h((com.google.android.libraries.navigation.internal.ze.bh) bxVar.f39076h.a())), new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.wu.bt
                                    @Override // com.google.android.libraries.navigation.internal.ze.t
                                    public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                                        return com.google.android.libraries.navigation.internal.ze.ax.h((com.google.android.libraries.navigation.internal.ze.bh) bxVar.f39075g.a());
                                    }
                                }, blVar);
                            }
                            if (this.f38961h.b() || !bjVarA.a().isEmpty()) {
                                this.f38955b.d().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.p
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f39104a.b();
                                    }
                                });
                                i iVar = this.f38955b.f38860c;
                                bm bmVar = bjVarA.f39035a;
                                if (bmVar != null) {
                                    xVar = bmVar.f39047d;
                                } else {
                                    com.google.android.libraries.navigation.internal.wt.k kVar = bjVarA.f39036b;
                                    com.google.android.libraries.navigation.internal.ya.ar.q(kVar);
                                    xVar = kVar.f38929c.f38905c;
                                }
                                Set set = this.f38964k;
                                String str = this.f38956c;
                                if (!set.isEmpty() && !((m) iVar).f39098a.getAndSet(true)) {
                                    com.google.android.libraries.navigation.internal.kq.k.g(new l(iVar));
                                }
                                byte[] bArrB = xVar.B();
                                byte[][] bArr = com.google.android.libraries.navigation.internal.ls.l.f28499a;
                                h hVar = new h(new com.google.android.libraries.navigation.internal.ls.l("", bArrB, bArr, bArr, bArr, bArr, null, null, null, null), str);
                                ((m) iVar).f39100c.put(str, hVar);
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    m.b(hVar, (String) it.next(), ((m) iVar).f39102e);
                                }
                                this.f38955b.d().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.q
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        final aa aaVar = this.f39105a;
                                        String str2 = aaVar.f38957d;
                                        if (str2.equals("")) {
                                            return;
                                        }
                                        final com.google.android.libraries.navigation.internal.ze.bh bhVarA = ai.a(aaVar.f38955b, aaVar.f38956c, str2);
                                        bhVarA.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.u
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                try {
                                                    com.google.android.libraries.navigation.internal.ze.ax.l(bhVarA);
                                                } catch (Exception unused) {
                                                }
                                            }
                                        }, aaVar.f38955b.d());
                                    }
                                });
                                if (this.f38961h.b()) {
                                    an anVar = this.f38955b.f38865h;
                                    com.google.android.libraries.navigation.internal.zg.b bVar = com.google.android.libraries.navigation.internal.zg.b.PROCESS_STABLE;
                                    r rVar = new r();
                                    Object objA = anVar.f38991a.a();
                                    if (((com.google.android.libraries.navigation.internal.ya.an) objA).g()) {
                                        anVar.f38993c.putIfAbsent(bVar, rVar);
                                        if (anVar.f38995e == null) {
                                            synchronized (anVar.f38994d) {
                                                try {
                                                    if (anVar.f38995e == null) {
                                                        anVar.f38995e = ((com.google.android.libraries.navigation.internal.wq.f) anVar.f38992b.a()).d(new am(anVar, (at) ((com.google.android.libraries.navigation.internal.ya.an) objA).c()));
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                this.f38955b.d().execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.o
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f39103a.c();
                                    }
                                });
                                bjVarA = new bj(bm.f39043a, null);
                            }
                            this.f38963j = bjVarA;
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return bjVarA;
    }

    public final com.google.android.libraries.navigation.internal.ze.bh b() {
        String strA = a().a();
        return com.google.android.libraries.navigation.internal.ya.aq.c(strA) ? com.google.android.libraries.navigation.internal.ze.bc.f42320a : com.google.android.libraries.navigation.internal.ze.c.i(this.f38955b.b().a(strA), com.google.android.libraries.navigation.internal.wq.g.class, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.wu.v
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                com.google.android.libraries.navigation.internal.wq.g gVar = (com.google.android.libraries.navigation.internal.wq.g) obj;
                int i7 = gVar.f38897a;
                if (i7 == 29501 || i7 == 29537 || i7 == 29538 || i7 == 29539 || i7 == 29540 || i7 == 29541 || i7 == 29542 || i7 == 29543 || i7 == 29544) {
                    aa aaVar = this.f39111a;
                    if (!aaVar.f38961h.b()) {
                        aaVar.c();
                    }
                }
                return com.google.android.libraries.navigation.internal.ze.ax.f(gVar);
            }
        }, this.f38955b.d());
    }

    public final void c() {
        bk bkVar = this.f38961h;
        final com.google.android.libraries.navigation.internal.ze.bh bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(bkVar.f39039a.b().b(bkVar.f39040b, this.f38957d), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.wu.bg
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                com.google.android.libraries.navigation.internal.wq.b bVar = (com.google.android.libraries.navigation.internal.wq.b) obj;
                bl blVar = (bl) bm.f39043a.q();
                if (bVar == null) {
                    return (bm) blVar.v();
                }
                for (com.google.android.libraries.navigation.internal.wq.e eVar : bVar.f38880f) {
                    bn bnVar = (bn) bp.f39058a.q();
                    String str = eVar.f38896e;
                    if (!bnVar.f15117b.G()) {
                        bnVar.x();
                    }
                    bp bpVar = (bp) bnVar.f15117b;
                    str.getClass();
                    bpVar.f39060b |= 1;
                    bpVar.f39063e = str;
                    int iA = com.google.android.libraries.navigation.internal.wq.d.a(eVar.f38894c);
                    int i7 = iA - 1;
                    if (iA == 0) {
                        throw null;
                    }
                    if (i7 == 0) {
                        long jLongValue = eVar.f38894c == 1 ? ((Long) eVar.f38895d).longValue() : 0L;
                        if (!bnVar.f15117b.G()) {
                            bnVar.x();
                        }
                        bp bpVar2 = (bp) bnVar.f15117b;
                        bpVar2.f39061c = 2;
                        bpVar2.f39062d = Long.valueOf(jLongValue);
                    } else if (i7 == 1) {
                        boolean zBooleanValue = eVar.f38894c == 2 ? ((Boolean) eVar.f38895d).booleanValue() : false;
                        if (!bnVar.f15117b.G()) {
                            bnVar.x();
                        }
                        bp bpVar3 = (bp) bnVar.f15117b;
                        bpVar3.f39061c = 3;
                        bpVar3.f39062d = Boolean.valueOf(zBooleanValue);
                    } else if (i7 == 2) {
                        double dDoubleValue = eVar.f38894c == 3 ? ((Double) eVar.f38895d).doubleValue() : 0.0d;
                        if (!bnVar.f15117b.G()) {
                            bnVar.x();
                        }
                        bp bpVar4 = (bp) bnVar.f15117b;
                        bpVar4.f39061c = 4;
                        bpVar4.f39062d = Double.valueOf(dDoubleValue);
                    } else if (i7 == 3) {
                        String str2 = eVar.f38894c == 4 ? (String) eVar.f38895d : "";
                        if (!bnVar.f15117b.G()) {
                            bnVar.x();
                        }
                        bp bpVar5 = (bp) bnVar.f15117b;
                        str2.getClass();
                        bpVar5.f39061c = 5;
                        bpVar5.f39062d = str2;
                    } else {
                        if (i7 != 4) {
                            throw new IllegalStateException("No known flag type");
                        }
                        com.google.android.libraries.navigation.internal.adh.x xVar = eVar.f38894c == 5 ? (com.google.android.libraries.navigation.internal.adh.x) eVar.f38895d : com.google.android.libraries.navigation.internal.adh.x.f15339b;
                        if (!bnVar.f15117b.G()) {
                            bnVar.x();
                        }
                        bp bpVar6 = (bp) bnVar.f15117b;
                        xVar.getClass();
                        bpVar6.f39061c = 6;
                        bpVar6.f39062d = xVar;
                    }
                    bp bpVar7 = (bp) bnVar.v();
                    if (!blVar.f15117b.G()) {
                        blVar.x();
                    }
                    bm bmVar = (bm) blVar.f15117b;
                    bpVar7.getClass();
                    bz bzVar = bmVar.f39050g;
                    if (!bzVar.c()) {
                        bmVar.f39050g = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                    }
                    bmVar.f39050g.add(bpVar7);
                }
                String str3 = bVar.f38879e;
                if (!blVar.f15117b.G()) {
                    blVar.x();
                }
                bm bmVar2 = (bm) blVar.f15117b;
                str3.getClass();
                bmVar2.f39045b = 4 | bmVar2.f39045b;
                bmVar2.f39048e = str3;
                String str4 = bVar.f38877c;
                if (!blVar.f15117b.G()) {
                    blVar.x();
                }
                bm bmVar3 = (bm) blVar.f15117b;
                str4.getClass();
                bmVar3.f39045b |= 1;
                bmVar3.f39046c = str4;
                long j7 = bVar.f38883i;
                if (!blVar.f15117b.G()) {
                    blVar.x();
                }
                com.google.android.libraries.navigation.internal.adh.bi biVar = blVar.f15117b;
                bm bmVar4 = (bm) biVar;
                bmVar4.f39045b |= 8;
                bmVar4.f39049f = j7;
                if ((bVar.f38876b & 2) != 0) {
                    com.google.android.libraries.navigation.internal.adh.x xVar2 = bVar.f38878d;
                    if (!biVar.G()) {
                        blVar.x();
                    }
                    bm bmVar5 = (bm) blVar.f15117b;
                    xVar2.getClass();
                    bmVar5.f39045b |= 2;
                    bmVar5.f39047d = xVar2;
                }
                return (bm) blVar.v();
            }
        }, bkVar.f39039a.d());
        final bk bkVar2 = this.f38961h;
        Objects.requireNonNull(bkVar2);
        com.google.android.libraries.navigation.internal.ze.j.i(bhVarH, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.wu.s
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                final bm bmVar = (bm) obj;
                final bk bkVar3 = bkVar2;
                return com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.wu.bh
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws Exception {
                        bkVar3.c(bmVar);
                        return null;
                    }
                }, bkVar3.f39039a.d());
            }
        }, this.f38955b.d()).l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f39107a.d(bhVarH);
            }
        }, this.f38955b.d());
    }

    final /* synthetic */ void d(com.google.android.libraries.navigation.internal.ze.bh bhVar) {
        try {
            bj bjVar = new bj((bm) com.google.android.libraries.navigation.internal.ze.ax.l(bhVar), null);
            synchronized (this.f38962i) {
                if (this.f38963j != null) {
                    boolean zK = jy.k(this.f38963j.f39037c, bjVar.f39037c);
                    if (!zK) {
                        at atVar = (at) ((com.google.android.libraries.navigation.internal.ya.an) this.f38955b.f38862e.a()).f();
                        if (atVar != null) {
                            atVar.a();
                            return;
                        }
                        return;
                    }
                } else {
                    this.f38963j = bjVar;
                }
                this.f38960g.f38980a.incrementAndGet();
            }
        } catch (CancellationException | ExecutionException e7) {
            e7.getCause();
        }
    }
}
