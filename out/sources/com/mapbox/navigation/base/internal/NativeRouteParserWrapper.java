package com.mapbox.navigation.base.internal;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.RouterOrigin;
import com.mapbox.navigator.RouteInterface;
import com.mapbox.navigator.RouteParser;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J2\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/base/internal/NativeRouteParserWrapper;", "Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "()V", "parseDirectionsResponse", "Lcom/mapbox/bindgen/Expected;", "", "", "Lcom/mapbox/navigator/RouteInterface;", "response", "Lcom/mapbox/bindgen/DataRef;", "request", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class NativeRouteParserWrapper implements SDKRouteParser {
    @Override // com.mapbox.navigation.base.internal.SDKRouteParser
    @NotNull
    public Expected<String, List<RouteInterface>> parseDirectionsResponse(@NotNull String response, @NotNull String request, @NotNull RouterOrigin routerOrigin) {
        Intrinsics.j(response, "response");
        Intrinsics.j(request, "request");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Expected<String, List<RouteInterface>> directionsResponse = RouteParser.parseDirectionsResponse(response, request, RouterExKt.mapToNativeRouteOrigin(routerOrigin));
        Intrinsics.i(directionsResponse, "parseDirectionsResponse(…veRouteOrigin()\n        )");
        return directionsResponse;
    }

    @Override // com.mapbox.navigation.base.internal.SDKRouteParser
    @NotNull
    public Expected<String, List<RouteInterface>> parseDirectionsResponse(@NotNull DataRef response, @NotNull String request, @NotNull RouterOrigin routerOrigin) {
        Intrinsics.j(response, "response");
        Intrinsics.j(request, "request");
        Intrinsics.j(routerOrigin, "routerOrigin");
        Expected<String, List<RouteInterface>> directionsResponse = RouteParser.parseDirectionsResponse(response, request, RouterExKt.mapToNativeRouteOrigin(routerOrigin));
        Intrinsics.i(directionsResponse, "parseDirectionsResponse(…veRouteOrigin()\n        )");
        return directionsResponse;
    }
}
