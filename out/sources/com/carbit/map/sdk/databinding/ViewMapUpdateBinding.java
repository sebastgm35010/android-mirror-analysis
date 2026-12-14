package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewMapUpdateBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout clRoot;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final ImageView ivOnlineUpdatePause;

    @Bindable
    protected Integer mLocalContoursProgress;

    @Bindable
    protected String mLocalContoursProgressText;

    @Bindable
    protected Integer mLocalOsmProgress;

    @Bindable
    protected String mLocalOsmProgressText;

    @Bindable
    protected Integer mLocalTrailProgress;

    @Bindable
    protected String mLocalTrailProgressText;

    @Bindable
    protected Boolean mOnlineUpdateEnable;

    @Bindable
    protected Boolean mOnlineUpdatePause;

    @Bindable
    protected Integer mOnlineUpdateProgress;

    @Bindable
    protected String mOnlineUpdateProgressText;

    @Bindable
    protected Boolean mOnlineUpdateStart;

    @Bindable
    protected Boolean mShowContours;

    @Bindable
    protected Boolean mShowOsm;

    @Bindable
    protected Boolean mShowTrail;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvContoursStorage;

    @NonNull
    public final TextView tvContoursTitle;

    @NonNull
    public final TextView tvContoursVersion;

    @NonNull
    public final TextView tvCurrentVersion;

    @NonNull
    public final TextView tvNoMapTitle;

    @NonNull
    public final TextView tvOsmStorage;

    @NonNull
    public final TextView tvOsmTitle;

    @NonNull
    public final TextView tvOsmVersion;

    @NonNull
    public final TextView tvStorage;

    @NonNull
    public final TextView tvStorageTitle;

    @NonNull
    public final TextView tvTrailStorage;

    @NonNull
    public final TextView tvTrailTitle;

    @NonNull
    public final TextView tvTrailVersion;

    @NonNull
    public final TextView tvUpdateLocalContours;

    @NonNull
    public final TextView tvUpdateLocalOsm;

    @NonNull
    public final TextView tvUpdateLocalTitle;

    @NonNull
    public final TextView tvUpdateLocalTrail;

    @NonNull
    public final TextView tvUpdateOnline;

    @NonNull
    public final TextView tvUpdateOnlineTitle;

    @NonNull
    public final View vContoursLine;

    @NonNull
    public final View vCurrentVersionLine;

    @NonNull
    public final View vNoMapLine;

    @NonNull
    public final View vOsmLine;

    @NonNull
    public final View vStorageLine;

    @NonNull
    public final View vTrailLine;

    @NonNull
    public final View vUpdateLocalLine;

    @NonNull
    public final View vUpdateOnlineLine;

    @NonNull
    public final View vUpdateOnlineUpLine;

    @NonNull
    public final FrameLayout vgNext;

    protected ViewMapUpdateBinding(Object obj, View view, int i7, ConstraintLayout constraintLayout, Guideline guideline, Guideline guideline2, Guideline guideline3, ImageView imageView, ToolbarView toolbarView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10, FrameLayout frameLayout) {
        super(obj, view, i7);
        this.clRoot = constraintLayout;
        this.guidelineCenter = guideline;
        this.guidelineLeft = guideline2;
        this.guidelineRight = guideline3;
        this.ivOnlineUpdatePause = imageView;
        this.toolbar = toolbarView;
        this.tvContoursStorage = textView;
        this.tvContoursTitle = textView2;
        this.tvContoursVersion = textView3;
        this.tvCurrentVersion = textView4;
        this.tvNoMapTitle = textView5;
        this.tvOsmStorage = textView6;
        this.tvOsmTitle = textView7;
        this.tvOsmVersion = textView8;
        this.tvStorage = textView9;
        this.tvStorageTitle = textView10;
        this.tvTrailStorage = textView11;
        this.tvTrailTitle = textView12;
        this.tvTrailVersion = textView13;
        this.tvUpdateLocalContours = textView14;
        this.tvUpdateLocalOsm = textView15;
        this.tvUpdateLocalTitle = textView16;
        this.tvUpdateLocalTrail = textView17;
        this.tvUpdateOnline = textView18;
        this.tvUpdateOnlineTitle = textView19;
        this.vContoursLine = view2;
        this.vCurrentVersionLine = view3;
        this.vNoMapLine = view4;
        this.vOsmLine = view5;
        this.vStorageLine = view6;
        this.vTrailLine = view7;
        this.vUpdateLocalLine = view8;
        this.vUpdateOnlineLine = view9;
        this.vUpdateOnlineUpLine = view10;
        this.vgNext = frameLayout;
    }

    public static ViewMapUpdateBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewMapUpdateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Integer getLocalContoursProgress() {
        return this.mLocalContoursProgress;
    }

    @Nullable
    public String getLocalContoursProgressText() {
        return this.mLocalContoursProgressText;
    }

    @Nullable
    public Integer getLocalOsmProgress() {
        return this.mLocalOsmProgress;
    }

    @Nullable
    public String getLocalOsmProgressText() {
        return this.mLocalOsmProgressText;
    }

    @Nullable
    public Integer getLocalTrailProgress() {
        return this.mLocalTrailProgress;
    }

    @Nullable
    public String getLocalTrailProgressText() {
        return this.mLocalTrailProgressText;
    }

    @Nullable
    public Boolean getOnlineUpdateEnable() {
        return this.mOnlineUpdateEnable;
    }

    @Nullable
    public Boolean getOnlineUpdatePause() {
        return this.mOnlineUpdatePause;
    }

    @Nullable
    public Integer getOnlineUpdateProgress() {
        return this.mOnlineUpdateProgress;
    }

    @Nullable
    public String getOnlineUpdateProgressText() {
        return this.mOnlineUpdateProgressText;
    }

    @Nullable
    public Boolean getOnlineUpdateStart() {
        return this.mOnlineUpdateStart;
    }

    @Nullable
    public Boolean getShowContours() {
        return this.mShowContours;
    }

    @Nullable
    public Boolean getShowOsm() {
        return this.mShowOsm;
    }

    @Nullable
    public Boolean getShowTrail() {
        return this.mShowTrail;
    }

    public abstract void setLocalContoursProgress(@Nullable Integer num);

    public abstract void setLocalContoursProgressText(@Nullable String str);

    public abstract void setLocalOsmProgress(@Nullable Integer num);

    public abstract void setLocalOsmProgressText(@Nullable String str);

    public abstract void setLocalTrailProgress(@Nullable Integer num);

    public abstract void setLocalTrailProgressText(@Nullable String str);

    public abstract void setOnlineUpdateEnable(@Nullable Boolean bool);

    public abstract void setOnlineUpdatePause(@Nullable Boolean bool);

    public abstract void setOnlineUpdateProgress(@Nullable Integer num);

    public abstract void setOnlineUpdateProgressText(@Nullable String str);

    public abstract void setOnlineUpdateStart(@Nullable Boolean bool);

    public abstract void setShowContours(@Nullable Boolean bool);

    public abstract void setShowOsm(@Nullable Boolean bool);

    public abstract void setShowTrail(@Nullable Boolean bool);

    @Deprecated
    public static ViewMapUpdateBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewMapUpdateBinding) ViewDataBinding.bind(obj, view, R.layout.view_map_update);
    }

    @NonNull
    @Deprecated
    public static ViewMapUpdateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewMapUpdateBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_map_update, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewMapUpdateBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewMapUpdateBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewMapUpdateBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_map_update, null, false, obj);
    }
}
