package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.api.net.SearchByTextRequest;
import com.google.android.libraries.places.api.net.SearchByTextResponse;
import com.google.maps.android.SphericalUtil;
import h3.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.jmdns.impl.constants.DNSConstants;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.enter.SimpleDividerItemDecoration;
import net.easyconn.carman.google.map.layer.MirrorSearchDetailDriver;
import net.easyconn.carman.google.map.view.MirrorGoogleLoadingView;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSearchDetailDriver extends BaseFloatChildView implements d3.d {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f55374i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private RecyclerView f55375j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private List f55376k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private b f55377l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private MirrorGoogleLoadingView f55378m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f55379n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Task f55380o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f55381p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ConstraintLayout f55382q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private List f55383r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Handler f55384s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Runnable f55385t0;

    public class a extends LinearLayoutManager {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public RecyclerView.LayoutParams generateDefaultLayoutParams() {
            return new RecyclerView.LayoutParams(-1, -2);
        }
    }

    public class b extends RecyclerView.Adapter {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Place place, View view) {
            f3.b.j().C(place.getId(), place.getLatLng(), place.getName(), SphericalUtil.computeDistanceBetween(h3.d.c(), place.getLatLng()));
            b3.a.r().startNavigation();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(c cVar, int i7) {
            final Place place = (Place) MirrorSearchDetailDriver.this.f55376k0.get(i7);
            L.d("MirrorSearchDetailDriver", "onBindViewHolder: " + place.getLatLng());
            cVar.f55391i0.setText((i7 + 1) + "");
            cVar.f55388f0.setText(place.getAddress());
            cVar.f55390h0.setText(h3.e.b((int) SphericalUtil.computeDistanceBetween(h3.d.c(), place.getLatLng())));
            cVar.f55389g0.setText(place.getName());
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.google.map.layer.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MirrorSearchDetailDriver.b.b(place, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public c onCreateViewHolder(ViewGroup viewGroup, int i7) {
            return MirrorSearchDetailDriver.this.new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mirror_destination_search_item_view, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return MirrorSearchDetailDriver.this.f55376k0.size();
        }

        public /* synthetic */ b(MirrorSearchDetailDriver mirrorSearchDetailDriver, a aVar) {
            this();
        }
    }

    public class c extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f55388f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        TextView f55389g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        TextView f55390h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        TextView f55391i0;

        public c(View view) {
            super(view);
            this.f55388f0 = (TextView) view.findViewById(R.id.tv_district);
            this.f55389g0 = (TextView) view.findViewById(R.id.tv_address);
            this.f55390h0 = (TextView) view.findViewById(R.id.tv_distance);
            this.f55391i0 = (TextView) view.findViewById(R.id.iv_icon);
        }
    }

    public MirrorSearchDetailDriver(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(View view) {
        this.f55323b.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        L.d("MirrorSearchDetailDriver", "getTopView:" + this.f55323b.j());
        if (this.f55323b.j() instanceof MirrorSearchDetailDriver) {
            b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
            W();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q() {
        h3.b.i(new Runnable() { // from class: e3.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47336b.P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(LatLngBounds.Builder builder) {
        CameraUpdate cameraUpdateNewLatLngBounds;
        if (this.f55376k0.size() == 1) {
            if (b3.a.r().k(getContext()) || h3.e.g()) {
                if (isRtl()) {
                    this.f55323b.h().setPadding(0, 0, k.c(getContext(), 280), 0);
                } else {
                    this.f55323b.h().setPadding(k.c(getContext(), 280), 0, 0, 0);
                }
            }
            cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngZoom(builder.build().getCenter(), 14.0f);
        } else if (b3.a.r().k(getContext()) || h3.e.g()) {
            if (isRtl()) {
                this.f55323b.h().setPadding(0, 0, k.c(getContext(), 280), 0);
            } else {
                this.f55323b.h().setPadding(k.c(getContext(), 280), 0, 0, 0);
            }
            cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), getWidth() - k.c(getContext(), 290), getHeight(), k.c(getContext(), 10));
        } else {
            this.f55323b.h().setPadding(0, 0, 0, this.f55382q0.getHeight());
            cameraUpdateNewLatLngBounds = CameraUpdateFactory.newLatLngBounds(builder.build(), (int) (((double) getWidth()) * 0.1d));
        }
        this.f55323b.h().moveCamera(cameraUpdateNewLatLngBounds);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(final LatLngBounds.Builder builder) {
        this.f55377l0.notifyDataSetChanged();
        this.f55378m0.setVisibility(8);
        if (this.f55376k0.isEmpty()) {
            b3.a.r().showToast(getContext().getString(R.string.search_result_empty));
            W();
            return;
        }
        int i7 = 0;
        for (Place place : this.f55376k0) {
            if (place.getLatLng() != null) {
                L.d("MirrorSearchDetailDriver", "place.getLatLng():" + place.getLatLng());
                builder.include(place.getLatLng());
                MarkerOptions markerOptionsPosition = new MarkerOptions().position(place.getLatLng());
                markerOptionsPosition.icon(h3.g.a(i7));
                this.f55383r0.add(markerOptionsPosition);
                this.f55323b.h().addMarker(markerOptionsPosition);
                i7++;
            }
        }
        L.d("MirrorSearchDetailDriver", "searchPlace: mPlaceList.size():" + this.f55376k0.size());
        this.f55382q0.post(new Runnable() { // from class: e3.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47349b.R(builder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T(final LatLngBounds.Builder builder, SearchByTextResponse searchByTextResponse) {
        if (!(this.f55323b.j() instanceof MirrorSearchDetailDriver) || this.f55384s0 == null) {
            return;
        }
        this.f55376k0 = searchByTextResponse.getPlaces();
        Handler handler = this.f55384s0;
        if (handler != null) {
            handler.removeCallbacks(this.f55385t0);
        }
        h3.b.i(new Runnable() { // from class: e3.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47343b.S(builder);
            }
        });
        L.d("MirrorSearchDetailDriver", "searchPlace: " + this.f55376k0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U() {
        this.f55378m0.setVisibility(8);
        b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
        this.f55323b.r(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(Exception exc) {
        if (!(this.f55323b.j() instanceof MirrorSearchDetailDriver) || this.f55384s0 == null) {
            return;
        }
        L.d("MirrorSearchDetailDriver", "searchPlace: " + exc.getMessage());
        this.f55384s0.removeCallbacks(this.f55385t0);
        h3.b.i(new Runnable() { // from class: e3.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47347b.U();
            }
        });
    }

    private void W() {
        this.f55323b.r(this);
    }

    private void X(String str) {
        this.f55379n0.setText(str);
        if (!NetUtils.isOpenNetWork(getContext())) {
            this.f55378m0.setVisibility(8);
            b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
            return;
        }
        List listAsList = Arrays.asList(Place.Field.ID, Place.Field.ADDRESS, Place.Field.NAME, Place.Field.LAT_LNG, Place.Field.ADDRESS_COMPONENTS);
        PlacesClient placesClientCreateClient = Places.createClient(getContext());
        this.f55384s0.removeCallbacks(this.f55385t0);
        this.f55384s0.postDelayed(this.f55385t0, DNSConstants.SERVICE_INFO_TIMEOUT);
        if (h3.d.c() == null) {
            return;
        }
        CircularBounds circularBoundsNewInstance = CircularBounds.newInstance(h3.d.c(), 5000.0d);
        final LatLngBounds.Builder builder = new LatLngBounds.Builder();
        Task<SearchByTextResponse> taskSearchByText = placesClientCreateClient.searchByText(SearchByTextRequest.builder(str, listAsList).setMaxResultCount(10).setLocationBias(circularBoundsNewInstance).build());
        this.f55380o0 = taskSearchByText;
        this.f55381p0 = true;
        taskSearchByText.addOnSuccessListener(new OnSuccessListener() { // from class: e3.b0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f47338a.T(builder, (SearchByTextResponse) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: e3.c0
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f47341a.V(exc);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void A() {
        super.A();
        Iterator it = this.f55383r0.iterator();
        while (it.hasNext()) {
            this.f55323b.h().addMarker((MarkerOptions) it.next());
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorSearchDetailDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.driver_mirror_search_detail_port;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.driver_mirror_search_detail_land : R.layout.driver_mirror_search_detail_port;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        this.f55384s0 = new Handler();
        this.f55374i0 = (ImageView) findViewById(R.id.iv_back);
        this.f55375j0 = (RecyclerView) findViewById(R.id.result_view);
        this.f55378m0 = (MirrorGoogleLoadingView) findViewById(R.id.mg_loading);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.cl_top);
        this.f55382q0 = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: e3.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorSearchDetailDriver.N(view);
            }
        });
        this.f55379n0 = (TextView) findViewById(R.id.tv_title);
        this.f55375j0.setLayoutManager(new a(getContext()));
        RecyclerView recyclerView = this.f55375j0;
        b bVar = new b(this, null);
        this.f55377l0 = bVar;
        recyclerView.setAdapter(bVar);
        this.f55375j0.addItemDecoration(new SimpleDividerItemDecoration(0, k.c(getContext(), 1), k.c(getContext(), 52), 0));
        this.f55374i0.setOnClickListener(new View.OnClickListener() { // from class: e3.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47384b.O(view);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
        if (!TextUtils.isEmpty(bundle.getString("search"))) {
            X(bundle.getString("search"));
        }
        f3.b.j().f(this);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void y() {
        super.y();
        this.f55323b.h().clear();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void z() {
        super.z();
        this.f55384s0.removeCallbacks(this.f55385t0);
        this.f55384s0 = null;
        if (this.f55380o0 != null) {
            this.f55380o0 = null;
        }
        if (this.f55323b.h() != null) {
            this.f55323b.h().clear();
        }
        this.f55383r0.clear();
        f3.b.j().y(this);
    }

    public MirrorSearchDetailDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorSearchDetailDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55376k0 = new ArrayList();
        this.f55383r0 = new ArrayList();
        this.f55385t0 = new Runnable() { // from class: e3.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f47381b.Q();
            }
        };
    }
}
