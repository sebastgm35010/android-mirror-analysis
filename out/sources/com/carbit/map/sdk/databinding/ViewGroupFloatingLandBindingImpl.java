package com.carbit.map.sdk.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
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
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.group.bean.GroupDestination;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewGroupFloatingLandBindingImpl extends ViewGroupFloatingLandBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_center, 19);
    }

    public ViewGroupFloatingLandBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean zSafeUnbox;
        boolean z6;
        boolean zIsEmpty;
        String string;
        boolean z7;
        boolean z8;
        String str;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowGroupInfo;
        String str2 = this.mColorCode;
        Boolean bool2 = this.mShowRadioInfo;
        RecyclerView.Adapter adapter = this.mAdapter;
        String str3 = this.mRadioFrequency;
        Boolean bool3 = this.mShowGroupDestinationInfo;
        String str4 = this.mGroupNum;
        GroupDestination groupDestination = this.mDestination;
        String str5 = this.mGroupName;
        Boolean bool4 = this.mIsOffline;
        Boolean bool5 = this.mInoperable;
        long j8 = j7 & 3077;
        boolean z9 = false;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 = zSafeUnbox ? j7 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : j7 | PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            }
            if ((j7 & 3073) != 0) {
                j7 |= zSafeUnbox ? PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            long j9 = j7 & 3073;
            if (j9 != 0) {
                z6 = !zSafeUnbox;
                if (j9 != 0) {
                    j7 |= z6 ? PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                }
            } else {
                z6 = false;
            }
        } else {
            zSafeUnbox = false;
            z6 = false;
        }
        boolean zSafeUnbox2 = (j7 & 2080) != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        String name = ((j7 & 2176) == 0 || groupDestination == null) ? null : groupDestination.getName();
        long j10 = j7 & 2368;
        if (j10 != 0) {
            zIsEmpty = TextUtils.isEmpty(str5);
            if (j10 != 0) {
                j7 |= zIsEmpty ? PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : 16384L;
            }
            if ((j7 & 2304) != 0) {
                j7 |= zIsEmpty ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
        } else {
            zIsEmpty = false;
        }
        boolean zSafeUnbox3 = (j7 & 2560) != 0 ? ViewDataBinding.safeUnbox(Boolean.valueOf(!ViewDataBinding.safeUnbox(bool4))) : false;
        boolean zSafeUnbox4 = (j7 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        if ((j7 & 2304) != 0) {
            string = zIsEmpty ? this.toolbar.getResources().getString(R.string.group_number) : str5;
        } else {
            string = null;
        }
        boolean z10 = (j7 & 2105344) != 0 ? !ViewDataBinding.safeUnbox(bool5) : false;
        if ((j7 & 3073) != 0) {
            z7 = z6 ? z10 : false;
            z8 = zSafeUnbox ? z10 : false;
        } else {
            z7 = false;
            z8 = false;
        }
        if ((j7 & 2368) != 0) {
            if (zIsEmpty) {
                str5 = str4;
            }
            str = str5;
        } else {
            str = null;
        }
        long j11 = j7 & 3077;
        if (j11 != 0) {
            if (!zSafeUnbox) {
                zSafeUnbox4 = false;
            }
            if (j11 != 0) {
                j7 = zSafeUnbox4 ? j7 | 8388608 : j7 | PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
            }
        } else {
            zSafeUnbox4 = false;
        }
        boolean z11 = (j7 & 8388608) != 0 ? !ViewDataBinding.safeUnbox(bool5) : z10;
        long j12 = j7 & 3077;
        if (j12 != 0 && zSafeUnbox4) {
            z9 = z11;
        }
        boolean z12 = z9;
        if ((j7 & PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) != 0) {
            TextView textView = this.btnGroupDestinationGo;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.go));
            TextView textView2 = this.btnGroupDestinationGo;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.btn_text));
            TextView textView3 = this.btnGroupDestinationGo;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupDestinationGo.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroupDestinationGo, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupDestinationGo.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView4 = this.btnStop;
            TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.group_stop));
            TextView textView5 = this.btnStop;
            BackgroundBindingAdapter.setViewBackground(textView5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView5, R.color.btn_red_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnStop.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnStop, R.color.btn_red_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnStop.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView6 = this.btnStop;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView6, ViewDataBinding.getColorFromResource(textView6, R.color.btn_text), null, null, null, null, null, null);
            ImageView imageView = this.ivGroupRadioLogo;
            ImageViewBindingAdapter.setViewDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_group_radio), null, null, null, null, null, null, null, null);
            ImageView imageView2 = this.ivRightArrow;
            ViewBindingAdapter.setBackground(imageView2, AppCompatResources.getDrawable(imageView2.getContext(), R.drawable.ic_enter));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setImageRight(toolbarView, AppCompatResources.getDrawable(toolbarView.getContext(), R.drawable.ic_toolbar_setting));
            ToolbarViewAdapter.setShowImageRight(this.toolbar, true);
            TextView textView7 = this.tvGroupDestination;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_2_color));
            TextView textView8 = this.tvGroupDestinationTitle;
            TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.group_destination));
            TextView textView9 = this.tvGroupDestinationTitle;
            textView9.setTextColor(ViewDataBinding.getColorFromResource(textView9, R.color.text_1_color));
            TextView textView10 = this.tvGroupName;
            textView10.setTextColor(ViewDataBinding.getColorFromResource(textView10, R.color.text_1_color));
            TextView textView11 = this.tvGroupRadioCode;
            textView11.setTextColor(ViewDataBinding.getColorFromResource(textView11, R.color.text_2_color));
            TextView textView12 = this.tvGroupRadioFrequency;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_1_color));
            TextView textView13 = this.tvGrouping;
            TextViewBindingAdapter.setText(textView13, textView13.getResources().getString(R.string.group_ing));
            TextView textView14 = this.tvGrouping;
            textView14.setTextColor(ViewDataBinding.getColorFromResource(textView14, R.color.text_2_color));
            View view = this.vLineDestination;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.vLineStop;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            ConstraintLayout constraintLayout = this.vgGroupInfo;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ConstraintLayout constraintLayout2 = this.vgGroupRadioInfo;
            BackgroundBindingAdapter.setViewBackground(constraintLayout2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout2, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.vgGroupRadioInfo.getResources().getDimension(R.dimen.dp_24), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ConstraintLayout constraintLayout3 = this.vgGroupShortInfo;
            BackgroundBindingAdapter.setViewBackground(constraintLayout3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout3, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.vgGroupShortInfo.getResources().getDimension(R.dimen.dp_10), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if ((j7 & 2560) != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnGroupDestinationGo, zSafeUnbox3);
        }
        if ((j7 & 2056) != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
        }
        if ((2112 & j7) != 0) {
            ToolbarViewAdapter.setSubTitle(this.toolbar, str4);
        }
        if ((j7 & 2304) != 0) {
            ToolbarViewAdapter.setTitle(this.toolbar, string);
        }
        if ((j7 & 2176) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupDestination, name);
        }
        if ((j7 & 2368) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupName, str);
        }
        if ((2050 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupRadioCode, str2);
        }
        if ((2064 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupRadioFrequency, str3);
        }
        if ((j7 & 2080) != 0) {
            CommonBindingAdapter.visibleOrGone(this.vLineStop, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vgGroupDestinationInfo, zSafeUnbox2);
        }
        if ((j7 & 3073) != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.vgGroupInfo, z8);
            CommonBindingAdapter.visibleOrInvisible(this.vgGroupShortInfo, z7);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.vgGroupRadioInfo, z12);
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
            this.mDirtyFlags = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setColorCode(@Nullable String str) {
        this.mColorCode = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.colorCode);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setDestination(@Nullable GroupDestination groupDestination) {
        this.mDestination = groupDestination;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.destination);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setGroupName(@Nullable String str) {
        this.mGroupName = str;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.groupName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setGroupNum(@Nullable String str) {
        this.mGroupNum = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.groupNum);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setInoperable(@Nullable Boolean bool) {
        this.mInoperable = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.inoperable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setIsOffline(@Nullable Boolean bool) {
        this.mIsOffline = bool;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.isOffline);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setRadioFrequency(@Nullable String str) {
        this.mRadioFrequency = str;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.radioFrequency);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setShowGroupDestinationInfo(@Nullable Boolean bool) {
        this.mShowGroupDestinationInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showGroupDestinationInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setShowGroupInfo(@Nullable Boolean bool) {
        this.mShowGroupInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.showGroupInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingLandBinding
    public void setShowRadioInfo(@Nullable Boolean bool) {
        this.mShowRadioInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showRadioInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showGroupInfo == i7) {
            setShowGroupInfo((Boolean) obj);
        } else if (BR.colorCode == i7) {
            setColorCode((String) obj);
        } else if (BR.showRadioInfo == i7) {
            setShowRadioInfo((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else if (BR.radioFrequency == i7) {
            setRadioFrequency((String) obj);
        } else if (BR.showGroupDestinationInfo == i7) {
            setShowGroupDestinationInfo((Boolean) obj);
        } else if (BR.groupNum == i7) {
            setGroupNum((String) obj);
        } else if (BR.destination == i7) {
            setDestination((GroupDestination) obj);
        } else if (BR.groupName == i7) {
            setGroupName((String) obj);
        } else if (BR.isOffline == i7) {
            setIsOffline((Boolean) obj);
        } else {
            if (BR.inoperable != i7) {
                return false;
            }
            setInoperable((Boolean) obj);
        }
        return true;
    }

    private ViewGroupFloatingLandBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[10], (TextView) objArr[14], (Guideline) objArr[19], (ImageView) objArr[16], (ImageView) objArr[4], (RecyclerView) objArr[12], (ToolbarView) objArr[6], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[2], (TextView) objArr[18], (TextView) objArr[17], (TextView) objArr[3], (View) objArr[11], (View) objArr[13], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[15], (ConstraintLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btnGroupDestinationGo.setTag(null);
        this.btnStop.setTag(null);
        this.ivGroupRadioLogo.setTag(null);
        this.ivRightArrow.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        this.tvGroupDestination.setTag(null);
        this.tvGroupDestinationTitle.setTag(null);
        this.tvGroupName.setTag(null);
        this.tvGroupRadioCode.setTag(null);
        this.tvGroupRadioFrequency.setTag(null);
        this.tvGrouping.setTag(null);
        this.vLineDestination.setTag(null);
        this.vLineStop.setTag(null);
        this.vgGroupDestinationInfo.setTag(null);
        this.vgGroupInfo.setTag(null);
        this.vgGroupRadioInfo.setTag(null);
        this.vgGroupShortInfo.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
