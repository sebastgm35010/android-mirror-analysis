package net.easyconn.carman.system.view;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AbsoluteLayout;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes8.dex */
public class TopProgressBarWebView extends WebView {
    private static final String TAG = "TopProgressBarWebView";
    private Context context;
    private ProgressBar mProgressBar;
    private b mWebChromeClient;
    private c mWebViewClient;

    private class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i7) {
            if (i7 == 100) {
                TopProgressBarWebView.this.mProgressBar.setVisibility(8);
            } else {
                if (TopProgressBarWebView.this.mProgressBar.getVisibility() == 8) {
                    TopProgressBarWebView.this.mProgressBar.setVisibility(0);
                }
                TopProgressBarWebView.this.mProgressBar.setProgress(i7);
            }
            super.onProgressChanged(webView, i7);
        }
    }

    private class c extends WebViewClient {
        private c() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
    }

    private class d implements DownloadListener {
        private d() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j7) {
            TopProgressBarWebView.this.context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    public TopProgressBarWebView(Context context) {
        super(context);
        this.context = context;
        addSettings();
        addTopProgressBar(context);
        this.mWebViewClient = new c();
        this.mWebChromeClient = new b();
        setWebViewClient(this.mWebViewClient);
        setWebChromeClient(this.mWebChromeClient);
    }

    private void addSettings() {
        WebSettings settings = getSettings();
        settings.setCacheMode(2);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        setDownloadListener(new d());
    }

    private void addTopProgressBar(Context context) {
        this.mProgressBar = new ProgressBar(context, null, R.attr.progressBarStyleHorizontal);
        this.mProgressBar.setLayoutParams(new AbsoluteLayout.LayoutParams(-1, 3, 0, 0));
        addView(this.mProgressBar);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (i7 != 4 || !canGoBack()) {
            return super.onKeyDown(i7, keyEvent);
        }
        goBack();
        return true;
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i7, int i8, int i9, int i10) {
        AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) this.mProgressBar.getLayoutParams();
        layoutParams.x = i7;
        layoutParams.y = i8;
        this.mProgressBar.setLayoutParams(layoutParams);
        super.onScrollChanged(i7, i8, i9, i10);
    }

    public TopProgressBarWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
        addSettings();
        addTopProgressBar(context);
        this.mWebViewClient = new c();
        this.mWebChromeClient = new b();
        setWebViewClient(this.mWebViewClient);
        setWebChromeClient(this.mWebChromeClient);
    }
}
