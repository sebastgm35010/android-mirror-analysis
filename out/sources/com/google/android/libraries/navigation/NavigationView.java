package com.google.android.libraries.navigation;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.GuardedBy;
import androidx.annotation.UiThread;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.libraries.geo.mapcore.internal.ui.CompassButtonView;
import com.google.android.libraries.navigation.environment.NavApiEnvironmentManager;
import com.google.android.libraries.navigation.environment.cp;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aaf.bi;
import com.google.android.libraries.navigation.internal.aaf.cl;
import com.google.android.libraries.navigation.internal.cs.ay;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.lq.cs;
import com.google.android.libraries.navigation.internal.lq.ct;
import com.google.android.libraries.navigation.internal.mk.bg;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.wf.dl;
import com.google.android.libraries.navigation.internal.wf.dq;
import com.google.android.libraries.navigation.internal.wf.eh;
import com.google.android.libraries.navigation.internal.wf.ei;
import com.google.android.libraries.navigation.internal.wf.fg;
import com.google.android.libraries.navigation.internal.wf.gn;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class NavigationView extends RelativeLayout {
    private cl A;
    private GoogleMap B;
    private com.google.android.libraries.navigation.environment.x C;
    private final GoogleMapOptions D;
    private com.google.android.libraries.navigation.internal.rk.p E;
    private gn F;
    private final Map G;
    private final com.google.android.libraries.navigation.internal.nh.p H;
    private boolean I;
    private boolean J;
    private final com.google.android.libraries.navigation.internal.nh.p K;
    private bb L;
    private bc M;
    private eh N;

    @GuardedBy("this")
    private final List O;
    private final com.google.android.libraries.navigation.internal.tf.b P;
    private final com.google.android.libraries.navigation.internal.oq.n Q;
    private com.google.android.libraries.navigation.environment.s R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bp f5612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wf.v f5613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.environment.ak f5614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ve.h f5615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wf.w f5616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rk.j f5617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wf.as f5618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.wf.ak f5619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wf.ai f5620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public fg f5621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f5622k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f5623l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ve.g f5624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tf.h f5625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final dq f5626o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bc.e f5627p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.jp.n f5628q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tf.j f5629r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ve.d f5630s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aei.a f5631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.wm.d f5632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wf.k f5633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ar f5634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final dl f5635x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.we.a f5636y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private be f5637z;

    public interface OnNightModeChangedListener {
        void onNightModeChanged(NightModeChangedEvent nightModeChangedEvent);
    }

    public interface OnRecenterButtonClickedListener {
        void onRecenterButtonClick();
    }

    public NavigationView(Context context) {
        this(context, (AttributeSet) null, (GoogleMapOptions) null);
    }

    private final synchronized void d(com.google.android.libraries.navigation.internal.ys.p pVar) {
        com.google.android.libraries.navigation.internal.we.a aVar = this.f5636y;
        if (aVar != null) {
            aVar.a(pVar);
        } else {
            this.O.add(pVar);
        }
    }

    private final void e() {
        if (this.f5621j != null) {
            bp bpVar = this.f5612a;
            CompassButtonView compassButtonView = bpVar.f38333j;
            com.google.android.libraries.navigation.internal.oj.t tVarB = bpVar.f38327d.b();
            com.google.android.libraries.navigation.internal.no.i iVar = bpVar.f38327d.f34086b;
            com.google.android.libraries.navigation.internal.ow.gn gnVar = iVar == null ? null : iVar.B;
            compassButtonView.f4287f = gnVar;
            com.google.android.libraries.geo.mapcore.internal.ui.h hVar = new com.google.android.libraries.geo.mapcore.internal.ui.h(compassButtonView, tVarB, gnVar);
            compassButtonView.f4284c = hVar;
            gnVar.a(hVar);
            gnVar.d(compassButtonView.f4284c);
            gnVar.b();
            com.google.android.libraries.navigation.internal.ol.d dVarU = tVarB.u();
            compassButtonView.a(dVarU.f30064m, dVarU.f30063l);
            com.google.android.libraries.navigation.internal.ve.h hVar2 = this.f5615d;
            com.google.android.libraries.navigation.internal.oq.s sVar = hVar2.f37968a;
            com.google.android.libraries.navigation.internal.ya.ar.q(sVar);
            Executor executor = hVar2.f37969b;
            com.google.android.libraries.navigation.internal.ya.ar.q(executor);
            sVar.b(hVar2, executor);
            com.google.android.libraries.navigation.internal.oq.s sVar2 = hVar2.f37968a;
            com.google.android.libraries.navigation.internal.ya.ar.q(sVar2);
            sVar2.c(hVar2);
            com.google.android.libraries.navigation.internal.ve.d dVar = this.f5630s;
            dVar.f37955d.e(dVar.f37958g, dVar.f37956e);
            dVar.f37954c.g(dVar.f37957f, dVar.f37956e);
            try {
                this.f5621j.g();
            } catch (IllegalStateException unused) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: Couldn't start the navigation service since the app wasn't in the foreground.");
            }
        }
    }

    private final void f() {
        this.f5625n.aA();
    }

    public void addOnNavigationUiChangedListener(OnNavigationUiChangedListener onNavigationUiChangedListener) {
        try {
            this.f5635x.f38375a.b(onNavigationUiChangedListener, com.google.android.libraries.navigation.internal.uv.c.f37796a);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void addOnNightModeChangedListener(OnNightModeChangedListener onNightModeChangedListener) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.Cn);
            if (this.f5622k.isEmpty() && onNightModeChangedListener != null) {
                this.f5629r.c(new com.google.android.libraries.navigation.internal.wf.y(new OnNightModeChangedListener() { // from class: com.google.android.libraries.navigation.ae
                    @Override // com.google.android.libraries.navigation.NavigationView.OnNightModeChangedListener
                    public final void onNightModeChanged(NightModeChangedEvent nightModeChangedEvent) {
                        Iterator it = this.f5726a.f5622k.iterator();
                        while (it.hasNext()) {
                            ((NavigationView.OnNightModeChangedListener) it.next()).onNightModeChanged(nightModeChangedEvent);
                        }
                    }
                }));
            }
            this.f5622k.add(onNightModeChangedListener);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void addOnRecenterButtonClickedListener(OnRecenterButtonClickedListener onRecenterButtonClickedListener) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.Co);
            if (this.f5623l.isEmpty() && onRecenterButtonClickedListener != null) {
                this.f5626o.N(new OnRecenterButtonClickedListener() { // from class: com.google.android.libraries.navigation.af
                    @Override // com.google.android.libraries.navigation.NavigationView.OnRecenterButtonClickedListener
                    public final void onRecenterButtonClick() {
                        Iterator it = this.f5727a.f5623l.iterator();
                        while (it.hasNext()) {
                            ((NavigationView.OnRecenterButtonClickedListener) it.next()).onRecenterButtonClick();
                        }
                    }
                });
            }
            this.f5623l.add(onRecenterButtonClickedListener);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0aca */
    /* JADX WARN: Code duplicated, block: B:33:0x04f1  */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.google.android.libraries.navigation.an] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final /* synthetic */ void b(android.os.Bundle r116, com.google.android.libraries.navigation.Navigator r117, final com.google.android.libraries.navigation.environment.ak r118) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.NavigationView.b(android.os.Bundle, com.google.android.libraries.navigation.Navigator, com.google.android.libraries.navigation.environment.ak):void");
    }

    final synchronized void c(com.google.android.libraries.navigation.internal.we.a aVar) {
        try {
            if (this.f5636y == null && aVar != null) {
                this.f5636y = aVar;
                Iterator it = this.O.iterator();
                while (it.hasNext()) {
                    aVar.a((com.google.android.libraries.navigation.internal.ys.p) it.next());
                }
                this.O.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @UiThread
    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.G);
            this.f5633v.a(onMapReadyCallback);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public boolean isNavigationUiEnabled() {
        try {
            return this.f5635x.f38379e;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // android.view.View
    @UiThread
    public void onConfigurationChanged(Configuration configuration) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.H);
            com.google.android.libraries.navigation.internal.rk.j jVar = this.f5617f;
            if (jVar != null) {
                com.google.android.libraries.navigation.internal.no.i iVar = jVar.f34086b;
                com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
                iVar.f29382s.a(new Point(0, 0));
                iVar.b().f();
            }
            if (this.f5621j != null) {
                this.f5625n.ax(configuration);
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onCreate(final Bundle bundle) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_CREATE);
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            if (bundle != null) {
                this.L = (bb) bundle.getSerializable("callout_display_mode_override");
                this.M = (bc) bundle.getSerializable("callout_format_override");
                this.f5626o.E(bundle);
            }
            this.I = true;
            com.google.android.libraries.navigation.environment.ak orCreate = NavApiEnvironmentManager.getOrCreate(com.google.android.libraries.navigation.internal.aad.b.a(getContext()));
            this.f5614c = orCreate;
            c(orCreate.bk());
            d(com.google.android.libraries.navigation.internal.ys.p.I);
            Context context = getContext();
            this.f5637z = new be(context, context.getResources());
            com.google.android.libraries.navigation.internal.wf.an anVar = new com.google.android.libraries.navigation.internal.wf.an(this.f5614c, this.f5635x, this.f5620i, this.f5634w);
            com.google.android.libraries.navigation.internal.aaf.m mVarBp = this.f5614c.bp();
            GoogleMapOptions googleMapOptions = this.D;
            if (googleMapOptions == null) {
                googleMapOptions = new GoogleMapOptions();
            }
            if (this.A == null) {
                this.A = cl.ay(googleMapOptions, true, this.f5637z, mVarBp, anVar, new ct(cs.f28467a, anVar));
            }
            this.A.aG(bundle);
            this.C = anVar.f38266b;
            com.google.android.libraries.navigation.internal.wf.as asVar = this.f5618g;
            com.google.android.libraries.navigation.internal.no.i iVarAw = this.A.aw();
            Resources resources = getResources();
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            asVar.f23366p = Optional.empty();
            asVar.f23357g.d(iVarAw, resources);
            asVar.f23362l = new com.google.android.libraries.navigation.internal.dy.ai(asVar.f23353c, asVar.f23354d, iVarAw.c(), asVar.f23369s);
            com.google.android.libraries.navigation.internal.ya.ar.q(iVarAw);
            asVar.f23360j = iVarAw;
            asVar.f23363m = new com.google.android.libraries.navigation.internal.dy.p(asVar.f23356f, iVarAw.c(), asVar.f23355e, asVar.f23368r, asVar.f23366p);
            synchronized (asVar.f23352b) {
                asVar.f23364n = asVar.f23359i.e();
            }
            MapsInitializer.initialize(context);
            this.B = new GoogleMap(this.A);
            final com.google.android.libraries.navigation.internal.rk.j jVar = new com.google.android.libraries.navigation.internal.rk.j(context.getResources());
            this.f5617f = jVar;
            com.google.android.libraries.navigation.environment.ak akVar = this.f5614c;
            com.google.android.libraries.navigation.internal.no.i iVarAw2 = this.A.aw();
            com.google.android.libraries.navigation.internal.qj.c.f33751b = akVar.N();
            com.google.android.libraries.navigation.internal.qj.c.f33752c = akVar.K();
            com.google.android.libraries.navigation.internal.qj.c.f33753d = akVar.P();
            com.google.android.libraries.navigation.internal.qj.c.f33754e = akVar.L();
            com.google.android.libraries.navigation.internal.qj.c.f33755f = akVar.O();
            com.google.android.libraries.navigation.internal.qj.c.f33756g = akVar.M();
            if (iVarAw2 != null) {
                jVar.f34086b = iVarAw2;
                jVar.f34093i = false;
            } else {
                com.google.android.libraries.navigation.internal.pc.e eVarA = akVar.aZ().a();
                eVarA.f31157a = akVar.r();
                eVarA.f31158b = com.google.android.libraries.navigation.internal.np.m.g().b();
                eVarA.f31159c = com.google.android.libraries.navigation.internal.ph.c.PHONES_AND_TABLETS;
                final com.google.android.libraries.navigation.internal.rk.l lVar = (com.google.android.libraries.navigation.internal.rk.l) ((com.google.android.libraries.navigation.internal.ya.aw) akVar.b()).f39454a;
                eVarA.f31160d = new com.google.android.libraries.navigation.internal.nx.c() { // from class: com.google.android.libraries.navigation.internal.rk.a
                    @Override // com.google.android.libraries.navigation.internal.nx.c
                    public final com.google.android.libraries.navigation.internal.ov.l a(s sVar) {
                        return l.a(sVar);
                    }
                };
                com.google.android.libraries.navigation.internal.nx.b bVarA = eVarA.a();
                jVar.f34093i = true;
                bVarA.j();
                iVarAw2 = ((com.google.android.libraries.navigation.internal.nx.a) bVarA).b();
                jVar.f34086b = iVarAw2;
            }
            com.google.android.libraries.navigation.internal.nu.a aVarR = iVarAw2.b().R();
            com.google.android.libraries.navigation.internal.nu.ag agVarT = iVarAw2.b().T();
            com.google.android.libraries.navigation.internal.nu.au auVarV = iVarAw2.b().V();
            com.google.android.libraries.navigation.internal.nw.h hVarA = iVarAw2.b().a();
            jVar.f34089e = akVar.u();
            com.google.android.libraries.navigation.internal.no.j jVarAY = akVar.aY();
            jVar.f34098n = jVarAY;
            Resources resources2 = jVar.f34085a;
            com.google.android.libraries.navigation.internal.ya.ar.q(jVarAY);
            com.google.android.libraries.navigation.internal.oq.s sVar = iVarAw2.f29381r;
            com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
            jVar.f34087c = new com.google.android.libraries.navigation.internal.s.g(resources2, jVarAY, sVar, aVar, new com.google.android.libraries.navigation.internal.rk.b(aVarR), new com.google.android.libraries.navigation.internal.rk.c(agVarT), aVar, new com.google.android.libraries.navigation.internal.rk.d(auVarV), new com.google.android.libraries.navigation.internal.aei.a() { // from class: com.google.android.libraries.navigation.internal.rk.e
                @Override // com.google.android.libraries.navigation.internal.aei.a
                public final Object a() {
                    return com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
            }, new com.google.android.libraries.navigation.internal.rk.f(hVarA));
            com.google.android.libraries.navigation.internal.v.c cVar = new com.google.android.libraries.navigation.internal.v.c(akVar.B(), iVarAw2);
            jVar.f34088d = cVar;
            cVar.a();
            jVar.f34095k = com.google.android.libraries.navigation.internal.io.u.a(iVarAw2.f29377n, new com.google.android.libraries.navigation.internal.io.q() { // from class: com.google.android.libraries.navigation.internal.rk.g
                @Override // com.google.android.libraries.navigation.internal.io.q
                public final void a(Object obj) {
                    j jVar2 = jVar;
                    com.google.android.libraries.navigation.internal.no.i iVar = jVar2.f34086b;
                    ar.q(iVar);
                    View viewA = iVar.a();
                    jVar2.f34094j = viewA;
                    if (viewA.getParent() != null) {
                        ((ViewGroup) jVar2.f34094j.getParent()).removeView(jVar2.f34094j);
                    }
                    this.addView(jVar2.f34094j, 0);
                    ar.k(!jVar2.f34092h);
                    if (jVar2.f34091g) {
                        jVar2.f34092h = true;
                    }
                    iVar.f29388y = true;
                    iVar.b().Q();
                }
            }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
            com.google.android.libraries.navigation.internal.em.b bVarC = akVar.c();
            jVar.f34096l = bVarC;
            bVarC.a().e(jVar.f34097m, akVar.T());
            bl blVarQ = akVar.Q();
            com.google.android.libraries.navigation.internal.ya.ar.q(blVarQ);
            blVarQ.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.rk.h
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a();
                }
            });
            if (this.f5617f.c() != null) {
                this.f5617f.c().a(this.Q, this.f5614c.aQ());
            }
            this.A.aT(new com.google.android.libraries.navigation.internal.wf.a(this.f5626o, this.f5636y));
            if (googleMapOptions.getCompassEnabled() != null) {
                this.f5626o.J(googleMapOptions.getCompassEnabled().booleanValue());
            }
            this.f5613b = new com.google.android.libraries.navigation.internal.wf.v(this, this.A);
            dl dlVar = this.f5635x;
            if (bundle != null && dlVar.f38378d == null && bundle.containsKey("navigation_ui_enabled")) {
                dlVar.f38378d = Boolean.valueOf(bundle.getBoolean("navigation_ui_enabled"));
            }
            Boolean bool = dlVar.f38378d;
            if (!(bool == null ? ei.a().f() : bool.booleanValue())) {
                dlVar.b(false, true);
                dlVar.f38376b = true;
            }
            this.R = this.f5614c.br();
            this.N = new eh() { // from class: com.google.android.libraries.navigation.ag
                @Override // com.google.android.libraries.navigation.internal.wf.eh
                public final void a(Navigator navigator, com.google.android.libraries.navigation.environment.ak akVar2) throws Throwable {
                    this.f5728a.b(bundle, navigator, akVar2);
                }
            };
            ei.a().d(this.N);
            this.f5633v.b(this.B);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v46, types: [com.google.android.libraries.navigation.internal.bc.e, com.google.android.libraries.navigation.internal.nu.at, com.google.android.libraries.navigation.internal.oy.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @UiThread
    public void onDestroy() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_DESTROY);
            boolean z6 = true;
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            d(com.google.android.libraries.navigation.internal.ys.p.J);
            ei.a().e(this.N);
            this.G.clear();
            removeAllViews();
            if (this.f5621j != null) {
                gn gnVar = this.F;
                gnVar.f38604a.removeArrivalListener(gnVar);
                gnVar.f38604a.removeNavigationSessionListener(gnVar);
                gnVar.f38604a.removeReroutingListener(gnVar);
                gnVar.f38604a.removeRemainingTimeOrDistanceChangedListener(gnVar);
                gnVar.f38604a.h(gnVar);
                gnVar.f38604a.removeTrafficUpdatedListener(gnVar);
                gnVar.f38605b.h(null);
                this.f5625n.e();
                this.f5626o.F();
                com.google.android.libraries.navigation.internal.wf.v vVar = this.f5613b;
                if (com.google.android.libraries.navigation.internal.aeq.d.c()) {
                    ViewParent parent = vVar.f38640c.getParent();
                    NavigationView navigationView = vVar.f38638a;
                    if (parent == navigationView) {
                        navigationView.removeView(vVar.f38640c);
                    }
                    ViewParent parent2 = vVar.f38639b.getParent();
                    NavigationView navigationView2 = vVar.f38638a;
                    if (parent2 == navigationView2) {
                        navigationView2.removeView(vVar.f38639b);
                    }
                }
                bp bpVar = this.f5612a;
                bpVar.f38338o.e();
                cq cqVar = bpVar.f38340q;
                if (cqVar != null) {
                    cqVar.e();
                }
                cq cqVar2 = bpVar.f38339p;
                if (cqVar2 != null) {
                    cqVar2.e();
                }
                ((ay) this.f5631t.a()).d();
                this.f5614c.u().h(0.0f);
                com.google.android.libraries.navigation.internal.ve.g gVar = this.f5624m;
                gVar.f37962a.d(gVar.f37966e);
                com.google.android.libraries.navigation.internal.rk.p pVar = this.E;
                pVar.f34109f.h(pVar.f34112i);
                pVar.f34108e.d(pVar.f34111h);
                com.google.android.libraries.navigation.internal.el.c cVarAl = this.f5614c.al();
                com.google.android.libraries.navigation.internal.mz.i.b();
                if (cVarAl.f23994k <= 0) {
                    z6 = false;
                }
                com.google.android.libraries.navigation.internal.ya.ar.b(z6, "Please call onCreate to initialize this class!");
                int i7 = cVarAl.f23994k - 1;
                cVarAl.f23994k = i7;
                if (i7 <= 0) {
                    cVarAl.f23985b.e(com.google.android.libraries.navigation.internal.el.c.f23983a, com.google.android.libraries.navigation.internal.em.a.class).h(cVarAl.f23995l);
                    cVarAl.f23986c.e(cVarAl.f23996m);
                }
                com.google.android.libraries.navigation.internal.tf.j jVar = this.f5629r;
                com.google.android.libraries.navigation.internal.el.c cVar = jVar.f36509a;
                com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
                cVar.a().h(jVar.f36512d);
                com.google.android.libraries.navigation.internal.ve.d dVar = this.f5630s;
                dVar.f37952a.setNorthDrawableId(-1);
                dVar.f37952a.setNeedleDrawableId(-1);
                dVar.f37952a.setBackgroundDrawableId(-1);
                this.f5627p.a();
                ?? r6 = this.f5627p;
                com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                ((com.google.android.libraries.navigation.internal.bp.n) r6).f20692e.h();
                cp cpVar = ((com.google.android.libraries.navigation.internal.bp.n) r6).f20703p;
                ((com.google.android.libraries.navigation.internal.bp.n) r6).f20689b.b().V().m(r6);
                synchronized (((com.google.android.libraries.navigation.internal.bp.n) r6).f20696i) {
                    try {
                        com.google.android.libraries.navigation.internal.bp.au auVar = ((com.google.android.libraries.navigation.internal.bp.n) r6).f20697j;
                        if (auVar != null) {
                            auVar.a();
                            ((com.google.android.libraries.navigation.internal.bp.n) r6).f20697j = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((com.google.android.libraries.navigation.internal.bp.n) r6).f20689b.f29385v.f(r6);
                ((com.google.android.libraries.navigation.internal.bp.n) r6).f20693f.a().h(((com.google.android.libraries.navigation.internal.bp.n) r6).f20702o);
            }
            if (this.f5617f.c() != null) {
                this.f5617f.c().k(this.Q);
            }
            this.f5635x.f38375a.c();
            com.google.android.libraries.navigation.internal.rk.j jVar2 = this.f5617f;
            if (jVar2.f34094j != null) {
                jVar2.f34094j = null;
                if (jVar2.f34093i) {
                    com.google.android.libraries.navigation.internal.no.i iVar = jVar2.f34086b;
                    com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
                    iVar.j();
                    com.google.android.libraries.navigation.internal.gb.f fVar = jVar2.f34089e;
                    com.google.android.libraries.navigation.internal.ya.ar.q(fVar);
                    fVar.h(0.0f);
                }
                jVar2.f34086b = null;
            }
            com.google.android.libraries.navigation.internal.vu.a aVar = jVar2.f34095k;
            com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
            aVar.c();
            jVar2.f34095k = null;
            com.google.android.libraries.navigation.internal.em.b bVar = jVar2.f34096l;
            if (bVar != null) {
                bVar.a().h(jVar2.f34097m);
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(jVar2.f34088d);
            jVar2.f34088d.b();
            this.A.aU(null);
            this.A.aT(null);
            this.A.aH();
            this.f5618g.m();
            this.I = false;
            this.f5613b = null;
            this.f5637z.o();
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onPause() throws Throwable {
        com.google.android.libraries.geo.mapcore.internal.ui.h hVar;
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_PAUSE);
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            d(com.google.android.libraries.navigation.internal.ys.p.K);
            fg fgVar = this.f5621j;
            if (fgVar != null) {
                fgVar.f();
                com.google.android.libraries.navigation.internal.ve.h hVar2 = this.f5615d;
                com.google.android.libraries.navigation.internal.oq.s sVar = hVar2.f37968a;
                com.google.android.libraries.navigation.internal.ya.ar.q(sVar);
                sVar.l(hVar2);
                com.google.android.libraries.navigation.internal.oq.s sVar2 = hVar2.f37968a;
                com.google.android.libraries.navigation.internal.ya.ar.q(sVar2);
                sVar2.m(hVar2);
                com.google.android.libraries.navigation.internal.ve.d dVar = this.f5630s;
                dVar.f37955d.h(dVar.f37958g);
                dVar.f37954c.h(dVar.f37957f);
                CompassButtonView compassButtonView = this.f5612a.f38333j;
                com.google.android.libraries.navigation.internal.ow.gn gnVar = compassButtonView.f4287f;
                if (gnVar != null && (hVar = compassButtonView.f4284c) != null) {
                    gnVar.e(hVar);
                }
                compassButtonView.f4284c = null;
                compassButtonView.f4287f = null;
            }
            com.google.android.libraries.navigation.internal.rk.j jVar = this.f5617f;
            if (jVar.f34092h) {
                jVar.f34092h = false;
            }
            jVar.f34091g = false;
            this.A.aJ();
            this.f5618g.b();
            this.K.b(Boolean.FALSE);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onResume() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_RESUME);
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            d(com.google.android.libraries.navigation.internal.ys.p.L);
            e();
            this.A.aK();
            this.f5618g.g();
            com.google.android.libraries.navigation.internal.rk.j jVar = this.f5617f;
            jVar.f34091g = true;
            com.google.android.libraries.navigation.internal.ya.ar.k(!jVar.f34092h);
            com.google.android.libraries.navigation.internal.no.i iVar = jVar.f34086b;
            com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
            if (jVar.f34093i) {
                iVar.e().o();
            }
            if (iVar.f29377n.isDone()) {
                jVar.f34092h = true;
            }
            this.K.b(Boolean.TRUE);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onSaveInstanceState(Bundle bundle) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.M);
            com.google.android.libraries.navigation.internal.tf.h hVar = this.f5625n;
            if (hVar != null) {
                hVar.az(bundle);
            }
            this.f5626o.I(bundle);
            Boolean bool = this.f5615d.f37971d;
            if (bool != null) {
                bundle.putBoolean("TrafficIncidentController.clickedEventEnabled", bool.booleanValue());
            }
            this.A.aL(bundle);
            com.google.android.libraries.navigation.internal.em.a aVar = this.f5629r.f36511c;
            if (aVar != null) {
                bundle.putSerializable("force_night_mode", aVar);
            }
            bundle.putSerializable("callout_display_mode_override", this.L);
            bundle.putSerializable("callout_format_override", this.M);
            bundle.putBoolean("navigation_ui_enabled", this.f5635x.f38379e);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onStart() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_START);
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            d(com.google.android.libraries.navigation.internal.ys.p.N);
            this.A.aM();
            com.google.android.libraries.navigation.internal.rk.j jVar = this.f5617f;
            com.google.android.libraries.navigation.internal.ya.ar.k(!jVar.f34090f);
            jVar.f34090f = true;
            if (jVar.f34093i) {
                com.google.android.libraries.navigation.internal.no.i iVar = jVar.f34086b;
                com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
                iVar.m();
            }
            this.f5618g.h();
            this.R.a();
            if (this.f5621j != null) {
                f();
            }
            this.J = true;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void onStop() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            String strA = this.P.a(com.google.android.libraries.navigation.internal.tf.a.ON_STOP);
            com.google.android.libraries.navigation.internal.aad.t.b(strA == null, strA);
            d(com.google.android.libraries.navigation.internal.ys.p.O);
            this.R.b();
            if (this.f5621j != null) {
                this.f5625n.aB();
            }
            com.google.android.libraries.navigation.internal.rk.j jVar = this.f5617f;
            com.google.android.libraries.navigation.internal.ya.ar.k(jVar.f34090f);
            if (jVar.f34093i) {
                com.google.android.libraries.navigation.internal.no.i iVar = jVar.f34086b;
                com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
                iVar.n();
            }
            jVar.f34090f = false;
            this.A.aN();
            this.f5618g.c();
            com.google.android.libraries.navigation.internal.wm.d dVar = this.f5632u;
            if (dVar != null) {
                dVar.y();
            }
            this.J = false;
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public void onTrimMemory(int i7) {
        try {
            d(com.google.android.libraries.navigation.internal.ys.p.P);
            bp bpVar = this.f5612a;
            if (bpVar != null) {
                bg bgVarF = bpVar.f38325b.f();
                synchronized (bgVarF.f28776c) {
                    bgVarF.f28775b.f28773a.clear();
                    bgVarF.f28774a.q();
                }
                com.google.android.libraries.navigation.internal.mu.j.f29074a.evictAll();
                com.google.android.libraries.navigation.internal.mu.j.f29075b.evictAll();
                com.google.android.libraries.navigation.internal.mu.j.f29076c.evictAll();
                com.google.android.libraries.navigation.internal.mu.j.f29077d.evictAll();
                com.google.android.libraries.navigation.internal.mu.j.f29078e.evictAll();
                com.google.android.libraries.navigation.internal.mu.j.f29079f.evictAll();
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public void removeOnNavigationUiChangedListener(OnNavigationUiChangedListener onNavigationUiChangedListener) {
        try {
            this.f5635x.f38375a.e(onNavigationUiChangedListener);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void removeOnNightModeChangedListener(OnNightModeChangedListener onNightModeChangedListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.Q);
            this.f5622k.remove(onNightModeChangedListener);
            if (this.f5622k.isEmpty()) {
                this.f5629r.c(null);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void removeOnRecenterButtonClickedListener(OnRecenterButtonClickedListener onRecenterButtonClickedListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.R);
            this.f5623l.remove(onRecenterButtonClickedListener);
            if (this.f5623l.isEmpty()) {
                this.f5626o.N(null);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setCalloutInfoDisplayModeOverride(NavigationCalloutDisplayMode navigationCalloutDisplayMode) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            NavigationCalloutDisplayMode navigationCalloutDisplayMode2 = NavigationCalloutDisplayMode.SHOW_NONE;
            bb bbVar = null;
            if (navigationCalloutDisplayMode != null) {
                int iOrdinal = navigationCalloutDisplayMode.ordinal();
                if (iOrdinal == 0) {
                    bbVar = bb.SHOW_NONE;
                } else if (iOrdinal == 1) {
                    bbVar = bb.SHOW_ALTERNATES_ONLY;
                } else if (iOrdinal == 2) {
                    bbVar = bb.SHOW_ALL;
                }
            }
            this.L = bbVar;
            com.google.android.libraries.navigation.internal.tf.h hVar = this.f5625n;
            if (hVar != null) {
                hVar.j(bbVar);
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void setCalloutInfoFormatOverride(RouteCalloutInfoFormat routeCalloutInfoFormat) throws Throwable {
        bc bcVar;
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            RouteCalloutInfoFormat routeCalloutInfoFormat2 = RouteCalloutInfoFormat.DEFAULT;
            int iOrdinal = routeCalloutInfoFormat.ordinal();
            if (iOrdinal != 1) {
                bcVar = iOrdinal != 2 ? null : bc.DISTANCE;
            } else {
                bcVar = bc.TIME;
            }
            this.M = bcVar;
            com.google.android.libraries.navigation.internal.tf.h hVar = this.f5625n;
            if (hVar != null) {
                hVar.k(bcVar);
            }
            com.google.android.libraries.navigation.internal.rk.p pVar = this.E;
            if (pVar != null) {
                pVar.b(this.M);
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void setCustomControl(View view, CustomControlPosition customControlPosition) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.T);
            bp bpVar = this.f5612a;
            if (bpVar != null) {
                bpVar.g(view, customControlPosition);
                return;
            }
            if (view == null) {
                this.G.remove(customControlPosition);
                return;
            }
            if (this.G.get(customControlPosition) == view) {
                return;
            }
            if (this.G.containsValue(view)) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: Custom control has already been set at a different position.");
            } else if (view.getParent() != null) {
                com.google.android.libraries.navigation.internal.hp.m.b("Error: Custom control already has a parent view.");
            } else {
                this.G.put(customControlPosition, view);
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void setEtaCardEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.U);
            this.f5626o.L(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setForceNightMode(int i7) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.V);
            this.f5629r.b(com.google.android.libraries.navigation.internal.wf.z.a(i7));
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setHeaderEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.W);
            this.f5626o.M(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setNavigationUiEnabled(boolean z6) throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            cl clVar = this.A;
            if (clVar != null && z6) {
                clVar.aP();
            }
            this.f5635x.a(z6);
            cl clVar2 = this.A;
            if (clVar2 == null || z6) {
                return;
            }
            try {
                if (com.google.android.libraries.navigation.internal.aeo.p.c()) {
                    clVar2.f6417g.a();
                    if (clVar2.f6421k != clVar2.f6412b.a()) {
                        clVar2.f6412b.C(clVar2.f6421k);
                    }
                }
            } catch (Throwable th) {
                bi.a(th);
                if (th instanceof RuntimeException) {
                    throw ((RuntimeException) th);
                }
                if (!(th instanceof Error)) {
                    throw new RuntimeException(th);
                }
                throw ((Error) th);
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    @UiThread
    public void setRecenterButtonEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.X);
            this.f5626o.P(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedLimitIconEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.Y);
            this.f5626o.R(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedometerEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.Z);
            this.f5626o.S(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setSpeedometerUiOptions(SpeedometerUiOptions speedometerUiOptions) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.aa);
            this.f5626o.T(speedometerUiOptions);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setStylingOptions(StylingOptions stylingOptions) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.ab);
            this.f5626o.U(stylingOptions.f5680a);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTrafficIncidentCardsEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.ac);
            this.f5615d.a(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTrafficPromptsEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.ad);
            this.f5626o.W(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void setTripProgressBarEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            d(com.google.android.libraries.navigation.internal.ys.p.ae);
            this.f5626o.X(z6);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @UiThread
    public void showRouteOverview() throws Throwable {
        try {
            com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
            zVar.a();
            d(com.google.android.libraries.navigation.internal.ys.p.af);
            com.google.android.libraries.navigation.internal.wf.ai aiVar = this.f5620i;
            zVar.a();
            if (aiVar.d()) {
                aiVar.f38259b.a(com.google.android.libraries.navigation.internal.ys.p.Cg);
            }
            com.google.android.libraries.navigation.internal.wf.ah ahVar = aiVar.f38258a;
            ahVar.f36559r = true;
            ahVar.f36560s = null;
            ahVar.f36558q = false;
            ahVar.o(false);
            ahVar.n(false);
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        } catch (RuntimeException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            throw e;
        }
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i7, GoogleMapOptions googleMapOptions) {
        this(context, attributeSet, i7, new com.google.android.libraries.navigation.internal.wf.ai(), new dq(), new com.google.android.libraries.navigation.internal.ve.h(), new com.google.android.libraries.navigation.internal.tf.j(com.google.android.libraries.navigation.internal.uv.c.f37796a), googleMapOptions);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i7, com.google.android.libraries.navigation.internal.wf.ai aiVar, dq dqVar, com.google.android.libraries.navigation.internal.ve.h hVar, com.google.android.libraries.navigation.internal.tf.j jVar, GoogleMapOptions googleMapOptions) {
        super(context, attributeSet, i7);
        this.f5633v = new com.google.android.libraries.navigation.internal.wf.k();
        ar arVar = new ar(this);
        this.f5634w = arVar;
        this.f5635x = new dl(arVar);
        this.G = new EnumMap(CustomControlPosition.class);
        this.H = new com.google.android.libraries.navigation.internal.nh.p();
        this.I = false;
        this.J = false;
        this.K = new com.google.android.libraries.navigation.internal.nh.p(Boolean.FALSE);
        this.O = new ArrayList();
        this.P = new com.google.android.libraries.navigation.internal.tf.b();
        this.f5622k = new ArrayList();
        this.f5623l = new ArrayList();
        this.Q = new ap(this);
        this.f5620i = aiVar;
        this.f5626o = dqVar;
        this.f5615d = hVar;
        this.f5629r = jVar;
        this.D = googleMapOptions;
    }

    public NavigationView(Context context, AttributeSet attributeSet, GoogleMapOptions googleMapOptions) {
        this(context, attributeSet, 0, googleMapOptions);
    }

    public NavigationView(Context context, GoogleMapOptions googleMapOptions) {
        this(context, (AttributeSet) null, googleMapOptions);
    }
}
