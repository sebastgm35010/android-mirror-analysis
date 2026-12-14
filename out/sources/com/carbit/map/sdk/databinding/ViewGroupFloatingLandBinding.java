package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.group.bean.GroupDestination;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupFloatingLandBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnGroupDestinationGo;

    @NonNull
    public final TextView btnStop;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final ImageView ivGroupRadioLogo;

    @NonNull
    public final ImageView ivRightArrow;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected String mColorCode;

    @Bindable
    protected GroupDestination mDestination;

    @Bindable
    protected String mGroupName;

    @Bindable
    protected String mGroupNum;

    @Bindable
    protected Boolean mInoperable;

    @Bindable
    protected Boolean mIsOffline;

    @Bindable
    protected String mRadioFrequency;

    @Bindable
    protected Boolean mShowGroupDestinationInfo;

    @Bindable
    protected Boolean mShowGroupInfo;

    @Bindable
    protected Boolean mShowRadioInfo;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvGroupDestination;

    @NonNull
    public final TextView tvGroupDestinationTitle;

    @NonNull
    public final TextView tvGroupName;

    @NonNull
    public final TextView tvGroupRadioCode;

    @NonNull
    public final TextView tvGroupRadioFrequency;

    @NonNull
    public final TextView tvGrouping;

    @NonNull
    public final View vLineDestination;

    @NonNull
    public final View vLineStop;

    @NonNull
    public final ConstraintLayout vgGroupDestinationInfo;

    @NonNull
    public final ConstraintLayout vgGroupInfo;

    @NonNull
    public final ConstraintLayout vgGroupRadioInfo;

    @NonNull
    public final ConstraintLayout vgGroupShortInfo;

    protected ViewGroupFloatingLandBinding(Object obj, View view, int i7, TextView textView, TextView textView2, Guideline guideline, ImageView imageView, ImageView imageView2, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, View view2, View view3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4) {
        super(obj, view, i7);
        this.btnGroupDestinationGo = textView;
        this.btnStop = textView2;
        this.guidelineCenter = guideline;
        this.ivGroupRadioLogo = imageView;
        this.ivRightArrow = imageView2;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
        this.tvGroupDestination = textView3;
        this.tvGroupDestinationTitle = textView4;
        this.tvGroupName = textView5;
        this.tvGroupRadioCode = textView6;
        this.tvGroupRadioFrequency = textView7;
        this.tvGrouping = textView8;
        this.vLineDestination = view2;
        this.vLineStop = view3;
        this.vgGroupDestinationInfo = constraintLayout;
        this.vgGroupInfo = constraintLayout2;
        this.vgGroupRadioInfo = constraintLayout3;
        this.vgGroupShortInfo = constraintLayout4;
    }

    public static ViewGroupFloatingLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public String getColorCode() {
        return this.mColorCode;
    }

    @Nullable
    public GroupDestination getDestination() {
        return this.mDestination;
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
    public Boolean getInoperable() {
        return this.mInoperable;
    }

    @Nullable
    public Boolean getIsOffline() {
        return this.mIsOffline;
    }

    @Nullable
    public String getRadioFrequency() {
        return this.mRadioFrequency;
    }

    @Nullable
    public Boolean getShowGroupDestinationInfo() {
        return this.mShowGroupDestinationInfo;
    }

    @Nullable
    public Boolean getShowGroupInfo() {
        return this.mShowGroupInfo;
    }

    @Nullable
    public Boolean getShowRadioInfo() {
        return this.mShowRadioInfo;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setColorCode(@Nullable String str);

    public abstract void setDestination(@Nullable GroupDestination groupDestination);

    public abstract void setGroupName(@Nullable String str);

    public abstract void setGroupNum(@Nullable String str);

    public abstract void setInoperable(@Nullable Boolean bool);

    public abstract void setIsOffline(@Nullable Boolean bool);

    public abstract void setRadioFrequency(@Nullable String str);

    public abstract void setShowGroupDestinationInfo(@Nullable Boolean bool);

    public abstract void setShowGroupInfo(@Nullable Boolean bool);

    public abstract void setShowRadioInfo(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupFloatingLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupFloatingLandBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_floating_land);
    }

    @NonNull
    @Deprecated
    public static ViewGroupFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupFloatingLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_floating_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupFloatingLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupFloatingLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_floating_land, null, false, obj);
    }
}
