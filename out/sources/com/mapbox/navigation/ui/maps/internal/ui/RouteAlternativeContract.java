package com.mapbox.navigation.ui.maps.internal.ui;

import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.core.MapboxNavigation;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/RouteAlternativeContract;", "", "onAlternativeRoutesUpdated", "", "legIndex", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "updatedRoutes", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface RouteAlternativeContract {
    void onAlternativeRoutesUpdated(int legIndex, @NotNull MapboxNavigation mapboxNavigation, @NotNull List<NavigationRoute> updatedRoutes);
}
