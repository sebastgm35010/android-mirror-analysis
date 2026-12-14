package v3;

import android.app.Activity;
import android.content.Intent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.SPUtils;
import java.util.ArrayList;
import java.util.Iterator;
import net.easyconn.carman.mirror.LayerBorwseTitleView;
import net.easyconn.carman.t2;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.PermissionCheck;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SettingsCompat;
import net.easyconn.carman.utils.WebViewCaseUtils;
import net.easyconn.carman.view.BrowserWebViewActivity;
import net.easyconn.carman.view.WebViewContainer;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public class b1 extends net.easyconn.carman.common.base.mirror.b implements u3.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f60358b = "WebViewLayer";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LinearLayout f60359f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private LinearLayout f60360g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ConstraintLayout f60361h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f60362i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ConstraintLayout f60363j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private WebViewContainer f60364k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f60365l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private WebView f60366m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private LayerBorwseTitleView f60367n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private ImageView f60368o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private ImageView f60369p0;

    class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f60370b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ boolean f60371f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ boolean f60372g0;

        a(float f7, boolean z6, boolean z7) {
            this.f60370b = f7;
            this.f60371f0 = z6;
            this.f60372g0 = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            b1.this.f60362i0.setText(((int) (this.f60370b * 10.0f)) + "%");
            if (this.f60371f0) {
                b1.this.f60368o0.setImageResource(R.drawable.theme_ivi_common_title_ic_enlarge);
            } else {
                b1.this.f60368o0.setImageResource(R.drawable.theme_ivi_common_title_ic_enlarge_invalid);
            }
            if (this.f60372g0) {
                b1.this.f60369p0.setImageResource(R.drawable.theme_ivi_common_title_ic_reduce);
            } else {
                b1.this.f60369p0.setImageResource(R.drawable.theme_ivi_common_title_ic_reduce_invalid);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            float newScale = WebViewCaseUtils.getInstance().getNewScale() + 1.0f;
            WebView webView = b1.this.f60364k0.getWebView();
            if (webView != null) {
                webView.setInitialScale((int) (newScale * 100.0f));
            }
        }
    }

    class c implements net.easyconn.carman.common.base.mirror.e0 {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.e0
        public void a() {
            if (b1.this.f60366m0.canGoForward()) {
                b1.this.f60366m0.goForward();
            }
        }
    }

    class d extends net.easyconn.carman.common.view.f {
        d() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            float newScale = WebViewCaseUtils.getInstance().getNewScale() - 1.0f;
            WebView webView = b1.this.f60364k0.getWebView();
            if (webView != null) {
                webView.setInitialScale((int) (newScale * 100.0f));
            }
        }
    }

    class e implements net.easyconn.carman.common.base.mirror.g0 {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(boolean z6) {
            L.d("WebViewLayer", "topClick: isRequestOk=" + z6);
            if (z6) {
                b1.this.O();
            }
        }

        @Override // net.easyconn.carman.common.base.mirror.g0
        public void a() {
            boolean zQ = net.easyconn.carman.b.n().q();
            boolean zHasSystemAlertWindowPermission = SettingsCompat.hasSystemAlertWindowPermission(b1.this.getContext());
            L.d("WebViewLayer", "topClick: isForeground:" + zQ + ", hasSystemAlertWindowPermission:" + zHasSystemAlertWindowPermission);
            if (zHasSystemAlertWindowPermission) {
                b1.this.O();
                return;
            }
            ArrayList arrayList = new ArrayList();
            net.easyconn.carman.permission.e eVarD = net.easyconn.carman.permission.f.d(b1.this.getContext(), 17);
            if (eVarD.f() != net.easyconn.carman.permission.e.a.STATE_GRANT) {
                arrayList.add(eVarD);
            }
            PermissionCheck.checkEasyConnPermissions(arrayList, new PermissionCheck.RequestResultListener() { // from class: v3.c1
                @Override // net.easyconn.carman.utils.PermissionCheck.RequestResultListener
                public final void onResult(boolean z6) {
                    this.f60394b.c(z6);
                }
            });
        }
    }

    class f implements net.easyconn.carman.common.base.mirror.c0 {
        f() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (b1.this.f60366m0 != null) {
                if (b1.this.f60366m0.canGoBack()) {
                    b1.this.f60366m0.goBack();
                    return;
                }
                if (t2.b().d() != null) {
                    Iterator it = t2.b().d().iterator();
                    while (it.hasNext()) {
                        ((u3.g) it.next()).q();
                    }
                }
                b1.this.finish();
            }
        }
    }

    class g implements net.easyconn.carman.common.base.mirror.d0 {
        g() {
        }

        @Override // net.easyconn.carman.common.base.mirror.d0
        public void a() {
            if (b1.this.f60365l0) {
                b1.this.f60365l0 = false;
                b1.this.f60364k0.deleteWebViewInfo();
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.cancel_favorite);
            } else {
                b1.this.f60365l0 = true;
                b1.this.f60364k0.saveWebViewInfo();
                net.easyconn.carman.common.base.mirror.v.e(net.easyconn.carman.common.R.string.success_favorite);
            }
            b1.this.f60367n0.y(b1.this.f60365l0);
        }
    }

    class h implements net.easyconn.carman.common.base.mirror.f0 {
        h() {
        }

        @Override // net.easyconn.carman.common.base.mirror.f0
        public void a() {
            if (t2.b().d() != null) {
                Iterator it = t2.b().d().iterator();
                while (it.hasNext()) {
                    ((u3.g) it.next()).q();
                }
            }
            b1.this.finish();
        }
    }

    class i implements net.easyconn.carman.common.base.mirror.h0 {
        i() {
        }

        @Override // net.easyconn.carman.common.base.mirror.h0
        public void a() {
            if (b1.this.f60361h0 != null) {
                if (b1.this.f60361h0.getVisibility() == 0) {
                    b1.this.f60361h0.setVisibility(8);
                    return;
                }
                b1.this.f60361h0.setVisibility(0);
                b1.this.f60362i0.setText(((int) (WebViewCaseUtils.getInstance().getNewScale() * 10.0f)) + "%");
            }
        }
    }

    class j implements View.OnTouchListener {
        j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (b1.this.f60361h0 != null && b1.this.f60361h0.getVisibility() == 0) {
                b1.this.f60361h0.setVisibility(8);
            }
            WebView webView = b1.this.f60364k0.getWebView();
            if (webView == null) {
                return false;
            }
            webView.setFocusable(true);
            webView.requestFocus();
            webView.setFocusableInTouchMode(true);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        this.f60360g0.removeAllViews();
        this.f60360g0.setVisibility(8);
        this.f60359f0.setVisibility(0);
        this.f60367n0.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        this.f60360g0.removeAllViews();
        this.f60360g0.addView(view, new FrameLayout.LayoutParams(-1, -1));
        this.f60360g0.setVisibility(0);
        this.f60359f0.setVisibility(8);
        this.f60367n0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        if (ScreenBrightnessUtils.isScreenOffOrLocked()) {
            net.easyconn.carman.common.base.mirror.v.h(getContext(), l2.f0.a());
            return;
        }
        this.f60359f0.removeView(this.f60364k0);
        P();
        Activity activityO = net.easyconn.carman.b.n().o();
        Intent intent = new Intent(getContext(), (Class<?>) BrowserWebViewActivity.class);
        intent.setFlags(268435456);
        intent.putExtra("come_from", "WebViewLayer");
        if (activityO != null) {
            activityO.startActivity(intent);
        }
        EventBus.getDefault().post("event_car_info_browser_keyboard");
    }

    private void P() {
        WebView webView = this.f60366m0;
        if (webView != null) {
            webView.onPause();
            this.f60366m0.pauseTimers();
        }
    }

    private void Q() {
        WebView webView = this.f60366m0;
        if (webView != null) {
            webView.onResume();
            this.f60366m0.resumeTimers();
        }
    }

    public void N() {
        WebViewContainer webViewContainer = this.f60364k0;
        if (webViewContainer != null) {
            webViewContainer.onThemeChanged();
        }
        this.f60362i0.setTextColor(getContext().getColor(R.color.c_t1));
        this.f60367n0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage);
        this.f60367n0.setIv_backImage(R.drawable.theme_ivi_common_title_ic_web_back);
        this.f60361h0.setBackgroundColor(getContext().getColor(R.color.c_popup_bg));
        this.f60368o0.setImageResource(R.drawable.theme_ivi_common_title_ic_enlarge);
        this.f60369p0.setImageResource(R.drawable.theme_ivi_common_title_ic_reduce);
        l();
        OutlineProvider.clipRoundRect((View) this.f60361h0, R.dimen.r_3);
        u3.e eVarC = t2.b().c();
        if (eVarC != null) {
            eVarC.e();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "WebViewLayer";
    }

    @Override // u3.g
    public void a(final View view, WebChromeClient.CustomViewCallback customViewCallback) {
        L.d("WebViewLayer", "onShowCustomView");
        this.f60360g0.post(new Runnable() { // from class: v3.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.f60354b.M(view);
            }
        });
    }

    @Override // u3.g
    public void b() {
        L.d("WebViewLayer", "onHideCustomView");
        this.f60360g0.post(new Runnable() { // from class: v3.z0
            @Override // java.lang.Runnable
            public final void run() {
                this.f60623b.L();
            }
        });
    }

    @Override // u3.g
    public void e(float f7, float f8, boolean z6, boolean z7) {
        this.f60362i0.post(new a(f8, z6, z7));
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_webview1;
    }

    @Override // u3.g
    public void k() {
        L.d("WebViewLayer", "onCardClick");
        LinearLayout linearLayout = this.f60359f0;
        if (linearLayout != null) {
            linearLayout.removeView(this.f60364k0);
        }
        P();
    }

    @Override // u3.g
    public void l() {
        L.d("WebViewLayer", "onWebPageChange");
        super.l();
        WebViewContainer webViewContainer = this.f60364k0;
        if (webViewContainer != null) {
            this.f60365l0 = webViewContainer.isCollected();
        }
        LayerBorwseTitleView layerBorwseTitleView = this.f60367n0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.y(this.f60365l0);
            WebView webView = this.f60366m0;
            if (webView != null) {
                if (webView.canGoForward()) {
                    this.f60367n0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward);
                } else {
                    this.f60367n0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
                }
                this.f60367n0.setInputTextHint(l2.k.f().h());
            }
        }
    }

    @Override // u3.g
    public void n() {
        L.d("WebViewLayer", "onFinishLayer");
        finish();
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f60363j0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.cl_root);
        this.f60362i0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_scale);
        ImageView imageView = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_add);
        this.f60368o0 = imageView;
        imageView.setOnClickListener(new b());
        LayerBorwseTitleView layerBorwseTitleView = (LayerBorwseTitleView) view.findViewById(net.easyconn.carman.ec.R.id.ly_title);
        this.f60367n0 = layerBorwseTitleView;
        layerBorwseTitleView.x(true);
        this.f60367n0.setTitleForwardClickListener(new c());
        this.f60360g0 = (LinearLayout) view.findViewById(net.easyconn.carman.ec.R.id.mirror_full_container_web);
        ImageView imageView2 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_red);
        this.f60369p0 = imageView2;
        imageView2.setOnClickListener(new d());
        this.f60361h0 = (ConstraintLayout) view.findViewById(net.easyconn.carman.ec.R.id.ct_layout);
        this.f60367n0.setTitleKeyBoardClickListener(new e());
        this.f60367n0.setTitleBackClickListener(new f());
        this.f60367n0.setTitleCollectClickListener(new g());
        this.f60367n0.setTitleHomePageClickListener(new h());
        this.f60367n0.setTitleResolutionClickListener(new i());
        this.f60361h0.bringToFront();
        this.f60359f0 = (LinearLayout) view.findViewById(net.easyconn.carman.ec.R.id.wb_contain);
        this.f60364k0 = new WebViewContainer(getContext());
        this.f60359f0.addView(this.f60364k0, new FrameLayout.LayoutParams(-1, -1));
        this.f60366m0 = this.f60364k0.getWebView();
        t2.b().l(this.f60364k0);
        t2.b().j(this);
        WebView webView = this.f60366m0;
        if (webView != null) {
            webView.setOnTouchListener(new j());
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        if (this.f60365l0) {
            WebViewCaseUtils.getInstance().setWebScale(this.f60366m0.getUrl(), (int) (WebViewCaseUtils.getInstance().getNewScale() * 100.0f));
        }
        this.f60368o0.setOnClickListener(null);
        this.f60369p0.setOnClickListener(null);
        t2.b().k(null);
        t2.b().l(null);
        l2.k.f().l();
        WebViewCaseUtils.getInstance().setNewScale(1.0f);
        WebViewContainer webViewContainer = this.f60364k0;
        if (webViewContainer != null) {
            webViewContainer.releaseWebView();
            this.f60364k0 = null;
        }
        LayerBorwseTitleView layerBorwseTitleView = this.f60367n0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.u();
            this.f60367n0 = null;
        }
        t2.b().g(this);
        SPUtils.getInstance().put("is_white_application", false);
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public void onPause() {
        super.onPause();
        P();
        t2.b().g(this);
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onResume() {
        super.onResume();
        N();
        WebView webView = this.f60366m0;
        if (webView != null) {
            String url = webView.getUrl();
            int webScale = WebViewCaseUtils.getInstance().getWebScale(url);
            this.f60366m0.setInitialScale(1);
            if (webScale != 100) {
                this.f60366m0.setInitialScale(webScale);
            }
            L.d("WebViewLayer", "mScale:" + webScale + "   ,url:" + url);
            SPUtils.getInstance().put("is_white_application", WebViewCaseUtils.isMvWebView(url) ^ true);
        }
        Q();
        t2.b().j(this);
    }

    @Override // u3.g
    public void q() {
        if (this.f60359f0 == null || t2.b().f() == null) {
            return;
        }
        L.d("WebViewLayer", "onLifeCycleDestroy");
        this.f60359f0.removeAllViews();
        this.f60359f0.addView(t2.b().f());
        Q();
        EventBus.getDefault().post("event_car_info_browser_keyboard_cancel");
    }
}
