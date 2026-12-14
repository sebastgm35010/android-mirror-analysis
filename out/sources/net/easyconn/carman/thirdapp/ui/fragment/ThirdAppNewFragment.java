package net.easyconn.carman.thirdapp.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import g5.f;
import g5.p;
import java.util.Calendar;
import java.util.List;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.base.y0;
import net.easyconn.carman.common.orientation.ScreenMonitor;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.thirdapp.receiver.InstallAppBroadcastReceiver;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;
import net.easyconn.carman.utils.Accounts;

/* JADX INFO: loaded from: classes8.dex */
public class ThirdAppNewFragment extends BaseFragment implements f5.e, y0 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ViewPager f57606g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private p f57607h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ThirdAppPageHelper f57608i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ScreenMonitor f57609j0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private long f57605f0 = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private View.OnTouchListener f57610k0 = new a();

    class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57611b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final int f57612f0 = 500;

        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            f.b bVarC;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f57611b = System.currentTimeMillis();
            } else if (action == 1 && (bVarC = f.D().C()) != null && bVarC.b() && System.currentTimeMillis() - this.f57611b < 500) {
                bVarC.d(false);
                ThirdAppNewFragment.this.f57608i0.e(0);
            }
            return false;
        }
    }

    private void Q() {
        InstallAppBroadcastReceiver.h(this.f57608i0);
        U();
        this.f57606g0.setOnTouchListener(this.f57610k0);
    }

    private void R() {
        if (this.f57607h0 == null) {
            this.f57607h0 = new p(this.mActivity, this);
        }
        if (this.f57608i0 == null) {
            this.f57608i0 = new ThirdAppPageHelper(this.mActivity, this.f57606g0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(AppInfo appInfo) {
        this.f57608i0.r(appInfo.getPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T() {
        this.f57608i0.h();
    }

    private void U() {
        if (this.f57609j0 == null) {
            ScreenMonitor screenMonitor = new ScreenMonitor();
            this.f57609j0 = screenMonitor;
            screenMonitor.a(this.mActivity);
        }
    }

    private void V() {
        ScreenMonitor screenMonitor = this.f57609j0;
        if (screenMonitor != null) {
            screenMonitor.b(this.mActivity);
        }
    }

    private void initData() {
        this.f57607h0.a();
    }

    private void initView(View view) {
        this.f57606g0 = (ViewPager) view.findViewById(R.id.vp_app);
    }

    public ThirdAppPageHelper P() {
        return this.f57608i0;
    }

    @Override // f5.e
    public void b(int i7) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.f57605f0 > 1000) {
            this.f57605f0 = timeInMillis;
            Bundle bundle = new Bundle();
            bundle.putInt("position", i7 + (this.f57608i0.f() * 4));
            ((BaseActivity) this.mActivity).T(bundle, this, new AppListFragment(), 1000);
        }
    }

    @Override // f5.e
    public void f(List list) {
        if (this.mActivity == null || !isAdded()) {
            return;
        }
        this.mActivity.runOnUiThread(new Runnable() { // from class: net.easyconn.carman.thirdapp.ui.fragment.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f57617b.T();
            }
        });
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "ThirdAppNewFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        f.b bVarC = f.D().C();
        if (bVarC == null || !bVarC.b()) {
            return false;
        }
        bVarC.d(false);
        this.f57608i0.e(0);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewPager viewPager = new ViewPager(this.mActivity);
        viewPager.setId(R.id.vp_app);
        initView(viewPager);
        R();
        Q();
        return viewPager;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        V();
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    protected void onFragmentResult(int i7, int i8, Bundle bundle) {
        super.onFragmentResult(i7, i8, bundle);
        if (i7 == 1000 && i8 == 2000 && bundle != null) {
            final AppInfo appInfo = (AppInfo) bundle.get("intent_add_app");
            if (appInfo == null) {
                l2.e.c(getActivity(), getResources().getString(net.easyconn.carman.thirdapp.R.string.third_app_failuer_add_app));
                return;
            }
            appInfo.setIs_landscape_srceen(1);
            String userId = Accounts.getUserId(getActivity());
            if (!TextUtils.isEmpty(userId)) {
                appInfo.setUserId(userId);
            }
            f.D().b(appInfo.getPosition(), appInfo, new f.h() { // from class: net.easyconn.carman.thirdapp.ui.fragment.e
                @Override // g5.f.h
                public final void a() {
                    this.f57618a.S(appInfo);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        initData();
    }
}
