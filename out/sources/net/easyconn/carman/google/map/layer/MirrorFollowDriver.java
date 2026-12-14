package net.easyconn.carman.google.map.layer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import net.easyconn.carman.google.map.R;
import net.easyconn.carman.google.map.base.BaseFloatChildView;
import net.easyconn.carman.google.map.layer.MirrorFollowDriver;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.LocationUtils;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorFollowDriver extends BaseFloatChildView {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private LinearLayout f55335i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f55336j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ImageView f55337k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private ImageView f55338l0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MirrorFollowDriver.this.M((f3.b.f47496s + 1) % 2);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            MirrorFollowDriver.this.M(f3.b.f47496s);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MirrorFollowDriver.this.f55323b.h() == null) {
                return;
            }
            MirrorFollowDriver.this.f55338l0.postDelayed(new Runnable() { // from class: net.easyconn.carman.google.map.layer.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55435b.b();
                }
            }, 100L);
        }
    }

    public MirrorFollowDriver(Context context) {
        this(context, null);
    }

    private void L() {
        if (this.f55323b.h() != null) {
            this.f55323b.h().setOnCameraMoveStartedListener(new GoogleMap.OnCameraMoveStartedListener() { // from class: e3.e
                @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveStartedListener
                public final void onCameraMoveStarted(int i7) {
                    this.f47346a.N(i7);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(int i7) {
        ImageView imageView;
        Context context;
        int i8;
        f3.b.f47496s = i7;
        if (this.f55323b.h() == null) {
            return;
        }
        if (i7 != 0) {
            if (1 == i7) {
                this.f55323b.h().followMyLocation(2, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
                imageView = this.f55336j0;
                context = getContext();
                i8 = R.drawable.theme_ivi_googlemap_ic_compass;
            }
            f3.b.j().r(f3.b.f47496s);
            this.f55338l0.setEnabled(false);
        }
        this.f55323b.h().followMyLocation(1, FollowMyLocationOptions.builder().setZoomLevel(16.0f).build());
        imageView = this.f55336j0;
        context = getContext();
        i8 = R.drawable.theme_ivi_googlemap_ic_northup;
        imageView.setImageDrawable(context.getDrawable(i8));
        f3.b.j().r(f3.b.f47496s);
        this.f55338l0.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(int i7) {
        L.d("MirrorFollowDriver", "onCameraMoveStarted:" + i7);
        if (i7 != 2) {
            this.f55338l0.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(View view) {
        b3.a.r().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P() {
        this.f55323b.e(new MirrorSearchDriver(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(View view) {
        if (b3.a.r().m()) {
            b3.a.r().q(new b3.f() { // from class: e3.f
                @Override // b3.f
                public final void a() {
                    this.f47348a.P();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(View view) {
        this.f55323b.e(new MirrorSetDriver(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        L();
        M(f3.b.f47496s);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void A() {
        super.A();
        GoogleMap googleMap = this.f55326h0;
        if (googleMap != null) {
            googleMap.clear();
            this.f55326h0.setPadding(0, 0, 0, 0);
        }
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public String C() {
        return "MirrorFollowDriver";
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public int getLayoutId() {
        if (getContext() instanceof Activity) {
            return R.layout.google_follow_view;
        }
        return (b3.a.r().k(getContext()) || h3.e.g()) ? R.layout.google_follow_land_view : R.layout.google_follow_view;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void q(Context context) {
        this.f55335i0 = (LinearLayout) findViewById(R.id.ll_bg);
        if (getContext() instanceof Activity) {
            TranslucentStatusUtil.applyStatusBarMargin(this, 0);
        }
        ImageView imageView = (ImageView) findViewById(R.id.iv_home);
        this.f55337k0 = imageView;
        if (imageView != null) {
            if (f3.b.f47493p) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            this.f55337k0.setOnClickListener(new View.OnClickListener() { // from class: e3.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MirrorFollowDriver.O(view);
                }
            });
        }
        this.f55335i0.setOnClickListener(new View.OnClickListener() { // from class: e3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47340b.Q(view);
            }
        });
        ImageView imageView2 = (ImageView) findViewById(R.id.iv_direction);
        this.f55336j0 = imageView2;
        imageView2.setOnClickListener(new a());
        ImageView imageView3 = (ImageView) findViewById(R.id.iv_location);
        this.f55338l0 = imageView3;
        imageView3.setOnClickListener(new b());
        findViewById(R.id.iv_set).setVisibility(h3.i.f47803a.j() ? 0 : 8);
        findViewById(R.id.iv_set).setOnClickListener(new View.OnClickListener() { // from class: e3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f47342b.R(view);
            }
        });
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void s(Bundle bundle) {
        super.s(bundle);
        if (!NetUtils.isOpenNetWork(getContext())) {
            b3.a.r().showToast(getContext().getString(R.string.stander_network_avoid));
            return;
        }
        if (!LocationUtils.isLocationEnabled(this.f55324f0)) {
            b3.a.r().showToast(getContext().getString(R.string.please_enable_location));
        }
        L.d("MirrorFollowDriver", "onAdded this.presenter1 = " + this.f55323b);
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public boolean t() {
        BaseFloatChildView baseFloatChildViewJ = this.f55323b.j();
        if (baseFloatChildViewJ == null) {
            return false;
        }
        if (!(baseFloatChildViewJ instanceof MirrorFollowDriver)) {
            return baseFloatChildViewJ.t();
        }
        b3.a.r().c(b3.a.f1712c);
        return false;
    }

    @Override // net.easyconn.carman.google.map.base.BaseFloatChildView
    public void v() {
        super.v();
        h3.b.i(new Runnable() { // from class: e3.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f47335b.S();
            }
        });
    }

    public MirrorFollowDriver(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MirrorFollowDriver(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
