package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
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
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes3.dex */
public class ViewMapUpdateBindingImpl extends ViewMapUpdateBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final Group mboundView14;

    @NonNull
    private final Group mboundView19;

    @NonNull
    private final Group mboundView24;

    @NonNull
    private final ProgressBar mboundView28;

    @NonNull
    private final TextView mboundView29;

    @NonNull
    private final ProgressBar mboundView34;

    @NonNull
    private final TextView mboundView35;

    @NonNull
    private final ProgressBar mboundView37;

    @NonNull
    private final TextView mboundView38;

    @NonNull
    private final ProgressBar mboundView40;

    @NonNull
    private final TextView mboundView41;

    @NonNull
    private final Group mboundView9;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.cl_root, 43);
        sparseIntArray.put(R.id.guideline_left, 44);
        sparseIntArray.put(R.id.guideline_center, 45);
        sparseIntArray.put(R.id.guideline_right, 46);
        sparseIntArray.put(R.id.vg_next, 47);
    }

    public ViewMapUpdateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 48, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        int iSafeUnbox;
        boolean z6;
        boolean z7;
        int iSafeUnbox2;
        boolean z8;
        boolean z9;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        int iSafeUnbox3;
        boolean z10;
        boolean z11;
        Drawable drawable;
        boolean zSafeUnbox3;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mLocalTrailProgressText;
        Integer num = this.mLocalContoursProgress;
        Boolean bool = this.mShowTrail;
        Boolean bool2 = this.mShowContours;
        Integer num2 = this.mLocalTrailProgress;
        String str2 = this.mOnlineUpdateProgressText;
        Boolean bool3 = this.mOnlineUpdateStart;
        Integer num3 = this.mLocalOsmProgress;
        Integer num4 = this.mOnlineUpdateProgress;
        String str3 = this.mLocalOsmProgressText;
        Boolean bool4 = this.mOnlineUpdatePause;
        String str4 = this.mLocalContoursProgressText;
        Boolean bool5 = this.mOnlineUpdateEnable;
        Boolean bool6 = this.mShowOsm;
        long j8 = j7 & 16386;
        boolean z22 = false;
        if (j8 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(num);
            z6 = iSafeUnbox <= 0;
            z7 = iSafeUnbox > 0;
            if (j8 != 0) {
                j7 = z6 ? j7 | 16777216 : j7 | 8388608;
            }
            if ((j7 & 16386) != 0) {
                j7 = z7 ? j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
            }
        } else {
            iSafeUnbox = 0;
            z6 = false;
            z7 = false;
        }
        boolean zSafeUnbox4 = (j7 & 16388) != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        boolean zSafeUnbox5 = (j7 & 16392) != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j9 = j7 & 16400;
        if (j9 != 0) {
            iSafeUnbox2 = ViewDataBinding.safeUnbox(num2);
            z8 = iSafeUnbox2 > 0;
            z9 = iSafeUnbox2 <= 0;
            if (j9 != 0) {
                j7 = z8 ? j7 | TwinSpaceCacheUtils.STORAGE_UNIT_G : j7 | 536870912;
            }
            if ((j7 & 16400) != 0) {
                j7 = z9 ? j7 | 4294967296L : j7 | 2147483648L;
            }
        } else {
            iSafeUnbox2 = 0;
            z8 = false;
            z9 = false;
        }
        if ((j7 & 16448) != 0) {
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool3);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox2));
        } else {
            zSafeUnbox = false;
            zSafeUnbox2 = false;
        }
        long j10 = j7 & 16512;
        if (j10 != 0) {
            iSafeUnbox3 = ViewDataBinding.safeUnbox(num3);
            z10 = iSafeUnbox3 <= 0;
            z11 = iSafeUnbox3 > 0;
            if (j10 != 0) {
                j7 = z10 ? j7 | PlaybackStateCompat.ACTION_SET_REPEAT_MODE : j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
            }
            if ((j7 & 16512) != 0) {
                j7 = z11 ? j7 | 67108864 : j7 | 33554432;
            }
        } else {
            iSafeUnbox3 = 0;
            z10 = false;
            z11 = false;
        }
        int iSafeUnbox4 = (j7 & 16640) != 0 ? ViewDataBinding.safeUnbox(num4) : 0;
        long j11 = j7 & 17408;
        if (j11 != 0) {
            boolean zSafeUnbox6 = ViewDataBinding.safeUnbox(bool4);
            if (j11 != 0) {
                j7 |= zSafeUnbox6 ? 268435456L : 134217728L;
            }
            drawable = zSafeUnbox6 ? AppCompatResources.getDrawable(this.ivOnlineUpdatePause.getContext(), R.drawable.ic_download_start) : AppCompatResources.getDrawable(this.ivOnlineUpdatePause.getContext(), R.drawable.ic_download_pause);
            j7 = j7;
        } else {
            drawable = null;
        }
        boolean zSafeUnbox7 = (j7 & 20480) != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        long j12 = j7 & 24588;
        if (j12 != 0) {
            zSafeUnbox3 = ViewDataBinding.safeUnbox(bool6);
            z12 = !zSafeUnbox3;
            if (j12 != 0) {
                j7 = z12 ? j7 | PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED : j7 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
            }
        } else {
            zSafeUnbox3 = false;
            z12 = false;
        }
        boolean z23 = zSafeUnbox7;
        boolean z24 = (j7 & 8388608) != 0 && iSafeUnbox >= 100;
        boolean z25 = (j7 & 2147483648L) != 0 && iSafeUnbox2 >= 100;
        boolean z26 = (j7 & TwinSpaceCacheUtils.STORAGE_UNIT_G) != 0 && iSafeUnbox2 < 100;
        if ((j7 & PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) != 0) {
            zSafeUnbox5 = ViewDataBinding.safeUnbox(bool2);
            z13 = !zSafeUnbox5;
        } else {
            z13 = false;
        }
        boolean z27 = zSafeUnbox5;
        boolean z28 = (j7 & PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) != 0 && iSafeUnbox < 100;
        boolean z29 = (j7 & 67108864) != 0 && iSafeUnbox3 < 100;
        boolean z30 = (j7 & PlaybackStateCompat.ACTION_PREPARE_FROM_URI) != 0 && iSafeUnbox3 >= 100;
        if ((j7 & 16386) != 0) {
            if (!z7) {
                z28 = false;
            }
            if (z6) {
                z24 = true;
            }
            z14 = z28;
            z15 = z24;
        } else {
            z14 = false;
            z15 = false;
        }
        if ((j7 & 16512) != 0) {
            if (z10) {
                z30 = true;
            }
            if (!z11) {
                z29 = false;
            }
            z16 = z29;
            z17 = z30;
        } else {
            z16 = false;
            z17 = false;
        }
        long j13 = j7 & 24588;
        if (j13 != 0) {
            if (!z12) {
                z13 = false;
            }
            if (j13 != 0) {
                j7 = z13 ? j7 | PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED : j7 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
            }
        } else {
            z13 = false;
        }
        long j14 = j7 & 16400;
        if (j14 != 0) {
            if (!z8) {
                z26 = false;
            }
            z18 = z9 ? true : z25;
            z19 = z26;
        } else {
            z18 = false;
            z19 = false;
        }
        if ((j7 & PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED) != 0) {
            boolean zSafeUnbox8 = ViewDataBinding.safeUnbox(bool);
            z21 = !zSafeUnbox8;
            z20 = zSafeUnbox8;
        } else {
            z20 = zSafeUnbox4;
            z21 = false;
        }
        long j15 = j7 & 24588;
        if (j15 != 0 && z13) {
            z22 = z21;
        }
        boolean z31 = z22;
        if ((j7 & 16448) != 0) {
            CommonBindingAdapter.visibleOrGone(this.ivOnlineUpdatePause, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.mboundView28, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.mboundView29, zSafeUnbox2);
            CommonBindingAdapter.visibleOrInvisible(this.tvUpdateOnline, zSafeUnbox);
        }
        if ((j7 & 17408) != 0) {
            ImageView imageView = this.ivOnlineUpdatePause;
            ImageViewBindingAdapter.setViewDrawable(imageView, drawable, null, null, null, null, null, null, Float.valueOf(imageView.getResources().getDimension(R.dimen.dp_32)), Float.valueOf(this.ivOnlineUpdatePause.getResources().getDimension(R.dimen.dp_32)));
        }
        if ((j7 & 16384) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
            TextView textView = this.mboundView29;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_2_color));
            TextView textView2 = this.mboundView35;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.btn_text));
            TextView textView3 = this.mboundView38;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.btn_text));
            TextView textView4 = this.mboundView41;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.btn_text));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.setting_update));
            TextView textView5 = this.tvContoursStorage;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_2_color));
            TextView textView6 = this.tvContoursTitle;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_1_color));
            TextView textView7 = this.tvContoursVersion;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_2_color));
            TextView textView8 = this.tvCurrentVersion;
            TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.setting_current_version));
            TextView textView9 = this.tvCurrentVersion;
            textView9.setTextColor(ViewDataBinding.getColorFromResource(textView9, R.color.text_2_color));
            TextView textView10 = this.tvNoMapTitle;
            TextViewBindingAdapter.setText(textView10, textView10.getResources().getString(R.string.setting_current_no_map));
            TextView textView11 = this.tvNoMapTitle;
            textView11.setTextColor(ViewDataBinding.getColorFromResource(textView11, R.color.text_2_color));
            TextView textView12 = this.tvOsmStorage;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_2_color));
            TextView textView13 = this.tvOsmTitle;
            textView13.setTextColor(ViewDataBinding.getColorFromResource(textView13, R.color.text_1_color));
            TextView textView14 = this.tvOsmVersion;
            textView14.setTextColor(ViewDataBinding.getColorFromResource(textView14, R.color.text_2_color));
            TextView textView15 = this.tvStorage;
            textView15.setTextColor(ViewDataBinding.getColorFromResource(textView15, R.color.text_2_color));
            TextView textView16 = this.tvStorageTitle;
            TextViewBindingAdapter.setText(textView16, textView16.getResources().getString(R.string.setting_storage));
            TextView textView17 = this.tvStorageTitle;
            textView17.setTextColor(ViewDataBinding.getColorFromResource(textView17, R.color.text_1_color));
            TextView textView18 = this.tvTrailStorage;
            textView18.setTextColor(ViewDataBinding.getColorFromResource(textView18, R.color.text_2_color));
            TextView textView19 = this.tvTrailTitle;
            textView19.setTextColor(ViewDataBinding.getColorFromResource(textView19, R.color.text_1_color));
            TextView textView20 = this.tvTrailVersion;
            textView20.setTextColor(ViewDataBinding.getColorFromResource(textView20, R.color.text_2_color));
            TextView textView21 = this.tvUpdateLocalContours;
            textView21.setTextColor(ViewDataBinding.getColorFromResource(textView21, R.color.tab_text));
            TextView textView22 = this.tvUpdateLocalContours;
            BackgroundBindingAdapter.setViewBackground(textView22, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView22, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalContours.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvUpdateLocalContours, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalContours.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView23 = this.tvUpdateLocalOsm;
            textView23.setTextColor(ViewDataBinding.getColorFromResource(textView23, R.color.tab_text));
            TextView textView24 = this.tvUpdateLocalOsm;
            BackgroundBindingAdapter.setViewBackground(textView24, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView24, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalOsm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvUpdateLocalOsm, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalOsm.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView25 = this.tvUpdateLocalTitle;
            TextViewBindingAdapter.setText(textView25, textView25.getResources().getString(R.string.setting_local_map_update));
            TextView textView26 = this.tvUpdateLocalTitle;
            textView26.setTextColor(ViewDataBinding.getColorFromResource(textView26, R.color.text_1_color));
            TextView textView27 = this.tvUpdateLocalTrail;
            textView27.setTextColor(ViewDataBinding.getColorFromResource(textView27, R.color.tab_text));
            TextView textView28 = this.tvUpdateLocalTrail;
            BackgroundBindingAdapter.setViewBackground(textView28, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView28, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalTrail.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvUpdateLocalTrail, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateLocalTrail.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView29 = this.tvUpdateOnline;
            TextViewBindingAdapter.setText(textView29, textView29.getResources().getString(R.string.setting_online_update));
            TextView textView30 = this.tvUpdateOnline;
            textView30.setTextColor(ViewDataBinding.getColorFromResource(textView30, R.color.btn_text));
            TextView textView31 = this.tvUpdateOnline;
            BackgroundBindingAdapter.setViewBackground(textView31, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView31, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateOnline.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvUpdateOnline, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateOnline.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvUpdateOnline, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.tvUpdateOnline.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView32 = this.tvUpdateOnlineTitle;
            TextViewBindingAdapter.setText(textView32, textView32.getResources().getString(R.string.update_online));
            TextView textView33 = this.tvUpdateOnlineTitle;
            textView33.setTextColor(ViewDataBinding.getColorFromResource(textView33, R.color.text_1_color));
            View view = this.vContoursLine;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.vCurrentVersionLine;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            View view3 = this.vNoMapLine;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            View view4 = this.vOsmLine;
            ViewBindingAdapter.setBackground(view4, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view4, R.color.line_bg)));
            View view5 = this.vStorageLine;
            ViewBindingAdapter.setBackground(view5, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view5, R.color.line_bg)));
            View view6 = this.vTrailLine;
            ViewBindingAdapter.setBackground(view6, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view6, R.color.line_bg)));
            View view7 = this.vUpdateLocalLine;
            ViewBindingAdapter.setBackground(view7, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view7, R.color.line_bg)));
            View view8 = this.vUpdateOnlineLine;
            ViewBindingAdapter.setBackground(view8, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view8, R.color.line_bg)));
            View view9 = this.vUpdateOnlineUpLine;
            ViewBindingAdapter.setBackground(view9, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view9, R.color.line_bg)));
        }
        if ((j7 & 24576) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView14, zSafeUnbox3);
        }
        if ((j7 & 16392) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView19, z27);
        }
        if ((j7 & 16388) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView24, z20);
        }
        if ((j7 & 16640) != 0) {
            this.mboundView28.setProgress(iSafeUnbox4);
        }
        if ((j7 & 16416) != 0) {
            TextViewBindingAdapter.setText(this.mboundView29, str2);
        }
        if ((j7 & 16512) != 0) {
            this.mboundView34.setProgress(iSafeUnbox3);
            CommonBindingAdapter.visibleOrGone(this.mboundView34, z16);
            CommonBindingAdapter.visibleOrGone(this.mboundView35, z16);
            CommonBindingAdapter.visibleOrInvisible(this.tvUpdateLocalOsm, z17);
        }
        if ((16896 & j7) != 0) {
            TextViewBindingAdapter.setText(this.mboundView35, str3);
        }
        if ((j7 & 16386) != 0) {
            this.mboundView37.setProgress(iSafeUnbox);
            CommonBindingAdapter.visibleOrGone(this.mboundView37, z14);
            CommonBindingAdapter.visibleOrGone(this.mboundView38, z14);
            CommonBindingAdapter.visibleOrInvisible(this.tvUpdateLocalContours, z15);
        }
        if ((18432 & j7) != 0) {
            TextViewBindingAdapter.setText(this.mboundView38, str4);
        }
        if (j14 != 0) {
            this.mboundView40.setProgress(iSafeUnbox2);
            boolean z32 = z19;
            CommonBindingAdapter.visibleOrGone(this.mboundView40, z32);
            CommonBindingAdapter.visibleOrGone(this.mboundView41, z32);
            CommonBindingAdapter.visibleOrInvisible(this.tvUpdateLocalTrail, z18);
        }
        if ((16385 & j7) != 0) {
            TextViewBindingAdapter.setText(this.mboundView41, str);
        }
        if (j15 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView9, z31);
        }
        if ((j7 & 20480) != 0) {
            this.tvUpdateOnline.setEnabled(z23);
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
            this.mDirtyFlags = 16384L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalContoursProgress(@Nullable Integer num) {
        this.mLocalContoursProgress = num;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.localContoursProgress);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalContoursProgressText(@Nullable String str) {
        this.mLocalContoursProgressText = str;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.localContoursProgressText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalOsmProgress(@Nullable Integer num) {
        this.mLocalOsmProgress = num;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.localOsmProgress);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalOsmProgressText(@Nullable String str) {
        this.mLocalOsmProgressText = str;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.localOsmProgressText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalTrailProgress(@Nullable Integer num) {
        this.mLocalTrailProgress = num;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.localTrailProgress);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setLocalTrailProgressText(@Nullable String str) {
        this.mLocalTrailProgressText = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.localTrailProgressText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setOnlineUpdateEnable(@Nullable Boolean bool) {
        this.mOnlineUpdateEnable = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.onlineUpdateEnable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setOnlineUpdatePause(@Nullable Boolean bool) {
        this.mOnlineUpdatePause = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.onlineUpdatePause);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setOnlineUpdateProgress(@Nullable Integer num) {
        this.mOnlineUpdateProgress = num;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.onlineUpdateProgress);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setOnlineUpdateProgressText(@Nullable String str) {
        this.mOnlineUpdateProgressText = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.onlineUpdateProgressText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setOnlineUpdateStart(@Nullable Boolean bool) {
        this.mOnlineUpdateStart = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.onlineUpdateStart);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setShowContours(@Nullable Boolean bool) {
        this.mShowContours = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.showContours);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setShowOsm(@Nullable Boolean bool) {
        this.mShowOsm = bool;
        synchronized (this) {
            this.mDirtyFlags |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        }
        notifyPropertyChanged(BR.showOsm);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewMapUpdateBinding
    public void setShowTrail(@Nullable Boolean bool) {
        this.mShowTrail = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showTrail);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.localTrailProgressText == i7) {
            setLocalTrailProgressText((String) obj);
        } else if (BR.localContoursProgress == i7) {
            setLocalContoursProgress((Integer) obj);
        } else if (BR.showTrail == i7) {
            setShowTrail((Boolean) obj);
        } else if (BR.showContours == i7) {
            setShowContours((Boolean) obj);
        } else if (BR.localTrailProgress == i7) {
            setLocalTrailProgress((Integer) obj);
        } else if (BR.onlineUpdateProgressText == i7) {
            setOnlineUpdateProgressText((String) obj);
        } else if (BR.onlineUpdateStart == i7) {
            setOnlineUpdateStart((Boolean) obj);
        } else if (BR.localOsmProgress == i7) {
            setLocalOsmProgress((Integer) obj);
        } else if (BR.onlineUpdateProgress == i7) {
            setOnlineUpdateProgress((Integer) obj);
        } else if (BR.localOsmProgressText == i7) {
            setLocalOsmProgressText((String) obj);
        } else if (BR.onlineUpdatePause == i7) {
            setOnlineUpdatePause((Boolean) obj);
        } else if (BR.localContoursProgressText == i7) {
            setLocalContoursProgressText((String) obj);
        } else if (BR.onlineUpdateEnable == i7) {
            setOnlineUpdateEnable((Boolean) obj);
        } else {
            if (BR.showOsm != i7) {
                return false;
            }
            setShowOsm((Boolean) obj);
        }
        return true;
    }

    private ViewMapUpdateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[43], (Guideline) objArr[45], (Guideline) objArr[44], (Guideline) objArr[46], (ImageView) objArr[30], (ToolbarView) objArr[1], (TextView) objArr[17], (TextView) objArr[15], (TextView) objArr[16], (TextView) objArr[5], (TextView) objArr[7], (TextView) objArr[12], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[22], (TextView) objArr[20], (TextView) objArr[21], (TextView) objArr[36], (TextView) objArr[33], (TextView) objArr[32], (TextView) objArr[39], (TextView) objArr[27], (TextView) objArr[26], (View) objArr[18], (View) objArr[6], (View) objArr[8], (View) objArr[13], (View) objArr[4], (View) objArr[23], (View) objArr[42], (View) objArr[31], (View) objArr[25], (FrameLayout) objArr[47]);
        this.mDirtyFlags = -1L;
        this.ivOnlineUpdatePause.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[14];
        this.mboundView14 = group;
        group.setTag(null);
        Group group2 = (Group) objArr[19];
        this.mboundView19 = group2;
        group2.setTag(null);
        Group group3 = (Group) objArr[24];
        this.mboundView24 = group3;
        group3.setTag(null);
        ProgressBar progressBar = (ProgressBar) objArr[28];
        this.mboundView28 = progressBar;
        progressBar.setTag(null);
        TextView textView = (TextView) objArr[29];
        this.mboundView29 = textView;
        textView.setTag(null);
        ProgressBar progressBar2 = (ProgressBar) objArr[34];
        this.mboundView34 = progressBar2;
        progressBar2.setTag(null);
        TextView textView2 = (TextView) objArr[35];
        this.mboundView35 = textView2;
        textView2.setTag(null);
        ProgressBar progressBar3 = (ProgressBar) objArr[37];
        this.mboundView37 = progressBar3;
        progressBar3.setTag(null);
        TextView textView3 = (TextView) objArr[38];
        this.mboundView38 = textView3;
        textView3.setTag(null);
        ProgressBar progressBar4 = (ProgressBar) objArr[40];
        this.mboundView40 = progressBar4;
        progressBar4.setTag(null);
        TextView textView4 = (TextView) objArr[41];
        this.mboundView41 = textView4;
        textView4.setTag(null);
        Group group4 = (Group) objArr[9];
        this.mboundView9 = group4;
        group4.setTag(null);
        this.toolbar.setTag(null);
        this.tvContoursStorage.setTag(null);
        this.tvContoursTitle.setTag(null);
        this.tvContoursVersion.setTag(null);
        this.tvCurrentVersion.setTag(null);
        this.tvNoMapTitle.setTag(null);
        this.tvOsmStorage.setTag(null);
        this.tvOsmTitle.setTag(null);
        this.tvOsmVersion.setTag(null);
        this.tvStorage.setTag(null);
        this.tvStorageTitle.setTag(null);
        this.tvTrailStorage.setTag(null);
        this.tvTrailTitle.setTag(null);
        this.tvTrailVersion.setTag(null);
        this.tvUpdateLocalContours.setTag(null);
        this.tvUpdateLocalOsm.setTag(null);
        this.tvUpdateLocalTitle.setTag(null);
        this.tvUpdateLocalTrail.setTag(null);
        this.tvUpdateOnline.setTag(null);
        this.tvUpdateOnlineTitle.setTag(null);
        this.vContoursLine.setTag(null);
        this.vCurrentVersionLine.setTag(null);
        this.vNoMapLine.setTag(null);
        this.vOsmLine.setTag(null);
        this.vStorageLine.setTag(null);
        this.vTrailLine.setTag(null);
        this.vUpdateLocalLine.setTag(null);
        this.vUpdateOnlineLine.setTag(null);
        this.vUpdateOnlineUpLine.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
