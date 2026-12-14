package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MergingArea extends DirectionsJsonObject {
    public static final String TYPE_FROM_BOTH_SIDES = "from_both_sides";
    public static final String TYPE_FROM_LEFT = "from_left";
    public static final String TYPE_FROM_RIGHT = "from_right";

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract MergingArea build();

        @NonNull
        public abstract Builder type(@Nullable @Type String str);
    }

    @Retention(RetentionPolicy.CLASS)
    public @interface Type {
    }

    public static Builder builder() {
        return new C$AutoValue_MergingArea.Builder();
    }

    public static MergingArea fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (MergingArea) gsonBuilder.create().fromJson(str, MergingArea.class);
    }

    public static TypeAdapter<MergingArea> typeAdapter(Gson gson) {
        return new AutoValue_MergingArea.GsonTypeAdapter(gson);
    }

    public abstract Builder toBuilder();

    @Nullable
    @Type
    public abstract String type();
}
