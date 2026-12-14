package com.mapbox.navigation.ui.maps;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.route.line.model.MapboxRouteLineOptions;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineResources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/RouteLineConfig;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "options", "Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "getOptions", "()Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;", "setOptions", "(Lcom/mapbox/navigation/ui/maps/route/line/model/MapboxRouteLineOptions;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RouteLineConfig {

    @NotNull
    private MapboxRouteLineOptions options;

    public RouteLineConfig(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.options = new MapboxRouteLineOptions.Builder(context).withRouteLineResources(new RouteLineResources.Builder().build()).build();
    }

    @NotNull
    public final MapboxRouteLineOptions getOptions() {
        return this.options;
    }

    public final void setOptions(@NotNull MapboxRouteLineOptions mapboxRouteLineOptions) {
        Intrinsics.j(mapboxRouteLineOptions, "<set-?>");
        this.options = mapboxRouteLineOptions;
    }
}
