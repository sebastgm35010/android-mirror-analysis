package com.carbit.map.sdk.databinding;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.ui.view.common.ClearEditTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewToolbarBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnBack;

    @NonNull
    public final ImageButton btnImageRight;

    @NonNull
    public final TextView btnTextRight;

    @NonNull
    public final ClearEditTextView edtInput;

    @Bindable
    protected Drawable mBackImageDrawable;

    @Bindable
    protected Drawable mBackImagePressedDrawable;

    @Bindable
    protected Drawable mBtnImageRightDrawable;

    @Bindable
    protected Boolean mBtnImageRightEnabled;

    @Bindable
    protected Boolean mBtnTextRightEnabled;

    @Bindable
    protected String mBtnTextRightText;

    @Bindable
    protected Boolean mShowBtnImageRight;

    @Bindable
    protected Boolean mShowEditText;

    @Bindable
    protected Boolean mShowUnderLine;

    @Bindable
    protected String mSubTitle;

    @Bindable
    protected String mTitle;

    @NonNull
    public final TextView tvSubTitle;

    @NonNull
    public final TextView tvTitle;

    protected ViewToolbarBinding(Object obj, View view, int i7, ImageButton imageButton, ImageButton imageButton2, TextView textView, ClearEditTextView clearEditTextView, TextView textView2, TextView textView3) {
        super(obj, view, i7);
        this.btnBack = imageButton;
        this.btnImageRight = imageButton2;
        this.btnTextRight = textView;
        this.edtInput = clearEditTextView;
        this.tvSubTitle = textView2;
        this.tvTitle = textView3;
    }

    public static ViewToolbarBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Drawable getBackImageDrawable() {
        return this.mBackImageDrawable;
    }

    @Nullable
    public Drawable getBackImagePressedDrawable() {
        return this.mBackImagePressedDrawable;
    }

    @Nullable
    public Drawable getBtnImageRightDrawable() {
        return this.mBtnImageRightDrawable;
    }

    @Nullable
    public Boolean getBtnImageRightEnabled() {
        return this.mBtnImageRightEnabled;
    }

    @Nullable
    public Boolean getBtnTextRightEnabled() {
        return this.mBtnTextRightEnabled;
    }

    @Nullable
    public String getBtnTextRightText() {
        return this.mBtnTextRightText;
    }

    @Nullable
    public Boolean getShowBtnImageRight() {
        return this.mShowBtnImageRight;
    }

    @Nullable
    public Boolean getShowEditText() {
        return this.mShowEditText;
    }

    @Nullable
    public Boolean getShowUnderLine() {
        return this.mShowUnderLine;
    }

    @Nullable
    public String getSubTitle() {
        return this.mSubTitle;
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    public abstract void setBackImageDrawable(@Nullable Drawable drawable);

    public abstract void setBackImagePressedDrawable(@Nullable Drawable drawable);

    public abstract void setBtnImageRightDrawable(@Nullable Drawable drawable);

    public abstract void setBtnImageRightEnabled(@Nullable Boolean bool);

    public abstract void setBtnTextRightEnabled(@Nullable Boolean bool);

    public abstract void setBtnTextRightText(@Nullable String str);

    public abstract void setShowBtnImageRight(@Nullable Boolean bool);

    public abstract void setShowEditText(@Nullable Boolean bool);

    public abstract void setShowUnderLine(@Nullable Boolean bool);

    public abstract void setSubTitle(@Nullable String str);

    public abstract void setTitle(@Nullable String str);

    @Deprecated
    public static ViewToolbarBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewToolbarBinding) ViewDataBinding.bind(obj, view, R.layout.view_toolbar);
    }

    @NonNull
    @Deprecated
    public static ViewToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewToolbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_toolbar, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewToolbarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewToolbarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewToolbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_toolbar, null, false, obj);
    }
}
