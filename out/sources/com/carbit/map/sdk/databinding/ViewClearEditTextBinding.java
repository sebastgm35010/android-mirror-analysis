package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewClearEditTextBinding extends ViewDataBinding {

    @NonNull
    public final EditText edtInput;

    @NonNull
    public final ImageView ivClear;

    @Bindable
    protected TextViewBindingAdapter.AfterTextChanged mAfterTextChanged;

    @Bindable
    protected String mHint;

    @Bindable
    protected Boolean mShowClear;

    @Bindable
    protected String mText;

    protected ViewClearEditTextBinding(Object obj, View view, int i7, EditText editText, ImageView imageView) {
        super(obj, view, i7);
        this.edtInput = editText;
        this.ivClear = imageView;
    }

    public static ViewClearEditTextBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewClearEditTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public TextViewBindingAdapter.AfterTextChanged getAfterTextChanged() {
        return this.mAfterTextChanged;
    }

    @Nullable
    public String getHint() {
        return this.mHint;
    }

    @Nullable
    public Boolean getShowClear() {
        return this.mShowClear;
    }

    @Nullable
    public String getText() {
        return this.mText;
    }

    public abstract void setAfterTextChanged(@Nullable TextViewBindingAdapter.AfterTextChanged afterTextChanged);

    public abstract void setHint(@Nullable String str);

    public abstract void setShowClear(@Nullable Boolean bool);

    public abstract void setText(@Nullable String str);

    @Deprecated
    public static ViewClearEditTextBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewClearEditTextBinding) ViewDataBinding.bind(obj, view, R.layout.view_clear_edit_text);
    }

    @NonNull
    @Deprecated
    public static ViewClearEditTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewClearEditTextBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_clear_edit_text, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewClearEditTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewClearEditTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewClearEditTextBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_clear_edit_text, null, false, obj);
    }
}
