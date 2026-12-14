package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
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
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewGroupDestinationFloatingBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnClose;

    @NonNull
    public final TextView btnOk;

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final ImageView ivDestination;

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @Bindable
    protected String mDestinationAddr;

    @Bindable
    protected String mDestinationName;

    @Bindable
    protected Boolean mIsSettingMode;

    @NonNull
    public final TextView tvDestinationAddr;

    @NonNull
    public final TextView tvDestinationName;

    @NonNull
    public final TextView tvSearch;

    @NonNull
    public final ConstraintLayout vgGroupDestination;

    protected ViewGroupDestinationFloatingBinding(Object obj, View view, int i7, ImageButton imageButton, TextView textView, Guideline guideline, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout) {
        super(obj, view, i7);
        this.btnClose = imageButton;
        this.btnOk = textView;
        this.guidelineCenter = guideline;
        this.ivDestination = imageView;
        this.tvDestinationAddr = textView2;
        this.tvDestinationName = textView3;
        this.tvSearch = textView4;
        this.vgGroupDestination = constraintLayout;
    }

    public static ViewGroupDestinationFloatingBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewGroupDestinationFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    @Nullable
    public String getDestinationAddr() {
        return this.mDestinationAddr;
    }

    @Nullable
    public String getDestinationName() {
        return this.mDestinationName;
    }

    @Nullable
    public Boolean getIsSettingMode() {
        return this.mIsSettingMode;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setDestinationAddr(@Nullable String str);

    public abstract void setDestinationName(@Nullable String str);

    public abstract void setIsSettingMode(@Nullable Boolean bool);

    @Deprecated
    public static ViewGroupDestinationFloatingBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewGroupDestinationFloatingBinding) ViewDataBinding.bind(obj, view, R.layout.view_group_destination_floating);
    }

    @NonNull
    @Deprecated
    public static ViewGroupDestinationFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewGroupDestinationFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_destination_floating, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewGroupDestinationFloatingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewGroupDestinationFloatingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewGroupDestinationFloatingBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_group_destination_floating, null, false, obj);
    }
}
