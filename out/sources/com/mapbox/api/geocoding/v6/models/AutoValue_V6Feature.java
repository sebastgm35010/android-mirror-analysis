package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.geojson.Geometry;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6Feature extends C$AutoValue_V6Feature {

    static final class GsonTypeAdapter extends TypeAdapter<V6Feature> {
        private volatile TypeAdapter<Geometry> geometry_adapter;
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;
        private volatile TypeAdapter<V6Properties> v6Properties_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6Feature)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6Feature read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6Feature.Builder builder = new C$AutoValue_V6Feature.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "properties":
                            TypeAdapter<V6Properties> adapter = this.v6Properties_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(V6Properties.class);
                                this.v6Properties_adapter = adapter;
                            }
                            builder.properties(adapter.read2(jsonReader));
                            break;
                        case "id":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.id(adapter2.read2(jsonReader));
                            break;
                        case "type":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.type(adapter3.read2(jsonReader));
                            break;
                        case "geometry":
                            TypeAdapter<Geometry> adapter4 = this.geometry_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(Geometry.class);
                                this.geometry_adapter = adapter4;
                            }
                            builder.geometry(adapter4.read2(jsonReader));
                            break;
                        default:
                            if (linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap();
                                builder.unrecognized((Map<String, SerializableJsonElement>) linkedHashMap);
                            }
                            linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                            break;
                    }
                } else {
                    jsonReader.nextNull();
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6Feature v6Feature) throws IOException {
            if (v6Feature == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6Feature.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6Feature.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("id");
            if (v6Feature.id() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6Feature.id());
            }
            jsonWriter.name("type");
            if (v6Feature.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6Feature.type());
            }
            jsonWriter.name("geometry");
            if (v6Feature.geometry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Geometry> adapter3 = this.geometry_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Geometry.class);
                    this.geometry_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6Feature.geometry());
            }
            jsonWriter.name("properties");
            if (v6Feature.properties() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6Properties> adapter4 = this.v6Properties_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(V6Properties.class);
                    this.v6Properties_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6Feature.properties());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6Feature(@Nullable final Map<String, SerializableJsonElement> map, final String str, final String str2, final Geometry geometry, final V6Properties v6Properties) {
        new V6Feature(map, str, str2, geometry, v6Properties) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Feature
            private final Geometry geometry;
            private final String id;
            private final V6Properties properties;
            private final String type;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Feature$Builder */
            static class Builder extends V6Feature.Builder {
                private Geometry geometry;
                private String id;
                private V6Properties properties;
                private String type;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Feature.Builder
                V6Feature build() {
                    String str = "";
                    if (this.id == null) {
                        str = " id";
                    }
                    if (this.type == null) {
                        str = str + " type";
                    }
                    if (this.geometry == null) {
                        str = str + " geometry";
                    }
                    if (this.properties == null) {
                        str = str + " properties";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_V6Feature(this.unrecognized, this.id, this.type, this.geometry, this.properties);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Feature.Builder
                V6Feature.Builder geometry(Geometry geometry) {
                    if (geometry == null) {
                        throw new NullPointerException("Null geometry");
                    }
                    this.geometry = geometry;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Feature.Builder
                V6Feature.Builder id(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null id");
                    }
                    this.id = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Feature.Builder
                V6Feature.Builder properties(V6Properties v6Properties) {
                    if (v6Properties == null) {
                        throw new NullPointerException("Null properties");
                    }
                    this.properties = v6Properties;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Feature.Builder
                V6Feature.Builder type(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null type");
                    }
                    this.type = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6Feature.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6Feature.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null id");
                }
                this.id = str;
                if (str2 == null) {
                    throw new NullPointerException("Null type");
                }
                this.type = str2;
                if (geometry == null) {
                    throw new NullPointerException("Null geometry");
                }
                this.geometry = geometry;
                if (v6Properties == null) {
                    throw new NullPointerException("Null properties");
                }
                this.properties = v6Properties;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6Feature)) {
                    return false;
                }
                V6Feature v6Feature = (V6Feature) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6Feature.unrecognized()) : v6Feature.unrecognized() == null) {
                    if (this.id.equals(v6Feature.id()) && this.type.equals(v6Feature.type()) && this.geometry.equals(v6Feature.geometry()) && this.properties.equals(v6Feature.properties())) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Feature
            @NonNull
            @SerializedName("geometry")
            public Geometry geometry() {
                return this.geometry;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                return (((((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.id.hashCode()) * 1000003) ^ this.type.hashCode()) * 1000003) ^ this.geometry.hashCode()) * 1000003) ^ this.properties.hashCode();
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Feature
            @NonNull
            @SerializedName("id")
            public String id() {
                return this.id;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Feature
            @NonNull
            @SerializedName("properties")
            public V6Properties properties() {
                return this.properties;
            }

            public String toString() {
                return "V6Feature{unrecognized=" + this.unrecognized + ", id=" + this.id + ", type=" + this.type + ", geometry=" + this.geometry + ", properties=" + this.properties + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Feature
            @NonNull
            @SerializedName("type")
            public String type() {
                return this.type;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
