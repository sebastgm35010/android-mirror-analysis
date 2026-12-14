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
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.ui.view.common.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemExplorePointBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnLike;

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected ExploreItem mItem;

    @NonNull
    public final RatingBar ratingRate;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    protected ItemExplorePointBinding(Object obj, View view, int i7, TextView textView, ImageView imageView, RatingBar ratingBar, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.btnLike = textView;
        this.ivSnapshot = imageView;
        this.ratingRate = ratingBar;
        this.tvName = textView2;
        this.tvTime = textView3;
    }

    public static ItemExplorePointBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemExplorePointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public ExploreItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable ExploreItem exploreItem);

    @Deprecated
    public static ItemExplorePointBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemExplorePointBinding) ViewDataBinding.bind(obj, view, R.layout.item_explore_point);
    }

    @NonNull
    @Deprecated
    public static ItemExplorePointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemExplorePointBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_explore_point, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemExplorePointBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemExplorePointBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemExplorePointBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_explore_point, null, false, obj);
    }
}
