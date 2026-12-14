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
final class AutoValue_IntersectionLanes extends C$AutoValue_IntersectionLanes {

    static final class GsonTypeAdapter extends TypeAdapter<IntersectionLanes> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private final Gson gson;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(IntersectionLanes)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public IntersectionLanes read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            IntersectionLanes.Builder builder = IntersectionLanes.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("payment_methods")) {
                        TypeAdapter<List<String>> adapter = this.list__string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                            this.list__string_adapter = adapter;
                        }
                        builder.paymentMethods(adapter.read2(jsonReader));
                    } else if (strNextName.equals("valid_indication")) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.validIndication(adapter2.read2(jsonReader));
                    } else if ("valid".equals(strNextName)) {
                        TypeAdapter<Boolean> adapter3 = this.boolean__adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(Boolean.class);
                            this.boolean__adapter = adapter3;
                        }
                        builder.valid(adapter3.read2(jsonReader));
                    } else if ("active".equals(strNextName)) {
                        TypeAdapter<Boolean> adapter4 = this.boolean__adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(Boolean.class);
                            this.boolean__adapter = adapter4;
                        }
                        builder.active(adapter4.read2(jsonReader));
                    } else if ("indications".equals(strNextName)) {
                        TypeAdapter<List<String>> adapter5 = this.list__string_adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                            this.list__string_adapter = adapter5;
                        }
                        builder.indications(adapter5.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, IntersectionLanes intersectionLanes) throws IOException {
            if (intersectionLanes == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (intersectionLanes.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : intersectionLanes.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("valid");
            if (intersectionLanes.valid() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter = this.boolean__adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter;
                }
                adapter.write(jsonWriter, intersectionLanes.valid());
            }
            jsonWriter.name("active");
            if (intersectionLanes.active() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter2 = this.boolean__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter2;
                }
                adapter2.write(jsonWriter, intersectionLanes.active());
            }
            jsonWriter.name("valid_indication");
            if (intersectionLanes.validIndication() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, intersectionLanes.validIndication());
            }
            jsonWriter.name("indications");
            if (intersectionLanes.indications() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter4 = this.list__string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, intersectionLanes.indications());
            }
            jsonWriter.name("payment_methods");
            if (intersectionLanes.paymentMethods() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter5 = this.list__string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, intersectionLanes.paymentMethods());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_IntersectionLanes(@Nullable Map<String, SerializableJsonElement> map, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable List<String> list, @Nullable List<String> list2) {
        new IntersectionLanes(map, bool, bool2, str, list, list2) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_IntersectionLanes
            private final Boolean active;
            private final List<String> indications;
            private final List<String> paymentMethods;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final Boolean valid;
            private final String validIndication;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_IntersectionLanes$Builder */
            static class Builder extends IntersectionLanes.Builder {
                private Boolean active;
                private List<String> indications;
                private List<String> paymentMethods;
                private Map<String, SerializableJsonElement> unrecognized;
                private Boolean valid;
                private String validIndication;

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes.Builder active(@Nullable Boolean bool) {
                    this.active = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes build() {
                    return new AutoValue_IntersectionLanes(this.unrecognized, this.valid, this.active, this.validIndication, this.indications, this.paymentMethods);
                }

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes.Builder indications(@Nullable List<String> list) {
                    this.indications = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes.Builder paymentMethods(@Nullable List<String> list) {
                    this.paymentMethods = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes.Builder valid(@Nullable Boolean bool) {
                    this.valid = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.IntersectionLanes.Builder
                public IntersectionLanes.Builder validIndication(@Nullable String str) {
                    this.validIndication = str;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                IntersectionLanes.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(IntersectionLanes intersectionLanes) {
                    this.unrecognized = intersectionLanes.unrecognized();
                    this.valid = intersectionLanes.valid();
                    this.active = intersectionLanes.active();
                    this.validIndication = intersectionLanes.validIndication();
                    this.indications = intersectionLanes.indications();
                    this.paymentMethods = intersectionLanes.paymentMethods();
                }
            }

            {
                this.unrecognized = map;
                this.valid = bool;
                this.active = bool2;
                this.validIndication = str;
                this.indications = list;
                this.paymentMethods = list2;
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            @Nullable
            public Boolean active() {
                return this.active;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof IntersectionLanes)) {
                    return false;
                }
                IntersectionLanes intersectionLanes = (IntersectionLanes) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(intersectionLanes.unrecognized()) : intersectionLanes.unrecognized() == null) {
                    Boolean bool3 = this.valid;
                    if (bool3 != null ? bool3.equals(intersectionLanes.valid()) : intersectionLanes.valid() == null) {
                        Boolean bool4 = this.active;
                        if (bool4 != null ? bool4.equals(intersectionLanes.active()) : intersectionLanes.active() == null) {
                            String str2 = this.validIndication;
                            if (str2 != null ? str2.equals(intersectionLanes.validIndication()) : intersectionLanes.validIndication() == null) {
                                List<String> list3 = this.indications;
                                if (list3 != null ? list3.equals(intersectionLanes.indications()) : intersectionLanes.indications() == null) {
                                    List<String> list4 = this.paymentMethods;
                                    if (list4 == null) {
                                        if (intersectionLanes.paymentMethods() == null) {
                                            return true;
                                        }
                                    } else if (list4.equals(intersectionLanes.paymentMethods())) {
                                        return true;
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
                Boolean bool3 = this.valid;
                int iHashCode2 = (iHashCode ^ (bool3 == null ? 0 : bool3.hashCode())) * 1000003;
                Boolean bool4 = this.active;
                int iHashCode3 = (iHashCode2 ^ (bool4 == null ? 0 : bool4.hashCode())) * 1000003;
                String str2 = this.validIndication;
                int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
                List<String> list3 = this.indications;
                int iHashCode5 = (iHashCode4 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                List<String> list4 = this.paymentMethods;
                return iHashCode5 ^ (list4 != null ? list4.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            @Nullable
            public List<String> indications() {
                return this.indications;
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            @Nullable
            @SerializedName("payment_methods")
            public List<String> paymentMethods() {
                return this.paymentMethods;
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            public IntersectionLanes.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "IntersectionLanes{unrecognized=" + this.unrecognized + ", valid=" + this.valid + ", active=" + this.active + ", validIndication=" + this.validIndication + ", indications=" + this.indications + ", paymentMethods=" + this.paymentMethods + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            @Nullable
            public Boolean valid() {
                return this.valid;
            }

            @Override // com.mapbox.api.directions.v5.models.IntersectionLanes
            @Nullable
            @SerializedName("valid_indication")
            public String validIndication() {
                return this.validIndication;
            }
        };
    }
}
