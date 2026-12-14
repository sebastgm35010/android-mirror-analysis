package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewNavigationBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnCompass;

    @NonNull
    public final ImageButton btnCompassTop;

    @NonNull
    public final ImageButton btnGroup;

    @NonNull
    public final ImageButton btnHome;

    @NonNull
    public final TextView btnLocation;

    @NonNull
    public final ImageButton btnMirror;

    @NonNull
    public final ImageButton btnZoomDown;

    @NonNull
    public final ImageButton btnZoomUp;

    @NonNull
    public final FrameLayout flHud;

    @NonNull
    public final Guideline guideline;

    @NonNull
    public final ImageView ivOverview;

    @NonNull
    public final ImageView ivSetting;

    @NonNull
    public final ImageView ivStop;

    @Bindable
    protected String mArriveTimeText;

    @Bindable
    protected String mDistanceUnit;

    @Bindable
    protected Boolean mHudVisiable;

    @Bindable
    protected Boolean mInoperable;

    @Bindable
    protected String mRemainingDistanceText;

    @Bindable
    protected String mRemainingTimeText;

    @Bindable
    protected String mRemainingTimeUnit;

    @Bindable
    protected Float mRotation;

    @Bindable
    protected Boolean mShowGroup;

    @Bindable
    protected Boolean mShowHome;

    @Bindable
    protected Boolean mShowLocation;

    @Bindable
    protected Boolean mShowMirror;

    @Bindable
    protected Boolean mShowPresentationCross;

    @Bindable
    protected Drawable mTrackingDrawable;

    @Bindable
    protected Drawable mTrackingPressedDrawable;

    @NonNull
    public final MapboxManeuverView maneuverView;

    @NonNull
    public final TextView tvArrivalTime;

    @NonNull
    public final TextView tvArrivalTimeLabel;

    @NonNull
    public final TextView tvRemainingDistance;

    @NonNull
    public final TextView tvRemainingTime;

    @NonNull
    public final ConstraintLayout vgNavigationInfo;

    @NonNull
    public final View viewLine;

    protected ViewNavigationBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, TextView textView, ImageButton imageButton5, ImageButton imageButton6, ImageButton imageButton7, FrameLayout frameLayout, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, MapboxManeuverView mapboxManeuverView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout, View view2) {
        super(obj, view, i7);
        this.btnCompass = imageButton;
        this.btnCompassTop = imageButton2;
        this.btnGroup = imageButton3;
        this.btnHome = imageButton4;
        this.btnLocation = textView;
        this.btnMirror = imageButton5;
        this.btnZoomDown = imageButton6;
        this.btnZoomUp = imageButton7;
        this.flHud = frameLayout;
        this.guideline = guideline;
        this.ivOverview = imageView;
        this.ivSetting = imageView2;
        this.ivStop = imageView3;
        this.maneuverView = mapboxManeuverView;
        this.tvArrivalTime = textView2;
        this.tvArrivalTimeLabel = textView3;
        this.tvRemainingDistance = textView4;
        this.tvRemainingTime = textView5;
        this.vgNavigationInfo = constraintLayout;
        this.viewLine = view2;
    }

    public static ViewNavigationBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewNavigationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getArriveTimeText() {
        return this.mArriveTimeText;
    }

    @Nullable
    public String getDistanceUnit() {
        return this.mDistanceUnit;
    }

    @Nullable
    public Boolean getHudVisiable() {
        return this.mHudVisiable;
    }

    @Nullable
    public Boolean getInoperable() {
        return this.mInoperable;
    }

    @Nullable
    public String getRemainingDistanceText() {
        return this.mRemainingDistanceText;
    }

    @Nullable
    public String getRemainingTimeText() {
        return this.mRemainingTimeText;
    }

    @Nullable
    public String getRemainingTimeUnit() {
        return this.mRemainingTimeUnit;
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
    public Boolean getShowHome() {
        return this.mShowHome;
    }

    @Nullable
    public Boolean getShowLocation() {
        return this.mShowLocation;
    }

    @Nullable
    public Boolean getShowMirror() {
        return this.mShowMirror;
    }

    @Nullable
    public Boolean getShowPresentationCross() {
        return this.mShowPresentationCross;
    }

    @Nullable
    public Drawable getTrackingDrawable() {
        return this.mTrackingDrawable;
    }

    @Nullable
    public Drawable getTrackingPressedDrawable() {
        return this.mTrackingPressedDrawable;
    }

    public abstract void setArriveTimeText(@Nullable String str);

    public abstract void setDistanceUnit(@Nullable String str);

    public abstract void setHudVisiable(@Nullable Boolean bool);

    public abstract void setInoperable(@Nullable Boolean bool);

    public abstract void setRemainingDistanceText(@Nullable String str);

    public abstract void setRemainingTimeText(@Nullable String str);

    public abstract void setRemainingTimeUnit(@Nullable String str);

    public abstract void setRotation(@Nullable Float f7);

    public abstract void setShowGroup(@Nullable Boolean bool);

    public abstract void setShowHome(@Nullable Boolean bool);

    public abstract void setShowLocation(@Nullable Boolean bool);

    public abstract void setShowMirror(@Nullable Boolean bool);

    public abstract void setShowPresentationCross(@Nullable Boolean bool);

    public abstract void setTrackingDrawable(@Nullable Drawable drawable);

    public abstract void setTrackingPressedDrawable(@Nullable Drawable drawable);

    @Deprecated
    public static ViewNavigationBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewNavigationBinding) ViewDataBinding.bind(obj, view, R.layout.view_navigation);
    }

    @NonNull
    @Deprecated
    public static ViewNavigationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewNavigationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_navigation, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewNavigationBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewNavigationBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewNavigationBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_navigation, null, false, obj);
    }
}
