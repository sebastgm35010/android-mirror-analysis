package com.mapbox.navigation.ui.maneuver.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxPrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.view.MapboxSecondaryManeuver;
import com.mapbox.navigation.ui.maneuver.view.MapboxStepDistance;
import com.mapbox.navigation.ui.maneuver.view.MapboxTurnIconManeuver;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxMainManeuverLayoutBinding implements ViewBinding {

    @NonNull
    public final Guideline mainManeuverGuideline;

    @NonNull
    public final MapboxTurnIconManeuver maneuverIcon;

    @NonNull
    public final MapboxPrimaryManeuver primaryManeuverText;

    @NonNull
    private final View rootView;

    @NonNull
    public final MapboxSecondaryManeuver secondaryManeuverText;

    @NonNull
    public final MapboxStepDistance stepDistance;

    private MapboxMainManeuverLayoutBinding(@NonNull View view, @NonNull Guideline guideline, @NonNull MapboxTurnIconManeuver mapboxTurnIconManeuver, @NonNull MapboxPrimaryManeuver mapboxPrimaryManeuver, @NonNull MapboxSecondaryManeuver mapboxSecondaryManeuver, @NonNull MapboxStepDistance mapboxStepDistance) {
        this.rootView = view;
        this.mainManeuverGuideline = guideline;
        this.maneuverIcon = mapboxTurnIconManeuver;
        this.primaryManeuverText = mapboxPrimaryManeuver;
        this.secondaryManeuverText = mapboxSecondaryManeuver;
        this.stepDistance = mapboxStepDistance;
    }

    @NonNull
    public static MapboxMainManeuverLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.mainManeuverGuideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i7);
        if (guideline != null) {
            i7 = R.id.maneuverIcon;
            MapboxTurnIconManeuver mapboxTurnIconManeuver = (MapboxTurnIconManeuver) ViewBindings.findChildViewById(view, i7);
            if (mapboxTurnIconManeuver != null) {
                i7 = R.id.primaryManeuverText;
                MapboxPrimaryManeuver mapboxPrimaryManeuver = (MapboxPrimaryManeuver) ViewBindings.findChildViewById(view, i7);
                if (mapboxPrimaryManeuver != null) {
                    i7 = R.id.secondaryManeuverText;
                    MapboxSecondaryManeuver mapboxSecondaryManeuver = (MapboxSecondaryManeuver) ViewBindings.findChildViewById(view, i7);
                    if (mapboxSecondaryManeuver != null) {
                        i7 = R.id.stepDistance;
                        MapboxStepDistance mapboxStepDistance = (MapboxStepDistance) ViewBindings.findChildViewById(view, i7);
                        if (mapboxStepDistance != null) {
                            return new MapboxMainManeuverLayoutBinding(view, guideline, mapboxTurnIconManeuver, mapboxPrimaryManeuver, mapboxSecondaryManeuver, mapboxStepDistance);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxMainManeuverLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_main_maneuver_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
