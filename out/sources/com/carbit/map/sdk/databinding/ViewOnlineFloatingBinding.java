package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewOnlineFloatingBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCompass;

    @NonNull
    public final ImageButton btnGroup;

    @NonNull
    public final ImageButton btnGroupOverview;

    @NonNull
    public final ImageButton btnHome;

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

    @NonNull
    public final Guideline guidelineBottom;

    @NonNull
    public final Guideline guidelineTop;

    @Bindable
    protected String mDebugInfo;

    @Bindable
    protected Float mRotation;

    @Bindable
    protected Boolean mShowCompass;

    @Bindable
    protected Boolean mShowGroup;

    @Bindable
    protected Boolean mShowHome;

    @Bindable
    protected Boolean mShowLocation;

    @Bindable
    protected Boolean mShowMapSwitch;

    @Bindable
    protected Boolean mShowOverview;

    @Bindable
    protected Boolean mShowSearch;

    @Bindable
    protected Boolean mShowSetting;

    @Bindable
    protected Boolean mShowTrackMenu;

    @Bindable
    protected Drawable mTrackingDrawable;

    @Bindable
    protected Drawable mTrackingPressedDrawable;

    @NonNull
    public final TextView tvSearch;

    protected ViewOnlineFloatingBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, ImageButton imageButton8, ImageButton imageButton9, ImageButton imageButton10, Guideline guideline, Guideline guideline2, TextView textView) {
        super(obj, view, i7);
        this.btnCompass = imageButton;
        this.btnGroup = imageButton2;
        this.btnGroupOverview = imageButton3;
        this.btnHome = imageButton4;
        this.btnLocation = imageButton5;
        this.btnMapSwitch = imageButton6;
        this.btnSetting = imageButton7;
        this.btnTrackMenu = imageButton8;
        this.btnZoomDown = imageButton9;
        this.btnZoomUp = imageButton10;
        this.guidelineBottom = guideline;
        this.guidelineTop = guideline2;
        this.tvSearch = textView;
    }

    public static ViewOnlineFloatingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewOnlineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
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
    public Boolean getShowCompass() {
        return this.mShowCompass;
    }

    @Nullable
    public Boolean getShowGroup() {
        return this.mShowGroup;
    }

    @Nullable
    public Boolean getShowHome() {
        return this.mShowHome;
    }

    @Nullable
    public Boolean getShowLocation() {
        return this.mShowLocation;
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
    public Boolean getShowSearch() {
        return this.mShowSearch;
    }

    @Nullable
    public Boolean getShowSetting() {
        return this.mShowSetting;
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

    public abstract void setShowCompass(@Nullable Boolean bool);

    public abstract void setShowGroup(@Nullable Boolean bool);

    public abstract void setShowHome(@Nullable Boolean bool);

    public abstract void setShowLocation(@Nullable Boolean bool);

    public abstract void setShowMapSwitch(@Nullable Boolean bool);

    public abstract void setShowOverview(@Nullable Boolean bool);

    public abstract void setShowSearch(@Nullable Boolean bool);

    public abstract void setShowSetting(@Nullable Boolean bool);

    public abstract void setShowTrackMenu(@Nullable Boolean bool);

    public abstract void setTrackingDrawable(@Nullable Drawable drawable);

    public abstract void setTrackingPressedDrawable(@Nullable Drawable drawable);

    @Deprecated
    public static ViewOnlineFloatingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewOnlineFloatingBinding) ViewDataBinding.bind(obj, view, R.layout.view_online_floating);
    }

    @NonNull
    @Deprecated
    public static ViewOnlineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewOnlineFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_online_floating, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewOnlineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewOnlineFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewOnlineFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_online_floating, null, false, obj);
    }
}
