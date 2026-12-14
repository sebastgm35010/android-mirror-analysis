package net.easyconn.carman.view;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.adapter.MyFragmentPagerAdapter;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.entity.ThirdAppModel;
import net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.fragment.AggregationPageFragment;
import net.easyconn.carman.thirdapp.ui.fragment.ThirdAppNewFragment;
import net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.PageSetting;

/* JADX INFO: loaded from: classes8.dex */
public class HomeViewPager extends RelativeLayout implements ViewPager.OnPageChangeListener, net.easyconn.carman.common.base.y0, LocaleLanguageChangeReceiver.a, g5.f.o, ThirdAppPageHelper.b {
    private static final String TAG = "HomeViewPager";
    private static int VIEWPAGER_PAGE_COUNT = 5;
    FragmentManager fragmentManager;
    LinearLayout.LayoutParams inLayoutParams;
    private boolean isLand;
    private boolean isLoad;
    public boolean isScrolling;
    RelativeLayout.LayoutParams layoutParams;
    private a mActionListener;
    private AggregationPageFragment mAggregationPageFragment;
    private final Context mContext;
    public ArrayList<Fragment> mFragmentLists;
    public MyFragmentPagerAdapter mFragmentPagerAdapter;
    private LayoutInflater mInflater;
    private LinearLayout mLl_ivContainer;
    private int mPosition;
    private Scroller mScroller;
    public ThroughViewPager mVp_homeviewpager;
    private float[] positionOffsets;
    private SparseArray<ThirdAppModel> thirdAppDatas;
    private ThirdAppNewFragment thirdAppNewFragment;

    public interface a {
    }

    public HomeViewPager(Context context) {
        super(context);
        this.mPosition = 0;
        this.isLoad = false;
        this.mContext = context;
        initView();
        initViewPager();
        setListener();
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            this.mScroller = (Scroller) declaredField.get(this.mVp_homeviewpager);
        } catch (IllegalAccessException e7) {
            L.e(TAG, e7);
        } catch (NoSuchFieldException e8) {
            L.e(TAG, e8);
        }
    }

    private void checkThirdAppDeleteState() {
        g5.f.b bVarC = g5.f.D().C();
        if (bVarC == null || !bVarC.b()) {
            return;
        }
        bVarC.d(false);
        this.thirdAppNewFragment.P().e(0);
    }

    private void getOrientation(Configuration configuration) {
        int i7 = configuration.orientation;
        if (i7 == 2) {
            this.isLand = true;
        } else if (i7 == 1) {
            this.isLand = false;
        }
        setViewPagerLayout(this.isLand);
    }

    private void initView() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.mInflater = layoutInflaterFrom;
        layoutInflaterFrom.inflate(R.layout.layout_homeviewpager, this);
        this.mVp_homeviewpager = (ThroughViewPager) findViewById(R.id.vp_homeviewpager);
        this.mLl_ivContainer = (LinearLayout) findViewById(R.id.ll_ivContainer);
    }

    private void initViewPager() {
        this.fragmentManager = ((BaseActivity) this.mContext).getSupportFragmentManager();
        this.mAggregationPageFragment = new AggregationPageFragment();
        this.thirdAppNewFragment = new ThirdAppNewFragment();
        ArrayList<Fragment> arrayList = new ArrayList<>();
        this.mFragmentLists = arrayList;
        arrayList.add(this.mAggregationPageFragment);
        this.mFragmentLists.add(this.thirdAppNewFragment);
        MyFragmentPagerAdapter myFragmentPagerAdapter = new MyFragmentPagerAdapter(((BaseActivity) this.mContext).getSupportFragmentManager(), this.mFragmentLists);
        this.mFragmentPagerAdapter = myFragmentPagerAdapter;
        this.mVp_homeviewpager.setAdapter(myFragmentPagerAdapter);
        getOrientation(getResources().getConfiguration());
        PageSetting.T_BEGIN = this.mFragmentLists.size() - 1;
        if (((BaseActivity) this.mContext).k0()) {
            postTask();
            this.isLoad = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRefreshThirdApp$2() {
        VIEWPAGER_PAGE_COUNT = g5.f.D().G();
        refrashIndecator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postTask$0() {
        if (this.thirdAppNewFragment.P() != null) {
            this.thirdAppNewFragment.P().w(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setCurrentItemPost$1(int i7) {
        this.mVp_homeviewpager.setCurrentItem(i7, true);
    }

    private void postTask() {
        List listY = g5.f.D().y();
        L.p(TAG, "holder.size() = " + listY.size());
        if (listY.size() > 1) {
            onRefreshThirdApp();
        } else {
            g5.f.D().J(this);
        }
        postDelayed(new Runnable() { // from class: net.easyconn.carman.view.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f58373b.lambda$postTask$0();
            }
        }, 150L);
    }

    private void refrashIndecator() {
        L.e(TAG, "======refrashIndecator======");
        if (this.layoutParams == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            this.layoutParams = layoutParams;
            layoutParams.addRule(14);
        }
        if (this.inLayoutParams == null) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            this.inLayoutParams = layoutParams2;
            layoutParams2.setMargins((int) this.mContext.getResources().getDimension(net.easyconn.carman.common.R.dimen.f54081x5), 0, 5, 0);
        }
        this.mLl_ivContainer.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        for (int i7 = 0; i7 < VIEWPAGER_PAGE_COUNT; i7++) {
            ImageView imageView = new ImageView(this.mContext);
            if (this.mPosition == (l2.x.a(this.mContext, this.mLl_ivContainer) ? (VIEWPAGER_PAGE_COUNT - i7) - 1 : i7)) {
                imageView.setImageResource(R.drawable.home_view_pager_select);
            } else {
                imageView.setImageResource(R.drawable.home_view_pager_normal);
            }
            linearLayout.addView(imageView, this.inLayoutParams);
        }
        this.mLl_ivContainer.addView(linearLayout, this.layoutParams);
    }

    private void setListener() {
        LocaleLanguageChangeReceiver.b(this);
        this.mVp_homeviewpager.setOnPageChangeListener(this);
    }

    private void setViewPagerLayout(boolean z6) {
        this.mLl_ivContainer.setVisibility(0);
        if (z6) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x932));
            layoutParams.bottomMargin = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x30);
            layoutParams.addRule(2, R.id.ll_ivContainer);
            this.mVp_homeviewpager.setLayoutParams(layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, ((int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x624)) * 2);
        layoutParams2.bottomMargin = (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x30);
        layoutParams2.addRule(2, R.id.ll_ivContainer);
        this.mVp_homeviewpager.setLayoutParams(layoutParams2);
    }

    public AggregationPageFragment getAggregationPageFragment() {
        return this.mFragmentPagerAdapter.a();
    }

    public int getCurrentItem() {
        return this.mVp_homeviewpager.getCurrentItem();
    }

    public Fragment getPrimaryItem() {
        return this.mFragmentPagerAdapter.b();
    }

    public boolean isOnHomeWidgetDriver() {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            return aggregationPageFragment.P();
        }
        return false;
    }

    @Override // net.easyconn.carman.common.receiver.LocaleLanguageChangeReceiver.a
    public void languageChanged() {
        onRefreshThirdApp();
    }

    public void naviRouteAgain() {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.Q();
        }
    }

    public void onAddUserFragment() {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.R();
        }
    }

    @Override // net.easyconn.carman.common.base.y0
    public boolean onBackPressed() {
        L.p(TAG, "onBackPressed");
        ActivityResultCaller primaryItem = getPrimaryItem();
        if (primaryItem == null || !(primaryItem instanceof net.easyconn.carman.common.base.y0)) {
            return false;
        }
        if (((net.easyconn.carman.common.base.y0) primaryItem).onBackPressed()) {
            return true;
        }
        ThroughViewPager throughViewPager = this.mVp_homeviewpager;
        if (throughViewPager == null || throughViewPager.getCurrentItem() <= 0) {
            return false;
        }
        throughViewPager.setCurrentItem(throughViewPager.getCurrentItem() - 1, true);
        return true;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mLl_ivContainer.getVisibility() == 8) {
            return;
        }
        getOrientation(configuration);
    }

    public void onFragmentBackPressed(boolean z6) {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.S(z6);
        }
    }

    public void onHomeActivityPause() {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.T();
        }
    }

    public void onHomeActivityResume() {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.U();
        }
    }

    public void onLeftMenuHomeClick(int i7) {
        if (getCurrentItem() != 0) {
            setCurrentItem(0);
        }
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.V(i7);
        }
    }

    @Override // net.easyconn.carman.thirdapp.ui.help.ThirdAppPageHelper.b
    public void onPageChange(int i7, int i8) {
        VIEWPAGER_PAGE_COUNT = i7;
        this.mPosition = i8;
        refrashIndecator();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i7) {
        this.isScrolling = i7 != 0;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i7, float f7, int i8) {
        this.positionOffsets = new float[]{i7, f7};
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i7) {
        ImageView imageView;
        this.mPosition = i7;
        for (int i8 = 0; i8 < VIEWPAGER_PAGE_COUNT; i8++) {
            LinearLayout linearLayout = (LinearLayout) this.mLl_ivContainer.getChildAt(0);
            if (linearLayout != null && (imageView = (ImageView) linearLayout.getChildAt(i8)) != null) {
                if (i7 == (l2.x.a(this.mContext, this.mLl_ivContainer) ? (VIEWPAGER_PAGE_COUNT - i8) - 1 : i8)) {
                    imageView.setImageResource(R.drawable.home_view_pager_select);
                } else {
                    imageView.setImageResource(R.drawable.home_view_pager_normal);
                }
            }
        }
        checkThirdAppDeleteState();
    }

    @Override // g5.f.o
    public void onRefreshThirdApp() {
        ((BaseActivity) this.mContext).runOnUiThread(new Runnable() { // from class: net.easyconn.carman.view.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f58377b.lambda$onRefreshThirdApp$2();
            }
        });
    }

    public void onSettingChange(String str, int i7) {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.W(str, i7);
        }
    }

    public void onTopFragmentPop(int i7, String str) {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.Y(i7, str);
        }
    }

    public void refreshThirdApps() {
        onRefreshThirdApp();
    }

    public void setCurrentItem(int i7) {
        this.mVp_homeviewpager.setCurrentItem(i7, false);
    }

    public void setCurrentItemPost(final int i7) {
        post(new Runnable() { // from class: net.easyconn.carman.view.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f58380b.lambda$setCurrentItemPost$1(i7);
            }
        });
    }

    public void setOnPageSelectedListener(a aVar) {
    }

    public void setScrollEnabled(boolean z6) {
        this.mVp_homeviewpager.setScanScroll(z6);
        this.mLl_ivContainer.setVisibility(z6 ? 0 : 8);
    }

    public void onSettingChange(String str, boolean z6) {
        AggregationPageFragment aggregationPageFragment = this.mAggregationPageFragment;
        if (aggregationPageFragment != null) {
            aggregationPageFragment.X(str, z6);
        }
    }

    public HomeViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPosition = 0;
        this.isLoad = false;
        this.mContext = context;
        initView();
        initViewPager();
        setListener();
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            this.mScroller = (Scroller) declaredField.get(this.mVp_homeviewpager);
        } catch (IllegalAccessException e7) {
            L.e(TAG, e7);
        } catch (NoSuchFieldException e8) {
            L.e(TAG, e8);
        }
    }
}
