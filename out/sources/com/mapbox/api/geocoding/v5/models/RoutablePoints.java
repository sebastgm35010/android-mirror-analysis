package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class RoutablePoints {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract RoutablePoints build();

        public abstract Builder points(@Nullable List<RoutablePoint> list);
    }

    public static TypeAdapter<RoutablePoints> typeAdapter(Gson gson) {
        return new AutoValue_RoutablePoints.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName("points")
    public abstract List<RoutablePoint> points();

    public abstract Builder toBuilder();
}
