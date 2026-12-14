package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupSettingBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnDel;

    @NonNull
    public final Group gGroupRadioInfo;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final ImageView ivDeleteDest;

    @NonNull
    public final ImageView ivDestRightArrow;

    @NonNull
    public final ImageView ivGroupRadioInfoArrow;

    @NonNull
    public final ImageView ivGroupRightArrow;

    @NonNull
    public final ImageView ivPasscodeRightArrow;

    @NonNull
    public final View line1;

    @NonNull
    public final View line2;

    @NonNull
    public final View line3;

    @NonNull
    public final View line4;

    @NonNull
    public final View line5;

    @NonNull
    public final View lineDelete;

    @Bindable
    protected String mGroupDestination;

    @Bindable
    protected String mGroupName;

    @Bindable
    protected String mGroupNum;

    @Bindable
    protected String mPasscode;

    @Bindable
    protected String mRadioInfo;

    @Bindable
    protected Boolean mShowDelete;

    @Bindable
    protected Boolean mShowRadioInfo;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvGroupDestination;

    @NonNull
    public final TextView tvGroupDestinationLabel;

    @NonNull
    public final TextView tvGroupName;

    @NonNull
    public final TextView tvGroupNameLabel;

    @NonNull
    public final TextView tvGroupNum;

    @NonNull
    public final TextView tvGroupNumLabel;

    @NonNull
    public final TextView tvGroupRadioInfo;

    @NonNull
    public final TextView tvGroupRadioInfoLabel;

    @NonNull
    public final TextView tvPasscode;

    @NonNull
    public final TextView tvPasscodeLabel;

    @NonNull
    public final View vGroupDest;

    @NonNull
    public final View vGroupName;

    @NonNull
    public final View vGroupPasscode;

    @NonNull
    public final View vGroupRadioInfo;

    protected ViewGroupSettingBinding(Object obj, View view, int i7, TextView textView, Group group, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view2, View view3, View view4, View view5, View view6, View view7, ToolbarView toolbarView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, View view8, View view9, View view10, View view11) {
        super(obj, view, i7);
        this.btnDel = textView;
        this.gGroupRadioInfo = group;
        this.guidelineCenter = guideline;
        this.guidelineLeft = guideline2;
        this.guidelineRight = guideline3;
        this.ivDeleteDest = imageView;
        this.ivDestRightArrow = imageView2;
        this.ivGroupRadioInfoArrow = imageView3;
        this.ivGroupRightArrow = imageView4;
        this.ivPasscodeRightArrow = imageView5;
        this.line1 = view2;
        this.line2 = view3;
        this.line3 = view4;
        this.line4 = view5;
        this.line5 = view6;
        this.lineDelete = view7;
        this.toolbar = toolbarView;
        this.tvGroupDestination = textView2;
        this.tvGroupDestinationLabel = textView3;
        this.tvGroupName = textView4;
        this.tvGroupNameLabel = textView5;
        this.tvGroupNum = textView6;
        this.tvGroupNumLabel = textView7;
        this.tvGroupRadioInfo = textView8;
        this.tvGroupRadioInfoLabel = textView9;
        this.tvPasscode = textView10;
        this.tvPasscodeLabel = textView11;
        this.vGroupDest = view8;
        this.vGroupName = view9;
        this.vGroupPasscode = view10;
        this.vGroupRadioInfo = view11;
    }

    public static ViewGroupSettingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getGroupDestination() {
        return this.mGroupDestination;
    }

    @Nullable
    public String getGroupName() {
        return this.mGroupName;
    }

    @Nullable
    public String getGroupNum() {
        return this.mGroupNum;
    }

    @Nullable
    public String getPasscode() {
        return this.mPasscode;
    }

    @Nullable
    public String getRadioInfo() {
        return this.mRadioInfo;
    }

    @Nullable
    public Boolean getShowDelete() {
        return this.mShowDelete;
    }

    @Nullable
    public Boolean getShowRadioInfo() {
        return this.mShowRadioInfo;
    }

    public abstract void setGroupDestination(@Nullable String str);

    public abstract void setGroupName(@Nullable String str);

    public abstract void setGroupNum(@Nullable String str);

    public abstract void setPasscode(@Nullable String str);

    public abstract void setRadioInfo(@Nullable String str);

    public abstract void setShowDelete(@Nullable Boolean bool);

    public abstract void setShowRadioInfo(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupSettingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupSettingBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_setting);
    }

    @NonNull
    @Deprecated
    public static ViewGroupSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_setting, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupSettingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupSettingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupSettingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_setting, null, false, obj);
    }
}
