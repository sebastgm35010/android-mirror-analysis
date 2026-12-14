package com.mapbox.api.matching.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapMatchingResponse implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract MapMatchingResponse build();

        public abstract Builder code(@Nullable String str);

        public abstract Builder matchings(@Nullable List<MapMatchingMatching> list);

        public abstract Builder message(@Nullable String str);

        public abstract Builder tracepoints(@Nullable List<MapMatchingTracepoint> list);
    }

    public static Builder builder() {
        return new C$AutoValue_MapMatchingResponse.Builder();
    }

    public static MapMatchingResponse fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(MapMatchingAdapterFactory.create());
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (MapMatchingResponse) gsonBuilder.create().fromJson(str, MapMatchingResponse.class);
    }

    public static TypeAdapter<MapMatchingResponse> typeAdapter(Gson gson) {
        return new AutoValue_MapMatchingResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String code();

    @Nullable
    public abstract List<MapMatchingMatching> matchings();

    @Nullable
    public abstract String message();

    public abstract Builder toBuilder();

    @Nullable
    public abstract List<MapMatchingTracepoint> tracepoints();
}
