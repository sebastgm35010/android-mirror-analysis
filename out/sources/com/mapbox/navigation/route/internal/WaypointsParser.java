package com.mapbox.navigation.route.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\b\u001a\u00020\t*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/route/internal/WaypointsParser;", "", "()V", "parse", "", "Lcom/mapbox/api/directions/v5/models/DirectionsWaypoint;", "json", "Lcom/google/gson/JsonElement;", "asJsonObjectOrElse", "Lcom/google/gson/JsonObject;", "defaultValueBlock", "Lkotlin/Function0;", "libnavigation-router_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WaypointsParser {

    @NotNull
    public static final WaypointsParser INSTANCE = new WaypointsParser();

    private WaypointsParser() {
    }

    private final JsonObject asJsonObjectOrElse(JsonElement jsonElement, Function0<JsonObject> function0) {
        if (!jsonElement.isJsonObject()) {
            return (JsonObject) function0.invoke();
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        Intrinsics.i(asJsonObject, "asJsonObject");
        return asJsonObject;
    }

    @Nullable
    public final List<DirectionsWaypoint> parse(@Nullable JsonElement json) {
        DirectionsWaypoint directionsWaypointFromJson;
        if (json == null || !json.isJsonArray()) {
            return null;
        }
        JsonArray array = json.getAsJsonArray();
        Intrinsics.i(array, "array");
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(array, 10));
        for (JsonElement waypointJson : array) {
            WaypointsParser waypointsParser = INSTANCE;
            Intrinsics.i(waypointJson, "waypointJson");
            if (waypointsParser.asJsonObjectOrElse(waypointJson, new Function0<JsonObject>() { // from class: com.mapbox.navigation.route.internal.WaypointsParser$parse$1$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final JsonObject invoke() {
                    return new JsonObject();
                }
            }).size() == 0) {
                directionsWaypointFromJson = null;
            } else {
                try {
                    directionsWaypointFromJson = DirectionsWaypoint.fromJson(waypointJson.toString());
                } catch (Throwable th) {
                    LoggerProviderKt.logE$default(Intrinsics.s("Error while parsing waypoints: ", th.getLocalizedMessage()), (String) null, 2, (Object) null);
                    directionsWaypointFromJson = null;
                }
            }
            arrayList.add(directionsWaypointFromJson);
        }
        return arrayList;
    }
}
