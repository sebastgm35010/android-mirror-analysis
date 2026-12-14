package com.mapbox.navigation.core.routeoptions;

import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.models.RouteOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0004H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0000\u001a\u001a\u0010\u0005\u001a\u00020\u0006*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"ROUTE_OPTIONS_KEY_ENGINE", "", "ROUTE_OPTIONS_VALUE_ELECTRIC", "asStringOrNull", "Lcom/google/gson/JsonElement;", "isEVRoute", "", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class RouteOptionsExKt {

    @NotNull
    public static final String ROUTE_OPTIONS_KEY_ENGINE = "engine";

    @NotNull
    public static final String ROUTE_OPTIONS_VALUE_ELECTRIC = "electric";

    private static final String asStringOrNull(JsonElement jsonElement) {
        try {
            return jsonElement.getAsString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean isEVRoute(@NotNull RouteOptions routeOptions) {
        Intrinsics.j(routeOptions, "<this>");
        return isEVRoute(routeOptions.getUnrecognizedJsonProperties());
    }

    public static final boolean isEVRoute(@Nullable Map<String, ? extends JsonElement> map) {
        JsonElement jsonElement;
        String strAsStringOrNull = null;
        if (map != null && (jsonElement = map.get(ROUTE_OPTIONS_KEY_ENGINE)) != null) {
            strAsStringOrNull = asStringOrNull(jsonElement);
        }
        return Intrinsics.e(strAsStringOrNull, ROUTE_OPTIONS_VALUE_ELECTRIC);
    }
}
