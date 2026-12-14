package net.easyconn.carman.system.view.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import c5.c;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.mirror.LayerStandardTitleView;
import net.easyconn.carman.common.base.mirror.c0;
import net.easyconn.carman.system.R;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes8.dex */
public final class StatementFragment extends BaseFragment {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private WebView f57464f0;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        if (getActivity() != null) {
            getActivity().onBackPressed();
        }
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "StatementFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.layer_statement_page, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f57464f0.destroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TranslucentStatusUtil.applyStatusBarPadding(view);
        ((LayerStandardTitleView) view.findViewById(R.id.title_view)).setOnTitleBackClickListener(new c0() { // from class: c5.b
            @Override // net.easyconn.carman.common.base.mirror.c0
            public final void onBackClick() {
                this.f1834a.N();
            }
        });
        WebView webView = (WebView) view.findViewById(R.id.statement_webview);
        this.f57464f0 = webView;
        webView.setBackgroundColor(0);
        this.f57464f0.loadUrl(c.a(view.getContext()));
    }
}
