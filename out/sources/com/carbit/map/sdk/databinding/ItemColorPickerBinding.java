package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemColorPickerBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivSelected;

    @Bindable
    protected Integer mColor;

    @NonNull
    public final View vColor;

    protected ItemColorPickerBinding(Object obj, View view, int i7, ImageView imageView, View view2) {
        super(obj, view, i7);
        this.ivSelected = imageView;
        this.vColor = view2;
    }

    public static ItemColorPickerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemColorPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Integer getColor() {
        return this.mColor;
    }

    public abstract void setColor(@Nullable Integer num);

    @Deprecated
    public static ItemColorPickerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemColorPickerBinding) ViewDataBinding.bind(obj, view, R.layout.item_color_picker);
    }

    @NonNull
    @Deprecated
    public static ItemColorPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemColorPickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_color_picker, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemColorPickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemColorPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemColorPickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_color_picker, null, false, obj);
    }
}
