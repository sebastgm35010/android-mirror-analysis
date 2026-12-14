package v4;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.c0;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiBase;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.httpapi.api.ProductHttp;
import net.easyconn.carman.common.httpapi.request.ProductRequest;
import net.easyconn.carman.common.httpapi.response.ProductResponse;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.NormalWebView;
import net.easyconn.carman.i1;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.sdk_communication.b0;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.NotificationCreator;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import z2.t;

/* JADX INFO: loaded from: classes8.dex */
public class i extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayerStandardTitleView f60678b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private NormalWebView f60679f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f60680g0;

    class b implements c0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (i.this.f60679f0.canGoBack()) {
                i.this.f60679f0.goBack();
            } else {
                i.this.finish();
            }
        }
    }

    class c implements z2.h.c {
        c() {
        }

        @Override // z2.h.c
        public void a(boolean z6) {
            t.n();
        }

        @Override // z2.h.c
        public void b(boolean z6) {
            if (!z6) {
                t.n();
                v.e(R.string.load_failure_please_check_network);
            } else if (i.this.getContext() instanceof Activity) {
                L.d(i.this.TAG(), "pay on phone");
            } else {
                v.e(R.string.pay_on_phone);
            }
        }

        @Override // z2.h.c
        public void c(boolean z6) {
            if (z6) {
                return;
            }
            t.n();
            v.e(R.string.load_failure_please_check_network);
        }
    }

    class d implements HttpApiBase.JsonHttpResponseListener {
        d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            i.this.O();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ProductResponse productResponse, String str) {
            net.easyconn.carman.j.p(new Runnable() { // from class: v4.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f60686b.b();
                }
            });
        }

        @Override // net.easyconn.carman.common.httpapi.HttpApiBase.JsonHttpResponseListener
        public void onFailure(Throwable th, String str) {
            L.d("MemberCenterNewLayer", "cancelSubscription failed:" + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e extends net.easyconn.carman.common.k {
        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(boolean z6) {
            i.this.f60678b.setTitleTextVisible(z6);
        }

        private void c(int i7) {
            String str;
            i.this.f60680g0 = i7;
            if (i7 == 1) {
                str = "Spotify";
            } else if (i7 != 2) {
                str = i7 != 3 ? "" : "Spotify+MapBox+平行世界";
            } else {
                str = "Spotify+MapBox";
            }
            HashMap map = new HashMap();
            map.put("content", str);
            i1.onAction(NewMotion.VIP_CLICK.value, map);
        }

        @Override // net.easyconn.carman.common.k
        @JavascriptInterface
        public String getData(String str, String str2) {
            if (!TextUtils.equals(str, "carbitLinkGetUserInfo")) {
                return super.getData(str, str2);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("nickname", Accounts.getUserName(i.this.getContext()));
                jSONObject.put("mapbox", i.this.J(z2.m.c()));
                jSONObject.put("twinspace", i.this.J(y3.c.b()));
            } catch (Exception e7) {
                L.e(i.this.TAG(), e7);
            }
            L.d(i.this.TAG(), "getData: " + str + ", value: " + jSONObject);
            return jSONObject.toString();
        }

        @Override // net.easyconn.carman.common.k
        @JavascriptInterface
        public void setData(String str, String str2) {
            super.setData(str, str2);
            if (TextUtils.equals(str, "carbitlinkPlatformNotMatch")) {
                v.e(R.string.pay_platform_not_match);
            } else if (TextUtils.equals(str, "carbitlinkPageRedirect")) {
                final boolean z6 = !TextUtils.equals(str2, "pageIn");
                net.easyconn.carman.j.p(new Runnable() { // from class: v4.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60687b.b(z6);
                    }
                });
            }
        }

        @JavascriptInterface
        public void startPay(String str, String str2) {
            L.d(i.this.TAG(), "startPay: " + str + ", data: " + str2);
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                String strOptString = jSONObject.optString("product_id");
                String strOptString2 = jSONObject.optString("last_token");
                c(jSONObject.optInt(HttpConstants.LEVEL));
                i.this.I(strOptString, strOptString2);
            } catch (Exception e7) {
                L.e(i.this.TAG(), e7);
            }
        }

        /* synthetic */ e(i iVar, a aVar) {
            this();
        }
    }

    public static void E() {
        G(null);
    }

    public static void G(String str) {
        if (!NetUtils.isOpenNetWork(x.a())) {
            v.e(R.string.net_err_spotify);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TypedValues.TransitionType.S_FROM, str);
        net.easyconn.carman.common.base.mirror.h.f().b(new i(), bundle);
        i1.onAction(NewMotion.MEMBER_CENTER.value, str);
    }

    private void H() {
        ProductRequest productRequest = new ProductRequest();
        productRequest.setAction_name("cancel_subscription");
        ProductHttp productHttp = new ProductHttp();
        productHttp.setBody(productRequest);
        productHttp.setOnJsonHttpResponseListener(new d());
        productHttp.post();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str, String str2) {
        t.x();
        z2.h.k().u(new c());
        z2.h.k().t(getContext(), str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String J(boolean z6) {
        return z6 ? "1" : "0";
    }

    private String K() {
        return Config.get().getEnvironment().e();
    }

    private int L() {
        try {
            Context context = getContext();
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e7) {
            L.e("MemberCenterNewLayer", "Error getting version code" + e7);
            return NotificationCreator.NOTIFICATION_ID_EASYCONN;
        }
    }

    public static void M(Context context) {
        N(context, 0);
    }

    public static void N(Context context, int i7) {
        if (!NetUtils.isOpenNetWork(context)) {
            v.e(R.string.net_err_spotify);
            return;
        }
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO == null) {
            L.e("Login", "activity is null");
            return;
        }
        z2.l.f60872a = i7;
        z2.l.k(activityO);
        if (context instanceof Activity) {
            L.d("Login", "login on phone");
            return;
        }
        v.e(R.string.please_operation_phone);
        if (activityO instanceof BaseActivity) {
            ((BaseActivity) activityO).z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setTitle(R.string.cancel_subscription_title);
            mirrorStandardDialog.setContent(R.string.cancel_subscription_content);
            mirrorStandardDialog.setCenterEnterText(R.string.i_know);
            mirrorStandardDialog.setCanceledOnTouchOutside(false);
            mirrorStandardDialog.show();
        }
    }

    private void P() {
        String str;
        int i7 = this.f60680g0;
        if (i7 == 1) {
            str = "Spotify";
        } else if (i7 != 2) {
            str = i7 != 3 ? "" : "Spotify+MapBox+平行世界";
        } else {
            str = "Spotify+MapBox";
        }
        if (str.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("content", str);
        i1.onAction(NewMotion.VIP_PLAY_SUCCESS.value, map);
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "MemberCenterNewLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return getContext() instanceof BaseActivity ? R.id.mirror_map_container : R.id.mirror_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.system.R.layout.layer_member_center_new;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        if (!this.f60679f0.canGoBack()) {
            return super.onBackPressed();
        }
        this.f60679f0.goBack();
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        String str;
        super.onCreate(view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.f60678b = (LayerStandardTitleView) view.findViewById(net.easyconn.carman.system.R.id.title_view);
        if (getContext() instanceof BaseActivity) {
            TranslucentStatusUtil.applyStatusBarMargin(this.f60678b, 0);
        }
        ImageView imageView = (ImageView) view.findViewById(net.easyconn.carman.system.R.id.v_background_content);
        if (OrientationManager.get().isLand(getContext())) {
            imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_vip_img_horizontalbg);
            this.f60678b.setRightText(getContext().getString(R.string.welcome_user, Accounts.getUserName(getContext())));
        } else {
            imageView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.theme_ivi_vip_img_verticalbg);
        }
        this.f60679f0 = (NormalWebView) view.findViewById(net.easyconn.carman.system.R.id.web_view);
        if (b0.f0()) {
            str = (K() + "/carbitlink/overseafactory") + "?lang=" + HttpConstants.getLanguageSuffix(getContext());
        } else {
            str = (K() + "/carbitlink/oversea") + "?lang=" + HttpConstants.getLanguageSuffix(getContext()) + "&version_code=" + L();
        }
        L.d(TAG(), "url: " + str);
        this.f60679f0.loadUrl(str);
        this.f60679f0.addJavascriptInterface(new e(this, null), PalaceGridItemLocal.KEY_PHONE);
        this.f60679f0.setOnWebViewActionListener(new a());
        this.f60678b.setOnTitleBackClickListener(new b());
        H();
        y3.b.j();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, "event_pay_success")) {
            P();
            finish();
        } else if (TextUtils.equals(str, "http_token_error")) {
            finish();
        }
    }

    class a implements NormalWebView.d {
        a() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public boolean c(NormalWebView normalWebView, String str) {
            return false;
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void d(String str, String str2) {
            L.d(i.this.TAG(), "onPageFinished: " + str2);
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void b() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void a(String str) {
        }
    }
}
