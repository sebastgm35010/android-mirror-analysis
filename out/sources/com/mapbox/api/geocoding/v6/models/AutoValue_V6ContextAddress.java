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
final class AutoValue_V6ContextAddress extends C$AutoValue_V6ContextAddress {

    static final class GsonTypeAdapter extends TypeAdapter<V6ContextAddress> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6ContextAddress)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6ContextAddress read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6ContextAddress.Builder builder = new C$AutoValue_V6ContextAddress.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "name":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.name(adapter.read2(jsonReader));
                            break;
                        case "address_number":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.addressNumber(adapter2.read2(jsonReader));
                            break;
                        case "street_name":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.streetName(adapter3.read2(jsonReader));
                            break;
                        case "mapbox_id":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.mapboxId(adapter4.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, V6ContextAddress v6ContextAddress) throws IOException {
            if (v6ContextAddress == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6ContextAddress.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6ContextAddress.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("mapbox_id");
            if (v6ContextAddress.mapboxId() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6ContextAddress.mapboxId());
            }
            jsonWriter.name("name");
            if (v6ContextAddress.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6ContextAddress.name());
            }
            jsonWriter.name("address_number");
            if (v6ContextAddress.addressNumber() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6ContextAddress.addressNumber());
            }
            jsonWriter.name("street_name");
            if (v6ContextAddress.streetName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6ContextAddress.streetName());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6ContextAddress(@Nullable final Map<String, SerializableJsonElement> map, @Nullable final String str, @Nullable final String str2, @Nullable final String str3, @Nullable final String str4) {
        new V6ContextAddress(map, str, str2, str3, str4) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6ContextAddress
            private final String addressNumber;
            private final String mapboxId;
            private final String name;
            private final String streetName;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6ContextAddress$Builder */
            static class Builder extends V6ContextAddress.Builder {
                private String addressNumber;
                private String mapboxId;
                private String name;
                private String streetName;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress.Builder
                public V6ContextAddress.Builder addressNumber(String str) {
                    this.addressNumber = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress.Builder
                V6ContextAddress build() {
                    return new AutoValue_V6ContextAddress(this.unrecognized, this.mapboxId, this.name, this.addressNumber, this.streetName);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress.Builder
                public V6ContextAddress.Builder mapboxId(String str) {
                    this.mapboxId = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress.Builder
                public V6ContextAddress.Builder name(String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress.Builder
                public V6ContextAddress.Builder streetName(String str) {
                    this.streetName = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6ContextAddress.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6ContextAddress.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                this.mapboxId = str;
                this.name = str2;
                this.addressNumber = str3;
                this.streetName = str4;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress
            @Nullable
            @SerializedName("address_number")
            public String addressNumber() {
                return this.addressNumber;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6ContextAddress)) {
                    return false;
                }
                V6ContextAddress v6ContextAddress = (V6ContextAddress) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6ContextAddress.unrecognized()) : v6ContextAddress.unrecognized() == null) {
                    String str5 = this.mapboxId;
                    if (str5 != null ? str5.equals(v6ContextAddress.mapboxId()) : v6ContextAddress.mapboxId() == null) {
                        String str6 = this.name;
                        if (str6 != null ? str6.equals(v6ContextAddress.name()) : v6ContextAddress.name() == null) {
                            String str7 = this.addressNumber;
                            if (str7 != null ? str7.equals(v6ContextAddress.addressNumber()) : v6ContextAddress.addressNumber() == null) {
                                String str8 = this.streetName;
                                if (str8 == null) {
                                    if (v6ContextAddress.streetName() == null) {
                                        return true;
                                    }
                                } else if (str8.equals(v6ContextAddress.streetName())) {
                                    return true;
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
                String str5 = this.mapboxId;
                int iHashCode2 = (iHashCode ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
                String str6 = this.name;
                int iHashCode3 = (iHashCode2 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
                String str7 = this.addressNumber;
                int iHashCode4 = (iHashCode3 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
                String str8 = this.streetName;
                return iHashCode4 ^ (str8 != null ? str8.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress
            @Nullable
            @SerializedName("mapbox_id")
            public String mapboxId() {
                return this.mapboxId;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress
            @Nullable
            @SerializedName("name")
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6ContextAddress
            @Nullable
            @SerializedName("street_name")
            public String streetName() {
                return this.streetName;
            }

            public String toString() {
                return "V6ContextAddress{unrecognized=" + this.unrecognized + ", mapboxId=" + this.mapboxId + ", name=" + this.name + ", addressNumber=" + this.addressNumber + ", streetName=" + this.streetName + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
