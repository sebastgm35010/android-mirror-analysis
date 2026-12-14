package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewNavigationBindingImpl extends ViewNavigationBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final TextView mboundView5;

    @NonNull
    private final TextView mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline, 20);
        sparseIntArray.put(R.id.maneuver_view, 21);
        sparseIntArray.put(R.id.fl_hud, 22);
    }

    public ViewNavigationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        float dimension;
        float dimension2;
        float f7;
        String str;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowHome;
        Boolean bool2 = this.mInoperable;
        Boolean bool3 = this.mShowGroup;
        String str2 = this.mRemainingTimeText;
        Boolean bool4 = this.mShowMirror;
        String str3 = this.mArriveTimeText;
        Boolean bool5 = this.mShowLocation;
        String str4 = this.mDistanceUnit;
        Boolean bool6 = this.mShowPresentationCross;
        Float f8 = this.mRotation;
        String str5 = this.mRemainingTimeUnit;
        String str6 = this.mRemainingDistanceText;
        boolean zSafeUnbox = (j7 & 32770) != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j8 = j7 & 32772;
        if (j8 != 0) {
            boolean zSafeUnbox2 = ViewDataBinding.safeUnbox(bool2);
            if (j8 != 0) {
                j7 |= zSafeUnbox2 ? 655360L : 327680L;
            }
            dimension2 = zSafeUnbox2 ? this.vgNavigationInfo.getResources().getDimension(R.dimen.dp_12) : 0.0f;
            dimension = this.vgNavigationInfo.getResources().getDimension(zSafeUnbox2 ? R.dimen.dp_12 : R.dimen.dp_0);
            j7 = j7;
        } else {
            dimension = 0.0f;
            dimension2 = 0.0f;
        }
        long j9 = j7 & 32776;
        boolean zSafeUnbox3 = j9 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j10 = j7 & 32784;
        long j11 = j7 & 32800;
        boolean zSafeUnbox4 = j11 != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        long j12 = j7 & 32832;
        long j13 = j7 & 32896;
        boolean zSafeUnbox5 = j13 != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        long j14 = j7 & 33024;
        long j15 = j7 & 33792;
        boolean zSafeUnbox6 = j15 != 0 ? ViewDataBinding.safeUnbox(bool6) : false;
        long j16 = j7 & 34816;
        float fSafeUnbox = j16 != 0 ? ViewDataBinding.safeUnbox(f8) : 0.0f;
        long j17 = j7 & 36864;
        long j18 = j7 & 49152;
        if (j16 != 0) {
            f7 = dimension;
            str = str2;
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.btnCompass.setRotation(fSafeUnbox);
            }
        } else {
            f7 = dimension;
            str = str2;
        }
        if ((j7 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0) {
            ImageButton imageButton = this.btnCompass;
            BackgroundBindingAdapter.setViewBackground(imageButton, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCompass, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton2 = this.btnCompass;
            ImageViewBindingAdapter.setViewDrawable(imageButton2, AppCompatResources.getDrawable(imageButton2.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompass.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            ImageButton imageButton3 = this.btnCompassTop;
            BackgroundBindingAdapter.setViewBackground(imageButton3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton3, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompassTop.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCompassTop, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompassTop.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton4 = this.btnCompassTop;
            ImageViewBindingAdapter.setViewDrawable(imageButton4, AppCompatResources.getDrawable(imageButton4.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompassTop.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            ImageButton imageButton5 = this.btnGroup;
            BackgroundBindingAdapter.setViewBackground(imageButton5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton5, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroup, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroup.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton6 = this.btnGroup;
            ImageViewBindingAdapter.setViewDrawable(imageButton6, AppCompatResources.getDrawable(imageButton6.getContext(), R.drawable.ic_group_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnGroup.getContext(), R.drawable.ic_group_pressed), null, null, null);
            ImageButton imageButton7 = this.btnHome;
            BackgroundBindingAdapter.setViewBackground(imageButton7, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton7, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnHome.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnHome, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnHome.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton8 = this.btnHome;
            ImageViewBindingAdapter.setViewDrawable(imageButton8, AppCompatResources.getDrawable(imageButton8.getContext(), R.drawable.ic_home_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnHome.getContext(), R.drawable.ic_home_pressed), null, null, null);
            TextView textView = this.btnLocation;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.return_location));
            TextView textView2 = this.btnLocation;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.tab_selected_bg));
            TextView textView3 = this.btnLocation;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnLocation, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLocation.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView4 = this.btnLocation;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView4, AppCompatResources.getDrawable(textView4.getContext(), R.drawable.ic_navigation_location), null, null, null, null, null, null, Float.valueOf(this.btnLocation.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.btnLocation.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.btnLocation.getResources().getDimension(R.dimen.dp_3)));
            ImageButton imageButton9 = this.btnMirror;
            BackgroundBindingAdapter.setViewBackground(imageButton9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton9, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMirror.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMirror, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMirror.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton10 = this.btnMirror;
            ImageViewBindingAdapter.setViewDrawable(imageButton10, AppCompatResources.getDrawable(imageButton10.getContext(), R.drawable.ic_mirror_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnMirror.getContext(), R.drawable.ic_mirror_pressed), null, null, null);
            ImageButton imageButton11 = this.btnZoomDown;
            BackgroundBindingAdapter.setViewBackground(imageButton11, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton11, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomDown, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomDown.getResources().getDimension(R.dimen.dp_21), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton12 = this.btnZoomDown;
            ImageViewBindingAdapter.setViewDrawable(imageButton12, AppCompatResources.getDrawable(imageButton12.getContext(), R.drawable.ic_zoom_down_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomDown.getContext(), R.drawable.ic_zoom_down_pressed), null, null, null);
            ImageButton imageButton13 = this.btnZoomUp;
            BackgroundBindingAdapter.setViewBackground(imageButton13, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton13, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnZoomUp, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, this.btnZoomUp.getResources().getDimension(R.dimen.dp_21), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton14 = this.btnZoomUp;
            ImageViewBindingAdapter.setViewDrawable(imageButton14, AppCompatResources.getDrawable(imageButton14.getContext(), R.drawable.ic_zoom_up_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnZoomUp.getContext(), R.drawable.ic_zoom_up_pressed), null, null, null);
            ImageView imageView = this.ivOverview;
            androidx.databinding.adapters.ImageViewBindingAdapter.setImageDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_nav_view_all));
            ImageView imageView2 = this.ivOverview;
            BackgroundBindingAdapter.setViewBackground(imageView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView2, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.ivOverview, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView3 = this.ivSetting;
            androidx.databinding.adapters.ImageViewBindingAdapter.setImageDrawable(imageView3, AppCompatResources.getDrawable(imageView3.getContext(), R.drawable.ic_nav_setting));
            ImageView imageView4 = this.ivSetting;
            BackgroundBindingAdapter.setViewBackground(imageView4, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView4, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.ivSetting, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView5 = this.ivStop;
            androidx.databinding.adapters.ImageViewBindingAdapter.setImageDrawable(imageView5, AppCompatResources.getDrawable(imageView5.getContext(), R.drawable.ic_nav_exit));
            ImageView imageView6 = this.ivStop;
            BackgroundBindingAdapter.setViewBackground(imageView6, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageView6, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.ivStop, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView5 = this.mboundView5;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView5, ViewDataBinding.getColorFromResource(textView5, R.color.text_2_color), null, null, null, null, null, null);
            TextView textView6 = this.mboundView7;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView6, ViewDataBinding.getColorFromResource(textView6, R.color.text_2_color), null, null, null, null, null, null);
            TextView textView7 = this.tvArrivalTime;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView7, ViewDataBinding.getColorFromResource(textView7, R.color.text_1_color), null, null, null, null, null, null);
            TextView textView8 = this.tvArrivalTimeLabel;
            TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.arrive_time_label_map));
            TextView textView9 = this.tvArrivalTimeLabel;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView9, ViewDataBinding.getColorFromResource(textView9, R.color.text_2_color), null, null, null, null, null, null);
            TextView textView10 = this.tvRemainingDistance;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView10, ViewDataBinding.getColorFromResource(textView10, R.color.text_1_color), null, null, null, null, null, null);
            TextView textView11 = this.tvRemainingTime;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView11, ViewDataBinding.getColorFromResource(textView11, R.color.text_1_color), null, null, null, null, null, null);
            View view = this.viewLine;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
        }
        if (j15 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnCompassTop, zSafeUnbox6);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnGroup, zSafeUnbox3);
        }
        if ((j7 & 32770) != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnHome, zSafeUnbox);
        }
        if (j13 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnLocation, zSafeUnbox5);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnMirror, zSafeUnbox4);
        }
        if (j17 != 0) {
            TextViewBindingAdapter.setText(this.mboundView5, str5);
        }
        if (j14 != 0) {
            TextViewBindingAdapter.setText(this.mboundView7, str4);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.tvArrivalTime, str3);
        }
        if (j18 != 0) {
            TextViewBindingAdapter.setText(this.tvRemainingDistance, str6);
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.tvRemainingTime, str);
        }
        if ((j7 & 32772) != 0) {
            float f9 = f7;
            CommonBindingAdapter.marginBottom(this.vgNavigationInfo, f9);
            ConstraintLayout constraintLayout = this.vgNavigationInfo;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.vgNavigationInfo.getResources().getDimension(R.dimen.dp_12), f9, this.vgNavigationInfo.getResources().getDimension(R.dimen.dp_12), dimension2, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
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
            this.mDirtyFlags = PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setArriveTimeText(@Nullable String str) {
        this.mArriveTimeText = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.arriveTimeText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setDistanceUnit(@Nullable String str) {
        this.mDistanceUnit = str;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.distanceUnit);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setHudVisiable(@Nullable Boolean bool) {
        this.mHudVisiable = bool;
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setInoperable(@Nullable Boolean bool) {
        this.mInoperable = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.inoperable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setRemainingDistanceText(@Nullable String str) {
        this.mRemainingDistanceText = str;
        synchronized (this) {
            this.mDirtyFlags |= 16384;
        }
        notifyPropertyChanged(BR.remainingDistanceText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setRemainingTimeText(@Nullable String str) {
        this.mRemainingTimeText = str;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.remainingTimeText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setRemainingTimeUnit(@Nullable String str) {
        this.mRemainingTimeUnit = str;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.remainingTimeUnit);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.rotation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setShowGroup(@Nullable Boolean bool) {
        this.mShowGroup = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.showGroup);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setShowHome(@Nullable Boolean bool) {
        this.mShowHome = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showHome);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setShowLocation(@Nullable Boolean bool) {
        this.mShowLocation = bool;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.showLocation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setShowMirror(@Nullable Boolean bool) {
        this.mShowMirror = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showMirror);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setShowPresentationCross(@Nullable Boolean bool) {
        this.mShowPresentationCross = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.showPresentationCross);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setTrackingDrawable(@Nullable Drawable drawable) {
        this.mTrackingDrawable = drawable;
    }

    @Override // com.carbit.map.sdk.databinding.ViewNavigationBinding
    public void setTrackingPressedDrawable(@Nullable Drawable drawable) {
        this.mTrackingPressedDrawable = drawable;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.trackingDrawable == i7) {
            setTrackingDrawable((Drawable) obj);
        } else if (BR.showHome == i7) {
            setShowHome((Boolean) obj);
        } else if (BR.inoperable == i7) {
            setInoperable((Boolean) obj);
        } else if (BR.showGroup == i7) {
            setShowGroup((Boolean) obj);
        } else if (BR.remainingTimeText == i7) {
            setRemainingTimeText((String) obj);
        } else if (BR.showMirror == i7) {
            setShowMirror((Boolean) obj);
        } else if (BR.arriveTimeText == i7) {
            setArriveTimeText((String) obj);
        } else if (BR.showLocation == i7) {
            setShowLocation((Boolean) obj);
        } else if (BR.distanceUnit == i7) {
            setDistanceUnit((String) obj);
        } else if (BR.trackingPressedDrawable == i7) {
            setTrackingPressedDrawable((Drawable) obj);
        } else if (BR.showPresentationCross == i7) {
            setShowPresentationCross((Boolean) obj);
        } else if (BR.rotation == i7) {
            setRotation((Float) obj);
        } else if (BR.remainingTimeUnit == i7) {
            setRemainingTimeUnit((String) obj);
        } else if (BR.hudVisiable == i7) {
            setHudVisiable((Boolean) obj);
        } else {
            if (BR.remainingDistanceText != i7) {
                return false;
            }
            setRemainingDistanceText((String) obj);
        }
        return true;
    }

    private ViewNavigationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[13], (ImageButton) objArr[12], (ImageButton) objArr[15], (ImageButton) objArr[14], (TextView) objArr[19], (ImageButton) objArr[18], (ImageButton) objArr[17], (ImageButton) objArr[16], (FrameLayout) objArr[22], (Guideline) objArr[20], (ImageView) objArr[9], (ImageView) objArr[10], (ImageView) objArr[11], (MapboxManeuverView) objArr[21], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[4], (ConstraintLayout) objArr[1], (View) objArr[8]);
        this.mDirtyFlags = -1L;
        this.btnCompass.setTag(null);
        this.btnCompassTop.setTag(null);
        this.btnGroup.setTag(null);
        this.btnHome.setTag(null);
        this.btnLocation.setTag(null);
        this.btnMirror.setTag(null);
        this.btnZoomDown.setTag(null);
        this.btnZoomUp.setTag(null);
        this.ivOverview.setTag(null);
        this.ivSetting.setTag(null);
        this.ivStop.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[5];
        this.mboundView5 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[7];
        this.mboundView7 = textView2;
        textView2.setTag(null);
        this.tvArrivalTime.setTag(null);
        this.tvArrivalTimeLabel.setTag(null);
        this.tvRemainingDistance.setTag(null);
        this.tvRemainingTime.setTag(null);
        this.vgNavigationInfo.setTag(null);
        this.viewLine.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
