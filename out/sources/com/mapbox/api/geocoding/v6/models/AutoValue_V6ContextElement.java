package com.mapbox.api.geocoding.v6.models;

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
final class AutoValue_V6ContextElement extends C$AutoValue_V6ContextElement {

    static final class GsonTypeAdapter extends TypeAdapter<V6ContextElement> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6ContextElement)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6ContextElement read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6ContextElement.Builder builder = new C$AutoValue_V6ContextElement.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("name")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.name(adapter.read2(jsonReader));
                    } else if (strNextName.equals("mapbox_id")) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.mapboxId(adapter2.read2(jsonReader));
                    } else {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                            builder.unrecognized((Map<String, SerializableJsonElement>) linkedHashMap);
                        }
                        linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6ContextElement v6ContextElement) throws IOException {
            if (v6ContextElement == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6ContextElement.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6ContextElement.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("mapbox_id");
            if (v6ContextElement.mapboxId() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6ContextElement.mapboxId());
            }
            jsonWriter.name("name");
            if (v6ContextElement.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6ContextElement.name());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6ContextElement(@Nullable final Map<String, SerializableJsonElement> map, @Nullable final String str, @Nullable final String str2) {
        new V6ContextElement(map, str, str2) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6ContextElement
            private final String mapboxId;
            private final String name;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6ContextElement$Builder */
            static class Builder extends V6ContextElement.Builder {
                private String mapboxId;
                private String name;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextElement.Builder
                V6ContextElement build() {
                    return new AutoValue_V6ContextElement(this.unrecognized, this.mapboxId, this.name);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextElement.Builder
                public V6ContextElement.Builder mapboxId(String str) {
                    this.mapboxId = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextElement.Builder
                public V6ContextElement.Builder name(String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6ContextElement.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6ContextElement.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                this.mapboxId = str;
                this.name = str2;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6ContextElement)) {
                    return false;
                }
                V6ContextElement v6ContextElement = (V6ContextElement) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6ContextElement.unrecognized()) : v6ContextElement.unrecognized() == null) {
                    String str3 = this.mapboxId;
                    if (str3 != null ? str3.equals(v6ContextElement.mapboxId()) : v6ContextElement.mapboxId() == null) {
                        String str4 = this.name;
                        if (str4 == null) {
                            if (v6ContextElement.name() == null) {
                                return true;
                            }
                        } else if (str4.equals(v6ContextElement.name())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str3 = this.mapboxId;
                int iHashCode2 = (iHashCode ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
                String str4 = this.name;
                return iHashCode2 ^ (str4 != null ? str4.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextElement
            @Nullable
            @SerializedName("mapbox_id")
            public String mapboxId() {
                return this.mapboxId;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextElement
            @Nullable
            @SerializedName("name")
            public String name() {
                return this.name;
            }

            public String toString() {
                return "V6ContextElement{unrecognized=" + this.unrecognized + ", mapboxId=" + this.mapboxId + ", name=" + this.name + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
