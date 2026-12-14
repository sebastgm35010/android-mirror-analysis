package net.easyconn.server;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes8.dex */
public class CustomWebView extends WebView {
    public static final String TAG = "CustomWebView";
    private Context context;
    private e loadErroListener;
    private ProgressBar mProgressBar;
    private WebChromeClient mWebChromeClient;
    private WebViewClient mWebViewClient;

    class a extends WebChromeClient {
        a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            CustomWebView.this.mProgressBar.setVisibility(0);
            CustomWebView.this.mProgressBar.setProgress(i7);
            CustomWebView.this.mProgressBar.invalidate();
            super.onProgressChanged(webView, i7);
        }
    }

    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (webView.getContentHeight() != 0) {
                CustomWebView.this.mProgressBar.setProgress(100);
                CustomWebView.this.mProgressBar.setVisibility(8);
            }
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (CustomWebView.this.mProgressBar.getVisibility() == 8) {
                CustomWebView.this.mProgressBar.setVisibility(0);
            }
            CustomWebView.this.mProgressBar.setProgress(0);
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i7, String str, String str2) {
            super.onReceivedError(webView, i7, str, str2);
            CustomWebView.access$200(CustomWebView.this);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    private class c implements DownloadListener {
        private c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j7) {
            CustomWebView.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }

        /* synthetic */ c(CustomWebView customWebView, a aVar) {
            this();
        }
    }

    class d {
        d() {
        }

        @JavascriptInterface
        public void refreshIntegral(String str) {
        }

        @JavascriptInterface
        public void saveCredit(String str) {
        }

        @JavascriptInterface
        public void toast(String str) {
        }
    }

    interface e {
    }

    public CustomWebView(Context context) {
        this(context, null);
        this.context = context;
    }

    static /* synthetic */ e access$200(CustomWebView customWebView) {
        customWebView.getClass();
        return null;
    }

    public void setErroListener(e eVar) {
    }

    public CustomWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
        this.context = context;
    }

    public CustomWebView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mWebChromeClient = new a();
        this.mWebViewClient = new b();
        this.context = context;
        this.mProgressBar = new ProgressBar(context, null, android.R.attr.progressBarStyleHorizontal);
        this.mProgressBar.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) context.getResources().getDimension(net.easyconn.carman.common.R.dimen.f54080x4)));
        this.mProgressBar.setProgressDrawable(getResources().getDrawable(R.drawable.webview_horizontal_progress_bar_drawable));
        this.mProgressBar.setVisibility(8);
        addView(this.mProgressBar);
        getSettings().setCacheMode(2);
        requestFocus();
        requestFocusFromTouch();
        getSettings().setJavaScriptEnabled(true);
        getSettings().setCacheMode(2);
        setDownloadListener(new c(this, null));
        setWebViewClient(this.mWebViewClient);
        setWebChromeClient(this.mWebChromeClient);
        addJavascriptInterface(new d(), "Credit");
    }
}
