package com.mapbox.api.matching.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapMatchingError implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract MapMatchingError build();

        public abstract Builder code(String str);

        public abstract Builder message(String str);
    }

    public static Builder builder() {
        return new C$AutoValue_MapMatchingError.Builder();
    }

    public static TypeAdapter<MapMatchingError> typeAdapter(Gson gson) {
        return new AutoValue_MapMatchingError.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract String code();

    @Nullable
    public abstract String message();
}
