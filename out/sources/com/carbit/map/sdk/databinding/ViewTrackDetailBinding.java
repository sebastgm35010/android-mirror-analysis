package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.db.entity.TrackEntity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewTrackDetailBinding extends ViewDataBinding {

    @Bindable
    protected TrackEntity mEntity;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvDistanceLabel;

    @NonNull
    public final TextView tvDuration;

    @NonNull
    public final TextView tvDurationLabel;

    @NonNull
    public final TextView tvName;

    protected ViewTrackDetailBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i7);
        this.tvDistance = textView;
        this.tvDistanceLabel = textView2;
        this.tvDuration = textView3;
        this.tvDurationLabel = textView4;
        this.tvName = textView5;
    }

    public static ViewTrackDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TrackEntity getEntity() {
        return this.mEntity;
    }

    public abstract void setEntity(@Nullable TrackEntity trackEntity);

    @Deprecated
    public static ViewTrackDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewTrackDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_track_detail);
    }

    @NonNull
    @Deprecated
    public static ViewTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewTrackDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_track_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewTrackDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewTrackDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_track_detail, null, false, obj);
    }
}
