package com.mapbox.api.matrix.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MatrixResponse implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract MatrixResponse build();

        public abstract Builder code(@NonNull String str);

        public abstract Builder destinations(@Nullable List<DirectionsWaypoint> list);

        public abstract Builder distances(@Nullable List<Double[]> list);

        public abstract Builder durations(@Nullable List<Double[]> list);

        public abstract Builder sources(@Nullable List<DirectionsWaypoint> list);
    }

    public static Builder builder() {
        return new C$AutoValue_MatrixResponse.Builder();
    }

    public static TypeAdapter<MatrixResponse> typeAdapter(Gson gson) {
        return new AutoValue_MatrixResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String code();

    @Nullable
    public abstract List<DirectionsWaypoint> destinations();

    @Nullable
    public abstract List<Double[]> distances();

    @Nullable
    public abstract List<Double[]> durations();

    @Nullable
    public abstract List<DirectionsWaypoint> sources();

    public abstract Builder toBuilder();
}
