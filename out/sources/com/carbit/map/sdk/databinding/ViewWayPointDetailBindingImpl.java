package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewWayPointDetailBindingImpl extends ViewWayPointDetailBinding {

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
        sparseIntArray.put(R.id.btn_icon, 6);
    }

    public ViewWayPointDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mName;
        String str2 = this.mLongitude;
        String str3 = this.mLatitude;
        long j8 = 17 & j7;
        long j9 = 18 & j7;
        long j10 = 20 & j7;
        if ((j7 & 16) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.offline_common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView = this.tvLatitude;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_1_color));
            TextView textView2 = this.tvLatitudeLabel;
            TextViewBindingAdapter.setText(textView2, textView2.getResources().getString(R.string.latitude));
            TextView textView3 = this.tvLatitudeLabel;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.text_1_color));
            TextView textView4 = this.tvLongitude;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_1_color));
            TextView textView5 = this.tvLongitudeLabel;
            TextViewBindingAdapter.setText(textView5, textView5.getResources().getString(R.string.longitude));
            TextView textView6 = this.tvLongitudeLabel;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_1_color));
            TextView textView7 = this.tvName;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_1_color));
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.tvLatitude, str3);
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setText(this.tvLongitude, str2);
        }
        if (j8 != 0) {
            TextViewBindingAdapter.setText(this.tvName, str);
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
            this.mDirtyFlags = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewWayPointDetailBinding
    public void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged) {
        this.mAfterTextChanged = afterTextChanged;
    }

    @Override // com.carbit.map.sdk.databinding.ViewWayPointDetailBinding
    public void setLatitude(@Nullable String str) {
        this.mLatitude = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.latitude);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewWayPointDetailBinding
    public void setLongitude(@Nullable String str) {
        this.mLongitude = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.longitude);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewWayPointDetailBinding
    public void setName(@Nullable String str) {
        this.mName = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.name);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.name == i7) {
            setName((String) obj);
        } else if (BR.longitude == i7) {
            setLongitude((String) obj);
        } else if (BR.latitude == i7) {
            setLatitude((String) obj);
        } else {
            if (BR.afterTextChanged != i7) {
                return false;
            }
            setAfterTextChanged((TextViewBindingAdapter.AfterTextChanged) obj);
        }
        return true;
    }

    private ViewWayPointDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[6], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvLatitude.setTag(null);
        this.tvLatitudeLabel.setTag(null);
        this.tvLongitude.setTag(null);
        this.tvLongitudeLabel.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
