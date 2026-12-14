package com.carbit.base.ui.page;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.skin.base.SkinBaseActivity;

/* JADX INFO: loaded from: classes.dex */
public abstract class DataBindingActivity<V extends ViewDataBinding> extends SkinBaseActivity {
    public static boolean fitsSystemWindows = false;

    @NonNull
    protected V mBinding;

    protected abstract DataBindingConfig getDataBindingConfig();

    protected abstract void initData();

    protected abstract void initViewModel();

    @Override // com.carbit.skin.base.SkinBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        initViewModel();
        DataBindingConfig dataBindingConfig = getDataBindingConfig();
        V v6 = (V) DataBindingUtil.setContentView(this, dataBindingConfig.getLayout());
        v6.setLifecycleOwner(this);
        v6.setVariable(dataBindingConfig.getVmVariableId(), dataBindingConfig.getStateViewModel());
        SparseArray bindingParams = dataBindingConfig.getBindingParams();
        int size = bindingParams.size();
        for (int i7 = 0; i7 < size; i7++) {
            v6.setVariable(bindingParams.keyAt(i7), bindingParams.valueAt(i7));
        }
        this.mBinding = v6;
        v6.getRoot().setFitsSystemWindows(fitsSystemWindows);
        initData();
    }

    @Override // com.carbit.skin.base.SkinBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mBinding.unbind();
        this.mBinding = null;
    }

    @Override // com.carbit.skin.base.SkinBaseActivity, com.carbit.skin.ISkinUpdate
    public void onThemeUpdate() {
        super.onThemeUpdate();
        this.mBinding.invalidateAll();
    }
}
