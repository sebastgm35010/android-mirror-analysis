package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class ShieldSprites extends DirectionsJsonObject implements Serializable {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        @NonNull
        public abstract ShieldSprites build();

        @NonNull
        public abstract Builder sprites(@NonNull List<ShieldSprite> list);
    }

    public static Builder builder() {
        return new C$AutoValue_ShieldSprites.Builder();
    }

    @NonNull
    public static ShieldSprites fromJson(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        JsonObject jsonObject = (JsonObject) new GsonBuilder().create().fromJson(str, JsonObject.class);
        Iterator<Map.Entry<String, JsonElement>> it = jsonObject.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            arrayList.add(ShieldSprite.builder().spriteName(key).spriteAttributes(ShieldSpriteAttribute.fromJson(jsonObject.get(key).toString())).build());
        }
        return builder().sprites(arrayList).build();
    }

    public static TypeAdapter<ShieldSprites> typeAdapter(Gson gson) {
        return new AutoValue_ShieldSprites.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract List<ShieldSprite> sprites();

    public abstract Builder toBuilder();

    @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
    @NonNull
    public String toJson() {
        JsonParser jsonParser = new JsonParser();
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        for (ShieldSprite shieldSprite : sprites()) {
            jsonObject.add(shieldSprite.spriteName(), jsonParser.parse(shieldSprite.spriteAttributes().toJson()));
        }
        return gson.toJson((JsonElement) jsonObject);
    }
}
