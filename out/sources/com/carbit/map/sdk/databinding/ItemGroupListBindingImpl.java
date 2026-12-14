package com.carbit.map.sdk.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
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
import com.carbit.group.bean.Group;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ItemGroupListBindingImpl extends ItemGroupListBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView5;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.vg_group_info, 6);
    }

    public ItemGroupListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean zIsEmpty;
        String name;
        String str;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Group group = this.mItem;
        long j8 = j7 & 3;
        String str2 = null;
        if (j8 != 0) {
            name = group != null ? group.getName() : null;
            zIsEmpty = TextUtils.isEmpty(name);
            if (j8 != 0) {
                j7 = zIsEmpty ? j7 | 8 : j7 | 4;
            }
        } else {
            zIsEmpty = false;
            name = null;
        }
        if ((j7 & 8) != 0) {
            str = (group != null ? group.getRoomId() : 0L) + "";
        } else {
            str = null;
        }
        long j9 = 3 & j7;
        if (j9 != 0) {
            str2 = zIsEmpty ? str : name;
        }
        if ((j7 & 2) != 0) {
            ImageButton imageButton = this.btnSetting;
            ImageViewBindingAdapter.setImageDrawable(imageButton, AppCompatResources.getDrawable(imageButton.getContext(), R.drawable.ic_group_setting));
            ImageView imageView = this.ivRightArrow;
            ViewBindingAdapter.setBackground(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_enter));
            View view = this.mboundView5;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView = this.tvGroupName;
            textView.setTextColor(ViewDataBinding.getColorFromResource(textView, R.color.text_1_color));
            View view2 = this.vLine;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupName, str2);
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

    @Override // com.carbit.map.sdk.databinding.ItemGroupListBinding
    public void setItem(@Nullable Group group) {
        this.mItem = group;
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
        setItem((Group) obj);
        return true;
    }

    private ItemGroupListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[4], (ImageView) objArr[2], (TextView) objArr[1], (View) objArr[3], (ConstraintLayout) objArr[6]);
        this.mDirtyFlags = -1L;
        this.btnSetting.setTag(null);
        this.ivRightArrow.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[5];
        this.mboundView5 = view2;
        view2.setTag(null);
        this.tvGroupName.setTag(null);
        this.vLine.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
