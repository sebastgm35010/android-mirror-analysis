package net.easyconn.carman.view.cover;

import android.app.Activity;
import android.content.Context;
import android.media.projection.MediaProjection;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.util.SPUtils;
import l2.e0;
import net.easyconn.carman.TrueMirrorService;
import net.easyconn.carman.bridge.OpenMirrorAppBridge;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.z0;
import net.easyconn.carman.common.base.z1;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.field.NewMotion;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.i1;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.BacKMirrorTools;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.DrivingModeUtils;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.KeyboardStatus;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;
import net.easyconn.carman.utils.OpenAndSafeDriveAppState;
import net.easyconn.carman.utils.OverSeaHelper;
import net.easyconn.carman.utils.SystemWindowManager;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes8.dex */
public class CoverLockLayout extends CoverStateView {
    public static final String TAG = "CoverLockLayout";
    private boolean isFirstShow;
    private View llMirror;
    private ImageView tvHelp;
    private TextView v2Custom;
    private TextView vAntiAbnormal;
    private TextView vMirrorScreen;
    private TextView vScreenDisconnect;

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: net.easyconn.carman.view.cover.CoverLockLayout$a$a, reason: collision with other inner class name */
        class C0306a extends MirrorStandardDialog.d {
            C0306a() {
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onCancelClick() {
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 0);
                super.onCancelClick();
            }

            @Override // net.easyconn.carman.common.base.mirror.MirrorStandardDialog.d, i2.h
            public void onEnterClick() {
                super.onEnterClick();
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 2);
                CoverLockLayout.this.openSafe();
            }
        }

        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (R.id.tv_screen_mirror != id) {
                if (R.id.tv_help == id) {
                    CoverLockLayout.this.toHelp();
                    return;
                }
                if (R.id.tv_screen_disconnect == id) {
                    CoverLockLayout.this.disconnectEc();
                    return;
                } else {
                    if (R.id.tv_anti_abnormal == id) {
                        CoverLockLayout.this.jump2AntiAbnormal();
                        i1.onAction(NewMotion.ANTI_ABNORMAL_SETTING.value, "");
                        return;
                    }
                    return;
                }
            }
            int i7 = SPUtils.getInstance().getInt("sp_show_drive_warning_mirror", 0);
            if (!DrivingModeUtils.isDrivingMOde(CoverLockLayout.this.getContext()) || i7 != 0) {
                if (i7 != 1) {
                    CoverLockLayout.this.openSafe();
                    return;
                }
                return;
            }
            MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) net.easyconn.carman.common.base.mirror.d.a(MirrorStandardDialog.class);
            if (mirrorStandardDialog != null) {
                SPUtils.getInstance().put("sp_show_drive_warning_mirror", 1);
                mirrorStandardDialog.setContent(net.easyconn.carman.common.R.string.drive_shade_tips2);
                mirrorStandardDialog.setEnterText(net.easyconn.carman.common.R.string.dialog_button_agree);
                mirrorStandardDialog.setCanceledOnTouchOutside(false);
                mirrorStandardDialog.setActionListener(new C0306a());
                mirrorStandardDialog.show();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (CoverLockLayout.this.getContext() instanceof Activity) {
                ((Activity) CoverLockLayout.this.getContext()).finish();
            }
        }
    }

    class c extends WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f58227a;

        c(WebView webView) {
            this.f58227a = webView;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            L.d(CoverLockLayout.TAG, "webview load finish");
            CoverLockLayout.this.removeView(this.f58227a);
        }
    }

    public CoverLockLayout(Context context) {
        super(context);
        this.isFirstShow = true;
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disconnectEc() {
        L.d(TAG, "set auto connect flag false from CoverLockLayout.disconnectEc");
        a3.f54192f = false;
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.view.cover.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f58251b.lambda$disconnectEc$2();
            }
        });
    }

    private void initConfig() {
    }

    private void initYoutube() {
        WebView webView = new WebView(getContext());
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        webView.setVisibility(8);
        addView(webView, layoutParams);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setTextZoom(100);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        L.d(TAG, "webview url:https://www.youtube.com/embed/ph9O9yJoeZY");
        webView.loadUrl("https://www.youtube.com/embed/ph9O9yJoeZY");
        webView.setWebViewClient(new c(webView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jump2AntiAbnormal() {
        if (!NetUtils.isOpenNetWork(getContext())) {
            net.easyconn.carman.common.base.mirror.v.l(net.easyconn.carman.common.R.string.network_close);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(H5PersonalNormalWebCover.KEY_TITLE, "");
        bundle.putString("url", HttpConstants.getPreventErrorHelpPage(getContext()));
        this.mActivity.t().addCoverView(new H5PersonalNormalWebCover(this.mActivity, bundle));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$disconnectEc$2() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = h0.k(getContext()).m();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
        if (ecp_c2p_client_infoM != null) {
            ClientVerify.addRefuseList(ecp_c2p_client_infoM.w());
            net.easyconn.carman.sdk_communication.s.D().s(b0VarM.l());
        }
        L.d(TAG, "close pxc connections");
        o0.z().M0();
        b0VarM.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openSafe$0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$openSafe$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDisconnectView$3() {
        int iV = net.easyconn.carman.sdk_communication.b0.V();
        boolean zIsQuitMirror = OverSeaHelper.isQuitMirror(getContext());
        L.d(TAG, "sp_quit_mirror:" + zIsQuitMirror + ", transportType:" + iV);
        if (Config.isSdk()) {
            zIsQuitMirror = m2.e.h().C();
            L.d(TAG, "sdk support disconnection:" + zIsQuitMirror);
        }
        this.vScreenDisconnect.setVisibility(zIsQuitMirror && (iV == 2 || iV == 6) ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toTrueMirror$4() {
        o0.z().C0(true);
        this.mActivity.moveTaskToBack(true);
        i1.onAction(NewMotion.GLOBAL_MIRROR.value, "Cover");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toTrueMirror$5(MediaProjection mediaProjection, int i7) {
        if (mediaProjection != null) {
            sendP2CA2DP();
            net.easyconn.carman.j.q(new Runnable() { // from class: net.easyconn.carman.view.cover.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f58253b.lambda$toTrueMirror$4();
                }
            }, 200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toTrueMirror$6() {
        this.mActivity.B();
        TrueMirrorService.o(this.mActivity, new z0() { // from class: net.easyconn.carman.view.cover.t
            @Override // net.easyconn.carman.common.base.z0
            public final void a(MediaProjection mediaProjection, int i7) {
                this.f58252a.lambda$toTrueMirror$5(mediaProjection, i7);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toTrueMirror$7() {
        o0.z().C0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSafe() {
        Runnable runnable = new Runnable() { // from class: net.easyconn.carman.view.cover.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f58254b.toTrueMirror();
            }
        };
        OpenAndSafeDriveAppState.getInstance().openSafe(this.mActivity, new Runnable() { // from class: net.easyconn.carman.view.cover.w
            @Override // java.lang.Runnable
            public final void run() {
                CoverLockLayout.lambda$openSafe$0();
            }
        }, runnable, new Runnable() { // from class: net.easyconn.carman.view.cover.x
            @Override // java.lang.Runnable
            public final void run() {
                CoverLockLayout.lambda$openSafe$1();
            }
        }, 6);
    }

    private void sendP2CA2DP() {
        h0.k(getContext()).m().f1("requestTrueMirror: needSwitchFront");
    }

    private void showDisconnectView() {
        post(new Runnable() { // from class: net.easyconn.carman.view.cover.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f58255b.lambda$showDisconnectView$3();
            }
        });
    }

    private void showMirrorScreen() {
        if (this.llMirror == null) {
            L.e(TAG, "llMirror is null");
            return;
        }
        net.easyconn.carman.sdk_communication.b0 b0VarM = h0.k(getContext()).m();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = b0VarM.M();
        boolean zB = ecp_c2p_client_infoM != null ? e0.b(ecp_c2p_client_infoM.t()) : false;
        L.d(TAG, "showMirrorScreen() isSplitChannel:" + zB + ", supportSplitMirror: " + z1.A().p() + ", isEcTrueMirror = " + b0VarM.d0() + ", supportFloatingMirror: " + b0VarM.U0());
        if (z1.A().p() || zB) {
            this.llMirror.setVisibility(8);
            return;
        }
        if (b0VarM.d0()) {
            this.llMirror.setVisibility(8);
        } else if (OpenMirrorAppBridge.getImpl().isFloatMirror() && b0VarM.U0()) {
            this.llMirror.setVisibility(8);
        } else {
            this.llMirror.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toHelp() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toTrueMirror() {
        try {
            if (!this.mActivity.y()) {
                BacKMirrorTools.INSTANCE.stopSafeDriveOverlay();
                if (o0.z().l()) {
                    sendP2CA2DP();
                    o0.z().C0(true);
                    this.mActivity.G(new Runnable() { // from class: net.easyconn.carman.view.cover.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            CoverLockLayout.lambda$toTrueMirror$7();
                        }
                    });
                    this.mActivity.moveTaskToBack(true);
                    i1.onAction(NewMotion.GLOBAL_MIRROR.value, "Cover");
                } else {
                    this.mActivity.H(new Runnable() { // from class: net.easyconn.carman.view.cover.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f58250b.lambda$toTrueMirror$6();
                        }
                    });
                }
            }
            OpenMirrorAppBridge.getImpl().callbackMirrorStatusChange(0);
        } catch (Exception e7) {
            L.e(TAG, e7);
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected int getLayoutId() {
        return R.layout.fragment_cover_locker;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public BaseCoverLayout.a getPage() {
        return BaseCoverLayout.a.PAGE_COVER;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        L.d(TAG, "onAttachedToWindow() ->>>");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof AppCompatActivity) {
            SystemWindowManager.INSTANCE.applyWindowBackgroundColor(activityO, net.easyconn.carman.theme.dark.R.color.c_bg3);
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public boolean onBackPressed() {
        return false;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected void onCreate() {
        this.vMirrorScreen = (TextView) findViewById(R.id.tv_screen_mirror);
        this.vAntiAbnormal = (TextView) findViewById(R.id.tv_anti_abnormal);
        this.tvHelp = (ImageView) findViewById(R.id.tv_help);
        this.llMirror = findViewById(R.id.rl_mirror);
        ((TextView) findViewById(R.id.tv_connect_desc)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.connect_success_desc)));
        a aVar = new a();
        this.tvHelp.setOnClickListener(aVar);
        TextView textView = (TextView) findViewById(R.id.tv_screen_disconnect);
        this.vScreenDisconnect = textView;
        textView.setOnClickListener(aVar);
        this.vMirrorScreen.setOnClickListener(aVar);
        this.vAntiAbnormal.setOnClickListener(aVar);
        initYoutube();
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.fl_back);
        if (Config.isSdk()) {
            viewGroup.setVisibility(0);
            SystemWindowManager.INSTANCE.applyStatusBarMargin(viewGroup);
            viewGroup.setOnClickListener(new b());
        }
        if (!m2.e.h().y() && Config.isSdk()) {
            this.vAntiAbnormal.setVisibility(8);
        }
        L.d(TAG, "onCreate isDAProduct = " + o0.z().H() + ", isDataReceiving = " + o0.I());
        showDisconnectView();
        if (o0.z().H() || o0.I()) {
            showMirrorScreen();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        L.d(TAG, "onDetachedFromWindow");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof AppCompatActivity) {
            SystemWindowManager.INSTANCE.applyWindowBackgroundColor(activityO, net.easyconn.carman.theme.dark.R.color.c_dock);
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onEasyConnect(boolean z6) {
        super.onEasyConnect(z6);
        showMirrorScreen();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(g2.a aVar) {
        if (aVar == null || aVar.b() != 2013) {
            return;
        }
        L.d(TAG, "EVENT_UPDATE_HOME_STATE ");
        showDisconnectView();
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onHide() {
        L.d(TAG, "onHide");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof AppCompatActivity) {
            SystemWindowManager systemWindowManager = SystemWindowManager.INSTANCE;
            AppCompatActivity appCompatActivity = (AppCompatActivity) activityO;
            systemWindowManager.applyNavigationBarBackground(appCompatActivity, net.easyconn.carman.theme.dark.R.color.c_dock);
            systemWindowManager.applyWindowBackgroundColor(appCompatActivity, net.easyconn.carman.theme.dark.R.color.c_dock);
        }
        k2.b.i();
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onShow() {
        L.d(TAG, "onshow");
        Activity activityO = net.easyconn.carman.b.n().o();
        if (activityO instanceof AppCompatActivity) {
            SystemWindowManager.INSTANCE.applyNavigationBarBackground((AppCompatActivity) activityO, net.easyconn.carman.theme.dark.R.color.c_bg3);
            setStatusBarColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_bg3));
        }
        initConfig();
        KeyboardStatus.hideKeyboard(this.mActivity);
        if (!this.isFirstShow) {
            showMirrorScreen();
            L.d(TAG, "showMirrorScreen when later show");
        }
        this.isFirstShow = false;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public String tag() {
        return TAG;
    }
}
