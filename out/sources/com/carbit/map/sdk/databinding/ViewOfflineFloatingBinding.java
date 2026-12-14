package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewOfflineFloatingBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCompass;

    @NonNull
    public final ImageButton btnLocation;

    @NonNull
    public final ImageButton btnMapSwitch;

    @NonNull
    public final ImageButton btnSetting;

    @NonNull
    public final ImageButton btnTrackMenu;

    @NonNull
    public final ImageButton btnZoomDown;

    @NonNull
    public final ImageButton btnZoomUp;

    @Bindable
    protected String mDebugInfo;

    @Bindable
    protected Float mRotation;

    @Bindable
    protected Boolean mShowMapSwitch;

    @Bindable
    protected Boolean mShowTrackMenu;

    @Bindable
    protected Drawable mTrackingDrawable;

    @Bindable
    protected Drawable mTrackingPressedDrawable;

    protected ViewOfflineFloatingBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7) {
        super(obj, view, i7);
        this.btnCompass = imageButton;
        this.btnLocation = imageButton2;
        this.btnMapSwitch = imageButton3;
        this.btnSetting = imageButton4;
        this.btnTrackMenu = imageButton5;
        this.btnZoomDown = imageButton6;
        this.btnZoomUp = imageButton7;
    }

    public static ViewOfflineFloatingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewOfflineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getDebugInfo() {
        return this.mDebugInfo;
    }

    @Nullable
    public Float getRotation() {
        return this.mRotation;
    }

    @Nullable
    public Boolean getShowMapSwitch() {
        return this.mShowMapSwitch;
    }

    @Nullable
    public Boolean getShowTrackMenu() {
        return this.mShowTrackMenu;
    }

    @Nullable
    public Drawable getTrackingDrawable() {
        return this.mTrackingDrawable;
    }

    @Nullable
    public Drawable getTrackingPressedDrawable() {
        return this.mTrackingPressedDrawable;
    }

    public abstract void setDebugInfo(@Nullable String str);

    public abstract void setRotation(@Nullable Float f7);

    public abstract void setShowMapSwitch(@Nullable Boolean bool);

    public abstract void setShowTrackMenu(@Nullable Boolean bool);

    public abstract void setTrackingDrawable(@Nullable Drawable drawable);

    public abstract void setTrackingPressedDrawable(@Nullable Drawable drawable);

    @Deprecated
    public static ViewOfflineFloatingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewOfflineFloatingBinding) ViewDataBinding.bind(obj, view, R.layout.view_offline_floating);
    }

    @NonNull
    @Deprecated
    public static ViewOfflineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewOfflineFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_offline_floating, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewOfflineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewOfflineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewOfflineFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_offline_floating, null, false, obj);
    }
}
