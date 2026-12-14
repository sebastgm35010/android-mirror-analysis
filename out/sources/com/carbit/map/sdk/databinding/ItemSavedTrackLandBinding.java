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
import com.carbit.map.sdk.db.entity.TrackEntity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSavedTrackLandBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected TrackEntity mItem;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvDuration;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvTime;

    protected ItemSavedTrackLandBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i7);
        this.ivSnapshot = imageView;
        this.tvDistance = textView;
        this.tvDuration = textView2;
        this.tvName = textView3;
        this.tvTime = textView4;
    }

    public static ItemSavedTrackLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSavedTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TrackEntity getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable TrackEntity trackEntity);

    @Deprecated
    public static ItemSavedTrackLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSavedTrackLandBinding) ViewDataBinding.bind(obj, view, R.layout.item_saved_track_land);
    }

    @NonNull
    @Deprecated
    public static ItemSavedTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSavedTrackLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_track_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSavedTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSavedTrackLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSavedTrackLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_saved_track_land, null, false, obj);
    }
}
