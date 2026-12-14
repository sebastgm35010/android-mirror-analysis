package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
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
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ClearEditTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewToolbarBindingImpl extends ViewToolbarBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds = null;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final View mboundView7;

    public ViewToolbarBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        float f7;
        boolean zSafeUnbox;
        boolean z6;
        boolean z7;
        boolean zSafeUnbox2;
        Drawable drawable;
        Drawable drawable2;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mSubTitle;
        String str2 = this.mBtnTextRightText;
        Boolean bool = this.mBtnImageRightEnabled;
        Boolean bool2 = this.mShowEditText;
        Drawable drawable3 = this.mBackImageDrawable;
        Drawable drawable4 = this.mBackImagePressedDrawable;
        Boolean bool3 = this.mShowUnderLine;
        Boolean bool4 = this.mShowBtnImageRight;
        Drawable drawable5 = this.mBtnImageRightDrawable;
        Boolean bool5 = this.mBtnTextRightEnabled;
        String str3 = this.mTitle;
        boolean z8 = false;
        boolean z9 = (j7 & 2049) != 0 ? !TextUtils.isEmpty(str) : false;
        boolean z10 = (j7 & 2050) != 0 ? !TextUtils.isEmpty(str2) : false;
        long j8 = j7 & 2052;
        if (j8 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j8 != 0) {
                j7 |= zSafeUnbox ? PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : 16384L;
            }
            f7 = zSafeUnbox ? 1.0f : 0.5f;
        } else {
            f7 = 0.0f;
            zSafeUnbox = false;
        }
        boolean zSafeUnbox3 = (j7 & 2056) != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j9 = j7 & 2096;
        if (j9 != 0) {
            z6 = drawable3 == null;
            z7 = drawable4 == null;
            if (j9 != 0) {
                j7 |= z6 ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            if ((j7 & 2096) != 0) {
                j7 |= z7 ? PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED : PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
            }
        } else {
            z6 = false;
            z7 = false;
        }
        boolean zSafeUnbox4 = (j7 & 2112) != 0 ? ViewDataBinding.safeUnbox(bool3) : false;
        long j10 = j7 & 2432;
        if (j10 != 0) {
            zSafeUnbox2 = ViewDataBinding.safeUnbox(bool4);
            if (j10 != 0) {
                j7 = zSafeUnbox2 ? j7 | PlaybackStateCompat.ACTION_PLAY_FROM_URI : j7 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
        } else {
            zSafeUnbox2 = false;
        }
        long j11 = j7 & 2304;
        long j12 = j7 & 2560;
        boolean zSafeUnbox5 = j12 != 0 ? ViewDataBinding.safeUnbox(bool5) : false;
        long j13 = j7 & 3072;
        boolean z11 = j13 != 0 ? !TextUtils.isEmpty(str3) : false;
        long j14 = j7 & 2096;
        if (j14 != 0) {
            if (z6) {
                drawable3 = AppCompatResources.getDrawable(this.btnBack.getContext(), R.drawable.ic_back_normal);
            }
            if (z7) {
                drawable4 = AppCompatResources.getDrawable(this.btnBack.getContext(), R.drawable.ic_back_pressed);
            }
            drawable = drawable3;
            drawable2 = drawable4;
        } else {
            drawable = null;
            drawable2 = null;
        }
        boolean z12 = ((j7 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0 || drawable5 == null) ? false : true;
        long j15 = j7 & 2432;
        if (j15 != 0 && zSafeUnbox2) {
            z8 = z12;
        }
        boolean z13 = z8;
        if (j14 != 0) {
            BackgroundBindingAdapter.setViewBackground(this.btnBack, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, drawable, null, null, null, null, drawable2, null);
        }
        if ((j7 & 2052) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.btnImageRight.setAlpha(f7);
            }
            this.btnImageRight.setEnabled(zSafeUnbox);
        }
        if (j15 != 0) {
            CommonBindingAdapter.visibleOrGone(this.btnImageRight, z13);
        }
        if (j11 != 0) {
            BackgroundBindingAdapter.setViewBackground(this.btnImageRight, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, drawable5, null, null, null, null, null, null);
        }
        if (j12 != 0) {
            this.btnTextRight.setEnabled(zSafeUnbox5);
        }
        if ((j7 & 2050) != 0) {
            TextViewBindingAdapter.setText(this.btnTextRight, str2);
            CommonBindingAdapter.visibleOrGone(this.btnTextRight, z10);
        }
        if ((PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH & j7) != 0) {
            TextView textView = this.btnTextRight;
            BackgroundBindingAdapter.setViewBackground(textView, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTextRight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTextRight, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTextRight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTextRight, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnTextRight.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView2 = this.btnTextRight;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView2, ViewDataBinding.getColorFromResource(textView2, R.color.btn_disable_text), null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnTextRight, R.color.btn_text)), null, null, null);
            View view = this.mboundView7;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            TextView textView3 = this.tvSubTitle;
            textView3.setTextColor(ViewDataBinding.getColorFromResource(textView3, R.color.text_2_color));
            TextView textView4 = this.tvTitle;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_1_color));
        }
        if ((j7 & 2056) != 0) {
            CommonBindingAdapter.visibleOrGone(this.edtInput, zSafeUnbox3);
        }
        if ((j7 & 2112) != 0) {
            CommonBindingAdapter.visibleOrGone(this.mboundView7, zSafeUnbox4);
        }
        if ((j7 & 2049) != 0) {
            TextViewBindingAdapter.setText(this.tvSubTitle, str);
            CommonBindingAdapter.visibleOrGone(this.tvSubTitle, z9);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.tvTitle, str3);
            CommonBindingAdapter.visibleOrGone(this.tvTitle, z11);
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
            this.mDirtyFlags = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i7, Object obj, int i8) {
        return false;
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBackImageDrawable(@Nullable Drawable drawable) {
        this.mBackImageDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.backImageDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBackImagePressedDrawable(@Nullable Drawable drawable) {
        this.mBackImagePressedDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.backImagePressedDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBtnImageRightDrawable(@Nullable Drawable drawable) {
        this.mBtnImageRightDrawable = drawable;
        synchronized (this) {
            this.mDirtyFlags |= 256;
        }
        notifyPropertyChanged(BR.btnImageRightDrawable);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBtnImageRightEnabled(@Nullable Boolean bool) {
        this.mBtnImageRightEnabled = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.btnImageRightEnabled);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBtnTextRightEnabled(@Nullable Boolean bool) {
        this.mBtnTextRightEnabled = bool;
        synchronized (this) {
            this.mDirtyFlags |= 512;
        }
        notifyPropertyChanged(BR.btnTextRightEnabled);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setBtnTextRightText(@Nullable String str) {
        this.mBtnTextRightText = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.btnTextRightText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setShowBtnImageRight(@Nullable Boolean bool) {
        this.mShowBtnImageRight = bool;
        synchronized (this) {
            this.mDirtyFlags |= 128;
        }
        notifyPropertyChanged(BR.showBtnImageRight);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setShowEditText(@Nullable Boolean bool) {
        this.mShowEditText = bool;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.showEditText);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setShowUnderLine(@Nullable Boolean bool) {
        this.mShowUnderLine = bool;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.showUnderLine);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setSubTitle(@Nullable String str) {
        this.mSubTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.subTitle);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewToolbarBinding
    public void setTitle(@Nullable String str) {
        this.mTitle = str;
        synchronized (this) {
            this.mDirtyFlags |= 1024;
        }
        notifyPropertyChanged(BR.title);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.subTitle == i7) {
            setSubTitle((String) obj);
        } else if (BR.btnTextRightText == i7) {
            setBtnTextRightText((String) obj);
        } else if (BR.btnImageRightEnabled == i7) {
            setBtnImageRightEnabled((Boolean) obj);
        } else if (BR.showEditText == i7) {
            setShowEditText((Boolean) obj);
        } else if (BR.backImageDrawable == i7) {
            setBackImageDrawable((Drawable) obj);
        } else if (BR.backImagePressedDrawable == i7) {
            setBackImagePressedDrawable((Drawable) obj);
        } else if (BR.showUnderLine == i7) {
            setShowUnderLine((Boolean) obj);
        } else if (BR.showBtnImageRight == i7) {
            setShowBtnImageRight((Boolean) obj);
        } else if (BR.btnImageRightDrawable == i7) {
            setBtnImageRightDrawable((Drawable) obj);
        } else if (BR.btnTextRightEnabled == i7) {
            setBtnTextRightEnabled((Boolean) obj);
        } else {
            if (BR.title != i7) {
                return false;
            }
            setTitle((String) obj);
        }
        return true;
    }

    private ViewToolbarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageButton) objArr[1], (ImageButton) objArr[4], (TextView) objArr[6], (ClearEditTextView) objArr[5], (TextView) objArr[3], (TextView) objArr[2]);
        this.mDirtyFlags = -1L;
        this.btnBack.setTag(null);
        this.btnImageRight.setTag(null);
        this.btnTextRight.setTag(null);
        this.edtInput.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[7];
        this.mboundView7 = view2;
        view2.setTag(null);
        this.tvSubTitle.setTag(null);
        this.tvTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
