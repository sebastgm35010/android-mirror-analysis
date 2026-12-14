package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.SettingView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewCarbitMapBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCompass;

    @Bindable
    protected String mDebugInfo;

    @Bindable
    protected Boolean mIsDebug;

    @Bindable
    protected Integer mPaddingTop;

    @Bindable
    protected Float mRotation;

    @Bindable
    protected Integer mSafeAreaMarginBottom;

    @Bindable
    protected Integer mSafeAreaMarginEnd;

    @Bindable
    protected Integer mSafeAreaMarginStart;

    @Bindable
    protected Integer mSafeAreaMarginTop;

    @Bindable
    protected Boolean mShowCompass;

    @Bindable
    protected Boolean mShowStatusBar;

    @NonNull
    public final MapView mapView;

    @NonNull
    public final TextView tvDebug;

    @NonNull
    public final View vStatusBar;

    @NonNull
    public final FrameLayout vgFloating;

    @NonNull
    public final FrameLayout vgGroup;

    @NonNull
    public final FrameLayout vgNext;

    @NonNull
    public final SettingView vgSetting;

    @NonNull
    public final FrameLayout vgSnapshot;

    @NonNull
    public final FrameLayout vgTrack;

    protected ViewCarbitMapBinding(Object obj, View view, int i7, ImageButton imageButton, MapView mapView, TextView textView, View view2, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, SettingView settingView, FrameLayout frameLayout4, FrameLayout frameLayout5) {
        super(obj, view, i7);
        this.btnCompass = imageButton;
        this.mapView = mapView;
        this.tvDebug = textView;
        this.vStatusBar = view2;
        this.vgFloating = frameLayout;
        this.vgGroup = frameLayout2;
        this.vgNext = frameLayout3;
        this.vgSetting = settingView;
        this.vgSnapshot = frameLayout4;
        this.vgTrack = frameLayout5;
    }

    public static ViewCarbitMapBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewCarbitMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getDebugInfo() {
        return this.mDebugInfo;
    }

    @Nullable
    public Boolean getIsDebug() {
        return this.mIsDebug;
    }

    @Nullable
    public Integer getPaddingTop() {
        return this.mPaddingTop;
    }

    @Nullable
    public Float getRotation() {
        return this.mRotation;
    }

    @Nullable
    public Integer getSafeAreaMarginBottom() {
        return this.mSafeAreaMarginBottom;
    }

    @Nullable
    public Integer getSafeAreaMarginEnd() {
        return this.mSafeAreaMarginEnd;
    }

    @Nullable
    public Integer getSafeAreaMarginStart() {
        return this.mSafeAreaMarginStart;
    }

    @Nullable
    public Integer getSafeAreaMarginTop() {
        return this.mSafeAreaMarginTop;
    }

    @Nullable
    public Boolean getShowCompass() {
        return this.mShowCompass;
    }

    @Nullable
    public Boolean getShowStatusBar() {
        return this.mShowStatusBar;
    }

    public abstract void setDebugInfo(@Nullable String str);

    public abstract void setIsDebug(@Nullable Boolean bool);

    public abstract void setPaddingTop(@Nullable Integer num);

    public abstract void setRotation(@Nullable Float f7);

    public abstract void setSafeAreaMarginBottom(@Nullable Integer num);

    public abstract void setSafeAreaMarginEnd(@Nullable Integer num);

    public abstract void setSafeAreaMarginStart(@Nullable Integer num);

    public abstract void setSafeAreaMarginTop(@Nullable Integer num);

    public abstract void setShowCompass(@Nullable Boolean bool);

    public abstract void setShowStatusBar(@Nullable Boolean bool);

    @Deprecated
    public static ViewCarbitMapBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewCarbitMapBinding) ViewDataBinding.bind(obj, view, R.layout.view_carbit_map);
    }

    @NonNull
    @Deprecated
    public static ViewCarbitMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewCarbitMapBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_carbit_map, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewCarbitMapBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewCarbitMapBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewCarbitMapBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_carbit_map, null, false, obj);
    }
}
