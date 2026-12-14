package net.easyconn.carman.view.home;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import l2.j;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MapHelper;
import net.easyconn.carman.utils.SpUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import z2.m;

/* JADX INFO: loaded from: classes8.dex */
public class HomeNaviView extends FrameLayout implements x1.b {
    private static final String TAG = "HomeWidgetTalkBackDriverView";
    private boolean isGoCompany;
    private boolean isWrcAction;
    private LinearLayout ll_main;
    private h mActionListener;
    private ImageView mBackHome;
    private net.easyconn.carman.common.view.f mBackHomeClickListener;
    private View.OnLongClickListener mBackHomeLongClickListener;
    private Context mContext;
    private ImageView mGoCompany;
    private net.easyconn.carman.common.view.f mGoCompanyClickListener;
    private View.OnLongClickListener mGoCompanyLongClickListener;
    private LinearLayout mLoadingParent;
    private FrameLayout mNormalActionParent;
    private net.easyconn.carman.common.view.f mNormalActionParentListener;
    private View.OnLongClickListener mNormalActionParentLongListener;
    private LinearLayout mNormalDisplayParent;
    private LinearLayout mPlanActionParent;
    private ImageView mStopNavigation;
    private net.easyconn.carman.common.view.f mStopNavigationClickListener;
    private ImageView navi_icon;
    private int value;

    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (HomeNaviView.this.mActionListener == null) {
                return true;
            }
            HomeNaviView.this.mActionListener.n();
            return true;
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (HomeNaviView.this.mActionListener != null) {
                HomeNaviView.this.mActionListener.t();
            }
        }
    }

    class c extends net.easyconn.carman.common.view.f {
        c() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (HomeNaviView.this.mActionListener != null) {
                HomeNaviView.this.mActionListener.v(HomeNaviView.this.isWrcAction);
            }
            HomeNaviView.this.isWrcAction = false;
        }
    }

    class d implements View.OnLongClickListener {
        d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (HomeNaviView.this.mActionListener == null) {
                return true;
            }
            HomeNaviView.this.mActionListener.q();
            return true;
        }
    }

    class e extends net.easyconn.carman.common.view.f {
        e() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (HomeNaviView.this.mActionListener != null) {
                HomeNaviView.this.mActionListener.g(HomeNaviView.this.isWrcAction);
            }
            HomeNaviView.this.isWrcAction = false;
        }
    }

    class f implements View.OnLongClickListener {
        f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (HomeNaviView.this.mActionListener == null) {
                return true;
            }
            HomeNaviView.this.mActionListener.i();
            return true;
        }
    }

    class g extends net.easyconn.carman.common.view.f {
        g() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (HomeNaviView.this.mActionListener != null) {
                HomeNaviView.this.mActionListener.w();
            }
        }
    }

    public interface h {
        void g(boolean z6);

        void i();

        void n();

        void q();

        void t();

        void v(boolean z6);

        void w();
    }

    public HomeNaviView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNormalActionParentLongListener = new a();
        this.mNormalActionParentListener = new b();
        this.mBackHomeClickListener = new c();
        this.mBackHomeLongClickListener = new d();
        this.mGoCompanyClickListener = new e();
        this.mGoCompanyLongClickListener = new f();
        this.mStopNavigationClickListener = new g();
        this.mContext = context;
        init();
        this.value = j.c().d(this.mContext);
        j.c().g(this.mContext, this);
    }

    private void init() {
        if (getChildCount() > 0) {
            removeAllViews();
        }
        View.inflate(this.mContext, R.layout.home_widget_navi_view, this);
        initView();
        initListener();
        initParams();
    }

    private void initListener() {
        this.mNormalActionParent.setOnClickListener(this.mNormalActionParentListener);
        this.mNormalActionParent.setOnLongClickListener(this.mNormalActionParentLongListener);
        this.mBackHome.setOnClickListener(this.mBackHomeClickListener);
        this.mBackHome.setOnLongClickListener(this.mBackHomeLongClickListener);
        this.mGoCompany.setOnClickListener(this.mGoCompanyClickListener);
        this.mGoCompany.setOnLongClickListener(this.mGoCompanyLongClickListener);
        this.mStopNavigation.setOnClickListener(this.mStopNavigationClickListener);
    }

    private void initParams() {
        int i7 = getResources().getConfiguration().orientation;
    }

    private void initView() {
        this.ll_main = (LinearLayout) findViewById(R.id.ll_main);
        this.mNormalActionParent = (FrameLayout) findViewById(R.id.rl_action_normal);
        this.mNormalDisplayParent = (LinearLayout) findViewById(R.id.ll_normal);
        this.mLoadingParent = (LinearLayout) findViewById(R.id.ll_loading);
        this.mPlanActionParent = (LinearLayout) findViewById(R.id.ll_plan_action);
        this.mBackHome = (ImageView) findViewById(R.id.iv_back_home);
        this.mGoCompany = (ImageView) findViewById(R.id.iv_go_company);
        this.mStopNavigation = (ImageView) findViewById(R.id.iv_stop_navigation);
        this.navi_icon = (ImageView) findViewById(R.id.iv_navi_icon);
        setAllBackground(true);
    }

    private void setActionEnabled(boolean z6) {
        this.mBackHome.setEnabled(z6);
        this.mGoCompany.setEnabled(z6);
    }

    private void setAllBackground(boolean z6) {
        this.value = j.c().d(this.mContext);
        L.e(TAG, "-----setAllBackground-------------true" + this.value);
        if (TextUtils.isEmpty(SpUtil.getString(this.mContext, "which_map", ""))) {
            m.c();
        }
        if (this.value == 1) {
            this.ll_main.setBackgroundResource(R.drawable.driver_home_widget_navigation_bg);
            this.mNormalActionParent.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_full_bg);
            this.mBackHome.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part2_bg);
            this.mGoCompany.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part3_bg);
            this.mStopNavigation.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part4_bg);
        } else {
            this.ll_main.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part0_night_bg);
            this.mNormalActionParent.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_full_night_bg);
            this.mBackHome.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part2_night_bg);
            this.mGoCompany.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part3_night_bg);
            this.mStopNavigation.setBackgroundResource(net.easyconn.carman.common.R.drawable.home_view_base_land_part4_night_bg);
        }
        this.mBackHome.setVisibility(4);
        this.mGoCompany.setVisibility(4);
    }

    public LinearLayout getDefaultLightView() {
        return null;
    }

    public LinearLayout getHighLightView() {
        return null;
    }

    @Override // x1.b
    public void homeModelChange(int i7) {
        L.e(TAG, "---------homeModelChange---------" + i7);
        this.value = i7;
        setAllBackground(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventMainThread(String str) {
        if (TextUtils.equals(str, MapHelper.EVENT_NAV_APP_CHANGE)) {
            L.d(TAG, "event navi app changed");
            j.c().d(this.mContext);
            if (TextUtils.isEmpty(SpUtil.getString(this.mContext, "which_map", ""))) {
                m.c();
            }
        }
    }

    public void onGpsClose() {
    }

    public void onGpsLocationSuccess(float f7) {
    }

    public void onGpsOpen() {
    }

    public void onHomeResumeCarLock() {
    }

    public boolean onLeftUpClick(int i7) {
        if (i7 == -95) {
            this.mNormalActionParent.performClick();
            return false;
        }
        if (i7 != -93) {
            return false;
        }
        this.isWrcAction = true;
        if (this.isGoCompany) {
            this.mGoCompany.performClick();
            return false;
        }
        this.mBackHome.performClick();
        return false;
    }

    public void onNavigation() {
        this.mLoadingParent.setVisibility(8);
        this.mNormalDisplayParent.setVisibility(8);
        this.mNormalActionParent.setVisibility(8);
        setActionEnabled(true);
        this.mPlanActionParent.setVisibility(8);
        this.mStopNavigation.setVisibility(0);
    }

    public void onNavigationComplete() {
        this.mLoadingParent.setVisibility(8);
        this.mNormalDisplayParent.setVisibility(0);
        this.mNormalActionParent.setVisibility(0);
        setActionEnabled(true);
        this.mStopNavigation.setVisibility(8);
        this.mPlanActionParent.setVisibility(0);
    }

    public void onPlaningFailure() {
        setActionEnabled(true);
    }

    public void onRemove() {
    }

    public void onStartFollow() {
    }

    public void onStartLocation() {
        this.mStopNavigation.setVisibility(8);
        this.mPlanActionParent.setVisibility(0);
    }

    public void onStartNavigation() {
        this.mLoadingParent.setVisibility(8);
        this.mNormalDisplayParent.setVisibility(8);
        this.mNormalActionParent.setVisibility(8);
        setActionEnabled(true);
        this.mPlanActionParent.setVisibility(8);
        this.mStopNavigation.setVisibility(0);
    }

    public void onStartPlaning() {
        this.mNormalDisplayParent.setVisibility(8);
        this.mLoadingParent.setVisibility(0);
        this.mNormalActionParent.setVisibility(0);
        setActionEnabled(false);
    }

    public void onUpdateIconAction(boolean z6) {
        this.isGoCompany = z6;
        this.mLoadingParent.setVisibility(8);
        this.mNormalDisplayParent.setVisibility(0);
        this.mNormalActionParent.setVisibility(0);
    }

    public void setActionListener(h hVar) {
        this.mActionListener = hVar;
    }

    public boolean onLeftUpClick(int i7, boolean z6) {
        if (i7 == -95) {
            this.mNormalActionParent.performClick();
            return false;
        }
        if (i7 != -93) {
            return false;
        }
        this.isWrcAction = true;
        this.isGoCompany = z6;
        if (z6) {
            this.mGoCompany.performClick();
            return false;
        }
        this.mBackHome.performClick();
        return false;
    }

    public HomeNaviView(Context context) {
        super(context);
        this.mNormalActionParentLongListener = new a();
        this.mNormalActionParentListener = new b();
        this.mBackHomeClickListener = new c();
        this.mBackHomeLongClickListener = new d();
        this.mGoCompanyClickListener = new e();
        this.mGoCompanyLongClickListener = new f();
        this.mStopNavigationClickListener = new g();
        this.mContext = context;
        init();
        this.value = j.c().d(this.mContext);
        j.c().g(this.mContext, this);
        L.e(TAG, "-------HomeWidgetTalkBackDriverView-----" + this.value);
    }
}
