package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class Bearing extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract Builder angle(double d7);

        @NonNull
        public abstract Bearing build();

        @NonNull
        public abstract Builder degrees(double d7);
    }

    public static Builder builder() {
        return new AutoValue_Bearing.Builder().angle(45.0d).degrees(90.0d);
    }

    public abstract double angle();

    public abstract double degrees();

    @NonNull
    public abstract Builder toBuilder();
}
