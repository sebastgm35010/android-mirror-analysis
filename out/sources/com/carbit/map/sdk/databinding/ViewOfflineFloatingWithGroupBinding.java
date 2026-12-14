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
public abstract class ViewOfflineFloatingWithGroupBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCompass;

    @NonNull
    public final ImageButton btnGroup;

    @NonNull
    public final ImageButton btnGroupOverview;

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
    protected Boolean mShowGroup;

    @Bindable
    protected Boolean mShowMapSwitch;

    @Bindable
    protected Boolean mShowOverview;

    @Bindable
    protected Boolean mShowTrackMenu;

    @Bindable
    protected Drawable mTrackingDrawable;

    @Bindable
    protected Drawable mTrackingPressedDrawable;

    protected ViewOfflineFloatingWithGroupBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, ImageButton imageButton9) {
        super(obj, view, i7);
        this.btnCompass = imageButton;
        this.btnGroup = imageButton2;
        this.btnGroupOverview = imageButton3;
        this.btnLocation = imageButton4;
        this.btnMapSwitch = imageButton5;
        this.btnSetting = imageButton6;
        this.btnTrackMenu = imageButton7;
        this.btnZoomDown = imageButton8;
        this.btnZoomUp = imageButton9;
    }

    public static ViewOfflineFloatingWithGroupBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewOfflineFloatingWithGroupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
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
    public Boolean getShowGroup() {
        return this.mShowGroup;
    }

    @Nullable
    public Boolean getShowMapSwitch() {
        return this.mShowMapSwitch;
    }

    @Nullable
    public Boolean getShowOverview() {
        return this.mShowOverview;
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

    public abstract void setShowGroup(@Nullable Boolean bool);

    public abstract void setShowMapSwitch(@Nullable Boolean bool);

    public abstract void setShowOverview(@Nullable Boolean bool);

    public abstract void setShowTrackMenu(@Nullable Boolean bool);

    public abstract void setTrackingDrawable(@Nullable Drawable drawable);

    public abstract void setTrackingPressedDrawable(@Nullable Drawable drawable);

    @Deprecated
    public static ViewOfflineFloatingWithGroupBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewOfflineFloatingWithGroupBinding) ViewDataBinding.bind(obj, view, R.layout.view_offline_floating_with_group);
    }

    @NonNull
    @Deprecated
    public static ViewOfflineFloatingWithGroupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewOfflineFloatingWithGroupBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_offline_floating_with_group, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewOfflineFloatingWithGroupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewOfflineFloatingWithGroupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewOfflineFloatingWithGroupBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_offline_floating_with_group, null, false, obj);
    }
}
