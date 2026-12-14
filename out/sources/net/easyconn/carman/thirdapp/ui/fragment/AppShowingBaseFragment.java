package net.easyconn.carman.thirdapp.ui.fragment;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import g5.f;
import java.util.List;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.utils.CarmanDialogUtil;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.thirdapp.adapter.AppListShowingBaseAdapter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AppShowingBaseFragment extends BaseFragment implements f.n, f5.d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    Activity f57566g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    GridView f57567h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected List f57568i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    protected AppListShowingBaseAdapter f57569j0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    AppListFragment f57571l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected RelativeLayout f57572m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected TextView f57573n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f57574o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected f f57575p0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    protected String f57565f0 = "AppShowingBaseFragment";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    long f57570k0 = 0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppShowingBaseFragment.this.O();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppShowingBaseFragment appShowingBaseFragment = AppShowingBaseFragment.this;
            l2.e.c(appShowingBaseFragment.f57566g0, appShowingBaseFragment.getString(R.string.third_app_failuer_show_app));
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AppShowingBaseFragment.this.M();
            L.p(AppShowingBaseFragment.this.f57565f0, "load data");
            final AppShowingBaseFragment appShowingBaseFragment = AppShowingBaseFragment.this;
            appShowingBaseFragment.f57566g0.runOnUiThread(new Runnable() { // from class: net.easyconn.carman.thirdapp.ui.fragment.b
                @Override // java.lang.Runnable
                public final void run() {
                    appShowingBaseFragment.O();
                }
            });
        }
    }

    private void Q() {
        AppListShowingBaseAdapter appListShowingBaseAdapter = this.f57569j0;
        if (appListShowingBaseAdapter != null) {
            appListShowingBaseAdapter.selectDefaultItem();
        }
    }

    private void initView(View view) {
        this.f57567h0 = (GridView) view.findViewById(R.id.gv_recommend_list);
        this.f57572m0 = (RelativeLayout) view.findViewById(R.id.rl_null);
        this.f57573n0 = (TextView) view.findViewById(R.id.tv_description);
    }

    @Override // g5.f.n
    public void A() {
        M();
        this.f57566g0.runOnUiThread(new a());
    }

    abstract void M();

    public void N() {
        CarmanDialogUtil.f();
    }

    protected void O() {
        RelativeLayout relativeLayout;
        this.f57574o0 = 2;
        if (isAdded()) {
            int i7 = this.f57574o0;
            if (i7 == 2) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.y1556), -2);
                layoutParams.addRule(14);
                this.f57567h0.setLayoutParams(layoutParams);
                this.f57567h0.setNumColumns(5);
                this.f57567h0.setHorizontalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
                this.f57567h0.setVerticalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
            } else if (i7 == 1) {
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x930), -2);
                layoutParams2.addRule(14);
                this.f57567h0.setLayoutParams(layoutParams2);
                this.f57567h0.setNumColumns(3);
                this.f57567h0.setHorizontalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
                this.f57567h0.setVerticalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
            }
            this.f57567h0.setAdapter((ListAdapter) this.f57569j0);
            Q();
            if (this.f57569j0.getCount() == 0 && (relativeLayout = this.f57572m0) != null) {
                relativeLayout.setVisibility(0);
                return;
            }
            RelativeLayout relativeLayout2 = this.f57572m0;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
            }
        }
    }

    public void P(AppListFragment appListFragment) {
        this.f57571l0 = appListFragment;
    }

    public void R(boolean z6) {
        if (z6) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.y1556), -2);
            layoutParams.addRule(14);
            this.f57567h0.setLayoutParams(layoutParams);
            this.f57567h0.setNumColumns(5);
            this.f57567h0.setHorizontalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
            this.f57567h0.setVerticalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x930), -2);
        layoutParams2.addRule(14);
        this.f57567h0.setLayoutParams(layoutParams2);
        this.f57567h0.setNumColumns(3);
        this.f57567h0.setHorizontalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
        this.f57567h0.setVerticalSpacing((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x24));
    }

    protected void S() {
        this.f57566g0.runOnUiThread(new b());
    }

    public void executeSystemAppClick(AppInfo appInfo) {
        this.f57571l0.executeSystemAppClick(appInfo);
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return this.f57565f0;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f57566g0 = activity;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        return false;
    }

    public int onCenterKey(int i7) {
        return -1;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        R(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_third_app_list_showing, (ViewGroup) null);
        initView(viewInflate);
        InstallAppBroadcastReceiver.h(this);
        this.f57575p0 = f.D();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        InstallAppBroadcastReceiver.j(this);
        super.onDestroyView();
    }

    public boolean onLeftDownKey(int i7) {
        this.f57566g0.onBackPressed();
        return false;
    }

    public boolean onLeftUpKey(int i7) {
        AppListShowingBaseAdapter appListShowingBaseAdapter = this.f57569j0;
        if (appListShowingBaseAdapter == null) {
            return false;
        }
        appListShowingBaseAdapter.selectUpItem();
        return false;
    }

    public int onMiniCenterKey(int i7) {
        return -1;
    }

    public boolean onMiniLeftKey(int i7) {
        return false;
    }

    public boolean onMiniRightKey(int i7) {
        return false;
    }

    @Override // f5.d
    public void onPackageAdd(AppInfo appInfo) {
    }

    @Override // f5.d
    public void onPackageRemove(AppInfo appInfo) {
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        R(true);
    }

    public boolean onRightDownKey(int i7) {
        AppListShowingBaseAdapter appListShowingBaseAdapter;
        int selectPosition;
        View itemView;
        if (this.f57567h0 == null || (appListShowingBaseAdapter = this.f57569j0) == null || (itemView = this.f57569j0.getItemView((selectPosition = appListShowingBaseAdapter.getSelectPosition()))) == null) {
            return false;
        }
        this.f57567h0.performItemClick(itemView, selectPosition, selectPosition);
        return false;
    }

    public boolean onRightUpKey(int i7) {
        AppListShowingBaseAdapter appListShowingBaseAdapter = this.f57569j0;
        if (appListShowingBaseAdapter == null) {
            return false;
        }
        appListShowingBaseAdapter.selectDownItem();
        return false;
    }
}
