package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemIconPickerBinding extends ViewDataBinding {

    @Bindable
    protected String mText;

    @NonNull
    public final TextView tvIcon;

    protected ItemIconPickerBinding(Object obj, View view, int i7, TextView textView) {
        super(obj, view, i7);
        this.tvIcon = textView;
    }

    public static ItemIconPickerBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemIconPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getText() {
        return this.mText;
    }

    public abstract void setText(@Nullable String str);

    @Deprecated
    public static ItemIconPickerBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemIconPickerBinding) ViewDataBinding.bind(obj, view, R.layout.item_icon_picker);
    }

    @NonNull
    @Deprecated
    public static ItemIconPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemIconPickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_icon_picker, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemIconPickerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemIconPickerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemIconPickerBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_icon_picker, null, false, obj);
    }
}
