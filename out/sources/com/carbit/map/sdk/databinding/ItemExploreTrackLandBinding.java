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
public abstract class ItemExploreTrackLandBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnLike;

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected ExploreItem mItem;

    @NonNull
    public final RatingBar ratingRate;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvDuration;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    protected ItemExploreTrackLandBinding(Object obj, View view, int i7, TextView textView, ImageView imageView, RatingBar ratingBar, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i7);
        this.btnLike = textView;
        this.ivSnapshot = imageView;
        this.ratingRate = ratingBar;
        this.tvDistance = textView2;
        this.tvDuration = textView3;
        this.tvName = textView4;
        this.tvTime = textView5;
    }

    public static ItemExploreTrackLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemExploreTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public ExploreItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable ExploreItem exploreItem);

    @Deprecated
    public static ItemExploreTrackLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemExploreTrackLandBinding) ViewDataBinding.bind(obj, view, R.layout.item_explore_track_land);
    }

    @NonNull
    @Deprecated
    public static ItemExploreTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemExploreTrackLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_explore_track_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemExploreTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemExploreTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemExploreTrackLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_explore_track_land, null, false, obj);
    }
}
