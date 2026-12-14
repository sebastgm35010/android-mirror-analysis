package com.carbit.base.ui.page;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.skin.base.SkinBaseFragment;

/* JADX INFO: loaded from: classes.dex */
public abstract class DataBindingFragment<V extends ViewDataBinding> extends SkinBaseFragment {
    protected AppCompatActivity mActivity;

    @NonNull
    protected V mBinding;

    protected abstract DataBindingConfig getDataBindingConfig();

    protected abstract void initData();

    protected abstract void initViewModel();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mActivity = (AppCompatActivity) context;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        initViewModel();
        DataBindingConfig dataBindingConfig = getDataBindingConfig();
        V v6 = (V) DataBindingUtil.inflate(layoutInflater, dataBindingConfig.getLayout(), viewGroup, false);
        v6.setLifecycleOwner(this);
        v6.setVariable(dataBindingConfig.getVmVariableId(), dataBindingConfig.getStateViewModel());
        SparseArray bindingParams = dataBindingConfig.getBindingParams();
        int size = bindingParams.size();
        for (int i7 = 0; i7 < size; i7++) {
            v6.setVariable(bindingParams.keyAt(i7), bindingParams.valueAt(i7));
        }
        this.mBinding = v6;
        initData();
        return v6.getRoot();
    }

    @Override // com.carbit.skin.base.SkinBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mBinding.unbind();
        this.mBinding = null;
    }

    @Override // com.carbit.skin.base.SkinBaseFragment, com.carbit.skin.ISkinUpdate
    public void onThemeUpdate() {
        super.onThemeUpdate();
        this.mBinding.invalidateAll();
    }
}
