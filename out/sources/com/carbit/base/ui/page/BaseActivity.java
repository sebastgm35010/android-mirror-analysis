package com.carbit.base.ui.page;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.blankj.utilcode.util.ActivityUtils;
import com.blankj.utilcode.util.AdaptScreenUtils;
import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.ScreenUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.BaseApplication;
import com.carbit.base.R;
import com.carbit.base.ui.page.BaseViewModel;
import com.carbit.base.ui.view.VersionWaterMarkView;
import com.carbit.base.utils.XPopupUtil;
import com.lxj.xpopup.impl.LoadingPopupView;
import java.lang.reflect.ParameterizedType;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseActivity<V extends ViewDataBinding, VM extends BaseViewModel> extends DataBindingActivity<V> {
    private static final String TAG = "BaseActivity";
    private ViewModelProvider mActivityProvider;
    private ViewModelProvider mApplicationProvider;
    protected Handler mMainThreadHandler;

    @Nullable
    private LoadingPopupView popup;

    @NonNull
    protected VM vm;

    private void addMarkView() {
        VersionWaterMarkView versionWaterMarkView = new VersionWaterMarkView(this);
        versionWaterMarkView.setId(R.id.mark_view);
        versionWaterMarkView.init();
        if (this.mBinding.getRoot() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.mBinding.getRoot();
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.constrainWidth(versionWaterMarkView.getId(), 0);
            constraintSet.constrainHeight(versionWaterMarkView.getId(), 0);
            constraintSet.connect(versionWaterMarkView.getId(), 3, 0, 3, 0);
            constraintSet.connect(versionWaterMarkView.getId(), 6, 0, 6, 0);
            constraintSet.connect(versionWaterMarkView.getId(), 4, 0, 4, 0);
            constraintSet.connect(versionWaterMarkView.getId(), 7, 0, 7, 0);
            constraintLayout.addView(versionWaterMarkView);
            constraintSet.applyTo(constraintLayout);
            return;
        }
        if (this.mBinding.getRoot() instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) this.mBinding.getRoot();
            versionWaterMarkView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(versionWaterMarkView);
        } else if (this.mBinding.getRoot() instanceof RelativeLayout) {
            RelativeLayout relativeLayout = (RelativeLayout) this.mBinding.getRoot();
            versionWaterMarkView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            relativeLayout.addView(versionWaterMarkView);
        }
    }

    private Application checkApplication(Activity activity) {
        Application application = activity.getApplication();
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("Your activity/fragment is not yet attached to Application. You can't request ViewModel before onCreate call.");
    }

    private ViewModelProvider.Factory getAppFactory(Activity activity) {
        return ViewModelProvider.AndroidViewModelFactory.getInstance(checkApplication(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewModel$0(Boolean bool) {
        if (bool.booleanValue()) {
            this.popup = XPopupUtil.INSTANCE.showLoadingDialog(null);
        } else {
            XPopupUtil.INSTANCE.dismissLoadingDialog(this.popup);
        }
    }

    protected <T extends BaseViewModel> T getActivityScopeViewModel(@NonNull Class<T> cls) {
        if (this.mActivityProvider == null) {
            this.mActivityProvider = new ViewModelProvider(this);
        }
        return (T) this.mActivityProvider.get(cls);
    }

    public <T extends ViewModel> T getApplicationScopeViewModel(@NonNull Class<T> cls) {
        if (this.mApplicationProvider == null) {
            this.mApplicationProvider = new ViewModelProvider((BaseApplication) getApplicationContext(), getAppFactory(this));
        }
        return (T) this.mApplicationProvider.get(cls);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return ScreenUtils.isPortrait() ? AdaptScreenUtils.adaptWidth(super.getResources(), 360) : AdaptScreenUtils.adaptHeight(super.getResources(), 640);
    }

    @Override // com.carbit.base.ui.page.DataBindingActivity
    protected void initViewModel() {
        VM vm = (VM) getActivityScopeViewModel((Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[1]);
        this.vm = vm;
        if (vm != null) {
            vm.parseArgs(getIntent().getExtras());
        }
        this.vm.showLoading.observe(this, new Observer() { // from class: com.carbit.base.ui.page.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f1908a.lambda$initViewModel$0((Boolean) obj);
            }
        });
    }

    @Override // com.carbit.base.ui.page.DataBindingActivity, com.carbit.skin.base.SkinBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        this.mMainThreadHandler = new Handler(getMainLooper());
        super.onCreate(bundle);
        BarUtils.setStatusBarColor(this, 0);
        BarUtils.setStatusBarLightMode((Activity) this, true);
        if (!useRequestedOrientationBySelf()) {
            setRequestedOrientation(0);
            if (getApplication() instanceof BaseApplication) {
                if (((BaseApplication) getApplication()).land) {
                    setRequestedOrientation(0);
                } else {
                    setRequestedOrientation(1);
                }
            }
        }
        ActivityUtils.addActivityLifecycleCallbacks(this, new Utils.ActivityLifecycleCallbacks() { // from class: com.carbit.base.ui.page.BaseActivity.1
            @Override // com.blankj.utilcode.util.Utils.ActivityLifecycleCallbacks
            public void onActivityCreated(@NonNull Activity activity) {
                L.d(BaseActivity.TAG, "onActivityCreated-> " + activity.getClass().getSimpleName());
            }

            @Override // com.blankj.utilcode.util.Utils.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NonNull Activity activity) {
                L.d(BaseActivity.TAG, "onActivityDestroyed-> " + activity.getClass().getSimpleName());
            }
        });
    }

    protected void openUrlInBrowser(String str) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
    }

    protected void toggleSoftInput() {
        ((InputMethodManager) getSystemService("input_method")).toggleSoftInput(0, 2);
    }

    public boolean useRequestedOrientationBySelf() {
        return false;
    }
}
