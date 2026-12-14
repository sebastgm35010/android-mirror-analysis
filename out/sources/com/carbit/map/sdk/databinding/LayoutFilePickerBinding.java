package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LayoutFilePickerBinding extends ViewDataBinding {

    @NonNull
    public final RecyclerView dataList;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected Boolean mShowBack;

    @NonNull
    public final ToolbarView toolbar;

    protected LayoutFilePickerBinding(Object obj, View view, int i7, RecyclerView recyclerView, ToolbarView toolbarView) {
        super(obj, view, i7);
        this.dataList = recyclerView;
        this.toolbar = toolbarView;
    }

    public static LayoutFilePickerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static LayoutFilePickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public Boolean getShowBack() {
        return this.mShowBack;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setShowBack(@Nullable Boolean bool);

    @Deprecated
    public static LayoutFilePickerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutFilePickerBinding) ViewDataBinding.bind(obj, view, R.layout.layout_file_picker);
    }

    @NonNull
    @Deprecated
    public static LayoutFilePickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (LayoutFilePickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_file_picker, viewGroup, z6, obj);
    }

    @NonNull
    public static LayoutFilePickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutFilePickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutFilePickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_file_picker, null, false, obj);
    }
}
