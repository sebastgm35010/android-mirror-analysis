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
import com.carbit.map.sdk.entity.SearchRouteItem;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemSearchRouteBinding extends ViewDataBinding {

    @Bindable
    protected SearchRouteItem mItem;

    @Bindable
    protected Boolean mSelect;

    @Bindable
    protected Boolean mTheLast;

    @NonNull
    public final TextView tvAddress;

    @NonNull
    public final TextView tvIndex;

    @NonNull
    public final TextView tvName;

    protected ItemSearchRouteBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.tvAddress = textView;
        this.tvIndex = textView2;
        this.tvName = textView3;
    }

    public static ItemSearchRouteBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public SearchRouteItem getItem() {
        return this.mItem;
    }

    @Nullable
    public Boolean getSelect() {
        return this.mSelect;
    }

    @Nullable
    public Boolean getTheLast() {
        return this.mTheLast;
    }

    public abstract void setItem(@Nullable SearchRouteItem searchRouteItem);

    public abstract void setSelect(@Nullable Boolean bool);

    public abstract void setTheLast(@Nullable Boolean bool);

    @Deprecated
    public static ItemSearchRouteBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemSearchRouteBinding) ViewDataBinding.bind(obj, view, R.layout.item_search_route);
    }

    @NonNull
    @Deprecated
    public static ItemSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemSearchRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_route, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemSearchRouteBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemSearchRouteBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_search_route, null, false, obj);
    }
}
