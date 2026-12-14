package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_Junction extends C$AutoValue_Junction {

    static final class GsonTypeAdapter extends TypeAdapter<Junction> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(Junction)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public Junction read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            Junction.Builder builder = Junction.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("name".equals(strNextName)) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.name(adapter.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, Junction junction) throws IOException {
            if (junction == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (junction.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : junction.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("name");
            if (junction.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, junction.name());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_Junction(@Nullable Map<String, SerializableJsonElement> map, @Nullable String str) {
        new Junction(map, str) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_Junction
            private final String name;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_Junction$Builder */
            static class Builder extends Junction.Builder {
                private String name;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.Junction.Builder
                public Junction build() {
                    return new AutoValue_Junction(this.unrecognized, this.name);
                }

                @Override // com.mapbox.api.directions.v5.models.Junction.Builder
                public Junction.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                Junction.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(Junction junction) {
                    this.unrecognized = junction.unrecognized();
                    this.name = junction.name();
                }
            }

            {
                this.unrecognized = map;
                this.name = str;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Junction)) {
                    return false;
                }
                Junction junction = (Junction) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(junction.unrecognized()) : junction.unrecognized() == null) {
                    String str2 = this.name;
                    if (str2 == null) {
                        if (junction.name() == null) {
                            return true;
                        }
                    } else if (str2.equals(junction.name())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str2 = this.name;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.Junction
            @Nullable
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.directions.v5.models.Junction
            public Junction.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "Junction{unrecognized=" + this.unrecognized + ", name=" + this.name + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
