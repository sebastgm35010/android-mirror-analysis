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
import com.carbit.map.sdk.entity.SearchResultItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchResultBinding extends ViewDataBinding {

    @Bindable
    protected SearchResultItem mItem;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvIndex;

    @NonNull
    public final TextView tvName;

    protected ItemSearchResultBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.tvAddress = textView;
        this.tvIndex = textView2;
        this.tvName = textView3;
    }

    public static ItemSearchResultBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public SearchResultItem getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable SearchResultItem searchResultItem);

    @Deprecated
    public static ItemSearchResultBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchResultBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_result);
    }

    @NonNull
    @Deprecated
    public static ItemSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_result, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_result, null, false, obj);
    }
}
