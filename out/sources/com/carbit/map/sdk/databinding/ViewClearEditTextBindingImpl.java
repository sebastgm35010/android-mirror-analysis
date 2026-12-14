package com.carbit.map.sdk.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public class ViewClearEditTextBindingImpl extends ViewClearEditTextBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    public ViewClearEditTextBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean zSafeUnbox;
        float dimension;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowClear;
        TextViewBindingAdapter.AfterTextChanged afterTextChanged = this.mAfterTextChanged;
        String str = this.mHint;
        String str2 = this.mText;
        long j8 = j7 & 17;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 |= zSafeUnbox ? 64L : 32L;
            }
            dimension = this.edtInput.getResources().getDimension(zSafeUnbox ? R.dimen.dp_36 : R.dimen.dp_14);
        } else {
            zSafeUnbox = false;
            dimension = 0.0f;
        }
        long j9 = 18 & j7;
        long j10 = 24 & j7;
        if ((20 & j7) != 0) {
            this.edtInput.setHint(str);
        }
        if ((17 & j7) != 0) {
            ViewBindingAdapter.setPaddingEnd(this.edtInput, dimension);
            CommonBindingAdapter.visibleOrGone(this.ivClear, zSafeUnbox);
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.edtInput, str2);
        }
        if ((j7 & 16) != 0) {
            EditText editText = this.edtInput;
            editText.setTextColor(ViewDataBinding.getColorFromResource(editText, R.color.text_1_color));
            EditText editText2 = this.edtInput;
            editText2.setHintTextColor(ViewDataBinding.getColorFromResource(editText2, R.color.text_3_color));
            EditText editText3 = this.edtInput;
            BackgroundBindingAdapter.setViewBackground(editText3, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(editText3, R.color.edt_bg)), 0, 0.0f, 0.0f, 0.0f, this.edtInput.getResources().getDimension(R.dimen.dp_10), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView = this.ivClear;
            ImageViewBindingAdapter.setImageDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.theme_ivi_common_ic_cancel));
        }
        if (j9 != 0) {
            TextViewBindingAdapter.setTextWatcher(this.edtInput, null, null, afterTextChanged, null);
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

    @Override // com.carbit.map.sdk.databinding.ViewClearEditTextBinding
    public void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged) {
        this.mAfterTextChanged = afterTextChanged;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.afterTextChanged);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewClearEditTextBinding
    public void setHint(@Nullable String str) {
        this.mHint = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.hint);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewClearEditTextBinding
    public void setShowClear(@Nullable Boolean bool) {
        this.mShowClear = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.showClear);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewClearEditTextBinding
    public void setText(@Nullable String str) {
        this.mText = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.text);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showClear == i7) {
            setShowClear((Boolean) obj);
        } else if (BR.afterTextChanged == i7) {
            setAfterTextChanged((TextViewBindingAdapter.AfterTextChanged) obj);
        } else if (BR.hint == i7) {
            setHint((String) obj);
        } else {
            if (BR.text != i7) {
                return false;
            }
            setText((String) obj);
        }
        return true;
    }

    private ViewClearEditTextBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (EditText) objArr[1], (ImageView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.edtInput.setTag(null);
        this.ivClear.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
