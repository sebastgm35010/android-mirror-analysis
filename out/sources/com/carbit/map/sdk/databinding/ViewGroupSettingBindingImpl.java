package com.carbit.map.sdk.databinding;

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
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import com.carbit.base.ui.binding_adapter.BackgroundBindingAdapter;
import com.carbit.base.ui.binding_adapter.CommonBindingAdapter;
import com.carbit.map.sdk.BR;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.binding_adapter.ToolbarViewAdapter;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public class ViewGroupSettingBindingImpl extends ViewGroupSettingBinding {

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
        sparseIntArray.put(R.id.guideline_left, 25);
        sparseIntArray.put(R.id.guideline_right, 26);
        sparseIntArray.put(R.id.guideline_center, 27);
        sparseIntArray.put(R.id.v_group_name, 28);
        sparseIntArray.put(R.id.v_group_passcode, 29);
        sparseIntArray.put(R.id.v_group_dest, 30);
        sparseIntArray.put(R.id.v_group_radio_info, 31);
    }

    public ViewGroupSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 32, sIncludes, sViewsWithIds));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j7;
        synchronized (this) {
            j7 = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        Boolean bool = this.mShowRadioInfo;
        Boolean bool2 = this.mShowDelete;
        String str = this.mGroupNum;
        String str2 = this.mPasscode;
        String str3 = this.mGroupDestination;
        String str4 = this.mGroupName;
        String str5 = this.mRadioInfo;
        long j8 = 129 & j7;
        boolean zSafeUnbox = j8 != 0 ? ViewDataBinding.safeUnbox(bool) : false;
        long j9 = 130 & j7;
        boolean zSafeUnbox2 = j9 != 0 ? ViewDataBinding.safeUnbox(bool2) : false;
        long j10 = 132 & j7;
        long j11 = 136 & j7;
        long j12 = j7 & 144;
        long j13 = j7 & 160;
        long j14 = j7 & 192;
        if ((j7 & 128) != 0) {
            TextView textView = this.btnDel;
            TextViewBindingAdapter.setText(textView, textView.getResources().getString(R.string.group_del));
            TextView textView2 = this.btnDel;
            BackgroundBindingAdapter.setViewBackground(textView2, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(textView2, R.color.btn_red_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnDel.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnDel, R.color.btn_red_pressed_bg)), 0, 0.0f, 0.0f, 0.0f, this.btnDel.getResources().getDimension(R.dimen.dp_8), 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            TextView textView3 = this.btnDel;
            com.carbit.base.ui.binding_adapter.TextViewBindingAdapter.textColor(textView3, ViewDataBinding.getColorFromResource(textView3, R.color.btn_text), null, null, null, null, Integer.valueOf(ViewDataBinding.getColorFromResource(this.btnDel, R.color.btn_disable_text)), null);
            ImageView imageView = this.ivDeleteDest;
            ImageViewBindingAdapter.setImageDrawable(imageView, AppCompatResources.getDrawable(imageView.getContext(), R.drawable.ic_group_dest_delete));
            ImageView imageView2 = this.ivDestRightArrow;
            ViewBindingAdapter.setBackground(imageView2, AppCompatResources.getDrawable(imageView2.getContext(), R.drawable.ic_enter));
            ImageView imageView3 = this.ivGroupRadioInfoArrow;
            ViewBindingAdapter.setBackground(imageView3, AppCompatResources.getDrawable(imageView3.getContext(), R.drawable.ic_enter));
            ImageView imageView4 = this.ivGroupRightArrow;
            ViewBindingAdapter.setBackground(imageView4, AppCompatResources.getDrawable(imageView4.getContext(), R.drawable.ic_enter));
            ImageView imageView5 = this.ivPasscodeRightArrow;
            ViewBindingAdapter.setBackground(imageView5, AppCompatResources.getDrawable(imageView5.getContext(), R.drawable.ic_enter));
            View view = this.line1;
            ViewBindingAdapter.setBackground(view, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view, R.color.line_bg)));
            View view2 = this.line2;
            ViewBindingAdapter.setBackground(view2, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view2, R.color.line_bg)));
            View view3 = this.line3;
            ViewBindingAdapter.setBackground(view3, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view3, R.color.line_bg)));
            View view4 = this.line4;
            ViewBindingAdapter.setBackground(view4, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view4, R.color.line_bg)));
            View view5 = this.line5;
            ViewBindingAdapter.setBackground(view5, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view5, R.color.line_bg)));
            View view6 = this.lineDelete;
            ViewBindingAdapter.setBackground(view6, Converters.convertColorToDrawable(ViewDataBinding.getColorFromResource(view6, R.color.line_bg)));
            ConstraintLayout constraintLayout = this.mboundView0;
            BackgroundBindingAdapter.setViewBackground(constraintLayout, 0, Integer.valueOf(ViewDataBinding.getColorFromResource(constraintLayout, R.color.common_bg)), 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, 0, 0, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null, null, null, null, null);
            ToolbarView toolbarView = this.toolbar;
            ToolbarViewAdapter.setTitle(toolbarView, toolbarView.getResources().getString(R.string.group_setting_title));
            TextView textView4 = this.tvGroupDestination;
            textView4.setTextColor(ViewDataBinding.getColorFromResource(textView4, R.color.text_2_color));
            TextView textView5 = this.tvGroupDestinationLabel;
            TextViewBindingAdapter.setText(textView5, textView5.getResources().getString(R.string.group_destination));
            TextView textView6 = this.tvGroupDestinationLabel;
            textView6.setTextColor(ViewDataBinding.getColorFromResource(textView6, R.color.text_1_color));
            TextView textView7 = this.tvGroupName;
            textView7.setTextColor(ViewDataBinding.getColorFromResource(textView7, R.color.text_2_color));
            TextView textView8 = this.tvGroupNameLabel;
            TextViewBindingAdapter.setText(textView8, textView8.getResources().getString(R.string.group_name));
            TextView textView9 = this.tvGroupNameLabel;
            textView9.setTextColor(ViewDataBinding.getColorFromResource(textView9, R.color.text_1_color));
            TextView textView10 = this.tvGroupNum;
            textView10.setTextColor(ViewDataBinding.getColorFromResource(textView10, R.color.text_2_color));
            TextView textView11 = this.tvGroupNumLabel;
            TextViewBindingAdapter.setText(textView11, textView11.getResources().getString(R.string.group_number));
            TextView textView12 = this.tvGroupNumLabel;
            textView12.setTextColor(ViewDataBinding.getColorFromResource(textView12, R.color.text_1_color));
            TextView textView13 = this.tvGroupRadioInfo;
            textView13.setTextColor(ViewDataBinding.getColorFromResource(textView13, R.color.text_2_color));
            TextView textView14 = this.tvGroupRadioInfoLabel;
            TextViewBindingAdapter.setText(textView14, textView14.getResources().getString(R.string.radio_setting));
            TextView textView15 = this.tvGroupRadioInfoLabel;
            textView15.setTextColor(ViewDataBinding.getColorFromResource(textView15, R.color.text_1_color));
            TextView textView16 = this.tvPasscode;
            textView16.setTextColor(ViewDataBinding.getColorFromResource(textView16, R.color.text_2_color));
            TextView textView17 = this.tvPasscodeLabel;
            TextViewBindingAdapter.setText(textView17, textView17.getResources().getString(R.string.group_passcode));
            TextView textView18 = this.tvPasscodeLabel;
            textView18.setTextColor(ViewDataBinding.getColorFromResource(textView18, R.color.text_1_color));
        }
        if (j8 != 0) {
            CommonBindingAdapter.visibleOrGone(this.gGroupRadioInfo, zSafeUnbox);
        }
        if (j9 != 0) {
            CommonBindingAdapter.visibleOrGone(this.ivDeleteDest, zSafeUnbox2);
            CommonBindingAdapter.visibleOrGone(this.lineDelete, zSafeUnbox2);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupDestination, str3);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupName, str4);
        }
        if (j10 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupNum, str);
        }
        if (j14 != 0) {
            TextViewBindingAdapter.setText(this.tvGroupRadioInfo, str5);
        }
        if (j11 != 0) {
            TextViewBindingAdapter.setText(this.tvPasscode, str2);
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

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setGroupDestination(@Nullable String str) {
        this.mGroupDestination = str;
        synchronized (this) {
            this.mDirtyFlags |= 16;
        }
        notifyPropertyChanged(BR.groupDestination);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setGroupName(@Nullable String str) {
        this.mGroupName = str;
        synchronized (this) {
            this.mDirtyFlags |= 32;
        }
        notifyPropertyChanged(BR.groupName);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setGroupNum(@Nullable String str) {
        this.mGroupNum = str;
        synchronized (this) {
            this.mDirtyFlags |= 4;
        }
        notifyPropertyChanged(BR.groupNum);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setPasscode(@Nullable String str) {
        this.mPasscode = str;
        synchronized (this) {
            this.mDirtyFlags |= 8;
        }
        notifyPropertyChanged(BR.passcode);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setRadioInfo(@Nullable String str) {
        this.mRadioInfo = str;
        synchronized (this) {
            this.mDirtyFlags |= 64;
        }
        notifyPropertyChanged(BR.radioInfo);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setShowDelete(@Nullable Boolean bool) {
        this.mShowDelete = bool;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.showDelete);
        super.requestRebind();
    }

    @Override // com.carbit.map.sdk.databinding.ViewGroupSettingBinding
    public void setShowRadioInfo(@Nullable Boolean bool) {
        this.mShowRadioInfo = bool;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.showRadioInfo);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i7, @Nullable Object obj) {
        if (BR.showRadioInfo == i7) {
            setShowRadioInfo((Boolean) obj);
        } else if (BR.showDelete == i7) {
            setShowDelete((Boolean) obj);
        } else if (BR.groupNum == i7) {
            setGroupNum((String) obj);
        } else if (BR.passcode == i7) {
            setPasscode((String) obj);
        } else if (BR.groupDestination == i7) {
            setGroupDestination((String) obj);
        } else if (BR.groupName == i7) {
            setGroupName((String) obj);
        } else {
            if (BR.radioInfo != i7) {
                return false;
            }
            setRadioInfo((String) obj);
        }
        return true;
    }

    private ViewGroupSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[24], (Group) objArr[23], (Guideline) objArr[27], (Guideline) objArr[25], (Guideline) objArr[26], (ImageView) objArr[17], (ImageView) objArr[15], (ImageView) objArr[21], (ImageView) objArr[7], (ImageView) objArr[11], (View) objArr[4], (View) objArr[8], (View) objArr[12], (View) objArr[18], (View) objArr[22], (View) objArr[16], (ToolbarView) objArr[1], (TextView) objArr[14], (TextView) objArr[13], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[20], (TextView) objArr[19], (TextView) objArr[10], (TextView) objArr[9], (View) objArr[30], (View) objArr[28], (View) objArr[29], (View) objArr[31]);
        this.mDirtyFlags = -1L;
        this.btnDel.setTag(null);
        this.gGroupRadioInfo.setTag(null);
        this.ivDeleteDest.setTag(null);
        this.ivDestRightArrow.setTag(null);
        this.ivGroupRadioInfoArrow.setTag(null);
        this.ivGroupRightArrow.setTag(null);
        this.ivPasscodeRightArrow.setTag(null);
        this.line1.setTag(null);
        this.line2.setTag(null);
        this.line3.setTag(null);
        this.line4.setTag(null);
        this.line5.setTag(null);
        this.lineDelete.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.toolbar.setTag(null);
        this.tvGroupDestination.setTag(null);
        this.tvGroupDestinationLabel.setTag(null);
        this.tvGroupName.setTag(null);
        this.tvGroupNameLabel.setTag(null);
        this.tvGroupNum.setTag(null);
        this.tvGroupNumLabel.setTag(null);
        this.tvGroupRadioInfo.setTag(null);
        this.tvGroupRadioInfoLabel.setTag(null);
        this.tvPasscode.setTag(null);
        this.tvPasscodeLabel.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
