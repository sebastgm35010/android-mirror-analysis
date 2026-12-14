package com.mapbox.navigation.ui.maneuver.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxSubManeuver;
import com.mapbox.navigation.ui.maneuver.view.MapboxTurnIconManeuver;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxSubManeuverLayoutBinding implements ViewBinding {

    @NonNull
    private final View rootView;

    @NonNull
    public final Guideline subManeuverGuideline;

    @NonNull
    public final MapboxTurnIconManeuver subManeuverIcon;

    @NonNull
    public final MapboxSubManeuver subManeuverText;

    private MapboxSubManeuverLayoutBinding(@NonNull View view, @NonNull Guideline guideline, @NonNull MapboxTurnIconManeuver mapboxTurnIconManeuver, @NonNull MapboxSubManeuver mapboxSubManeuver) {
        this.rootView = view;
        this.subManeuverGuideline = guideline;
        this.subManeuverIcon = mapboxTurnIconManeuver;
        this.subManeuverText = mapboxSubManeuver;
    }

    @NonNull
    public static MapboxSubManeuverLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.subManeuverGuideline;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i7);
        if (guideline != null) {
            i7 = R.id.subManeuverIcon;
            MapboxTurnIconManeuver mapboxTurnIconManeuver = (MapboxTurnIconManeuver) ViewBindings.findChildViewById(view, i7);
            if (mapboxTurnIconManeuver != null) {
                i7 = R.id.subManeuverText;
                MapboxSubManeuver mapboxSubManeuver = (MapboxSubManeuver) ViewBindings.findChildViewById(view, i7);
                if (mapboxSubManeuver != null) {
                    return new MapboxSubManeuverLayoutBinding(view, guideline, mapboxTurnIconManeuver, mapboxSubManeuver);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxSubManeuverLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.mapbox_sub_maneuver_layout, viewGroup);
        return bind(viewGroup);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
