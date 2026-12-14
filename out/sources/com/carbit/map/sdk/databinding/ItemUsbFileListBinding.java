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
public abstract class ItemUsbFileListBinding extends ViewDataBinding {

    @Bindable
    protected String mFileInfo;

    @Bindable
    protected String mFileName;

    @Bindable
    protected String mFileSize;

    @Bindable
    protected String mMapInfo;

    @NonNull
    public final TextView tvFileInfo;

    @NonNull
    public final TextView tvMapInfo;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final TextView tvStorage;

    protected ItemUsbFileListBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i7);
        this.tvFileInfo = textView;
        this.tvMapInfo = textView2;
        this.tvName = textView3;
        this.tvStorage = textView4;
    }

    public static ItemUsbFileListBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemUsbFileListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getFileInfo() {
        return this.mFileInfo;
    }

    @Nullable
    public String getFileName() {
        return this.mFileName;
    }

    @Nullable
    public String getFileSize() {
        return this.mFileSize;
    }

    @Nullable
    public String getMapInfo() {
        return this.mMapInfo;
    }

    public abstract void setFileInfo(@Nullable String str);

    public abstract void setFileName(@Nullable String str);

    public abstract void setFileSize(@Nullable String str);

    public abstract void setMapInfo(@Nullable String str);

    @Deprecated
    public static ItemUsbFileListBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemUsbFileListBinding) ViewDataBinding.bind(obj, view, R.layout.item_usb_file_list);
    }

    @NonNull
    @Deprecated
    public static ItemUsbFileListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemUsbFileListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_usb_file_list, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemUsbFileListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemUsbFileListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemUsbFileListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_usb_file_list, null, false, obj);
    }
}
