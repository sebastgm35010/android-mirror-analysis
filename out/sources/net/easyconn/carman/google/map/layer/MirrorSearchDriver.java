package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.CircularBounds;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import h3.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.enter.SimpleDividerItemDecoration;
import net.easyconn.carman.google.map.layer.MirrorSearchDriver;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorSearchDriver extends BaseFloatChildView {
    private final Runnable A0;
    private final long B0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private EditText f55393i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f55394j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ImageView f55395k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private RecyclerView f55396l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f55397m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private long f55398n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private String f55399o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ConstraintLayout f55400p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private ConstraintLayout f55401q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View f55402r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private d f55403s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private ArrayList f55404t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private Handler f55405u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ImageView f55406v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private TextView f55407w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private View f55408x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private CopyOnWriteArrayList f55409y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final Runnable f55410z0;

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (MirrorSearchDriver.this.f55393i0 == null) {
                return;
            }
            MirrorSearchDriver.this.f55393i0.removeCallbacks(MirrorSearchDriver.this.f55410z0);
            L.d("MirrorSearchDriver", "afterTextChanged: " + editable.toString());
            MirrorSearchDriver.this.f55399o0 = editable.toString().trim();
            if (MirrorSearchDriver.this.f55399o0.isEmpty()) {
                if (MirrorSearchDriver.this.f55404t0 != null) {
                    MirrorSearchDriver.this.f55404t0.clear();
                }
                MirrorSearchDriver.this.f55395k0.setVisibility(8);
            } else {
                MirrorSearchDriver.this.f55395k0.setVisibility(0);
            }
            MirrorSearchDriver mirrorSearchDriver = MirrorSearchDriver.this;
            mirrorSearchDriver.j0(mirrorSearchDriver.f55399o0.isEmpty() ? 8 : 0);
            MirrorSearchDriver mirrorSearchDriver2 = MirrorSearchDriver.this;
            mirrorSearchDriver2.i0((!mirrorSearchDriver2.f55399o0.isEmpty() || b3.a.r().supportCarInput()) ? 8 : 0);
            if (h3.d.c() != null && !MirrorSearchDriver.this.f55399o0.isEmpty()) {
                MirrorSearchDriver.this.f55398n0 = new Date().getTime();
                MirrorSearchDriver.this.f55393i0.postDelayed(MirrorSearchDriver.this.f55410z0, 500L);
                return;
            }
            if (MirrorSearchDriver.this.f55409y0 != null && MirrorSearchDriver.this.f55403s0 != null) {
                MirrorSearchDriver.this.f55409y0.clear();
                MirrorSearchDriver.this.f55403s0.notifyDataSetChanged();
            }
            if (!(MirrorSearchDriver.this.getContext() instanceof Activity)) {
                b3.a.r().i(null);
            }
            L.w("MirrorSearchDriver", "location is null");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(FindAutocompletePredictionsResponse findAutocompletePredictionsResponse) {
            MirrorSearchDriver.this.f55409y0.clear();
            MirrorSearchDriver.this.f55404t0.clear();
            if (TextUtils.isEmpty(MirrorSearchDriver.this.f55393i0.getText())) {
                L.d("MirrorSearchDriver", "mInput is null");
                return;
            }
            List<AutocompletePrediction> autocompletePredictions = findAutocompletePredictionsResponse.getAutocompletePredictions();
            if (!autocompletePredictions.isEmpty()) {
                MirrorSearchDriver.this.f55409y0.addAll(autocompletePredictions);
                MirrorSearchDriver.this.f55403s0.notifyDataSetChanged();
            } else {
                MirrorSearchDriver.this.f55409y0.clear();
                MirrorSearchDriver.this.f55404t0.clear();
                MirrorSearchDriver.this.f55403s0.notifyDataSetChanged();
                b3.a.r().showToast(MirrorSearchDriver.this.getContext().getString(R.string.search_result_empty));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(final FindAutocompletePredictionsResponse findAutocompletePredictionsResponse) {
            L.d("MirrorSearchDriver", "response:" + GsonUtils.toJson(findAutocompletePredictionsResponse));
            if (MirrorSearchDriver.this.f55405u0 == null) {
                return;
            }
            MirrorSearchDriver.this.f55405u0.removeCallbacks(MirrorSearchDriver.this.A0);
            if (MirrorSearchDriver.this.f55404t0 == null) {
                MirrorSearchDriver.this.f55404t0 = new ArrayList();
            }
            h3.b.i(new Runnable() { // from class: net.easyconn.carman.google.map.layer.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55441b.e(findAutocompletePredictionsResponse);
                }
            });
            for (AutocompletePrediction autocompletePrediction : MirrorSearchDriver.this.f55409y0) {
                ArrayList arrayList = MirrorSearchDriver.this.f55404t0;
                StringBuilder sb = new StringBuilder();
                sb.append((Object) autocompletePrediction.getPrimaryText(null));
                String str = "";
                sb.append("");
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                sb2.append((Object) autocompletePrediction.getSecondaryText(null));
                if (autocompletePrediction.getDistanceMeters().intValue() != 0) {
                    str = "/" + h3.e.b(autocompletePrediction.getDistanceMeters().intValue());
                }
                sb2.append(str);
                arrayList.add(new Pair(string, sb2.toString()));
                L.d("MirrorSearchDriver", "prediction: " + ((Object) autocompletePrediction.getFullText(null)) + "     " + ((Object) autocompletePrediction.getPrimaryText(null)) + "    " + autocompletePrediction.getDistanceMeters() + "    " + autocompletePrediction.getPlaceId());
            }
            if (MirrorSearchDriver.this.r()) {
                b3.a.r().i(MirrorSearchDriver.this.f55404t0);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            if (MirrorSearchDriver.this.f55323b.j() instanceof MirrorSearchDriver) {
                if (MirrorSearchDriver.this.r()) {
                    b3.a.r().showToast(MirrorSearchDriver.this.getContext().getString(R.string.stander_network_avoid));
                } else {
                    Toast.makeText(MirrorSearchDriver.this.getContext(), MirrorSearchDriver.this.getContext().getString(R.string.stander_network_avoid), 0).show();
                }
                MirrorSearchDriver.this.f55409y0.clear();
                MirrorSearchDriver.this.f55403s0.notifyDataSetChanged();
                if (MirrorSearchDriver.this.r()) {
                    b3.a.r().i(null);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i(Exception exc) {
            L.d("MirrorSearchDriver", "addOnFailureListener");
            if (MirrorSearchDriver.this.f55405u0 == null) {
                return;
            }
            MirrorSearchDriver.this.f55405u0.removeCallbacks(MirrorSearchDriver.this.A0);
            h3.b.i(new Runnable() { // from class: net.easyconn.carman.google.map.layer.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55440b.h();
                }
            });
            L.e("MirrorSearchDriver", "some exception happened" + exc.getMessage());
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!(MirrorSearchDriver.this.f55323b.j() instanceof MirrorSearchDriver) || MirrorSearchDriver.this.f55405u0 == null) {
                L.d("MirrorSearchDriver", "getTopView is not MirrorSearchDriver");
                return;
            }
            if (!NetUtils.isOpenNetWork(MirrorSearchDriver.this.getContext())) {
                if (MirrorSearchDriver.this.r()) {
                    b3.a.r().showToast(MirrorSearchDriver.this.getContext().getString(R.string.stander_network_avoid));
                    return;
                } else {
                    Toast.makeText(MirrorSearchDriver.this.getContext(), MirrorSearchDriver.this.getContext().getString(R.string.stander_network_avoid), 0).show();
                    return;
                }
            }
            if (new Date().getTime() - MirrorSearchDriver.this.f55398n0 < 500) {
                L.d("MirrorSearchDriver", " return searchRunnable");
                return;
            }
            if (TextUtils.isEmpty(MirrorSearchDriver.this.f55393i0.getText())) {
                L.d("MirrorSearchDriver", "mInput is null");
                return;
            }
            if (h3.d.c() == null) {
                L.d("MirrorSearchDriver", "GoogleLocationUtils.getLocationLatLng() is null");
                return;
            }
            CircularBounds circularBoundsNewInstance = CircularBounds.newInstance(h3.d.c(), 5000.0d);
            PlacesClient placesClientCreateClient = Places.createClient(MirrorSearchDriver.this.getContext());
            FindAutocompletePredictionsRequest findAutocompletePredictionsRequestBuild = FindAutocompletePredictionsRequest.builder().setQuery(MirrorSearchDriver.this.f55393i0.getText().toString()).setLocationBias(circularBoundsNewInstance).setOrigin(h3.d.c()).build();
            if (MirrorSearchDriver.this.f55405u0 == null) {
                return;
            }
            MirrorSearchDriver.this.f55405u0.removeCallbacks(MirrorSearchDriver.this.A0);
            MirrorSearchDriver.this.f55405u0.postDelayed(MirrorSearchDriver.this.A0, WorkRequest.MIN_BACKOFF_MILLIS);
            placesClientCreateClient.findAutocompletePredictions(findAutocompletePredictionsRequestBuild).addOnSuccessListener(new OnSuccessListener() { // from class: net.easyconn.carman.google.map.layer.d
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    this.f55438a.g((FindAutocompletePredictionsResponse) obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: net.easyconn.carman.google.map.layer.e
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    this.f55439a.i(exc);
                }
            });
        }
    }

    public interface c {
        void onItemClick(int i7);
    }

    public class d extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f55413b;

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(int i7, View view) {
            c cVar = this.f55413b;
            if (cVar != null) {
                cVar.onItemClick(i7);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(e eVar, final int i7) {
            AutocompletePrediction autocompletePrediction = (AutocompletePrediction) MirrorSearchDriver.this.f55409y0.get(i7);
            L.d("MirrorSearchDriver", "onBindViewHolder:    " + ((Object) autocompletePrediction.getPrimaryText(null)));
            eVar.f55415f0.setText(autocompletePrediction.getSecondaryText(null));
            eVar.f55417h0.setText(autocompletePrediction.getDistanceMeters().intValue() == 0 ? "" : h3.e.b(autocompletePrediction.getDistanceMeters().intValue()));
            eVar.f55416g0.setText(autocompletePrediction.getPrimaryText(null));
            eVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.google.map.layer.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f55443b.c(i7, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public e onCreateViewHolder(ViewGroup viewGroup, int i7) {
            return MirrorSearchDriver.this.new e(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mirror_search_item_view, viewGroup, false));
        }

        public void f(c cVar) {
            this.f55413b = cVar;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return MirrorSearchDriver.this.f55409y0.size();
        }

        public /* synthetic */ d(MirrorSearchDriver mirrorSearchDriver, a aVar) {
            this();
        }
    }

    public class e extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        TextView f55415f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        TextView f55416g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        TextView f55417h0;

        public e(View view) {
            super(view);
            this.f55415f0 = (TextView) view.findViewById(R.id.tv_district);
            this.f55416g0 = (TextView) view.findViewById(R.id.tv_address);
            this.f55417h0 = (TextView) view.findViewById(R.id.tv_distance);
        }
    }

    public MirrorSearchDriver(Context context) {
        this(context, null);
    }

    private void A0(final EditText editText) {
        editText.requestFocus();
        editText.setActivated(true);
        Runnable runnable = new Runnable() { // from class: e3.g0
            @Override // java.lang.Runnable
            public final void run() {
                MirrorSearchDriver.x0(editText);
            }
        };
        if (TextUtils.isEmpty(editText.getText().toString())) {
            h3.b.j(runnable, 250L);
        }
        z0(editText);
        if (r()) {
            b3.a.r().a(editText);
            if (b3.a.r().supportCarInput()) {
                return;
            }
            editText.postDelayed(new Runnable() { // from class: e3.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47356b.y0();
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i7) {
        ConstraintLayout constraintLayout = this.f55400p0;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(int i7) {
        View view = this.f55402r0;
        if (view != null) {
            view.setVisibility(i7);
        }
        ImageView imageView = this.f55395k0;
        if (imageView != null) {
            imageView.setVisibility(i7);
        }
        TextView textView = this.f55397m0;
        if (textView != null) {
            textView.setVisibility(i7);
        }
    }

    private void k0() {
        if (!NetUtils.isOpenNetWork(getContext())) {
            if (r()) {
                b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
                return;
            } else {
                Toast.makeText(getContext(), getContext().getString(R.string.stander_network_avoid), 0).show();
                return;
            }
        }
        String strTrim = this.f55393i0.getText().toString().trim();
        Bundle bundle = new Bundle();
        bundle.putString("search", this.f55393i0.getText().toString());
        if (!strTrim.isEmpty()) {
            this.f55323b.f(new MirrorSearchDetailDriver(getContext()), bundle);
        } else if (r()) {
            b3.a.r().showToast(getContext().getString(R.string.search_empty));
        } else {
            Toast.makeText(getContext(), getContext().getString(R.string.search_empty), 0).show();
        }
    }

    private void l0(EditText editText) {
        if (editText == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        L.d("MirrorSearchDriver", "imm.isActive()  ==  " + inputMethodManager.isActive());
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    private boolean m0() {
        return getContext() instanceof Activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n0(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(View view) {
        this.f55393i0.getText().clear();
        ArrayList arrayList = this.f55404t0;
        if (arrayList != null) {
            arrayList.clear();
        }
        b3.a.r().j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p0(int i7) {
        String placeId;
        String str;
        AutocompletePrediction autocompletePrediction = (AutocompletePrediction) this.f55409y0.get(i7);
        if (!NetUtils.isOpenNetWork(getContext())) {
            L.d("MirrorSearchDriver", "isMirror: " + r());
            if (r()) {
                b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
                return;
            } else {
                Toast.makeText(getContext(), getContext().getString(R.string.stander_network_avoid), 0).show();
                return;
            }
        }
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(autocompletePrediction.getPlaceId())) {
            placeId = ((Object) autocompletePrediction.getFullText(null)) + "";
            str = "search";
        } else {
            placeId = autocompletePrediction.getPlaceId();
            str = "searchPlaceId";
        }
        bundle.putString(str, placeId);
        this.f55323b.f(new MirrorSearchResultDriver(getContext()), bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q0(View view, MotionEvent motionEvent) {
        b3.a.r().p();
        l0(this.f55393i0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r0(View view) {
        this.f55323b.r(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean s0(View view, MotionEvent motionEvent) {
        A0(this.f55393i0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t0(View view) {
        k0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u0() {
        L.d("MirrorSearchDriver", "getTopView:" + this.f55323b.j());
        if (this.f55323b.j() instanceof MirrorSearchDriver) {
            if (r()) {
                b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
            } else {
                Toast.makeText(getContext(), getContext().getString(R.string.stander_network_avoid), 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0() {
        h3.b.i(new Runnable() { // from class: e3.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47354b.u0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w0(View view) {
        ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void x0(EditText editText) {
        Editable text = editText.getText();
        if (text != null) {
            int length = text.length();
            editText.setSelection(length, length);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y0() {
        b3.a.r().i(this.f55404t0);
    }

    private void z0(final View view) {
        if (view == null) {
            return;
        }
        view.post(new Runnable() { // from class: e3.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47352b.w0(view);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void A() {
        super.A();
        A0(this.f55393i0);
        b3.a.r().i(this.f55404t0);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void B() {
        super.B();
        if (this.f55397m0 == null || this.f55393i0 == null) {
            L.e("MirrorSearchDriver", "tv_search or mInput is null");
        } else {
            k0();
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorSearchDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.google_search_view;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.google_search_land_view : R.layout.google_search_view;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        this.f55406v0 = (ImageView) findViewById(R.id.iv_empty_phone);
        this.f55407w0 = (TextView) findViewById(R.id.tv_empty_phone);
        this.f55408x0 = findViewById(R.id.v_empty_phone);
        if (getContext() instanceof Activity) {
            this.f55406v0.setVisibility(8);
            this.f55407w0.setVisibility(8);
            this.f55408x0.setVisibility(8);
        } else {
            this.f55406v0.setVisibility(0);
            this.f55407w0.setVisibility(0);
            this.f55408x0.setVisibility(0);
        }
        this.f55393i0 = (EditText) findViewById(R.id.et_input);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.rl_mirror_follow_title);
        this.f55401q0 = constraintLayout;
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: e3.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MirrorSearchDriver.n0(view);
            }
        });
        this.f55394j0 = (ImageView) findViewById(R.id.iv_back);
        this.f55397m0 = (TextView) findViewById(R.id.tv_search);
        this.f55400p0 = (ConstraintLayout) findViewById(R.id.ct_empty_view);
        ImageView imageView = (ImageView) findViewById(R.id.btn_image_right);
        this.f55395k0 = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: e3.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47360b.o0(view);
            }
        });
        this.f55405u0 = new Handler();
        this.f55402r0 = findViewById(R.id.v_drive);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.mirror_search_result_view);
        this.f55396l0 = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        d dVar = new d(this, null);
        this.f55403s0 = dVar;
        dVar.f(new c() { // from class: e3.m0
            @Override // net.easyconn.carman.google.map.layer.MirrorSearchDriver.c
            public final void onItemClick(int i7) {
                this.f47362a.p0(i7);
            }
        });
        this.f55396l0.setAdapter(this.f55403s0);
        this.f55396l0.addItemDecoration(new SimpleDividerItemDecoration(R.color.c_l_google, k.c(getContext(), 1), k.c(getContext(), 52), 0));
        if (this.f55396l0.getVisibility() == 0) {
            this.f55396l0.setOnTouchListener(new View.OnTouchListener() { // from class: e3.n0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f47364b.q0(view, motionEvent);
                }
            });
        }
        this.f55394j0.setOnClickListener(new View.OnClickListener() { // from class: e3.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47366b.r0(view);
            }
        });
        if (!m0()) {
            h3.f.a(this.f55393i0);
        }
        this.f55393i0.requestFocus();
        this.f55393i0.setActivated(true);
        this.f55393i0.performClick();
        this.f55393i0.addTextChangedListener(new a());
        this.f55393i0.setOnTouchListener(new View.OnTouchListener() { // from class: e3.p0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f47367b.s0(view, motionEvent);
            }
        });
        this.f55397m0.setOnClickListener(new View.OnClickListener() { // from class: e3.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47369b.t0(view);
            }
        });
        j0(8);
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.applyStatusBarMargin(this.f55401q0, k.c(getContext(), 10));
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void u(int i7) {
        d dVar = this.f55403s0;
        if (dVar != null) {
            dVar.f55413b.onItemClick(i7);
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void y() {
        super.y();
        l0(this.f55393i0);
        b3.a.r().p();
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void z() {
        super.z();
        b3.a.r().p();
        this.f55393i0 = null;
        Handler handler = this.f55405u0;
        if (handler != null) {
            handler.removeCallbacks(this.A0);
        }
        this.f55405u0 = null;
    }

    public MirrorSearchDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorSearchDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f55398n0 = new Date().getTime();
        this.f55399o0 = "";
        this.f55409y0 = new CopyOnWriteArrayList();
        this.f55410z0 = new b();
        this.A0 = new Runnable() { // from class: e3.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.f47370b.v0();
            }
        };
        this.B0 = 0L;
    }
}
