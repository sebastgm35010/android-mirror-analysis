package com.mapbox.navigation.route.internal.util;

import com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshResponse;
import com.mapbox.api.directionsrefresh.v1.models.DirectionsRouteRefresh;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001c\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"parseDirectionsRouteRefresh", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/api/directionsrefresh/v1/models/DirectionsRouteRefresh;", "json", "", "libnavigation-router_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class DirectionsRouteRefreshUtilsKt {
    @NotNull
    public static final Expected<Throwable, DirectionsRouteRefresh> parseDirectionsRouteRefresh(@NotNull String json) {
        Intrinsics.j(json, "json");
        try {
            DirectionsRouteRefresh directionsRouteRefreshRoute = DirectionsRefreshResponse.fromJson(json).route();
            Expected<Throwable, DirectionsRouteRefresh> expectedCreateValue = directionsRouteRefreshRoute != null ? ExpectedFactory.createValue(directionsRouteRefreshRoute) : ExpectedFactory.createError(new IllegalStateException("no route refresh returned"));
            Intrinsics.i(expectedCreateValue, "{\n        val route = Di…turned\"))\n        }\n    }");
            return expectedCreateValue;
        } catch (Throwable th) {
            Expected<Throwable, DirectionsRouteRefresh> expectedCreateError = ExpectedFactory.createError(th);
            Intrinsics.i(expectedCreateError, "{\n        ExpectedFactory.createError(ex)\n    }");
            return expectedCreateError;
        }
    }
}
