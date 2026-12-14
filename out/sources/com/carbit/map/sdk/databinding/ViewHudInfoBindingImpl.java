package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.AutoSizeTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewHudInfoBindingImpl extends ViewHudInfoBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final LinearLayout mboundView0;

    @NonNull
    private final ConstraintLayout mboundView1;

    @NonNull
    private final View mboundView4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.line_left, 7);
        sparseIntArray.put(R.id.iv_icon, 8);
    }

    public ViewHudInfoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mHudDistance;
        String str2 = this.mRoadName;
        String str3 = this.mTotalTime;
        String str4 = this.mTotalDistance;
        long j8 = 33 & j7;
        long j9 = 34 & j7;
        long j10 = 36 & j7;
        long j11 = 40 & j7;
        if ((j7 & 32) != 0) {
            ConstraintLayout constraintLayout = this.mboundView1;
            ViewBindingAdapter.setBackground(constraintLayout, AppCompatResources.getDrawable(constraintLayout.getContext(), R.drawable.shape_hud_bg));
            View view = this.mboundView4;
            ViewBindingAdapter.setBackground(view, AppCompatResources.getDrawable(view.getContext(), R.drawable.shape_hud_right_bg));
            TextView textView = this.tvHudDistance;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.c_t14));
            TextView textView2 = this.tvHudRoad;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.c_t14));
            AutoSizeTextView autoSizeTextView = this.tvTotalDistance;
            autoSizeTextView.setTextColor(ViewDataBinding.getColorFromResource(autoSizeTextView, R.color.c_t9));
            AutoSizeTextView autoSizeTextView2 = this.tvTotalTime;
            autoSizeTextView2.setTextColor(ViewDataBinding.getColorFromResource(autoSizeTextView2, R.color.c_t9));
        }
        if (j8 != 0) {
            TextViewBindingAdapter.setText(this.tvHudDistance, str);
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setText(this.tvHudRoad, str2);
        }
        if (j11 != 0) {
            TextViewBindingAdapter.setText(this.tvTotalDistance, str4);
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.tvTotalTime, str3);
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
            this.mDirtyFlags = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewHudInfoBinding
    public void setHudDistance(@Nullable String str) {
        this.mHudDistance = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.hudDistance);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewHudInfoBinding
    public void setHudDistanceSuffix(@Nullable String str) {
        this.mHudDistanceSuffix = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewHudInfoBinding
    public void setRoadName(@Nullable String str) {
        this.mRoadName = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.roadName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewHudInfoBinding
    public void setTotalDistance(@Nullable String str) {
        this.mTotalDistance = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.totalDistance);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewHudInfoBinding
    public void setTotalTime(@Nullable String str) {
        this.mTotalTime = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.totalTime);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.hudDistance == i7) {
            setHudDistance((String) obj);
        } else if (BR.roadName == i7) {
            setRoadName((String) obj);
        } else if (BR.totalTime == i7) {
            setTotalTime((String) obj);
        } else if (BR.totalDistance == i7) {
            setTotalDistance((String) obj);
        } else {
            if (BR.hudDistanceSuffix != i7) {
                return false;
            }
            setHudDistanceSuffix((String) obj);
        }
        return true;
    }

    private ViewHudInfoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (Guideline) objArr[7], (TextView) objArr[2], (TextView) objArr[3], (AutoSizeTextView) objArr[5], (AutoSizeTextView) objArr[6]);
        this.mDirtyFlags = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView0 = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.mboundView1 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[4];
        this.mboundView4 = view2;
        view2.setTag(null);
        this.tvHudDistance.setTag(null);
        this.tvHudRoad.setTag(null);
        this.tvTotalDistance.setTag(null);
        this.tvTotalTime.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
