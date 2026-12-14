package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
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
import com.carbit.map.sdk.entity.SearchResultItem;

/* JADX INFO: loaded from: classes3.dex */
public class ItemSearchHistoryBindingImpl extends ItemSearchHistoryBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView4;

    public ItemSearchHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean z6;
        String name;
        boolean zIsHistoryWord;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SearchResultItem searchResultItem = this.mItem;
        long j8 = 3 & j7;
        String descriptionText = null;
        if (j8 != 0) {
            if (searchResultItem != null) {
                descriptionText = searchResultItem.getDescriptionText();
                name = searchResultItem.getName();
                zIsHistoryWord = searchResultItem.isHistoryWord();
            } else {
                zIsHistoryWord = false;
                name = null;
            }
            z6 = !zIsHistoryWord;
        } else {
            z6 = false;
            name = null;
        }
        if ((j7 & 2) != 0) {
            ImageView imageView = this.ivIcon;
            ImageViewBindingAdapter.setImageDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_history));
            View view = this.mboundView4;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView = this.tvAddress;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_2_color));
            TextView textView2 = this.tvName;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_1_color));
        }
        if (j8 != 0) {
            TextViewBindingAdapter.setText(this.tvAddress, descriptionText);
            CommonBindingAdapter.visibleOrGone(this.tvAddress, z6);
            TextViewBindingAdapter.setText(this.tvName, name);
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
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchHistoryBinding
    public void setItem(@Nullable SearchResultItem searchResultItem) {
        this.mItem = searchResultItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.item != i7) {
            return false;
        }
        setItem((SearchResultItem) obj);
        return true;
    }

    private ItemSearchHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.ivIcon.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[4];
        this.mboundView4 = view2;
        view2.setTag(null);
        this.tvAddress.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
