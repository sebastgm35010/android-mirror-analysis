package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewCodeInputBinding extends ViewDataBinding {

    @NonNull
    public final EditText edtInput1;

    @NonNull
    public final EditText edtInput2;

    @NonNull
    public final EditText edtInput3;

    @NonNull
    public final EditText edtInput4;

    protected ViewCodeInputBinding(Object obj, View view, int i7, EditText editText, EditText editText2, EditText editText3, EditText editText4) {
        super(obj, view, i7);
        this.edtInput1 = editText;
        this.edtInput2 = editText2;
        this.edtInput3 = editText3;
        this.edtInput4 = editText4;
    }

    public static ViewCodeInputBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewCodeInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewCodeInputBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewCodeInputBinding) ViewDataBinding.bind(obj, view, R.layout.view_code_input);
    }

    @NonNull
    @Deprecated
    public static ViewCodeInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewCodeInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_code_input, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewCodeInputBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewCodeInputBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewCodeInputBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_code_input, null, false, obj);
    }
}
