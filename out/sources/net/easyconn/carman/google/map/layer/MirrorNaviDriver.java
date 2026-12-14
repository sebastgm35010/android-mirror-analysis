package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.libraries.mapsplatform.turnbyturn.model.NavInfo;
import com.google.android.libraries.mapsplatform.turnbyturn.model.StepInfo;
import h3.k;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorNaviDriver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorNaviDriver extends BaseFloatChildView implements d3.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f55341i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f55342j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f55343k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f55344l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f55345m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ImageView f55346n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ImageView f55347o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ImageView f55348p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ImageView f55349q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ImageView f55350r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private View f55351s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ConstraintLayout f55352t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ConstraintLayout f55353u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ConstraintLayout f55354v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ConstraintLayout f55355w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private GoogleMap.OnCameraMoveStartedListener f55356x0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MirrorNaviDriver.this.O((f3.b.f47497t + 1) % 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MirrorNaviDriver.this.O(f3.b.f47497t);
            MirrorNaviDriver.this.f55352t0.setVisibility(8);
        }
    }

    public class c implements GoogleMap.OnCameraMoveStartedListener {
        public c() {
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveStartedListener
        public void onCameraMoveStarted(int i7) {
            L.d("MirrorNaviDriver", "onCameraMoveStarted:" + i7);
            if (i7 != 2) {
                MirrorNaviDriver.this.f55352t0.setVisibility(0);
            }
        }
    }

    public MirrorNaviDriver(Context context) {
        this(context, null);
    }

    private void N() {
        if (this.f55323b.h() != null) {
            this.f55323b.h().setOnCameraMoveStartedListener(this.f55356x0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(int i7) {
        f3.b.f47497t = i7;
        if (this.f55323b.h() == null) {
            return;
        }
        if (i7 == 0) {
            this.f55323b.h().followMyLocation(1);
            this.f55349q0.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_googlemap_ic_northup));
            if (!b3.a.r().k(getContext())) {
                this.f55323b.h().setPadding(0, 0, 0, 0);
            }
        } else {
            if (1 == i7 && (getContext() instanceof Activity)) {
                this.f55323b.h().setPadding(0, this.f55351s0.getHeight(), 0, this.f55351s0.getHeight());
            }
            this.f55323b.h().followMyLocation(0);
            this.f55349q0.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_googlemap_ic_compass));
        }
        f3.b.j().r((f3.b.f47497t + 1) % 2);
        this.f55352t0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(View view) {
        b3.a.r().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        GoogleMap googleMapH = this.f55323b.h();
        if (googleMapH != null) {
            if (b3.a.r().k(getContext())) {
                googleMapH.setPadding(k.c(getContext(), PsExtractor.VIDEO_STREAM_MASK), 0, 0, this.f55351s0.getHeight());
            } else if (getContext() instanceof Activity) {
                googleMapH.setPadding(0, this.f55351s0.getHeight(), 0, this.f55351s0.getHeight());
            }
        }
        f3.b.j().p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(View view) {
        this.f55323b.e(new MirrorSetDriver(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(View view) {
        b3.a.r().n(false, getContext());
        this.f55323b.i().clearDestinations();
        this.f55323b.i().stopGuidance();
        this.f55323b.i().cleanup();
        this.f55323b.i().unregisterServiceForNavUpdates();
        this.f55323b.i().clearLicensePlateRestrictionInfo();
        f3.b.j().u();
        b3.a.r().stopNavigation();
        b3.a.r().f(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() {
        N();
        O(f3.b.f47497t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(NavInfo navInfo) {
        if (navInfo.getNavState() != 1 || navInfo.getCurrentStep() == null || navInfo.getRemainingSteps() == null) {
            if (navInfo.getNavState() == 2) {
                this.f55342j0.setText(R.string.navi_routing);
                this.f55341i0.setText(R.string.navi_routing);
                return;
            }
            return;
        }
        if (this.f55343k0 != null) {
            Integer distanceToFinalDestinationMeters = navInfo.getDistanceToFinalDestinationMeters();
            Integer timeToFinalDestinationSeconds = navInfo.getTimeToFinalDestinationSeconds();
            if (distanceToFinalDestinationMeters != null && timeToFinalDestinationSeconds != null && distanceToFinalDestinationMeters.intValue() > 0 && timeToFinalDestinationSeconds.intValue() > 0) {
                this.f55343k0.setText(h3.e.b(distanceToFinalDestinationMeters.intValue()));
                this.f55345m0.setText(h3.e.a(timeToFinalDestinationSeconds.intValue()));
                this.f55344l0.setText(h3.e.c(timeToFinalDestinationSeconds.intValue()));
            }
        }
        Integer distanceToCurrentStepMeters = navInfo.getDistanceToCurrentStepMeters();
        if (distanceToCurrentStepMeters == null || distanceToCurrentStepMeters.intValue() <= 0) {
            this.f55341i0.setVisibility(8);
        } else {
            this.f55341i0.setVisibility(0);
            this.f55341i0.setText(h3.e.b(navInfo.getDistanceToCurrentStepMeters().intValue()));
        }
        if (navInfo.getCurrentStep() != null) {
            this.f55342j0.setText(navInfo.getCurrentStep().getFullRoadName());
            this.f55346n0.setImageBitmap(navInfo.getCurrentStep().getManeuverBitmap());
        }
        if (navInfo.getRemainingSteps() == null || navInfo.getRemainingSteps().length <= 0) {
            this.f55353u0.setBackground(getContext().getDrawable(R.drawable.bg_navi_top_light));
            this.f55354v0.setVisibility(8);
            return;
        }
        for (StepInfo stepInfo : navInfo.getRemainingSteps()) {
            stepInfo.getManeuver();
            L.d("MirrorNaviDriver", "onReceiveNavInfo: remainingSteps length = " + stepInfo.getManeuverBitmap());
            if (stepInfo.getManeuver() == 0 || stepInfo.getManeuverBitmap() == null) {
                this.f55353u0.setBackground(getContext().getDrawable(R.drawable.bg_navi_top_light));
                this.f55354v0.setVisibility(8);
            } else {
                this.f55347o0.setImageBitmap(stepInfo.getManeuverBitmap());
                this.f55354v0.setVisibility(0);
                this.f55353u0.setBackground(getContext().getDrawable(R.drawable.bg_navi_un_left_light));
            }
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorNaviDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.google_navi_view;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.google_navi_land_view : R.layout.google_navi_view;
    }

    @Override // d3.c
    public void onArrival() {
        b3.a.r().n(false, getContext());
        b3.a.r().stopNavigation();
    }

    @Override // d3.c
    public void onNaviStart() {
        L.d("MirrorNaviDriver", "onNaviStart: ");
    }

    @Override // d3.c
    public void onReceiveNavInfo(c3.a aVar) {
        g3.e eVar = this.f55323b;
        if (eVar != null && !(eVar.j() instanceof MirrorNaviDriver)) {
            L.d("MirrorNaviDriver", "getTopView is not MirrorNaviDriver");
            return;
        }
        final NavInfo navInfoA = aVar.a();
        if (navInfoA == null) {
            L.e("MirrorNaviDriver", "onReceiveNavInfo: navInfo is null");
        } else {
            h3.b.i(new Runnable() { // from class: e3.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47358b.W(navInfoA);
                }
            });
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        ImageView imageView = (ImageView) findViewById(R.id.iv_home);
        this.f55350r0 = imageView;
        if (imageView != null) {
            if (f3.b.f47493p) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            this.f55350r0.setOnClickListener(new View.OnClickListener() { // from class: e3.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MirrorNaviDriver.P(view);
                }
            });
        }
        this.f55355w0 = (ConstraintLayout) findViewById(R.id.ct_root);
        this.f55348p0 = (ImageView) findViewById(R.id.tv_end_navigation);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.ll_navi_info);
        this.f55353u0 = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: e3.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorNaviDriver.Q(view);
            }
        });
        this.f55343k0 = (TextView) findViewById(R.id.tv_distance);
        this.f55345m0 = (TextView) findViewById(R.id.tv_distance_time);
        this.f55342j0 = (TextView) findViewById(R.id.tv_next_road_name);
        this.f55344l0 = (TextView) findViewById(R.id.tv_time);
        this.f55341i0 = (TextView) findViewById(R.id.tv_next_cross_distance);
        this.f55346n0 = (ImageView) findViewById(R.id.iv_next_cross_icon);
        this.f55347o0 = (ImageView) findViewById(R.id.im_way);
        this.f55354v0 = (ConstraintLayout) findViewById(R.id.ct_way);
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_direction);
        this.f55349q0 = imageView2;
        imageView2.setOnClickListener(new a());
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(R.id.layout_location);
        this.f55352t0 = constraintLayout2;
        constraintLayout2.setOnClickListener(new b());
        View viewFindViewById = findViewById(R.id.view_distance_time);
        this.f55351s0 = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: e3.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorNaviDriver.R(view);
            }
        });
        this.f55351s0.post(new Runnable() { // from class: e3.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f47355b.S();
            }
        });
        findViewById(R.id.iv_set).setVisibility(h3.i.f47803a.j() ? 0 : 8);
        findViewById(R.id.iv_set).setOnClickListener(new View.OnClickListener() { // from class: e3.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47357b.T(view);
            }
        });
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.applyStatusBarMargin(this, 0);
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
        this.f55348p0.setOnClickListener(new View.OnClickListener() { // from class: e3.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47363b.U(view);
            }
        });
        f3.b.j().e(this);
        if (this.f55323b.i() != null && !this.f55323b.i().isGuidanceRunning()) {
            this.f55323b.i().startGuidance();
            b3.a.r().n(true, getContext());
        }
        N();
        O(f3.b.f47497t);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public boolean t() {
        BaseFloatChildView baseFloatChildViewJ = this.f55323b.j();
        if (baseFloatChildViewJ == null || !(baseFloatChildViewJ instanceof MirrorNaviDriver)) {
            return false;
        }
        this.f55323b.q();
        b3.a.r().c(b3.a.f1712c);
        b3.a.r().d();
        return false;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void v() {
        super.v();
        h3.b.i(new Runnable() { // from class: e3.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f47361b.V();
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void x() {
        super.x();
        if (this.f55323b.i() == null || this.f55323b.i().isGuidanceRunning()) {
            return;
        }
        this.f55323b.i().startGuidance();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void z() {
        super.z();
        f3.b.j().x(this);
        if (this.f55323b.h() != null) {
            this.f55323b.h().setOnCameraMoveStartedListener(null);
            this.f55356x0 = null;
        }
    }

    public MirrorNaviDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorNaviDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55356x0 = new c();
    }
}
