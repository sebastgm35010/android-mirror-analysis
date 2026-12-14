package com.carbit.map.sdk.ui.binding_adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.BindingAdapter;
import com.blankj.utilcode.util.ScreenUtils;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/carbit/map/sdk/ui/binding_adapter/MapViewAdapter;", "", "()V", "setSubViewWidth", "", "maneuverView", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "isMatch", "", "width", "", "setSubViewWidthPercent", "percent", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapViewAdapter {

    @NotNull
    public static final MapViewAdapter INSTANCE = new MapViewAdapter();

    private MapViewAdapter() {
    }

    @BindingAdapter({"sub_view_width"})
    @JvmStatic
    public static final void setSubViewWidth(@NotNull MapboxManeuverView maneuverView, float width) {
        Intrinsics.j(maneuverView, "maneuverView");
        if (maneuverView.getChildCount() > 0) {
            View childAt = maneuverView.getChildAt(0);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.width = (int) width;
            childAt.setLayoutParams(layoutParams);
        }
    }

    @BindingAdapter({"sub_view_width_percent"})
    @JvmStatic
    public static final void setSubViewWidthPercent(@NotNull MapboxManeuverView maneuverView, double percent) {
        Intrinsics.j(maneuverView, "maneuverView");
        if (percent <= 1.0d && maneuverView.getChildCount() > 0) {
            View childAt = maneuverView.getChildAt(0);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.width = (int) (((double) ScreenUtils.getAppScreenWidth()) * percent);
            childAt.setLayoutParams(layoutParams);
        }
    }

    @BindingAdapter({"sub_view_match_parent"})
    @JvmStatic
    public static final void setSubViewWidth(@NotNull MapboxManeuverView maneuverView, boolean isMatch) {
        Intrinsics.j(maneuverView, "maneuverView");
        if (maneuverView.getChildCount() > 0) {
            View childAt = maneuverView.getChildAt(0);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.width = maneuverView.getMeasuredWidth();
            childAt.setLayoutParams(layoutParams);
        }
    }
}
