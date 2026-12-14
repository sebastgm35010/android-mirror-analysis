package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewOfflineFloatingBindingImpl extends ViewOfflineFloatingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView3;

    public ViewOfflineFloatingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Drawable drawable = this.mTrackingDrawable;
        Drawable drawable2 = this.mTrackingPressedDrawable;
        Float f7 = this.mRotation;
        Boolean bool = this.mShowTrackMenu;
        Boolean bool2 = this.mShowMapSwitch;
        long j8 = 69 & j7;
        long j9 = 72 & j7;
        float fSafeUnbox = j9 != 0 ? ViewDataBinding.safeUnbox(f7) : 0.0f;
        long j10 = 80 & j7;
        boolean zSafeUnbox = j10 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j11 = 96 & j7;
        boolean zSafeUnbox2 = j11 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        if (j9 != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.btnCompass.setRotation(fSafeUnbox);
        }
        if ((j7 & 64) != 0) {
            ImageButton imageButton = this.btnCompass;
            ImageViewBindingAdapter.setViewDrawable(imageButton, AppCompatResources.getDrawable(imageButton.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompass.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            ImageButton imageButton2 = this.btnLocation;
            BackgroundBindingAdapter.setViewBackground(imageButton2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton2, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnLocation, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton3 = this.btnMapSwitch;
            BackgroundBindingAdapter.setViewBackground(imageButton3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton3, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMapSwitch, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton4 = this.btnMapSwitch;
            ImageViewBindingAdapter.setViewDrawable(imageButton4, AppCompatResources.getDrawable(imageButton4.getContext(), R.drawable.ic_offline_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnMapSwitch.getContext(), R.drawable.ic_offline_pressed), null, null, null);
            ImageButton imageButton5 = this.btnSetting;
            BackgroundBindingAdapter.setViewBackground(imageButton5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton5, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSetting, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton6 = this.btnSetting;
            ImageViewBindingAdapter.setViewDrawable(imageButton6, AppCompatResources.getDrawable(imageButton6.getContext(), R.drawable.ic_setting_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnSetting.getContext(), R.drawable.ic_setting_pressed), null, null, null);
            ImageButton imageButton7 = this.btnTrackMenu;
            BackgroundBindingAdapter.setViewBackground(imageButton7, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton7, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTrackMenu, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton8 = this.btnTrackMenu;
            ImageViewBindingAdapter.setViewDrawable(imageButton8, AppCompatResources.getDrawable(imageButton8.getContext(), R.drawable.ic_track_menu_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnTrackMenu.getContext(), R.drawable.ic_track_menu_pressed), null, null, null);
            ImageButton imageButton9 = this.btnZoomDown;
            BackgroundBindingAdapter.setViewBackground(imageButton9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton9, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomDown, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton10 = this.btnZoomDown;
            ImageViewBindingAdapter.setViewDrawable(imageButton10, AppCompatResources.getDrawable(imageButton10.getContext(), R.drawable.ic_zoom_down_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomDown.getContext(), R.drawable.ic_zoom_down_pressed), null, Float.valueOf(this.btnZoomDown.getResources().getDimension(R.dimen.dp_42)), Float.valueOf(this.btnZoomDown.getResources().getDimension(R.dimen.dp_42)));
            ImageButton imageButton11 = this.btnZoomUp;
            BackgroundBindingAdapter.setViewBackground(imageButton11, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton11, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomUp, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton12 = this.btnZoomUp;
            ImageViewBindingAdapter.setViewDrawable(imageButton12, AppCompatResources.getDrawable(imageButton12.getContext(), R.drawable.ic_zoom_up_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomUp.getContext(), R.drawable.ic_zoom_up_pressed), null, null, null);
            View view = this.mboundView3;
            BackgroundBindingAdapter.setViewBackground(view, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView3.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.mboundView3, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView3.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if (j8 != 0) {
            ImageViewBindingAdapter.setViewDrawable(this.btnLocation, drawable, null, null, null, null, drawable2, null, null, null);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnMapSwitch, zSafeUnbox2);
        }
        if (j10 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnTrackMenu, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.mDirtyFlags != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setDebugInfo(@Nullable String str) {
        this.mDebugInfo = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.rotation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setShowMapSwitch(@Nullable Boolean bool) {
        this.mShowMapSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showMapSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setShowTrackMenu(@Nullable Boolean bool) {
        this.mShowTrackMenu = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.showTrackMenu);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setTrackingDrawable(@Nullable Drawable drawable) {
        this.mTrackingDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.trackingDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingBinding
    public void setTrackingPressedDrawable(@Nullable Drawable drawable) {
        this.mTrackingPressedDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.trackingPressedDrawable);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.trackingDrawable == i7) {
            setTrackingDrawable((Drawable) obj);
        } else if (BR.debugInfo == i7) {
            setDebugInfo((String) obj);
        } else if (BR.trackingPressedDrawable == i7) {
            setTrackingPressedDrawable((Drawable) obj);
        } else if (BR.rotation == i7) {
            setRotation((Float) obj);
        } else if (BR.showTrackMenu == i7) {
            setShowTrackMenu((Boolean) obj);
        } else {
            if (BR.showMapSwitch != i7) {
                return false;
            }
            setShowMapSwitch((Boolean) obj);
        }
        return true;
    }

    private ViewOfflineFloatingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[4], (ImageButton) objArr[6], (ImageButton) objArr[5], (ImageButton) objArr[7], (ImageButton) objArr[8], (ImageButton) objArr[2], (ImageButton) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btnCompass.setTag(null);
        this.btnLocation.setTag(null);
        this.btnMapSwitch.setTag(null);
        this.btnSetting.setTag(null);
        this.btnTrackMenu.setTag(null);
        this.btnZoomDown.setTag(null);
        this.btnZoomUp.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[3];
        this.mboundView3 = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
