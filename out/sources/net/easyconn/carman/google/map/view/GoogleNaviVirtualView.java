package net.easyconn.carman.google.map.view;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import com.google.android.libraries.mapsplatform.turnbyturn.model.StepInfo;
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
import java.lang.reflect.Field;
import java.util.Map;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.google.map.NavInfoReceivingService;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class GoogleNaviVirtualView extends RelativeLayout implements d3.a, d3.c {
    private static final String TAG = "GoogleNaviVirtualView";
    private Context context;
    private ConstraintLayout ct_way;
    private FusedLocationProviderClient fusedLocationProviderClient;
    private NavigationView googleMap;
    private ConstraintLayout google_map_navi_virtual_view;
    private ImageView img_way;
    private ImageView iv_direction;
    private ImageView iv_next_cross_icon;
    private final NavigationView.OnNightModeChangedListener listener;
    private ConstraintLayout ll_navi_info;
    private g3.f mGoogleMapPresenter;
    private GoogleMap map;
    private TextView tv_arrival_time;
    private TextView tv_distance;
    private TextView tv_next_cross_distance;
    private TextView tv_next_road_name;
    private TextView tv_remaining_distance;
    private TextView tv_remaining_time;
    private TextView tv_time;

    public class a implements OnMapReadyCallback {

        /* JADX INFO: renamed from: net.easyconn.carman.google.map.view.GoogleNaviVirtualView$a$a, reason: collision with other inner class name */
        public class RunnableC0286a implements Runnable {
            public RunnableC0286a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b3.a.r().e();
                f3.b.f47492o = true;
            }
        }

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(GoogleMap googleMap) {
            L.d(GoogleNaviVirtualView.TAG, "onMapLoaded: ");
            h3.b.j(new RunnableC0286a(), 150L);
            GoogleNaviVirtualView.this.hideLogo();
            googleMap.followMyLocation(0);
            GoogleNaviVirtualView.this.changeTopDown(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(GoogleMap googleMap) {
            googleMap.setPadding(GoogleNaviVirtualView.this.ll_navi_info.getWidth(), 0, 0, GoogleNaviVirtualView.this.ll_navi_info.getHeight() / 3);
        }

        @Override // com.google.android.gms.maps.OnMapReadyCallback
        public void onMapReady(final GoogleMap googleMap) {
            L.d(GoogleNaviVirtualView.TAG, "onMapReady: " + googleMap);
            GoogleNaviVirtualView.this.mGoogleMapPresenter.d(googleMap);
            GoogleNaviVirtualView.this.map = googleMap;
            googleMap.setBuildingsEnabled(true);
            googleMap.getUiSettings().setCompassEnabled(false);
            googleMap.getUiSettings().setMapToolbarEnabled(false);
            googleMap.setOnMapLoadedCallback(new GoogleMap.OnMapLoadedCallback() { // from class: net.easyconn.carman.google.map.view.e
                @Override // com.google.android.gms.maps.GoogleMap.OnMapLoadedCallback
                public final void onMapLoaded() {
                    this.f55474a.c(googleMap);
                }
            });
            if (h3.d.c() != null) {
                googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(h3.d.c(), 16.0f));
            }
            L.d(GoogleNaviVirtualView.TAG, "onMapReady: ");
            GoogleNaviVirtualView.this.ll_navi_info.post(new Runnable() { // from class: net.easyconn.carman.google.map.view.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55476b.d(googleMap);
                }
            });
        }
    }

    public class b implements NavigationApi.NavigatorListener {
        public b() {
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onError(int i7) {
            L.d(GoogleNaviVirtualView.TAG, "onError: " + i7);
        }

        @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
        public void onNavigatorReady(Navigator navigator) throws Throwable {
            L.d(GoogleNaviVirtualView.TAG, "onNavigatorReady: ");
            NavigationUpdatesOptions navigationUpdatesOptionsBuild = NavigationUpdatesOptions.builder().setNumNextStepsToPreview(1).setGeneratedStepImagesType(1).setDisplayMetrics(GoogleNaviVirtualView.this.getResources().getDisplayMetrics()).build();
            GoogleNaviVirtualView.this.googleMap.setEtaCardEnabled(false);
            GoogleNaviVirtualView.this.googleMap.setRecenterButtonEnabled(false);
            GoogleNaviVirtualView.this.googleMap.setHeaderEnabled(false);
            GoogleNaviVirtualView.this.googleMap.setNavigationUiEnabled(false);
            GoogleNaviVirtualView.this.googleMap.setForceNightMode(1);
            GoogleNaviVirtualView.this.googleMap.addOnNightModeChangedListener(GoogleNaviVirtualView.this.listener);
            f3.b.j().B(navigator);
            f3.b.j().s();
            if (navigator.isGuidanceRunning()) {
                return;
            }
            boolean zRegisterServiceForNavUpdates = navigator.registerServiceForNavUpdates(GoogleNaviVirtualView.this.getPackageName(), NavInfoReceivingService.class.getName(), navigationUpdatesOptionsBuild);
            L.d(GoogleNaviVirtualView.TAG, "isNavInfoReceivingServiceRegistered = " + zRegisterServiceForNavUpdates + "   " + GoogleNaviVirtualView.this.getPackageName());
        }
    }

    public class c implements NavigationView.OnNightModeChangedListener {
        public c() {
        }

        @Override // com.google.android.libraries.navigation.NavigationView.OnNightModeChangedListener
        public void onNightModeChanged(NightModeChangedEvent nightModeChangedEvent) {
            GoogleNaviVirtualView.this.googleMap.setForceNightMode(1);
        }
    }

    public GoogleNaviVirtualView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeTopDown(int i7) {
        ImageView imageView;
        Context context;
        int i8;
        if (i7 == 0) {
            imageView = this.iv_direction;
            context = getContext();
            i8 = R.drawable.theme_ivi_googlemap_ic_northup;
        } else {
            if (1 != i7) {
                return;
            }
            imageView = this.iv_direction;
            context = getContext();
            i8 = R.drawable.theme_ivi_googlemap_ic_compass;
        }
        imageView.setImageDrawable(context.getDrawable(i8));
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
        NavigationApi.getNavigator(application, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideLogo$1() {
        getAllViews(this.googleMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onReceiveNavInfo$3(NavInfo navInfo) {
        Application applicationA;
        int i7;
        if (navInfo.getNavState() != 1 || navInfo.getCurrentStep() == null || navInfo.getRemainingSteps() == null) {
            if (navInfo.getNavState() == 2) {
                this.tv_next_road_name.setText(R.string.navi_routing);
                this.tv_next_cross_distance.setText(R.string.navi_routing);
                return;
            }
            return;
        }
        if (this.tv_remaining_distance != null) {
            Integer distanceToFinalDestinationMeters = navInfo.getDistanceToFinalDestinationMeters();
            Integer timeToFinalDestinationSeconds = navInfo.getTimeToFinalDestinationSeconds();
            if (distanceToFinalDestinationMeters != null && timeToFinalDestinationSeconds != null && distanceToFinalDestinationMeters.intValue() > 0 && timeToFinalDestinationSeconds.intValue() > 0) {
                String strB = h3.e.b(distanceToFinalDestinationMeters.intValue());
                if (!TextUtils.isEmpty(strB)) {
                    String[] strArrSplit = strB.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    this.tv_remaining_distance.setText(strArrSplit[0]);
                    this.tv_distance.setText(strArrSplit[1]);
                }
                this.tv_arrival_time.setText(h3.e.a(timeToFinalDestinationSeconds.intValue()));
                this.tv_remaining_time.setText(h3.e.d(timeToFinalDestinationSeconds.intValue()));
                TextView textView = this.tv_time;
                if (h3.e.h(timeToFinalDestinationSeconds.intValue())) {
                    applicationA = x.a();
                    i7 = R.string.material_timepicker_hour;
                } else {
                    applicationA = x.a();
                    i7 = R.string.material_timepicker_minute;
                }
                textView.setText(applicationA.getString(i7));
            }
        }
        Integer distanceToCurrentStepMeters = navInfo.getDistanceToCurrentStepMeters();
        if (distanceToCurrentStepMeters == null || distanceToCurrentStepMeters.intValue() <= 0) {
            this.tv_next_cross_distance.setVisibility(8);
        } else {
            this.tv_next_cross_distance.setVisibility(0);
            this.tv_next_cross_distance.setText(h3.e.b(navInfo.getDistanceToCurrentStepMeters().intValue()));
        }
        if (navInfo.getCurrentStep() != null) {
            this.tv_next_road_name.setText(navInfo.getCurrentStep().getFullRoadName());
            this.iv_next_cross_icon.setImageBitmap(navInfo.getCurrentStep().getManeuverBitmap());
        }
        if (navInfo.getRemainingSteps() == null || navInfo.getRemainingSteps().length <= 0) {
            this.ll_navi_info.setBackground(getContext().getDrawable(R.drawable.bg_navi_top_light));
            this.ct_way.setVisibility(8);
            return;
        }
        for (StepInfo stepInfo : navInfo.getRemainingSteps()) {
            stepInfo.getManeuver();
            L.d(TAG, "onReceiveNavInfo: remainingSteps length = " + stepInfo.getManeuverBitmap());
            if (stepInfo.getManeuver() == 0 || stepInfo.getManeuverBitmap() == null) {
                this.ll_navi_info.setBackground(getContext().getDrawable(R.drawable.bg_navi_top_light));
                this.ct_way.setVisibility(8);
            } else {
                this.img_way.setImageBitmap(stepInfo.getManeuverBitmap());
                this.ct_way.setVisibility(0);
                this.ll_navi_info.setBackground(getContext().getDrawable(R.drawable.bg_navi_un_left_light));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSafeArea$0(int i7, int i8, int i9, int i10) {
        this.google_map_navi_virtual_view.setPadding(i7, i8, i9, i10);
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
            navigationView.post(new Runnable() { // from class: i3.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47926b.lambda$hideLogo$1();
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
        f3.b.j().x(this);
        L.d(str, "is Start navigation: " + f3.b.j().n());
        if (f3.b.j().l() != null && !f3.b.j().n()) {
            f3.b.j().l().clearDestinations();
        }
        g3.f fVar = this.mGoogleMapPresenter;
        if (fVar != null) {
            fVar.c();
            this.mGoogleMapPresenter = null;
        }
        this.googleMap.removeOnNightModeChangedListener(this.listener);
        this.googleMap.onTrimMemory(20);
        onGoogleDestory();
        this.map.clear();
        this.map.setOnMapLoadedCallback(null);
        this.map = null;
        this.googleMap = null;
        this.context = null;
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

    @Override // d3.c
    public void onReceiveNavInfo(c3.a aVar) {
        final NavInfo navInfoA = aVar.a();
        if (navInfoA == null) {
            L.e(TAG, "onReceiveNavInfo: navInfo is null");
        } else {
            h3.b.i(new Runnable() { // from class: i3.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47928b.lambda$onReceiveNavInfo$3(navInfoA);
                }
            });
        }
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

    public void setSafeArea(final int i7, final int i8, final int i9, final int i10) {
        L.d(TAG, "setSafeArea: left=" + i7 + ", top=" + i8 + ", right=" + i9 + ", bottom=" + i10);
        ConstraintLayout constraintLayout = this.google_map_navi_virtual_view;
        if (constraintLayout != null) {
            constraintLayout.post(new Runnable() { // from class: i3.e0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47921b.lambda$setSafeArea$0(i7, i8, i9, i10);
                }
            });
        }
    }

    @Override // d3.a
    public void showRouteView() {
        NavigationView navigationView = this.googleMap;
        if (navigationView != null) {
            navigationView.post(new Runnable() { // from class: i3.d0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f47919b.lambda$showRouteView$2();
                }
            });
        }
    }

    public GoogleNaviVirtualView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GoogleNaviVirtualView(Context context, AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0);
    }

    public GoogleNaviVirtualView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.listener = new c();
        f3.b.j().c(this);
        View.inflate(context, R.layout.google_map_navi_virtual_view, this);
        f3.b.f47492o = false;
        this.context = context;
        NavigationView navigationView = (NavigationView) findViewById(R.id.map_view);
        this.googleMap = navigationView;
        navigationView.post(new Runnable() { // from class: i3.h0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f47930b.setGoogleMapSetting();
            }
        });
        this.iv_direction = (ImageView) findViewById(R.id.iv_direction);
        this.ct_way = (ConstraintLayout) findViewById(R.id.ct_way);
        this.ll_navi_info = (ConstraintLayout) findViewById(R.id.ll_navi_info);
        this.google_map_navi_virtual_view = (ConstraintLayout) findViewById(R.id.google_map_navi_virtual_view);
        this.tv_next_cross_distance = (TextView) findViewById(R.id.tv_next_cross_distance);
        this.iv_next_cross_icon = (ImageView) findViewById(R.id.iv_next_cross_icon);
        this.tv_next_road_name = (TextView) findViewById(R.id.tv_next_road_name);
        this.img_way = (ImageView) findViewById(R.id.im_way);
        this.tv_arrival_time = (TextView) findViewById(R.id.tv_arrival_time);
        this.tv_remaining_time = (TextView) findViewById(R.id.tv_remaining_time);
        this.tv_remaining_distance = (TextView) findViewById(R.id.tv_remaining_distance);
        this.tv_time = (TextView) findViewById(R.id.tv_time);
        this.tv_distance = (TextView) findViewById(R.id.tv_distance);
        this.mGoogleMapPresenter = new g3.f(context, this.google_map_navi_virtual_view);
        getMapAsync(new a());
    }
}
