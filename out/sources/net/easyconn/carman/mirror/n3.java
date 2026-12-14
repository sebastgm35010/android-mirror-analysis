package net.easyconn.carman.mirror;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import net.easyconn.carman.HomeActivity;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardNoTitleDialog;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes7.dex */
public class n3 extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f55955b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private TextView f55956f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private TextView f55957g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f55958h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private TextView f55959i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f55960j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f55961k0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private MirrorStandardNoTitleDialog f55968r0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f55962l0 = true;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final int f55963m0 = 123232;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f55964n0 = 30;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private boolean f55965o0 = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private boolean f55966p0 = false;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f55967q0 = false;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final Handler f55969s0 = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f55970t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f55971u0 = 8;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n3.this.f55958h0.setVisibility(8);
            n3.this.f55955b.goBack();
        }
    }

    class c extends WebViewClient {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            n3.this.R();
            n3.this.f55955b.loadUrl("javascript:play()");
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) throws Throwable {
            super.onPageFinished(webView, str);
            L.d(n3.this.TAG(), "onPageFinished: " + str);
            if (str.startsWith("https://www.youtube.com/embed")) {
                n3.this.f55967q0 = true;
                n3.this.f55958h0.setVisibility(0);
                n3.this.f55971u0 = 0;
                n3.this.N();
                n3.this.f55965o0 = true;
                if (net.easyconn.carman.speech.z.f57320f) {
                    L.d(n3.this.TAG(), "not play because voice is recognizing");
                } else {
                    n3.this.f55969s0.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.o3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f55987b.b();
                        }
                    }, 500L);
                }
            } else {
                n3.this.f55967q0 = false;
                n3.this.f55958h0.setVisibility(8);
                n3.this.f55971u0 = 8;
            }
            if (n3.this.f55966p0) {
                n3.this.f55966p0 = false;
                webView.clearHistory();
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            L.d(n3.this.TAG(), "url:" + str);
            if (str.startsWith("https://video.carbit.cn/player/")) {
                if (l2.a.a().b()) {
                    n3.this.f55955b.loadUrl(str.replace("https://video.carbit.cn/player/", "https://www.youtube.com/embed/"));
                    n3.this.f55967q0 = true;
                } else {
                    n3.this.O();
                }
                return true;
            }
            if (str.startsWith("https://svideo.carbit.cn/player/")) {
                if (l2.a.a().b()) {
                    n3.this.f55955b.loadUrl(str.replace("https://svideo.carbit.cn/player/", "https://www.youtube.com/embed/"));
                    n3.this.f55967q0 = true;
                } else {
                    n3.this.O();
                }
                return true;
            }
            if (!str.startsWith("https://www.youtube.com/watch?v=")) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            String strReplace = str.replace("https://www.youtube.com/watch?v=", "https://www.youtube.com/embed/");
            if (strReplace.contains(ContainerUtils.FIELD_DELIMITER)) {
                strReplace = strReplace.substring(0, strReplace.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            n3.this.f55955b.loadUrl(strReplace);
            return true;
        }
    }

    class d implements l2.a.InterfaceC0257a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l2.a f55975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f55976b;

        d(l2.a aVar, String str) {
            this.f55975a = aVar;
            this.f55976b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(l2.a aVar, String str) {
            if (aVar.b()) {
                return;
            }
            n3.this.f55966p0 = true;
            n3.this.f55955b.loadUrl(str);
            n3.this.O();
        }

        @Override // l2.a.InterfaceC0257a
        public void onAppStateChanged(boolean z6) {
            L.d(n3.this.TAG(), "is app on top: " + this.f55975a.b() + ", isPlaying: " + n3.this.f55967q0);
            if (n3.this.f55967q0) {
                Handler handler = n3.this.f55969s0;
                final l2.a aVar = this.f55975a;
                final String str = this.f55976b;
                handler.postDelayed(new Runnable() { // from class: net.easyconn.carman.mirror.p3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55992b.b(aVar, str);
                    }
                }, 500L);
            }
        }
    }

    class e implements ValueCallback {
        e() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public void N() throws Throwable {
        BufferedReader bufferedReader;
        IOException e7;
        WebView webView;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("removeNode.js")));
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
                            webView = this.f55955b;
                            if (webView != null) {
                                webView.evaluateJavascript(sb.toString(), new e());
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
        webView = this.f55955b;
        if (webView != null) {
            webView.evaluateJavascript(sb.toString(), new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O() {
        MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog = this.f55968r0;
        if (mirrorStandardNoTitleDialog == null || !mirrorStandardNoTitleDialog.isShowing()) {
            MirrorStandardNoTitleDialog mirrorStandardNoTitleDialog2 = (MirrorStandardNoTitleDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorStandardNoTitleDialog.class);
            this.f55968r0 = mirrorStandardNoTitleDialog2;
            if (mirrorStandardNoTitleDialog2 != null) {
                mirrorStandardNoTitleDialog2.setContent(R.string.youtube_pause_text);
                this.f55968r0.setCenterEnterText(R.string.button_confirm);
                this.f55968r0.show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        this.f55962l0 = false;
        P(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
    }

    public void P(boolean z6) {
        this.f55956f0.setText(R.string.youtube_tips);
        this.f55956f0.setVisibility(z6 ? 0 : 8);
        this.f55957g0.setVisibility(z6 ? 0 : 8);
        this.f55955b.setVisibility(z6 ? 8 : 0);
    }

    public void Q(boolean z6) {
        WebView webView;
        this.f55970t0 = z6;
        if (this.f55962l0) {
            return;
        }
        this.f55956f0.setText(R.string.youtube_warning);
        this.f55956f0.setVisibility(z6 ? 0 : 8);
        this.f55957g0.setVisibility(8);
        this.f55955b.setVisibility(z6 ? 8 : 0);
        this.f55958h0.setVisibility(z6 ? 8 : this.f55971u0);
        if (!z6 || (webView = this.f55955b) == null) {
            return;
        }
        webView.loadUrl("javascript:pause()");
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "YoutubeLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.ec.R.layout.layer_youtube;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public boolean onBackPressed() {
        if (!this.f55955b.canGoBack()) {
            return super.onBackPressed();
        }
        this.f55958h0.setVisibility(8);
        this.f55955b.goBack();
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        this.f55960j0 = view.findViewById(net.easyconn.carman.ec.R.id.vip_notices_view);
        this.f55961k0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.time_flag);
        this.f55958h0 = (ImageView) view.findViewById(net.easyconn.carman.ec.R.id.iv_back);
        this.f55956f0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_warning);
        this.f55959i0 = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.tv_title);
        TextView textView = (TextView) view.findViewById(net.easyconn.carman.ec.R.id.btn_agree);
        this.f55957g0 = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f55941b.lambda$onCreate$0(view2);
            }
        });
        this.f55960j0.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f55951b.lambda$onCreate$1(view2);
            }
        });
        this.f55958h0.setOnClickListener(new b());
        WebView webView = (WebView) view.findViewById(net.easyconn.carman.ec.R.id.web_view);
        this.f55955b = webView;
        webView.setBackgroundColor(0);
        WebView.setWebContentsDebuggingEnabled(true);
        String str = Config.get().isSandbox() ? "https://svideo.carbit.cn/" : "https://video.carbit.cn/";
        WebSettings settings = this.f55955b.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(false);
        settings.setTextZoom(100);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        L.d(TAG(), "url:" + str);
        this.f55955b.loadUrl(str);
        EventBus.getDefault().register(this);
        this.f55955b.setWebChromeClient(new WebChromeClient());
        this.f55955b.setWebViewClient(new c());
        if (!(getContext() instanceof HomeActivity)) {
            P(this.f55962l0);
        }
        l2.a aVarA = l2.a.a();
        aVarA.f(new d(aVarA, str));
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        WebView webView = this.f55955b;
        if (webView != null) {
            webView.destroy();
            this.f55955b = null;
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        this.f55969s0.removeCallbacksAndMessages(null);
        l2.a.a().f(null);
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals("net.easyconn.carman.mirror.YoutubeLayer.continue", str)) {
            this.f55955b.loadUrl("javascript:play()");
        }
    }
}
