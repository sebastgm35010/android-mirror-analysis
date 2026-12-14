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
import com.scwang.smartrefresh.layout.SmartRefreshLayout;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewExploreBinding extends ViewDataBinding {

    @NonNull
    public final SmartRefreshLayout layoutRefresh;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected String mFilter;

    @Bindable
    protected Boolean mPointSwitch;

    @Bindable
    protected Boolean mShowFilter;

    @Bindable
    protected Boolean mTrackSwitch;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvFilter;

    @NonNull
    public final TextView tvFilterLabel;

    @NonNull
    public final TextView tvFilterLikes;

    @NonNull
    public final TextView tvFilterRating;

    @NonNull
    public final TextView tvFilterTime;

    @NonNull
    public final TextView tvPoints;

    @NonNull
    public final TextView tvTracks;

    protected ViewExploreBinding(Object obj, View view, int i7, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7) {
        super(obj, view, i7);
        this.layoutRefresh = smartRefreshLayout;
        this.recyclerView = recyclerView;
        this.toolbar = toolbarView;
        this.tvFilter = textView;
        this.tvFilterLabel = textView2;
        this.tvFilterLikes = textView3;
        this.tvFilterRating = textView4;
        this.tvFilterTime = textView5;
        this.tvPoints = textView6;
        this.tvTracks = textView7;
    }

    public static ViewExploreBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewExploreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public String getFilter() {
        return this.mFilter;
    }

    @Nullable
    public Boolean getPointSwitch() {
        return this.mPointSwitch;
    }

    @Nullable
    public Boolean getShowFilter() {
        return this.mShowFilter;
    }

    @Nullable
    public Boolean getTrackSwitch() {
        return this.mTrackSwitch;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setFilter(@Nullable String str);

    public abstract void setPointSwitch(@Nullable Boolean bool);

    public abstract void setShowFilter(@Nullable Boolean bool);

    public abstract void setTrackSwitch(@Nullable Boolean bool);

    @Deprecated
    public static ViewExploreBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewExploreBinding) ViewDataBinding.bind(obj, view, R.layout.view_explore);
    }

    @NonNull
    @Deprecated
    public static ViewExploreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewExploreBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewExploreBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewExploreBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewExploreBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore, null, false, obj);
    }
}
