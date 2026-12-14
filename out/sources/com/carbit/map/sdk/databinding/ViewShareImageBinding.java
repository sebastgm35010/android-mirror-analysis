package com.carbit.map.sdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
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
public abstract class ViewShareImageBinding extends ViewDataBinding {

    @NonNull
    public final ImageButton btnClose;

    @NonNull
    public final TextView btnSaveToAlbum;

    @NonNull
    public final TextView btnSaveToExplore;

    @NonNull
    public final TextView btnSaveToOther;

    @NonNull
    public final ImageView ivSnapshot;

    @Bindable
    protected WayPointEntity mPoint;

    @Bindable
    protected Boolean mShowExplore;

    @Bindable
    protected TrackEntity mTrack;

    @NonNull
    public final TextView tvTitle;

    protected ViewShareImageBinding(Object obj, View view, int i7, ImageButton imageButton, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4) {
        super(obj, view, i7);
        this.btnClose = imageButton;
        this.btnSaveToAlbum = textView;
        this.btnSaveToExplore = textView2;
        this.btnSaveToOther = textView3;
        this.ivSnapshot = imageView;
        this.tvTitle = textView4;
    }

    public static ViewShareImageBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewShareImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        return inflate(layoutInflater, viewGroup, z6, DataBindingUtil.getDefaultComponent());
    }

    @Nullable
    public WayPointEntity getPoint() {
        return this.mPoint;
    }

    @Nullable
    public Boolean getShowExplore() {
        return this.mShowExplore;
    }

    @Nullable
    public TrackEntity getTrack() {
        return this.mTrack;
    }

    public abstract void setPoint(@Nullable WayPointEntity wayPointEntity);

    public abstract void setShowExplore(@Nullable Boolean bool);

    public abstract void setTrack(@Nullable TrackEntity trackEntity);

    @Deprecated
    public static ViewShareImageBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewShareImageBinding) ViewDataBinding.bind(obj, view, R.layout.view_share_image);
    }

    @NonNull
    @Deprecated
    public static ViewShareImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6, @Nullable Object obj) {
        return (ViewShareImageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_share_image, viewGroup, z6, obj);
    }

    @NonNull
    public static ViewShareImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewShareImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewShareImageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_share_image, null, false, obj);
    }
}
