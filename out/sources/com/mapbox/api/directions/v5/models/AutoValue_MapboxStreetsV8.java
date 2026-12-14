package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapboxStreetsV8 extends C$AutoValue_MapboxStreetsV8 {

    static final class GsonTypeAdapter extends TypeAdapter<MapboxStreetsV8> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapboxStreetsV8)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapboxStreetsV8 read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapboxStreetsV8.Builder builder = MapboxStreetsV8.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("class")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.roadClass(adapter.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, MapboxStreetsV8 mapboxStreetsV8) throws IOException {
            if (mapboxStreetsV8 == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (mapboxStreetsV8.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : mapboxStreetsV8.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("class");
            if (mapboxStreetsV8.roadClass() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, mapboxStreetsV8.roadClass());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapboxStreetsV8(@Nullable Map<String, SerializableJsonElement> map, @Nullable String str) {
        new MapboxStreetsV8(map, str) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_MapboxStreetsV8
            private final String roadClass;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_MapboxStreetsV8$Builder */
            static class Builder extends MapboxStreetsV8.Builder {
                private String roadClass;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.MapboxStreetsV8.Builder
                public MapboxStreetsV8 build() {
                    return new AutoValue_MapboxStreetsV8(this.unrecognized, this.roadClass);
                }

                @Override // com.mapbox.api.directions.v5.models.MapboxStreetsV8.Builder
                public MapboxStreetsV8.Builder roadClass(@Nullable String str) {
                    this.roadClass = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                MapboxStreetsV8.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(MapboxStreetsV8 mapboxStreetsV8) {
                    this.unrecognized = mapboxStreetsV8.unrecognized();
                    this.roadClass = mapboxStreetsV8.roadClass();
                }
            }

            {
                this.unrecognized = map;
                this.roadClass = str;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapboxStreetsV8)) {
                    return false;
                }
                MapboxStreetsV8 mapboxStreetsV8 = (MapboxStreetsV8) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(mapboxStreetsV8.unrecognized()) : mapboxStreetsV8.unrecognized() == null) {
                    String str2 = this.roadClass;
                    if (str2 == null) {
                        if (mapboxStreetsV8.roadClass() == null) {
                            return true;
                        }
                    } else if (str2.equals(mapboxStreetsV8.roadClass())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str2 = this.roadClass;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxStreetsV8
            @Nullable
            @SerializedName("class")
            public String roadClass() {
                return this.roadClass;
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxStreetsV8
            public MapboxStreetsV8.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MapboxStreetsV8{unrecognized=" + this.unrecognized + ", roadClass=" + this.roadClass + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
