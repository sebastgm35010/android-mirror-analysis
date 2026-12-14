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
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewWayPointEditDetailBinding extends ViewDataBinding {

    @NonNull
    public final ImageView btnIcon;

    @NonNull
    public final TextView btnSave;

    @Bindable
    protected TextViewBindingAdapter.AfterTextChanged mAfterTextChanged;

    @Bindable
    protected Boolean mIsEdit;

    @Bindable
    protected String mLatitude;

    @Bindable
    protected String mLongitude;

    @Bindable
    protected String mName;

    @NonNull
    public final TextView tvLatitude;

    @NonNull
    public final TextView tvLatitudeLabel;

    @NonNull
    public final TextView tvLongitude;

    @NonNull
    public final TextView tvLongitudeLabel;

    @NonNull
    public final TextView tvName;

    @NonNull
    public final View vLine;

    protected ViewWayPointEditDetailBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, View view2) {
        super(obj, view, i7);
        this.btnIcon = imageView;
        this.btnSave = textView;
        this.tvLatitude = textView2;
        this.tvLatitudeLabel = textView3;
        this.tvLongitude = textView4;
        this.tvLongitudeLabel = textView5;
        this.tvName = textView6;
        this.vLine = view2;
    }

    public static ViewWayPointEditDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewWayPointEditDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TextViewBindingAdapter.AfterTextChanged getAfterTextChanged() {
        return this.mAfterTextChanged;
    }

    @Nullable
    public Boolean getIsEdit() {
        return this.mIsEdit;
    }

    @Nullable
    public String getLatitude() {
        return this.mLatitude;
    }

    @Nullable
    public String getLongitude() {
        return this.mLongitude;
    }

    @Nullable
    public String getName() {
        return this.mName;
    }

    public abstract void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged);

    public abstract void setIsEdit(@Nullable Boolean bool);

    public abstract void setLatitude(@Nullable String str);

    public abstract void setLongitude(@Nullable String str);

    public abstract void setName(@Nullable String str);

    @Deprecated
    public static ViewWayPointEditDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewWayPointEditDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_way_point_edit_detail);
    }

    @NonNull
    @Deprecated
    public static ViewWayPointEditDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewWayPointEditDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_way_point_edit_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewWayPointEditDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewWayPointEditDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewWayPointEditDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_way_point_edit_detail, null, false, obj);
    }
}
