package com.carbit.map.sdk.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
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
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.ExploreItem;
import com.carbit.map.sdk.ui.view.common.RatingBar;

/* JADX INFO: loaded from: classes3.dex */
public class ViewExploreTrackDetailBindingImpl extends ViewExploreTrackDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView6;

    @NonNull
    private final View mboundView9;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rating_rate, 16);
    }

    public ViewExploreTrackDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        String string;
        String str;
        String distanceStr;
        String durationStr;
        String name;
        Drawable drawable;
        boolean z6;
        String timeStr;
        int iLike;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ExploreItem exploreItem = this.mItem;
        long j8 = j7 & 3;
        String str2 = null;
        if (j8 != 0) {
            if (exploreItem != null) {
                String likeNumStr = exploreItem.getLikeNumStr();
                String description = exploreItem.getDescription();
                distanceStr = exploreItem.getDistanceStr();
                timeStr = exploreItem.getTimeStr();
                durationStr = exploreItem.getDurationStr();
                name = exploreItem.getName();
                iLike = exploreItem.getILike();
                str = likeNumStr;
                str2 = description;
            } else {
                str = null;
                distanceStr = null;
                timeStr = null;
                durationStr = null;
                name = null;
                iLike = 0;
            }
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            string = this.tvTime.getResources().getString(R.string.ride_on, timeStr);
            boolean z7 = iLike == 1;
            if (j8 != 0) {
                j7 |= z7 ? 8L : 4L;
            }
            boolean z8 = !zIsEmpty;
            Context context = this.tvLike.getContext();
            int i7 = z7 ? R.drawable.ic_like : R.drawable.ic_dislike;
            z6 = z8;
            drawable = AppCompatResources.getDrawable(context, i7);
        } else {
            string = null;
            str = null;
            distanceStr = null;
            durationStr = null;
            name = null;
            drawable = null;
            z6 = false;
        }
        if ((2 & j7) != 0) {
            TextView textView = this.btnLike;
            BackgroundBindingAdapter.setViewBackground(textView, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnLike.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView2 = this.btnSave;
            TextViewBindingAdapter.setText(textView2, textView2.getResources().getString(R.string.save_to_plans));
            TextView textView3 = this.btnSave;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSave.getResources().getDimension(R.dimen.dp_9), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSave, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnSave.getResources().getDimension(R.dimen.dp_9), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView4 = this.btnSave;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView4, ViewDataBinding.getColorFromResource(textView4, R.color.btn_disable_text), null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnSave, R.color.btn_text)), null, null, null);
            ImageView imageView = this.ivRightsArrow;
            ViewBindingAdapter.setBackground(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_enter));
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.offline_common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            View view = this.mboundView6;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.mboundView9;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            TextView textView5 = this.tvAbout;
            TextViewBindingAdapter.setText(textView5, textView5.getResources().getString(R.string.explore_description));
            TextView textView6 = this.tvAbout;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_1_color));
            TextView textView7 = this.tvDescription;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_1_color));
            TextView textView8 = this.tvDistance;
            textView8.setTextColor(ViewDataBinding.getColorFromResource(textView8, R.color.text_1_color));
            TextView textView9 = this.tvDistance;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView9, AppCompatResources.getDrawable(textView9.getContext(), R.drawable.ic_menu_track), null, null, null, null, null, null, Float.valueOf(this.tvDistance.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.tvDistance.getResources().getDimension(R.dimen.dp_20)), null);
            TextView textView10 = this.tvDuration;
            textView10.setTextColor(ViewDataBinding.getColorFromResource(textView10, R.color.text_1_color));
            TextView textView11 = this.tvDuration;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView11, AppCompatResources.getDrawable(textView11.getContext(), R.drawable.ic_menu_time), null, null, null, null, null, null, Float.valueOf(this.tvDuration.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.tvDuration.getResources().getDimension(R.dimen.dp_20)), null);
            TextView textView12 = this.tvLike;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_1_color));
            TextView textView13 = this.tvName;
            textView13.setTextColor(ViewDataBinding.getColorFromResource(textView13, R.color.text_1_color));
            TextView textView14 = this.tvRate;
            TextViewBindingAdapter.setText(textView14, textView14.getResources().getString(R.string.explore_rate));
            TextView textView15 = this.tvRate;
            textView15.setTextColor(ViewDataBinding.getColorFromResource(textView15, R.color.text_1_color));
            TextView textView16 = this.tvTime;
            textView16.setTextColor(ViewDataBinding.getColorFromResource(textView16, R.color.text_2_color));
            View view3 = this.vLine;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            ConstraintLayout constraintLayout2 = this.vgRate;
            BackgroundBindingAdapter.setViewBackground(constraintLayout2, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout2, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
        }
        if ((j7 & 3) != 0) {
            CommonBindingAdapter.visibleOrGone(this.tvAbout, z6);
            TextViewBindingAdapter.setText(this.tvDescription, str2);
            CommonBindingAdapter.visibleOrGone(this.tvDescription, z6);
            TextViewBindingAdapter.setText(this.tvDistance, distanceStr);
            TextViewBindingAdapter.setText(this.tvDuration, durationStr);
            TextViewBindingAdapter.setText(this.tvLike, str);
            TextView textView17 = this.tvLike;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView17, drawable, null, null, null, null, null, null, Float.valueOf(textView17.getResources().getDimension(R.dimen.dp_24)), Float.valueOf(this.tvLike.getResources().getDimension(R.dimen.dp_24)), Float.valueOf(this.tvLike.getResources().getDimension(R.dimen.dp_5)));
            TextViewBindingAdapter.setText(this.tvName, name);
            TextViewBindingAdapter.setText(this.tvTime, string);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewExploreTrackDetailBinding
    public void setItem(@Nullable ExploreItem exploreItem) {
        this.mItem = exploreItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.item != i7) {
            return false;
        }
        setItem((ExploreItem) obj);
        return true;
    }

    private ViewExploreTrackDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[14], (TextView) objArr[13], (ImageView) objArr[8], (RatingBar) objArr[16], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[4], (TextView) objArr[15], (TextView) objArr[1], (TextView) objArr[7], (TextView) objArr[2], (View) objArr[12], (ConstraintLayout) objArr[5]);
        this.mDirtyFlags = -1L;
        this.btnLike.setTag(null);
        this.btnSave.setTag(null);
        this.ivRightsArrow.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[6];
        this.mboundView6 = view2;
        view2.setTag(null);
        View view3 = (View) objArr[9];
        this.mboundView9 = view3;
        view3.setTag(null);
        this.tvAbout.setTag(null);
        this.tvDescription.setTag(null);
        this.tvDistance.setTag(null);
        this.tvDuration.setTag(null);
        this.tvLike.setTag(null);
        this.tvName.setTag(null);
        this.tvRate.setTag(null);
        this.tvTime.setTag(null);
        this.vLine.setTag(null);
        this.vgRate.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
