package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.WorkRequest;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.maps.android.SphericalUtil;
import h3.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorSearchResultDriver;
import net.easyconn.carman.google.map.view.MirrorGoogleLoadingView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSearchResultDriver extends BaseFloatChildView implements d3.d {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f55419i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f55420j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private List f55421k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private MirrorGoogleLoadingView f55422l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f55423m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f55424n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f55425o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f55426p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private List f55427q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private final Handler f55428r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ConstraintLayout f55429s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ConstraintLayout f55430t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Place f55431u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private Runnable f55432v0;

    public class a implements Runnable {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            L.d("MirrorSearchResultDriver", "getTopView:" + MirrorSearchResultDriver.this.f55323b.j());
            if (MirrorSearchResultDriver.this.f55323b.j() instanceof MirrorSearchResultDriver) {
                b3.a.r().showToast(MirrorSearchResultDriver.this.getContext().getString(R.string.stander_network_avoid));
                MirrorSearchResultDriver.this.W();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            h3.b.i(new Runnable() { // from class: net.easyconn.carman.google.map.layer.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55445b.b();
                }
            });
        }
    }

    public MirrorSearchResultDriver(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(View view) {
        if (this.f55422l0.getVisibility() == 0 || this.f55431u0 == null) {
            return;
        }
        f3.b.j().C(this.f55431u0.getId(), this.f55431u0.getLatLng(), this.f55431u0.getName(), SphericalUtil.computeDistanceBetween(h3.d.c(), this.f55431u0.getLatLng()) / 1000.0d);
        b3.a.r().startNavigation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        GoogleMap googleMapH = this.f55323b.h();
        if (googleMapH != null) {
            if (!b3.a.r().k(getContext()) && !h3.e.g()) {
                googleMapH.setPadding(0, k.c(getContext(), 50), 0, this.f55430t0.getHeight());
            } else if (isRtl()) {
                googleMapH.setPadding(0, 0, k.c(getContext(), 280), 0);
            } else {
                googleMapH.setPadding(k.c(getContext(), 280), 0, 0, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(View view) {
        this.f55323b.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        this.f55323b.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(LatLng latLng) {
        this.f55423m0.setText(this.f55431u0.getName());
        this.f55426p0.setText(this.f55431u0.getName());
        this.f55424n0.setText(this.f55431u0.getAddress());
        this.f55425o0.setText(h3.e.b((int) SphericalUtil.computeDistanceBetween(h3.d.c(), latLng)));
        this.f55422l0.setVisibility(8);
        this.f55427q0.add(new MarkerOptions().position(latLng));
        this.f55323b.h().addMarker(new MarkerOptions().position(latLng));
        this.f55323b.h().animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 14.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(FetchPlaceResponse fetchPlaceResponse) {
        if (this.f55323b.j() instanceof MirrorSearchResultDriver) {
            this.f55428r0.removeCallbacks(this.f55432v0);
            this.f55431u0 = fetchPlaceResponse.getPlace();
            L.d("MirrorSearchResultDriver", "place:" + this.f55431u0);
            final LatLng latLng = this.f55431u0.getLatLng();
            h3.b.i(new Runnable() { // from class: e3.z0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47385b.S(latLng);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() {
        this.f55422l0.setVisibility(8);
        b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
        this.f55323b.r(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Exception exc) {
        if (this.f55323b.j() instanceof MirrorSearchResultDriver) {
            L.d("MirrorSearchResultDriver", "searchDetails: " + exc.getMessage());
            this.f55428r0.removeCallbacks(this.f55432v0);
            h3.b.i(new Runnable() { // from class: e3.a1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47337b.U();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W() {
        this.f55323b.r(this);
    }

    private void X(String str) {
        this.f55428r0.removeCallbacks(this.f55432v0);
        this.f55428r0.postDelayed(this.f55432v0, WorkRequest.MIN_BACKOFF_MILLIS);
        Places.createClient(getContext()).fetchPlace(FetchPlaceRequest.newInstance(str, Arrays.asList(Place.Field.ID, Place.Field.ADDRESS, Place.Field.NAME, Place.Field.LAT_LNG))).addOnSuccessListener(new OnSuccessListener() { // from class: e3.x0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f47382a.T((FetchPlaceResponse) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: e3.y0
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f47383a.V(exc);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void A() {
        super.A();
        Iterator it = this.f55427q0.iterator();
        while (it.hasNext()) {
            this.f55323b.h().addMarker((MarkerOptions) it.next());
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorSearchResultDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.driver_mirror_search_result;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.driver_mirror_search_result_land : R.layout.driver_mirror_search_result;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        this.f55419i0 = (ImageView) findViewById(R.id.iv_back);
        this.f55420j0 = (ImageView) findViewById(R.id.im_back);
        this.f55422l0 = (MirrorGoogleLoadingView) findViewById(R.id.mg_loading);
        this.f55423m0 = (TextView) findViewById(R.id.tv_title);
        this.f55424n0 = (TextView) findViewById(R.id.tv_district);
        this.f55426p0 = (TextView) findViewById(R.id.tv_address);
        this.f55425o0 = (TextView) findViewById(R.id.tv_distance);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.ct_route);
        this.f55429s0 = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: e3.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47372b.N(view);
            }
        });
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById(R.id.ct_bottom);
        this.f55430t0 = constraintLayout2;
        constraintLayout2.setOnClickListener(new View.OnClickListener() { // from class: e3.t0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorSearchResultDriver.O(view);
            }
        });
        this.f55430t0.post(new Runnable() { // from class: e3.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47374b.P();
            }
        });
        this.f55419i0.setOnClickListener(new View.OnClickListener() { // from class: e3.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47377b.Q(view);
            }
        });
        this.f55420j0.setOnClickListener(new View.OnClickListener() { // from class: e3.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47380b.R(view);
            }
        });
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.applyStatusBarMargin(this, 0);
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
        if (TextUtils.isEmpty(bundle.getString("searchPlaceId"))) {
            return;
        }
        X(bundle.getString("searchPlaceId"));
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void y() {
        super.y();
        this.f55323b.h().clear();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void z() {
        super.z();
        if (this.f55323b.h() != null) {
            this.f55323b.h().clear();
        }
        this.f55427q0.clear();
        f3.b.j().y(this);
    }

    public MirrorSearchResultDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorSearchResultDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55421k0 = new ArrayList();
        this.f55427q0 = new ArrayList();
        this.f55428r0 = new Handler();
        this.f55432v0 = new a();
    }
}
