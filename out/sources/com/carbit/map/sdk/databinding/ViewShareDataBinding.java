package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.db.entity.WayPointEntity;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewShareDataBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnSave;

    @NonNull
    public final EditText edtDescription;

    @NonNull
    public final ImageView ivCheckbox;

    @Bindable
    protected Boolean mChecked;

    @Bindable
    protected WayPointEntity mPoint;

    @Bindable
    protected Boolean mShowAgreement;

    @Bindable
    protected TrackEntity mTrack;

    @NonNull
    public final TextView tvAgreement;

    @NonNull
    public final TextView tvTime;

    @NonNull
    public final View viewLine;

    protected ViewShareDataBinding(Object obj, View view, int i7, TextView textView, EditText editText, ImageView imageView, TextView textView2, TextView textView3, View view2) {
        super(obj, view, i7);
        this.btnSave = textView;
        this.edtDescription = editText;
        this.ivCheckbox = imageView;
        this.tvAgreement = textView2;
        this.tvTime = textView3;
        this.viewLine = view2;
    }

    public static ViewShareDataBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewShareDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public Boolean getChecked() {
        return this.mChecked;
    }

    @Nullable
    public WayPointEntity getPoint() {
        return this.mPoint;
    }

    @Nullable
    public Boolean getShowAgreement() {
        return this.mShowAgreement;
    }

    @Nullable
    public TrackEntity getTrack() {
        return this.mTrack;
    }

    public abstract void setChecked(@Nullable Boolean bool);

    public abstract void setPoint(@Nullable WayPointEntity wayPointEntity);

    public abstract void setShowAgreement(@Nullable Boolean bool);

    public abstract void setTrack(@Nullable TrackEntity trackEntity);

    @Deprecated
    public static ViewShareDataBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewShareDataBinding) ViewDataBinding.bind(obj, view, R.layout.view_share_data);
    }

    @NonNull
    @Deprecated
    public static ViewShareDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewShareDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_share_data, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewShareDataBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewShareDataBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewShareDataBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_share_data, null, false, obj);
    }
}
