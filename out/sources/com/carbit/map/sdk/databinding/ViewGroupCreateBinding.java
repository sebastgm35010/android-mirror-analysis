package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupCreateBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnCreate;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final ImageView ivPasscodeRightArrow;

    @NonNull
    public final ImageView ivPasscodeSwitch;

    @NonNull
    public final View line1;

    @NonNull
    public final View line2;

    @NonNull
    public final View line3;

    @Bindable
    protected String mGroupName;

    @Bindable
    protected String mPasscode;

    @Bindable
    protected Boolean mShowPass;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvGroupName;

    @NonNull
    public final TextView tvGroupNameLabel;

    @NonNull
    public final TextView tvPasscode;

    @NonNull
    public final TextView tvPasscodeLabel;

    protected ViewGroupCreateBinding(Object obj, View view, int i7, TextView textView, Guideline guideline, Guideline guideline2, ImageView imageView, ImageView imageView2, View view2, View view3, View view4, ToolbarView toolbarView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i7);
        this.btnCreate = textView;
        this.guidelineLeft = guideline;
        this.guidelineRight = guideline2;
        this.ivPasscodeRightArrow = imageView;
        this.ivPasscodeSwitch = imageView2;
        this.line1 = view2;
        this.line2 = view3;
        this.line3 = view4;
        this.toolbar = toolbarView;
        this.tvGroupName = textView2;
        this.tvGroupNameLabel = textView3;
        this.tvPasscode = textView4;
        this.tvPasscodeLabel = textView5;
    }

    public static ViewGroupCreateBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupCreateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getGroupName() {
        return this.mGroupName;
    }

    @Nullable
    public String getPasscode() {
        return this.mPasscode;
    }

    @Nullable
    public Boolean getShowPass() {
        return this.mShowPass;
    }

    public abstract void setGroupName(@Nullable String str);

    public abstract void setPasscode(@Nullable String str);

    public abstract void setShowPass(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupCreateBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupCreateBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_create);
    }

    @NonNull
    @Deprecated
    public static ViewGroupCreateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupCreateBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_create, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupCreateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupCreateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupCreateBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_create, null, false, obj);
    }
}
