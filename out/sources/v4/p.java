package v4;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.common.GoogleApiAvailability;
import java.io.File;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.LayerLargeTitleView;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.RoundImageView;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.GlideRoundImageViewTarget;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.RedDotManager;
import net.easyconn.carman.utils.RedDotStorage;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class p extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RoundImageView f60734b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f60735f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f60736g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private TextView f60737h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60738i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private TextView f60739j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f60740k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f60741l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private LinearLayout f60742m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private LinearLayout f60743n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private LinearLayout f60744o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private LinearLayout f60745p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private LinearLayout f60746q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private LinearLayout f60747r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private LinearLayout f60748s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private LinearLayout f60749t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ImageView f60750u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private LayerLargeTitleView f60751v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private RedDotManager.OnRedDotVisibilityListener f60752w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final net.easyconn.carman.common.view.f f60753x0 = new a();

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.item_anti_abnormal) {
                if (NetUtils.isOpenNetWork(p.this.getContext())) {
                    Bundle bundle = new Bundle();
                    bundle.putString(H5PersonalNormalWebCover.KEY_TITLE, "");
                    bundle.putBoolean("showLeftCancel", true);
                    bundle.putString("url", HttpConstants.getPreventErrorHelpPage(p.this.getContext()));
                    net.easyconn.carman.common.base.mirror.h.f().b(new v3.j(), bundle);
                } else {
                    v.e(net.easyconn.carman.common.R.string.network_close);
                }
                i1.onAction(NewMotion.ANTI_ABNORMAL_SETTING.value, "");
                return;
            }
            if (view.getId() == R.id.item_conn) {
                net.easyconn.carman.common.base.mirror.h.f().a(new d());
                return;
            }
            if (view.getId() == R.id.item_user_help) {
                if (!NetUtils.isOpenNetWork(p.this.getContext())) {
                    v.e(net.easyconn.carman.common.R.string.network_close);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("showLeftCancel", true);
                StringBuilder sb = new StringBuilder(HttpConstants.getHelpUrl());
                String str = File.separator;
                sb.append(str);
                sb.append(0);
                sb.append(str);
                sb.append(HttpConstants.getLanguageSuffix(p.this.getContext()));
                bundle2.putString("url", sb.toString());
                net.easyconn.carman.common.base.mirror.h.f().b(new v3.j(), bundle2);
                return;
            }
            if (view.getId() == R.id.item_contact_us) {
                net.easyconn.carman.common.base.mirror.h.f().a(new e());
                return;
            }
            if (view.getId() == R.id.item_about) {
                net.easyconn.carman.common.base.mirror.h.f().a(new v4.a());
                return;
            }
            if (view.getId() == R.id.user_area) {
                GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(p.this.getContext());
                if (TextUtils.isEmpty(SpUtil.getString(x.a(), "X-TOKEN", ""))) {
                    i.M(p.this.getContext());
                    return;
                } else {
                    net.easyconn.carman.common.base.mirror.h.f().a(new n());
                    return;
                }
            }
            if (view.getId() == R.id.item_vip) {
                if (Accounts.isLogin(p.this.getContext())) {
                    i.G("Setting");
                    return;
                } else {
                    i.N(p.this.getContext(), 3);
                    return;
                }
            }
            if (view.getId() == R.id.item_twin_space) {
                if (!Accounts.isLogin(x.a())) {
                    v.e(net.easyconn.carman.common.R.string.login_on_phone);
                    return;
                }
                Activity activityO = net.easyconn.carman.b.n().o();
                if (activityO instanceof BaseActivity) {
                    RedDotManager.getStorage().dismissTwinSpace();
                    ((BaseActivity) activityO).P0();
                }
            }
        }
    }

    class b implements RedDotManager.OnRedDotVisibilityListener {
        b() {
        }

        @Override // net.easyconn.carman.utils.RedDotManager.OnRedDotVisibilityListener
        public void onCheckVisibility(RedDotStorage redDotStorage) {
            if (redDotStorage.showTwinSpace()) {
                p.this.f60750u0.setVisibility(0);
            } else {
                p.this.f60750u0.setVisibility(8);
                RedDotManager.getInstance().removeOnRedDotVisibilityListener(this);
            }
        }
    }

    private void B() {
        if (!Config.isSdk()) {
            this.f60749t0.setVisibility(0);
            this.f60742m0.setVisibility(0);
            this.f60747r0.setVisibility(getContext() instanceof Activity ? 0 : 8);
            this.f60745p0.setVisibility(getContext() instanceof Activity ? 0 : 8);
            if (z2.m.c() || y3.c.b()) {
                this.f60743n0.setVisibility(0);
                return;
            } else {
                this.f60743n0.setVisibility(8);
                return;
            }
        }
        if (m2.e.h().x()) {
            this.f60749t0.setVisibility(0);
        } else {
            this.f60749t0.setVisibility(8);
        }
        if (m2.e.h().H()) {
            this.f60742m0.setVisibility(0);
        } else {
            this.f60742m0.setVisibility(8);
        }
        if (m2.e.h().T()) {
            this.f60747r0.setVisibility(0);
        } else {
            this.f60747r0.setVisibility(8);
        }
        if (m2.e.h().y()) {
            this.f60745p0.setVisibility(0);
        } else {
            this.f60745p0.setVisibility(8);
        }
        this.f60743n0.setVisibility(8);
    }

    private void D() {
        if (getContext() instanceof Activity) {
            this.f60744o0.setVisibility(8);
            return;
        }
        if (!b0.f0()) {
            this.f60744o0.setVisibility(8);
            return;
        }
        boolean zIsRomNotInstalled = VMBridge.getImpl().isRomNotInstalled();
        L.d(TAG(), "isRomNotInstalled=" + zIsRomNotInstalled);
        if (zIsRomNotInstalled) {
            this.f60744o0.setVisibility(8);
        } else {
            this.f60744o0.setVisibility(8);
        }
    }

    private void G() {
        String string = SpUtil.getString(x.a(), "X-TOKEN", "");
        String string2 = SpUtil.getString(getContext(), HttpConstants.AVATAR, "");
        if (TextUtils.isEmpty(string)) {
            this.f60735f0.setText(net.easyconn.carman.common.R.string.login_by_google);
            this.f60734b.setImageResource(net.easyconn.carman.theme.dark.R.drawable.unlog_default);
            return;
        }
        this.f60735f0.setText(SpUtil.getString(getContext(), HttpConstants.NICK_NAME, ""));
        if (TextUtils.isEmpty(string2)) {
            this.f60734b.setImageResource(net.easyconn.carman.theme.dark.R.drawable.general_icon_im_user_circle);
            return;
        }
        RequestOptions requestOptionsDiskCacheStrategy = new RequestOptions().error(net.easyconn.carman.theme.dark.R.drawable.unlog_default).diskCacheStrategy(DiskCacheStrategy.ALL);
        Glide.with(getContext().getApplicationContext()).asBitmap().load(string2).apply((BaseRequestOptions<?>) requestOptionsDiskCacheStrategy).into(new GlideRoundImageViewTarget(this.f60734b, (int) getContext().getResources().getDimension(net.easyconn.carman.common.R.dimen.x150), net.easyconn.carman.theme.dark.R.drawable.unlog_default));
    }

    private void y() {
        if (!(getContext() instanceof Activity) && RedDotManager.getStorage().showTwinSpace() && b0.f0()) {
            this.f60752w0 = new b();
            RedDotManager.getInstance().addOnRedDotVisibilityListener(this.f60752w0);
        }
    }

    private void z() {
        if (this.f60752w0 != null) {
            RedDotManager.getInstance().removeOnRedDotVisibilityListener(this.f60752w0);
        }
    }

    public String A() {
        return SpUtil.getString(x.a(), HttpConstants.NICK_NAME, "");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "SettingLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return R.layout.layer_settings;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60751v0 = (LayerLargeTitleView) view.findViewById(R.id.title_view);
        this.f60734b = (RoundImageView) view.findViewById(R.id.iv_user_icon);
        this.f60735f0 = (TextView) view.findViewById(R.id.user_name);
        view.findViewById(R.id.user_area).setOnClickListener(this.f60753x0);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.item_vip);
        this.f60743n0 = linearLayout;
        linearLayout.setOnClickListener(this.f60753x0);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.item_twin_space);
        this.f60744o0 = linearLayout2;
        linearLayout2.setOnClickListener(this.f60753x0);
        this.f60750u0 = (ImageView) view.findViewById(R.id.twin_space_red_dot);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.item_anti_abnormal);
        this.f60745p0 = linearLayout3;
        linearLayout3.setOnClickListener(this.f60753x0);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R.id.item_conn);
        this.f60746q0 = linearLayout4;
        linearLayout4.setOnClickListener(this.f60753x0);
        this.f60746q0.setVisibility(getContext() instanceof Activity ? 0 : 8);
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R.id.item_user_help);
        this.f60747r0 = linearLayout5;
        linearLayout5.setOnClickListener(this.f60753x0);
        LinearLayout linearLayout6 = (LinearLayout) view.findViewById(R.id.item_contact_us);
        this.f60748s0 = linearLayout6;
        linearLayout6.setOnClickListener(this.f60753x0);
        LinearLayout linearLayout7 = (LinearLayout) view.findViewById(R.id.item_about);
        this.f60749t0 = linearLayout7;
        linearLayout7.setOnClickListener(this.f60753x0);
        this.f60742m0 = (LinearLayout) view.findViewById(R.id.user_area);
        this.f60736g0 = (TextView) view.findViewById(R.id.vip);
        this.f60737h0 = (TextView) view.findViewById(R.id.anti_abnormal);
        this.f60738i0 = (TextView) view.findViewById(R.id.conn);
        this.f60739j0 = (TextView) view.findViewById(R.id.user_help);
        this.f60740k0 = (TextView) view.findViewById(R.id.contact_us);
        this.f60741l0 = (TextView) view.findViewById(R.id.about);
        G();
        B();
        if (m2.e.h().L()) {
            this.f60751v0.setTitleOpenDebugLayer(true);
        }
        EventBus.getDefault().register(this);
        OutlineProvider.clipRoundRect(view.findViewById(R.id.cl_root), net.easyconn.carman.theme.dark.R.dimen.r_3);
        y();
        E();
        D();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        z();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "http_login_success_vip_info")) {
            this.f60735f0.setText(A());
        } else if (TextUtils.equals(str, "http_token_error")) {
            this.f60735f0.setText(net.easyconn.carman.common.R.string.login_by_google);
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public void onLayerResult(int i7, int i8, Bundle bundle) {
        super.onLayerResult(i7, i8, bundle);
        if (i8 == -1 && i7 == 114) {
            G();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        G();
    }

    private void E() {
    }
}
