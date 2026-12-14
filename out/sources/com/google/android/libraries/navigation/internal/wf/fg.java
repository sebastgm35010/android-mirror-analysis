package com.google.android.libraries.navigation.internal.wf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import android.util.DisplayMetrics;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.geo.navcore.ui.header.views.MultiIconView;
import com.google.android.libraries.mapsplatform.turnbyturn.model.Lane;
import com.google.android.libraries.mapsplatform.turnbyturn.model.LaneDirection;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import com.google.android.libraries.mapsplatform.turnbyturn.model.StepInfo;
import com.google.android.libraries.navigation.ArrivalEvent;
import com.google.android.libraries.navigation.CustomRoutesOptions;
import com.google.android.libraries.navigation.DisplayOptions;
import com.google.android.libraries.navigation.ListenableResultFuture;
import com.google.android.libraries.navigation.NavigationTransactionRecorder;
import com.google.android.libraries.navigation.NavigationUpdatesOptions;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.RouteInfo;
import com.google.android.libraries.navigation.RouteSegment;
import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.Simulator;
import com.google.android.libraries.navigation.SpeedAlertOptions;
import com.google.android.libraries.navigation.SpeedAlertSeverity;
import com.google.android.libraries.navigation.SpeedingListener;
import com.google.android.libraries.navigation.TimeAndDistance;
import com.google.android.libraries.navigation.Waypoint;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.in;
import com.google.android.libraries.navigation.internal.aco.ir;
import com.google.android.libraries.navigation.internal.aco.is;
import com.google.android.libraries.navigation.internal.aco.ju;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.aef.hs;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.ml;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class fg implements Navigator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f38489a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final eg f38490b = new ew();
    private final com.google.android.libraries.navigation.environment.s A;
    private final com.google.android.libraries.geo.navcore.service.base.m B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wg.h f38491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.uu.g f38492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f38493e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final fj f38499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final fy f38500l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rm.j f38503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ub.q f38504p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.we.a f38507s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wi.d f38508t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.e f38509u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final gd f38510v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f38511w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f38512x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Intent f38513y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ae f38514z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f38494f = ml.h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set f38495g = ml.h();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f38496h = ml.h();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f38497i = ml.h();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f38498j = ml.h();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ConcurrentHashMap f38505q = new ConcurrentHashMap();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ConcurrentHashMap f38506r = new ConcurrentHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f38501m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @VisibleForTesting
    final ag f38502n = new ag();

    public fg(com.google.android.libraries.navigation.internal.rm.j jVar, com.google.android.libraries.navigation.internal.wg.h hVar, com.google.android.libraries.navigation.environment.s sVar, com.google.android.libraries.navigation.internal.uu.g gVar, Context context, com.google.android.libraries.navigation.internal.we.a aVar, com.google.android.libraries.navigation.internal.ub.q qVar, com.google.android.libraries.navigation.internal.vg.e eVar, gd gdVar, fj fjVar, fy fyVar, com.google.android.libraries.navigation.internal.wi.d dVar, String str, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.geo.navcore.service.base.m mVar) {
        this.f38503o = jVar;
        this.f38491c = hVar;
        this.A = sVar;
        this.f38492d = gVar;
        this.f38493e = context;
        this.f38507s = aVar;
        this.f38504p = qVar;
        this.f38509u = eVar;
        this.f38510v = gdVar;
        this.f38508t = dVar;
        this.f38499k = fjVar;
        this.f38500l = fyVar;
        this.f38511w = str;
        this.B = mVar;
        this.f38512x = dVar2;
    }

    public static boolean l() {
        return com.google.android.libraries.navigation.internal.aeq.j.c();
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void a(Intent intent) {
        try {
            this.f38513y = intent;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addArrivalListener(Navigator.ArrivalListener arrivalListener) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.at);
            com.google.android.libraries.navigation.internal.aad.t.c(arrivalListener, "Listener must be non-null");
            if (this.f38494f.isEmpty()) {
                this.f38503o.f34174s = new ez(new Navigator.ArrivalListener() { // from class: com.google.android.libraries.navigation.internal.wf.en
                    @Override // com.google.android.libraries.navigation.Navigator.ArrivalListener
                    public final void onArrival(ArrivalEvent arrivalEvent) {
                        for (Navigator.ArrivalListener arrivalListener2 : this.f38468a.f38494f) {
                            if (arrivalListener2 != null) {
                                arrivalListener2.onArrival(arrivalEvent);
                            }
                        }
                    }
                });
            }
            this.f38494f.add(arrivalListener);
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addNavigationSessionListener(Navigator.NavigationSessionListener navigationSessionListener) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ax);
            com.google.android.libraries.navigation.internal.aad.t.c(navigationSessionListener, "Listener must be non-null");
            if (this.f38498j.isEmpty() && navigationSessionListener != null) {
                this.f38503o.f34178w = new fe(new Navigator.NavigationSessionListener() { // from class: com.google.android.libraries.navigation.internal.wf.ep
                    @Override // com.google.android.libraries.navigation.Navigator.NavigationSessionListener
                    public final void onNewNavigationSession() {
                        for (Navigator.NavigationSessionListener navigationSessionListener2 : this.f38470a.f38498j) {
                            if (navigationSessionListener2 != null) {
                                navigationSessionListener2.onNewNavigationSession();
                            }
                        }
                    }
                });
            }
            this.f38498j.add(navigationSessionListener);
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addRemainingTimeOrDistanceChangedListener(int i7, int i8, Navigator.RemainingTimeOrDistanceChangedListener remainingTimeOrDistanceChangedListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.a(i7 >= 0, String.format("negative time change threshold: %s", Integer.valueOf(i7)));
            com.google.android.libraries.navigation.internal.aad.t.a(i8 >= 0, String.format("negative distance change threshold: %s", Integer.valueOf(i8)));
            com.google.android.libraries.navigation.internal.aad.t.c(remainingTimeOrDistanceChangedListener, "Listener must be non-null");
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ay);
            if (this.f38505q.containsKey(remainingTimeOrDistanceChangedListener)) {
                return;
            }
            fa faVar = new fa(remainingTimeOrDistanceChangedListener);
            this.f38505q.put(remainingTimeOrDistanceChangedListener, faVar);
            this.f38503o.y(i7, i8, faVar);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addReroutingListener(Navigator.ReroutingListener reroutingListener) {
        try {
            com.google.android.libraries.navigation.internal.aad.t.c(reroutingListener, "Listener must be non-null");
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ag);
            if (this.f38506r.containsKey(reroutingListener)) {
                return;
            }
            fb fbVar = new fb(reroutingListener);
            this.f38506r.put(reroutingListener, fbVar);
            this.f38503o.d().f34190c.add(fbVar);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addRouteChangedListener(Navigator.RouteChangedListener routeChangedListener) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.az);
            com.google.android.libraries.navigation.internal.aad.t.c(routeChangedListener, "Listener must be non-null");
            if (this.f38495g.isEmpty()) {
                this.f38503o.A(new fc(new Navigator.RouteChangedListener() { // from class: com.google.android.libraries.navigation.internal.wf.eq
                    @Override // com.google.android.libraries.navigation.Navigator.RouteChangedListener
                    public final void onRouteChanged() {
                        for (Navigator.RouteChangedListener routeChangedListener2 : this.f38471a.f38495g) {
                            if (routeChangedListener2 != null) {
                                routeChangedListener2.onRouteChanged();
                            }
                        }
                    }
                }));
            }
            this.f38495g.add(routeChangedListener);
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void addTrafficUpdatedListener(Navigator.TrafficUpdatedListener trafficUpdatedListener) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aD);
            com.google.android.libraries.navigation.internal.aad.t.c(trafficUpdatedListener, "Listener must be non-null");
            if (this.f38497i.isEmpty() && trafficUpdatedListener != null) {
                this.f38503o.f34177v = new ff(new Navigator.TrafficUpdatedListener() { // from class: com.google.android.libraries.navigation.internal.wf.em
                    @Override // com.google.android.libraries.navigation.Navigator.TrafficUpdatedListener
                    public final void onTrafficUpdated() {
                        for (Navigator.TrafficUpdatedListener trafficUpdatedListener2 : this.f38467a.f38497i) {
                            if (trafficUpdatedListener2 != null) {
                                trafficUpdatedListener2.onTrafficUpdated();
                            }
                        }
                    }
                });
            }
            this.f38497i.add(trafficUpdatedListener);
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

    public final com.google.android.libraries.navigation.internal.nh.p b() {
        try {
            return this.f38503o.f34160e;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    final com.google.android.libraries.navigation.internal.rl.e c() {
        com.google.android.libraries.navigation.internal.rl.e eVarB;
        synchronized (d()) {
            eVarB = this.f38503o.b();
        }
        return eVarB;
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized void cleanup() {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ah);
            this.f38503o.i();
            this.A.b();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized void clearDestinations() {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ai);
            this.f38503o.j();
            ae aeVar = this.f38514z;
            if (aeVar != null) {
                aeVar.c();
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void clearLicensePlateRestrictionInfo() {
        try {
            this.f38491c.d(-1, "");
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized Waypoint continueToNextDestination() {
        com.google.android.libraries.navigation.internal.bs.cg cgVarA;
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ak);
            cgVarA = this.f38503o.a();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
        return cgVarA == null ? null : new Waypoint(cgVarA);
    }

    @VisibleForTesting
    final Object d() {
        return this.f38512x.H().f16712j ? this : this.f38503o;
    }

    public final void e(ey eyVar) throws Throwable {
        try {
            if (this.f38496h.isEmpty()) {
                this.f38503o.f34176u = new fd(new ey() { // from class: com.google.android.libraries.navigation.internal.wf.eo
                    @Override // com.google.android.libraries.navigation.internal.wf.ey
                    public final void a(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
                        for (ey eyVar2 : this.f38469a.f38496h) {
                            if (eyVar2 != null) {
                                eyVar2.a(bdVar);
                            }
                        }
                    }
                });
            }
            this.f38496h.add(eyVar);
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

    public final void f() {
        try {
            this.f38503o.f34173r.a();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<RouteInfo> fetchRouteInfo(Waypoint waypoint, RoutingOptions routingOptions) {
        try {
            m mVarE = m.e();
            this.f38508t.b(new es(this, waypoint, routingOptions, mVarE));
            return mVarE;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public final void g() {
        try {
            this.f38503o.f34173r.b();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final RouteSegment getCurrentRouteSegment() {
        try {
            synchronized (d()) {
                try {
                    this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.al);
                    com.google.android.libraries.navigation.internal.uz.a aVarE = this.f38503o.e();
                    com.google.android.libraries.navigation.internal.rl.e eVarB = this.f38503o.b();
                    if (aVarE != null && eVarB != null) {
                        com.google.android.libraries.navigation.internal.bs.bd bdVar = eVarB.f34124e;
                        if (bdVar != null && bdVar.f20991s != null) {
                            ig igVar = bdVar.f20991s;
                            if ((igVar.f14153b & 16) == 0) {
                                return new fx(aVarE);
                            }
                            int i7 = bdVar.i();
                            return new fx(aVarE, bc.a(igVar, i7, i7 - this.f38503o.c().f34133b));
                        }
                        return new fx(aVarE);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final TimeAndDistance getCurrentTimeAndDistance() {
        TimeAndDistance timeAndDistance;
        try {
            synchronized (d()) {
                this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.am);
                com.google.android.libraries.navigation.internal.rl.j jVarC = this.f38503o.c();
                timeAndDistance = jVarC == null ? null : new TimeAndDistance(jVarC);
            }
            return timeAndDistance;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final List<RouteSegment> getRouteSegments() {
        ArrayList arrayList;
        try {
            synchronized (d()) {
                try {
                    this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.an);
                    List listF = this.f38503o.f();
                    arrayList = new ArrayList();
                    Iterator it = listF.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new fx((com.google.android.libraries.navigation.internal.uz.a) it.next()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final Simulator getSimulator() {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ao);
            com.google.android.libraries.navigation.internal.rm.j jVar = this.f38503o;
            com.google.android.libraries.navigation.internal.ya.ar.q(jVar.f34161f);
            return new gc(jVar.f34161f, this.f38491c, this.f38507s, this.f38499k, this.f38500l);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final List<TimeAndDistance> getTimeAndDistanceList() {
        ArrayList arrayList;
        try {
            synchronized (d()) {
                try {
                    this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ap);
                    List listG = this.f38503o.g();
                    arrayList = new ArrayList();
                    Iterator it = listG.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new TimeAndDistance((com.google.android.libraries.navigation.internal.rl.j) it.next()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final List<LatLng> getTraveledRoute() {
        List<LatLng> listD;
        try {
            synchronized (d()) {
                this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aq);
                listD = z.d(this.f38503o.h());
            }
            return listD;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public final void h(ey eyVar) {
        try {
            this.f38496h.remove(eyVar);
            if (this.f38496h.isEmpty()) {
                this.f38503o.f34176u = null;
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public final void i(List list, boolean z6) throws NavigationTransactionRecorder.TransactionException {
        if (z6) {
            ao.a(list, true);
        }
        com.google.android.libraries.navigation.internal.rm.j jVar = this.f38503o;
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        if (l()) {
            emVar.h(this.f38511w);
        }
        emVar.j(list);
        jVar.f34156a.a(new com.google.android.libraries.navigation.internal.sb.i(com.google.android.libraries.navigation.internal.yc.er.o(emVar.g())));
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final boolean isGuidanceRunning() {
        boolean zV;
        try {
            synchronized (d()) {
                this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ar);
                zV = this.f38503o.v();
            }
            return zV;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    public final void j(List list) throws NavigationTransactionRecorder.TransactionException {
        com.google.android.libraries.navigation.internal.wi.b bVarA = this.f38508t.a();
        if (bVarA != null) {
            if (((com.google.android.libraries.navigation.internal.wi.a) bVarA).f38681a) {
                i(list, true);
                return;
            }
            return;
        }
        synchronized (f38489a) {
            try {
                List list2 = this.f38501m;
                if (list2 != null) {
                    list2.addAll(list);
                } else {
                    this.f38501m = new ArrayList(list);
                    this.f38508t.b(new ex(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void k(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        this.f38503o.t(bdVar);
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final boolean registerServiceForNavUpdates(String str, String str2, int i7) throws Throwable {
        DisplayMetrics displayMetrics;
        try {
            NavigationUpdatesOptions.Builder builder = NavigationUpdatesOptions.builder();
            ((com.google.android.libraries.navigation.c) builder).f5741b = 0;
            ((com.google.android.libraries.navigation.c) builder).f5740a = i7;
            ((com.google.android.libraries.navigation.c) builder).f5743d = (byte) 3;
            DisplayMetrics displayMetrics2 = this.f38493e.getResources().getDisplayMetrics();
            if (displayMetrics2 == null) {
                throw new NullPointerException("Null displayMetrics");
            }
            ((com.google.android.libraries.navigation.c) builder).f5742c = displayMetrics2;
            if (((com.google.android.libraries.navigation.c) builder).f5743d == 3 && (displayMetrics = ((com.google.android.libraries.navigation.c) builder).f5742c) != null) {
                return registerServiceForNavUpdates(str, str2, new com.google.android.libraries.navigation.d(((com.google.android.libraries.navigation.c) builder).f5740a, ((com.google.android.libraries.navigation.c) builder).f5741b, displayMetrics));
            }
            StringBuilder sb = new StringBuilder();
            if ((((com.google.android.libraries.navigation.c) builder).f5743d & 1) == 0) {
                sb.append(" numNextStepsToPreview");
            }
            if ((((com.google.android.libraries.navigation.c) builder).f5743d & 2) == 0) {
                sb.append(" generatedStepImagesType");
            }
            if (((com.google.android.libraries.navigation.c) builder).f5742c == null) {
                sb.append(" displayMetrics");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeArrivalListener(Navigator.ArrivalListener arrivalListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.at);
            com.google.android.libraries.navigation.internal.aad.t.c(arrivalListener, "Listener must be non-null");
            this.f38494f.remove(arrivalListener);
            if (this.f38494f.isEmpty()) {
                this.f38503o.f34174s = null;
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeNavigationSessionListener(Navigator.NavigationSessionListener navigationSessionListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.ax);
            com.google.android.libraries.navigation.internal.aad.t.c(navigationSessionListener, "Listener must be non-null");
            this.f38498j.remove(navigationSessionListener);
            if (this.f38498j.isEmpty()) {
                this.f38503o.f34178w = null;
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeRemainingTimeOrDistanceChangedListener(Navigator.RemainingTimeOrDistanceChangedListener remainingTimeOrDistanceChangedListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aj);
            com.google.android.libraries.navigation.internal.aad.t.c(remainingTimeOrDistanceChangedListener, "Listener must be non-null");
            fa faVar = (fa) this.f38505q.remove(remainingTimeOrDistanceChangedListener);
            if (faVar != null) {
                this.f38503o.z(faVar);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeReroutingListener(Navigator.ReroutingListener reroutingListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.as);
            com.google.android.libraries.navigation.internal.aad.t.c(reroutingListener, "Listener must be non-null");
            fb fbVar = (fb) this.f38506r.remove(reroutingListener);
            if (fbVar != null) {
                this.f38503o.d().f34190c.remove(fbVar);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeRouteChangedListener(Navigator.RouteChangedListener routeChangedListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.az);
            com.google.android.libraries.navigation.internal.aad.t.c(routeChangedListener, "Listener must be non-null");
            this.f38495g.remove(routeChangedListener);
            if (this.f38495g.isEmpty()) {
                this.f38503o.A(null);
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void removeTrafficUpdatedListener(Navigator.TrafficUpdatedListener trafficUpdatedListener) {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aD);
            com.google.android.libraries.navigation.internal.aad.t.c(trafficUpdatedListener, "Listener must be non-null");
            this.f38497i.remove(trafficUpdatedListener);
            if (this.f38497i.isEmpty()) {
                this.f38503o.f34177v = null;
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized void setAudioGuidance(@Navigator.AudioGuidance int i7) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.au);
            this.f38503o.l(i7);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestination(Waypoint waypoint) {
        try {
            return setDestinations(ht.d(waypoint), new RoutingOptions(), new DisplayOptions());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestinations(List<Waypoint> list) {
        try {
            return setDestinations(list, new RoutingOptions(), new DisplayOptions());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    @UiThread
    public final void setHeadsUpNotificationEnabled(boolean z6) {
        try {
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.av);
            com.google.android.libraries.navigation.internal.rm.j jVar = this.f38503o;
            if (jVar.f34169n == z6) {
                return;
            }
            jVar.f34169n = z6;
            jVar.r();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void setLicensePlateRestrictionInfo(int i7, String str) {
        try {
            this.f38491c.d(i7, str);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void setSpeedAlertOptions(SpeedAlertOptions speedAlertOptions) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aB);
            if (speedAlertOptions == null) {
                this.f38502n.f38253a.clear();
                com.google.android.libraries.navigation.internal.ub.r rVar = this.f38504p.f37323e;
                ((com.google.android.libraries.navigation.environment.co) rVar).f5876a.clear();
                ((com.google.android.libraries.navigation.environment.co) rVar).f5877b = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                return;
            }
            SpeedAlertSeverity speedAlertSeverity = SpeedAlertSeverity.MINOR;
            float speedAlertThresholdPercentage = speedAlertOptions.getSpeedAlertThresholdPercentage(speedAlertSeverity);
            SpeedAlertSeverity speedAlertSeverity2 = SpeedAlertSeverity.MAJOR;
            float speedAlertThresholdPercentage2 = speedAlertOptions.getSpeedAlertThresholdPercentage(speedAlertSeverity2);
            double severityUpgradeDurationSeconds = speedAlertOptions.getSeverityUpgradeDurationSeconds();
            ag agVar = this.f38502n;
            Map map = agVar.f38253a;
            Float fValueOf = Float.valueOf(speedAlertThresholdPercentage);
            map.put(speedAlertSeverity, fValueOf);
            Map map2 = agVar.f38253a;
            Float fValueOf2 = Float.valueOf(speedAlertThresholdPercentage2);
            map2.put(speedAlertSeverity2, fValueOf2);
            com.google.android.libraries.navigation.internal.ub.r rVar2 = this.f38504p.f37323e;
            ((com.google.android.libraries.navigation.environment.co) rVar2).f5876a.put(speedAlertSeverity, fValueOf);
            ((com.google.android.libraries.navigation.environment.co) rVar2).f5876a.put(speedAlertSeverity2, fValueOf2);
            ((com.google.android.libraries.navigation.environment.co) rVar2).f5877b = com.google.android.libraries.navigation.internal.ya.an.i(Double.valueOf(severityUpgradeDurationSeconds));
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void setSpeedingListener(SpeedingListener speedingListener) throws Throwable {
        try {
            ag agVar = this.f38502n;
            agVar.f38254b = com.google.android.libraries.navigation.internal.ya.an.h(speedingListener);
            if (speedingListener == null) {
                this.f38504p.f37320b.c(agVar);
            } else {
                this.f38504p.f37320b.b(agVar);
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void setTaskRemovedBehavior(int i7) throws Throwable {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aC);
            if (i7 == 0) {
                this.B.a(true);
            } else {
                if (i7 != 1) {
                    throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid setTaskRemovedBehavior value: "));
                }
                this.B.a(false);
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final void setTransactionIds(List<String> list) throws NavigationTransactionRecorder.TransactionException {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aE);
            j(list);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized void startGuidance() {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aF);
            this.f38503o.o(this.f38513y);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final void stopGuidance() {
        try {
            this.f38507s.a(com.google.android.libraries.navigation.internal.ys.p.aG);
            this.f38503o.p();
            ae aeVar = this.f38514z;
            if (aeVar != null) {
                aeVar.c();
            }
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final boolean unregisterServiceForNavUpdates() {
        try {
            ae aeVar = this.f38514z;
            if (aeVar != null && aeVar.f38245f) {
                aeVar.f38241b.unbindService(aeVar.f38251l);
                aeVar.a();
                return true;
            }
            return false;
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestinations(List<Waypoint> list, CustomRoutesOptions customRoutesOptions) {
        try {
            return setDestinations(list, customRoutesOptions, new DisplayOptions());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestination(Waypoint waypoint, RoutingOptions routingOptions) {
        try {
            return setDestinations(ht.d(waypoint), routingOptions, new DisplayOptions());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestinations(final List<Waypoint> list, CustomRoutesOptions customRoutesOptions, DisplayOptions displayOptions) throws Throwable {
        com.google.android.libraries.navigation.internal.ys.p pVar;
        com.google.android.libraries.navigation.internal.acv.al alVar;
        try {
            com.google.android.libraries.navigation.internal.we.a aVar = this.f38507s;
            if (list.size() > 1) {
                pVar = com.google.android.libraries.navigation.internal.ys.p.aw;
            } else {
                pVar = com.google.android.libraries.navigation.internal.ys.p.aA;
            }
            aVar.a(pVar);
            final com.google.android.libraries.navigation.internal.uv.b bVarA = com.google.android.libraries.navigation.internal.uv.b.a();
            ga gaVar = new ga(bVarA);
            final com.google.android.libraries.navigation.internal.vg.d dVarA = this.f38509u.a(com.google.android.libraries.navigation.internal.aav.b.NAVIGATION_SET_DESTINATION);
            fj fjVar = this.f38499k;
            if (!((ft) fjVar).f(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN)) {
                ((ft) fjVar).c(1);
                com.google.android.libraries.navigation.internal.uu.c cVar = com.google.android.libraries.navigation.internal.uu.c.QUOTA_CHECK_FAILED;
                dVarA.b(cVar.ordinal());
                bVarA.d(cVar);
            } else {
                com.google.android.libraries.navigation.internal.rm.j jVar = this.f38503o;
                com.google.android.libraries.navigation.internal.yc.er erVarD = Waypoint.d(list);
                com.google.android.libraries.navigation.internal.acv.v vVar = ge.f38570a;
                com.google.android.libraries.navigation.internal.ya.ar.r(customRoutesOptions.routeToken(), "A route token must be set.");
                hs hsVar = (hs) hv.f17144a.q();
                int iTravelMode = customRoutesOptions.travelMode();
                if (iTravelMode == 0) {
                    alVar = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
                } else if (iTravelMode == 1) {
                    alVar = com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER;
                } else {
                    throw new IllegalArgumentException("Unsupported travel mode: " + iTravelMode);
                }
                jy jyVarC = ge.c(alVar, ju.f14290c);
                if (!hsVar.f15117b.G()) {
                    hsVar.x();
                }
                hv hvVar = (hv) hsVar.f15117b;
                jyVarC.getClass();
                hvVar.f17150f = jyVarC;
                hvVar.f17146b |= 1;
                com.google.android.libraries.navigation.internal.aco.fx fxVar = (com.google.android.libraries.navigation.internal.aco.fx) com.google.android.libraries.navigation.internal.aco.fy.f13912a.q();
                com.google.android.libraries.navigation.internal.adh.x xVarT = com.google.android.libraries.navigation.internal.adh.x.t(com.google.android.libraries.navigation.internal.yq.g.f40602e.j(customRoutesOptions.routeToken()));
                if (!fxVar.f15117b.G()) {
                    fxVar.x();
                }
                com.google.android.libraries.navigation.internal.aco.fy fyVar = (com.google.android.libraries.navigation.internal.aco.fy) fxVar.f15117b;
                fyVar.f13914b |= 1;
                fyVar.f13915c = xVarT;
                com.google.android.libraries.navigation.internal.aco.fy fyVar2 = (com.google.android.libraries.navigation.internal.aco.fy) fxVar.v();
                if (!hsVar.f15117b.G()) {
                    hsVar.x();
                }
                hv hvVar2 = (hv) hsVar.f15117b;
                fyVar2.getClass();
                hvVar2.f17149e = fyVar2;
                hvVar2.f17148d = 64;
                if (!hsVar.f15117b.G()) {
                    hsVar.x();
                }
                hv hvVar3 = (hv) hsVar.f15117b;
                hvVar3.f17146b |= 256;
                hvVar3.f17155k = 1;
                com.google.android.libraries.navigation.internal.aco.c cVarA = ge.a();
                if (!hsVar.f15117b.G()) {
                    hsVar.x();
                }
                hv hvVar4 = (hv) hsVar.f15117b;
                com.google.android.libraries.navigation.internal.aco.d dVar = (com.google.android.libraries.navigation.internal.aco.d) cVarA.v();
                dVar.getClass();
                hvVar4.f17162r = dVar;
                hvVar4.f17146b |= 134217728;
                com.google.android.libraries.navigation.internal.aco.bt btVar = (com.google.android.libraries.navigation.internal.aco.bt) com.google.android.libraries.navigation.internal.aco.by.f13522a.q();
                in inVar = (in) is.f14196a.q();
                int i7 = ir.f14193c;
                if (!inVar.f15117b.G()) {
                    inVar.x();
                }
                is isVar = (is) inVar.f15117b;
                int i8 = i7 - 1;
                if (i7 != 0) {
                    isVar.f14200d = i8;
                    isVar.f14198b = 64 | isVar.f14198b;
                    if (!btVar.f15117b.G()) {
                        btVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aco.by byVar = (com.google.android.libraries.navigation.internal.aco.by) btVar.f15117b;
                    is isVar2 = (is) inVar.v();
                    isVar2.getClass();
                    byVar.f13527e = isVar2;
                    byVar.f13524b |= 512;
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv hvVar5 = (hv) hsVar.f15117b;
                    com.google.android.libraries.navigation.internal.aco.by byVar2 = (com.google.android.libraries.navigation.internal.aco.by) btVar.v();
                    byVar2.getClass();
                    hvVar5.f17152h = byVar2;
                    hvVar5.f17146b |= 4;
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv.h((hv) hsVar.f15117b);
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv.e((hv) hsVar.f15117b);
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv.g((hv) hsVar.f15117b);
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv.i((hv) hsVar.f15117b);
                    com.google.android.libraries.navigation.internal.acv.v vVar2 = ge.f38570a;
                    if (!hsVar.f15117b.G()) {
                        hsVar.x();
                    }
                    hv hvVar6 = (hv) hsVar.f15117b;
                    vVar2.getClass();
                    hvVar6.f17159o = vVar2;
                    hvVar6.f17146b |= 1048576;
                    jVar.w(erVarD, (hv) hsVar.v(), z.b(displayOptions), 0L, new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.wf.er
                        @Override // com.google.android.libraries.navigation.internal.ya.as
                        public final boolean a(Object obj) {
                            return true;
                        }
                    }).c(new com.google.android.libraries.navigation.internal.uu.a() { // from class: com.google.android.libraries.navigation.internal.wf.ek
                        @Override // com.google.android.libraries.navigation.internal.uu.a
                        public final void a(Object obj) {
                            com.google.android.libraries.navigation.internal.uu.c cVar2 = (com.google.android.libraries.navigation.internal.uu.c) obj;
                            dVarA.b(cVar2.ordinal());
                            if (fy.a(cVar2)) {
                                this.f38459a.f38499k.c(list.size());
                            }
                            bVarA.d(cVar2);
                        }
                    });
                } else {
                    throw null;
                }
            }
            return gaVar;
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestination(Waypoint waypoint, RoutingOptions routingOptions, DisplayOptions displayOptions) {
        try {
            return setDestinations(ht.d(waypoint), routingOptions, displayOptions);
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final boolean registerServiceForNavUpdates(String str, String str2, NavigationUpdatesOptions navigationUpdatesOptions) throws Throwable {
        try {
            if (this.f38514z == null) {
                this.f38514z = new ae(this, this.f38493e, this.f38503o, this.f38510v);
            }
            final ae aeVar = this.f38514z;
            if (aeVar != null && !aeVar.f38245f) {
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(str, str2));
                if (!aeVar.f38241b.bindService(intent, aeVar.f38251l, 1)) {
                    return false;
                }
                aeVar.f38250k = Math.max(0, Math.min(navigationUpdatesOptions.numNextStepsToPreview(), 1000));
                ((com.google.android.libraries.navigation.internal.rm.j) aeVar.f38242c).f34167l = new com.google.android.libraries.navigation.internal.uu.b() { // from class: com.google.android.libraries.navigation.internal.wf.ac
                    /* JADX WARN: Code duplicated, block: B:65:0x0155 A[PHI: r14
  0x0155: PHI (r14v14 int) = (r14v13 int), (r14v16 int) binds: [B:67:0x0159, B:63:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r12v3 */
                    /* JADX WARN: Type inference failed for: r12v34 */
                    /* JADX WARN: Type inference failed for: r12v35 */
                    /* JADX WARN: Type inference failed for: r12v36 */
                    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
                    /* JADX WARN: Type inference failed for: r12v9, types: [com.google.android.libraries.navigation.internal.sr.m] */
                    /* JADX WARN: Type inference failed for: r13v0, types: [com.google.android.libraries.mapsplatform.turnbyturn.model.StepInfo$Builder] */
                    /* JADX WARN: Type inference failed for: r14v2 */
                    /* JADX WARN: Type inference failed for: r14v24 */
                    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
                    /* JADX WARN: Type inference failed for: r6v0 */
                    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r6v8 */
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
                    @Override // com.google.android.libraries.navigation.internal.uu.b
                    public final void a(com.google.android.libraries.navigation.internal.rg.b bVar) {
                        boolean z6;
                        ?? IntValue;
                        com.google.android.libraries.navigation.internal.bs.bn[] bnVarArr;
                        StepInfo stepInfoBuild;
                        Bitmap bitmapB;
                        Iterator it;
                        int i7;
                        int i8;
                        com.google.android.libraries.navigation.internal.bs.bd bdVar = bVar.f34054b;
                        if (bdVar == null || bVar.f34055c == null) {
                            return;
                        }
                        ae aeVar2 = aeVar;
                        boolean z7 = true;
                        ?? r6 = 0;
                        if (aeVar2.f38249j == null || bdVar.k() != aeVar2.f38249j.length) {
                            gd gdVar = aeVar2.f38243d;
                            com.google.android.libraries.navigation.internal.bs.bn[] bnVarArr2 = bVar.f34054b.f20982j;
                            NavigationUpdatesOptions navigationUpdatesOptions2 = aeVar2.f38246g;
                            StepInfo[] stepInfoArr = new StepInfo[bnVarArr2.length];
                            int i9 = 0;
                            while (i9 < bnVarArr2.length) {
                                com.google.android.libraries.navigation.internal.bs.bn bnVar = bnVarArr2[i9];
                                if (bnVar == null) {
                                    bnVarArr = bnVarArr2;
                                    stepInfoBuild = null;
                                } else {
                                    Spanned spanned = bnVar.f21048p;
                                    ?? Builder = StepInfo.builder();
                                    Builder.setFullInstructionText(spanned.toString());
                                    o[] oVarArr = t.f38632a;
                                    int length = oVarArr.length;
                                    ?? r14 = r6;
                                    while (true) {
                                        if (r14 >= 60) {
                                            IntValue = r6;
                                            break;
                                        }
                                        o oVar = oVarArr[r14];
                                        if (oVar.a(bnVar)) {
                                            int i10 = oVar.f38630c;
                                            IntValue = i10;
                                            if (bnVar.E != com.google.android.libraries.navigation.internal.aco.el.LEFT) {
                                                break;
                                            }
                                            com.google.android.libraries.navigation.internal.yc.ez ezVar = t.f38633b;
                                            Integer numValueOf = Integer.valueOf(i10);
                                            IntValue = i10;
                                            if (!ezVar.containsKey(numValueOf)) {
                                                break;
                                            }
                                            IntValue = ((Integer) ezVar.get(numValueOf)).intValue();
                                            break;
                                        }
                                        r14++;
                                    }
                                    Builder.setManeuver(IntValue);
                                    Builder.setDrivingSide(((Integer) gd.f38564a.getOrDefault(bnVar.E, Integer.valueOf((int) r6))).intValue());
                                    Builder.setFullRoadName(gdVar.f38565b.b(bnVar, r6).toString());
                                    Builder.setSimpleRoadName(gdVar.f38565b.b(bnVar, z7).toString());
                                    com.google.android.libraries.navigation.internal.bs.bo boVar = bnVar.f21053u;
                                    Builder.setExitNumber(boVar == null ? null : boVar.e());
                                    Builder.setRoundaboutTurnNumber(Integer.valueOf(bnVar.f21040h));
                                    Builder.setStepNumber(Integer.valueOf(bnVar.f21041i));
                                    Builder.setDistanceFromPrevStepMeters(Integer.valueOf(bnVar.f21044l));
                                    Builder.setTimeFromPrevStepSeconds(Integer.valueOf(bnVar.f21046n));
                                    com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
                                    Iterator it2 = bnVar.B.iterator();
                                    while (it2.hasNext()) {
                                        com.google.android.libraries.navigation.internal.bs.ao aoVar = (com.google.android.libraries.navigation.internal.bs.ao) it2.next();
                                        int i11 = aoVar.f20922b;
                                        Lane.Builder builder = Lane.builder();
                                        boolean z8 = i11 == com.google.android.libraries.navigation.internal.aco.dp.f13678a;
                                        com.google.android.libraries.navigation.internal.yc.em emVar2 = new com.google.android.libraries.navigation.internal.yc.em();
                                        for (com.google.android.libraries.navigation.internal.bs.aq aqVar : aoVar.f20921a) {
                                            com.google.android.libraries.navigation.internal.bs.bn[] bnVarArr3 = bnVarArr2;
                                            LaneDirection.Builder builder2 = LaneDirection.builder();
                                            builder2.setIsRecommended(Boolean.valueOf(z8));
                                            com.google.android.libraries.navigation.internal.aco.dt dtVar = aqVar.f20923a;
                                            boolean z9 = aqVar.f20924b;
                                            int iOrdinal = dtVar.ordinal();
                                            if (iOrdinal != 0) {
                                                it = it2;
                                                if (iOrdinal == 1) {
                                                    i8 = 2;
                                                    if (z9) {
                                                        i7 = 3;
                                                    } else {
                                                        i7 = i8;
                                                    }
                                                } else if (iOrdinal == 2) {
                                                    i8 = 4;
                                                    if (z9) {
                                                        i7 = 5;
                                                    } else {
                                                        i7 = i8;
                                                    }
                                                } else if (iOrdinal == 3) {
                                                    i7 = z9 ? 7 : 6;
                                                } else if (iOrdinal != 4) {
                                                    i7 = 0;
                                                } else {
                                                    i7 = z9 ? 9 : 8;
                                                }
                                            } else {
                                                it = it2;
                                                i7 = 1;
                                            }
                                            builder2.setLaneShape(i7);
                                            emVar2.h(builder2.build());
                                            bnVarArr2 = bnVarArr3;
                                            it2 = it;
                                            z8 = false;
                                        }
                                        builder.setLaneDirections(emVar2.g());
                                        emVar.h(builder.build());
                                    }
                                    bnVarArr = bnVarArr2;
                                    Builder.setLanes(emVar.g());
                                    if (navigationUpdatesOptions2.generatedStepImagesType() == 1) {
                                        Drawable drawableC = com.google.android.libraries.navigation.internal.bo.d.c(bnVar, -1);
                                        int iRound = Math.round(navigationUpdatesOptions2.displayMetrics().density * 128.0f);
                                        int iRound2 = Math.round(navigationUpdatesOptions2.displayMetrics().density * 128.0f);
                                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                        Builder.setManeuverBitmap(com.google.android.libraries.navigation.internal.hm.f.b(drawableC, iRound, iRound2, config));
                                        int iRound3 = Math.round(navigationUpdatesOptions2.displayMetrics().density * 500.0f);
                                        float f7 = navigationUpdatesOptions2.displayMetrics().density * 74.0f;
                                        List list = bnVar.B;
                                        int iRound4 = Math.round(f7);
                                        if (list.isEmpty()) {
                                            bitmapB = null;
                                        } else {
                                            if (gdVar.f38569f == null) {
                                                gdVar.f38569f = new MultiIconView(gdVar.f38566c);
                                            }
                                            com.google.android.libraries.geo.navcore.ui.header.views.h.a(gdVar.f38569f, list, gdVar.f38568e, gdVar.f38567d.a(false, false), -1);
                                            bitmapB = com.google.android.libraries.navigation.internal.hm.f.b(com.google.android.libraries.navigation.internal.ka.c.a(gdVar.f38569f).mutate(), iRound3, iRound4, config);
                                        }
                                        Builder.setLanesBitmap(bitmapB);
                                    }
                                    stepInfoBuild = Builder.build();
                                }
                                stepInfoArr[i9] = stepInfoBuild;
                                i9++;
                                bnVarArr2 = bnVarArr;
                                z7 = true;
                                r6 = 0;
                            }
                            aeVar2.f38249j = stepInfoArr;
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        NavInfo.Builder builder3 = NavInfo.builder();
                        builder3.setNavState(1);
                        builder3.setRouteChanged(z6);
                        builder3.setCurrentStep(aeVar2.f38249j[bVar.f34055c.f21041i]);
                        builder3.setTimeToCurrentStepSeconds(Integer.valueOf(bVar.f34059g));
                        builder3.setDistanceToCurrentStepMeters(Integer.valueOf(Math.max(0, bVar.f34058f)));
                        builder3.setTimeToNextDestinationSeconds(Integer.valueOf(bVar.c()));
                        builder3.setDistanceToNextDestinationMeters(Integer.valueOf(bVar.f34061i));
                        builder3.setTimeToFinalDestinationSeconds(Integer.valueOf(bVar.b()));
                        builder3.setDistanceToFinalDestinationMeters(Integer.valueOf(bVar.f34060h));
                        int i12 = aeVar2.f38250k;
                        if (i12 > 0) {
                            int i13 = bVar.f34055c.f21041i + 1;
                            StepInfo[] stepInfoArr2 = aeVar2.f38249j;
                            builder3.setRemainingSteps((StepInfo[]) Arrays.copyOfRange(stepInfoArr2, i13, Math.min(stepInfoArr2.length, i12 + i13)));
                        }
                        aeVar2.b(builder3.build());
                    }
                };
                aeVar.f38240a.addReroutingListener(aeVar.f38247h);
                aeVar.f38240a.addRouteChangedListener(aeVar.f38248i);
                aeVar.f38246g = navigationUpdatesOptions;
                return true;
            }
            return false;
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

    @Override // com.google.android.libraries.navigation.Navigator
    public final ListenableResultFuture<Navigator.RouteStatus> setDestinations(List<Waypoint> list, RoutingOptions routingOptions) {
        try {
            return setDestinations(list, routingOptions, new DisplayOptions());
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator
    public final synchronized ListenableResultFuture<Navigator.RouteStatus> setDestinations(final List<Waypoint> list, RoutingOptions routingOptions, DisplayOptions displayOptions) {
        com.google.android.libraries.navigation.internal.ys.p pVar;
        ga gaVar;
        try {
            try {
                if (routingOptions.getRoutingStrategy() == 2) {
                    List<Integer> targetDistancesMeters = routingOptions.getTargetDistancesMeters();
                    com.google.android.libraries.navigation.internal.aad.t.c(targetDistancesMeters, "Trying to use RoutingStrategy.TARGET_DISTANCE but targetDistancesMeters is null.");
                    com.google.android.libraries.navigation.internal.aad.t.a(!targetDistancesMeters.isEmpty(), "Trying to use RoutingStrategy.TARGET_DISTANCE but targetDistancesMeters is empty.");
                    for (Integer num : targetDistancesMeters) {
                        com.google.android.libraries.navigation.internal.aad.t.c(num, "Trying to use RoutingStrategy.TARGET_DISTANCE but targetDistancesMeters contains a null element.");
                        com.google.android.libraries.navigation.internal.aad.t.a(num.intValue() > 0, "Trying to use RoutingStrategy.TARGET_DISTANCE but targetDistancesMeters contains a negative distance or zero.");
                    }
                }
                com.google.android.libraries.navigation.internal.we.a aVar = this.f38507s;
                if (list.size() > 1) {
                    pVar = com.google.android.libraries.navigation.internal.ys.p.aw;
                } else {
                    pVar = com.google.android.libraries.navigation.internal.ys.p.aA;
                }
                aVar.a(pVar);
                final com.google.android.libraries.navigation.internal.uv.b bVarA = com.google.android.libraries.navigation.internal.uv.b.a();
                gaVar = new ga(bVarA);
                final com.google.android.libraries.navigation.internal.vg.d dVarA = this.f38509u.a(com.google.android.libraries.navigation.internal.aav.b.NAVIGATION_SET_DESTINATION);
                if (this.f38499k.a()) {
                    this.f38503o.w(Waypoint.d(list), ge.b(routingOptions, displayOptions.getShowTrafficLights(), displayOptions.getShowStopSigns(), this.f38491c), z.b(displayOptions), routingOptions.getLocationTimeoutMs(), new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.wf.ej
                        @Override // com.google.android.libraries.navigation.internal.ya.as
                        public final boolean a(Object obj) {
                            return true;
                        }
                    }).c(new com.google.android.libraries.navigation.internal.uu.a() { // from class: com.google.android.libraries.navigation.internal.wf.el
                        @Override // com.google.android.libraries.navigation.internal.uu.a
                        public final void a(Object obj) {
                            com.google.android.libraries.navigation.internal.uu.c cVar = (com.google.android.libraries.navigation.internal.uu.c) obj;
                            dVarA.b(cVar.ordinal());
                            if (fy.a(cVar)) {
                                this.f38463a.f38499k.b(list.size());
                            }
                            bVarA.d(cVar);
                        }
                    });
                } else {
                    com.google.android.libraries.navigation.internal.uu.c cVar = com.google.android.libraries.navigation.internal.uu.c.QUOTA_CHECK_FAILED;
                    dVarA.b(cVar.ordinal());
                    bVarA.d(cVar);
                }
            } catch (Throwable th) {
                throw th;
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
        return gaVar;
    }
}
