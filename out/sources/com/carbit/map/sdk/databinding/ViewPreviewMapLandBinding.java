package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewPreviewMapLandBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivPointIcon;

    @Bindable
    protected Boolean mShowPointIcon;

    @NonNull
    public final MapView mapView;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final FrameLayout vgDetail;

    @NonNull
    public final FrameLayout vgNext;

    protected ViewPreviewMapLandBinding(Object obj, View view, int i7, ImageView imageView, MapView mapView, ToolbarView toolbarView, FrameLayout frameLayout, FrameLayout frameLayout2) {
        super(obj, view, i7);
        this.ivPointIcon = imageView;
        this.mapView = mapView;
        this.toolbar = toolbarView;
        this.vgDetail = frameLayout;
        this.vgNext = frameLayout2;
    }

    public static ViewPreviewMapLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewPreviewMapLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getShowPointIcon() {
        return this.mShowPointIcon;
    }

    public abstract void setShowPointIcon(@Nullable Boolean bool);

    @Deprecated
    public static ViewPreviewMapLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewPreviewMapLandBinding) ViewDataBinding.bind(obj, view, R.layout.view_preview_map_land);
    }

    @NonNull
    @Deprecated
    public static ViewPreviewMapLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewPreviewMapLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_preview_map_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewPreviewMapLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewPreviewMapLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewPreviewMapLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_preview_map_land, null, false, obj);
    }
}
