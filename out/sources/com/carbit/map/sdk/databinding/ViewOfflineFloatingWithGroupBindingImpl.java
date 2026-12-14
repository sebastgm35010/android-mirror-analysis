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
public class ViewOfflineFloatingWithGroupBindingImpl extends ViewOfflineFloatingWithGroupBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView6;

    public ViewOfflineFloatingWithGroupBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Drawable drawable = this.mTrackingDrawable;
        Boolean bool = this.mShowOverview;
        Drawable drawable2 = this.mTrackingPressedDrawable;
        Float f7 = this.mRotation;
        Boolean bool2 = this.mShowTrackMenu;
        Boolean bool3 = this.mShowMapSwitch;
        Boolean bool4 = this.mShowGroup;
        long j8 = 265 & j7;
        long j9 = 260 & j7;
        boolean zSafeUnbox = j9 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j10 = 272 & j7;
        float fSafeUnbox = j10 != 0 ? ViewDataBinding.safeUnbox(f7) : 0.0f;
        long j11 = j7 & 288;
        boolean zSafeUnbox2 = j11 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j12 = j7 & 320;
        boolean zSafeUnbox3 = j12 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j13 = j7 & 384;
        boolean zSafeUnbox4 = j13 != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        if (j10 != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.btnCompass.setRotation(fSafeUnbox);
        }
        if ((j7 & 256) != 0) {
            ImageButton imageButton = this.btnCompass;
            ImageViewBindingAdapter.setViewDrawable(imageButton, AppCompatResources.getDrawable(imageButton.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompass.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            ImageButton imageButton2 = this.btnGroup;
            BackgroundBindingAdapter.setViewBackground(imageButton2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton2, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroup, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton3 = this.btnGroup;
            ImageViewBindingAdapter.setViewDrawable(imageButton3, AppCompatResources.getDrawable(imageButton3.getContext(), R.drawable.ic_group_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnGroup.getContext(), R.drawable.ic_group_pressed), null, null, null);
            ImageButton imageButton4 = this.btnGroupOverview;
            BackgroundBindingAdapter.setViewBackground(imageButton4, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton4, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupOverview.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroupOverview, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupOverview.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton5 = this.btnGroupOverview;
            ImageViewBindingAdapter.setViewDrawable(imageButton5, AppCompatResources.getDrawable(imageButton5.getContext(), R.drawable.ic_group_overview_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnGroupOverview.getContext(), R.drawable.ic_group_overview_pressed), null, null, null);
            ImageButton imageButton6 = this.btnLocation;
            BackgroundBindingAdapter.setViewBackground(imageButton6, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton6, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnLocation, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton7 = this.btnMapSwitch;
            BackgroundBindingAdapter.setViewBackground(imageButton7, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton7, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMapSwitch, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton8 = this.btnMapSwitch;
            ImageViewBindingAdapter.setViewDrawable(imageButton8, AppCompatResources.getDrawable(imageButton8.getContext(), R.drawable.ic_offline_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnMapSwitch.getContext(), R.drawable.ic_offline_pressed), null, null, null);
            ImageButton imageButton9 = this.btnSetting;
            BackgroundBindingAdapter.setViewBackground(imageButton9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton9, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSetting, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton10 = this.btnSetting;
            ImageViewBindingAdapter.setViewDrawable(imageButton10, AppCompatResources.getDrawable(imageButton10.getContext(), R.drawable.ic_setting_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnSetting.getContext(), R.drawable.ic_setting_pressed), null, null, null);
            ImageButton imageButton11 = this.btnTrackMenu;
            BackgroundBindingAdapter.setViewBackground(imageButton11, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton11, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTrackMenu, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton12 = this.btnTrackMenu;
            ImageViewBindingAdapter.setViewDrawable(imageButton12, AppCompatResources.getDrawable(imageButton12.getContext(), R.drawable.ic_track_menu_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnTrackMenu.getContext(), R.drawable.ic_track_menu_pressed), null, null, null);
            ImageButton imageButton13 = this.btnZoomDown;
            BackgroundBindingAdapter.setViewBackground(imageButton13, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton13, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomDown, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton14 = this.btnZoomDown;
            ImageViewBindingAdapter.setViewDrawable(imageButton14, AppCompatResources.getDrawable(imageButton14.getContext(), R.drawable.ic_zoom_down_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomDown.getContext(), R.drawable.ic_zoom_down_pressed), null, Float.valueOf(this.btnZoomDown.getResources().getDimension(R.dimen.dp_42)), Float.valueOf(this.btnZoomDown.getResources().getDimension(R.dimen.dp_42)));
            ImageButton imageButton15 = this.btnZoomUp;
            BackgroundBindingAdapter.setViewBackground(imageButton15, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton15, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomUp, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton16 = this.btnZoomUp;
            ImageViewBindingAdapter.setViewDrawable(imageButton16, AppCompatResources.getDrawable(imageButton16.getContext(), R.drawable.ic_zoom_up_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomUp.getContext(), R.drawable.ic_zoom_up_pressed), null, null, null);
            View view = this.mboundView6;
            BackgroundBindingAdapter.setViewBackground(view, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView6.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.mboundView6, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView6.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if (j13 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnGroup, zSafeUnbox4);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnGroupOverview, zSafeUnbox);
        }
        if (j8 != 0) {
            ImageViewBindingAdapter.setViewDrawable(this.btnLocation, drawable, null, null, null, null, drawable2, null, null, null);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnMapSwitch, zSafeUnbox3);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnTrackMenu, zSafeUnbox2);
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
            this.mDirtyFlags = 256L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setDebugInfo(@Nullable String str) {
        this.mDebugInfo = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.rotation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setShowGroup(@Nullable Boolean bool) {
        this.mShowGroup = bool;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.showGroup);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setShowMapSwitch(@Nullable Boolean bool) {
        this.mShowMapSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.showMapSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setShowOverview(@Nullable Boolean bool) {
        this.mShowOverview = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showOverview);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setShowTrackMenu(@Nullable Boolean bool) {
        this.mShowTrackMenu = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showTrackMenu);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setTrackingDrawable(@Nullable Drawable drawable) {
        this.mTrackingDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.trackingDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOfflineFloatingWithGroupBinding
    public void setTrackingPressedDrawable(@Nullable Drawable drawable) {
        this.mTrackingPressedDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 8;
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
        } else if (BR.showOverview == i7) {
            setShowOverview((Boolean) obj);
        } else if (BR.trackingPressedDrawable == i7) {
            setTrackingPressedDrawable((Drawable) obj);
        } else if (BR.rotation == i7) {
            setRotation((Float) obj);
        } else if (BR.showTrackMenu == i7) {
            setShowTrackMenu((Boolean) obj);
        } else if (BR.showMapSwitch == i7) {
            setShowMapSwitch((Boolean) obj);
        } else {
            if (BR.showGroup != i7) {
                return false;
            }
            setShowGroup((Boolean) obj);
        }
        return true;
    }

    private ViewOfflineFloatingWithGroupBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[7], (ImageButton) objArr[4], (ImageButton) objArr[5], (ImageButton) objArr[8], (ImageButton) objArr[3], (ImageButton) objArr[9], (ImageButton) objArr[10], (ImageButton) objArr[2], (ImageButton) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btnCompass.setTag(null);
        this.btnGroup.setTag(null);
        this.btnGroupOverview.setTag(null);
        this.btnLocation.setTag(null);
        this.btnMapSwitch.setTag(null);
        this.btnSetting.setTag(null);
        this.btnTrackMenu.setTag(null);
        this.btnZoomDown.setTag(null);
        this.btnZoomUp.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[6];
        this.mboundView6 = view2;
        view2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
