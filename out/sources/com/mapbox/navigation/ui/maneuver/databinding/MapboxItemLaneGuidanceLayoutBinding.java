package com.mapbox.navigation.ui.maneuver.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.view.MapboxLaneGuidance;

/* JADX INFO: loaded from: classes6.dex */
public final class MapboxItemLaneGuidanceLayoutBinding implements ViewBinding {

    @NonNull
    public final MapboxLaneGuidance itemLaneGuidance;

    @NonNull
    private final LinearLayout rootView;

    private MapboxItemLaneGuidanceLayoutBinding(@NonNull LinearLayout linearLayout, @NonNull MapboxLaneGuidance mapboxLaneGuidance) {
        this.rootView = linearLayout;
        this.itemLaneGuidance = mapboxLaneGuidance;
    }

    @NonNull
    public static MapboxItemLaneGuidanceLayoutBinding bind(@NonNull View view) {
        int i7 = R.id.itemLaneGuidance;
        MapboxLaneGuidance mapboxLaneGuidance = (MapboxLaneGuidance) ViewBindings.findChildViewById(view, i7);
        if (mapboxLaneGuidance != null) {
            return new MapboxItemLaneGuidanceLayoutBinding((LinearLayout) view, mapboxLaneGuidance);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i7)));
    }

    @NonNull
    public static MapboxItemLaneGuidanceLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MapboxItemLaneGuidanceLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z6) {
        View viewInflate = layoutInflater.inflate(R.layout.mapbox_item_lane_guidance_layout, viewGroup, false);
        if (z6) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
