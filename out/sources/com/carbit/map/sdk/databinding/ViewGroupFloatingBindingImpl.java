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
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.group.bean.GroupDestination;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewGroupFloatingBindingImpl extends ViewGroupFloatingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final ConstraintLayout mboundView7;

    public ViewGroupFloatingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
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
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowGroupInfo;
        RecyclerView.Adapter adapter = this.mAdapter;
        Boolean bool2 = this.mShowGroupDestinationInfo;
        String str = this.mGroupNum;
        GroupDestination groupDestination = this.mDestination;
        String str2 = this.mGroupName;
        Boolean bool3 = this.mInoperable;
        long j8 = j7 & 193;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 |= zSafeUnbox ? PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : 16384L;
            }
            z6 = !zSafeUnbox;
            if ((j7 & 193) != 0) {
                j7 |= z6 ? 512L : 256L;
            }
        } else {
            zSafeUnbox = false;
            z6 = false;
        }
        boolean zSafeUnbox2 = (j7 & 132) != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        String name = ((j7 & 144) == 0 || groupDestination == null) ? null : groupDestination.getName();
        long j9 = j7 & 168;
        if (j9 != 0) {
            zIsEmpty = TextUtils.isEmpty(str2);
            if (j9 != 0) {
                j7 |= zIsEmpty ? PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : 1024L;
            }
            if ((j7 & 160) != 0) {
                j7 |= zIsEmpty ? PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
        } else {
            zIsEmpty = false;
        }
        long j10 = j7 & 160;
        if (j10 != 0) {
            string = zIsEmpty ? this.toolbar.getResources().getString(R.string.group_number) : str2;
        } else {
            string = null;
        }
        boolean z9 = (j7 & 33280) != 0 ? !ViewDataBinding.safeUnbox(bool3) : false;
        long j11 = j7 & 193;
        if (j11 != 0) {
            z8 = z6 ? z9 : false;
            z7 = zSafeUnbox ? z9 : false;
        } else {
            z7 = false;
            z8 = false;
        }
        long j12 = j7 & 168;
        if (j12 == 0) {
            str2 = null;
        } else if (zIsEmpty) {
            str2 = str;
        }
        if ((j7 & 128) != 0) {
            TextView textView = this.btnGroupDestinationGo;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.go));
            TextView textView2 = this.btnGroupDestinationGo;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupDestinationGo.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroupDestinationGo, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnGroupDestinationGo.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.btnGroupDestinationGo;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.btn_text), null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnGroupDestinationGo, R.color.btn_disable_text)), null);
            TextView textView4 = this.btnStop;
            TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.group_stop));
            TextView textView5 = this.btnStop;
            BackgroundBindingAdapter.setViewBackground(textView5, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView5, R.color.btn_red_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnStop.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnStop, R.color.btn_red_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnStop.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView6 = this.btnStop;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView6, ViewDataBinding.getColorFromResource(textView6, R.color.btn_text), null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnStop, R.color.btn_disable_text)), null);
            ImageView imageView = this.ivRightArrow;
            ViewBindingAdapter.setBackground(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_enter));
            ConstraintLayout constraintLayout = this.mboundView7;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setImageRight(toolbarView, AppCompatResources.getDrawable(toolbarView.getContext(), R.drawable.ic_toolbar_setting));
            ToolbarViewAdapter.setShowImageRight(this.toolbar, true);
            ToolbarView toolbarView2 = this.toolbar;
            BackgroundBindingAdapter.setViewBackground(toolbarView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(toolbarView2, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView7 = this.tvGroupDestination;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_2_color));
            TextView textView8 = this.tvGroupDestinationTitle;
            TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.group_destination));
            TextView textView9 = this.tvGroupDestinationTitle;
            textView9.setTextColor(ViewDataBinding.getColorFromResource(textView9, R.color.text_1_color));
            TextView textView10 = this.tvGroupName;
            textView10.setTextColor(ViewDataBinding.getColorFromResource(textView10, R.color.text_1_color));
            TextView textView11 = this.tvGrouping;
            TextViewBindingAdapter.setText(textView11, textView11.getResources().getString(R.string.group_ing));
            TextView textView12 = this.tvGrouping;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_2_color));
            TextView textView13 = this.tvTips;
            TextViewBindingAdapter.setText(textView13, textView13.getResources().getString(R.string.group_floating_tips));
            TextView textView14 = this.tvTips;
            textView14.setTextColor(ViewDataBinding.getColorFromResource(textView14, R.color.text_2_color));
            View view = this.vLineDestination;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.vLineStop;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            ConstraintLayout constraintLayout2 = this.vgGroupShortInfo;
            BackgroundBindingAdapter.setViewBackground(constraintLayout2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout2, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.vgGroupShortInfo.getResources().getDimension(R.dimen.dp_10), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if ((130 & j7) != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
        }
        if ((136 & j7) != 0) {
            ToolbarViewAdapter.setSubTitle(this.toolbar, str);
        }
        if (j10 != 0) {
            ToolbarViewAdapter.setTitle(this.toolbar, string);
        }
        if ((j7 & 144) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupDestination, name);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupName, str2);
        }
        if ((j7 & 132) != 0) {
            CommonBindingAdapter.visibleOrGone(this.vLineStop, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vgGroupDestinationInfo, zSafeUnbox2);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.vgGroupInfo, z7);
            CommonBindingAdapter.visibleOrInvisible(this.vgGroupShortInfo, z8);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setDestination(@Nullable GroupDestination groupDestination) {
        this.mDestination = groupDestination;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.destination);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setGroupName(@Nullable String str) {
        this.mGroupName = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.groupName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setGroupNum(@Nullable String str) {
        this.mGroupNum = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.groupNum);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setInoperable(@Nullable Boolean bool) {
        this.mInoperable = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.inoperable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setShowGroupDestinationInfo(@Nullable Boolean bool) {
        this.mShowGroupDestinationInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showGroupDestinationInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupFloatingBinding
    public void setShowGroupInfo(@Nullable Boolean bool) {
        this.mShowGroupInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.showGroupInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showGroupInfo == i7) {
            setShowGroupInfo((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else if (BR.showGroupDestinationInfo == i7) {
            setShowGroupDestinationInfo((Boolean) obj);
        } else if (BR.groupNum == i7) {
            setGroupNum((String) obj);
        } else if (BR.destination == i7) {
            setDestination((GroupDestination) obj);
        } else if (BR.groupName == i7) {
            setGroupName((String) obj);
        } else {
            if (BR.inoperable != i7) {
                return false;
            }
            setInoperable((Boolean) obj);
        }
        return true;
    }

    private ViewGroupFloatingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[11], (TextView) objArr[16], (ImageView) objArr[4], (RecyclerView) objArr[13], (ToolbarView) objArr[6], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[14], (View) objArr[12], (View) objArr[15], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[1]);
        this.mDirtyFlags = -1L;
        this.btnGroupDestinationGo.setTag(null);
        this.btnStop.setTag(null);
        this.ivRightArrow.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[7];
        this.mboundView7 = constraintLayout2;
        constraintLayout2.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        this.tvGroupDestination.setTag(null);
        this.tvGroupDestinationTitle.setTag(null);
        this.tvGroupName.setTag(null);
        this.tvGrouping.setTag(null);
        this.tvTips.setTag(null);
        this.vLineDestination.setTag(null);
        this.vLineStop.setTag(null);
        this.vgGroupDestinationInfo.setTag(null);
        this.vgGroupInfo.setTag(null);
        this.vgGroupShortInfo.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
