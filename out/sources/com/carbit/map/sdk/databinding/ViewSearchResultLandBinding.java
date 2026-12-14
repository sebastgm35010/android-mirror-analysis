package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSearchResultLandBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCollect;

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

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final ConstraintLayout vgDetail;

    protected ViewSearchResultLandBinding(Object obj, View view, int i7, ImageButton imageButton, MapView mapView, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout) {
        super(obj, view, i7);
        this.btnCollect = imageButton;
        this.mapView = mapView;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
        this.tvAddress = textView;
        this.tvDistance = textView2;
        this.tvName = textView3;
        this.vgDetail = constraintLayout;
    }

    public static ViewSearchResultLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSearchResultLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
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
    public static ViewSearchResultLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSearchResultLandBinding) ViewDataBinding.bind(obj, view, R.layout.view_search_result_land);
    }

    @NonNull
    @Deprecated
    public static ViewSearchResultLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSearchResultLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_result_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSearchResultLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSearchResultLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSearchResultLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_result_land, null, false, obj);
    }
}
