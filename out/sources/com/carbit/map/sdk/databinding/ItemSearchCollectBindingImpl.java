package com.carbit.map.sdk.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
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
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.ImageViewBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchResultItem;

/* JADX INFO: loaded from: classes3.dex */
public class ItemSearchCollectBindingImpl extends ItemSearchCollectBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView5;

    public ItemSearchCollectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        Drawable drawable;
        Drawable drawable2;
        int iSafeUnbox;
        boolean z6;
        Drawable drawable3;
        Context context;
        int i7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        SearchResultItem searchResultItem = this.mItem;
        Boolean bool = this.mEmpty;
        Integer num = this.mType;
        Drawable drawable4 = null;
        String descriptionText = ((j7 & 9) == 0 || searchResultItem == null) ? null : searchResultItem.getDescriptionText();
        long j8 = j7 & 10;
        if (j8 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 |= zSafeUnbox ? 160L : 80L;
            }
            Drawable drawable5 = AppCompatResources.getDrawable(this.btnImageRight.getContext(), zSafeUnbox ? R.drawable.ic_search_collect_add_normal : R.drawable.ic_search_collect_delete_normal);
            if (zSafeUnbox) {
                context = this.btnImageRight.getContext();
                i7 = R.drawable.ic_search_collect_add_pressed;
            } else {
                context = this.btnImageRight.getContext();
                i7 = R.drawable.ic_search_collect_delete_pressed;
            }
            drawable2 = AppCompatResources.getDrawable(context, i7);
            drawable = drawable5;
        } else {
            drawable = null;
            drawable2 = null;
        }
        long j9 = j7 & 12;
        if (j9 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(num);
            z6 = iSafeUnbox == 0;
            if (j9 != 0) {
                j7 = z6 ? j7 | 512 : j7 | 256;
            }
        } else {
            iSafeUnbox = 0;
            z6 = false;
        }
        long j10 = j7 & 256;
        if (j10 != 0) {
            boolean z7 = iSafeUnbox == 1;
            if (j10 != 0) {
                j7 |= z7 ? PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : 1024L;
            }
            drawable3 = AppCompatResources.getDrawable(this.ivIcon.getContext(), z7 ? R.drawable.theme_ivi_ic_location_home : R.drawable.theme_ivi_ic_location_company);
        } else {
            drawable3 = null;
        }
        long j11 = j7 & 12;
        if (j11 != 0) {
            if (z6) {
                drawable3 = AppCompatResources.getDrawable(this.ivIcon.getContext(), R.drawable.theme_ivi_ic_location);
            }
            drawable4 = drawable3;
        }
        if ((10 & j7) != 0) {
            ImageViewBindingAdapter.setViewDrawable(this.btnImageRight, drawable, null, null, null, null, drawable2, null, null, null);
        }
        if (j11 != 0) {
            ImageViewBindingAdapter.setViewDrawable(this.ivIcon, drawable4, null, null, null, null, null, null, null, null);
        }
        if ((8 & j7) != 0) {
            View view = this.mboundView5;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView = this.tvAddress;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_2_color));
            TextView textView2 = this.tvName;
            textView2.setTextColor(ViewDataBinding.getColorFromResource(textView2, R.color.text_1_color));
        }
        if ((j7 & 9) != 0) {
            TextViewBindingAdapter.setText(this.tvAddress, descriptionText);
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

    @Override // com.carbit.map.sdk.databinding.ItemSearchCollectBinding
    public void setEmpty(@Nullable Boolean bool) {
        this.mEmpty = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.empty);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchCollectBinding
    public void setItem(@Nullable SearchResultItem searchResultItem) {
        this.mItem = searchResultItem;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.item);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ItemSearchCollectBinding
    public void setType(@Nullable Integer num) {
        this.mType = num;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.type);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.item == i7) {
            setItem((SearchResultItem) obj);
        } else if (BR.empty == i7) {
            setEmpty((Boolean) obj);
        } else {
            if (BR.type != i7) {
                return false;
            }
            setType((Integer) obj);
        }
        return true;
    }

    private ItemSearchCollectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[1], (TextView) objArr[4], (TextView) objArr[3]);
        this.mDirtyFlags = -1L;
        this.btnImageRight.setTag(null);
        this.ivIcon.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[5];
        this.mboundView5 = view2;
        view2.setTag(null);
        this.tvAddress.setTag(null);
        this.tvName.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
