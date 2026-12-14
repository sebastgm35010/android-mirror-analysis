package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_ShieldSprites extends C$AutoValue_ShieldSprites {

    static final class GsonTypeAdapter extends TypeAdapter<ShieldSprites> {
        private final Gson gson;
        private volatile TypeAdapter<List<ShieldSprite>> list__shieldSprite_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(ShieldSprites)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public ShieldSprites read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            ShieldSprites.Builder builder = ShieldSprites.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("sprites".equals(strNextName)) {
                        TypeAdapter<List<ShieldSprite>> adapter = this.list__shieldSprite_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, ShieldSprite.class));
                            this.list__shieldSprite_adapter = adapter;
                        }
                        builder.sprites(adapter.read2(jsonReader));
                    } else {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                            builder.unrecognized(linkedHashMap);
                        }
                        linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, ShieldSprites shieldSprites) throws IOException {
            if (shieldSprites == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (shieldSprites.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : shieldSprites.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("sprites");
            if (shieldSprites.sprites() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<ShieldSprite>> adapter = this.list__shieldSprite_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, ShieldSprite.class));
                    this.list__shieldSprite_adapter = adapter;
                }
                adapter.write(jsonWriter, shieldSprites.sprites());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_ShieldSprites(@Nullable Map<String, SerializableJsonElement> map, List<ShieldSprite> list) {
        new ShieldSprites(map, list) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_ShieldSprites
            private final List<ShieldSprite> sprites;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_ShieldSprites$Builder */
            static class Builder extends ShieldSprites.Builder {
                private List<ShieldSprite> sprites;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.ShieldSprites.Builder
                public ShieldSprites build() {
                    String str = "";
                    if (this.sprites == null) {
                        str = " sprites";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_ShieldSprites(this.unrecognized, this.sprites);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSprites.Builder
                public ShieldSprites.Builder sprites(List<ShieldSprite> list) {
                    if (list == null) {
                        throw new NullPointerException("Null sprites");
                    }
                    this.sprites = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                ShieldSprites.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(ShieldSprites shieldSprites) {
                    this.unrecognized = shieldSprites.unrecognized();
                    this.sprites = shieldSprites.sprites();
                }
            }

            {
                this.unrecognized = map;
                if (list == null) {
                    throw new NullPointerException("Null sprites");
                }
                this.sprites = list;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ShieldSprites)) {
                    return false;
                }
                ShieldSprites shieldSprites = (ShieldSprites) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(shieldSprites.unrecognized()) : shieldSprites.unrecognized() == null) {
                    if (this.sprites.equals(shieldSprites.sprites())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                return (((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.sprites.hashCode();
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSprites
            @NonNull
            public List<ShieldSprite> sprites() {
                return this.sprites;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSprites
            public ShieldSprites.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "ShieldSprites{unrecognized=" + this.unrecognized + ", sprites=" + this.sprites + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
