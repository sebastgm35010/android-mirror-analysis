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
final class AutoValue_TrafficCodes extends C$AutoValue_TrafficCodes {

    static final class GsonTypeAdapter extends TypeAdapter<TrafficCodes> {
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(TrafficCodes)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public TrafficCodes read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            TrafficCodes.Builder builder = TrafficCodes.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("jartic_regulation_code")) {
                        TypeAdapter<Integer> adapter = this.integer_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter;
                        }
                        builder.jarticRegulationCode(adapter.read2(jsonReader));
                    } else if (strNextName.equals("jartic_cause_code")) {
                        TypeAdapter<Integer> adapter2 = this.integer_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter2;
                        }
                        builder.jarticCauseCode(adapter2.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, TrafficCodes trafficCodes) throws IOException {
            if (trafficCodes == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (trafficCodes.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : trafficCodes.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("jartic_cause_code");
            if (trafficCodes.jarticCauseCode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter = this.integer_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter;
                }
                adapter.write(jsonWriter, trafficCodes.jarticCauseCode());
            }
            jsonWriter.name("jartic_regulation_code");
            if (trafficCodes.jarticRegulationCode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter2 = this.integer_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter2;
                }
                adapter2.write(jsonWriter, trafficCodes.jarticRegulationCode());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_TrafficCodes(@Nullable Map<String, SerializableJsonElement> map, @Nullable Integer num, @Nullable Integer num2) {
        new TrafficCodes(map, num, num2) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_TrafficCodes
            private final Integer jarticCauseCode;
            private final Integer jarticRegulationCode;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_TrafficCodes$Builder */
            static class Builder extends TrafficCodes.Builder {
                private Integer jarticCauseCode;
                private Integer jarticRegulationCode;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.TrafficCodes.Builder
                public TrafficCodes build() {
                    return new AutoValue_TrafficCodes(this.unrecognized, this.jarticCauseCode, this.jarticRegulationCode);
                }

                @Override // com.mapbox.api.directions.v5.models.TrafficCodes.Builder
                public TrafficCodes.Builder jarticCauseCode(@Nullable Integer num) {
                    this.jarticCauseCode = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.TrafficCodes.Builder
                public TrafficCodes.Builder jarticRegulationCode(@Nullable Integer num) {
                    this.jarticRegulationCode = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                TrafficCodes.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(TrafficCodes trafficCodes) {
                    this.unrecognized = trafficCodes.unrecognized();
                    this.jarticCauseCode = trafficCodes.jarticCauseCode();
                    this.jarticRegulationCode = trafficCodes.jarticRegulationCode();
                }
            }

            {
                this.unrecognized = map;
                this.jarticCauseCode = num;
                this.jarticRegulationCode = num2;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof TrafficCodes)) {
                    return false;
                }
                TrafficCodes trafficCodes = (TrafficCodes) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(trafficCodes.unrecognized()) : trafficCodes.unrecognized() == null) {
                    Integer num3 = this.jarticCauseCode;
                    if (num3 != null ? num3.equals(trafficCodes.jarticCauseCode()) : trafficCodes.jarticCauseCode() == null) {
                        Integer num4 = this.jarticRegulationCode;
                        if (num4 == null) {
                            if (trafficCodes.jarticRegulationCode() == null) {
                                return true;
                            }
                        } else if (num4.equals(trafficCodes.jarticRegulationCode())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                Integer num3 = this.jarticCauseCode;
                int iHashCode2 = (iHashCode ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
                Integer num4 = this.jarticRegulationCode;
                return iHashCode2 ^ (num4 != null ? num4.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.TrafficCodes
            @Nullable
            @SerializedName("jartic_cause_code")
            public Integer jarticCauseCode() {
                return this.jarticCauseCode;
            }

            @Override // com.mapbox.api.directions.v5.models.TrafficCodes
            @Nullable
            @SerializedName("jartic_regulation_code")
            public Integer jarticRegulationCode() {
                return this.jarticRegulationCode;
            }

            @Override // com.mapbox.api.directions.v5.models.TrafficCodes
            public TrafficCodes.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "TrafficCodes{unrecognized=" + this.unrecognized + ", jarticCauseCode=" + this.jarticCauseCode + ", jarticRegulationCode=" + this.jarticRegulationCode + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
