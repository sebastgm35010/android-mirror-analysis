package com.mapbox.navigation.ui.maneuver.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.mapbox.navigation.ui.maneuver.R;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxItemUpcomingManeuversLayoutBinding implements ViewBinding {

    @NonNull
    private final ConstraintLayout rootView;

    private MapboxItemUpcomingManeuversLayoutBinding(@NonNull ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    @NonNull
    public static MapboxItemUpcomingManeuversLayoutBinding bind(@NonNull View view) {
        if (view != null) {
            return new MapboxItemUpcomingManeuversLayoutBinding((ConstraintLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MapboxItemUpcomingManeuversLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MapboxItemUpcomingManeuversLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        View viewInflate = layoutInflater.inflate(R.layout.mapbox_item_upcoming_maneuvers_layout, viewGroup, false);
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
