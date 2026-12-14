package com.mapbox.navigation.core.ev;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.core.reroute.RerouteOptionsAdapter;
import com.mapbox.navigation.core.routeoptions.RouteOptionsExKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/ev/EVRerouteOptionsAdapter;", "Lcom/mapbox/navigation/core/reroute/RerouteOptionsAdapter;", "evDynamicDataHolder", "Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "(Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;)V", "onRouteOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeOptions", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EVRerouteOptionsAdapter implements RerouteOptionsAdapter {

    @NotNull
    private final EVDynamicDataHolder evDynamicDataHolder;

    public EVRerouteOptionsAdapter(@NotNull EVDynamicDataHolder evDynamicDataHolder) {
        Intrinsics.j(evDynamicDataHolder, "evDynamicDataHolder");
        this.evDynamicDataHolder = evDynamicDataHolder;
    }

    @Override // com.mapbox.navigation.core.reroute.RerouteOptionsAdapter
    @NotNull
    public RouteOptions onRouteOptions(@NotNull RouteOptions routeOptions) {
        Intrinsics.j(routeOptions, "routeOptions");
        if (!RouteOptionsExKt.isEVRoute(routeOptions)) {
            return routeOptions;
        }
        EVDynamicDataHolder eVDynamicDataHolder = this.evDynamicDataHolder;
        Map<String, JsonElement> unrecognizedJsonProperties = routeOptions.getUnrecognizedJsonProperties();
        if (unrecognizedJsonProperties == null) {
            unrecognizedJsonProperties = t.i();
        }
        Map<String, String> mapCurrentData = eVDynamicDataHolder.currentData(unrecognizedJsonProperties);
        LinkedHashMap linkedHashMap = new LinkedHashMap(s.e(mapCurrentData.size()));
        Iterator<T> it = mapCurrentData.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new JsonPrimitive((String) entry.getValue()));
        }
        Map<? extends String, ? extends JsonElement> map = new HashMap<>(linkedHashMap);
        RouteOptions.Builder builder = routeOptions.toBuilder();
        Map<? extends String, ? extends JsonElement> unrecognizedJsonProperties2 = routeOptions.getUnrecognizedJsonProperties();
        if (unrecognizedJsonProperties2 != null) {
            unrecognizedJsonProperties2.putAll(map);
            Unit unit = Unit.f48771a;
            map = unrecognizedJsonProperties2;
        }
        RouteOptions routeOptionsBuild = ((RouteOptions.Builder) builder.unrecognizedJsonProperties(map)).build();
        Intrinsics.i(routeOptionsBuild, "routeOptions.toBuilder()…   )\n            .build()");
        return routeOptionsBuild;
    }
}
