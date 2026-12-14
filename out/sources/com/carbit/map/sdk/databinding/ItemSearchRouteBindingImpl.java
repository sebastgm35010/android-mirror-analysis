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
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.base.ui.binding_adapter.TextViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchRouteItem;

/* JADX INFO: loaded from: classes3.dex */
public class ItemSearchRouteBindingImpl extends ItemSearchRouteBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView4;

    public ItemSearchRouteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        String str;
        String strValueOf;
        int index;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SearchRouteItem searchRouteItem = this.mItem;
        Boolean bool = this.mSelect;
        Boolean bool2 = this.mTheLast;
        long j8 = 9 & j7;
        String distance = null;
        if (j8 != 0) {
            if (searchRouteItem != null) {
                String time = searchRouteItem.getTime();
                index = searchRouteItem.getIndex();
                distance = searchRouteItem.getDistance();
                str = time;
            } else {
                index = 0;
                str = null;
            }
            strValueOf = String.valueOf(index + 1);
        } else {
            str = null;
            strValueOf = null;
        }
        long j9 = 10 & j7;
        boolean zSafeUnbox = j9 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j10 = 12 & j7;
        boolean zSafeUnbox2 = j10 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        if ((j7 & 8) != 0) {
            View view = this.mboundView4;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView = this.tvAddress;
            TextViewBindingAdapter.textColor(textView, ViewDataBinding.getColorFromResource(textView, R.color.text_2_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvAddress, R.color.route_line_select)));
            TextView textView2 = this.tvIndex;
            TextViewBindingAdapter.textColor(textView2, ViewDataBinding.getColorFromResource(textView2, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvIndex, R.color.route_line_select)));
            TextView textView3 = this.tvName;
            TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.text_1_color), null, null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.tvName, R.color.route_line_select)));
        }
        if (j10 != 0) {
            CommonBindingAdapter.visibleOrInvisible(this.mboundView4, zSafeUnbox2);
        }
        if (j8 != 0) {
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvAddress, distance);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvIndex, strValueOf);
            androidx.databinding.adapters.TextViewBindingAdapter.setText(this.tvName, str);
        }
        if (j9 != 0) {
            CommonBindingAdapter.selected(this.tvAddress, zSafeUnbox);
            CommonBindingAdapter.selected(this.tvIndex, zSafeUnbox);
            CommonBindingAdapter.selected(this.tvName, zSafeUnbox);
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
            this.mDirtyFlags = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchRouteBinding
    public void setItem(@Nullable SearchRouteItem searchRouteItem) {
        this.mItem = searchRouteItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchRouteBinding
    public void setSelect(@Nullable Boolean bool) {
        this.mSelect = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.select);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchRouteBinding
    public void setTheLast(@Nullable Boolean bool) {
        this.mTheLast = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.the_last);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.item == i7) {
            setItem((SearchRouteItem) obj);
        } else if (BR.select == i7) {
            setSelect((Boolean) obj);
        } else {
            if (BR.the_last != i7) {
                return false;
            }
            setTheLast((Boolean) obj);
        }
        return true;
    }

    private ItemSearchRouteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[4];
        this.mboundView4 = view2;
        view2.setTag(null);
        this.tvAddress.setTag(null);
        this.tvIndex.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
