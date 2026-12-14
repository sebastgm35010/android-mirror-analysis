package com.mapbox.navigation.ui.maneuver.internal;

import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverViewState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/internal/ManeuverComponentContract;", "", "onManeuverViewStateChanged", "", "state", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState;", "onManeuverViewVisibilityChanged", "isVisible", "", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ManeuverComponentContract {
    void onManeuverViewStateChanged(@NotNull MapboxManeuverViewState state);

    void onManeuverViewVisibilityChanged(boolean isVisible);
}
