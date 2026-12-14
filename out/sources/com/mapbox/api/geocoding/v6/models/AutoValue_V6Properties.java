package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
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
final class AutoValue_V6Properties extends C$AutoValue_V6Properties {

    static final class GsonTypeAdapter extends TypeAdapter<V6Properties> {
        private final Gson gson;
        private volatile TypeAdapter<List<Double>> list__double_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;
        private volatile TypeAdapter<V6Context> v6Context_adapter;
        private volatile TypeAdapter<V6Coordinates> v6Coordinates_adapter;
        private volatile TypeAdapter<V6MatchCode> v6MatchCode_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6Properties)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6Properties read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6Properties.Builder builder = new C$AutoValue_V6Properties.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "place_formatted":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.placeFormatted(adapter.read2(jsonReader));
                            break;
                        case "name_preferred":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.namePreferred(adapter2.read2(jsonReader));
                            break;
                        case "bbox":
                            TypeAdapter<List<Double>> adapter3 = this.list__double_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                                this.list__double_adapter = adapter3;
                            }
                            builder.bbox(adapter3.read2(jsonReader));
                            break;
                        case "name":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.name(adapter4.read2(jsonReader));
                            break;
                        case "full_address":
                            TypeAdapter<String> adapter5 = this.string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter5;
                            }
                            builder.fullAddress(adapter5.read2(jsonReader));
                            break;
                        case "context":
                            TypeAdapter<V6Context> adapter6 = this.v6Context_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(V6Context.class);
                                this.v6Context_adapter = adapter6;
                            }
                            builder.context(adapter6.read2(jsonReader));
                            break;
                        case "feature_type":
                            TypeAdapter<String> adapter7 = this.string_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter7;
                            }
                            builder.featureType(adapter7.read2(jsonReader));
                            break;
                        case "mapbox_id":
                            TypeAdapter<String> adapter8 = this.string_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter8;
                            }
                            builder.mapboxId(adapter8.read2(jsonReader));
                            break;
                        case "match_code":
                            TypeAdapter<V6MatchCode> adapter9 = this.v6MatchCode_adapter;
                            if (adapter9 == null) {
                                adapter9 = this.gson.getAdapter(V6MatchCode.class);
                                this.v6MatchCode_adapter = adapter9;
                            }
                            builder.matchCode(adapter9.read2(jsonReader));
                            break;
                        case "coordinates":
                            TypeAdapter<V6Coordinates> adapter10 = this.v6Coordinates_adapter;
                            if (adapter10 == null) {
                                adapter10 = this.gson.getAdapter(V6Coordinates.class);
                                this.v6Coordinates_adapter = adapter10;
                            }
                            builder.coordinates(adapter10.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, V6Properties v6Properties) throws IOException {
            if (v6Properties == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6Properties.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6Properties.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("mapbox_id");
            if (v6Properties.mapboxId() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6Properties.mapboxId());
            }
            jsonWriter.name("feature_type");
            if (v6Properties.featureType() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6Properties.featureType());
            }
            jsonWriter.name("name");
            if (v6Properties.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6Properties.name());
            }
            jsonWriter.name("name_preferred");
            if (v6Properties.namePreferred() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6Properties.namePreferred());
            }
            jsonWriter.name("place_formatted");
            if (v6Properties.placeFormatted() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, v6Properties.placeFormatted());
            }
            jsonWriter.name("full_address");
            if (v6Properties.fullAddress() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, v6Properties.fullAddress());
            }
            jsonWriter.name("context");
            if (v6Properties.context() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6Context> adapter7 = this.v6Context_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(V6Context.class);
                    this.v6Context_adapter = adapter7;
                }
                adapter7.write(jsonWriter, v6Properties.context());
            }
            jsonWriter.name("coordinates");
            if (v6Properties.coordinates() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6Coordinates> adapter8 = this.v6Coordinates_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(V6Coordinates.class);
                    this.v6Coordinates_adapter = adapter8;
                }
                adapter8.write(jsonWriter, v6Properties.coordinates());
            }
            jsonWriter.name("bbox");
            if (v6Properties.bbox() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter9 = this.list__double_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter9;
                }
                adapter9.write(jsonWriter, v6Properties.bbox());
            }
            jsonWriter.name("match_code");
            if (v6Properties.matchCode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6MatchCode> adapter10 = this.v6MatchCode_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(V6MatchCode.class);
                    this.v6MatchCode_adapter = adapter10;
                }
                adapter10.write(jsonWriter, v6Properties.matchCode());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6Properties(@Nullable final Map<String, SerializableJsonElement> map, final String str, final String str2, @Nullable final String str3, @Nullable final String str4, @Nullable final String str5, @Nullable final String str6, @Nullable final V6Context v6Context, @Nullable final V6Coordinates v6Coordinates, @Nullable final List<Double> list, @Nullable final V6MatchCode v6MatchCode) {
        new V6Properties(map, str, str2, str3, str4, str5, str6, v6Context, v6Coordinates, list, v6MatchCode) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Properties
            private final List<Double> bbox;
            private final V6Context context;
            private final V6Coordinates coordinates;
            private final String featureType;
            private final String fullAddress;
            private final String mapboxId;
            private final V6MatchCode matchCode;
            private final String name;
            private final String namePreferred;
            private final String placeFormatted;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Properties$Builder */
            static class Builder extends V6Properties.Builder {
                private List<Double> bbox;
                private V6Context context;
                private V6Coordinates coordinates;
                private String featureType;
                private String fullAddress;
                private String mapboxId;
                private V6MatchCode matchCode;
                private String name;
                private String namePreferred;
                private String placeFormatted;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder bbox(List<Double> list) {
                    this.bbox = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties build() {
                    String str = "";
                    if (this.mapboxId == null) {
                        str = " mapboxId";
                    }
                    if (this.featureType == null) {
                        str = str + " featureType";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_V6Properties(this.unrecognized, this.mapboxId, this.featureType, this.name, this.namePreferred, this.placeFormatted, this.fullAddress, this.context, this.coordinates, this.bbox, this.matchCode);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder context(V6Context v6Context) {
                    this.context = v6Context;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder coordinates(V6Coordinates v6Coordinates) {
                    this.coordinates = v6Coordinates;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder featureType(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null featureType");
                    }
                    this.featureType = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder fullAddress(String str) {
                    this.fullAddress = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder mapboxId(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null mapboxId");
                    }
                    this.mapboxId = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder matchCode(V6MatchCode v6MatchCode) {
                    this.matchCode = v6MatchCode;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder name(String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder namePreferred(String str) {
                    this.namePreferred = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Properties.Builder
                V6Properties.Builder placeFormatted(String str) {
                    this.placeFormatted = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6Properties.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6Properties.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null mapboxId");
                }
                this.mapboxId = str;
                if (str2 == null) {
                    throw new NullPointerException("Null featureType");
                }
                this.featureType = str2;
                this.name = str3;
                this.namePreferred = str4;
                this.placeFormatted = str5;
                this.fullAddress = str6;
                this.context = v6Context;
                this.coordinates = v6Coordinates;
                this.bbox = list;
                this.matchCode = v6MatchCode;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("bbox")
            List<Double> bbox() {
                return this.bbox;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("context")
            public V6Context context() {
                return this.context;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("coordinates")
            public V6Coordinates coordinates() {
                return this.coordinates;
            }

            public boolean equals(Object obj) {
                String str7;
                String str8;
                String str9;
                String str10;
                V6Context v6Context2;
                V6Coordinates v6Coordinates2;
                List<Double> list2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6Properties)) {
                    return false;
                }
                V6Properties v6Properties = (V6Properties) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6Properties.unrecognized()) : v6Properties.unrecognized() == null) {
                    if (this.mapboxId.equals(v6Properties.mapboxId()) && this.featureType.equals(v6Properties.featureType()) && ((str7 = this.name) != null ? str7.equals(v6Properties.name()) : v6Properties.name() == null) && ((str8 = this.namePreferred) != null ? str8.equals(v6Properties.namePreferred()) : v6Properties.namePreferred() == null) && ((str9 = this.placeFormatted) != null ? str9.equals(v6Properties.placeFormatted()) : v6Properties.placeFormatted() == null) && ((str10 = this.fullAddress) != null ? str10.equals(v6Properties.fullAddress()) : v6Properties.fullAddress() == null) && ((v6Context2 = this.context) != null ? v6Context2.equals(v6Properties.context()) : v6Properties.context() == null) && ((v6Coordinates2 = this.coordinates) != null ? v6Coordinates2.equals(v6Properties.coordinates()) : v6Properties.coordinates() == null) && ((list2 = this.bbox) != null ? list2.equals(v6Properties.bbox()) : v6Properties.bbox() == null)) {
                        V6MatchCode v6MatchCode2 = this.matchCode;
                        if (v6MatchCode2 == null) {
                            if (v6Properties.matchCode() == null) {
                                return true;
                            }
                        } else if (v6MatchCode2.equals(v6Properties.matchCode())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @NonNull
            @SerializedName("feature_type")
            @V6FeatureType.FeatureType
            public String featureType() {
                return this.featureType;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("full_address")
            public String fullAddress() {
                return this.fullAddress;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.mapboxId.hashCode()) * 1000003) ^ this.featureType.hashCode()) * 1000003;
                String str7 = this.name;
                int iHashCode2 = (iHashCode ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
                String str8 = this.namePreferred;
                int iHashCode3 = (iHashCode2 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
                String str9 = this.placeFormatted;
                int iHashCode4 = (iHashCode3 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                String str10 = this.fullAddress;
                int iHashCode5 = (iHashCode4 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                V6Context v6Context2 = this.context;
                int iHashCode6 = (iHashCode5 ^ (v6Context2 == null ? 0 : v6Context2.hashCode())) * 1000003;
                V6Coordinates v6Coordinates2 = this.coordinates;
                int iHashCode7 = (iHashCode6 ^ (v6Coordinates2 == null ? 0 : v6Coordinates2.hashCode())) * 1000003;
                List<Double> list2 = this.bbox;
                int iHashCode8 = (iHashCode7 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
                V6MatchCode v6MatchCode2 = this.matchCode;
                return iHashCode8 ^ (v6MatchCode2 != null ? v6MatchCode2.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @NonNull
            @SerializedName("mapbox_id")
            public String mapboxId() {
                return this.mapboxId;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("match_code")
            public V6MatchCode matchCode() {
                return this.matchCode;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("name")
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("name_preferred")
            public String namePreferred() {
                return this.namePreferred;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Properties
            @Nullable
            @SerializedName("place_formatted")
            public String placeFormatted() {
                return this.placeFormatted;
            }

            public String toString() {
                return "V6Properties{unrecognized=" + this.unrecognized + ", mapboxId=" + this.mapboxId + ", featureType=" + this.featureType + ", name=" + this.name + ", namePreferred=" + this.namePreferred + ", placeFormatted=" + this.placeFormatted + ", fullAddress=" + this.fullAddress + ", context=" + this.context + ", coordinates=" + this.coordinates + ", bbox=" + this.bbox + ", matchCode=" + this.matchCode + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
