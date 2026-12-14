package com.carbit.map.sdk.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewTrackFloatingLandBindingImpl extends ViewTrackFloatingLandBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final ImageView mboundView11;

    @NonNull
    private final View mboundView3;

    @NonNull
    private final View mboundView4;

    public ViewTrackFloatingLandBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, sIncludes, sViewsWithIds));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x00fd A[PHI: r2 r12
  0x00fd: PHI (r2v4 long) = (r2v3 long), (r2v10 long) binds: [B:58:0x00e1, B:65:0x00f8] A[DONT_GENERATE, DONT_INLINE]
  0x00fd: PHI (r12v3 boolean) = (r12v2 boolean), (r12v7 boolean) binds: [B:58:0x00e1, B:65:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        String string;
        Drawable drawable;
        boolean zSafeUnbox;
        Drawable drawable2;
        boolean zSafeUnbox2;
        boolean z6;
        Resources resources;
        int i7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mIsPause;
        Boolean bool2 = this.mShowTrackBar;
        Boolean bool3 = this.mBlinkTrackBar;
        Boolean bool4 = this.mShowMenu;
        String str = this.mTrackDistance;
        String str2 = this.mTrackDuration;
        Boolean bool5 = this.mShowTrack;
        long j8 = j7 & 513;
        if (j8 != 0) {
            boolean zSafeUnbox3 = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 |= zSafeUnbox3 ? 532480L : 266240L;
            }
            Drawable drawable3 = AppCompatResources.getDrawable(this.btnTrackStartOrPause.getContext(), zSafeUnbox3 ? R.drawable.ic_track_start : R.drawable.ic_track_pause);
            if (zSafeUnbox3) {
                resources = this.btnTrackStartOrPause.getResources();
                i7 = R.string.continue_track;
            } else {
                resources = this.btnTrackStartOrPause.getResources();
                i7 = R.string.pause;
            }
            string = resources.getString(i7);
            drawable = drawable3;
        } else {
            string = null;
            drawable = null;
        }
        long j9 = j7 & 516;
        boolean z7 = false;
        if (j9 != 0) {
            boolean zSafeUnbox4 = ViewDataBinding.safeUnbox(bool2);
            if (j9 != 0) {
                j7 = zSafeUnbox4 ? j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_URI : j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            drawable2 = AppCompatResources.getDrawable(this.mboundView11.getContext(), zSafeUnbox4 ? R.drawable.ic_track_bar_down : R.drawable.ic_track_bar_up);
            zSafeUnbox = zSafeUnbox4;
        } else {
            zSafeUnbox = false;
            drawable2 = null;
        }
        boolean zSafeUnbox5 = (j7 & 528) != 0 ? ViewDataBinding.safeUnbox(bool4) : false;
        long j10 = j7 & 780;
        if (j10 != 0) {
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool5);
            if (j10 != 0) {
                j7 = zSafeUnbox2 ? j7 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j7 | 1024;
            }
            if ((j7 & 772) != 0) {
                j7 |= zSafeUnbox2 ? PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : 16384L;
            }
        } else {
            zSafeUnbox2 = false;
        }
        if ((j7 & 34816) != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool2);
            if ((j7 & 516) != 0) {
                j7 = zSafeUnbox ? j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_URI : j7 | PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            if ((j7 & PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) != 0) {
                z6 = !zSafeUnbox;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        long j11 = j7 & 780;
        if (j11 != 0) {
            if (!zSafeUnbox2) {
                z6 = false;
            }
            if (j11 != 0) {
                j7 = z6 ? j7 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : j7 | PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
        } else {
            z6 = false;
        }
        long j12 = j7 & 772;
        if (j12 == 0 || !zSafeUnbox2) {
            zSafeUnbox = false;
        }
        boolean zSafeUnbox6 = (j7 & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j13 = j7 & 780;
        if (j13 != 0 && z6) {
            z7 = zSafeUnbox6;
        }
        boolean z8 = z7;
        if ((j7 & 512) != 0) {
            TextView textView = this.btnMenuAddWaypoint;
            BackgroundBindingAdapter.setViewBackground(textView, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuAddWaypoint.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMenuAddWaypoint, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuAddWaypoint.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView2 = this.btnMenuExplore;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuExplore.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMenuExplore, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuExplore.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.btnMenuSaved;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuSaved.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMenuSaved, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuSaved.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView4 = this.btnMenuTrack;
            BackgroundBindingAdapter.setViewBackground(textView4, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView4, R.color.tab_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuTrack.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnMenuTrack, R.color.tab_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnMenuTrack.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView5 = this.btnTrackStartOrPause;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_1_color));
            TextView textView6 = this.btnTrackStartOrPause;
            BackgroundBindingAdapter.setViewBackground(textView6, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView6, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnTrackStartOrPause.getResources().getDimension(R.dimen.dp_8), this.btnTrackStartOrPause.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTrackStartOrPause, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.btnTrackStartOrPause.getResources().getDimension(R.dimen.dp_8), this.btnTrackStartOrPause.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView7 = this.btnTrackStop;
            TextViewBindingAdapter.setText(textView7, textView7.getResources().getString(R.string.track_finish));
            TextView textView8 = this.btnTrackStop;
            textView8.setTextColor(ViewDataBinding.getColorFromResource(textView8, R.color.text_1_color));
            TextView textView9 = this.btnTrackStop;
            BackgroundBindingAdapter.setViewBackground(textView9, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView9, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnTrackStop.getResources().getDimension(R.dimen.dp_8), this.btnTrackStop.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTrackStop, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, this.btnTrackStop.getResources().getDimension(R.dimen.dp_8), this.btnTrackStop.getResources().getDimension(R.dimen.dp_8), null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView10 = this.btnTrackStop;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableTop(textView10, AppCompatResources.getDrawable(textView10.getContext(), R.drawable.ic_track_stop), null, null, null, null, null, null, Float.valueOf(this.btnTrackStop.getResources().getDimension(R.dimen.dp_32)), Float.valueOf(this.btnTrackStop.getResources().getDimension(R.dimen.dp_32)), null);
            Button button = this.btnTrackStopMini;
            ViewBindingAdapter.setBackground(button, AppCompatResources.getDrawable(button.getContext(), R.drawable.ic_tracking));
            ImageView imageView = this.ivMenuAddWaypoint;
            ImageViewBindingAdapter.setImageDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_menu_addwaypoint));
            ImageView imageView2 = this.ivMenuExplore;
            ImageViewBindingAdapter.setImageDrawable(imageView2, AppCompatResources.getDrawable(imageView2.getContext(), R.drawable.ic_menu_explore));
            ImageView imageView3 = this.ivMenuSaved;
            ImageViewBindingAdapter.setImageDrawable(imageView3, AppCompatResources.getDrawable(imageView3.getContext(), R.drawable.ic_menu_saved));
            ImageView imageView4 = this.ivMenuTrack;
            ImageViewBindingAdapter.setImageDrawable(imageView4, AppCompatResources.getDrawable(imageView4.getContext(), R.drawable.ic_menu_track));
            View view = this.mboundView3;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.mboundView4;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            TextView textView11 = this.tvMenuAddWaypoint;
            TextViewBindingAdapter.setText(textView11, textView11.getResources().getString(R.string.menu_way_point));
            TextView textView12 = this.tvMenuAddWaypoint;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_1_color));
            TextView textView13 = this.tvMenuExplore;
            TextViewBindingAdapter.setText(textView13, textView13.getResources().getString(R.string.menu_explore));
            TextView textView14 = this.tvMenuExplore;
            textView14.setTextColor(ViewDataBinding.getColorFromResource(textView14, R.color.text_1_color));
            TextView textView15 = this.tvMenuSaved;
            TextViewBindingAdapter.setText(textView15, textView15.getResources().getString(R.string.menu_saved));
            TextView textView16 = this.tvMenuSaved;
            textView16.setTextColor(ViewDataBinding.getColorFromResource(textView16, R.color.text_1_color));
            TextView textView17 = this.tvMenuTrack;
            TextViewBindingAdapter.setText(textView17, textView17.getResources().getString(R.string.menu_track));
            TextView textView18 = this.tvMenuTrack;
            textView18.setTextColor(ViewDataBinding.getColorFromResource(textView18, R.color.text_1_color));
            TextView textView19 = this.tvTrackDistance;
            textView19.setTextColor(ViewDataBinding.getColorFromResource(textView19, R.color.text_1_color));
            TextView textView20 = this.tvTrackDistanceLabel;
            TextViewBindingAdapter.setText(textView20, textView20.getResources().getString(R.string.track_distance));
            TextView textView21 = this.tvTrackDistanceLabel;
            textView21.setTextColor(ViewDataBinding.getColorFromResource(textView21, R.color.text_2_color));
            TextView textView22 = this.tvTrackDuration;
            textView22.setTextColor(ViewDataBinding.getColorFromResource(textView22, R.color.text_1_color));
            TextView textView23 = this.tvTrackDurationLabel;
            TextViewBindingAdapter.setText(textView23, textView23.getResources().getString(R.string.track_time));
            TextView textView24 = this.tvTrackDurationLabel;
            textView24.setTextColor(ViewDataBinding.getColorFromResource(textView24, R.color.text_2_color));
            ConstraintLayout constraintLayout = this.vgMenu;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.offline_map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.vgMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, this.vgMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.vgMenu, R.color.offline_map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.vgMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, this.vgMenu.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ConstraintLayout constraintLayout2 = this.vgTrack;
            BackgroundBindingAdapter.setViewBackground(constraintLayout2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout2, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.vgTrack.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ConstraintLayout constraintLayout3 = this.vgTrackBar;
            BackgroundBindingAdapter.setViewBackground(constraintLayout3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout3, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, this.vgTrackBar.getResources().getDimension(R.dimen.dp_8), 0.0f, this.vgTrackBar.getResources().getDimension(R.dimen.dp_8), 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if ((513 & j7) != 0) {
            TextViewBindingAdapter.setText(this.btnTrackStartOrPause, string);
            TextView textView25 = this.btnTrackStartOrPause;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableTop(textView25, drawable, null, null, null, null, null, null, Float.valueOf(textView25.getResources().getDimension(R.dimen.dp_32)), Float.valueOf(this.btnTrackStartOrPause.getResources().getDimension(R.dimen.dp_32)), null);
        }
        if (j13 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnTrackStopMini, z8);
        }
        if ((516 & j7) != 0) {
            com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter.setViewDrawable(this.mboundView11, drawable2, null, null, null, null, null, null, null, null);
        }
        if ((544 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvTrackDistance, str);
        }
        if ((576 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvTrackDuration, str2);
        }
        if ((j7 & 528) != 0) {
            CommonBindingAdapter.visibleOrGone(this.vgMenu, zSafeUnbox5);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrGone(this.vgTrack, zSafeUnbox);
        }
        if ((j7 & 768) != 0) {
            CommonBindingAdapter.visibleOrGone(this.vgTrackBar, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vgTrackBarPlus, zSafeUnbox2);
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
            this.mDirtyFlags = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setBlinkTrackBar(@Nullable Boolean bool) {
        this.mBlinkTrackBar = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.blinkTrackBar);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setIsPause(@Nullable Boolean bool) {
        this.mIsPause = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.isPause);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setShowMenu(@Nullable Boolean bool) {
        this.mShowMenu = bool;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.showMenu);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setShowTrack(@Nullable Boolean bool) {
        this.mShowTrack = bool;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.showTrack);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setShowTrackBar(@Nullable Boolean bool) {
        this.mShowTrackBar = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showTrackBar);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setTrackDistance(@Nullable String str) {
        this.mTrackDistance = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.trackDistance);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setTrackDuration(@Nullable String str) {
        this.mTrackDuration = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.trackDuration);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setTrackingDrawable(@Nullable Drawable drawable) {
        this.mTrackingDrawable = drawable;
    }

    @Override // com.carbit.map.sdk.databinding.ViewTrackFloatingLandBinding
    public void setTrackingPressedDrawable(@Nullable Drawable drawable) {
        this.mTrackingPressedDrawable = drawable;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.isPause == i7) {
            setIsPause((Boolean) obj);
        } else if (BR.trackingDrawable == i7) {
            setTrackingDrawable((Drawable) obj);
        } else if (BR.showTrackBar == i7) {
            setShowTrackBar((Boolean) obj);
        } else if (BR.blinkTrackBar == i7) {
            setBlinkTrackBar((Boolean) obj);
        } else if (BR.showMenu == i7) {
            setShowMenu((Boolean) obj);
        } else if (BR.trackDistance == i7) {
            setTrackDistance((String) obj);
        } else if (BR.trackDuration == i7) {
            setTrackDuration((String) obj);
        } else if (BR.trackingPressedDrawable == i7) {
            setTrackingPressedDrawable((Drawable) obj);
        } else {
            if (BR.showTrack != i7) {
                return false;
            }
            setShowTrack((Boolean) obj);
        }
        return true;
    }

    private ViewTrackFloatingLandBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[18], (TextView) objArr[24], (TextView) objArr[21], (TextView) objArr[15], (TextView) objArr[2], (TextView) objArr[5], (Button) objArr[13], (ImageView) objArr[19], (ImageView) objArr[25], (ImageView) objArr[22], (ImageView) objArr[16], (TextView) objArr[20], (TextView) objArr[26], (TextView) objArr[23], (TextView) objArr[17], (TextView) objArr[8], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[7], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[10], (View) objArr[12]);
        this.mDirtyFlags = -1L;
        this.btnMenuAddWaypoint.setTag(null);
        this.btnMenuExplore.setTag(null);
        this.btnMenuSaved.setTag(null);
        this.btnMenuTrack.setTag(null);
        this.btnTrackStartOrPause.setTag(null);
        this.btnTrackStop.setTag(null);
        this.btnTrackStopMini.setTag(null);
        this.ivMenuAddWaypoint.setTag(null);
        this.ivMenuExplore.setTag(null);
        this.ivMenuSaved.setTag(null);
        this.ivMenuTrack.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[11];
        this.mboundView11 = imageView;
        imageView.setTag(null);
        View view2 = (View) objArr[3];
        this.mboundView3 = view2;
        view2.setTag(null);
        View view3 = (View) objArr[4];
        this.mboundView4 = view3;
        view3.setTag(null);
        this.tvMenuAddWaypoint.setTag(null);
        this.tvMenuExplore.setTag(null);
        this.tvMenuSaved.setTag(null);
        this.tvMenuTrack.setTag(null);
        this.tvTrackDistance.setTag(null);
        this.tvTrackDistanceLabel.setTag(null);
        this.tvTrackDuration.setTag(null);
        this.tvTrackDurationLabel.setTag(null);
        this.vgMenu.setTag(null);
        this.vgTrack.setTag(null);
        this.vgTrackBar.setTag(null);
        this.vgTrackBarPlus.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
