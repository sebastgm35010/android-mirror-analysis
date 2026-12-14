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
public abstract class ViewTrailDetailBinding extends ViewDataBinding {

    @Bindable
    protected String mDistanceStr;

    @Bindable
    protected String mInfo;

    @Bindable
    protected String mName;

    @NonNull
    public final TextView tvDistance;

    @NonNull
    public final TextView tvInfo;

    @NonNull
    public final TextView tvName;

    protected ViewTrailDetailBinding(Object obj, View view, int i7, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.tvDistance = textView;
        this.tvInfo = textView2;
        this.tvName = textView3;
    }

    public static ViewTrailDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewTrailDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public String getDistanceStr() {
        return this.mDistanceStr;
    }

    @Nullable
    public String getInfo() {
        return this.mInfo;
    }

    @Nullable
    public String getName() {
        return this.mName;
    }

    public abstract void setDistanceStr(@Nullable String str);

    public abstract void setInfo(@Nullable String str);

    public abstract void setName(@Nullable String str);

    @Deprecated
    public static ViewTrailDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewTrailDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_trail_detail);
    }

    @NonNull
    @Deprecated
    public static ViewTrailDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewTrailDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_trail_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewTrailDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewTrailDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewTrailDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_trail_detail, null, false, obj);
    }
}
