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
public abstract class ItemSettingMapStyleBinding extends ViewDataBinding {

    @Bindable
    protected String mItem;

    @NonNull
    public final TextView tvName;

    protected ItemSettingMapStyleBinding(Object obj, View view, int i7, TextView textView) {
        super(obj, view, i7);
        this.tvName = textView;
    }

    public static ItemSettingMapStyleBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSettingMapStyleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable String str);

    @Deprecated
    public static ItemSettingMapStyleBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSettingMapStyleBinding) ViewDataBinding.bind(obj, view, R.layout.item_setting_map_style);
    }

    @NonNull
    @Deprecated
    public static ItemSettingMapStyleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSettingMapStyleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_setting_map_style, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSettingMapStyleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSettingMapStyleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSettingMapStyleBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_setting_map_style, null, false, obj);
    }
}
