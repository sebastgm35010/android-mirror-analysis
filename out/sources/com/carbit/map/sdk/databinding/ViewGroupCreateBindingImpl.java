package com.carbit.map.sdk.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewGroupCreateBindingImpl extends ViewGroupCreateBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;

    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    @NonNull
    private final ConstraintLayout mboundView0;

    @NonNull
    private final Group mboundView13;

    @NonNull
    private final ImageView mboundView4;

    @NonNull
    private final TextView mboundView6;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.guideline_left, 15);
        sparseIntArray.put(R.id.guideline_right, 16);
    }

    public ViewGroupCreateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        boolean z6;
        boolean z7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        String str = this.mPasscode;
        String str2 = this.mGroupName;
        Boolean bool = this.mShowPass;
        long j8 = j7 & 15;
        boolean z8 = true;
        boolean z9 = false;
        if (j8 != 0) {
            z6 = !TextUtils.isEmpty(str2);
            if (j8 != 0) {
                j7 = z6 ? j7 | 32 : j7 | 16;
            }
        } else {
            z6 = false;
        }
        boolean zSafeUnbox = (j7 & 12) != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j9 = j7 & 32;
        if (j9 != 0) {
            zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            z7 = zSafeUnbox;
            if (j9 != 0) {
                j7 = z7 ? j7 | 128 : j7 | 64;
            }
        } else {
            z7 = false;
        }
        boolean z10 = (j7 & 128) != 0 ? !TextUtils.isEmpty(str) : false;
        if ((32 & j7) == 0) {
            z8 = false;
        } else if (z7) {
            z8 = z10;
        }
        long j10 = j7 & 15;
        if (j10 != 0 && z6) {
            z9 = z8;
        }
        if (j10 != 0) {
            this.btnCreate.setEnabled(z9);
        }
        if ((8 & j7) != 0) {
            TextView textView = this.btnCreate;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.group_create));
            TextView textView2 = this.btnCreate;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.btn_disable_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCreate.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCreate, R.color.btn_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCreate.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCreate, R.color.btn_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnCreate.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.btnCreate;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.btn_disable_text), null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnCreate, R.color.btn_text)), null, null, null);
            ImageView imageView = this.ivPasscodeRightArrow;
            ViewBindingAdapter.setBackground(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_enter));
            ImageView imageView2 = this.ivPasscodeSwitch;
            BackgroundBindingAdapter.setViewBackground(imageView2, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, AppCompatResources.getDrawable(imageView2.getContext(), R.drawable.ic_switch_off), null, null, null, null, null, AppCompatResources.getDrawable(this.ivPasscodeSwitch.getContext(), R.drawable.ic_switch_on));
            View view = this.line1;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.line2;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            View view3 = this.line3;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ImageView imageView3 = this.mboundView4;
            ViewBindingAdapter.setBackground(imageView3, AppCompatResources.getDrawable(imageView3.getContext(), R.drawable.ic_enter));
            TextView textView4 = this.mboundView6;
            TextViewBindingAdapter.setText(textView4, textView4.getResources().getString(R.string.group_passcode_required));
            TextView textView5 = this.mboundView6;
            textView5.setTextColor(ViewDataBinding.getColorFromResource(textView5, R.color.text_1_color));
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.group_create_title));
            TextView textView6 = this.tvGroupName;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_2_color));
            TextView textView7 = this.tvGroupNameLabel;
            TextViewBindingAdapter.setText(textView7, textView7.getResources().getString(R.string.group_name));
            TextView textView8 = this.tvGroupNameLabel;
            textView8.setTextColor(ViewDataBinding.getColorFromResource(textView8, R.color.text_1_color));
            TextView textView9 = this.tvPasscode;
            textView9.setTextColor(ViewDataBinding.getColorFromResource(textView9, R.color.text_2_color));
            TextView textView10 = this.tvPasscodeLabel;
            TextViewBindingAdapter.setText(textView10, textView10.getResources().getString(R.string.group_passcode));
            TextView textView11 = this.tvPasscodeLabel;
            textView11.setTextColor(ViewDataBinding.getColorFromResource(textView11, R.color.text_1_color));
        }
        if ((j7 & 12) != 0) {
            CommonBindingAdapter.selected(this.ivPasscodeSwitch, zSafeUnbox);
            CommonBindingAdapter.visibleOrGone(this.mboundView13, zSafeUnbox);
        }
        if ((10 & j7) != 0) {
            TextViewBindingAdapter.setText(this.tvGroupName, str2);
        }
        if ((j7 & 9) != 0) {
            TextViewBindingAdapter.setText(this.tvPasscode, str);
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

    @Override // com.carbit.map.sdk.databinding.ViewGroupCreateBinding
    public void setGroupName(@Nullable String str) {
        this.mGroupName = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.groupName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupCreateBinding
    public void setPasscode(@Nullable String str) {
        this.mPasscode = str;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.passcode);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupCreateBinding
    public void setShowPass(@Nullable Boolean bool) {
        this.mShowPass = bool;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.showPass);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.passcode == i7) {
            setPasscode((String) obj);
        } else if (BR.groupName == i7) {
            setGroupName((String) obj);
        } else {
            if (BR.showPass != i7) {
                return false;
            }
            setShowPass((Boolean) obj);
        }
        return true;
    }

    private ViewGroupCreateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[14], (Guideline) objArr[15], (Guideline) objArr[16], (ImageView) objArr[11], (ImageView) objArr[7], (View) objArr[5], (View) objArr[8], (View) objArr[12], (ToolbarView) objArr[1], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[10], (TextView) objArr[9]);
        this.mDirtyFlags = -1L;
        this.btnCreate.setTag(null);
        this.ivPasscodeRightArrow.setTag(null);
        this.ivPasscodeSwitch.setTag(null);
        this.line1.setTag(null);
        this.line2.setTag(null);
        this.line3.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[13];
        this.mboundView13 = group;
        group.setTag(null);
        ImageView imageView = (ImageView) objArr[4];
        this.mboundView4 = imageView;
        imageView.setTag(null);
        TextView textView = (TextView) objArr[6];
        this.mboundView6 = textView;
        textView.setTag(null);
        this.toolbar.setTag(null);
        this.tvGroupName.setTag(null);
        this.tvGroupNameLabel.setTag(null);
        this.tvPasscode.setTag(null);
        this.tvPasscodeLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
