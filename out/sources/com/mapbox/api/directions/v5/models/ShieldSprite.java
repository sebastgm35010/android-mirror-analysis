package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ShieldSprite extends DirectionsJsonObject implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract ShieldSprite build();

        @NonNull
        public abstract Builder spriteAttributes(@NonNull ShieldSpriteAttribute shieldSpriteAttribute);

        @NonNull
        public abstract Builder spriteName(@NonNull String str);
    }

    public static Builder builder() {
        return new C$AutoValue_ShieldSprite.Builder();
    }

    public static TypeAdapter<ShieldSprite> typeAdapter(Gson gson) {
        return new AutoValue_ShieldSprite.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract ShieldSpriteAttribute spriteAttributes();

    @NonNull
    public abstract String spriteName();

    public abstract Builder toBuilder();
}
