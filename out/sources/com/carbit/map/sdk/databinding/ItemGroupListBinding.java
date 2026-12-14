package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.group.bean.Group;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemGroupListBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnSetting;

    @NonNull
    public final ImageView ivRightArrow;

    @Bindable
    protected Group mItem;

    @NonNull
    public final TextView tvGroupName;

    @NonNull
    public final View vLine;

    @NonNull
    public final ConstraintLayout vgGroupInfo;

    protected ItemGroupListBinding(Object obj, View view, int i7, ImageButton imageButton, ImageView imageView, TextView textView, View view2, ConstraintLayout constraintLayout) {
        super(obj, view, i7);
        this.btnSetting = imageButton;
        this.ivRightArrow = imageView;
        this.tvGroupName = textView;
        this.vLine = view2;
        this.vgGroupInfo = constraintLayout;
    }

    public static ItemGroupListBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Group getItem() {
        return this.mItem;
    }

    public abstract void setItem(@Nullable Group group);

    @Deprecated
    public static ItemGroupListBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemGroupListBinding) ViewDataBinding.bind(obj, view, R.layout.item_group_list);
    }

    @NonNull
    @Deprecated
    public static ItemGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemGroupListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_list, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemGroupListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGroupListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemGroupListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_list, null, false, obj);
    }
}
