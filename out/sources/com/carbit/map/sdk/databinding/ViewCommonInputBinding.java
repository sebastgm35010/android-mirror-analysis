package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ClearEditTextView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewCommonInputBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final ClearEditTextView edtInput;

    @Bindable
    protected String mTitle;

    @NonNull
    public final ToolbarView toolbar;

    protected ViewCommonInputBinding(Object obj, View view, int i7, TextView textView, ClearEditTextView clearEditTextView, ToolbarView toolbarView) {
        super(obj, view, i7);
        this.btnSave = textView;
        this.edtInput = clearEditTextView;
        this.toolbar = toolbarView;
    }

    public static ViewCommonInputBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewCommonInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setTitle(@Nullable String str);

    @Deprecated
    public static ViewCommonInputBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewCommonInputBinding) ViewDataBinding.bind(obj, view, R.layout.view_common_input);
    }

    @NonNull
    @Deprecated
    public static ViewCommonInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewCommonInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_common_input, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewCommonInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewCommonInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewCommonInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_common_input, null, false, obj);
    }
}
