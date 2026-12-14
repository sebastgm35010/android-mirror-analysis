package com.google.android.libraries.navigation.internal.tq;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.tracing.Trace;
import com.google.android.apps.gmm.base.views.viewpager.ArrowViewPager;
import com.google.android.libraries.navigation.internal.bs.bk;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.bs.z;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.bv;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.rr.h;
import com.google.android.libraries.navigation.internal.ti.g;
import com.google.android.libraries.navigation.internal.ti.j;
import com.google.android.libraries.navigation.internal.to.aa;
import com.google.android.libraries.navigation.internal.to.r;
import com.google.android.libraries.navigation.internal.to.t;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.google.android.libraries.navigation.internal.tr.b, ArrowViewPager.a, com.google.android.libraries.navigation.internal.tr.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final r f36811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final t f36812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Context f36813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rg.b f36814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hw.c f36815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.te.a f36816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f36817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36819i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tp.a f36820j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private bn f36821k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final at f36822l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f36823m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f36824n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f36825o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f36826p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f36827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f36828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.cq.e f36829s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f36830u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.te.a.InterfaceC0114a f36831v;

    public d(r rVar, t tVar, Context context, b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.aei.a<com.google.android.libraries.navigation.internal.rp.d> aVar, com.google.android.libraries.navigation.internal.aei.a<h> aVar2, Executor executor, at atVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.internal.te.a aVar3) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f36824n = erVar;
        this.f36825o = erVar;
        this.f36828r = new Runnable() { // from class: com.google.android.libraries.navigation.internal.tq.c
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        this.f36811a = rVar;
        this.f36812b = tVar;
        this.f36813c = context;
        this.f36817g = bVar;
        this.f36818h = aVar;
        this.f36819i = aVar2;
        this.f36822l = atVar;
        this.f36815e = cVar;
        this.f36829s = com.google.android.libraries.navigation.internal.cq.e.f21605a;
        this.f36816f = null;
        this.f36831v = null;
    }

    @Override // com.google.android.apps.gmm.base.views.viewpager.ArrowViewPager.a
    public void a(int i7, ArrowViewPager.b bVar, com.google.android.libraries.navigation.internal.jp.d dVar) {
        if (!this.f36811a.c() || this.f36825o.size() <= i7) {
            return;
        }
        bn bnVarF = ((a) this.f36825o.get(i7)).f();
        ArrayList arrayList = new ArrayList();
        cy.c(this, new com.google.android.libraries.navigation.internal.mq.c(arrayList));
        Iterator it = arrayList.iterator();
        bv bvVar = !it.hasNext() ? null : (bv) it.next();
        View view = bvVar != null ? bvVar.f28817c : null;
        if (view != null) {
            view.announceForAccessibility(((a) this.f36825o.get(i7)).G());
        }
        if (bVar != ArrowViewPager.b.PROGRAMMATIC) {
            this.f36812b.c(bnVarF);
        }
        if (this.f36825o.size() >= this.f36824n.size() || i7 < this.f36825o.size() - 1) {
            return;
        }
        r rVar = this.f36811a;
        int i8 = com.google.android.libraries.navigation.internal.ef.h.f23846a;
        rVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public ArrowViewPager.a b() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public com.google.android.libraries.navigation.internal.tr.a c() {
        return this.f36826p;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public Boolean d() {
        boolean z6 = false;
        if (this.f36827q != null && this.f36820j != null) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public Boolean e() {
        com.google.android.libraries.navigation.internal.tp.a aVar = this.f36820j;
        boolean z6 = false;
        if (aVar != null && aVar.f36739i) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public String f() {
        return this.f36827q;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public List<? extends com.google.android.libraries.navigation.internal.tr.a> g() {
        return this.f36824n;
    }

    public void h() {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        this.f36825o = erVar;
        this.f36824n = erVar;
        this.f36826p = null;
        this.f36821k = null;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a.c
    public void i(bn bnVar) {
        com.google.android.libraries.navigation.internal.tp.a aVar;
        bs bsVarC;
        if (this.f36811a.c() && (aVar = this.f36820j) != null) {
            if (aVar.f23976c.f36630a == g.INSPECT_STEP) {
                aa aaVar = (aa) this.f36812b;
                if (!aaVar.f36665k.b()) {
                    ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).b(aaVar.f36664j);
                    aaVar.q();
                    return;
                }
                com.google.android.libraries.navigation.internal.ej.c cVar = aaVar.f36655b;
                j jVarA = cVar.f23963c.a();
                jVarA.d();
                jVarA.c();
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVarA.a());
                aaVar.f36656c = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).a();
                aaVar.j();
                return;
            }
            this.f36812b.c(bnVar);
            AccessibilityManager accessibilityManager = (AccessibilityManager) this.f36813c.getSystemService("accessibility");
            if ((accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) || bnVar != this.f36821k || this.f36814d == null) {
                return;
            }
            h hVar = (h) this.f36819i.a();
            com.google.android.libraries.navigation.internal.rg.b bVar = this.f36814d;
            bn bnVar2 = bVar.f34055c;
            bs bsVar = bnVar2 != null ? (bs) go.c(bnVar2.A, null) : null;
            int i7 = bVar.f34058f;
            com.google.android.libraries.navigation.internal.rs.d dVarD = (bsVar == null || i7 == -1) ? null : hVar.d(bsVar, bVar.f34054b.W, i7, bVar.f34065m);
            if (dVarD == null) {
                if (bnVar2 == null || (bsVarC = bnVar2.c()) == null) {
                    dVarD = null;
                } else {
                    for (com.google.android.libraries.navigation.internal.bs.bv bvVar : bsVarC.c()) {
                        if (bvVar.f()) {
                            bk bkVarA = h.a(bvVar.c());
                            if (bkVarA == null) {
                                break;
                            } else {
                                dVarD = com.google.android.libraries.navigation.internal.rs.d.b(bsVarC, bkVarA.f21004a, z.b(bkVarA.f21005b), bkVarA.f21006c);
                            }
                        }
                    }
                    dVarD = null;
                }
            }
            ((com.google.android.libraries.navigation.internal.rp.d) this.f36818h.a()).i(dVarD, com.google.android.libraries.navigation.internal.rp.g.f34669c, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        d dVar = this;
        if (dVar.f36820j == null || dVar.f36814d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        bn bnVar = dVar.f36821k;
        int i7 = bnVar == null ? 0 : bnVar.f21041i;
        er erVarP = er.p(dVar.f36814d.f34054b.f20982j);
        List list = dVar.f36825o;
        com.google.android.libraries.navigation.internal.tr.a aVar = (list == null || dVar.f36821k == null || list.isEmpty()) ? null : (com.google.android.libraries.navigation.internal.tr.a) dVar.f36825o.get(0);
        int i8 = i7;
        while (i8 < ((lr) erVarP).f40144c) {
            bn bnVar2 = (bn) erVarP.get(i8);
            b bVar = dVar.f36817g;
            Context context = dVar.f36813c;
            com.google.android.libraries.navigation.internal.tp.a aVar2 = dVar.f36820j;
            boolean z6 = aVar2.f36739i;
            com.google.android.libraries.navigation.internal.tr.a aVar3 = i8 == i7 ? aVar : null;
            Runnable runnable = dVar.f36828r;
            boolean z7 = dVar.f36823m;
            int i9 = dVar.f36830u;
            com.google.android.libraries.navigation.internal.tw.g gVar = (com.google.android.libraries.navigation.internal.tw.g) bVar.f36799a.a();
            gVar.getClass();
            com.google.android.libraries.navigation.internal.hw.c cVar = (com.google.android.libraries.navigation.internal.hw.c) bVar.f36800b.a();
            cVar.getClass();
            com.google.android.libraries.navigation.internal.bq.d dVar2 = (com.google.android.libraries.navigation.internal.bq.d) bVar.f36801c.a();
            dVar2.getClass();
            a.C0116a c0116a = (a.C0116a) bVar.f36802d.a();
            c0116a.getClass();
            com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a interfaceC0117a = (com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a) bVar.f36803e.a();
            interfaceC0117a.getClass();
            com.google.android.libraries.navigation.internal.tr.a.b bVar2 = (com.google.android.libraries.navigation.internal.tr.a.b) bVar.f36804f.a();
            bVar2.getClass();
            com.google.android.libraries.navigation.internal.tr.a.d dVar3 = (com.google.android.libraries.navigation.internal.tr.a.d) bVar.f36805g.a();
            dVar3.getClass();
            com.google.android.libraries.navigation.internal.tt.d dVar4 = (com.google.android.libraries.navigation.internal.tt.d) bVar.f36806h.a();
            dVar4.getClass();
            com.google.android.libraries.navigation.internal.tt.d.a aVar4 = (com.google.android.libraries.navigation.internal.tt.d.a) bVar.f36807i.a();
            aVar4.getClass();
            com.google.android.libraries.navigation.internal.ug.c cVar2 = (com.google.android.libraries.navigation.internal.ug.c) bVar.f36808j.a();
            com.google.android.libraries.navigation.internal.gk.d dVar5 = (com.google.android.libraries.navigation.internal.gk.d) bVar.f36809k.a();
            dVar5.getClass();
            com.google.android.libraries.navigation.internal.ch.c cVar3 = (com.google.android.libraries.navigation.internal.ch.c) bVar.f36810l.a();
            context.getClass();
            bnVar2.getClass();
            runnable.getClass();
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new a(gVar, cVar, dVar2, c0116a, interfaceC0117a, bVar2, dVar3, dVar4, aVar4, cVar2, dVar5, cVar3, context, bnVar2, aVar2, this, z6, aVar3, null, runnable, z7, false, i9));
            i8++;
            dVar = this;
            arrayList = arrayList2;
            erVarP = erVarP;
            i7 = i7;
        }
        List listSubList = arrayList;
        d dVar6 = dVar;
        dVar6.f36824n = listSubList;
        if (dVar6.f36820j.f23974a) {
            listSubList = dVar6.f36824n.subList(0, Math.min(listSubList.size(), 6));
        }
        dVar6.f36825o = listSubList;
        dVar6.f36826p = null;
    }

    public void k(Runnable runnable) {
        this.f36828r = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:3:0x0006, B:6:0x000c, B:8:0x0021, B:14:0x0036, B:16:0x003c, B:18:0x0040, B:20:0x0044, B:22:0x004b, B:23:0x004d, B:25:0x0055, B:27:0x0063, B:29:0x006b, B:30:0x0076, B:32:0x007c, B:33:0x0082, B:35:0x0088, B:51:0x00ea, B:53:0x00ee, B:55:0x00f4, B:57:0x00fa, B:58:0x0100, B:60:0x0106, B:62:0x0112, B:36:0x0094, B:38:0x0098, B:41:0x009d, B:43:0x00a6, B:45:0x00b6, B:47:0x00d0, B:48:0x00e1, B:49:0x00e4, B:50:0x00e7, B:11:0x0031), top: B:74:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:3:0x0006, B:6:0x000c, B:8:0x0021, B:14:0x0036, B:16:0x003c, B:18:0x0040, B:20:0x0044, B:22:0x004b, B:23:0x004d, B:25:0x0055, B:27:0x0063, B:29:0x006b, B:30:0x0076, B:32:0x007c, B:33:0x0082, B:35:0x0088, B:51:0x00ea, B:53:0x00ee, B:55:0x00f4, B:57:0x00fa, B:58:0x0100, B:60:0x0106, B:62:0x0112, B:36:0x0094, B:38:0x0098, B:41:0x009d, B:43:0x00a6, B:45:0x00b6, B:47:0x00d0, B:48:0x00e1, B:49:0x00e4, B:50:0x00e7, B:11:0x0031), top: B:74:0x0006 }] */
    public void l(com.google.android.libraries.navigation.internal.tp.a aVar) {
        com.google.android.libraries.navigation.internal.rg.b bVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("HeaderViewModelImpl.setFragmentState");
        try {
            com.google.android.libraries.navigation.internal.sn.h hVar = aVar.f36738h;
            if (hVar != null) {
                com.google.android.libraries.navigation.internal.tp.a aVar2 = this.f36820j;
                this.f36820j = aVar;
                com.google.android.libraries.navigation.internal.rg.b bVarC = hVar.c();
                this.f36814d = bVarC;
                this.f36821k = bVarC.f34055c;
                if (com.google.android.libraries.navigation.internal.tw.b.b(hVar)) {
                    this.f36827q = this.f36813c.getString(com.google.android.libraries.navigation.internal.tw.b.a(hVar));
                } else {
                    this.f36827q = null;
                }
                if (aVar2 != null && aVar.f23974a == aVar2.f23974a) {
                    bn bnVar = this.f36821k;
                    if (bnVar == null && (bVar = this.f36814d) != null) {
                        bn[] bnVarArr = bVar.f34054b.f20982j;
                        if (bnVarArr.length > 0) {
                            bnVar = bnVarArr[0];
                        }
                    }
                    if (!this.f36825o.isEmpty() && ((a) this.f36825o.get(0)).f() == bnVar) {
                        if (!this.f36825o.isEmpty()) {
                            ((a) this.f36825o.get(0)).J(aVar);
                        }
                        if (aVar.f36739i != aVar2.f36739i) {
                            Iterator it = this.f36825o.iterator();
                            while (it.hasNext()) {
                                ((com.google.android.libraries.navigation.internal.tr.a) it.next()).I(aVar.f36739i);
                            }
                        }
                    } else if (this.f36820j != null) {
                        j();
                    } else {
                        j();
                    }
                } else if (this.f36820j != null || this.f36814d == null || this.f36824n.size() <= 1 || ((a) this.f36824n.get(1)).f() != this.f36821k) {
                    j();
                } else {
                    this.f36824n.remove(0);
                    ((a) this.f36824n.get(0)).K(this.f36820j);
                    this.f36826p = null;
                    this.f36825o = this.f36820j.f23974a ? this.f36824n.subList(0, Math.min(this.f36824n.size(), 6)) : this.f36824n;
                }
                com.google.android.libraries.navigation.internal.tp.a aVar3 = this.f36820j;
                if (aVar3 != null) {
                    bn bnVar2 = aVar3.f36740j;
                    a aVar4 = this.f36826p;
                    if (aVar4 == null || aVar4.f() != bnVar2) {
                        for (a aVar5 : this.f36825o) {
                            if (aVar5.f() == bnVar2) {
                                this.f36826p = aVar5;
                                break;
                            }
                        }
                    }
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

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public void m(int i7) {
        this.f36830u = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.tr.b
    public void n(boolean z6) {
        if (this.f36823m != z6) {
            this.f36823m = z6;
            j();
        }
    }
}
