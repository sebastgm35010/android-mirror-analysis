package com.mapbox.navigation.ui.speedlimit.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.speedlimit.R;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxSpeedInfoViewBinding implements ViewBinding {

    @NonNull
    public final AppCompatTextView currentSpeedMutcd;

    @NonNull
    public final AppCompatTextView currentSpeedVienna;

    @NonNull
    public final ConstraintLayout postedSpeedLayoutMutcd;

    @NonNull
    public final ConstraintLayout postedSpeedLayoutVienna;

    @NonNull
    public final AppCompatTextView postedSpeedLegend;

    @NonNull
    public final AppCompatTextView postedSpeedMutcd;

    @NonNull
    public final AppCompatTextView postedSpeedUnit;

    @NonNull
    public final AppCompatTextView postedSpeedVienna;

    @NonNull
    private final View rootView;

    @NonNull
    public final ConstraintLayout speedInfoMutcdLayout;

    @NonNull
    public final ConstraintLayout speedInfoViennaLayout;

    private MapboxSpeedInfoViewBinding(@NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatTextView appCompatTextView3, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatTextView appCompatTextView5, @NonNull AppCompatTextView appCompatTextView6, @NonNull ConstraintLayout constraintLayout3, @NonNull ConstraintLayout constraintLayout4) {
        this.rootView = view;
        this.currentSpeedMutcd = appCompatTextView;
        this.currentSpeedVienna = appCompatTextView2;
        this.postedSpeedLayoutMutcd = constraintLayout;
        this.postedSpeedLayoutVienna = constraintLayout2;
        this.postedSpeedLegend = appCompatTextView3;
        this.postedSpeedMutcd = appCompatTextView4;
        this.postedSpeedUnit = appCompatTextView5;
        this.postedSpeedVienna = appCompatTextView6;
        this.speedInfoMutcdLayout = constraintLayout3;
        this.speedInfoViennaLayout = constraintLayout4;
    }

    @NonNull
    public static MapboxSpeedInfoViewBinding bind(@NonNull View view) {
        int i7 = R.id.currentSpeedMutcd;
        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
        if (appCompatTextView != null) {
            i7 = R.id.currentSpeedVienna;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
            if (appCompatTextView2 != null) {
                i7 = R.id.postedSpeedLayoutMutcd;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                if (constraintLayout != null) {
                    i7 = R.id.postedSpeedLayoutVienna;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                    if (constraintLayout2 != null) {
                        i7 = R.id.postedSpeedLegend;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
                        if (appCompatTextView3 != null) {
                            i7 = R.id.postedSpeedMutcd;
                            AppCompatTextView appCompatTextView4 = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
                            if (appCompatTextView4 != null) {
                                i7 = R.id.postedSpeedUnit;
                                AppCompatTextView appCompatTextView5 = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
                                if (appCompatTextView5 != null) {
                                    i7 = R.id.postedSpeedVienna;
                                    AppCompatTextView appCompatTextView6 = (AppCompatTextView) ViewBindings.findChildViewById(view, i7);
                                    if (appCompatTextView6 != null) {
                                        i7 = R.id.speedInfoMutcdLayout;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                                        if (constraintLayout3 != null) {
                                            i7 = R.id.speedInfoViennaLayout;
                                            ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                                            if (constraintLayout4 != null) {
                                                return new MapboxSpeedInfoViewBinding(view, appCompatTextView, appCompatTextView2, constraintLayout, constraintLayout2, appCompatTextView3, appCompatTextView4, appCompatTextView5, appCompatTextView6, constraintLayout3, constraintLayout4);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxSpeedInfoViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_speed_info_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
