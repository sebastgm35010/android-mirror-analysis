package net.easyconn.carman.view;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.fragment.HWQrFragment;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NetUtils;

/* JADX INFO: loaded from: classes8.dex */
public class HomeTitleView extends RelativeLayout implements l5.a {
    private static final String TAG = "HomeTitleView";
    private net.easyconn.carman.common.view.f mMenuClickListener;
    private net.easyconn.carman.common.view.f mScanQrClickListener;
    private int mTitleBgColor;
    private int mTitleLineColor;
    private net.easyconn.carman.common.view.f mVoiceClickListener;
    private View vMenu;
    private ImageView vMenuIcon;
    private ImageView vRedPoint;
    private ImageView vRightAction;
    private View vTitleBg;
    private View vTitleLine;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (NetUtils.isOpenNetWork(HomeTitleView.this.getContext())) {
                ((BaseActivity) HomeTitleView.this.getContext()).K0(false);
            } else {
                l2.e.b(HomeTitleView.this.getContext(), R.string.network_error);
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            HomeTitleView.toQrScanView(HomeTitleView.this.getContext());
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
        }
    }

    public HomeTitleView(Context context) {
        this(context, null);
    }

    public static boolean isWifiEnabled(@NonNull Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null) {
            return wifiManager.isWifiEnabled();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setWifiEnabled$1(Context context) {
        l2.e.b(context, R.string.cannot_open_wifi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setWifiEnabled$2(WifiManager wifiManager, Runnable runnable, final Context context) {
        if (wifiManager.setWifiEnabled(true)) {
            net.easyconn.carman.j.p(runnable);
        } else {
            L.d(TAG, "not open wifi");
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.view.n
                @Override // java.lang.Runnable
                public final void run() {
                    HomeTitleView.lambda$setWifiEnabled$1(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$toQrScanView$0(Context context) {
        ((BaseActivity) context).R(new HWQrFragment(), true);
    }

    private static void setWifiEnabled(@NonNull final Context context, final Runnable runnable) {
        final WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null) {
            net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.view.l
                @Override // java.lang.Runnable
                public final void run() {
                    HomeTitleView.lambda$setWifiEnabled$2(wifiManager, runnable, context);
                }
            });
        }
    }

    public static void toQrScanView(final Context context) {
        if (context instanceof BaseActivity) {
            if (isWifiEnabled(context)) {
                ((BaseActivity) context).R(new HWQrFragment(), true);
            } else {
                setWifiEnabled(context, new Runnable() { // from class: net.easyconn.carman.view.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeTitleView.lambda$toQrScanView$0(context);
                    }
                });
            }
        }
    }

    @Override // l5.a
    public float getViewHeight() {
        return getResources().getDimensionPixelSize(net.easyconn.carman.ec.R.dimen.home_title_height);
    }

    @Override // l5.a
    public void onChanged(boolean z6) {
        View view = this.vTitleBg;
        if (view != null) {
            view.setBackgroundColor(z6 ? this.mTitleBgColor : 0);
        }
        View view2 = this.vTitleLine;
        if (view2 != null) {
            view2.setBackgroundColor(z6 ? this.mTitleLineColor : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void onPxcConnectChanged() {
    }

    public void updateSpeechViewStatus() {
        if (((BaseActivity) getContext()).j0()) {
            this.vRightAction.setVisibility(0);
        } else {
            this.vRightAction.setVisibility(8);
        }
    }

    public HomeTitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HomeTitleView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mVoiceClickListener = new a();
        this.mScanQrClickListener = new b();
        this.mMenuClickListener = new c();
        this.mTitleBgColor = ContextCompat.getColor(context, net.easyconn.carman.theme.dark.R.color.c_bg);
        this.mTitleLineColor = ContextCompat.getColor(context, net.easyconn.carman.theme.dark.R.color.dialog_line);
        View.inflate(context, net.easyconn.carman.ec.R.layout.view_home_title, this);
        this.vTitleBg = findViewById(net.easyconn.carman.ec.R.id.view_bg);
        this.vMenu = findViewById(net.easyconn.carman.ec.R.id.v_menu);
        this.vMenuIcon = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_menu);
        this.vRedPoint = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_red_point);
        this.vRightAction = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_right_action);
        this.vTitleLine = findViewById(net.easyconn.carman.ec.R.id.view_title_line);
        this.vMenu.setOnClickListener(this.mMenuClickListener);
        this.vRightAction.setOnClickListener(this.mVoiceClickListener);
        net.easyconn.carman.common.i.a().c();
        updateSpeechViewStatus();
    }
}
