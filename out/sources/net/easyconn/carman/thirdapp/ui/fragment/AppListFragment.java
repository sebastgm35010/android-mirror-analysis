package net.easyconn.carman.thirdapp.ui.fragment;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.common.base.BaseFragment;
import net.easyconn.carman.common.utils.CarmanDialogUtil;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.thirdapp.R;
import net.easyconn.carman.thirdapp.adapter.AppListViewPagerAdapter;
import net.easyconn.carman.thirdapp.entity.AppInfo;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public final class AppListFragment extends BaseFragment implements ViewPager.OnPageChangeListener, RadioGroup.OnCheckedChangeListener {
    private static final String TAG = "AppListFragment";
    private static b onAddAppListener;
    private static int page;
    PagerAdapter adapter;
    f5.c addAppListener;
    private ViewPager appListViewPager;
    FragmentManager childFragmentManager;
    AppShowingBaseFragment commonFragment;
    RadioButton existButton;
    private ImageView iv_back;
    private Activity mActivity;
    private PackageManager mPackgeManager;

    @NonNull
    f onBackClickListener = new a();
    private int position;
    RadioButton recommendButton;
    AppShowingBaseFragment recommendFragment;
    RadioGroup rg_appList;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            AppListFragment.this.mActivity.onBackPressed();
        }
    }

    public interface b {
    }

    private void addTableChangeListener() {
        this.rg_appList.setOnCheckedChangeListener(this);
    }

    private void exitAndAdd(@NonNull AppInfo appInfo) {
        this.addAppListener.b(appInfo.getPosition(), appInfo, new g5.f.h() { // from class: net.easyconn.carman.thirdapp.ui.fragment.a
            @Override // g5.f.h
            public final void a() {
                this.f57614a.lambda$exitAndAdd$0();
            }
        });
    }

    private void getBuddles() {
        if (getArguments() != null) {
            this.position = ((Integer) getArguments().get("position")).intValue();
        }
    }

    private void getExistFragment(@NonNull List<AppShowingBaseFragment> list) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        this.childFragmentManager = childFragmentManager;
        List<Fragment> fragments = childFragmentManager.getFragments();
        if (fragments == null) {
            return;
        }
        for (Fragment fragment : fragments) {
            if (this.commonFragment != null && this.recommendFragment != null) {
                return;
            }
            if (fragment instanceof AppShowingSystemFragment) {
                FragmentTransaction fragmentTransactionBeginTransaction = this.childFragmentManager.beginTransaction();
                AppShowingSystemFragment appShowingSystemFragment = (AppShowingSystemFragment) fragment;
                this.commonFragment = appShowingSystemFragment;
                appShowingSystemFragment.P(this);
                list.add(this.commonFragment);
                fragmentTransactionBeginTransaction.show(this.commonFragment).commitAllowingStateLoss();
            }
        }
    }

    private void getPackgeManager() {
        this.mPackgeManager = this.mActivity.getPackageManager();
    }

    public static int getPage() {
        return page;
    }

    private void initView(@NonNull View view) {
        this.iv_back = (ImageView) view.findViewById(R.id.iv_back);
        this.appListViewPager = (ViewPager) view.findViewById(R.id.vp_app_showing);
        this.rg_appList = (RadioGroup) view.findViewById(R.id.rg_app_list);
        this.recommendButton = (RadioButton) view.findViewById(R.id.rb_app_recommend);
        this.existButton = (RadioButton) view.findViewById(R.id.rb_app_exist);
        ArrayList arrayList = new ArrayList();
        getExistFragment(arrayList);
        if (this.commonFragment == null) {
            AppShowingSystemFragment appShowingSystemFragment = new AppShowingSystemFragment();
            this.commonFragment = appShowingSystemFragment;
            appShowingSystemFragment.P(this);
            arrayList.add(this.commonFragment);
        }
        setFragmentTitle();
        AppListViewPagerAdapter appListViewPagerAdapter = new AppListViewPagerAdapter(getChildFragmentManager(), arrayList);
        this.adapter = appListViewPagerAdapter;
        this.appListViewPager.setAdapter(appListViewPagerAdapter);
        this.appListViewPager.setCurrentItem(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$exitAndAdd$0() {
        this.mActivity.onBackPressed();
    }

    private void setFragmentTitle() {
        if (this.existButton != null) {
            this.rg_appList.removeView(this.recommendButton);
            this.existButton.setCompoundDrawables(null, null, null, null);
            this.existButton.setPadding(0, 0, 0, 0);
            this.existButton.setGravity(17);
            this.existButton.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.white));
        }
    }

    private void setListener() {
        this.iv_back.setOnClickListener(this.onBackClickListener);
        this.appListViewPager.addOnPageChangeListener(this);
    }

    public static void setPage(int i7) {
        page = i7;
    }

    protected void executeSystemAppClick(@NonNull AppInfo appInfo) {
        Bundle bundle = new Bundle();
        appInfo.setPosition(this.position);
        bundle.putParcelable("intent_add_app", appInfo);
        if (this.addAppListener != null) {
            exitAndAdd(appInfo);
        } else {
            setFramgentResult(2000, bundle);
            this.mActivity.onBackPressed();
        }
    }

    public AppShowingBaseFragment getChildTopFragment() {
        FragmentManager fragmentManager;
        ViewPager viewPager;
        PagerAdapter pagerAdapter = this.adapter;
        if (pagerAdapter == null || (fragmentManager = this.childFragmentManager) == null || (viewPager = this.appListViewPager) == null) {
            return null;
        }
        return (AppShowingBaseFragment) fragmentManager.findFragmentByTag(((AppListViewPagerAdapter) pagerAdapter).c(viewPager.getCurrentItem()));
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public String getSelfTag() {
        return "AppListFragment";
    }

    @Override // net.easyconn.carman.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = activity;
    }

    @Override // net.easyconn.carman.common.base.BaseFragment
    public boolean onBackPressed() {
        L.w(TAG, "applistFragment backpressed");
        return false;
    }

    public int onCenterKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return 0;
        }
        return childTopFragment.onCenterKey(i7);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i7) {
        if (i7 == R.id.rb_app_exist) {
            this.appListViewPager.setCurrentItem(0, true);
            setPage(0);
        } else if (i7 == R.id.rb_app_recommend) {
            this.appListViewPager.setCurrentItem(1, true);
            setPage(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.third_app_app_list, viewGroup, false);
        initView(viewInflate);
        addTableChangeListener();
        getPackgeManager();
        getBuddles();
        setListener();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        L.e(TAG, "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        CarmanDialogUtil.f();
    }

    public boolean onLeftDownKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onLeftDownKey(i7);
    }

    public boolean onLeftUpKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onLeftUpKey(i7);
    }

    public int onMiniCenterKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return 0;
        }
        return childTopFragment.onMiniCenterKey(i7);
    }

    public boolean onMiniLeftKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onMiniLeftKey(i7);
    }

    public boolean onMiniRightKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onMiniRightKey(i7);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i7, float f7, int i8) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i7) {
        RadioGroup radioGroup = this.rg_appList;
        if (radioGroup != null) {
            int childCount = radioGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                if (i8 != i7) {
                    ((RadioButton) this.rg_appList.getChildAt(i8)).setChecked(false);
                }
            }
            setPage(i7);
            ((RadioButton) this.rg_appList.getChildAt(i7)).setChecked(true);
        }
    }

    public boolean onRightDownKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onRightDownKey(i7);
    }

    public boolean onRightUpKey(int i7) {
        AppShowingBaseFragment childTopFragment = getChildTopFragment();
        if (childTopFragment == null) {
            return false;
        }
        return childTopFragment.onRightUpKey(i7);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        L.e(TAG, "onStop");
    }

    public void setAddAppListener(f5.c cVar) {
        this.addAppListener = cVar;
    }
}
