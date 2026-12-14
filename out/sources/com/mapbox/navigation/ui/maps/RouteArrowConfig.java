package com.mapbox.navigation.ui.maps;

import android.content.Context;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/maps/RouteArrowConfig;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "options", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "getOptions", "()Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "setOptions", "(Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class RouteArrowConfig {

    @NotNull
    private RouteArrowOptions options;

    public RouteArrowConfig(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.options = new RouteArrowOptions.Builder(context).build();
    }

    @NotNull
    public final RouteArrowOptions getOptions() {
        return this.options;
    }

    public final void setOptions(@NotNull RouteArrowOptions routeArrowOptions) {
        Intrinsics.j(routeArrowOptions, "<set-?>");
        this.options = routeArrowOptions;
    }
}
