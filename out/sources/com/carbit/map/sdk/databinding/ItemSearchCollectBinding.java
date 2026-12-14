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
public abstract class ItemSearchCollectBinding extends ViewDataBinding {

    @NonNull
    public final ImageView btnImageRight;

    @NonNull
    public final ImageView ivIcon;

    @Bindable
    protected Boolean mEmpty;

    @Bindable
    protected SearchResultItem mItem;

    @Bindable
    protected Integer mType;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvName;

    protected ItemSearchCollectBinding(Object obj, View view, int i7, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.btnImageRight = imageView;
        this.ivIcon = imageView2;
        this.tvAddress = textView;
        this.tvName = textView2;
    }

    public static ItemSearchCollectBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchCollectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getEmpty() {
        return this.mEmpty;
    }

    @Nullable
    public SearchResultItem getItem() {
        return this.mItem;
    }

    @Nullable
    public Integer getType() {
        return this.mType;
    }

    public abstract void setEmpty(@Nullable Boolean bool);

    public abstract void setItem(@Nullable SearchResultItem searchResultItem);

    public abstract void setType(@Nullable Integer num);

    @Deprecated
    public static ItemSearchCollectBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchCollectBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_collect);
    }

    @NonNull
    @Deprecated
    public static ItemSearchCollectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSearchCollectBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_collect, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSearchCollectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchCollectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchCollectBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_collect, null, false, obj);
    }
}
