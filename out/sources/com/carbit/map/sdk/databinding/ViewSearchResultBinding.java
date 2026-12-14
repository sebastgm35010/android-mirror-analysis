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
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSearchResultBinding extends ViewDataBinding {

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected String mDetailAddress;

    @Bindable
    protected Boolean mDetailCollected;

    @Bindable
    protected String mDetailDistance;

    @Bindable
    protected String mDetailName;

    @Bindable
    protected Boolean mDetailVisiable;

    @Bindable
    protected String mSearchTitle;

    @NonNull
    public final MapView mapView;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final ToolbarView toolbar;

    protected ViewSearchResultBinding(Object obj, View view, int i7, MapView mapView, RecyclerView recyclerView, ToolbarView toolbarView) {
        super(obj, view, i7);
        this.mapView = mapView;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
    }

    public static ViewSearchResultBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public String getDetailAddress() {
        return this.mDetailAddress;
    }

    @Nullable
    public Boolean getDetailCollected() {
        return this.mDetailCollected;
    }

    @Nullable
    public String getDetailDistance() {
        return this.mDetailDistance;
    }

    @Nullable
    public String getDetailName() {
        return this.mDetailName;
    }

    @Nullable
    public Boolean getDetailVisiable() {
        return this.mDetailVisiable;
    }

    @Nullable
    public String getSearchTitle() {
        return this.mSearchTitle;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setDetailAddress(@Nullable String str);

    public abstract void setDetailCollected(@Nullable Boolean bool);

    public abstract void setDetailDistance(@Nullable String str);

    public abstract void setDetailName(@Nullable String str);

    public abstract void setDetailVisiable(@Nullable Boolean bool);

    public abstract void setSearchTitle(@Nullable String str);

    @Deprecated
    public static ViewSearchResultBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSearchResultBinding) ViewDataBinding.bind(obj, view, R.layout.view_search_result);
    }

    @NonNull
    @Deprecated
    public static ViewSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_result, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_result, null, false, obj);
    }
}
