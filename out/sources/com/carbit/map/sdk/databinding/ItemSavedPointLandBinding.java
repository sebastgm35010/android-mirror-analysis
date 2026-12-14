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
import com.carbit.map.sdk.db.entity.WayPointEntity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSavedPointLandBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected WayPointEntity mItem;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    protected ItemSavedPointLandBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.ivSnapshot = imageView;
        this.tvName = textView;
        this.tvTime = textView2;
    }

    public static ItemSavedPointLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSavedPointLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public WayPointEntity getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable WayPointEntity wayPointEntity);

    @Deprecated
    public static ItemSavedPointLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSavedPointLandBinding) ViewDataBinding.bind(obj, view, R.layout.item_saved_point_land);
    }

    @NonNull
    @Deprecated
    public static ItemSavedPointLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSavedPointLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_point_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSavedPointLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSavedPointLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSavedPointLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_point_land, null, false, obj);
    }
}
