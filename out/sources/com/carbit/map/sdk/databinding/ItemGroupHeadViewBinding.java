package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemGroupHeadViewBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnStop;

    @Bindable
    protected Boolean mJoined;

    @Bindable
    protected Boolean mShowTitle;

    @NonNull
    public final View vLine1;

    @NonNull
    public final View vLine2;

    @NonNull
    public final View vLine3;

    @NonNull
    public final FrameLayout vgGroup;

    protected ItemGroupHeadViewBinding(Object obj, View view, int i7, ImageButton imageButton, View view2, View view3, View view4, FrameLayout frameLayout) {
        super(obj, view, i7);
        this.btnStop = imageButton;
        this.vLine1 = view2;
        this.vLine2 = view3;
        this.vLine3 = view4;
        this.vgGroup = frameLayout;
    }

    public static ItemGroupHeadViewBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemGroupHeadViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getJoined() {
        return this.mJoined;
    }

    @Nullable
    public Boolean getShowTitle() {
        return this.mShowTitle;
    }

    public abstract void setJoined(@Nullable Boolean bool);

    public abstract void setShowTitle(@Nullable Boolean bool);

    @Deprecated
    public static ItemGroupHeadViewBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemGroupHeadViewBinding) ViewDataBinding.bind(obj, view, R.layout.item_group_head_view);
    }

    @NonNull
    @Deprecated
    public static ItemGroupHeadViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ItemGroupHeadViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_head_view, viewGroup, z6, obj);
    }

    @NonNull
    public static ItemGroupHeadViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGroupHeadViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemGroupHeadViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_head_view, null, false, obj);
    }
}
