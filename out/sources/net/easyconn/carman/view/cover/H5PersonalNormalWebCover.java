package net.easyconn.carman.view.cover;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.PermissionChecker;
import com.huawei.hms.framework.common.ContainerUtils;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.LayerWebViewTitleView;
import net.easyconn.carman.common.base.mirror.c0;
import net.easyconn.carman.common.view.BaseCoverLayout;
import net.easyconn.carman.common.view.CoverStateView;
import net.easyconn.carman.common.view.NormalWebView;
import net.easyconn.carman.sdk_communication.P2C.ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes8.dex */
public class H5PersonalNormalWebCover extends CoverStateView {
    public static final String KEY_TITLE = "title";
    public static final String KEY_URL = "url";
    private String defaultUrl;
    private String mTitle;
    private final c0 mTitleBackClickListener;
    private final net.easyconn.carman.common.base.mirror.b0 mTitleCloseClickListener;
    private NormalWebView mWebView;
    private final NormalWebView.d mWebViewActionListener;
    private LayerWebViewTitleView vTitleView;

    class a implements NormalWebView.d {
        a() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void a(String str) {
            L.d(H5PersonalNormalWebCover.this.tag(), "onReceiveTitle:" + str);
            if (!TextUtils.isEmpty(str) && H5PersonalNormalWebCover.this.vTitleView.getVisibility() == 0 && TextUtils.isEmpty(H5PersonalNormalWebCover.this.mTitle)) {
                H5PersonalNormalWebCover.this.vTitleView.setTitle(str);
            }
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void b() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public boolean c(NormalWebView normalWebView, String str) {
            if (str.startsWith("tel:")) {
                String strSubstring = str.substring(4);
                net.easyconn.carman.sdk_communication.b0 b0VarM = h0.k(net.easyconn.carman.common.base.x.a()).m();
                if (b0VarM.q0() && l2.c.a()) {
                    ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH ecp_p2c_car_callout_by_bluetooth = new ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH(net.easyconn.carman.common.base.x.a());
                    ecp_p2c_car_callout_by_bluetooth.a(strSubstring);
                    ecp_p2c_car_callout_by_bluetooth.b(strSubstring);
                    b0VarM.e(ecp_p2c_car_callout_by_bluetooth);
                } else {
                    Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + strSubstring));
                    intent.setFlags(268435456);
                    if (PermissionChecker.checkSelfPermission(net.easyconn.carman.common.base.x.a(), "android.permission.CALL_PHONE") == 0) {
                        net.easyconn.carman.common.base.x.a().startActivity(intent);
                    }
                }
            } else {
                if (str.startsWith("edriveneutral:") && str.contains("addWebStatisticsInfo")) {
                    for (String str2 : str.substring(str.indexOf("?") + 1).split(ContainerUtils.FIELD_DELIMITER)) {
                        String[] strArrSplit = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                        net.easyconn.carman.common.base.mirror.v.j(strArrSplit[0] + ContainerUtils.KEY_VALUE_DELIMITER + strArrSplit[1]);
                    }
                    return true;
                }
                normalWebView.loadUrl(str);
            }
            return true;
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void d(String str, String str2) {
            L.d(H5PersonalNormalWebCover.this.tag(), "onPageFinished:" + str2 + ",  title: " + str);
            if (str2.startsWith("http://") || str2.startsWith("https://")) {
                if (!str2.equalsIgnoreCase(H5PersonalNormalWebCover.this.defaultUrl)) {
                    H5PersonalNormalWebCover.this.vTitleView.setCloseVisibility(true);
                } else {
                    H5PersonalNormalWebCover.this.vTitleView.setTitle(H5PersonalNormalWebCover.this.mTitle);
                    H5PersonalNormalWebCover.this.vTitleView.setCloseVisibility(false);
                }
            }
        }
    }

    class b implements c0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (H5PersonalNormalWebCover.this.mWebView.canGoBack()) {
                H5PersonalNormalWebCover.this.mWebView.goBack();
                return;
            }
            BaseCoverLayout baseCoverLayoutT = ((CoverStateView) H5PersonalNormalWebCover.this).mActivity.t();
            if (baseCoverLayoutT != null) {
                baseCoverLayoutT.popTop();
            }
        }
    }

    public H5PersonalNormalWebCover(@NonNull Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        BaseCoverLayout baseCoverLayoutT = this.mActivity.t();
        if (baseCoverLayoutT != null) {
            baseCoverLayoutT.popTop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1() {
        BaseCoverLayout baseCoverLayoutT = this.mActivity.t();
        if (baseCoverLayoutT != null) {
            baseCoverLayoutT.addCoverView(this);
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected int getLayoutId() {
        return R.layout.layout_webview_normal;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public BaseCoverLayout.a getPage() {
        return BaseCoverLayout.a.PAGE_NORMAL_LAYOUT;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public boolean onBackPressed() {
        NormalWebView normalWebView = this.mWebView;
        if (normalWebView == null || !normalWebView.canGoBack()) {
            return false;
        }
        this.mWebView.goBack();
        return true;
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    protected void onCreate() {
        TranslucentStatusUtil.applyStatusBarPadding(findViewById(R.id.root_container));
        this.vTitleView = (LayerWebViewTitleView) findViewById(R.id.title_view);
        this.mWebView = (NormalWebView) findViewById(R.id.normal_web_view);
        Bundle bundle = getBundle();
        if (bundle != null) {
            this.mTitle = bundle.getString(KEY_TITLE, "");
            this.defaultUrl = bundle.getString("url");
            this.vTitleView.setTitle(this.mTitle);
            if (TextUtils.isEmpty(this.mTitle)) {
                this.vTitleView.setTitle(this.defaultUrl);
            } else {
                this.vTitleView.setTitle(this.mTitle);
            }
            L.d(tag(), "defaultUrl:" + this.defaultUrl);
            if (!TextUtils.isEmpty(this.defaultUrl)) {
                this.mWebView.loadUrl(this.defaultUrl);
            }
        }
        this.vTitleView.setOnTitleBackClickListener(this.mTitleBackClickListener);
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onHide() {
        NormalWebView normalWebView = this.mWebView;
        if (normalWebView != null) {
            normalWebView.onDestroy();
        }
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    public void onShow() {
        invalidate();
        this.vTitleView.setOnTitleBackClickListener(this.mTitleBackClickListener);
        this.vTitleView.setOnTitleCloseClickListener(this.mTitleCloseClickListener);
        this.mWebView.setOnWebViewActionListener(this.mWebViewActionListener);
    }

    public void show() {
        post(new Runnable() { // from class: net.easyconn.carman.view.cover.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f58237b.lambda$show$1();
            }
        });
    }

    @Override // net.easyconn.carman.common.view.CoverStateView
    @NonNull
    public String tag() {
        return "H5PersonalNormalWebCover";
    }

    public H5PersonalNormalWebCover(@NonNull Context context, Bundle bundle) {
        super(context, bundle);
        this.mWebViewActionListener = new a();
        this.mTitleBackClickListener = new b();
        this.mTitleCloseClickListener = new net.easyconn.carman.common.base.mirror.b0() { // from class: net.easyconn.carman.view.cover.a0
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view) {
                this.f58235a.lambda$new$0(view);
            }
        };
    }

    public H5PersonalNormalWebCover(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public H5PersonalNormalWebCover(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mWebViewActionListener = new a();
        this.mTitleBackClickListener = new b();
        this.mTitleCloseClickListener = new net.easyconn.carman.common.base.mirror.b0() { // from class: net.easyconn.carman.view.cover.a0
            @Override // net.easyconn.carman.common.base.mirror.b0
            public final void onActionClick(View view) {
                this.f58235a.lambda$new$0(view);
            }
        };
    }
}
