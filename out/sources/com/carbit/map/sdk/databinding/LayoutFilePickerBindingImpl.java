package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class LayoutFilePickerBindingImpl extends LayoutFilePickerBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    public LayoutFilePickerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        RecyclerView.Adapter adapter = this.mAdapter;
        if ((6 & j7) != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.dataList, adapter);
        }
        if ((j7 & 4) != 0) {
            ConstraintLayout constraintLayout = this.mboundView0;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setRightBtnText(toolbarView, toolbarView.getResources().getString(R.string.refresh));
            ToolbarView toolbarView2 = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView2, toolbarView2.getResources().getString(R.string.setting_local_map_update));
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

    @Override // com.carbit.map.sdk.databinding.LayoutFilePickerBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.LayoutFilePickerBinding
    public void setShowBack(@Nullable Boolean bool) {
        this.mShowBack = bool;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showBack == i7) {
            setShowBack((Boolean) obj);
        } else {
            if (BR.adapter != i7) {
                return false;
            }
            setAdapter((RecyclerView.Adapter) obj);
        }
        return true;
    }

    private LayoutFilePickerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RecyclerView) objArr[2], (ToolbarView) objArr[1]);
        this.mDirtyFlags = -1L;
        this.dataList.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.toolbar.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
