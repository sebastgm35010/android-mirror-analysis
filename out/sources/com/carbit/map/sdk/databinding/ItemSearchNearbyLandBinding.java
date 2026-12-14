package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchNearbyItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchNearbyLandBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivCategoryIcon;

    @Bindable
    protected SearchNearbyItem mItem;

    @NonNull
    public final TextView tvCategoryName;

    protected ItemSearchNearbyLandBinding(Object obj, View view, int i7, ImageView imageView, TextView textView) {
        super(obj, view, i7);
        this.ivCategoryIcon = imageView;
        this.tvCategoryName = textView;
    }

    public static ItemSearchNearbyLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchNearbyLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public SearchNearbyItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable SearchNearbyItem searchNearbyItem);

    @Deprecated
    public static ItemSearchNearbyLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchNearbyLandBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_nearby_land);
    }

    @NonNull
    @Deprecated
    public static ItemSearchNearbyLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSearchNearbyLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_nearby_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSearchNearbyLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchNearbyLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchNearbyLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_nearby_land, null, false, obj);
    }
}
