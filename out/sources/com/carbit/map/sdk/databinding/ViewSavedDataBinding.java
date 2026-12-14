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
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSavedDataBinding extends ViewDataBinding {

    @Bindable
    protected RecyclerView.Adapter mDataAdapter;

    @Bindable
    protected Boolean mLogSwitch;

    @Bindable
    protected Boolean mPlanSwitch;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvLogs;

    @NonNull
    public final TextView tvPlans;

    protected ViewSavedDataBinding(Object obj, View view, int i7, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.recyclerView = recyclerView;
        this.toolbar = toolbarView;
        this.tvLogs = textView;
        this.tvPlans = textView2;
    }

    public static ViewSavedDataBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSavedDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getDataAdapter() {
        return this.mDataAdapter;
    }

    @Nullable
    public Boolean getLogSwitch() {
        return this.mLogSwitch;
    }

    @Nullable
    public Boolean getPlanSwitch() {
        return this.mPlanSwitch;
    }

    public abstract void setDataAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setLogSwitch(@Nullable Boolean bool);

    public abstract void setPlanSwitch(@Nullable Boolean bool);

    @Deprecated
    public static ViewSavedDataBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSavedDataBinding) ViewDataBinding.bind(obj, view, R.layout.view_saved_data);
    }

    @NonNull
    @Deprecated
    public static ViewSavedDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSavedDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_saved_data, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSavedDataBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSavedDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSavedDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_saved_data, null, false, obj);
    }
}
