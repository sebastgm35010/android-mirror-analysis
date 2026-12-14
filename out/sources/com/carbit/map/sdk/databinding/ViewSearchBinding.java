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
import androidx.viewpager2.widget.ViewPager2;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSearchBinding extends ViewDataBinding {

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected Boolean mShowRecycler;

    @Bindable
    protected Integer mTabSelected;

    @NonNull
    public final ViewPager2 pager;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvCollect;

    @NonNull
    public final TextView tvHistory;

    @NonNull
    public final TextView tvNearby;

    @NonNull
    public final View vCollect;

    @NonNull
    public final View vHistory;

    @NonNull
    public final View vNearby;

    protected ViewSearchBinding(Object obj, View view, int i7, ViewPager2 viewPager2, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView, TextView textView2, TextView textView3, View view2, View view3, View view4) {
        super(obj, view, i7);
        this.pager = viewPager2;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
        this.tvCollect = textView;
        this.tvHistory = textView2;
        this.tvNearby = textView3;
        this.vCollect = view2;
        this.vHistory = view3;
        this.vNearby = view4;
    }

    public static ViewSearchBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public Boolean getShowRecycler() {
        return this.mShowRecycler;
    }

    @Nullable
    public Integer getTabSelected() {
        return this.mTabSelected;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setShowRecycler(@Nullable Boolean bool);

    public abstract void setTabSelected(@Nullable Integer num);

    @Deprecated
    public static ViewSearchBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSearchBinding) ViewDataBinding.bind(obj, view, R.layout.view_search);
    }

    @NonNull
    @Deprecated
    public static ViewSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search, null, false, obj);
    }
}
