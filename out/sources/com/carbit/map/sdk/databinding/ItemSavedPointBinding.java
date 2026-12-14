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
public abstract class ItemSavedPointBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected WayPointEntity mItem;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    protected ItemSavedPointBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.ivSnapshot = imageView;
        this.tvName = textView;
        this.tvTime = textView2;
    }

    public static ItemSavedPointBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSavedPointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public WayPointEntity getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable WayPointEntity wayPointEntity);

    @Deprecated
    public static ItemSavedPointBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSavedPointBinding) ViewDataBinding.bind(obj, view, R.layout.item_saved_point);
    }

    @NonNull
    @Deprecated
    public static ItemSavedPointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSavedPointBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_point, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSavedPointBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSavedPointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSavedPointBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_point, null, false, obj);
    }
}
