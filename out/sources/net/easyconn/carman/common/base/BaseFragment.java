package net.easyconn.carman.common.base;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import net.easyconn.carman.bridge.ActivityBridge;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseFragment extends Fragment {
    protected Activity mActivity;
    private BaseFragment mFromFragment;
    private int mRequestCode = 0;
    protected boolean isResultSet = false;

    public void finish() {
        ActivityBridge.getImpl().popTopFragment();
    }

    protected int getRequestCode() {
        return this.mRequestCode;
    }

    public abstract String getSelfTag();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = activity;
    }

    public abstract boolean onBackPressed();

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        GeneralUtil.onClearGlideMemory(x.a());
        super.onDetach();
    }

    protected void onFragmentResult(int i7, int i8, Bundle bundle) {
    }

    public void onPXCConnectStateChange(boolean z6) {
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

    public void onVisibilityChangedToUser(boolean z6, boolean z7) {
        String selfTag = getSelfTag();
        if ("LaunchPageFragment".equals(getSelfTag()) || "WelcomePageFragment".equals(getSelfTag())) {
            return;
        }
        if (z6) {
            if (selfTag != null) {
                net.easyconn.carman.i1.onPageStart(selfTag);
                StringBuilder sb = new StringBuilder();
                sb.append(selfTag);
                sb.append(" - display - ");
                sb.append(z7 ? "setUserVisibleHint" : "onResume");
                L.w(AnalyticsConstants.LOG_TAG, sb.toString());
                return;
            }
            return;
        }
        if (selfTag != null) {
            net.easyconn.carman.i1.onPageEnd(selfTag);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(selfTag);
            sb2.append(" - hidden - ");
            sb2.append(z7 ? "setUserVisibleHint" : "onPause");
            L.w(AnalyticsConstants.LOG_TAG, sb2.toString());
        }
    }

    public void onWifiDirectChange(boolean z6) {
    }

    protected void setFramgentResult(int i7, Bundle bundle) {
        int i8;
        BaseFragment baseFragment = this.mFromFragment;
        if (baseFragment == null || this.mActivity == null || (i8 = this.mRequestCode) == 0) {
            return;
        }
        baseFragment.onFragmentResult(i8, i7, bundle);
        this.isResultSet = true;
    }

    public void setFromFragment(BaseFragment baseFragment) {
        this.mFromFragment = baseFragment;
    }

    protected void setRequestCode(int i7) {
        this.mRequestCode = i7;
    }

    @Override // androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z6) {
        if (super.getFragmentManager() != null) {
            super.setUserVisibleHint(z6);
        }
        if (isResumed()) {
            onVisibilityChangedToUser(z6, true);
        }
    }
}
