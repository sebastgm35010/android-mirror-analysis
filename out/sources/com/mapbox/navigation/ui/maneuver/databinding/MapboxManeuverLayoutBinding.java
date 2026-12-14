package com.mapbox.navigation.ui.maneuver.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuversList;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxManeuverLayoutBinding implements ViewBinding {

    @NonNull
    public final RecyclerView laneGuidanceRecycler;

    @NonNull
    public final ConstraintLayout mainManeuverLayout;

    @NonNull
    public final CardView maneuver;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final ConstraintLayout subManeuverLayout;

    @NonNull
    public final MapboxManeuversList upcomingManeuverRecycler;

    private MapboxManeuverLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull CardView cardView, @NonNull ConstraintLayout constraintLayout3, @NonNull MapboxManeuversList mapboxManeuversList) {
        this.rootView = constraintLayout;
        this.laneGuidanceRecycler = recyclerView;
        this.mainManeuverLayout = constraintLayout2;
        this.maneuver = cardView;
        this.subManeuverLayout = constraintLayout3;
        this.upcomingManeuverRecycler = mapboxManeuversList;
    }

    @NonNull
    public static MapboxManeuverLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.laneGuidanceRecycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i7);
        if (recyclerView != null) {
            i7 = R.id.mainManeuverLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
            if (constraintLayout != null) {
                i7 = R.id.maneuver;
                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i7);
                if (cardView != null) {
                    i7 = R.id.subManeuverLayout;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(view, i7);
                    if (constraintLayout2 != null) {
                        i7 = R.id.upcomingManeuverRecycler;
                        MapboxManeuversList mapboxManeuversList = (MapboxManeuversList) ViewBindings.findChildViewById(view, i7);
                        if (mapboxManeuversList != null) {
                            return new MapboxManeuverLayoutBinding((ConstraintLayout) view, recyclerView, constraintLayout, cardView, constraintLayout2, mapboxManeuversList);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxManeuverLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MapboxManeuverLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        View viewInflate = layoutInflater.inflate(R.layout.mapbox_maneuver_layout, viewGroup, false);
        if (z6) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
