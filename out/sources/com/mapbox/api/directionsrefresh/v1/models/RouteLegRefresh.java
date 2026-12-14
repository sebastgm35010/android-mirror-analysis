package com.mapbox.api.directionsrefresh.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.Incident;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.api.directionsrefresh.v1.DirectionsRefreshAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class RouteLegRefresh extends DirectionsRefreshJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsRefreshJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder annotation(@Nullable LegAnnotation legAnnotation);

        public abstract RouteLegRefresh build();

        @NonNull
        public abstract Builder closures(@Nullable List<Closure> list);

        @NonNull
        public abstract Builder incidents(@Nullable List<Incident> list);
    }

    public static Builder builder() {
        return new C$AutoValue_RouteLegRefresh.Builder();
    }

    public static RouteLegRefresh fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        gsonBuilder.registerTypeAdapterFactory(DirectionsRefreshAdapterFactory.create());
        return (RouteLegRefresh) gsonBuilder.create().fromJson(str, RouteLegRefresh.class);
    }

    public static TypeAdapter<RouteLegRefresh> typeAdapter(Gson gson) {
        return new AutoValue_RouteLegRefresh.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract LegAnnotation annotation();

    @Nullable
    public abstract List<Closure> closures();

    @Nullable
    public abstract List<Incident> incidents();

    public abstract Builder toBuilder();
}
