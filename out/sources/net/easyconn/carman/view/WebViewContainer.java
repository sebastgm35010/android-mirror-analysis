package net.easyconn.carman.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.adapter.BrowseCardAdapter;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.WebViewCaseUtils;

/* JADX INFO: loaded from: classes8.dex */
public class WebViewContainer extends FrameLayout {
    final String TAG;
    private FrameLayout fragment_layout;
    private String mUrl;
    private WebView mWebView;
    private MirrorLoadingView mirrorLoadingView;

    class a extends WebChromeClient {
        a() {
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            L.d("WebViewContainer", "getVideoLoadingProgressView");
            return super.getVideoLoadingProgressView();
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            L.d("WebViewContainer", "onHideCustomView");
            Iterator it = net.easyconn.carman.t2.b().d().iterator();
            while (it.hasNext()) {
                ((u3.g) it.next()).b();
            }
            if (net.easyconn.carman.t2.b().c() != null) {
                net.easyconn.carman.t2.b().c().b();
            }
            super.onHideCustomView();
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            L.d("WebViewContainer", "onProgressChanged:" + i7);
            if (i7 > 50) {
                Iterator it = net.easyconn.carman.t2.b().d().iterator();
                while (it.hasNext()) {
                    ((u3.g) it.next()).l();
                }
            }
            if (net.easyconn.carman.t2.b().c() != null) {
                net.easyconn.carman.t2.b().c().e();
            }
            super.onProgressChanged(webView, i7);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedIcon(WebView webView, Bitmap bitmap) {
            if (l2.k.f().e() == null) {
                l2.k.f().i(bitmap);
            }
            super.onReceivedIcon(webView, bitmap);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTouchIconUrl(WebView webView, String str, boolean z6) {
            L.d("WebViewContainer", "onReceivedTouchIconUrl:" + str + "   precomposed:" + z6);
            super.onReceivedTouchIconUrl(webView, str, z6);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            L.d("WebViewContainer", "onShowCustomView:" + view);
            if (net.easyconn.carman.t2.b().c() != null) {
                net.easyconn.carman.t2.b().c().a(view, customViewCallback);
            } else {
                Iterator it = net.easyconn.carman.t2.b().d().iterator();
                while (it.hasNext()) {
                    ((u3.g) it.next()).a(view, customViewCallback);
                }
            }
            super.onShowCustomView(view, customViewCallback);
        }
    }

    class b extends WebViewClient {

        class a implements Runnable {

            /* JADX INFO: renamed from: net.easyconn.carman.view.WebViewContainer$b$a$a, reason: collision with other inner class name */
            class RunnableC0305a implements Runnable {
                RunnableC0305a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    WebViewContainer.this.disMissLoading();
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (WebViewContainer.this.mWebView == null || WebViewContainer.this.mWebView.getContentHeight() <= 0 || WebViewContainer.this.mirrorLoadingView.getVisibility() != 0) {
                    return;
                }
                WebViewContainer.this.postDelayed(new RunnableC0305a(), 300L);
            }
        }

        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            L.d("WebViewContainer", "onPageFinished: " + str + webView.getHeight() + "  " + WebViewContainer.super.getHeight() + WebViewContainer.this.mirrorLoadingView.getHeight() + " scale:" + webView.getScale());
            if (WebViewContainer.this.mirrorLoadingView.getVisibility() == 0) {
                WebViewContainer.this.disMissLoading();
            }
            WebViewCaseUtils.getInstance().setNewScale(webView.getScale());
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) throws Throwable {
            super.onPageStarted(webView, str, bitmap);
            WebViewContainer.this.mUrl = str;
            l2.k.f().j(WebViewContainer.this.mUrl);
            l2.k.f().k();
            WebViewContainer.this.injectJavascript();
            if (!str.isEmpty()) {
                String strE = net.easyconn.carman.t2.b().e();
                L.d("WebViewContainer", "onPageStarted: " + str + "  oldUrl:" + strE);
                if (Arrays.asList(BrowserViewContainer.URLS).contains(strE)) {
                    p2.c.c(WebViewContainer.this.getContext()).e(strE, str);
                }
            }
            L.d("WebViewContainer", "onPageStarted: " + str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            L.d("WebViewContainer", "onReceivedError: " + i7 + "  description:" + str + "  failingUrl:" + str2);
            if (WebViewContainer.this.mirrorLoadingView.getVisibility() == 0) {
                WebViewContainer.this.disMissLoading();
            }
            super.onReceivedError(webView, i7, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f7, float f8) {
            L.d("WebViewContainer", "oldScale:" + f7 + "  ,newScale:" + f8 + webView.canZoomIn() + webView.canZoomOut());
            WebViewCaseUtils.getInstance().setNewScale(f8);
            Iterator it = net.easyconn.carman.t2.b().d().iterator();
            while (it.hasNext()) {
                ((u3.g) it.next()).e(f7, f8, webView.canZoomIn(), webView.canZoomOut());
            }
            super.onScaleChanged(webView, f7, f8);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            net.easyconn.carman.j.p(new a());
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
            L.d("WebViewContainer", "shouldOverrideKeyEvent: " + keyEvent.toString());
            return super.shouldOverrideKeyEvent(webView, keyEvent);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            L.d("WebViewContainer", "shouldOverrideUrlLoading:" + str);
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewContainer.this.mirrorLoadingView.setVisibility(8);
        }
    }

    class d implements ValueCallback {
        d() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            L.d("WebViewContainer", "onReceiveValue: " + str);
        }
    }

    public WebViewContainer(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disMissLoading() {
        MirrorLoadingView mirrorLoadingView = this.mirrorLoadingView;
        if (mirrorLoadingView == null) {
            return;
        }
        mirrorLoadingView.postDelayed(new c(), 200L);
    }

    private void initWebViewSetting() {
        WebSettings settings = this.mWebView.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setDatabaseEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setSavePassword(false);
        settings.setUseWideViewPort(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setDisplayZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setLoadsImagesAutomatically(true);
        settings.setMixedContentMode(0);
        if (NetUtils.isOpenNetWork(getContext())) {
            settings.setCacheMode(2);
        } else {
            settings.setCacheMode(1);
        }
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/108.0.0.0 Safari/537.36");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public void injectJavascript() throws Throwable {
        BufferedReader bufferedReader;
        IOException e7;
        WebView webView;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("injectJSFunction.js")));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            sb.append("\n");
                        } catch (IOException e8) {
                            e7 = e8;
                            e7.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            webView = this.mWebView;
                            if (webView != null) {
                                webView.evaluateJavascript(sb.toString(), new d());
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } catch (IOException e11) {
            bufferedReader = null;
            e7 = e11;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            throw th;
        }
        webView = this.mWebView;
        if (webView != null) {
            webView.evaluateJavascript(sb.toString(), new d());
        }
    }

    public void deleteWebViewInfo() {
        p2.c.c(getContext()).b(this.mUrl);
    }

    public FrameLayout getFragment_layout() {
        return this.fragment_layout;
    }

    public WebView getWebView() {
        return this.mWebView;
    }

    public boolean isCollected() {
        if (this.mUrl == null) {
            return false;
        }
        List<BrowseCardAdapter.a> listD = p2.c.c(getContext()).d();
        if (listD.size() <= 0) {
            return false;
        }
        for (BrowseCardAdapter.a aVar : listD) {
            L.d("WebViewContainer", "card:" + aVar.f53808c);
            if (aVar.f53808c.equals(this.mUrl)) {
                return true;
            }
        }
        return false;
    }

    public void loadUrl(String str) {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    public void onThemeChanged() {
        this.mirrorLoadingView.setBackgroundColor(getContext().getColor(R.color.c_bg));
    }

    public void releaseWebView() {
        FrameLayout frameLayout = this.fragment_layout;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.fragment_layout = null;
        }
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.getSettings().setJavaScriptEnabled(false);
            this.mWebView.clearHistory();
            this.mWebView.removeAllViews();
            this.mWebView.destroy();
            this.mWebView = null;
        }
    }

    public void saveWebViewInfo() {
        Bitmap bitmapE = l2.k.f().e();
        p2.c cVarC = p2.c.c(getContext());
        String title = this.mWebView.getTitle();
        if (bitmapE == null) {
            bitmapE = l2.k.f().d(getContext().getDrawable(R.drawable.theme_ivi_common_img_wifi_web));
        }
        cVarC.a(title, bitmapE, this.mUrl);
    }

    public WebViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @SuppressLint({"JavascriptInterface"})
    public WebViewContainer(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.TAG = "WebViewContainer";
        View.inflate(context, net.easyconn.carman.ec.R.layout.webview_contain, this);
        this.mWebView = (WebView) findViewById(net.easyconn.carman.ec.R.id.webView);
        this.fragment_layout = (FrameLayout) findViewById(net.easyconn.carman.ec.R.id.fragment_layout);
        this.mirrorLoadingView = (MirrorLoadingView) findViewById(net.easyconn.carman.ec.R.id.mirrorLoadingView);
        initWebViewSetting();
        this.mWebView.setWebChromeClient(new a());
        this.mWebView.setWebViewClient(new b());
        L.d("WebViewContainer", "ULR:" + net.easyconn.carman.t2.b().e());
        this.mWebView.loadUrl(net.easyconn.carman.t2.b().e());
        onThemeChanged();
    }
}
