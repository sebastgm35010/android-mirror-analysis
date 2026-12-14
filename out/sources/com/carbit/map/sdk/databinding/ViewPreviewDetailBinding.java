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
public abstract class ViewPreviewDetailBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnDelete;

    @NonNull
    public final ImageButton btnFollow;

    @NonNull
    public final ImageButton btnModify;

    @NonNull
    public final ImageButton btnVisible;

    @Bindable
    protected Boolean mFollowEnable;

    @Bindable
    protected Boolean mVisible;

    @NonNull
    public final View vLine;

    @NonNull
    public final FrameLayout vgInfo;

    protected ViewPreviewDetailBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, View view2, FrameLayout frameLayout) {
        super(obj, view, i7);
        this.btnDelete = imageButton;
        this.btnFollow = imageButton2;
        this.btnModify = imageButton3;
        this.btnVisible = imageButton4;
        this.vLine = view2;
        this.vgInfo = frameLayout;
    }

    public static ViewPreviewDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewPreviewDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getFollowEnable() {
        return this.mFollowEnable;
    }

    @Nullable
    public Boolean getVisible() {
        return this.mVisible;
    }

    public abstract void setFollowEnable(@Nullable Boolean bool);

    public abstract void setVisible(@Nullable Boolean bool);

    @Deprecated
    public static ViewPreviewDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewPreviewDetailBinding) ViewDataBinding.bind(obj, view, R.layout.view_preview_detail);
    }

    @NonNull
    @Deprecated
    public static ViewPreviewDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewPreviewDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_preview_detail, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewPreviewDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewPreviewDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewPreviewDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_preview_detail, null, false, obj);
    }
}
