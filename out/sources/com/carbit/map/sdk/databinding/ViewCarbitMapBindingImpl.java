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
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.SettingView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewCarbitMapBindingImpl extends ViewCarbitMapBinding {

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
        sparseIntArray.put(R.id.map_view, 9);
        sparseIntArray.put(R.id.vg_snapshot, 10);
    }

    public ViewCarbitMapBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        int iSafeUnbox;
        int iSafeUnbox2;
        int iSafeUnbox3;
        int iSafeUnbox4;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Float f7 = this.mRotation;
        Boolean bool = this.mShowStatusBar;
        Integer num = this.mSafeAreaMarginEnd;
        Boolean bool2 = this.mIsDebug;
        Integer num2 = this.mSafeAreaMarginBottom;
        Boolean bool3 = this.mShowCompass;
        String str = this.mDebugInfo;
        Integer num3 = this.mPaddingTop;
        Integer num4 = this.mSafeAreaMarginStart;
        Integer num5 = this.mSafeAreaMarginTop;
        long j8 = 1025 & j7;
        float fSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(f7) : 0.0f;
        long j9 = j7 & 1026;
        boolean zSafeUnbox = j9 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j10 = j7 & 1812;
        if (j10 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(num);
            iSafeUnbox2 = ViewDataBinding.safeUnbox(num2);
            iSafeUnbox3 = ViewDataBinding.safeUnbox(num4);
            iSafeUnbox4 = ViewDataBinding.safeUnbox(num5);
        } else {
            iSafeUnbox = 0;
            iSafeUnbox2 = 0;
            iSafeUnbox3 = 0;
            iSafeUnbox4 = 0;
        }
        long j11 = j7 & 1032;
        boolean zSafeUnbox2 = j11 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j12 = j7 & 1056;
        boolean zSafeUnbox3 = j12 != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j13 = j7 & 1088;
        long j14 = j7 & 1152;
        int iSafeUnbox5 = j14 != 0 ? ViewDataBinding.safeUnbox(num3) : 0;
        if (j8 != 0 && ViewDataBinding.getBuildSdkInt() >= 11) {
            this.btnCompass.setRotation(fSafeUnbox);
        }
        if (j12 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.btnCompass, zSafeUnbox3);
        }
        if ((j7 & 1024) != 0) {
            ImageButton imageButton = this.btnCompass;
            BackgroundBindingAdapter.setViewBackground(imageButton, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton, R.color.map_btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCompass, R.color.map_btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCompass.getResources().getDimension(R.dimen.dp_21), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton2 = this.btnCompass;
            ImageViewBindingAdapter.setViewDrawable(imageButton2, AppCompatResources.getDrawable(imageButton2.getContext(), R.drawable.ic_compass_normal), null, null, null, null, AppCompatResources.getDrawable(this.btnCompass.getContext(), R.drawable.ic_compass_pressed), null, null, null);
            View view = this.vStatusBar;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.common_bg)));
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.tvDebug, str);
        }
        if (j11 != 0) {
            CommonBindingAdapter.visibleOrGone(this.tvDebug, zSafeUnbox2);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.vStatusBar, zSafeUnbox);
        }
        if (j14 != 0) {
            float f8 = iSafeUnbox5;
            ViewBindingAdapter.setPaddingTop(this.vgFloating, f8);
            ViewBindingAdapter.setPaddingTop(this.vgGroup, f8);
            ViewBindingAdapter.setPaddingTop(this.vgNext, f8);
            ViewBindingAdapter.setPaddingTop(this.vgSetting, f8);
            ViewBindingAdapter.setPaddingTop(this.vgTrack, f8);
        }
        if (j10 != 0) {
            CommonBindingAdapter.setMargin(this.vgFloating, iSafeUnbox3, iSafeUnbox4, iSafeUnbox, iSafeUnbox2);
            CommonBindingAdapter.setMargin(this.vgGroup, iSafeUnbox3, iSafeUnbox4, iSafeUnbox, iSafeUnbox2);
            CommonBindingAdapter.setMargin(this.vgTrack, iSafeUnbox3, iSafeUnbox4, iSafeUnbox, iSafeUnbox2);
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

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setDebugInfo(@Nullable String str) {
        this.mDebugInfo = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.debugInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setIsDebug(@Nullable Boolean bool) {
        this.mIsDebug = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.isDebug);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setPaddingTop(@Nullable Integer num) {
        this.mPaddingTop = num;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.paddingTop);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setRotation(@Nullable Float f7) {
        this.mRotation = f7;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.rotation);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setSafeAreaMarginBottom(@Nullable Integer num) {
        this.mSafeAreaMarginBottom = num;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.safeAreaMarginBottom);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setSafeAreaMarginEnd(@Nullable Integer num) {
        this.mSafeAreaMarginEnd = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.safeAreaMarginEnd);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setSafeAreaMarginStart(@Nullable Integer num) {
        this.mSafeAreaMarginStart = num;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.safeAreaMarginStart);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setSafeAreaMarginTop(@Nullable Integer num) {
        this.mSafeAreaMarginTop = num;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.safeAreaMarginTop);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setShowCompass(@Nullable Boolean bool) {
        this.mShowCompass = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.showCompass);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewCarbitMapBinding
    public void setShowStatusBar(@Nullable Boolean bool) {
        this.mShowStatusBar = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showStatusBar);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.rotation == i7) {
            setRotation((Float) obj);
        } else if (BR.showStatusBar == i7) {
            setShowStatusBar((Boolean) obj);
        } else if (BR.safeAreaMarginEnd == i7) {
            setSafeAreaMarginEnd((Integer) obj);
        } else if (BR.isDebug == i7) {
            setIsDebug((Boolean) obj);
        } else if (BR.safeAreaMarginBottom == i7) {
            setSafeAreaMarginBottom((Integer) obj);
        } else if (BR.showCompass == i7) {
            setShowCompass((Boolean) obj);
        } else if (BR.debugInfo == i7) {
            setDebugInfo((String) obj);
        } else if (BR.paddingTop == i7) {
            setPaddingTop((Integer) obj);
        } else if (BR.safeAreaMarginStart == i7) {
            setSafeAreaMarginStart((Integer) obj);
        } else {
            if (BR.safeAreaMarginTop != i7) {
                return false;
            }
            setSafeAreaMarginTop((Integer) obj);
        }
        return true;
    }

    private ViewCarbitMapBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[1], (MapView) objArr[9], (TextView) objArr[2], (View) objArr[8], (FrameLayout) objArr[3], (FrameLayout) objArr[5], (FrameLayout) objArr[6], (SettingView) objArr[7], (FrameLayout) objArr[10], (FrameLayout) objArr[4]);
        this.mDirtyFlags = -1L;
        this.btnCompass.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tvDebug.setTag(null);
        this.vStatusBar.setTag(null);
        this.vgFloating.setTag(null);
        this.vgGroup.setTag(null);
        this.vgNext.setTag(null);
        this.vgSetting.setTag(null);
        this.vgTrack.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
