package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class BannerView extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        public abstract BannerView build();

        public abstract Builder components(List<BannerComponents> list);

        public abstract Builder modifier(@Nullable String str);

        public abstract Builder text(@NonNull String str);

        public abstract Builder type(@Nullable @StepManeuver.StepManeuverType String str);
    }

    public static Builder builder() {
        return new C$AutoValue_BannerView.Builder();
    }

    public static BannerView fromJson(String str) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        return (BannerView) gsonBuilder.create().fromJson(str, BannerView.class);
    }

    public static TypeAdapter<BannerView> typeAdapter(Gson gson) {
        return new AutoValue_BannerView.GsonTypeAdapter(gson);
    }

    @Nullable
    public abstract List<BannerComponents> components();

    @Nullable
    @ManeuverModifier.Type
    public abstract String modifier();

    @NonNull
    public abstract String text();

    public abstract Builder toBuilder();

    @Nullable
    @StepManeuver.StepManeuverType
    public abstract String type();
}
