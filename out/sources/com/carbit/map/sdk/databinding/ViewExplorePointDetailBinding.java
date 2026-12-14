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
public abstract class ViewExplorePointDetailBinding extends ViewDataBinding {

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
    public final TextView tvLike;

    @NonNull
    public final TextView tvLocation;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvRate;

    @NonNull
    public final View vLine;

    @NonNull
    public final ConstraintLayout vgRate;

    protected ViewExplorePointDetailBinding(Object obj, View view, int i7, TextView textView, TextView textView2, ImageView imageView, RatingBar ratingBar, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view2, ConstraintLayout constraintLayout) {
        super(obj, view, i7);
        this.btnLike = textView;
        this.btnSave = textView2;
        this.ivRightsArrow = imageView;
        this.ratingRate = ratingBar;
        this.tvAbout = textView3;
        this.tvDescription = textView4;
        this.tvLike = textView5;
        this.tvLocation = textView6;
        this.tvName = textView7;
        this.tvRate = textView8;
        this.vLine = view2;
        this.vgRate = constraintLayout;
    }

    public static ViewExplorePointDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewExplorePointDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public ExploreItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable ExploreItem exploreItem);

    @Deprecated
    public static ViewExplorePointDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewExplorePointDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_explore_point_detail);
    }

    @NonNull
    @Deprecated
    public static ViewExplorePointDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewExplorePointDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore_point_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewExplorePointDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewExplorePointDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewExplorePointDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_explore_point_detail, null, false, obj);
    }
}
