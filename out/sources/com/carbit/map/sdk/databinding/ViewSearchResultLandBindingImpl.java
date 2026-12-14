package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.RecyclerViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;
import com.mapbox.maps.MapView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewSearchResultLandBindingImpl extends ViewSearchResultLandBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final TextView mboundView7;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.map_view, 9);
    }

    public ViewSearchResultLandBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean zSafeUnbox;
        boolean zSafeUnbox2;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mDetailVisiable;
        String str = this.mDetailName;
        String str2 = this.mSearchTitle;
        String str3 = this.mDetailAddress;
        String str4 = this.mDetailDistance;
        Boolean bool2 = this.mDetailCollected;
        RecyclerView.Adapter adapter = this.mAdapter;
        long j8 = 129 & j7;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            zSafeUnbox2 = ViewDataBinding.safeUnbox(Boolean.valueOf(!zSafeUnbox));
        } else {
            zSafeUnbox = false;
            zSafeUnbox2 = false;
        }
        long j9 = 130 & j7;
        long j10 = j7 & 132;
        long j11 = j7 & 136;
        long j12 = j7 & 144;
        long j13 = j7 & 160;
        boolean zSafeUnbox3 = j13 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j14 = j7 & 192;
        if (j13 != 0) {
            CommonBindingAdapter.selected(this.btnCollect, zSafeUnbox3);
        }
        if ((j7 & 128) != 0) {
            ImageButton imageButton = this.btnCollect;
            BackgroundBindingAdapter.setViewBackground(imageButton, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(imageButton, R.color.transparent)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCollect, R.color.collect_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCollect.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageButton imageButton2 = this.btnCollect;
            ImageViewBindingAdapter.setViewDrawable(imageButton2, AppCompatResources.getDrawable(imageButton2.getContext(), R.drawable.ic_btn_collect_normal), null, null, null, null, null, AppCompatResources.getDrawable(this.btnCollect.getContext(), R.drawable.ic_btn_collect_selected), null, null);
            TextView textView = this.mboundView7;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.go));
            TextView textView2 = this.mboundView7;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.btn_text));
            TextView textView3 = this.mboundView7;
            BackgroundBindingAdapter.setViewBackground(textView3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView3, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView7.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.mboundView7, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.mboundView7.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            RecyclerView recyclerView = this.recycler;
            ViewBindingAdapter.setBackground(recyclerView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(recyclerView, R.color.common_bg)));
            ToolbarView toolbarView = this.toolbar;
            ViewBindingAdapter.setBackground(toolbarView, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(toolbarView, R.color.common_bg)));
            TextView textView4 = this.tvAddress;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_2_color));
            TextView textView5 = this.tvDistance;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_2_color));
            TextView textView6 = this.tvName;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_1_color));
            ConstraintLayout constraintLayout = this.vgDetail;
            ViewBindingAdapter.setBackground(constraintLayout, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)));
        }
        if (j14 != 0) {
            RecyclerViewBindingAdapter.setAdapter(this.recycler, adapter);
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.recycler, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.vgDetail, zSafeUnbox);
        }
        if (j10 != 0) {
            ToolbarViewAdapter.setTitle(this.toolbar, str2);
        }
        if (j11 != 0) {
            TextViewBindingAdapter.setText(this.tvAddress, str3);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.tvDistance, str4);
        }
        if (j9 != 0) {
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
            this.mDirtyFlags = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setAdapter(@Nullable RecyclerView.Adapter adapter) {
        this.mAdapter = adapter;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.adapter);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setDetailAddress(@Nullable String str) {
        this.mDetailAddress = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.detailAddress);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setDetailCollected(@Nullable Boolean bool) {
        this.mDetailCollected = bool;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.detailCollected);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setDetailDistance(@Nullable String str) {
        this.mDetailDistance = str;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.detailDistance);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setDetailName(@Nullable String str) {
        this.mDetailName = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.detailName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setDetailVisiable(@Nullable Boolean bool) {
        this.mDetailVisiable = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.detailVisiable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewSearchResultLandBinding
    public void setSearchTitle(@Nullable String str) {
        this.mSearchTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.searchTitle);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.detailVisiable == i7) {
            setDetailVisiable((Boolean) obj);
        } else if (BR.detailName == i7) {
            setDetailName((String) obj);
        } else if (BR.searchTitle == i7) {
            setSearchTitle((String) obj);
        } else if (BR.detailAddress == i7) {
            setDetailAddress((String) obj);
        } else if (BR.detailDistance == i7) {
            setDetailDistance((String) obj);
        } else if (BR.detailCollected == i7) {
            setDetailCollected((Boolean) obj);
        } else {
            if (BR.adapter != i7) {
                return false;
            }
            setAdapter((RecyclerView.Adapter) obj);
        }
        return true;
    }

    private ViewSearchResultLandBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[8], (MapView) objArr[9], (RecyclerView) objArr[2], (ToolbarView) objArr[1], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4], (ConstraintLayout) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btnCollect.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[7];
        this.mboundView7 = textView;
        textView.setTag(null);
        this.recycler.setTag(null);
        this.toolbar.setTag(null);
        this.tvAddress.setTag(null);
        this.tvDistance.setTag(null);
        this.tvName.setTag(null);
        this.vgDetail.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
