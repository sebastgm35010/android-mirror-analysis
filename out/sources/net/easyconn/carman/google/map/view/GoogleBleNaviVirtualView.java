package net.easyconn.carman.google.map.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.NavigationUpdatesOptions;
import com.google.android.libraries.navigation.NavigationView;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.NightModeChangedEvent;
import com.google.android.libraries.navigation.internal.aad.t;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.aaf.af;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aaf.bo;
import com.google.android.libraries.navigation.internal.aaf.cl;
import com.google.android.libraries.navigation.internal.aaf.cx;
import com.google.android.libraries.navigation.internal.aaf.du;
import com.google.android.libraries.navigation.internal.aaf.eo;
import com.google.android.libraries.navigation.internal.aaf.fc;
import com.google.android.libraries.navigation.internal.aaf.fh;
import com.google.android.libraries.navigation.internal.aaf.fp;
import com.google.android.libraries.navigation.internal.aaf.m;
import com.google.android.libraries.navigation.internal.bp.au;
import com.google.android.libraries.navigation.internal.bp.n;
import com.google.android.libraries.navigation.internal.cs.ay;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.mz.i;
import com.google.android.libraries.navigation.internal.nu.at;
import com.google.android.libraries.navigation.internal.tf.h;
import com.google.android.libraries.navigation.internal.tf.j;
import com.google.android.libraries.navigation.internal.ve.g;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.wf.dl;
import com.google.android.libraries.navigation.internal.wf.dq;
import com.google.android.libraries.navigation.internal.wf.eh;
import com.google.android.libraries.navigation.internal.wf.ei;
import com.google.android.libraries.navigation.internal.wf.gn;
import com.google.android.libraries.navigation.internal.wf.v;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.p;
import com.umeng.analytics.pro.bc;
import h3.k;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import net.easyconn.carman.google.map.NavInfoReceivingService;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleBleNaviVirtualView extends RelativeLayout implements d3.a, d3.c, d3.b {
    private static final String TAG = "GoogleBleNaviVirtualView";
    private static final Handler mHandle = new Handler(Looper.getMainLooper());
    private Context context;
    private NavigationView googleMap;
    private ImageView iv_direction;
    private ImageView iv_logo;
    private final NavigationView.OnNightModeChangedListener listener;
    private ConstraintLayout ll_navi_info;
    private g3.f mGoogleMapPresenter;
    private GoogleMap map;
    private final Runnable runnable2;
    private TextView text_confirm;
    private int typeMode;
    private ConstraintLayout view_distance_time;

    public class a implements OnMapReadyCallback {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(GoogleMap googleMap) {
            b3.a.r().e();
            f3.b.f47492o = true;
            googleMap.setPadding(0, 0, 0, 30);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(final GoogleMap googleMap) {
            L.d(GoogleBleNaviVirtualView.TAG, "onMapLoaded: ");
            GoogleBleNaviVirtualView.this.hideLogo();
            h3.b.j(new Runnable() { // from class: net.easyconn.carman.google.map.view.b
                @Override // java.lang.Runnable
                public final void run() {
                    GoogleBleNaviVirtualView.a.c(googleMap);
                }
            }, 150L);
            googleMap.followMyLocation(f3.b.f47497t == 0 ? 1 : 2);
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(final GoogleMap googleMap) {
            L.d(GoogleBleNaviVirtualView.TAG, "onMapReady: " + googleMap);
            GoogleBleNaviVirtualView.this.mGoogleMapPresenter.d(googleMap);
            GoogleBleNaviVirtualView.this.map = googleMap;
            googleMap.setBuildingsEnabled(true);
            googleMap.getUiSettings().setCompassEnabled(false);
            googleMap.getUiSettings().setMapToolbarEnabled(false);
            googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: net.easyconn.carman.google.map.view.a
                @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
                public final void onMapLoaded() {
                    this.f55470a.d(googleMap);
                }
            });
            if (h3.d.c() != null) {
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 16.0f));
            }
            L.d(GoogleBleNaviVirtualView.TAG, "onMapReady: ");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            GoogleBleNaviVirtualView.this.text_confirm.setText(new SimpleDateFormat("hh:mm:ss:SSS").format(new Date()));
            GoogleBleNaviVirtualView.mHandle.post(this);
        }
    }

    public class c implements NavigationApi.NavigatorListener {
        public c() {
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onError(int i7) {
            L.d(GoogleBleNaviVirtualView.TAG, "onError: " + i7);
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onNavigatorReady(Navigator navigator) throws Throwable {
            L.d(GoogleBleNaviVirtualView.TAG, "onNavigatorReady: ");
            NavigationUpdatesOptions navigationUpdatesOptionsBuild = NavigationUpdatesOptions.builder().setNumNextStepsToPreview(1).setGeneratedStepImagesType(1).setDisplayMetrics(GoogleBleNaviVirtualView.this.getResources().getDisplayMetrics()).build();
            GoogleBleNaviVirtualView.this.googleMap.setEtaCardEnabled(false);
            GoogleBleNaviVirtualView.this.googleMap.setRecenterButtonEnabled(false);
            GoogleBleNaviVirtualView.this.googleMap.setHeaderEnabled(false);
            GoogleBleNaviVirtualView.this.googleMap.setNavigationUiEnabled(false);
            GoogleBleNaviVirtualView.this.googleMap.setForceNightMode(1);
            GoogleBleNaviVirtualView.this.googleMap.addOnNightModeChangedListener(GoogleBleNaviVirtualView.this.listener);
            f3.b.j().B(navigator);
            f3.b.j().s();
            if (navigator.isGuidanceRunning()) {
                return;
            }
            boolean zRegisterServiceForNavUpdates = navigator.registerServiceForNavUpdates(GoogleBleNaviVirtualView.this.getPackageName(), NavInfoReceivingService.class.getName(), navigationUpdatesOptionsBuild);
            L.d(GoogleBleNaviVirtualView.TAG, "isNavInfoReceivingServiceRegistered = " + zRegisterServiceForNavUpdates + "   " + GoogleBleNaviVirtualView.this.getPackageName());
        }
    }

    public class d implements NavigationView.OnNightModeChangedListener {
        public d() {
        }

        @Override // com.google.android.libraries.navigation.NavigationView.OnNightModeChangedListener
        public void onNightModeChanged(NightModeChangedEvent nightModeChangedEvent) {
            GoogleBleNaviVirtualView.this.googleMap.setForceNightMode(1);
        }
    }

    public GoogleBleNaviVirtualView(Context context) {
        this(context, null);
    }

    private void getAllViews(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if (childAt instanceof ViewGroup) {
                getAllViews((ViewGroup) childAt);
            } else if ((childAt instanceof ImageView) || (childAt instanceof Button)) {
                childAt.setVisibility(8);
            }
        }
    }

    private void getNaviApi(Application application) {
        NavigationApi.getNavigator(application, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideLogo$1() {
        getAllViews(this.googleMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        L.d(TAG, "map:" + this.map);
        if (!(getContext() instanceof Activity)) {
            k.b(this.googleMap, Float.valueOf(1.6f));
        }
        getAllViews(this.googleMap);
        if (this.map == null) {
            return;
        }
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.map.followMyLocation(f3.b.f47497t == 0 ? 1 : 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showRouteView$2() throws Throwable {
        this.googleMap.showRouteOverview();
    }

    private void onGoogleDestory() {
        try {
            z.f6127a.a();
            Field declaredField = this.googleMap.getClass().getDeclaredField("P");
            declaredField.setAccessible(true);
            String strA = ((com.google.android.libraries.navigation.internal.tf.b) declaredField.get(this.googleMap)).a(com.google.android.libraries.navigation.internal.tf.a.ON_DESTROY);
            t.b(strA == null, strA);
            Field declaredField2 = this.googleMap.getClass().getDeclaredField("y");
            declaredField2.setAccessible(true);
            ((com.google.android.libraries.navigation.internal.we.a) declaredField2.get(this.googleMap)).a(p.J);
            Field declaredField3 = this.googleMap.getClass().getDeclaredField("N");
            declaredField3.setAccessible(true);
            ei.a().e((eh) declaredField3.get(this.googleMap));
            Field declaredField4 = this.googleMap.getClass().getDeclaredField("G");
            declaredField4.setAccessible(true);
            ((Map) declaredField4.get(this.googleMap)).clear();
            this.googleMap.removeAllViews();
            NavigationView navigationView = this.googleMap;
            if (navigationView.f5621j != null) {
                Field declaredField5 = navigationView.getClass().getDeclaredField("F");
                declaredField5.setAccessible(true);
                gn gnVar = (gn) declaredField5.get(this.googleMap);
                gnVar.f38604a.removeArrivalListener(gnVar);
                gnVar.f38604a.removeNavigationSessionListener(gnVar);
                gnVar.f38604a.removeReroutingListener(gnVar);
                gnVar.f38604a.removeRemainingTimeOrDistanceChangedListener(gnVar);
                gnVar.f38604a.h(gnVar);
                gnVar.f38604a.removeTrafficUpdatedListener(gnVar);
                gnVar.f38605b.h(null);
                Field declaredField6 = this.googleMap.getClass().getDeclaredField("n");
                declaredField6.setAccessible(true);
                ((h) declaredField6.get(this.googleMap)).e();
                Field declaredField7 = this.googleMap.getClass().getDeclaredField("o");
                declaredField7.setAccessible(true);
                ((dq) declaredField7.get(this.googleMap)).f();
                v vVar = this.googleMap.f5613b;
                if (com.google.android.libraries.navigation.internal.aeq.d.c()) {
                    ViewParent parent = vVar.f38640c.getParent();
                    NavigationView navigationView2 = vVar.f38638a;
                    if (parent == navigationView2) {
                        navigationView2.removeView(vVar.f38640c);
                    }
                    ViewParent parent2 = vVar.f38639b.getParent();
                    NavigationView navigationView3 = vVar.f38638a;
                    if (parent2 == navigationView3) {
                        navigationView3.removeView(vVar.f38639b);
                    }
                    bp bpVar = this.googleMap.f5612a;
                    bpVar.f38338o.e();
                    cq cqVar = bpVar.f38340q;
                    if (cqVar != null) {
                        cqVar.e();
                    }
                    cq cqVar2 = bpVar.f38339p;
                    if (cqVar2 != null) {
                        cqVar2.e();
                    }
                    Field declaredField8 = this.googleMap.getClass().getDeclaredField(bc.aO);
                    declaredField8.setAccessible(true);
                    ((ay) ((com.google.android.libraries.navigation.internal.aei.a) declaredField8.get(this.googleMap)).a()).d();
                    this.googleMap.f5614c.u().h(0.0f);
                    Field declaredField9 = this.googleMap.getClass().getDeclaredField("m");
                    declaredField9.setAccessible(true);
                    g gVar = (g) declaredField9.get(this.googleMap);
                    gVar.f37962a.d(gVar.f37966e);
                    Field declaredField10 = this.googleMap.getClass().getDeclaredField(ExifInterface.LONGITUDE_EAST);
                    declaredField10.setAccessible(true);
                    com.google.android.libraries.navigation.internal.rk.p pVar = (com.google.android.libraries.navigation.internal.rk.p) declaredField10.get(this.googleMap);
                    pVar.f34109f.h(pVar.f34112i);
                    pVar.f34108e.d(pVar.f34111h);
                    com.google.android.libraries.navigation.internal.el.c cVarAl = this.googleMap.f5614c.al();
                    i.b();
                    ar.b(cVarAl.f23994k > 0, "Please call onCreate to initialize this class!");
                    int i7 = cVarAl.f23994k - 1;
                    cVarAl.f23994k = i7;
                    if (i7 <= 0) {
                        cVarAl.f23985b.e(com.google.android.libraries.navigation.internal.el.c.f23983a, com.google.android.libraries.navigation.internal.em.a.class).h(cVarAl.f23995l);
                        cVarAl.f23986c.e(cVarAl.f23996m);
                    }
                    Field declaredField11 = this.googleMap.getClass().getDeclaredField("r");
                    declaredField11.setAccessible(true);
                    j jVar = (j) declaredField11.get(this.googleMap);
                    com.google.android.libraries.navigation.internal.el.c cVar = jVar.f36509a;
                    ar.q(cVar);
                    cVar.a().h(jVar.f36512d);
                    Field declaredField12 = this.googleMap.getClass().getDeclaredField(bc.aH);
                    declaredField12.setAccessible(true);
                    com.google.android.libraries.navigation.internal.ve.d dVar = (com.google.android.libraries.navigation.internal.ve.d) declaredField12.get(this.googleMap);
                    dVar.f37952a.setNorthDrawableId(-1);
                    dVar.f37952a.setNeedleDrawableId(-1);
                    dVar.f37952a.setBackgroundDrawableId(-1);
                    Field declaredField13 = this.googleMap.getClass().getDeclaredField("p");
                    declaredField13.setAccessible(true);
                    com.google.android.libraries.navigation.internal.bc.e eVar = (com.google.android.libraries.navigation.internal.bc.e) declaredField13.get(this.googleMap);
                    eVar.a();
                    ap.UI_THREAD.f();
                    ((n) eVar).f20692e.h();
                    ((n) eVar).f20689b.b().V().m((at) eVar);
                    synchronized (((n) eVar).f20696i) {
                        try {
                            au auVar = ((n) eVar).f20697j;
                            if (auVar != null) {
                                auVar.a();
                                ((n) eVar).f20697j = null;
                            }
                        } catch (Throwable th) {
                            L.e(TAG, "Error in onDestroy: " + th);
                        }
                    }
                    ((n) eVar).f20689b.f29385v.f((com.google.android.libraries.navigation.internal.oy.a) eVar);
                    ((n) eVar).f20693f.a().h(((n) eVar).f20702o);
                }
                Field declaredField14 = this.googleMap.getClass().getDeclaredField("Q");
                declaredField14.setAccessible(true);
                com.google.android.libraries.navigation.internal.oq.n nVar = (com.google.android.libraries.navigation.internal.oq.n) declaredField14.get(this.googleMap);
                if (this.googleMap.f5617f.c() != null) {
                    this.googleMap.f5617f.c().k(nVar);
                }
                Field declaredField15 = this.googleMap.getClass().getDeclaredField("x");
                declaredField15.setAccessible(true);
                ((dl) declaredField15.get(this.googleMap)).f38375a.c();
                Field declaredField16 = this.googleMap.getClass().getDeclaredField("f");
                declaredField16.setAccessible(true);
                com.google.android.libraries.navigation.internal.rk.j jVar2 = (com.google.android.libraries.navigation.internal.rk.j) declaredField16.get(this.googleMap);
                if (jVar2.f34094j != null) {
                    jVar2.f34094j = null;
                    if (jVar2.f34093i) {
                        com.google.android.libraries.navigation.internal.no.i iVar = jVar2.f34086b;
                        ar.q(iVar);
                        iVar.j();
                        com.google.android.libraries.navigation.internal.gb.f fVar = jVar2.f34089e;
                        ar.q(fVar);
                        fVar.h(0.0f);
                    }
                    jVar2.f34086b = null;
                }
                com.google.android.libraries.navigation.internal.vu.a aVar = jVar2.f34095k;
                ar.q(aVar);
                aVar.c();
                jVar2.f34095k = null;
                com.google.android.libraries.navigation.internal.em.b bVar = jVar2.f34096l;
                if (bVar != null) {
                    bVar.a().h(jVar2.f34097m);
                }
                ar.q(jVar2.f34088d);
                jVar2.f34088d.b();
                Field declaredField17 = this.googleMap.getClass().getDeclaredField(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
                declaredField17.setAccessible(true);
                cl clVar = (cl) declaredField17.get(this.googleMap);
                clVar.aU(null);
                clVar.aT(null);
                clVar.f6413c = true;
                clVar.f6414d.b();
                clVar.f6411a.q(null);
                Field declaredField18 = cl.class.getDeclaredField(bc.aN);
                declaredField18.setAccessible(true);
                af afVar = (af) declaredField18.get(clVar);
                afVar.e(null);
                afVar.d(null);
                afVar.c(null);
                afVar.f6237k.clear();
                Field declaredField19 = cl.class.getDeclaredField("y");
                declaredField19.setAccessible(true);
                fp fpVar = (fp) declaredField19.get(clVar);
                fpVar.c(null);
                fpVar.d(null);
                fpVar.f(null);
                fpVar.e(null);
                Field declaredField20 = cl.class.getDeclaredField("w");
                declaredField20.setAccessible(true);
                fc fcVar = (fc) declaredField20.get(clVar);
                fcVar.i(null);
                fcVar.j(null);
                fcVar.k(null);
                fcVar.m(null);
                fcVar.l(null);
                clVar.z(fcVar);
                clVar.f6412b.I(null);
                clVar.f6412b.J(null);
                clVar.f6412b.K(null);
                Field declaredField21 = cl.class.getDeclaredField("J");
                declaredField21.setAccessible(true);
                ((cx) declaredField21.get(clVar)).f6481d = null;
                fh fhVar = clVar.f6414d;
                fhVar.f6694h = null;
                fhVar.f6695i = null;
                fhVar.g(null);
                clVar.f6416f.f6221k.setOnClickListener(null);
                clVar.f6416f.f6218h.a(null);
                clVar.f6416f.f6217g = null;
                clVar.f6411a.n();
                Field declaredField22 = cl.class.getDeclaredField("N");
                declaredField22.setAccessible(true);
                eo eoVar = (eo) declaredField22.get(clVar);
                Field declaredField23 = cl.class.getDeclaredField("L");
                declaredField23.setAccessible(true);
                m mVar = (m) declaredField23.get(clVar);
                if (eoVar != null) {
                    du duVar = eoVar.f6590f;
                    if (duVar != null) {
                        duVar.f(eoVar);
                    }
                    eoVar.a();
                    eoVar.f6587c.clear();
                    mVar.f7005i.c(eoVar.hashCode());
                }
                Field declaredField24 = cl.class.getDeclaredField("P");
                declaredField24.setAccessible(true);
                bo boVar = (bo) declaredField24.get(clVar);
                if (boVar != null) {
                    mVar.f7005i.c(boVar.hashCode());
                }
                this.googleMap.f5618g.m();
                Field declaredField25 = this.googleMap.getClass().getDeclaredField("I");
                declaredField25.setAccessible(true);
                ((Boolean) declaredField25.get(this.googleMap)).getClass();
                Field declaredField26 = this.googleMap.getClass().getDeclaredField(bc.aJ);
                declaredField26.setAccessible(true);
                ((be) declaredField26.get(this.googleMap)).o();
            }
        } catch (Error e7) {
            e = e7;
            com.google.android.libraries.navigation.environment.b.c(e);
            L.d(TAG, " throw th:" + e);
        } catch (IllegalAccessException e8) {
            e = e8;
            com.google.android.libraries.navigation.environment.b.c(e);
            L.d(TAG, " throw th:" + e);
        } catch (NoSuchFieldException e9) {
            e = e9;
            com.google.android.libraries.navigation.environment.b.c(e);
            L.d(TAG, " throw th:" + e);
        } catch (RuntimeException e10) {
            e = e10;
            com.google.android.libraries.navigation.environment.b.c(e);
            L.d(TAG, " throw th:" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGoogleMapSetting() throws Throwable {
        NavigationView navigationView = this.googleMap;
        if (navigationView == null) {
            return;
        }
        navigationView.setEtaCardEnabled(false);
        this.googleMap.setRecenterButtonEnabled(false);
        this.googleMap.setHeaderEnabled(false);
        this.googleMap.setNavigationUiEnabled(false);
        this.googleMap.setForceNightMode(1);
    }

    @Override // d3.b
    public void changeFollowMyLocation(int i7) {
        L.d(TAG, "changeFollowMyLocation:" + i7);
        changeTopDown(i7);
    }

    @SuppressLint({"MissingPermission", "UseCompatLoadingForDrawables"})
    public void changeTopDown(int i7) {
    }

    public void clickFollowMyLocation() {
        if (this.map == null) {
            return;
        }
        if (ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(getContext(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            this.map.followMyLocation(f3.b.f47497t == 0 ? 1 : 2, FollowMyLocationOptions.builder().setZoomLevel(f3.b.f47494q).build());
        }
    }

    @Override // d3.b
    public void getLocationPermission() {
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        this.googleMap.getMapAsync(onMapReadyCallback);
    }

    public String getPackageName() {
        return this.context.getPackageName();
    }

    @Override // d3.a
    public void hideLogo() {
        L.d(TAG, "hideLogo");
        NavigationView navigationView = this.googleMap;
        if (navigationView != null) {
            navigationView.post(new Runnable() { // from class: i3.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47918b.lambda$hideLogo$1();
                }
            });
        }
    }

    public void initializeNavigationApi(Application application) {
        MapsInitializer.initialize(getContext());
        getNaviApi(application);
    }

    @Override // d3.c
    public void onArrival() {
    }

    public boolean onBackPressed() {
        return false;
    }

    public final void onCreate(Bundle bundle) throws Throwable {
        L.d(TAG, "onCreate: ");
        this.googleMap.onCreate(bundle);
        f3.b.j().e(this);
    }

    public final void onDestroy() {
        String str = TAG;
        L.d(str, "onDestroy: ");
        f3.b.j().v(this);
        f3.b.j().w(this);
        L.d(str, "is Start navigation: " + f3.b.j().n());
        if (f3.b.j().l() != null && !f3.b.j().n()) {
            f3.b.j().l().clearDestinations();
        }
        f3.b.j().x(this);
        this.googleMap.removeOnNightModeChangedListener(this.listener);
        g3.f fVar = this.mGoogleMapPresenter;
        if (fVar != null) {
            fVar.c();
            this.mGoogleMapPresenter = null;
        }
        this.map.clear();
        this.map = null;
        this.googleMap.onTrimMemory(20);
        onGoogleDestory();
        this.googleMap = null;
    }

    public final void onLowMemory() {
    }

    @Override // d3.c
    public void onNaviStart() {
    }

    public final void onPause() throws Throwable {
        L.d(TAG, "onPause: ");
        this.googleMap.onPause();
    }

    public final void onResume() throws Throwable {
        L.d(TAG, "onResume: ");
        this.googleMap.onResume();
    }

    public final void onSaveInstanceState(Bundle bundle) throws Throwable {
        this.googleMap.onSaveInstanceState(bundle);
    }

    public final void onStart() throws Throwable {
        L.d(TAG, "onStart: ");
        this.googleMap.onStart();
    }

    public final void onStop() throws Throwable {
        L.d(TAG, "onStop: ");
        this.googleMap.onStop();
    }

    @Override // d3.a
    public void showRouteView() {
        NavigationView navigationView = this.googleMap;
        if (navigationView != null) {
            navigationView.post(new Runnable() { // from class: i3.c
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f47916b.lambda$showRouteView$2();
                }
            });
        }
    }

    public GoogleBleNaviVirtualView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoogleBleNaviVirtualView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GoogleBleNaviVirtualView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.typeMode = 0;
        b bVar = new b();
        this.runnable2 = bVar;
        this.listener = new d();
        f3.b.j().c(this);
        f3.b.f47492o = false;
        View.inflate(context, R.layout.google_map_navi_ble_view, this);
        this.context = context;
        this.googleMap = (NavigationView) findViewById(R.id.map_view);
        TextView textView = (TextView) findViewById(R.id.text_confirm);
        this.text_confirm = textView;
        textView.bringToFront();
        if (b3.a.r().g()) {
            this.text_confirm.setVisibility(0);
            mHandle.post(bVar);
        }
        f3.b.j().d(this);
        this.googleMap.post(new Runnable() { // from class: i3.a
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f47912b.setGoogleMapSetting();
            }
        });
        this.mGoogleMapPresenter = new g3.f(context, null);
        getMapAsync(new a());
        this.googleMap.postDelayed(new Runnable() { // from class: i3.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f47914b.lambda$new$0();
            }
        }, 10L);
    }

    @Override // d3.c
    public void onReceiveNavInfo(c3.a aVar) {
    }
}
