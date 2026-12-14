package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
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
final class AutoValue_RestStop extends C$AutoValue_RestStop {

    static final class GsonTypeAdapter extends TypeAdapter<RestStop> {
        private final Gson gson;
        private volatile TypeAdapter<List<Amenity>> list__amenity_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RestStop)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RestStop read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            RestStop.Builder builder = RestStop.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("guidemap")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.guideMap(adapter.read2(jsonReader));
                    } else if ("type".equals(strNextName)) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.type(adapter2.read2(jsonReader));
                    } else if ("name".equals(strNextName)) {
                        TypeAdapter<String> adapter3 = this.string_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter3;
                        }
                        builder.name(adapter3.read2(jsonReader));
                    } else if ("amenities".equals(strNextName)) {
                        TypeAdapter<List<Amenity>> adapter4 = this.list__amenity_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Amenity.class));
                            this.list__amenity_adapter = adapter4;
                        }
                        builder.amenities(adapter4.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, RestStop restStop) throws IOException {
            if (restStop == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (restStop.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : restStop.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("type");
            if (restStop.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, restStop.type());
            }
            jsonWriter.name("name");
            if (restStop.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, restStop.name());
            }
            jsonWriter.name("amenities");
            if (restStop.amenities() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Amenity>> adapter3 = this.list__amenity_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Amenity.class));
                    this.list__amenity_adapter = adapter3;
                }
                adapter3.write(jsonWriter, restStop.amenities());
            }
            jsonWriter.name("guidemap");
            if (restStop.guideMap() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, restStop.guideMap());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RestStop(@Nullable Map<String, SerializableJsonElement> map, @Nullable String str, @Nullable String str2, @Nullable List<Amenity> list, @Nullable String str3) {
        new RestStop(map, str, str2, list, str3) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_RestStop
            private final List<Amenity> amenities;
            private final String guideMap;
            private final String name;
            private final String type;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_RestStop$Builder */
            static class Builder extends RestStop.Builder {
                private List<Amenity> amenities;
                private String guideMap;
                private String name;
                private String type;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.RestStop.Builder
                public RestStop.Builder amenities(@Nullable List<Amenity> list) {
                    this.amenities = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RestStop.Builder
                public RestStop build() {
                    return new AutoValue_RestStop(this.unrecognized, this.type, this.name, this.amenities, this.guideMap);
                }

                @Override // com.mapbox.api.directions.v5.models.RestStop.Builder
                public RestStop.Builder guideMap(@Nullable String str) {
                    this.guideMap = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RestStop.Builder
                public RestStop.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RestStop.Builder
                public RestStop.Builder type(@Nullable String str) {
                    this.type = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                RestStop.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(RestStop restStop) {
                    this.unrecognized = restStop.unrecognized();
                    this.type = restStop.type();
                    this.name = restStop.name();
                    this.amenities = restStop.amenities();
                    this.guideMap = restStop.guideMap();
                }
            }

            {
                this.unrecognized = map;
                this.type = str;
                this.name = str2;
                this.amenities = list;
                this.guideMap = str3;
            }

            @Override // com.mapbox.api.directions.v5.models.RestStop
            @Nullable
            public List<Amenity> amenities() {
                return this.amenities;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RestStop)) {
                    return false;
                }
                RestStop restStop = (RestStop) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(restStop.unrecognized()) : restStop.unrecognized() == null) {
                    String str4 = this.type;
                    if (str4 != null ? str4.equals(restStop.type()) : restStop.type() == null) {
                        String str5 = this.name;
                        if (str5 != null ? str5.equals(restStop.name()) : restStop.name() == null) {
                            List<Amenity> list2 = this.amenities;
                            if (list2 != null ? list2.equals(restStop.amenities()) : restStop.amenities() == null) {
                                String str6 = this.guideMap;
                                if (str6 == null) {
                                    if (restStop.guideMap() == null) {
                                        return true;
                                    }
                                } else if (str6.equals(restStop.guideMap())) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.RestStop
            @Nullable
            @SerializedName("guidemap")
            public String guideMap() {
                return this.guideMap;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str4 = this.type;
                int iHashCode2 = (iHashCode ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
                String str5 = this.name;
                int iHashCode3 = (iHashCode2 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
                List<Amenity> list2 = this.amenities;
                int iHashCode4 = (iHashCode3 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
                String str6 = this.guideMap;
                return iHashCode4 ^ (str6 != null ? str6.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.RestStop
            @Nullable
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.directions.v5.models.RestStop
            public RestStop.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RestStop{unrecognized=" + this.unrecognized + ", type=" + this.type + ", name=" + this.name + ", amenities=" + this.amenities + ", guideMap=" + this.guideMap + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.RestStop
            @Nullable
            public String type() {
                return this.type;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
