package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupPassInputBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final EditText edtInput;

    @Bindable
    protected TextViewBindingAdapter.AfterTextChanged mAfterTextChanged;

    @Bindable
    protected Boolean mIsJoin;

    @Bindable
    protected Boolean mSaveEnable;

    @Bindable
    protected String mTitle;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvTips;

    protected ViewGroupPassInputBinding(Object obj, View view, int i7, TextView textView, EditText editText, ToolbarView toolbarView, TextView textView2) {
        super(obj, view, i7);
        this.btnSave = textView;
        this.edtInput = editText;
        this.toolbar = toolbarView;
        this.tvTips = textView2;
    }

    public static ViewGroupPassInputBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupPassInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TextViewBindingAdapter.AfterTextChanged getAfterTextChanged() {
        return this.mAfterTextChanged;
    }

    @Nullable
    public Boolean getIsJoin() {
        return this.mIsJoin;
    }

    @Nullable
    public Boolean getSaveEnable() {
        return this.mSaveEnable;
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged);

    public abstract void setIsJoin(@Nullable Boolean bool);

    public abstract void setSaveEnable(@Nullable Boolean bool);

    public abstract void setTitle(@Nullable String str);

    @Deprecated
    public static ViewGroupPassInputBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupPassInputBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_pass_input);
    }

    @NonNull
    @Deprecated
    public static ViewGroupPassInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupPassInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_pass_input, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupPassInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupPassInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupPassInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_pass_input, null, false, obj);
    }
}
