package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.SearchResultItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchHistoryBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivIcon;

    @Bindable
    protected SearchResultItem mItem;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvName;

    protected ItemSearchHistoryBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.ivIcon = imageView;
        this.tvAddress = textView;
        this.tvName = textView2;
    }

    public static ItemSearchHistoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public SearchResultItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable SearchResultItem searchResultItem);

    @Deprecated
    public static ItemSearchHistoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchHistoryBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_history);
    }

    @NonNull
    @Deprecated
    public static ItemSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_history, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_history, null, false, obj);
    }
}
