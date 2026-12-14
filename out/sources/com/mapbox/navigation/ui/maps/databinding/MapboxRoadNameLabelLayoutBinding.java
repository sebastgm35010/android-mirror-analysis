package com.mapbox.navigation.ui.maps.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.maps.R;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxRoadNameLabelLayoutBinding implements ViewBinding {

    @NonNull
    public final AppCompatTextView roadNameLabel;

    @NonNull
    public final AppCompatImageView roadNameShieldIcon;

    @NonNull
    private final View rootView;

    private MapboxRoadNameLabelLayoutBinding(@NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView) {
        this.rootView = view;
        this.roadNameLabel = appCompatTextView;
        this.roadNameShieldIcon = appCompatImageView;
    }

    @NonNull
    public static MapboxRoadNameLabelLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.roadNameLabel;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
        if (appCompatTextView != null) {
            i7 = R.id.roadNameShieldIcon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i7);
            if (appCompatImageView != null) {
                return new MapboxRoadNameLabelLayoutBinding(view, appCompatTextView, appCompatImageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxRoadNameLabelLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_road_name_label_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
