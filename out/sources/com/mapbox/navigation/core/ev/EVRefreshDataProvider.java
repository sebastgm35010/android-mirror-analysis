package com.mapbox.navigation.core.ev;

import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.core.routeoptions.RouteOptionsExKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/ev/EVRefreshDataProvider;", "", "evDynamicDataHolder", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "(Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;)V", "get", "", "", "initialRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EVRefreshDataProvider {

    @NotNull
    private final EVDynamicDataHolder evDynamicDataHolder;

    public EVRefreshDataProvider(@NotNull EVDynamicDataHolder evDynamicDataHolder) {
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
        this.evDynamicDataHolder = evDynamicDataHolder;
    }

    @NotNull
    public final Map<String, String> get(@NotNull RouteOptions initialRouteOptions) {
        Intrinsics.j(initialRouteOptions, "initialRouteOptions");
        HashMap map = new HashMap();
        if (RouteOptionsExKt.isEVRoute(initialRouteOptions)) {
            map.put(RouteOptionsExKt.ROUTE_OPTIONS_KEY_ENGINE, RouteOptionsExKt.ROUTE_OPTIONS_VALUE_ELECTRIC);
            EVDynamicDataHolder eVDynamicDataHolder = this.evDynamicDataHolder;
            Map<String, JsonElement> unrecognizedJsonProperties = initialRouteOptions.getUnrecognizedJsonProperties();
            Intrinsics.g(unrecognizedJsonProperties);
            Intrinsics.i(unrecognizedJsonProperties, "initialRouteOptions.unrecognizedJsonProperties!!");
            map.putAll(eVDynamicDataHolder.currentData(unrecognizedJsonProperties));
        }
        return map;
    }
}
