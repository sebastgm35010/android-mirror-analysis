package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.ui.view.common.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewExploreTrackDetailBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnLike;

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final ImageView ivRightsArrow;

    @Bindable
    protected ExploreItem mItem;

    @NonNull
    public final RatingBar ratingRate;

    @NonNull
    public final TextView tvAbout;

    @NonNull
    public final TextView tvDescription;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvDuration;

    @NonNull
    public final TextView tvLike;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvRate;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final View vLine;

    @NonNull
    public final ConstraintLayout vgRate;

    protected ViewExploreTrackDetailBinding(Object obj, View view, int i7, TextView textView, TextView textView2, ImageView imageView, RatingBar ratingBar, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view2, ConstraintLayout constraintLayout) {
        super(obj, view, i7);
        this.btnLike = textView;
        this.btnSave = textView2;
        this.ivRightsArrow = imageView;
        this.ratingRate = ratingBar;
        this.tvAbout = textView3;
        this.tvDescription = textView4;
        this.tvDistance = textView5;
        this.tvDuration = textView6;
        this.tvLike = textView7;
        this.tvName = textView8;
        this.tvRate = textView9;
        this.tvTime = textView10;
        this.vLine = view2;
        this.vgRate = constraintLayout;
    }

    public static ViewExploreTrackDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewExploreTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public ExploreItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable ExploreItem exploreItem);

    @Deprecated
    public static ViewExploreTrackDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewExploreTrackDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_explore_track_detail);
    }

    @NonNull
    @Deprecated
    public static ViewExploreTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewExploreTrackDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore_track_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewExploreTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewExploreTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewExploreTrackDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore_track_detail, null, false, obj);
    }
}
