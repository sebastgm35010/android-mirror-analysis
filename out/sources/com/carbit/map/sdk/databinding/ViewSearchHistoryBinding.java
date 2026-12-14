package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewSearchHistoryBinding extends ViewDataBinding {

    @Bindable
    protected RecyclerView.Adapter mAdapter;

    @NonNull
    public final RecyclerView recyclerView;

    protected ViewSearchHistoryBinding(Object obj, View view, int i7, RecyclerView recyclerView) {
        super(obj, view, i7);
        this.recyclerView = recyclerView;
    }

    public static ViewSearchHistoryBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public RecyclerView.Adapter getAdapter() {
        return this.mAdapter;
    }

    public abstract void setAdapter(@Nullable RecyclerView.Adapter adapter);

    @Deprecated
    public static ViewSearchHistoryBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewSearchHistoryBinding) ViewDataBinding.bind(obj, view, R.layout.view_search_history);
    }

    @NonNull
    @Deprecated
    public static ViewSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_history, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewSearchHistoryBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewSearchHistoryBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_search_history, null, false, obj);
    }
}
