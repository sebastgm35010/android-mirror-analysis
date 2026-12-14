package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PopupRatingBarBinding extends ViewDataBinding {

    @NonNull
    public final RatingBar ratingRate;

    protected PopupRatingBarBinding(Object obj, View view, int i7, RatingBar ratingBar) {
        super(obj, view, i7);
        this.ratingRate = ratingBar;
    }

    public static PopupRatingBarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static PopupRatingBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PopupRatingBarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (PopupRatingBarBinding) ViewDataBinding.bind(obj, view, R.layout.popup_rating_bar);
    }

    @NonNull
    @Deprecated
    public static PopupRatingBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (PopupRatingBarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.popup_rating_bar, viewGroup, z6, obj);
    }

    @NonNull
    public static PopupRatingBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static PopupRatingBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (PopupRatingBarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.popup_rating_bar, null, false, obj);
    }
}
