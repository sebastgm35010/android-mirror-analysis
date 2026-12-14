package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSearchRouteBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnByBike;

    @NonNull
    public final ImageButton btnByCar;

    @NonNull
    public final ImageButton btnByWalk;

    @NonNull
    public final LinearLayout llRouterMode;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected Boolean mIsCollected;

    @Bindable
    protected SearchResultItem mSearchRoute;

    @Bindable
    protected Boolean mSelectByBike;

    @Bindable
    protected Boolean mSelectByCar;

    @Bindable
    protected Boolean mSelectByWalk;

    @Bindable
    protected Boolean mShowImgRight;

    @NonNull
    public final MapView mapView;

    @NonNull
    public final RecyclerView recyclerView;

    @NonNull
    public final ConstraintLayout rgRouterMode;

    @NonNull
    public final TextView startNavi;

    @NonNull
    public final ToolbarView toolbar;

    protected ViewSearchRouteBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, LinearLayout linearLayout, MapView mapView, RecyclerView recyclerView, ConstraintLayout constraintLayout, TextView textView, ToolbarView toolbarView) {
        super(obj, view, i7);
        this.btnByBike = imageButton;
        this.btnByCar = imageButton2;
        this.btnByWalk = imageButton3;
        this.llRouterMode = linearLayout;
        this.mapView = mapView;
        this.recyclerView = recyclerView;
        this.rgRouterMode = constraintLayout;
        this.startNavi = textView;
        this.toolbar = toolbarView;
    }

    public static ViewSearchRouteBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public Boolean getIsCollected() {
        return this.mIsCollected;
    }

    @Nullable
    public SearchResultItem getSearchRoute() {
        return this.mSearchRoute;
    }

    @Nullable
    public Boolean getSelectByBike() {
        return this.mSelectByBike;
    }

    @Nullable
    public Boolean getSelectByCar() {
        return this.mSelectByCar;
    }

    @Nullable
    public Boolean getSelectByWalk() {
        return this.mSelectByWalk;
    }

    @Nullable
    public Boolean getShowImgRight() {
        return this.mShowImgRight;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setIsCollected(@Nullable Boolean bool);

    public abstract void setSearchRoute(@Nullable SearchResultItem searchResultItem);

    public abstract void setSelectByBike(@Nullable Boolean bool);

    public abstract void setSelectByCar(@Nullable Boolean bool);

    public abstract void setSelectByWalk(@Nullable Boolean bool);

    public abstract void setShowImgRight(@Nullable Boolean bool);

    @Deprecated
    public static ViewSearchRouteBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSearchRouteBinding) ViewDataBinding.bind(obj, view, R.layout.view_search_route);
    }

    @NonNull
    @Deprecated
    public static ViewSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSearchRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_route, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSearchRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_route, null, false, obj);
    }
}
