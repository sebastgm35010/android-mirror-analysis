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
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSearchResultBindingImpl extends ViewSearchResultBinding {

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
        sparseIntArray.put(R.id.map_view, 3);
    }

    public ViewSearchResultBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mDetailVisiable;
        RecyclerView.Adapter adapter = this.mAdapter;
        String str = this.mSearchTitle;
        long j8 = 136 & j7;
        boolean zSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(Boolean.valueOf(!ViewDataBinding.safeUnbox(bool))) : false;
        long j9 = 144 & j7;
        long j10 = 192 & j7;
        if ((j7 & 128) != 0) {
            RecyclerView recyclerView = this.recycler;
            ViewBindingAdapter.setBackground(recyclerView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(recyclerView, R.color.common_bg)));
            ToolbarView toolbarView = this.toolbar;
            ViewBindingAdapter.setBackground(toolbarView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(toolbarView, R.color.common_bg)));
        }
        if (j9 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.recycler, zSafeUnbox);
        }
        if (j10 != 0) {
            ToolbarViewAdapter.setTitle(this.toolbar, str);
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setDetailAddress(@Nullable String str) {
        this.mDetailAddress = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setDetailCollected(@Nullable Boolean bool) {
        this.mDetailCollected = bool;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setDetailDistance(@Nullable String str) {
        this.mDetailDistance = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setDetailName(@Nullable String str) {
        this.mDetailName = str;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setDetailVisiable(@Nullable Boolean bool) {
        this.mDetailVisiable = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.detailVisiable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultBinding
    public void setSearchTitle(@Nullable String str) {
        this.mSearchTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.searchTitle);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.detailAddress == i7) {
            setDetailAddress((String) obj);
        } else if (BR.detailDistance == i7) {
            setDetailDistance((String) obj);
        } else if (BR.detailCollected == i7) {
            setDetailCollected((Boolean) obj);
        } else if (BR.detailVisiable == i7) {
            setDetailVisiable((Boolean) obj);
        } else if (BR.adapter == i7) {
            setAdapter((RecyclerView.Adapter) obj);
        } else if (BR.detailName == i7) {
            setDetailName((String) obj);
        } else {
            if (BR.searchTitle != i7) {
                return false;
            }
            setSearchTitle((String) obj);
        }
        return true;
    }

    private ViewSearchResultBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MapView) objArr[3], (RecyclerView) objArr[2], (ToolbarView) objArr[1]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
