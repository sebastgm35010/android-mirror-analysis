package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewCarbitFloatMapBindingImpl extends ViewCarbitFloatMapBinding {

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
        sparseIntArray.put(R.id.map_view, 1);
        sparseIntArray.put(R.id.tv_line, 2);
    }

    public ViewCarbitFloatMapBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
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
            this.mDirtyFlags = 1024L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setDebugInfo(@Nullable String str) {
        this.mDebugInfo = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setIsDebug(@Nullable Boolean bool) {
        this.mIsDebug = bool;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setPaddingTop(@Nullable Integer num) {
        this.mPaddingTop = num;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setSafeAreaMarginBottom(@Nullable Integer num) {
        this.mSafeAreaMarginBottom = num;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setSafeAreaMarginEnd(@Nullable Integer num) {
        this.mSafeAreaMarginEnd = num;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setSafeAreaMarginStart(@Nullable Integer num) {
        this.mSafeAreaMarginStart = num;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setSafeAreaMarginTop(@Nullable Integer num) {
        this.mSafeAreaMarginTop = num;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setShowCompass(@Nullable Boolean bool) {
        this.mShowCompass = bool;
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitFloatMapBinding
    public void setShowStatusBar(@Nullable Boolean bool) {
        this.mShowStatusBar = bool;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.rotation == i7) {
            setRotation((Float) obj);
        } else if (BR.showStatusBar == i7) {
            setShowStatusBar((Boolean) obj);
        } else if (BR.debugInfo == i7) {
            setDebugInfo((String) obj);
        } else if (BR.paddingTop == i7) {
            setPaddingTop((Integer) obj);
        } else if (BR.safeAreaMarginEnd == i7) {
            setSafeAreaMarginEnd((Integer) obj);
        } else if (BR.isDebug == i7) {
            setIsDebug((Boolean) obj);
        } else if (BR.safeAreaMarginStart == i7) {
            setSafeAreaMarginStart((Integer) obj);
        } else if (BR.safeAreaMarginTop == i7) {
            setSafeAreaMarginTop((Integer) obj);
        } else if (BR.safeAreaMarginBottom == i7) {
            setSafeAreaMarginBottom((Integer) obj);
        } else {
            if (BR.showCompass != i7) {
                return false;
            }
            setShowCompass((Boolean) obj);
        }
        return true;
    }

    private ViewCarbitFloatMapBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MapView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
