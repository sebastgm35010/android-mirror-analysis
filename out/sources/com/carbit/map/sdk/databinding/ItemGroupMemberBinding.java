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

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemGroupMemberBinding extends ViewDataBinding {

    @NonNull
    public final ImageView ivAvatar;

    @Bindable
    protected Boolean mMe;

    @Bindable
    protected String mNickName;

    @Bindable
    protected Boolean mNoGps;

    @Bindable
    protected Boolean mSelected;

    @NonNull
    public final TextView tvFollow;

    @NonNull
    public final TextView tvNickname;

    protected ItemGroupMemberBinding(Object obj, View view, int i7, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i7);
        this.ivAvatar = imageView;
        this.tvFollow = textView;
        this.tvNickname = textView2;
    }

    public static ItemGroupMemberBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemGroupMemberBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getMe() {
        return this.mMe;
    }

    @Nullable
    public String getNickName() {
        return this.mNickName;
    }

    @Nullable
    public Boolean getNoGps() {
        return this.mNoGps;
    }

    @Nullable
    public Boolean getSelected() {
        return this.mSelected;
    }

    public abstract void setMe(@Nullable Boolean bool);

    public abstract void setNickName(@Nullable String str);

    public abstract void setNoGps(@Nullable Boolean bool);

    public abstract void setSelected(@Nullable Boolean bool);

    @Deprecated
    public static ItemGroupMemberBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemGroupMemberBinding) ViewDataBinding.bind(obj, view, R.layout.item_group_member);
    }

    @NonNull
    @Deprecated
    public static ItemGroupMemberBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemGroupMemberBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_member, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemGroupMemberBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGroupMemberBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemGroupMemberBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_member, null, false, obj);
    }
}
