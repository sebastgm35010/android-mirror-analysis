package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewTrackFloatingLandBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnMenuAddWaypoint;

    @NonNull
    public final TextView btnMenuExplore;

    @NonNull
    public final TextView btnMenuSaved;

    @NonNull
    public final TextView btnMenuTrack;

    @NonNull
    public final TextView btnTrackStartOrPause;

    @NonNull
    public final TextView btnTrackStop;

    @NonNull
    public final Button btnTrackStopMini;

    @NonNull
    public final ImageView ivMenuAddWaypoint;

    @NonNull
    public final ImageView ivMenuExplore;

    @NonNull
    public final ImageView ivMenuSaved;

    @NonNull
    public final ImageView ivMenuTrack;

    @Bindable
    protected Boolean mBlinkTrackBar;

    @Bindable
    protected Boolean mIsPause;

    @Bindable
    protected Boolean mShowMenu;

    @Bindable
    protected Boolean mShowTrack;

    @Bindable
    protected Boolean mShowTrackBar;

    @Bindable
    protected String mTrackDistance;

    @Bindable
    protected String mTrackDuration;

    @Bindable
    protected Drawable mTrackingDrawable;

    @Bindable
    protected Drawable mTrackingPressedDrawable;

    @NonNull
    public final TextView tvMenuAddWaypoint;

    @NonNull
    public final TextView tvMenuExplore;

    @NonNull
    public final TextView tvMenuSaved;

    @NonNull
    public final TextView tvMenuTrack;

    @NonNull
    public final TextView tvTrackDistance;

    @NonNull
    public final TextView tvTrackDistanceLabel;

    @NonNull
    public final TextView tvTrackDuration;

    @NonNull
    public final TextView tvTrackDurationLabel;

    @NonNull
    public final ConstraintLayout vgMenu;

    @NonNull
    public final ConstraintLayout vgTrack;

    @NonNull
    public final ConstraintLayout vgTrackBar;

    @NonNull
    public final View vgTrackBarPlus;

    protected ViewTrackFloatingLandBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Button button, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, View view2) {
        super(obj, view, i7);
        this.btnMenuAddWaypoint = textView;
        this.btnMenuExplore = textView2;
        this.btnMenuSaved = textView3;
        this.btnMenuTrack = textView4;
        this.btnTrackStartOrPause = textView5;
        this.btnTrackStop = textView6;
        this.btnTrackStopMini = button;
        this.ivMenuAddWaypoint = imageView;
        this.ivMenuExplore = imageView2;
        this.ivMenuSaved = imageView3;
        this.ivMenuTrack = imageView4;
        this.tvMenuAddWaypoint = textView7;
        this.tvMenuExplore = textView8;
        this.tvMenuSaved = textView9;
        this.tvMenuTrack = textView10;
        this.tvTrackDistance = textView11;
        this.tvTrackDistanceLabel = textView12;
        this.tvTrackDuration = textView13;
        this.tvTrackDurationLabel = textView14;
        this.vgMenu = constraintLayout;
        this.vgTrack = constraintLayout2;
        this.vgTrackBar = constraintLayout3;
        this.vgTrackBarPlus = view2;
    }

    public static ViewTrackFloatingLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewTrackFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getBlinkTrackBar() {
        return this.mBlinkTrackBar;
    }

    @Nullable
    public Boolean getIsPause() {
        return this.mIsPause;
    }

    @Nullable
    public Boolean getShowMenu() {
        return this.mShowMenu;
    }

    @Nullable
    public Boolean getShowTrack() {
        return this.mShowTrack;
    }

    @Nullable
    public Boolean getShowTrackBar() {
        return this.mShowTrackBar;
    }

    @Nullable
    public String getTrackDistance() {
        return this.mTrackDistance;
    }

    @Nullable
    public String getTrackDuration() {
        return this.mTrackDuration;
    }

    @Nullable
    public Drawable getTrackingDrawable() {
        return this.mTrackingDrawable;
    }

    @Nullable
    public Drawable getTrackingPressedDrawable() {
        return this.mTrackingPressedDrawable;
    }

    public abstract void setBlinkTrackBar(@Nullable Boolean bool);

    public abstract void setIsPause(@Nullable Boolean bool);

    public abstract void setShowMenu(@Nullable Boolean bool);

    public abstract void setShowTrack(@Nullable Boolean bool);

    public abstract void setShowTrackBar(@Nullable Boolean bool);

    public abstract void setTrackDistance(@Nullable String str);

    public abstract void setTrackDuration(@Nullable String str);

    public abstract void setTrackingDrawable(@Nullable Drawable drawable);

    public abstract void setTrackingPressedDrawable(@Nullable Drawable drawable);

    @Deprecated
    public static ViewTrackFloatingLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewTrackFloatingLandBinding) ViewDataBinding.bind(obj, view, R.layout.view_track_floating_land);
    }

    @NonNull
    @Deprecated
    public static ViewTrackFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewTrackFloatingLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_track_floating_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewTrackFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewTrackFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewTrackFloatingLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_track_floating_land, null, false, obj);
    }
}
