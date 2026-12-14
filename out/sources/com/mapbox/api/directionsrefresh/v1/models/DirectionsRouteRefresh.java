package com.mapbox.api.directionsrefresh.v1.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directionsrefresh.v1.DirectionsRefreshAdapterFactory;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class DirectionsRouteRefresh extends DirectionsRefreshJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsRefreshJsonObject.Builder<Builder> {
        public abstract DirectionsRouteRefresh build();

        public abstract Builder legs(@Nullable List<RouteLegRefresh> list);

        @Override // com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshJsonObject.Builder
        public /* bridge */ /* synthetic */ DirectionsRefreshJsonObject.Builder unrecognizedJsonProperties(Map map) {
            return super.unrecognizedJsonProperties(map);
        }
    }

    public static Builder builder() {
        return new C$AutoValue_DirectionsRouteRefresh.Builder();
    }

    public static DirectionsRouteRefresh fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsRefreshAdapterFactory.create());
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (DirectionsRouteRefresh) gsonBuilder.create().fromJson(str, DirectionsRouteRefresh.class);
    }

    public static TypeAdapter<DirectionsRouteRefresh> typeAdapter(Gson gson) {
        return new AutoValue_DirectionsRouteRefresh.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract List<RouteLegRefresh> legs();

    public abstract Builder toBuilder();
}
