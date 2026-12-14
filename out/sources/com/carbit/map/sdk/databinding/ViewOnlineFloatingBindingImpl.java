package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewOnlineFloatingBindingImpl extends ViewOnlineFloatingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_top, 13);
        sparseIntArray.put(R.id.guideline_bottom, 14);
    }

    public ViewOnlineFloatingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean z6;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Drawable drawable = this.mTrackingDrawable;
        Boolean bool = this.mShowHome;
        Boolean bool2 = this.mShowSetting;
        Boolean bool3 = this.mShowGroup;
        Boolean bool4 = this.mShowLocation;
        Boolean bool5 = this.mShowCompass;
        Boolean bool6 = this.mShowSearch;
        Boolean bool7 = this.mShowOverview;
        Drawable drawable2 = this.mTrackingPressedDrawable;
        Float f7 = this.mRotation;
        Boolean bool8 = this.mShowTrackMenu;
        Boolean bool9 = this.mShowMapSwitch;
        long j8 = j7 & 8705;
        long j9 = j7 & 8194;
        boolean zSafeUnbox = j9 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j10 = j7 & 8196;
        boolean zSafeUnbox2 = j10 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j11 = j7 & 8200;
        boolean zSafeUnbox3 = j11 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j12 = j7 & 8208;
        boolean zSafeUnbox4 = j12 != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        long j13 = j7 & 8224;
        boolean zSafeUnbox5 = j13 != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        long j14 = j7 & 8256;
        boolean zSafeUnbox6 = j14 != 0 ? ViewDataBinding.safeUnbox(bool6) : false;
        long j15 = j7 & 8448;
        boolean zSafeUnbox7 = j15 != 0 ? ViewDataBinding.safeUnbox(bool7) : false;
        long j16 = j7 & 9216;
        float fSafeUnbox = j16 != 0 ? ViewDataBinding.safeUnbox(f7) : 0.0f;
        long j17 = j7 & 10240;
        boolean zSafeUnbox8 = j17 != 0 ? ViewDataBinding.safeUnbox(bool8) : false;
        long j18 = j7 & 12288;
        boolean zSafeUnbox9 = j18 != 0 ? ViewDataBinding.safeUnbox(bool9) : false;
        boolean z7 = zSafeUnbox2;
        if (j16 != 0) {
            z6 = zSafeUnbox6;
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.btnCompass.setRotation(fSafeUnbox);
            }
        } else {
            z6 = zSafeUnbox6;
        }
        if (j13 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnCompass, zSafeUnbox5);
        }
        if ((j7 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) != 0) {
            ImageButton imageButton = this.btnCompass;
            BackgroundBindingAdapter.setViewBackground(imageButton, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCompass, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton2 = this.btnCompass;
            ImageViewBindingAdapter.setViewDrawable(imageButton2, AppCompatResources.getDrawable(imageButton2.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompass.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            ImageButton imageButton3 = this.btnGroup;
            BackgroundBindingAdapter.setViewBackground(imageButton3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton3, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroup, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton4 = this.btnGroup;
            ImageViewBindingAdapter.setViewDrawable(imageButton4, AppCompatResources.getDrawable(imageButton4.getContext(), R.drawable.ic_group_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnGroup.getContext(), R.drawable.ic_group_pressed), null, null, null);
            ImageButton imageButton5 = this.btnGroupOverview;
            BackgroundBindingAdapter.setViewBackground(imageButton5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton5, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupOverview.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroupOverview, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupOverview.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton6 = this.btnGroupOverview;
            ImageViewBindingAdapter.setViewDrawable(imageButton6, AppCompatResources.getDrawable(imageButton6.getContext(), R.drawable.ic_group_overview_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnGroupOverview.getContext(), R.drawable.ic_group_overview_pressed), null, null, null);
            ImageButton imageButton7 = this.btnHome;
            BackgroundBindingAdapter.setViewBackground(imageButton7, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton7, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnHome.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnHome, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnHome.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton8 = this.btnHome;
            ImageViewBindingAdapter.setViewDrawable(imageButton8, AppCompatResources.getDrawable(imageButton8.getContext(), R.drawable.ic_home_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnHome.getContext(), R.drawable.ic_home_pressed), null, null, null);
            ImageButton imageButton9 = this.btnLocation;
            BackgroundBindingAdapter.setViewBackground(imageButton9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton9, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnLocation, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton10 = this.btnMapSwitch;
            BackgroundBindingAdapter.setViewBackground(imageButton10, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton10, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMapSwitch, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMapSwitch.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton11 = this.btnMapSwitch;
            ImageViewBindingAdapter.setViewDrawable(imageButton11, AppCompatResources.getDrawable(imageButton11.getContext(), R.drawable.ic_online_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnMapSwitch.getContext(), R.drawable.ic_online_pressed), null, null, null);
            ImageButton imageButton12 = this.btnSetting;
            BackgroundBindingAdapter.setViewBackground(imageButton12, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton12, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSetting, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSetting.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton13 = this.btnSetting;
            ImageViewBindingAdapter.setViewDrawable(imageButton13, AppCompatResources.getDrawable(imageButton13.getContext(), R.drawable.ic_setting_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnSetting.getContext(), R.drawable.ic_setting_pressed), null, null, null);
            ImageButton imageButton14 = this.btnTrackMenu;
            BackgroundBindingAdapter.setViewBackground(imageButton14, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton14, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTrackMenu, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTrackMenu.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton15 = this.btnTrackMenu;
            ImageViewBindingAdapter.setViewDrawable(imageButton15, AppCompatResources.getDrawable(imageButton15.getContext(), R.drawable.ic_track_menu_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnTrackMenu.getContext(), R.drawable.ic_track_menu_pressed), null, null, null);
            ImageButton imageButton16 = this.btnZoomDown;
            BackgroundBindingAdapter.setViewBackground(imageButton16, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton16, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomDown, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton17 = this.btnZoomDown;
            ImageViewBindingAdapter.setViewDrawable(imageButton17, AppCompatResources.getDrawable(imageButton17.getContext(), R.drawable.ic_zoom_down_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomDown.getContext(), R.drawable.ic_zoom_down_pressed), null, null, null);
            ImageButton imageButton18 = this.btnZoomUp;
            BackgroundBindingAdapter.setViewBackground(imageButton18, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton18, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomUp, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton19 = this.btnZoomUp;
            ImageViewBindingAdapter.setViewDrawable(imageButton19, AppCompatResources.getDrawable(imageButton19.getContext(), R.drawable.ic_zoom_up_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomUp.getContext(), R.drawable.ic_zoom_up_pressed), null, null, null);
            View view = this.mboundView7;
            BackgroundBindingAdapter.setViewBackground(view, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(view, R.color.online_point_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView7.getResources().getDimension(R.dimen.dp_5), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView = this.tvSearch;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.map_search));
            TextView textView2 = this.tvSearch;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_2_color));
            TextView textView3 = this.tvSearch;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView3, AppCompatResources.getDrawable(textView3.getContext(), R.drawable.ic_search), null, null, null, null, null, null, Float.valueOf(this.tvSearch.getResources().getDimension(R.dimen.dp_21)), Float.valueOf(this.tvSearch.getResources().getDimension(R.dimen.dp_21)), Float.valueOf(this.tvSearch.getResources().getDimension(R.dimen.dp_8)));
            TextView textView4 = this.tvSearch;
            BackgroundBindingAdapter.setViewBackground(textView4, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView4, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvSearch.getResources().getDimension(R.dimen.dp_10), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnGroup, zSafeUnbox3);
        }
        if (j15 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnGroupOverview, zSafeUnbox7);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnHome, zSafeUnbox);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnLocation, zSafeUnbox4);
        }
        if (j8 != 0) {
            ImageViewBindingAdapter.setViewDrawable(this.btnLocation, drawable, null, null, null, null, drawable2, null, null, null);
        }
        if (j18 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnMapSwitch, zSafeUnbox9);
            CommonBindingAdapter.visibleOrInvisible(this.mboundView7, zSafeUnbox9);
        }
        if (j10 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnSetting, z7);
        }
        if (j17 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnTrackMenu, zSafeUnbox8);
        }
        if (j14 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.tvSearch, z6);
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
            this.mDirtyFlags = PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setDebugInfo(@Nullable String str) {
        this.mDebugInfo = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.rotation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowCompass(@Nullable Boolean bool) {
        this.mShowCompass = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showCompass);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowGroup(@Nullable Boolean bool) {
        this.mShowGroup = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.showGroup);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowHome(@Nullable Boolean bool) {
        this.mShowHome = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showHome);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowLocation(@Nullable Boolean bool) {
        this.mShowLocation = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.showLocation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowMapSwitch(@Nullable Boolean bool) {
        this.mShowMapSwitch = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.showMapSwitch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowOverview(@Nullable Boolean bool) {
        this.mShowOverview = bool;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.showOverview);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowSearch(@Nullable Boolean bool) {
        this.mShowSearch = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.showSearch);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowSetting(@Nullable Boolean bool) {
        this.mShowSetting = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showSetting);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setShowTrackMenu(@Nullable Boolean bool) {
        this.mShowTrackMenu = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.showTrackMenu);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setTrackingDrawable(@Nullable Drawable drawable) {
        this.mTrackingDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.trackingDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewOnlineFloatingBinding
    public void setTrackingPressedDrawable(@Nullable Drawable drawable) {
        this.mTrackingPressedDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.trackingPressedDrawable);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.trackingDrawable == i7) {
            setTrackingDrawable((Drawable) obj);
        } else if (BR.showHome == i7) {
            setShowHome((Boolean) obj);
        } else if (BR.showSetting == i7) {
            setShowSetting((Boolean) obj);
        } else if (BR.showGroup == i7) {
            setShowGroup((Boolean) obj);
        } else if (BR.showLocation == i7) {
            setShowLocation((Boolean) obj);
        } else if (BR.showCompass == i7) {
            setShowCompass((Boolean) obj);
        } else if (BR.showSearch == i7) {
            setShowSearch((Boolean) obj);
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
        } else {
            if (BR.showMapSwitch != i7) {
                return false;
            }
            setShowMapSwitch((Boolean) obj);
        }
        return true;
    }

    private ViewOnlineFloatingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[8], (ImageButton) objArr[4], (ImageButton) objArr[5], (ImageButton) objArr[3], (ImageButton) objArr[10], (ImageButton) objArr[6], (ImageButton) objArr[12], (ImageButton) objArr[9], (ImageButton) objArr[2], (ImageButton) objArr[1], (Guideline) objArr[14], (Guideline) objArr[13], (TextView) objArr[11]);
        this.mDirtyFlags = -1L;
        this.btnCompass.setTag(null);
        this.btnGroup.setTag(null);
        this.btnGroupOverview.setTag(null);
        this.btnHome.setTag(null);
        this.btnLocation.setTag(null);
        this.btnMapSwitch.setTag(null);
        this.btnSetting.setTag(null);
        this.btnTrackMenu.setTag(null);
        this.btnZoomDown.setTag(null);
        this.btnZoomUp.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[7];
        this.mboundView7 = view2;
        view2.setTag(null);
        this.tvSearch.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
