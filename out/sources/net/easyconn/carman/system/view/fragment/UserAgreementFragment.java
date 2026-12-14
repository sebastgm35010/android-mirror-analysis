package net.easyconn.carman.system.view.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.view.CommonTitleView;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.LanguageUtils;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes8.dex */
public final class UserAgreementFragment extends BaseFragment implements CommonTitleView.e {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private WebView f57465f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private CommonTitleView f57466g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f57467h0 = true;

    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (UserAgreementFragment.this.f57466g0 != null) {
                UserAgreementFragment.this.f57466g0.setTitleText(webView.getTitle());
            }
        }
    }

    private void initData() {
        String str;
        if (Config.isMoto()) {
            str = LanguageUtils.isSimpleChinese() ? "https://carbitpublicprodstoreh.carbit.cn/file/motofun/privacy-ch.html" : "https://carbitpublicprodstoreh.carbit.cn/file/motofun/privacy-en.html";
        } else if (Config.isMotoEasyride()) {
            str = LanguageUtils.isSimpleChinese() ? "https://www.easyconn.net/Public/files/ad/UserAgreement-ch.html" : "https://www.easyconn.net/Public/files/ad/UserAgreement-en.html";
        } else {
            str = "file:///android_asset/privacy.html";
        }
        this.f57465f0.loadUrl(str);
        this.f57465f0.setWebViewClient(new a());
    }

    private void initView(View view) {
        WebView webView = (WebView) view.findViewById(R.id.privacy_webview);
        this.f57465f0 = webView;
        webView.setBackgroundColor(0);
        CommonTitleView commonTitleView = (CommonTitleView) view.findViewById(R.id.ctv_title);
        this.f57466g0 = commonTitleView;
        commonTitleView.setOnTitleClickListener(this);
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void D() {
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void H() {
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "UserAgreementFragment";
    }

    @Override // net.easyconn.carman.common.view.CommonTitleView.e
    public void l() {
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = activity;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_privacy, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mActivity = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TranslucentStatusUtil.applyStatusBarPadding(view);
        initView(view);
        initData();
    }
}
