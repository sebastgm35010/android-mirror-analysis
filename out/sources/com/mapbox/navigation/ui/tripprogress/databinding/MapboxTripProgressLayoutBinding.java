package com.mapbox.navigation.ui.tripprogress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.tripprogress.R;
import com.mapbox.navigation.ui.tripprogress.view.DistanceRemainingView;
import com.mapbox.navigation.ui.tripprogress.view.EstimatedArrivalTimeView;
import com.mapbox.navigation.ui.tripprogress.view.TimeRemainingView;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxTripProgressLayoutBinding implements ViewBinding {

    @NonNull
    public final ImageView distanceRemainingIcon;

    @NonNull
    public final LinearLayoutCompat distanceRemainingLayout;

    @NonNull
    public final DistanceRemainingView distanceRemainingText;

    @NonNull
    public final LinearLayoutCompat estimatedArrivalTimeLayout;

    @NonNull
    public final ImageView estimatedTimeToArriveIcon;

    @NonNull
    public final EstimatedArrivalTimeView estimatedTimeToArriveText;

    @NonNull
    private final View rootView;

    @NonNull
    public final TimeRemainingView timeRemainingText;

    @NonNull
    public final ConstraintLayout tripProgressContainer;

    private MapboxTripProgressLayoutBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull LinearLayoutCompat linearLayoutCompat, @NonNull DistanceRemainingView distanceRemainingView, @NonNull LinearLayoutCompat linearLayoutCompat2, @NonNull ImageView imageView2, @NonNull EstimatedArrivalTimeView estimatedArrivalTimeView, @NonNull TimeRemainingView timeRemainingView, @NonNull ConstraintLayout constraintLayout) {
        this.rootView = view;
        this.distanceRemainingIcon = imageView;
        this.distanceRemainingLayout = linearLayoutCompat;
        this.distanceRemainingText = distanceRemainingView;
        this.estimatedArrivalTimeLayout = linearLayoutCompat2;
        this.estimatedTimeToArriveIcon = imageView2;
        this.estimatedTimeToArriveText = estimatedArrivalTimeView;
        this.timeRemainingText = timeRemainingView;
        this.tripProgressContainer = constraintLayout;
    }

    @NonNull
    public static MapboxTripProgressLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.distanceRemainingIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i7);
        if (imageView != null) {
            i7 = R.id.distanceRemainingLayout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i7);
            if (linearLayoutCompat != null) {
                i7 = R.id.distanceRemainingText;
                DistanceRemainingView distanceRemainingView = (DistanceRemainingView) ViewBindings.findChildViewById(view, i7);
                if (distanceRemainingView != null) {
                    i7 = R.id.estimatedArrivalTimeLayout;
                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i7);
                    if (linearLayoutCompat2 != null) {
                        i7 = R.id.estimatedTimeToArriveIcon;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i7);
                        if (imageView2 != null) {
                            i7 = R.id.estimatedTimeToArriveText;
                            EstimatedArrivalTimeView estimatedArrivalTimeView = (EstimatedArrivalTimeView) ViewBindings.findChildViewById(view, i7);
                            if (estimatedArrivalTimeView != null) {
                                i7 = R.id.timeRemainingText;
                                TimeRemainingView timeRemainingView = (TimeRemainingView) ViewBindings.findChildViewById(view, i7);
                                if (timeRemainingView != null) {
                                    i7 = R.id.tripProgressContainer;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                                    if (constraintLayout != null) {
                                        return new MapboxTripProgressLayoutBinding(view, imageView, linearLayoutCompat, distanceRemainingView, linearLayoutCompat2, imageView2, estimatedArrivalTimeView, timeRemainingView, constraintLayout);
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
    public static MapboxTripProgressLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_trip_progress_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
