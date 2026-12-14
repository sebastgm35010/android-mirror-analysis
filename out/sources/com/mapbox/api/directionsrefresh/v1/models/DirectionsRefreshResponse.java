package com.mapbox.api.directionsrefresh.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directionsrefresh.v1.DirectionsRefreshAdapterFactory;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class DirectionsRefreshResponse extends DirectionsRefreshJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsRefreshJsonObject.Builder<Builder> {
        public abstract DirectionsRefreshResponse build();

        public abstract Builder code(String str);

        public abstract Builder message(String str);

        public abstract Builder route(DirectionsRouteRefresh directionsRouteRefresh);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_DirectionsRefreshResponse.Builder();
    }

    public static DirectionsRefreshResponse fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsRefreshAdapterFactory.create()).registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (DirectionsRefreshResponse) gsonBuilder.create().fromJson(str, DirectionsRefreshResponse.class);
    }

    public static TypeAdapter<DirectionsRefreshResponse> typeAdapter(Gson gson) {
        return new AutoValue_DirectionsRefreshResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String code();

    @Nullable
    public abstract String message();

    @Nullable
    public abstract DirectionsRouteRefresh route();
}
