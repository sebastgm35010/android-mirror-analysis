package com.mapbox.api.optimization.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class OptimizationResponse implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract OptimizationResponse build();

        public abstract Builder code(@Nullable String str);

        public abstract Builder trips(@Nullable List<DirectionsRoute> list);

        public abstract Builder waypoints(@Nullable List<OptimizationWaypoint> list);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_OptimizationResponse.Builder();
    }

    public static TypeAdapter<OptimizationResponse> typeAdapter(Gson gson) {
        return new AutoValue_OptimizationResponse.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String code();

    public abstract Builder toBuilder();

    @Nullable
    public abstract List<DirectionsRoute> trips();

    @Nullable
    public abstract List<OptimizationWaypoint> waypoints();
}
