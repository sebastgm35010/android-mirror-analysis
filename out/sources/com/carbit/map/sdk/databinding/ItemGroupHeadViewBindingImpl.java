package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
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
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ItemGroupHeadViewBindingImpl extends ItemGroupHeadViewBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final TextView mboundView1;

    @NonNull
    private final TextView mboundView6;

    public ItemGroupHeadViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowTitle;
        Boolean bool2 = this.mJoined;
        long j8 = 5 & j7;
        boolean zSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j9 = 6 & j7;
        boolean zSafeUnbox2 = j9 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        if ((j7 & 4) != 0) {
            ImageButton imageButton = this.btnStop;
            ImageViewBindingAdapter.setImageDrawable(imageButton, AppCompatResources.getDrawable(imageButton.getContext(), R.drawable.ic_end));
            TextView textView = this.mboundView1;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.group_location_sharing));
            TextView textView2 = this.mboundView1;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_2_color));
            TextView textView3 = this.mboundView6;
            TextViewBindingAdapter.setText(textView3, textView3.getResources().getString(R.string.group_record));
            TextView textView4 = this.mboundView6;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_2_color));
            View view = this.vLine1;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.vLine2;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            View view3 = this.vLine3;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnStop, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.mboundView1, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vLine1, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vLine2, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vgGroup, zSafeUnbox2);
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView6, zSafeUnbox);
            CommonBindingAdapter.visibleOrGone(this.vLine3, zSafeUnbox);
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
            this.mDirtyFlags = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupHeadViewBinding
    public void setJoined(@Nullable Boolean bool) {
        this.mJoined = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.joined);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemGroupHeadViewBinding
    public void setShowTitle(@Nullable Boolean bool) {
        this.mShowTitle = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.showTitle);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showTitle == i7) {
            setShowTitle((Boolean) obj);
        } else {
            if (BR.joined != i7) {
                return false;
            }
            setJoined((Boolean) obj);
        }
        return true;
    }

    private ItemGroupHeadViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[2], (View) objArr[3], (View) objArr[5], (View) objArr[7], (FrameLayout) objArr[4]);
        this.mDirtyFlags = -1L;
        this.btnStop.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.mboundView1 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[6];
        this.mboundView6 = textView2;
        textView2.setTag(null);
        this.vLine1.setTag(null);
        this.vLine2.setTag(null);
        this.vLine3.setTag(null);
        this.vgGroup.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
