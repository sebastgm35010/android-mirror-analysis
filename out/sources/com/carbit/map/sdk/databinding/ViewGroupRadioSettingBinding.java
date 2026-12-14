package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ClearEditTextView;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupRadioSettingBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final ClearEditTextView edtColorCode;

    @NonNull
    public final ClearEditTextView edtRadioFrequency;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final View line1;

    @NonNull
    public final View line2;

    @Bindable
    protected String mColorCode;

    @Bindable
    protected String mRadioFrequency;

    @Bindable
    protected Boolean mSaveEnable;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvColorCodeLabel;

    @NonNull
    public final TextView tvRadioFrequencyLabel;

    protected ViewGroupRadioSettingBinding(Object obj, View view, int i7, TextView textView, ClearEditTextView clearEditTextView, ClearEditTextView clearEditTextView2, Guideline guideline, Guideline guideline2, Guideline guideline3, View view2, View view3, ToolbarView toolbarView, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.btnSave = textView;
        this.edtColorCode = clearEditTextView;
        this.edtRadioFrequency = clearEditTextView2;
        this.guidelineCenter = guideline;
        this.guidelineLeft = guideline2;
        this.guidelineRight = guideline3;
        this.line1 = view2;
        this.line2 = view3;
        this.toolbar = toolbarView;
        this.tvColorCodeLabel = textView2;
        this.tvRadioFrequencyLabel = textView3;
    }

    public static ViewGroupRadioSettingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupRadioSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getColorCode() {
        return this.mColorCode;
    }

    @Nullable
    public String getRadioFrequency() {
        return this.mRadioFrequency;
    }

    @Nullable
    public Boolean getSaveEnable() {
        return this.mSaveEnable;
    }

    public abstract void setColorCode(@Nullable String str);

    public abstract void setRadioFrequency(@Nullable String str);

    public abstract void setSaveEnable(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupRadioSettingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupRadioSettingBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_radio_setting);
    }

    @NonNull
    @Deprecated
    public static ViewGroupRadioSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupRadioSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_radio_setting, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupRadioSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupRadioSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupRadioSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_radio_setting, null, false, obj);
    }
}
