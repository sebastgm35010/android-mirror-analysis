package com.carbit.map.sdk.databinding;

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
public class ItemExploreTrackLandBindingImpl extends ItemExploreTrackLandBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView8;

    public ItemExploreTrackLandBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        String durationStr;
        String str;
        String str2;
        Long likeNum;
        String str3;
        String str4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        String likeNumStr;
        Double rateNum;
        String distanceStr;
        String timeStr;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        ExploreItem exploreItem = this.mItem;
        long j8 = j7 & 3;
        Double d7 = null;
        String userName = null;
        if (j8 != 0) {
            if (exploreItem != null) {
                userName = exploreItem.getUserName();
                likeNumStr = exploreItem.getLikeNumStr();
                rateNum = exploreItem.getRateNum();
                distanceStr = exploreItem.getDistanceStr();
                timeStr = exploreItem.getTimeStr();
                likeNum = exploreItem.getLikeNum();
                durationStr = exploreItem.getDurationStr();
            } else {
                durationStr = null;
                likeNumStr = null;
                rateNum = null;
                distanceStr = null;
                timeStr = null;
                likeNum = null;
            }
            String string = this.tvName.getResources().getString(R.string.shared_track, userName);
            z6 = rateNum != null;
            boolean z10 = likeNum != null;
            if (j8 != 0) {
                j7 = z6 ? j7 | 32 : j7 | 16;
            }
            if ((j7 & 3) != 0) {
                j7 = z10 ? j7 | 8 : j7 | 4;
            }
            str = string;
            d7 = rateNum;
            str3 = distanceStr;
            str4 = timeStr;
            String str5 = likeNumStr;
            z7 = z10;
            str2 = str5;
        } else {
            durationStr = null;
            str = null;
            str2 = null;
            likeNum = null;
            str3 = null;
            str4 = null;
            z6 = false;
            z7 = false;
        }
        boolean z11 = (32 & j7) != 0 && ViewDataBinding.safeUnbox(d7) > 0.0d;
        boolean z12 = (8 & j7) != 0 && ViewDataBinding.safeUnbox(likeNum) > 0;
        long j9 = 3 & j7;
        if (j9 != 0) {
            if (!z7) {
                z12 = false;
            }
            z8 = z12;
            z9 = z6 ? z11 : false;
        } else {
            z8 = false;
            z9 = false;
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setText(this.btnLike, str2);
            CommonBindingAdapter.visibleOrInvisible(this.btnLike, z8);
            CommonBindingAdapter.visibleOrInvisible(this.ratingRate, z9);
            TextViewBindingAdapter.setText(this.tvDistance, str3);
            TextViewBindingAdapter.setText(this.tvDuration, durationStr);
            TextViewBindingAdapter.setText(this.tvName, str);
            TextViewBindingAdapter.setText(this.tvTime, str4);
        }
        if ((j7 & 2) != 0) {
            TextView textView = this.btnLike;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_1_color));
            TextView textView2 = this.btnLike;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.drawableLeft(textView2, AppCompatResources.getDrawable(textView2.getContext(), R.drawable.ic_dislike), null, null, null, null, null, null, Float.valueOf(this.btnLike.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.btnLike.getResources().getDimension(R.dimen.dp_20)), Float.valueOf(this.btnLike.getResources().getDimension(R.dimen.dp_3)));
            ImageView imageView = this.ivSnapshot;
            ViewBindingAdapter.setBackground(imageView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(imageView, R.color.image_default_bg)));
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.line_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            View view = this.mboundView8;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView3 = this.tvDistance;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.text_1_color));
            TextView textView4 = this.tvDuration;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_1_color));
            TextView textView5 = this.tvName;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_1_color));
            TextView textView6 = this.tvTime;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_2_color));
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

    @Override // com.carbit.map.sdk.databinding.ItemExploreTrackLandBinding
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

    private ItemExploreTrackLandBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[6], (ImageView) objArr[1], (RatingBar) objArr[7], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btnLike.setTag(null);
        this.ivSnapshot.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[8];
        this.mboundView8 = view2;
        view2.setTag(null);
        this.ratingRate.setTag(null);
        this.tvDistance.setTag(null);
        this.tvDuration.setTag(null);
        this.tvName.setTag(null);
        this.tvTime.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
