package net.easyconn.carman.common.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.PermissionChecker;
import com.huawei.hms.framework.common.ContainerUtils;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.LayerWebViewTitleView;
import net.easyconn.carman.common.base.mirror.b0;
import net.easyconn.carman.common.base.mirror.c0;
import net.easyconn.carman.common.base.mirror.v;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.sdk_communication.P2C.ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.TranslucentStatusUtil;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes7.dex */
public class NormalWebviewFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private LayerWebViewTitleView f55155f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private NormalWebView f55156g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private String f55157h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private String f55158i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final NormalWebView.d f55159j0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final c0 f55160k0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final b0 f55161l0 = new c();

    class a implements NormalWebView.d {
        a() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void a(String str) {
            if (!TextUtils.isEmpty(str) && NormalWebviewFragment.this.f55155f0.getVisibility() == 0 && TextUtils.isEmpty(NormalWebviewFragment.this.f55158i0)) {
                NormalWebviewFragment.this.f55155f0.setTitle(str);
            }
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void b() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public boolean c(NormalWebView normalWebView, String str) {
            if (str.startsWith("tel:")) {
                String strSubstring = str.substring(4);
                net.easyconn.carman.sdk_communication.b0 b0VarM = h0.k(x.a()).m();
                if (b0VarM.q0() && l2.c.a()) {
                    ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH ecp_p2c_car_callout_by_bluetooth = new ECP_P2C_CAR_CALLOUT_BY_BLUETOOTH(x.a());
                    ecp_p2c_car_callout_by_bluetooth.a(strSubstring);
                    ecp_p2c_car_callout_by_bluetooth.b(strSubstring);
                    b0VarM.e(ecp_p2c_car_callout_by_bluetooth);
                } else {
                    Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + strSubstring));
                    intent.setFlags(268435456);
                    if (PermissionChecker.checkSelfPermission(x.a(), "android.permission.CALL_PHONE") == 0) {
                        x.a().startActivity(intent);
                    }
                }
            } else {
                if (str.startsWith("edriveneutral:") && str.contains("addWebStatisticsInfo")) {
                    for (String str2 : str.substring(str.indexOf("?") + 1).split(ContainerUtils.FIELD_DELIMITER)) {
                        String[] strArrSplit = str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
                        v.j(strArrSplit[0] + ContainerUtils.KEY_VALUE_DELIMITER + strArrSplit[1]);
                    }
                    return true;
                }
                normalWebView.loadUrl(str);
            }
            return true;
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void d(String str, String str2) {
            if (str2.startsWith("http://") || str2.startsWith("https://")) {
                if (!str2.equalsIgnoreCase(NormalWebviewFragment.this.f55157h0)) {
                    NormalWebviewFragment.this.f55155f0.setCloseVisibility(true);
                } else {
                    NormalWebviewFragment.this.f55155f0.setTitle(NormalWebviewFragment.this.f55158i0);
                    NormalWebviewFragment.this.f55155f0.setCloseVisibility(false);
                }
            }
        }
    }

    class b implements c0 {
        b() {
        }

        @Override // net.easyconn.carman.common.base.mirror.c0
        public void onBackClick() {
            if (NormalWebviewFragment.this.f55156g0 != null && NormalWebviewFragment.this.f55156g0.canGoBack()) {
                NormalWebviewFragment.this.f55156g0.goBack();
            } else if (NormalWebviewFragment.this.getActivity() != null) {
                NormalWebviewFragment.this.getActivity().onBackPressed();
            }
        }
    }

    class c implements b0 {
        c() {
        }

        @Override // net.easyconn.carman.common.base.mirror.b0
        public void onActionClick(View view) {
            if (((BaseFragment) NormalWebviewFragment.this).mActivity instanceof BaseActivity) {
                ((BaseActivity) ((BaseFragment) NormalWebviewFragment.this).mActivity).D0(false);
            }
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "NormalWebviewFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        NormalWebView normalWebView = this.f55156g0;
        if (normalWebView == null || !normalWebView.canGoBack()) {
            return false;
        }
        this.f55156g0.goBack();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.layout_webview_normal, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        NormalWebView normalWebView = this.f55156g0;
        if (normalWebView != null) {
            normalWebView.onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TranslucentStatusUtil.applyStatusBarPadding(view);
        LayerWebViewTitleView layerWebViewTitleView = (LayerWebViewTitleView) view.findViewById(R.id.title_view);
        this.f55155f0 = layerWebViewTitleView;
        layerWebViewTitleView.setOnTitleBackClickListener(this.f55160k0);
        this.f55155f0.setOnTitleCloseClickListener(this.f55161l0);
        NormalWebView normalWebView = (NormalWebView) view.findViewById(R.id.normal_web_view);
        this.f55156g0 = normalWebView;
        normalWebView.setOnWebViewActionListener(this.f55159j0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(H5PersonalNormalWebCover.KEY_TITLE, "");
            this.f55158i0 = string;
            this.f55155f0.setTitle(string);
            this.f55157h0 = arguments.getString("url");
            L.d(getSelfTag(), "defaultUrl:" + this.f55157h0);
            if (TextUtils.isEmpty(this.f55157h0)) {
                return;
            }
            this.f55156g0.loadUrl(this.f55157h0);
        }
    }
}
