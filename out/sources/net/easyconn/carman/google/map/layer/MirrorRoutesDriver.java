package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.ListenableResultFuture;
import com.google.android.libraries.navigation.Navigator;
import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.TimeAndDistance;
import com.google.android.libraries.navigation.Waypoint;
import h3.k;
import java.util.Objects;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorRoutesDriver;
import net.easyconn.carman.google.map.view.MirrorGoogleLoadingView;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorRoutesDriver extends BaseFloatChildView {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String f55360i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private String f55361j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private double f55362k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private LatLng f55363l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f55364m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f55365n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ImageView f55366o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private MirrorGoogleLoadingView f55367p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private FrameLayout f55368q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ConstraintLayout f55369r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Handler f55370s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Runnable f55371t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private final Navigator.RouteChangedListener f55372u0;

    public class a implements Runnable {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            MirrorRoutesDriver.this.f55367p0.setVisibility(8);
            b3.a.r().showToast(MirrorRoutesDriver.this.getContext().getString(R.string.stander_network_avoid));
            b3.a.r().d();
        }

        @Override // java.lang.Runnable
        public void run() {
            j.p(new Runnable() { // from class: net.easyconn.carman.google.map.layer.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55436b.b();
                }
            });
        }
    }

    public MirrorRoutesDriver(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        GoogleMap googleMapH = this.f55323b.h();
        if (googleMapH != null) {
            if (b3.a.r().k(getContext())) {
                if (isRtl()) {
                    googleMapH.setPadding(0, 0, k.c(getContext(), 290), 0);
                    return;
                } else {
                    googleMapH.setPadding(k.c(getContext(), 290), 0, 0, 0);
                    return;
                }
            }
            L.d("MirrorRoutesDriver", "getHeight:" + this.f55369r0.getHeight());
            googleMapH.setPadding(0, 0, 0, this.f55369r0.getHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void P(View view) {
        b3.a.r().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q() {
        f3.b.j().D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(Navigator.RouteStatus routeStatus) {
        b3.e eVarR;
        Context context;
        int i7;
        this.f55367p0.setVisibility(8);
        if (routeStatus != Navigator.RouteStatus.NETWORK_ERROR) {
            if (LocationUtils.isLocationEnabled(this.f55324f0)) {
                eVarR = b3.a.r();
                context = getContext();
                i7 = R.string.google_route_fail;
            }
            b3.a.r().d();
        }
        eVarR = b3.a.r();
        context = getContext();
        i7 = R.string.stander_network_avoid;
        eVarR.showToast(context.getString(i7));
        b3.a.r().d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(final Navigator.RouteStatus routeStatus) {
        Handler handler = this.f55370s0;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f55371t0);
        L.d("MirrorRoutesDriver", "onResult: " + routeStatus);
        Objects.requireNonNull(routeStatus);
        if (routeStatus != Navigator.RouteStatus.OK || !(this.f55323b.j() instanceof MirrorRoutesDriver) || this.f55323b.i() == null) {
            j.p(new Runnable() { // from class: e3.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47375b.R(routeStatus);
                }
            });
            return;
        }
        this.f55367p0.setVisibility(8);
        this.f55323b.i().addRouteChangedListener(this.f55372u0);
        T();
        j.p(new Runnable() { // from class: e3.u
            @Override // java.lang.Runnable
            public final void run() {
                MirrorRoutesDriver.Q();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(View view) {
        if (this.f55367p0.getVisibility() == 0) {
            return;
        }
        this.f55323b.q();
        this.f55323b.e(new MirrorNaviDriver(getContext()));
        f3.b.j().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(TimeAndDistance timeAndDistance) {
        this.f55365n0.setText(h3.e.b(timeAndDistance.getMeters()));
    }

    private void W(String str, RoutingOptions routingOptions) throws Throwable {
        try {
            L.d("MirrorRoutesDriver", "navigateToPlace: " + str);
            ListenableResultFuture<Navigator.RouteStatus> destination = this.f55323b.i().setDestination(Waypoint.builder().setPlaceIdString(str).build(), routingOptions);
            this.f55370s0.postDelayed(this.f55371t0, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
            destination.setOnResultListener(new ListenableResultFuture.OnResultListener() { // from class: e3.o
                @Override // com.google.android.libraries.navigation.ListenableResultFuture.OnResultListener
                public final void onResult(Object obj) {
                    this.f47365a.S((Navigator.RouteStatus) obj);
                }
            });
        } catch (Waypoint.UnsupportedPlaceIdException e7) {
            L.d("MirrorRoutesDriver", "navigateToPlace: " + e7.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public void T() {
        for (final TimeAndDistance timeAndDistance : this.f55323b.i().getTimeAndDistanceList()) {
            L.d("MirrorRoutesDriver", "timeAndDistance:" + timeAndDistance.getSeconds());
            j.p(new Runnable() { // from class: e3.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47378b.V(timeAndDistance);
                }
            });
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void A() {
        super.A();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorRoutesDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.google_routes_port_view;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.google_routes_view : R.layout.google_routes_port_view;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        this.f55370s0 = new Handler();
        this.f55364m0 = (TextView) findViewById(R.id.mirror_detail_title);
        this.f55365n0 = (TextView) findViewById(R.id.tv_distance);
        this.f55367p0 = (MirrorGoogleLoadingView) findViewById(R.id.mg_loading);
        this.f55366o0 = (ImageView) findViewById(R.id.iv_back);
        this.f55368q0 = (FrameLayout) findViewById(R.id.fl_start);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.bg_port_title);
        this.f55369r0 = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: e3.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorRoutesDriver.N(view);
            }
        });
        this.f55369r0.post(new Runnable() { // from class: e3.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f47368b.O();
            }
        });
        this.f55366o0.setOnClickListener(new View.OnClickListener() { // from class: e3.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorRoutesDriver.P(view);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
        if (!LocationUtils.isLocationEnabled(this.f55324f0)) {
            b3.a.r().showToast(getContext().getString(R.string.please_enable_location));
        }
        this.f55360i0 = bundle.getString("endPoint_id");
        this.f55363l0 = f3.b.j().k();
        this.f55361j0 = bundle.getString("endPoint_address");
        this.f55362k0 = bundle.getDouble("endPoint_distance");
        this.f55364m0.setText(this.f55361j0);
        this.f55368q0.setOnClickListener(new View.OnClickListener() { // from class: e3.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47373b.U(view);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public boolean t() {
        BaseFloatChildView baseFloatChildViewJ = this.f55323b.j();
        if (baseFloatChildViewJ == null) {
            return false;
        }
        if (!(baseFloatChildViewJ instanceof MirrorRoutesDriver)) {
            return baseFloatChildViewJ.t();
        }
        b3.a.r().c(b3.a.f1711b);
        return false;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void v() {
        super.v();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void w() {
        super.w();
        if (this.f55323b.i() != null) {
            this.f55323b.i().removeRouteChangedListener(this.f55372u0);
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void x() throws Throwable {
        super.x();
        RoutingOptions routingOptions = new RoutingOptions();
        routingOptions.travelMode(0);
        W(this.f55360i0, routingOptions);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void y() {
        super.y();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void z() {
        super.z();
        if (this.f55323b.i() != null) {
            this.f55323b.i().removeRouteChangedListener(this.f55372u0);
        }
        this.f55370s0 = null;
    }

    public MirrorRoutesDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorRoutesDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55371t0 = new a();
        this.f55372u0 = new Navigator.RouteChangedListener() { // from class: e3.s
            @Override // com.google.android.libraries.navigation.Navigator.RouteChangedListener
            public final void onRouteChanged() {
                this.f47371a.T();
            }
        };
    }
}
