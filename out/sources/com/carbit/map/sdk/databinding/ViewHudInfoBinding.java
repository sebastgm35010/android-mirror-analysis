package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.AutoSizeTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewHudInfoBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivIcon;

    @NonNull
    public final Guideline lineLeft;

    @Bindable
    protected String mHudDistance;

    @Bindable
    protected String mHudDistanceSuffix;

    @Bindable
    protected String mRoadName;

    @Bindable
    protected String mTotalDistance;

    @Bindable
    protected String mTotalTime;

    @NonNull
    public final TextView tvHudDistance;

    @NonNull
    public final TextView tvHudRoad;

    @NonNull
    public final AutoSizeTextView tvTotalDistance;

    @NonNull
    public final AutoSizeTextView tvTotalTime;

    protected ViewHudInfoBinding(Object obj, View view, int i7, ImageView imageView, Guideline guideline, TextView textView, TextView textView2, AutoSizeTextView autoSizeTextView, AutoSizeTextView autoSizeTextView2) {
        super(obj, view, i7);
        this.ivIcon = imageView;
        this.lineLeft = guideline;
        this.tvHudDistance = textView;
        this.tvHudRoad = textView2;
        this.tvTotalDistance = autoSizeTextView;
        this.tvTotalTime = autoSizeTextView2;
    }

    public static ViewHudInfoBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewHudInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getHudDistance() {
        return this.mHudDistance;
    }

    @Nullable
    public String getHudDistanceSuffix() {
        return this.mHudDistanceSuffix;
    }

    @Nullable
    public String getRoadName() {
        return this.mRoadName;
    }

    @Nullable
    public String getTotalDistance() {
        return this.mTotalDistance;
    }

    @Nullable
    public String getTotalTime() {
        return this.mTotalTime;
    }

    public abstract void setHudDistance(@Nullable String str);

    public abstract void setHudDistanceSuffix(@Nullable String str);

    public abstract void setRoadName(@Nullable String str);

    public abstract void setTotalDistance(@Nullable String str);

    public abstract void setTotalTime(@Nullable String str);

    @Deprecated
    public static ViewHudInfoBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewHudInfoBinding) ViewDataBinding.bind(obj, view, R.layout.view_hud_info);
    }

    @NonNull
    @Deprecated
    public static ViewHudInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewHudInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_hud_info, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewHudInfoBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewHudInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewHudInfoBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_hud_info, null, false, obj);
    }
}
