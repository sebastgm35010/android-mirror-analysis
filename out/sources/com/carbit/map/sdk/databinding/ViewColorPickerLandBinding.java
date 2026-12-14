package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ToolbarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewColorPickerLandBinding extends ViewDataBinding {

    @Bindable
    protected RecyclerView.Adapter mColorAdapter;

    @Bindable
    protected RecyclerView.Adapter mIconAdapter;

    @Bindable
    protected Boolean mIsTrack;

    @NonNull
    public final RecyclerView recycler;

    @NonNull
    public final RecyclerView recyclerIcon;

    @NonNull
    public final ToolbarView toolbar;

    protected ViewColorPickerLandBinding(Object obj, View view, int i7, RecyclerView recyclerView, RecyclerView recyclerView2, ToolbarView toolbarView) {
        super(obj, view, i7);
        this.recycler = recyclerView;
        this.recyclerIcon = recyclerView2;
        this.toolbar = toolbarView;
    }

    public static ViewColorPickerLandBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewColorPickerLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getColorAdapter() {
        return this.mColorAdapter;
    }

    @Nullable
    public RecyclerView.Adapter getIconAdapter() {
        return this.mIconAdapter;
    }

    @Nullable
    public Boolean getIsTrack() {
        return this.mIsTrack;
    }

    public abstract void setColorAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setIconAdapter(@Nullable RecyclerView.Adapter adapter);

    public abstract void setIsTrack(@Nullable Boolean bool);

    @Deprecated
    public static ViewColorPickerLandBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewColorPickerLandBinding) ViewDataBinding.bind(obj, view, R.layout.view_color_picker_land);
    }

    @NonNull
    @Deprecated
    public static ViewColorPickerLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewColorPickerLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_color_picker_land, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewColorPickerLandBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewColorPickerLandBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewColorPickerLandBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_color_picker_land, null, false, obj);
    }
}
