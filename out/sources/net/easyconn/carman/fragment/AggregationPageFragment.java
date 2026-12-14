package net.easyconn.carman.fragment;

import android.app.Activity;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import l2.e;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.y0;
import net.easyconn.carman.common.dialog.c;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.i1;
import net.easyconn.carman.system.dialog.impl.WhichAppDialog;
import net.easyconn.carman.utils.BaseHelper;
import net.easyconn.carman.utils.ChannelAndConfig;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.view.home.HomeMoreView;
import net.easyconn.carman.view.home.HomeMusicView;
import net.easyconn.carman.view.home.HomeNaviView;
import z2.m;

/* JADX INFO: loaded from: classes7.dex */
public final class AggregationPageFragment extends Fragment implements y0, HomeNaviView.h, HomeMoreView.c {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final String f55236l0 = "AggregationPageFragment";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private BaseActivity f55237f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private RelativeLayout f55238g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private HomeNaviView f55239h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private HomeMusicView f55240i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private HomeMoreView f55241j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private f f55242k0 = new a();

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            L.p(AggregationPageFragment.f55236l0, " onSingleclick");
            view.getId();
        }
    }

    class b implements WhichAppDialog.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WhichAppDialog f55244a;

        b(WhichAppDialog whichAppDialog) {
            this.f55244a = whichAppDialog;
        }

        @Override // net.easyconn.carman.system.dialog.impl.WhichAppDialog.d
        public void a(PackageInfo packageInfo) {
            this.f55244a.dismiss();
            SpUtil.put(AggregationPageFragment.this.getActivity(), "which_map", packageInfo.packageName);
            BaseHelper.openApp(AggregationPageFragment.this.f55237f0, packageInfo.packageName);
        }
    }

    private void N() {
    }

    private void O() {
    }

    private void Z() {
        WhichAppDialog whichAppDialog;
        if (MapHelper.checkShowMapSelectDialog(this.f55237f0) && (whichAppDialog = (WhichAppDialog) c.a(WhichAppDialog.class)) != null) {
            ArrayList<PackageInfo> availableMap = MapHelper.getAvailableMap(this.f55237f0);
            if (availableMap != null) {
                whichAppDialog.setPackageInfos(availableMap);
            } else {
                whichAppDialog.setPackageInfos(new ArrayList<>());
            }
            whichAppDialog.setTitle(R.string.which_map_title);
            if (m.c()) {
                WhichAppDialog.b bVar = new WhichAppDialog.b();
                bVar.f57334a = getString(R.string.mapbox_navigation);
                whichAppDialog.setHeaderAppInfo(bVar);
            }
            whichAppDialog.setListner(new b(whichAppDialog));
            whichAppDialog.show();
        }
    }

    private void initView(View view) {
        this.f55238g0 = (RelativeLayout) view.findViewById(net.easyconn.carman.ec.R.id.rl_agg_main);
        HomeNaviView homeNaviView = (HomeNaviView) view.findViewById(net.easyconn.carman.ec.R.id.hmv_navi);
        this.f55239h0 = homeNaviView;
        homeNaviView.setActionListener(this);
        this.f55240i0 = (HomeMusicView) view.findViewById(net.easyconn.carman.ec.R.id.hmv_music);
        HomeMoreView homeMoreView = (HomeMoreView) view.findViewById(net.easyconn.carman.ec.R.id.hmv_more);
        this.f55241j0 = homeMoreView;
        homeMoreView.setOnMoreAction(this);
    }

    @Override // net.easyconn.carman.view.home.HomeMoreView.c
    public void E() {
        this.f55237f0.P();
    }

    public boolean P() {
        return false;
    }

    public void Q() {
    }

    public void R() {
    }

    public void S(boolean z6) {
    }

    public void T() {
    }

    public void U() {
    }

    public void V(int i7) {
    }

    public void W(String str, int i7) {
    }

    public void X(String str, boolean z6) {
    }

    public void Y(int i7, String str) {
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void g(boolean z6) {
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void i() {
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void n() {
        if (ChannelAndConfig.tryParseInt(SpUtil.getChannel(this.f55237f0)) || z2.b.i()) {
            Z();
        } else {
            e.c(this.f55237f0, GeneralUtil.getFormatString(getString(R.string.toast_connect_easyconn)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f55237f0 = (BaseActivity) activity;
    }

    @Override // net.easyconn.carman.common.base.y0
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(net.easyconn.carman.ec.R.layout.layout_aggregationpage, (ViewGroup) null);
        initView(viewInflate);
        N();
        O();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getUserVisibleHint()) {
            onVisibilityChangedToUser(false, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            onVisibilityChangedToUser(true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void onVisibilityChangedToUser(boolean z6, boolean z7) {
        if (z6) {
            i1.onPageStart("AggregationPageFragment");
            StringBuilder sb = new StringBuilder();
            sb.append("AggregationPageFragment");
            sb.append(" - display - ");
            sb.append(z7 ? "setUserVisibleHint" : "onResume");
            L.w(AnalyticsConstants.LOG_TAG, sb.toString());
            return;
        }
        i1.onPageEnd("AggregationPageFragment");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AggregationPageFragment");
        sb2.append(" - hidden - ");
        sb2.append(z7 ? "setUserVisibleHint" : "onPause");
        L.w(AnalyticsConstants.LOG_TAG, sb2.toString());
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void q() {
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z6) {
        super.setUserVisibleHint(z6);
        if (isResumed()) {
            onVisibilityChangedToUser(z6, true);
        }
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void t() {
        if (!ChannelAndConfig.tryParseInt(SpUtil.getChannel(this.f55237f0)) && !z2.b.i()) {
            e.c(this.f55237f0, GeneralUtil.getFormatString(getString(R.string.toast_connect_easyconn)));
            return;
        }
        String string = SpUtil.getString(this.f55237f0, "which_map", "");
        if (!BaseHelper.openApp(this.f55237f0, string)) {
            Z();
            return;
        }
        L.d(f55236l0, "open app:" + string);
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void v(boolean z6) {
    }

    @Override // net.easyconn.carman.view.home.HomeNaviView.h
    public void w() {
    }
}
