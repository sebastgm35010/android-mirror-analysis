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
public abstract class ViewGroupListBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnCreate;

    @NonNull
    public final TextView btnSearch;

    @NonNull
    public final View line1;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected Boolean mShowEmpty;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvEmpty;

    @NonNull
    public final TextView tvTips;

    protected ViewGroupListBinding(Object obj, View view, int i7, TextView textView, TextView textView2, View view2, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView3, TextView textView4) {
        super(obj, view, i7);
        this.btnCreate = textView;
        this.btnSearch = textView2;
        this.line1 = view2;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
        this.tvEmpty = textView3;
        this.tvTips = textView4;
    }

    public static ViewGroupListBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public Boolean getShowEmpty() {
        return this.mShowEmpty;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setShowEmpty(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupListBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupListBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_list);
    }

    @NonNull
    @Deprecated
    public static ViewGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_list, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_list, null, false, obj);
    }
}
