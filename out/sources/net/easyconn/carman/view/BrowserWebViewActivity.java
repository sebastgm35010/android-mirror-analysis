package net.easyconn.carman.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.mirror.LayerBorwseTitleView;
import net.easyconn.carman.music.MusicPlayerStatusManager;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes8.dex */
public class BrowserWebViewActivity extends FragmentActivity implements u3.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinearLayout f57833b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LinearLayout f57834f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ConstraintLayout f57835g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private EditText f57836h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private v3.b1 f57837i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f57838j0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private boolean f57839k0 = false;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private LayerBorwseTitleView f57840l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Button f57841m0;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BrowserWebViewActivity.s(BrowserWebViewActivity.this);
            EditText editText = (EditText) view;
            if (BrowserWebViewActivity.this.f57838j0 % 2 == 0) {
                editText.setSelection(0, editText.getText().length());
            } else {
                editText.setSelection(editText.getText().length());
            }
        }
    }

    class b implements net.easyconn.carman.common.base.mirror.e0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.e0
        public void a() {
            WebView webView;
            if (net.easyconn.carman.t2.b().f() == null || (webView = net.easyconn.carman.t2.b().f().getWebView()) == null || !webView.canGoForward()) {
                return;
            }
            webView.goForward();
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            BrowserWebViewActivity.this.f57833b.removeView(net.easyconn.carman.t2.b().f());
            BrowserWebViewActivity.this.A();
            if (BrowserWebViewActivity.this.f57836h0.getText().toString().trim().isEmpty() || BrowserWebViewActivity.this.f57836h0.getText().toString().trim().equals(l2.k.f().h())) {
                BrowserWebViewActivity.this.finish();
                return;
            }
            Bundle bundle = new Bundle();
            try {
                String strTrim = "https://www.google.co.uk/search?q=" + URLEncoder.encode(BrowserWebViewActivity.this.f57836h0.getText().toString().trim(), "UTF-8");
                if (BrowserWebViewActivity.this.f57836h0.getText().toString().trim().startsWith("http")) {
                    strTrim = BrowserWebViewActivity.this.f57836h0.getText().toString().trim();
                }
                bundle.putString("url", strTrim);
                net.easyconn.carman.t2.b().k(strTrim);
                if (net.easyconn.carman.t2.b().f() == null && BrowserWebViewActivity.this.f57837i0 == null) {
                    BrowserWebViewActivity.this.f57837i0 = new v3.b1();
                    net.easyconn.carman.common.base.mirror.h.f().b(BrowserWebViewActivity.this.f57837i0, bundle);
                    if (net.easyconn.carman.t2.b().c() != null) {
                        Iterator it = net.easyconn.carman.t2.b().d().iterator();
                        while (it.hasNext()) {
                            ((u3.g) it.next()).k();
                        }
                        net.easyconn.carman.t2.b().c().c(false);
                    }
                    net.easyconn.carman.i1.onAction(h2.a.BROWSE_OPEN_APP, strTrim);
                    net.easyconn.carman.sdk_communication.h0.k(net.easyconn.carman.common.base.x.a()).m().C0("start browse web", MusicPlayerStatusManager.isOriginalPlaying());
                } else if (net.easyconn.carman.t2.b().f() != null) {
                    net.easyconn.carman.t2.b().f().getWebView().loadUrl(strTrim);
                }
                BrowserWebViewActivity.this.finish();
            } catch (UnsupportedEncodingException e7) {
                throw new RuntimeException(e7);
            }
        }
    }

    class d implements net.easyconn.carman.common.base.mirror.c0 {
        d() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (net.easyconn.carman.t2.b().f() == null) {
                if (net.easyconn.carman.t2.b().a() != null) {
                    BrowserWebViewActivity.this.finish();
                }
            } else {
                if (net.easyconn.carman.t2.b().f().getWebView().canGoBack()) {
                    net.easyconn.carman.t2.b().f().getWebView().goBack();
                    return;
                }
                for (u3.g gVar : net.easyconn.carman.t2.b().d()) {
                    gVar.n();
                    gVar.k();
                }
                BrowserWebViewActivity.this.c(true);
            }
        }
    }

    class e implements net.easyconn.carman.common.base.mirror.f0 {
        e() {
        }

        @Override // net.easyconn.carman.common.base.mirror.f0
        public void a() {
            for (u3.g gVar : net.easyconn.carman.t2.b().d()) {
                gVar.n();
                gVar.k();
            }
            BrowserWebViewActivity.this.c(true);
            BrowserWebViewActivity.this.f57836h0.setText((CharSequence) null);
            BrowserWebViewActivity.this.f57836h0.setTextColor(BrowserWebViewActivity.this.getColor(R.color.c_t2));
            BrowserWebViewActivity.this.f57836h0.setHintTextColor(BrowserWebViewActivity.this.getColor(R.color.c_t2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        WebView webView;
        WebViewContainer webViewContainerF = net.easyconn.carman.t2.b().f();
        if (webViewContainerF == null || (webView = webViewContainerF.getWebView()) == null) {
            return;
        }
        webView.onPause();
        webView.pauseTimers();
    }

    private void B() {
        WebView webView;
        WebViewContainer webViewContainerF = net.easyconn.carman.t2.b().f();
        if (webViewContainerF == null || (webView = webViewContainerF.getWebView()) == null) {
            return;
        }
        L.d("BrowserWebViewActivity", "webView.onResume()");
        webView.onResume();
        webView.resumeTimers();
    }

    static /* synthetic */ int s(BrowserWebViewActivity browserWebViewActivity) {
        int i7 = browserWebViewActivity.f57838j0;
        browserWebViewActivity.f57838j0 = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f57839k0 = false;
        this.f57841m0.setVisibility(0);
        this.f57834f0.removeAllViews();
        this.f57834f0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(View view) {
        this.f57839k0 = true;
        this.f57841m0.setVisibility(8);
        this.f57834f0.removeAllViews();
        this.f57834f0.addView(view, new LinearLayout.LayoutParams(-1, -1));
        this.f57834f0.setVisibility(0);
    }

    @Override // u3.e
    public void a(final View view, WebChromeClient.CustomViewCallback customViewCallback) {
        L.d("BrowserWebViewActivity", "onShowCustomView");
        this.f57834f0.post(new Runnable() { // from class: net.easyconn.carman.view.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f58266b.z(view);
            }
        });
    }

    @Override // u3.e
    public void b() {
        this.f57834f0.post(new Runnable() { // from class: net.easyconn.carman.view.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f58271b.y();
            }
        });
    }

    @Override // u3.e
    public void c(boolean z6) {
        this.f57833b.removeAllViews();
        if (z6) {
            this.f57836h0.setText((CharSequence) null);
            this.f57836h0.setTextColor(getColor(R.color.c_t2));
            this.f57836h0.setHintTextColor(getColor(R.color.c_t2));
            l2.k.f().j(null);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            if (net.easyconn.carman.t2.b().a() == null) {
                net.easyconn.carman.t2.b().h(new BrowserViewContainer(this));
            }
            this.f57833b.addView(net.easyconn.carman.t2.b().a(), layoutParams);
            this.f57840l0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
            this.f57840l0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage_invalid);
        } else if (net.easyconn.carman.t2.b().f() != null) {
            this.f57833b.addView(net.easyconn.carman.t2.b().f());
            B();
            net.easyconn.carman.t2.b().f().requestFocus();
        } else {
            L.e("BrowserWebViewActivity", "getWebViewContainer() is null");
        }
        this.f57840l0.setIv_backImage(R.drawable.theme_ivi_common_title_ic_web_back);
    }

    @Override // u3.e
    public void d() {
        if (this.f57839k0 && net.easyconn.carman.t2.b().f() != null) {
            net.easyconn.carman.t2.b().f().getWebView().loadUrl("javascript:document.exitFullscreen()");
        }
        finish();
    }

    @Override // u3.e
    public void e() {
        WebViewContainer webViewContainerF = net.easyconn.carman.t2.b().f();
        if (webViewContainerF != null) {
            WebView webView = webViewContainerF.getWebView();
            webView.requestFocus();
            if (this.f57840l0 != null) {
                L.d("BrowserWebViewActivity", "webView.canGoForward():" + webView.canGoForward());
                if (webView.canGoForward()) {
                    this.f57840l0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward);
                } else {
                    this.f57840l0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
                }
                this.f57840l0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage);
            }
        } else {
            this.f57840l0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
            this.f57840l0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage_invalid);
        }
        this.f57836h0.setText(l2.k.f().h() + "");
        this.f57836h0.setTextColor(getColor(R.color.c_t2));
        this.f57836h0.setHintTextColor(getColor(R.color.c_t2));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        BrowserViewContainer browserViewContainerA = net.easyconn.carman.t2.b().a();
        if (browserViewContainerA != null) {
            browserViewContainerA.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        L.d("BrowserWebViewActivity", BaseCoverLayout.ADD_COVER_FROM_ON_CREATE);
        super.onCreate(bundle);
        Intent intent = getIntent();
        setContentView(net.easyconn.carman.ec.R.layout.activity_browser_webview);
        this.f57835g0 = (ConstraintLayout) findViewById(net.easyconn.carman.ec.R.id.cl_root);
        TranslucentStatusUtil.setTransparent(this);
        TranslucentStatusUtil.setTextDark((Context) this, false);
        TranslucentStatusUtil.applyStatusBarPadding(this.f57835g0);
        this.f57840l0 = (LayerBorwseTitleView) findViewById(net.easyconn.carman.ec.R.id.ly_title);
        this.f57834f0 = (LinearLayout) findViewById(net.easyconn.carman.ec.R.id.mirror_full_container);
        EditText editText = (EditText) findViewById(net.easyconn.carman.ec.R.id.et_input_ac);
        this.f57836h0 = editText;
        editText.setTextAlignment(5);
        this.f57836h0.setOnClickListener(new a());
        this.f57840l0.v(false);
        net.easyconn.carman.t2.b().i(this);
        this.f57833b = (LinearLayout) findViewById(net.easyconn.carman.ec.R.id.wb_contain);
        this.f57841m0 = (Button) findViewById(net.easyconn.carman.ec.R.id.bt_complete);
        this.f57833b.removeAllViews();
        this.f57840l0.setIv_backImage(R.drawable.theme_ivi_common_title_ic_web_back);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        if (intent != null) {
            if (intent.getStringExtra("come_from").equals("BrowseLayer")) {
                BrowserViewContainer browserViewContainer = new BrowserViewContainer(this);
                net.easyconn.carman.t2.b().h(browserViewContainer);
                this.f57833b.addView(browserViewContainer, layoutParams);
                this.f57840l0.setIv_forwardImage(R.drawable.theme_ivi_common_title_ic_forward_invalid);
                this.f57840l0.setIv_homeImage(R.drawable.theme_ivi_common_title_ic_homepage_invalid);
                browserViewContainer.onNotifyChange();
            } else if (net.easyconn.carman.t2.b().f() != null) {
                this.f57833b.addView(net.easyconn.carman.t2.b().f(), layoutParams);
                B();
                net.easyconn.carman.t2.b().f().requestFocus();
            } else {
                L.e("BrowserWebViewActivity", "getWebViewContainer() is null");
            }
        }
        this.f57840l0.w(false);
        this.f57840l0.setTitleForwardClickListener(new b());
        this.f57841m0.setOnClickListener(new c());
        this.f57840l0.setTitleBackClickListener(new d());
        this.f57840l0.setTitleHomePageClickListener(new e());
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        L.d("BrowserWebViewActivity", "onDestroy");
        this.f57833b.removeAllViews();
        this.f57834f0.removeAllViews();
        A();
        if (net.easyconn.carman.t2.b().d() != null) {
            Iterator it = net.easyconn.carman.t2.b().d().iterator();
            while (it.hasNext()) {
                ((u3.g) it.next()).q();
            }
        }
        this.f57837i0 = null;
        LayerBorwseTitleView layerBorwseTitleView = this.f57840l0;
        if (layerBorwseTitleView != null) {
            layerBorwseTitleView.u();
            this.f57840l0 = null;
        }
        net.easyconn.carman.t2.b().i(null);
        net.easyconn.carman.t2.b().h(null);
        EventBus.getDefault().post("event_car_info_browser_keyboard_cancel");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f57835g0.setBackgroundColor(getColor(R.color.c_bg));
        this.f57836h0.setText(l2.k.f().h().isEmpty() ? getString(net.easyconn.carman.common.R.string.ec_please_input) : l2.k.f().h());
        this.f57836h0.setTextColor(getColor(R.color.c_t2));
        this.f57836h0.setHintTextColor(getColor(R.color.c_t2));
        BrowserViewContainer browserViewContainerA = net.easyconn.carman.t2.b().a();
        if (browserViewContainerA != null) {
            browserViewContainerA.onThemeChanged();
        }
        e();
        B();
    }
}
