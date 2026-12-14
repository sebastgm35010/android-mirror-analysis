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
final class AutoValue_V6Context extends C$AutoValue_V6Context {

    static final class GsonTypeAdapter extends TypeAdapter<V6Context> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<V6ContextAddress> v6ContextAddress_adapter;
        private volatile TypeAdapter<V6ContextElement> v6ContextElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6Context)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6Context read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6Context.Builder builder = new C$AutoValue_V6Context.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "address":
                            TypeAdapter<V6ContextAddress> adapter = this.v6ContextAddress_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(V6ContextAddress.class);
                                this.v6ContextAddress_adapter = adapter;
                            }
                            builder.address(adapter.read2(jsonReader));
                            break;
                        case "region":
                            TypeAdapter<V6ContextElement> adapter2 = this.v6ContextElement_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter2;
                            }
                            builder.region(adapter2.read2(jsonReader));
                            break;
                        case "street":
                            TypeAdapter<V6ContextElement> adapter3 = this.v6ContextElement_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter3;
                            }
                            builder.street(adapter3.read2(jsonReader));
                            break;
                        case "place":
                            TypeAdapter<V6ContextElement> adapter4 = this.v6ContextElement_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter4;
                            }
                            builder.place(adapter4.read2(jsonReader));
                            break;
                        case "neighborhood":
                            TypeAdapter<V6ContextElement> adapter5 = this.v6ContextElement_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter5;
                            }
                            builder.neighborhood(adapter5.read2(jsonReader));
                            break;
                        case "postcode":
                            TypeAdapter<V6ContextElement> adapter6 = this.v6ContextElement_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter6;
                            }
                            builder.postcode(adapter6.read2(jsonReader));
                            break;
                        case "country":
                            TypeAdapter<V6ContextElement> adapter7 = this.v6ContextElement_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(V6ContextElement.class);
                                this.v6ContextElement_adapter = adapter7;
                            }
                            builder.country(adapter7.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, V6Context v6Context) throws IOException {
            if (v6Context == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (v6Context.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : v6Context.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("address");
            if (v6Context.address() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextAddress> adapter = this.v6ContextAddress_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(V6ContextAddress.class);
                    this.v6ContextAddress_adapter = adapter;
                }
                adapter.write(jsonWriter, v6Context.address());
            }
            jsonWriter.name(V6FeatureType.STREET);
            if (v6Context.street() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter2 = this.v6ContextElement_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6Context.street());
            }
            jsonWriter.name("neighborhood");
            if (v6Context.neighborhood() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter3 = this.v6ContextElement_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6Context.neighborhood());
            }
            jsonWriter.name("place");
            if (v6Context.place() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter4 = this.v6ContextElement_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6Context.place());
            }
            jsonWriter.name("postcode");
            if (v6Context.postcode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter5 = this.v6ContextElement_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter5;
                }
                adapter5.write(jsonWriter, v6Context.postcode());
            }
            jsonWriter.name("region");
            if (v6Context.region() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter6 = this.v6ContextElement_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter6;
                }
                adapter6.write(jsonWriter, v6Context.region());
            }
            jsonWriter.name("country");
            if (v6Context.country() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<V6ContextElement> adapter7 = this.v6ContextElement_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(V6ContextElement.class);
                    this.v6ContextElement_adapter = adapter7;
                }
                adapter7.write(jsonWriter, v6Context.country());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6Context(@Nullable final Map<String, SerializableJsonElement> map, @Nullable final V6ContextAddress v6ContextAddress, @Nullable final V6ContextElement v6ContextElement, @Nullable final V6ContextElement v6ContextElement2, @Nullable final V6ContextElement v6ContextElement3, @Nullable final V6ContextElement v6ContextElement4, @Nullable final V6ContextElement v6ContextElement5, @Nullable final V6ContextElement v6ContextElement6) {
        new V6Context(map, v6ContextAddress, v6ContextElement, v6ContextElement2, v6ContextElement3, v6ContextElement4, v6ContextElement5, v6ContextElement6) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Context
            private final V6ContextAddress address;
            private final V6ContextElement country;
            private final V6ContextElement neighborhood;
            private final V6ContextElement place;
            private final V6ContextElement postcode;
            private final V6ContextElement region;
            private final V6ContextElement street;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Context$Builder */
            static class Builder extends V6Context.Builder {
                private V6ContextAddress address;
                private V6ContextElement country;
                private V6ContextElement neighborhood;
                private V6ContextElement place;
                private V6ContextElement postcode;
                private V6ContextElement region;
                private V6ContextElement street;
                private Map<String, SerializableJsonElement> unrecognized;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder address(V6ContextAddress v6ContextAddress) {
                    this.address = v6ContextAddress;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context build() {
                    return new AutoValue_V6Context(this.unrecognized, this.address, this.street, this.neighborhood, this.place, this.postcode, this.region, this.country);
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder country(V6ContextElement v6ContextElement) {
                    this.country = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder neighborhood(V6ContextElement v6ContextElement) {
                    this.neighborhood = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder place(V6ContextElement v6ContextElement) {
                    this.place = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder postcode(V6ContextElement v6ContextElement) {
                    this.postcode = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder region(V6ContextElement v6ContextElement) {
                    this.region = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6Context.Builder
                V6Context.Builder street(V6ContextElement v6ContextElement) {
                    this.street = v6ContextElement;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                /* bridge */ /* synthetic */ V6Context.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject.BaseBuilder
                V6Context.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                this.address = v6ContextAddress;
                this.street = v6ContextElement;
                this.neighborhood = v6ContextElement2;
                this.place = v6ContextElement3;
                this.postcode = v6ContextElement4;
                this.region = v6ContextElement5;
                this.country = v6ContextElement6;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("address")
            public V6ContextAddress address() {
                return this.address;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("country")
            public V6ContextElement country() {
                return this.country;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6Context)) {
                    return false;
                }
                V6Context v6Context = (V6Context) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(v6Context.unrecognized()) : v6Context.unrecognized() == null) {
                    V6ContextAddress v6ContextAddress2 = this.address;
                    if (v6ContextAddress2 != null ? v6ContextAddress2.equals(v6Context.address()) : v6Context.address() == null) {
                        V6ContextElement v6ContextElement7 = this.street;
                        if (v6ContextElement7 != null ? v6ContextElement7.equals(v6Context.street()) : v6Context.street() == null) {
                            V6ContextElement v6ContextElement8 = this.neighborhood;
                            if (v6ContextElement8 != null ? v6ContextElement8.equals(v6Context.neighborhood()) : v6Context.neighborhood() == null) {
                                V6ContextElement v6ContextElement9 = this.place;
                                if (v6ContextElement9 != null ? v6ContextElement9.equals(v6Context.place()) : v6Context.place() == null) {
                                    V6ContextElement v6ContextElement10 = this.postcode;
                                    if (v6ContextElement10 != null ? v6ContextElement10.equals(v6Context.postcode()) : v6Context.postcode() == null) {
                                        V6ContextElement v6ContextElement11 = this.region;
                                        if (v6ContextElement11 != null ? v6ContextElement11.equals(v6Context.region()) : v6Context.region() == null) {
                                            V6ContextElement v6ContextElement12 = this.country;
                                            if (v6ContextElement12 == null) {
                                                if (v6Context.country() == null) {
                                                    return true;
                                                }
                                            } else if (v6ContextElement12.equals(v6Context.country())) {
                                                return true;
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
                V6ContextAddress v6ContextAddress2 = this.address;
                int iHashCode2 = (iHashCode ^ (v6ContextAddress2 == null ? 0 : v6ContextAddress2.hashCode())) * 1000003;
                V6ContextElement v6ContextElement7 = this.street;
                int iHashCode3 = (iHashCode2 ^ (v6ContextElement7 == null ? 0 : v6ContextElement7.hashCode())) * 1000003;
                V6ContextElement v6ContextElement8 = this.neighborhood;
                int iHashCode4 = (iHashCode3 ^ (v6ContextElement8 == null ? 0 : v6ContextElement8.hashCode())) * 1000003;
                V6ContextElement v6ContextElement9 = this.place;
                int iHashCode5 = (iHashCode4 ^ (v6ContextElement9 == null ? 0 : v6ContextElement9.hashCode())) * 1000003;
                V6ContextElement v6ContextElement10 = this.postcode;
                int iHashCode6 = (iHashCode5 ^ (v6ContextElement10 == null ? 0 : v6ContextElement10.hashCode())) * 1000003;
                V6ContextElement v6ContextElement11 = this.region;
                int iHashCode7 = (iHashCode6 ^ (v6ContextElement11 == null ? 0 : v6ContextElement11.hashCode())) * 1000003;
                V6ContextElement v6ContextElement12 = this.country;
                return iHashCode7 ^ (v6ContextElement12 != null ? v6ContextElement12.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("neighborhood")
            public V6ContextElement neighborhood() {
                return this.neighborhood;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("place")
            public V6ContextElement place() {
                return this.place;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("postcode")
            public V6ContextElement postcode() {
                return this.postcode;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName("region")
            public V6ContextElement region() {
                return this.region;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Context
            @Nullable
            @SerializedName(V6FeatureType.STREET)
            public V6ContextElement street() {
                return this.street;
            }

            public String toString() {
                return "V6Context{unrecognized=" + this.unrecognized + ", address=" + this.address + ", street=" + this.street + ", neighborhood=" + this.neighborhood + ", place=" + this.place + ", postcode=" + this.postcode + ", region=" + this.region + ", country=" + this.country + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6JsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
