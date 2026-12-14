package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ItemUsbFileListBindingImpl extends ItemUsbFileListBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView5;

    public ItemUsbFileListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mFileName;
        String str2 = this.mMapInfo;
        String str3 = this.mFileInfo;
        String str4 = this.mFileSize;
        long j8 = 17 & j7;
        long j9 = 18 & j7;
        long j10 = 20 & j7;
        long j11 = 24 & j7;
        if ((j7 & 16) != 0) {
            View view = this.mboundView5;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView = this.tvFileInfo;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_2_color));
            TextView textView2 = this.tvMapInfo;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_2_color));
            TextView textView3 = this.tvName;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.text_1_color));
            TextView textView4 = this.tvStorage;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_2_color));
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.tvFileInfo, str3);
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setText(this.tvMapInfo, str2);
        }
        if (j8 != 0) {
            TextViewBindingAdapter.setText(this.tvName, str);
        }
        if (j11 != 0) {
            TextViewBindingAdapter.setText(this.tvStorage, str4);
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

    @Override // com.carbit.map.sdk.databinding.ItemUsbFileListBinding
    public void setFileInfo(@Nullable String str) {
        this.mFileInfo = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.fileInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemUsbFileListBinding
    public void setFileName(@Nullable String str) {
        this.mFileName = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.fileName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemUsbFileListBinding
    public void setFileSize(@Nullable String str) {
        this.mFileSize = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.fileSize);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemUsbFileListBinding
    public void setMapInfo(@Nullable String str) {
        this.mMapInfo = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.mapInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.fileName == i7) {
            setFileName((String) obj);
        } else if (BR.mapInfo == i7) {
            setMapInfo((String) obj);
        } else if (BR.fileInfo == i7) {
            setFileInfo((String) obj);
        } else {
            if (BR.fileSize != i7) {
                return false;
            }
            setFileSize((String) obj);
        }
        return true;
    }

    private ItemUsbFileListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[5];
        this.mboundView5 = view2;
        view2.setTag(null);
        this.tvFileInfo.setTag(null);
        this.tvMapInfo.setTag(null);
        this.tvName.setTag(null);
        this.tvStorage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
