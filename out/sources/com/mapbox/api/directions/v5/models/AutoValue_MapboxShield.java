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
final class AutoValue_MapboxShield extends C$AutoValue_MapboxShield {

    static final class GsonTypeAdapter extends TypeAdapter<MapboxShield> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapboxShield)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapboxShield read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapboxShield.Builder builder = MapboxShield.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "text_color":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.textColor(adapter.read2(jsonReader));
                            break;
                        case "base_url":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.baseUrl(adapter2.read2(jsonReader));
                            break;
                        case "display_ref":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.displayRef(adapter3.read2(jsonReader));
                            break;
                        default:
                            if (!"name".equals(strNextName)) {
                                if (linkedHashMap == null) {
                                    linkedHashMap = new LinkedHashMap();
                                    builder.unrecognized(linkedHashMap);
                                }
                                linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                break;
                            } else {
                                TypeAdapter<String> adapter4 = this.string_adapter;
                                if (adapter4 == null) {
                                    adapter4 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter4;
                                }
                                builder.name(adapter4.read2(jsonReader));
                                break;
                            }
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
        public void write(JsonWriter jsonWriter, MapboxShield mapboxShield) throws IOException {
            if (mapboxShield == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (mapboxShield.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : mapboxShield.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("base_url");
            if (mapboxShield.baseUrl() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, mapboxShield.baseUrl());
            }
            jsonWriter.name("name");
            if (mapboxShield.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, mapboxShield.name());
            }
            jsonWriter.name("text_color");
            if (mapboxShield.textColor() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, mapboxShield.textColor());
            }
            jsonWriter.name("display_ref");
            if (mapboxShield.displayRef() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, mapboxShield.displayRef());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapboxShield(@Nullable Map<String, SerializableJsonElement> map, String str, String str2, String str3, String str4) {
        new MapboxShield(map, str, str2, str3, str4) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_MapboxShield
            private final String baseUrl;
            private final String displayRef;
            private final String name;
            private final String textColor;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_MapboxShield$Builder */
            static class Builder extends MapboxShield.Builder {
                private String baseUrl;
                private String displayRef;
                private String name;
                private String textColor;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.MapboxShield.Builder
                public MapboxShield.Builder baseUrl(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null baseUrl");
                    }
                    this.baseUrl = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.MapboxShield.Builder
                public MapboxShield build() {
                    String str = "";
                    if (this.baseUrl == null) {
                        str = " baseUrl";
                    }
                    if (this.name == null) {
                        str = str + " name";
                    }
                    if (this.textColor == null) {
                        str = str + " textColor";
                    }
                    if (this.displayRef == null) {
                        str = str + " displayRef";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_MapboxShield(this.unrecognized, this.baseUrl, this.name, this.textColor, this.displayRef);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.MapboxShield.Builder
                public MapboxShield.Builder displayRef(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null displayRef");
                    }
                    this.displayRef = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.MapboxShield.Builder
                public MapboxShield.Builder name(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null name");
                    }
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.MapboxShield.Builder
                public MapboxShield.Builder textColor(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null textColor");
                    }
                    this.textColor = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                MapboxShield.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(MapboxShield mapboxShield) {
                    this.unrecognized = mapboxShield.unrecognized();
                    this.baseUrl = mapboxShield.baseUrl();
                    this.name = mapboxShield.name();
                    this.textColor = mapboxShield.textColor();
                    this.displayRef = mapboxShield.displayRef();
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null baseUrl");
                }
                this.baseUrl = str;
                if (str2 == null) {
                    throw new NullPointerException("Null name");
                }
                this.name = str2;
                if (str3 == null) {
                    throw new NullPointerException("Null textColor");
                }
                this.textColor = str3;
                if (str4 == null) {
                    throw new NullPointerException("Null displayRef");
                }
                this.displayRef = str4;
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxShield
            @SerializedName("base_url")
            public String baseUrl() {
                return this.baseUrl;
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxShield
            @SerializedName("display_ref")
            public String displayRef() {
                return this.displayRef;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapboxShield)) {
                    return false;
                }
                MapboxShield mapboxShield = (MapboxShield) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(mapboxShield.unrecognized()) : mapboxShield.unrecognized() == null) {
                    if (this.baseUrl.equals(mapboxShield.baseUrl()) && this.name.equals(mapboxShield.name()) && this.textColor.equals(mapboxShield.textColor()) && this.displayRef.equals(mapboxShield.displayRef())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                return (((((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.baseUrl.hashCode()) * 1000003) ^ this.name.hashCode()) * 1000003) ^ this.textColor.hashCode()) * 1000003) ^ this.displayRef.hashCode();
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxShield
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxShield
            @SerializedName("text_color")
            public String textColor() {
                return this.textColor;
            }

            @Override // com.mapbox.api.directions.v5.models.MapboxShield
            public MapboxShield.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MapboxShield{unrecognized=" + this.unrecognized + ", baseUrl=" + this.baseUrl + ", name=" + this.name + ", textColor=" + this.textColor + ", displayRef=" + this.displayRef + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
