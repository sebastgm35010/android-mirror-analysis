package com.carbit.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.base.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class PopupToastBinding extends ViewDataBinding {

    @NonNull
    public final TextView tvMsg;

    protected PopupToastBinding(Object obj, View view, int i7, TextView textView) {
        super(obj, view, i7);
        this.tvMsg = textView;
    }

    public static PopupToastBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static PopupToastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static PopupToastBinding bind(@NonNull View view, @Nullable Object obj) {
        return (PopupToastBinding) ViewDataBinding.bind(obj, view, R.layout.popup_toast);
    }

    @NonNull
    @Deprecated
    public static PopupToastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (PopupToastBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.popup_toast, viewGroup, z6, obj);
    }

    @NonNull
    public static PopupToastBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static PopupToastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (PopupToastBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.popup_toast, null, false, obj);
    }
}
