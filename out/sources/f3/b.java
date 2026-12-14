package f3;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import com.google.android.libraries.navigation.ArrivalEvent;
import com.google.android.libraries.navigation.Navigator;
import d3.c;
import d3.d;
import d3.e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static b f47491n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f47492o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f47493p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static float f47494q = 15.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static float f47495r = 14.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f47496s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f47497t = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Navigator f47505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f47506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private LatLng f47507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f47508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f47509l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList f47498a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f47499b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CopyOnWriteArrayList f47500c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CopyOnWriteArrayList f47501d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CopyOnWriteArrayList f47502e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CopyOnWriteArrayList f47503f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CopyOnWriteArrayList f47504g = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Navigator.ArrivalListener f47510m = new Navigator.ArrivalListener() { // from class: f3.a
        @Override // com.google.android.libraries.navigation.Navigator.ArrivalListener
        public final void onArrival(ArrivalEvent arrivalEvent) {
            this.f47490a.o(arrivalEvent);
        }
    };

    public static b j() {
        if (f47491n == null) {
            synchronized (b.class) {
                try {
                    if (f47491n == null) {
                        f47491n = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47491n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(ArrivalEvent arrivalEvent) {
        E();
    }

    public void A(boolean z6) {
        this.f47499b = z6;
    }

    public void B(Navigator navigator) {
        this.f47505h = navigator;
    }

    public void C(String str, LatLng latLng, String str2, double d7) {
        this.f47506i = str;
        this.f47507j = latLng;
        this.f47508k = str2;
        this.f47509l = d7;
    }

    public void D() {
        Iterator it = this.f47503f.iterator();
        while (it.hasNext()) {
            ((d3.a) it.next()).showRouteView();
        }
    }

    public void E() {
        if (this.f47505h != null) {
            L.d("GoogleMapInfoManager", "stopGuidance: [] ");
            b3.a.r().n(false, x.a());
            this.f47505h.stopGuidance();
            this.f47505h.clearDestinations();
            for (c cVar : this.f47498a) {
                if (cVar != null) {
                    cVar.onArrival();
                }
            }
            u();
            this.f47505h.unregisterServiceForNavUpdates();
            j().B(null);
            b3.a.r().f(x.a());
        }
    }

    public void b() {
        Navigator navigator = this.f47505h;
        if (navigator != null) {
            navigator.addArrivalListener(this.f47510m);
        }
    }

    public void c(d3.a aVar) {
        if (this.f47503f.contains(aVar)) {
            return;
        }
        this.f47503f.add(aVar);
    }

    public void d(d3.b bVar) {
        if (this.f47504g.contains(bVar)) {
            return;
        }
        this.f47504g.add(bVar);
    }

    public void e(c cVar) {
        if (this.f47498a.contains(cVar)) {
            return;
        }
        this.f47498a.add(cVar);
    }

    public void f(d dVar) {
        if (this.f47500c.contains(dVar)) {
            return;
        }
        this.f47500c.add(dVar);
    }

    public void g(e eVar) {
        if (this.f47502e.contains(eVar)) {
            return;
        }
        this.f47502e.add(eVar);
    }

    public String h() {
        return this.f47508k;
    }

    public double i() {
        return this.f47509l;
    }

    public LatLng k() {
        return this.f47507j;
    }

    public Navigator l() {
        return this.f47505h;
    }

    public String m() {
        return this.f47506i;
    }

    public boolean n() {
        return this.f47499b;
    }

    public void p() {
        Iterator it = this.f47503f.iterator();
        while (it.hasNext()) {
            ((d3.a) it.next()).hideLogo();
        }
    }

    public void q() {
        Iterator it = this.f47504g.iterator();
        while (it.hasNext()) {
            ((d3.b) it.next()).getLocationPermission();
        }
    }

    public void r(int i7) {
        Iterator it = this.f47504g.iterator();
        while (it.hasNext()) {
            ((d3.b) it.next()).changeFollowMyLocation(i7);
        }
    }

    public void s() {
        for (c cVar : this.f47498a) {
            if (cVar != null) {
                cVar.onNaviStart();
            }
        }
    }

    public void t(NavInfo navInfo) {
        c3.a aVar = new c3.a();
        aVar.b(navInfo);
        int iIntValue = 0;
        aVar.f1831f = (navInfo.getTimeToFinalDestinationSeconds() == null || navInfo.getTimeToFinalDestinationSeconds().intValue() <= 0) ? 0 : navInfo.getTimeToFinalDestinationSeconds().intValue();
        aVar.f1828c = (navInfo.getDistanceToCurrentStepMeters() == null || navInfo.getDistanceToCurrentStepMeters().intValue() <= 0) ? 0 : navInfo.getDistanceToCurrentStepMeters().intValue();
        if (navInfo.getDistanceToFinalDestinationMeters() != null && navInfo.getDistanceToFinalDestinationMeters().intValue() > 0) {
            iIntValue = navInfo.getDistanceToFinalDestinationMeters().intValue();
        }
        aVar.f1830e = iIntValue;
        if (navInfo.getCurrentStep() != null) {
            aVar.f1829d = navInfo.getCurrentStep().getFullRoadName();
            aVar.f1827b = navInfo.getCurrentStep().getManeuver();
            if (navInfo.getCurrentStep().getManeuverBitmap() != null) {
                aVar.f1832g = navInfo.getCurrentStep().getManeuverBitmap();
            }
        }
        Iterator it = this.f47498a.iterator();
        while (it.hasNext()) {
            ((c) it.next()).onReceiveNavInfo(aVar);
        }
    }

    public void u() {
        Navigator navigator = this.f47505h;
        if (navigator != null) {
            navigator.removeArrivalListener(this.f47510m);
        }
    }

    public void v(d3.a aVar) {
        this.f47503f.remove(aVar);
    }

    public void w(d3.b bVar) {
        this.f47504g.remove(bVar);
    }

    public void x(c cVar) {
        this.f47498a.remove(cVar);
    }

    public void y(d dVar) {
        this.f47500c.remove(dVar);
    }

    public void z(e eVar) {
        this.f47502e.remove(eVar);
    }
}
