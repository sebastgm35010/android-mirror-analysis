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
import com.carbit.map.sdk.entity.SearchSuggestItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSuggestSearchBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivIcon;

    @Bindable
    protected SearchSuggestItem mItem;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvName;

    protected ItemSuggestSearchBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.ivIcon = imageView;
        this.tvAddress = textView;
        this.tvName = textView2;
    }

    public static ItemSuggestSearchBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSuggestSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public SearchSuggestItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable SearchSuggestItem searchSuggestItem);

    @Deprecated
    public static ItemSuggestSearchBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSuggestSearchBinding) ViewDataBinding.bind(obj, view, R.layout.item_suggest_search);
    }

    @NonNull
    @Deprecated
    public static ItemSuggestSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSuggestSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_suggest_search, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSuggestSearchBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSuggestSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSuggestSearchBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_suggest_search, null, false, obj);
    }
}
