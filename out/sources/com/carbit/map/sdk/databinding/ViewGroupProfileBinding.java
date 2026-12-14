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
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupProfileBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final Guideline guidelineLeft;

    @NonNull
    public final Guideline guidelineRight;

    @NonNull
    public final View line1;

    @NonNull
    public final View line2;

    @Bindable
    protected RecyclerView.Adapter mColorAdapter;

    @Bindable
    protected String mNickName;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final ToolbarView toolbar;

    @NonNull
    public final TextView tvGroupColorLabel;

    @NonNull
    public final TextView tvGroupNickname;

    @NonNull
    public final TextView tvGroupNicknameLabel;

    protected ViewGroupProfileBinding(Object obj, View view, int i7, TextView textView, Guideline guideline, Guideline guideline2, View view2, View view3, RecyclerView recyclerView, ToolbarView toolbarView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i7);
        this.btnSave = textView;
        this.guidelineLeft = guideline;
        this.guidelineRight = guideline2;
        this.line1 = view2;
        this.line2 = view3;
        this.recycler = recyclerView;
        this.toolbar = toolbarView;
        this.tvGroupColorLabel = textView2;
        this.tvGroupNickname = textView3;
        this.tvGroupNicknameLabel = textView4;
    }

    public static ViewGroupProfileBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getColorAdapter() {
        return this.mColorAdapter;
    }

    @Nullable
    public String getNickName() {
        return this.mNickName;
    }

    public abstract void setColorAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setNickName(@Nullable String str);

    @Deprecated
    public static ViewGroupProfileBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupProfileBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_profile);
    }

    @NonNull
    @Deprecated
    public static ViewGroupProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupProfileBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_profile, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupProfileBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupProfileBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupProfileBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_profile, null, false, obj);
    }
}
