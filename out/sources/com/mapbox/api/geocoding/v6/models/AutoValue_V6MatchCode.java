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
final class AutoValue_V6MatchCode extends C$AutoValue_V6MatchCode {

    static final class GsonTypeAdapter extends TypeAdapter<V6MatchCode> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6MatchCode)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6MatchCode read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6MatchCode.Builder builder = new C$AutoValue_V6MatchCode.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "region":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.region(adapter.read2(jsonReader));
                            break;
                        case "street":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.street(adapter2.read2(jsonReader));
                            break;
                        case "place":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.place(adapter3.read2(jsonReader));
                            break;
                        case "address_number":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.addressNumber(adapter4.read2(jsonReader));
                            break;
                        case "postcode":
                            TypeAdapter<String> adapter5 = this.string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter5;
                            }
                            builder.postcode(adapter5.read2(jsonReader));
                            break;
                        case "confidence":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.confidence(adapter6.read2(jsonReader));
                            break;
                        case "country":
                            TypeAdapter<String> adapter7 = this.string_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter7;
                            }
                            builder.country(adapter7.read2(jsonReader));
                            break;
                        case "locality":
                            TypeAdapter<String> adapter8 = this.string_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter8;
                            }
                            builder.locality(adapter8.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, V6MatchCode v6MatchCode) throws IOException {
            if (v6MatchCode == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6MatchCode.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6MatchCode.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("address_number");
            if (v6MatchCode.addressNumber() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6MatchCode.addressNumber());
            }
            jsonWriter.name(V6FeatureType.STREET);
            if (v6MatchCode.street() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6MatchCode.street());
            }
            jsonWriter.name("locality");
            if (v6MatchCode.locality() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6MatchCode.locality());
            }
            jsonWriter.name("place");
            if (v6MatchCode.place() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6MatchCode.place());
            }
            jsonWriter.name("postcode");
            if (v6MatchCode.postcode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, v6MatchCode.postcode());
            }
            jsonWriter.name("region");
            if (v6MatchCode.region() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, v6MatchCode.region());
            }
            jsonWriter.name("country");
            if (v6MatchCode.country() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, v6MatchCode.country());
            }
            jsonWriter.name("confidence");
            if (v6MatchCode.confidence() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, v6MatchCode.confidence());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6MatchCode(@Nullable final Map<String, SerializableJsonElement> map, @Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final String str4, @Nullable final String str5, @Nullable final String str6, @Nullable final String str7, @Nullable final String str8) {
        new V6MatchCode(map, str, str2, str3, str4, str5, str6, str7, str8) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6MatchCode
            private final String addressNumber;
            private final String confidence;
            private final String country;
            private final String locality;
            private final String place;
            private final String postcode;
            private final String region;
            private final String street;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6MatchCode$Builder */
            static class Builder extends V6MatchCode.Builder {
                private String addressNumber;
                private String confidence;
                private String country;
                private String locality;
                private String place;
                private String postcode;
                private String region;
                private String street;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder addressNumber(String str) {
                    this.addressNumber = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode build() {
                    return new AutoValue_V6MatchCode(this.unrecognized, this.addressNumber, this.street, this.locality, this.place, this.postcode, this.region, this.country, this.confidence);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder confidence(String str) {
                    this.confidence = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder country(String str) {
                    this.country = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder locality(String str) {
                    this.locality = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder place(String str) {
                    this.place = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder postcode(String str) {
                    this.postcode = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder region(String str) {
                    this.region = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode.Builder
                V6MatchCode.Builder street(String str) {
                    this.street = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6MatchCode.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6MatchCode.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                this.addressNumber = str;
                this.street = str2;
                this.locality = str3;
                this.place = str4;
                this.postcode = str5;
                this.region = str6;
                this.country = str7;
                this.confidence = str8;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("address_number")
            public String addressNumber() {
                return this.addressNumber;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("confidence")
            public String confidence() {
                return this.confidence;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("country")
            public String country() {
                return this.country;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6MatchCode)) {
                    return false;
                }
                V6MatchCode v6MatchCode = (V6MatchCode) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6MatchCode.unrecognized()) : v6MatchCode.unrecognized() == null) {
                    String str9 = this.addressNumber;
                    if (str9 != null ? str9.equals(v6MatchCode.addressNumber()) : v6MatchCode.addressNumber() == null) {
                        String str10 = this.street;
                        if (str10 != null ? str10.equals(v6MatchCode.street()) : v6MatchCode.street() == null) {
                            String str11 = this.locality;
                            if (str11 != null ? str11.equals(v6MatchCode.locality()) : v6MatchCode.locality() == null) {
                                String str12 = this.place;
                                if (str12 != null ? str12.equals(v6MatchCode.place()) : v6MatchCode.place() == null) {
                                    String str13 = this.postcode;
                                    if (str13 != null ? str13.equals(v6MatchCode.postcode()) : v6MatchCode.postcode() == null) {
                                        String str14 = this.region;
                                        if (str14 != null ? str14.equals(v6MatchCode.region()) : v6MatchCode.region() == null) {
                                            String str15 = this.country;
                                            if (str15 != null ? str15.equals(v6MatchCode.country()) : v6MatchCode.country() == null) {
                                                String str16 = this.confidence;
                                                if (str16 == null) {
                                                    if (v6MatchCode.confidence() == null) {
                                                        return true;
                                                    }
                                                } else if (str16.equals(v6MatchCode.confidence())) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str9 = this.addressNumber;
                int iHashCode2 = (iHashCode ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                String str10 = this.street;
                int iHashCode3 = (iHashCode2 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                String str11 = this.locality;
                int iHashCode4 = (iHashCode3 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
                String str12 = this.place;
                int iHashCode5 = (iHashCode4 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
                String str13 = this.postcode;
                int iHashCode6 = (iHashCode5 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
                String str14 = this.region;
                int iHashCode7 = (iHashCode6 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
                String str15 = this.country;
                int iHashCode8 = (iHashCode7 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
                String str16 = this.confidence;
                return iHashCode8 ^ (str16 != null ? str16.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("locality")
            public String locality() {
                return this.locality;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("place")
            public String place() {
                return this.place;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("postcode")
            public String postcode() {
                return this.postcode;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName("region")
            public String region() {
                return this.region;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6MatchCode
            @Nullable
            @SerializedName(V6FeatureType.STREET)
            public String street() {
                return this.street;
            }

            public String toString() {
                return "V6MatchCode{unrecognized=" + this.unrecognized + ", addressNumber=" + this.addressNumber + ", street=" + this.street + ", locality=" + this.locality + ", place=" + this.place + ", postcode=" + this.postcode + ", region=" + this.region + ", country=" + this.country + ", confidence=" + this.confidence + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
