package net.easyconn.carman.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.view.NormalWebviewFragment;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.hud.fragment.VANFragment;
import net.easyconn.carman.meter.httpapi.mode.MotorCustomerInfo;
import net.easyconn.carman.meter.httpapi.response.MotorCustomMadeResponse;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes8.dex */
public class HomeTopButtonLinearLayout extends ConstraintLayout implements m3.a.b {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final String f57896p0 = "HomeTopButtonLinearLayout";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f57897b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f57898f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f57899g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private LinearLayout f57900h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LinearLayout f57901i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private LinearLayout f57902j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private LinearLayout f57903k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f57904l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f57905m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f57906n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private net.easyconn.carman.common.view.f f57907o0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_beloved_car) {
                HomeTopButtonLinearLayout.this.u();
            } else if (id == R.id.btn_hunt_car) {
                HomeTopButtonLinearLayout.this.v();
            } else if (id == R.id.btn_store) {
                HomeTopButtonLinearLayout.this.B();
            }
        }
    }

    public HomeTopButtonLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57906n0 = "http://www.ypstech.com/";
        this.f57907o0 = new a();
        w(context);
    }

    private Bitmap A() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), net.easyconn.carman.theme.dark.R.drawable.moto_home_top_engine);
        float width = bitmapDecodeResource.getWidth();
        float height = bitmapDecodeResource.getHeight();
        int iC = net.easyconn.carman.common.l.c();
        return Bitmap.createScaledBitmap(bitmapDecodeResource, iC, (int) ((iC * height) / width), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        NormalWebviewFragment normalWebviewFragment = new NormalWebviewFragment();
        Bundle bundle = new Bundle();
        bundle.putString(H5PersonalNormalWebCover.KEY_TITLE, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        bundle.putString("url", this.f57906n0);
        bundle.putBoolean("isChangeTitle", true);
        normalWebviewFragment.setArguments(bundle);
        ((BaseActivity) this.f57897b).S(normalWebviewFragment, true, bundle);
    }

    private void C(MotorCustomMadeResponse motorCustomMadeResponse) {
        final MotorCustomerInfo customer_info = motorCustomMadeResponse.getCustomer_info();
        if (customer_info == null) {
            this.f57899g0.setImageBitmap(A());
            return;
        }
        if (TextUtils.isEmpty(customer_info.getIndex_banner())) {
            this.f57899g0.setImageBitmap(A());
        } else {
            final String index_banner = motorCustomMadeResponse.getCustomer_info().getIndex_banner();
            final RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().fitCenter().centerCrop().placeholder(net.easyconn.carman.theme.dark.R.drawable.moto_home_top_engine).error(net.easyconn.carman.theme.dark.R.drawable.moto_home_top_engine).diskCacheStrategy(DiskCacheStrategy.ALL);
            this.f57899g0.post(new Runnable() { // from class: net.easyconn.carman.view.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58352b.y(index_banner, requestOptionsDiskCacheStrategy);
                }
            });
        }
        if (TextUtils.isEmpty(customer_info.getMall_url())) {
            L.w(f57896p0, "mall url is null");
        } else {
            this.f57906n0 = customer_info.getMall_url();
        }
        this.f57901i0.post(new Runnable() { // from class: net.easyconn.carman.view.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f58357b.z(customer_info);
            }
        });
    }

    private void getMotorCustom() {
        if (Config.isMotoEasyride()) {
            this.f57901i0.setVisibility(8);
            this.f57900h0.setVisibility(8);
            this.f57902j0.setVisibility(8);
            this.f57903k0.setVisibility(8);
            this.f57899g0.setImageBitmap(A());
            return;
        }
        MotorCustomMadeResponse motorCustomMadeResponseI = w3.c.h().i();
        if (motorCustomMadeResponseI != null) {
            C(motorCustomMadeResponseI);
        } else {
            this.f57899g0.setImageBitmap(A());
        }
        w3.c.h().o(new w3.c.b() { // from class: net.easyconn.carman.view.o
            @Override // w3.c.b
            public final void a() {
                this.f58348a.x();
            }
        });
    }

    private void getWeatherLive() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        if (this.f57897b instanceof BaseActivity) {
            MotorCustomMadeResponse motorCustomMadeResponseI = w3.c.h().i();
            MotorCustomerInfo customer_info = motorCustomMadeResponseI == null ? null : motorCustomMadeResponseI.getCustomer_info();
            if (customer_info == null || TextUtils.isEmpty(customer_info.getCar_brand()) || TextUtils.isEmpty(customer_info.getCar_model())) {
                HomeTitleView.toQrScanView(this.f57897b);
            } else {
                ((BaseActivity) this.f57897b).R(new VANFragment(), true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
    }

    private void w(Context context) {
        this.f57897b = context;
        View.inflate(context, Config.isMoto() ? R.layout.layout_home_top_button_motofun : R.layout.layout_home_top_button_easyride, this);
        this.f57898f0 = (TextView) findViewById(R.id.tv_weather);
        this.f57899g0 = (ImageView) findViewById(R.id.iv_top_engine);
        this.f57901i0 = (LinearLayout) findViewById(R.id.btn_beloved_car);
        this.f57900h0 = (LinearLayout) findViewById(R.id.btn_hunt_car);
        this.f57902j0 = (LinearLayout) findViewById(R.id.ll_weather);
        this.f57903k0 = (LinearLayout) findViewById(R.id.btn_store);
        this.f57901i0.setOnClickListener(this.f57907o0);
        this.f57900h0.setOnClickListener(this.f57907o0);
        this.f57904l0 = (TextView) findViewById(R.id.tv_speed);
        this.f57905m0 = (TextView) findViewById(R.id.tv_oil);
        findViewById(R.id.btn_store).setOnClickListener(this.f57907o0);
        getWeatherLive();
        getMotorCustom();
        m3.a.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        MotorCustomMadeResponse motorCustomMadeResponseI = w3.c.h().i();
        if (motorCustomMadeResponseI != null) {
            C(motorCustomMadeResponseI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(String str, RequestOptions requestOptions) {
        Glide.with(this).load(str).apply((BaseRequestOptions<?>) requestOptions).into(this.f57899g0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(MotorCustomerInfo motorCustomerInfo) {
        if (!"1".equals(motorCustomerInfo.getMotor_switch())) {
            this.f57901i0.setVisibility(8);
        }
        if ("1".equals(motorCustomerInfo.getSearch_switch())) {
            return;
        }
        this.f57900h0.setVisibility(8);
    }

    public HomeTopButtonLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f57906n0 = "http://www.ypstech.com/";
        this.f57907o0 = new a();
        w(context);
    }
}
