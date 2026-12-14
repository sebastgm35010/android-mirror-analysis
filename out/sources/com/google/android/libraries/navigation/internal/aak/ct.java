package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.ev;
import com.google.android.libraries.navigation.internal.aaf.ew;
import com.google.android.libraries.navigation.internal.aaf.fc;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.eh;
import com.google.android.libraries.navigation.internal.ace.em;
import com.google.android.libraries.navigation.internal.ace.ft;
import com.google.android.libraries.navigation.internal.ace.fu;
import com.google.android.libraries.navigation.internal.ace.fv;
import com.google.android.libraries.navigation.internal.ace.fy;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.jmdns.impl.constants.DNSRecordClass;

/* JADX INFO: loaded from: classes4.dex */
public final class ct implements ev, com.google.android.libraries.navigation.internal.nu.ap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.acj.x f7400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.acj.x f7401h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.acl.j f7402i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicInteger f7403j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ew f7404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aaf.ac f7405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final co f7406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.nu.t f7407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final dw f7408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    boolean f7409f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nu.y f7410k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final da f7411l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private final aj f7412m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private final Executor f7413n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final f f7414o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final Queue f7415p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final Queue f7416q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final AtomicInteger f7417r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.nu.an f7418s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.nu.an f7419t;

    static {
        com.google.android.libraries.navigation.internal.acj.x xVar = com.google.android.libraries.navigation.internal.acj.x.f13031a;
        com.google.android.libraries.navigation.internal.acj.v vVar = (com.google.android.libraries.navigation.internal.acj.v) xVar.q();
        if (!vVar.f15117b.G()) {
            vVar.x();
        }
        com.google.android.libraries.navigation.internal.acj.x.c((com.google.android.libraries.navigation.internal.acj.x) vVar.f15117b);
        if (!vVar.f15117b.G()) {
            vVar.x();
        }
        com.google.android.libraries.navigation.internal.acj.x xVar2 = (com.google.android.libraries.navigation.internal.acj.x) vVar.f15117b;
        xVar2.f13033b |= 8;
        xVar2.f13038g = false;
        f7400g = (com.google.android.libraries.navigation.internal.acj.x) vVar.v();
        com.google.android.libraries.navigation.internal.acj.v vVar2 = (com.google.android.libraries.navigation.internal.acj.v) xVar.q();
        if (!vVar2.f15117b.G()) {
            vVar2.x();
        }
        com.google.android.libraries.navigation.internal.acj.x.c((com.google.android.libraries.navigation.internal.acj.x) vVar2.f15117b);
        if (!vVar2.f15117b.G()) {
            vVar2.x();
        }
        com.google.android.libraries.navigation.internal.acj.x xVar3 = (com.google.android.libraries.navigation.internal.acj.x) vVar2.f15117b;
        xVar3.f13033b |= 8;
        xVar3.f13038g = true;
        f7401h = (com.google.android.libraries.navigation.internal.acj.x) vVar2.v();
        com.google.android.libraries.navigation.internal.acl.i iVar = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
        com.google.android.libraries.navigation.internal.acn.ah ahVar = com.google.android.libraries.navigation.internal.acn.ah.f13160a;
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.acl.j jVar = (com.google.android.libraries.navigation.internal.acl.j) iVar.f15117b;
        ahVar.getClass();
        jVar.f13070c = ahVar;
        jVar.f13069b |= 1;
        f7402i = (com.google.android.libraries.navigation.internal.acl.j) iVar.v();
        f7403j = new AtomicInteger();
    }

    public ct(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull da daVar, @NonNull ew ewVar, @NonNull com.google.android.libraries.navigation.internal.aaf.ac acVar) {
        aj ajVar = new aj(yVar, ewVar);
        co coVar = daVar.f7444b;
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        f fVar = f.f7530a;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7410k = yVar;
        this.f7411l = daVar;
        this.f7404a = ewVar;
        com.google.android.libraries.navigation.internal.aad.s.k(acVar, "cameraManager");
        this.f7405b = acVar;
        this.f7412m = ajVar;
        com.google.android.libraries.navigation.internal.aad.s.k(coVar, "dragHandler");
        this.f7406c = coVar;
        this.f7413n = executorA;
        this.f7414o = fVar;
        this.f7407d = null;
        this.f7408e = (dw) ed.f11866a.q();
        this.f7416q = new ArrayDeque();
        this.f7415p = new ArrayDeque();
        this.f7417r = new AtomicInteger(0);
        this.f7409f = false;
    }

    private final void A() {
        com.google.android.libraries.navigation.internal.nu.t tVar = this.f7407d;
        com.google.android.libraries.navigation.internal.nu.av avVar = (com.google.android.libraries.navigation.internal.nu.av) com.google.android.libraries.navigation.internal.nu.ba.f29482a.q();
        com.google.android.libraries.navigation.internal.nu.aw awVar = (com.google.android.libraries.navigation.internal.nu.aw) com.google.android.libraries.navigation.internal.nu.az.f29473a.q();
        float fL = this.f7404a.L();
        if (!awVar.f15117b.G()) {
            awVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.az azVar = (com.google.android.libraries.navigation.internal.nu.az) awVar.f15117b;
        azVar.f29475b |= 1;
        azVar.f29476c = fL;
        int i7 = this.f7404a.X() ? com.google.android.libraries.navigation.internal.nu.ay.f29470b : com.google.android.libraries.navigation.internal.nu.ay.f29471c;
        if (!awVar.f15117b.G()) {
            awVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.az azVar2 = (com.google.android.libraries.navigation.internal.nu.az) awVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        azVar2.f29477d = i8;
        azVar2.f29475b |= 2;
        if (!avVar.f15117b.G()) {
            avVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.ba baVar = (com.google.android.libraries.navigation.internal.nu.ba) avVar.f15117b;
        com.google.android.libraries.navigation.internal.nu.az azVar3 = (com.google.android.libraries.navigation.internal.nu.az) awVar.v();
        azVar3.getClass();
        baVar.f29488f = azVar3;
        baVar.f29484b |= 8;
        tVar.d((com.google.android.libraries.navigation.internal.nu.ba) avVar.v());
    }

    private final void B() {
        if (this.f7418s != null) {
            synchronized (this) {
                q(this.f7418s, this.f7416q);
            }
        }
        int iO = o();
        int iP = p();
        fv fvVar = (fv) fy.f12099a.q();
        com.google.android.libraries.navigation.internal.ace.da daVar = (com.google.android.libraries.navigation.internal.ace.da) com.google.android.libraries.navigation.internal.ace.db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.db dbVar = (com.google.android.libraries.navigation.internal.ace.db) daVar.f15117b;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        eh ehVar = (eh) em.f11905a.q();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        em.c((em) ehVar.f15117b);
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = ehVar.f15117b;
        em emVar = (em) biVar;
        emVar.f11907b |= 1024;
        emVar.f11918m = iO;
        if (!biVar.G()) {
            ehVar.x();
        }
        em emVar2 = (em) ehVar.f15117b;
        emVar2.f11907b |= 2048;
        emVar2.f11919n = iP;
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.db dbVar2 = (com.google.android.libraries.navigation.internal.ace.db) daVar.f15117b;
        em emVar3 = (em) ehVar.v();
        emVar3.getClass();
        dbVar2.f11769e = emVar3;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        com.google.android.libraries.navigation.internal.nu.s sVarA = this.f7410k.e().a((fy) fvVar.v());
        this.f7418s = sVarA;
        dw dwVar = this.f7408e;
        int iA = sVarA.a();
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 8192;
        edVar.f11878l = iA;
    }

    private final int o() {
        ew ewVar = this.f7404a;
        return Math.round(ewVar.H() * ewVar.O().getWidth()) * (-8);
    }

    private final int p() {
        ew ewVar = this.f7404a;
        return Math.round(ewVar.I() * ewVar.O().getHeight()) * (-8);
    }

    private final int q(Object obj, Queue queue) {
        int iIncrementAndGet = this.f7417r.incrementAndGet();
        queue.add(new cs(iIncrementAndGet, obj));
        return iIncrementAndGet;
    }

    private final LatLng r() {
        return this.f7404a.Q();
    }

    private final void s() {
        if (this.f7404a.Z()) {
            this.f7410k.b().k(this.f7407d);
        } else {
            g();
            this.f7410k.b().h(this.f7407d);
        }
    }

    private final void t() {
        dw dwVar = this.f7408e;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 128;
        edVar.f11874h = 11;
        int i7 = this.f7404a.f6640k;
        if (i7 == 1) {
            dw dwVar2 = this.f7408e;
            if (!dwVar2.f15117b.G()) {
                dwVar2.x();
            }
            ed edVar3 = (ed) dwVar2.f15117b;
            edVar3.f11868b |= 128;
            edVar3.f11874h = 9;
            return;
        }
        if (i7 != 2) {
            dw dwVar3 = this.f7408e;
            if (!dwVar3.f15117b.G()) {
                dwVar3.x();
            }
            ed edVar4 = (ed) dwVar3.f15117b;
            edVar4.f11868b |= 128;
            edVar4.f11874h = 11;
            return;
        }
        dw dwVar4 = this.f7408e;
        if (!dwVar4.f15117b.G()) {
            dwVar4.x();
        }
        ed edVar5 = (ed) dwVar4.f15117b;
        edVar5.f11868b |= 128;
        edVar5.f11874h = 8;
    }

    private final void u() {
        this.f7408e.E(com.google.android.libraries.navigation.internal.acj.k.f12999a, this.f7404a.X() ? f7401h : f7400g);
    }

    private final void v() {
        Bitmap bitmapO = this.f7404a.O();
        com.google.android.libraries.navigation.internal.aad.s.k(bitmapO, "bitmap");
        com.google.android.libraries.navigation.internal.nu.an anVarC = this.f7410k.e().c(bitmapO);
        if (this.f7419t != null) {
            synchronized (this) {
                q(this.f7419t, this.f7416q);
            }
        }
        this.f7419t = anVarC;
        com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) dt.f11815a.q();
        Cdo cdo = (Cdo) com.google.android.libraries.navigation.internal.ace.dp.f11800a.q();
        int i7 = ((com.google.android.libraries.navigation.internal.ow.dr) anVarC).f30632e;
        if (!cdo.f15117b.G()) {
            cdo.x();
        }
        dw dwVar = this.f7408e;
        com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
        dpVar.f11802b |= 2;
        dpVar.f11804d = i7;
        dqVar.d(cdo);
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        dt dtVar = (dt) dqVar.v();
        ed edVar2 = ed.f11866a;
        dtVar.getClass();
        edVar.f11869c = dtVar;
        edVar.f11868b |= 1;
    }

    private final void w() {
        LatLng latLngR = r();
        if (latLngR == null) {
            return;
        }
        dw dwVar = this.f7408e;
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(com.google.android.libraries.geo.mapcore.api.model.z.A(latLngR.latitude, latLngR.longitude));
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        dVar.f11758b |= 1;
        com.google.android.libraries.navigation.internal.ace.b bVar = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_RIGHT;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        dVar2.f11760d = bVar.f11546j;
        dVar2.f11758b |= 2;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar3 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        ed edVar2 = ed.f11866a;
        dVar3.getClass();
        edVar.f11871e = dVar3;
        edVar.f11868b |= 8;
    }

    private final void x() {
        int iB = this.f7414o.b(this.f7404a.M()) ^ Integer.MIN_VALUE;
        dw dwVar = this.f7408e;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 65536;
        edVar.f11881o = iB;
        this.f7408e.E(com.google.android.libraries.navigation.internal.acj.k.f13002d, Integer.valueOf(f7403j.getAndIncrement()));
    }

    private final void y() {
        com.google.android.libraries.navigation.internal.nu.t tVar = this.f7407d;
        com.google.android.libraries.navigation.internal.nu.av avVar = (com.google.android.libraries.navigation.internal.nu.av) com.google.android.libraries.navigation.internal.nu.ba.f29482a.q();
        float fG = this.f7404a.G();
        if (!avVar.f15117b.G()) {
            avVar.x();
        }
        com.google.android.libraries.navigation.internal.nu.ba baVar = (com.google.android.libraries.navigation.internal.nu.ba) avVar.f15117b;
        baVar.f29484b |= 4;
        baVar.f29487e = fG;
        tVar.d((com.google.android.libraries.navigation.internal.nu.ba) avVar.v());
    }

    private final void z() {
        aj ajVar = this.f7412m;
        if (ajVar.f7263c == null || this.f7407d == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.nu.ag agVarB = this.f7410k.b();
        com.google.android.libraries.navigation.internal.nu.t tVar = ajVar.f7263c;
        com.google.android.libraries.navigation.internal.nu.t tVar2 = this.f7407d;
        ew ewVar = this.f7404a;
        com.google.android.libraries.navigation.internal.ow.di diVar = (com.google.android.libraries.navigation.internal.ow.di) agVarB;
        com.google.android.libraries.navigation.internal.ow.dg dgVar = diVar.f30585d;
        float fJ = ewVar.J();
        float fK = ewVar.K();
        if (!tVar.equals(tVar2)) {
            com.google.android.libraries.navigation.internal.ow.df dfVar = new com.google.android.libraries.navigation.internal.ow.df(tVar, tVar2, fJ, fK);
            synchronized (dgVar.f30573a) {
                dgVar.f30573a.t(tVar2, dfVar);
            }
        }
        diVar.f30594m.b();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void C(Object obj) {
        final com.google.android.libraries.navigation.internal.nu.o oVar = (com.google.android.libraries.navigation.internal.nu.o) obj;
        this.f7413n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.cp
            @Override // java.lang.Runnable
            public final void run() {
                ct ctVar = this.f7393a;
                if (!ctVar.f7404a.W()) {
                    com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().H();
                    return;
                }
                co coVar = ctVar.f7406c;
                ew ewVar = ctVar.f7404a;
                com.google.android.libraries.navigation.internal.aad.s.k(ewVar, "markerImpl");
                coVar.f7389b.a();
                ew ewVar2 = coVar.f7391d;
                if (ewVar2 != null) {
                    ewVar2.f6631b.e(ewVar2);
                }
                coVar.f7392e = false;
                coVar.f7391d = ewVar;
                if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
                    cn cnVar = new cn(coVar);
                    coVar.f7390c.d(cnVar);
                    LatLng latLng = cnVar.f7384a;
                    if (latLng != null) {
                        ewVar.U(latLng);
                    }
                } else {
                    Point pointA = coVar.f7388a.l().a(coVar.f7391d.Q());
                    coVar.a(coVar.f7391d, pointA.x, pointA.y);
                }
                ew ewVar3 = coVar.f7391d;
                fc fcVar = ewVar3.f6631b;
                ((ev) fcVar.f6665b.get(ewVar3)).f();
                View view = (View) fcVar.f6666c.get(ewVar3);
                if (view != null) {
                    view.setVisibility(4);
                }
                com.google.android.libraries.navigation.internal.lq.bf bfVar = fcVar.f6669f;
                if (bfVar != null) {
                    try {
                        ((com.google.android.gms.maps.a) bfVar).f3307a.onMarkerDragStart(new Marker(ewVar3));
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
                if (fcVar.f6667d.get(ewVar3) != null) {
                    ((View) fcVar.f6667d.get(ewVar3)).bringToFront();
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7413n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.cr
            @Override // java.lang.Runnable
            public final void run() {
                ct ctVar = this.f7397a;
                if (ctVar.f7409f || !ctVar.f7404a.F()) {
                    return;
                }
                ew ewVar = ctVar.f7404a;
                if (ewVar.f6631b.p(ewVar)) {
                    return;
                }
                CameraPosition.Builder builder = CameraPosition.builder(ctVar.f7405b.c());
                builder.target(ctVar.f7404a.Q());
                ctVar.f7405b.i(builder.build(), 330);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final Rect c() {
        ew ewVar = this.f7404a;
        Bitmap bitmapO = ewVar.O();
        float fH = ewVar.H() * bitmapO.getWidth();
        float fI = this.f7404a.I() * bitmapO.getHeight();
        Point pointA = this.f7405b.e().a(this.f7404a.g());
        int i7 = (int) fH;
        int i8 = (int) fI;
        Point point = new Point(pointA.x - i7, pointA.y - i8);
        Point point2 = new Point(pointA.x + (bitmapO.getWidth() - i7), pointA.y + (bitmapO.getHeight() - i8));
        return new Rect(point.x, point.y, point2.x, point2.y);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void d() {
        if (this.f7409f) {
            return;
        }
        dw dwVar = this.f7408e;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 32768;
        edVar.f11880n = 2147483645;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.U;
        ft ftVar = (ft) fu.f12090a.q();
        ew ewVar = this.f7404a;
        if (!ftVar.f15117b.G()) {
            ftVar.x();
        }
        String str = ewVar.f6630a;
        fu fuVar = (fu) ftVar.f15117b;
        str.getClass();
        fuVar.f12092b |= 1;
        fuVar.f12093c = str;
        dwVar.E(bhVar, (fu) ftVar.v());
        dwVar.E(com.google.android.libraries.navigation.internal.acj.k.f13004f, Boolean.TRUE);
        com.google.android.libraries.navigation.internal.qv.c.g(this.f7408e, f7402i);
        w();
        x();
        u();
        t();
        dw dwVar2 = this.f7408e;
        if (!dwVar2.f15117b.G()) {
            dwVar2.x();
        }
        ed edVar3 = (ed) dwVar2.f15117b;
        edVar3.f11868b |= 256;
        edVar3.f11875i = DNSRecordClass.CLASS_MASK;
        com.google.android.libraries.navigation.internal.aeo.d.o();
        v();
        B();
        if (this.f7407d == null) {
            com.google.android.libraries.navigation.internal.ow.bc bcVarB = ((com.google.android.libraries.navigation.internal.ow.di) this.f7410k.b()).b((ed) this.f7408e.v(), jn.WORLD_ENCODING_LAT_LNG_E7);
            this.f7407d = bcVarB;
            bcVarB.o(this);
            A();
            y();
            s();
            this.f7411l.f7445c.put(this.f7404a.f6630a, this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void e() {
        t();
        dw dwVar = this.f7408e;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        ed edVar2 = ed.f11866a;
        edVar.f11868b |= 32768;
        edVar.f11880n = 2147483645;
        n();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void f() {
        dw dwVar = this.f7408e;
        com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar.f15117b;
        int i7 = ((ed) biVar).f11874h | 3;
        if (!biVar.G()) {
            dwVar.x();
        }
        ed edVar = (ed) dwVar.f15117b;
        edVar.f11868b |= 128;
        edVar.f11874h = i7;
        dw dwVar2 = this.f7408e;
        if (!dwVar2.f15117b.G()) {
            dwVar2.x();
        }
        ed edVar2 = (ed) dwVar2.f15117b;
        edVar2.f11868b |= 32768;
        edVar2.f11880n = 2147483646;
        n();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void g() {
        if (k()) {
            this.f7411l.l(this.f7412m, this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void h(int i7) {
        com.google.android.libraries.navigation.internal.aeo.d.o();
        if (this.f7409f) {
            return;
        }
        switch (i7) {
            case 0:
                w();
                LatLng latLngR = r();
                if (latLngR != null) {
                    com.google.android.libraries.navigation.internal.nu.t tVar = this.f7407d;
                    com.google.android.libraries.navigation.internal.nu.av avVar = (com.google.android.libraries.navigation.internal.nu.av) com.google.android.libraries.navigation.internal.nu.ba.f29482a.q();
                    com.google.android.libraries.navigation.internal.aba.c cVar = (com.google.android.libraries.navigation.internal.aba.c) com.google.android.libraries.navigation.internal.aba.d.f8428a.q();
                    if (!cVar.f15117b.G()) {
                        cVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar = cVar.f15117b;
                    com.google.android.libraries.navigation.internal.aba.d dVar = (com.google.android.libraries.navigation.internal.aba.d) biVar;
                    dVar.f8430b |= 2;
                    dVar.f8432d = latLngR.latitude;
                    if (!biVar.G()) {
                        cVar.x();
                    }
                    double d7 = latLngR.longitude;
                    com.google.android.libraries.navigation.internal.aba.d dVar2 = (com.google.android.libraries.navigation.internal.aba.d) cVar.f15117b;
                    dVar2.f8430b |= 1;
                    dVar2.f8431c = d7;
                    com.google.android.libraries.navigation.internal.aba.d dVar3 = (com.google.android.libraries.navigation.internal.aba.d) cVar.v();
                    if (!avVar.f15117b.G()) {
                        avVar.x();
                    }
                    com.google.android.libraries.navigation.internal.nu.ba baVar = (com.google.android.libraries.navigation.internal.nu.ba) avVar.f15117b;
                    dVar3.getClass();
                    baVar.f29485c = dVar3;
                    baVar.f29484b |= 1;
                    tVar.d((com.google.android.libraries.navigation.internal.nu.ba) avVar.v());
                }
                break;
            case 1:
                v();
                n();
                break;
            case 2:
                com.google.android.libraries.navigation.internal.nu.t tVar2 = this.f7407d;
                com.google.android.libraries.navigation.internal.nu.av avVar2 = (com.google.android.libraries.navigation.internal.nu.av) com.google.android.libraries.navigation.internal.nu.ba.f29482a.q();
                int iO = o();
                if (!avVar2.f15117b.G()) {
                    avVar2.x();
                }
                com.google.android.libraries.navigation.internal.nu.ba baVar2 = (com.google.android.libraries.navigation.internal.nu.ba) avVar2.f15117b;
                baVar2.f29484b |= 16;
                baVar2.f29489g = iO;
                int iP = p();
                if (!avVar2.f15117b.G()) {
                    avVar2.x();
                }
                com.google.android.libraries.navigation.internal.nu.ba baVar3 = (com.google.android.libraries.navigation.internal.nu.ba) avVar2.f15117b;
                baVar3.f29484b |= 32;
                baVar3.f29490h = iP;
                tVar2.d((com.google.android.libraries.navigation.internal.nu.ba) avVar2.v());
                break;
            case 3:
                u();
                n();
                break;
            case 4:
                A();
                break;
            case 5:
                break;
            case 6:
                s();
                break;
            case 7:
            case 8:
                if (k()) {
                    this.f7411l.m(this.f7412m);
                    z();
                }
                break;
            case 9:
                z();
                break;
            case 10:
                y();
                break;
            default:
                x();
                n();
                break;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void i() {
        if (this.f7409f) {
            return;
        }
        g();
        co coVar = this.f7406c;
        ew ewVar = this.f7404a;
        com.google.android.libraries.navigation.internal.aad.s.k(ewVar, "markerImpl");
        coVar.f7389b.a();
        if (com.google.android.libraries.navigation.internal.aad.r.a(ewVar, coVar.f7391d)) {
            coVar.f7391d = null;
        }
        com.google.android.libraries.navigation.internal.nu.t tVar = this.f7407d;
        if (tVar != null) {
            tVar.l();
            this.f7407d = null;
        }
        if (this.f7418s != null) {
            this.f7410k.e().k(this.f7418s);
            this.f7418s = null;
        }
        if (this.f7419t != null) {
            this.f7410k.e().k(this.f7419t);
            this.f7419t = null;
        }
        m(this.f7417r.get());
        this.f7409f = true;
        this.f7411l.f7445c.remove(this.f7404a.f6630a);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final void j(boolean z6) {
        aj ajVar;
        ct ctVar;
        if (this.f7404a.F()) {
            if (z6 && k()) {
                this.f7411l.m(this.f7412m);
            } else {
                da daVar = this.f7411l;
                aj ajVar2 = this.f7412m;
                com.google.android.libraries.navigation.internal.aad.s.k(ajVar2, "infoWindowRenderer");
                synchronized (daVar) {
                    ajVar = daVar.f7448f;
                    ctVar = daVar.f7449g;
                }
                if (ajVar != null && ajVar.f7263c != null) {
                    daVar.l(ajVar, ctVar);
                }
                synchronized (daVar) {
                    daVar.f7448f = ajVar2;
                    daVar.f7449g = this;
                }
                View view = daVar.f7443a;
                ajVar2.c(view.getWidth(), view.getHeight());
                dw dwVar = this.f7408e;
                com.google.android.libraries.navigation.internal.adh.bi biVar = dwVar.f15117b;
                if (((ed) biVar).f11880n != 2147483646) {
                    if (!biVar.G()) {
                        dwVar.x();
                    }
                    ed edVar = (ed) dwVar.f15117b;
                    edVar.f11868b |= 32768;
                    edVar.f11880n = 2147483646;
                    n();
                }
                ajVar2.e();
            }
            z();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ev
    public final boolean k() {
        return this.f7411l.n(this.f7412m);
    }

    public final int l() {
        return this.f7405b.e().a(this.f7404a.g()).y;
    }

    public final void m(int i7) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (this) {
            while (!this.f7415p.isEmpty() && ((cs) this.f7415p.peek()).f7398a <= i7) {
                try {
                    arrayList.add((com.google.android.libraries.navigation.internal.nu.t) ((cs) this.f7415p.remove()).f7399b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (!this.f7416q.isEmpty() && ((cs) this.f7416q.peek()).f7398a <= i7) {
                arrayList2.add((com.google.android.libraries.navigation.internal.nu.an) ((cs) this.f7416q.remove()).f7399b);
            }
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((com.google.android.libraries.navigation.internal.nu.t) arrayList.get(i8)).l();
        }
        int size2 = arrayList2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            this.f7410k.e().k((com.google.android.libraries.navigation.internal.nu.an) arrayList2.get(i9));
        }
    }

    public final void n() {
        final int iQ;
        if (this.f7407d == null) {
            return;
        }
        B();
        synchronized (this) {
            iQ = q(this.f7407d, this.f7415p);
        }
        com.google.android.libraries.navigation.internal.nu.y yVar = this.f7410k;
        dw dwVar = this.f7408e;
        com.google.android.libraries.navigation.internal.ow.bc bcVarB = ((com.google.android.libraries.navigation.internal.ow.di) yVar.b()).b((ed) dwVar.v(), jn.WORLD_ENCODING_LAT_LNG_E7);
        this.f7407d = bcVarB;
        bcVarB.o(this);
        A();
        y();
        z();
        s();
        t();
        this.f7407d.n(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.cq
            @Override // java.lang.Runnable
            public final void run() {
                this.f7395a.m(iQ);
            }
        });
    }
}
