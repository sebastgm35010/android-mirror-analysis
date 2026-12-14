package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CostPerVehicleSize extends C$AutoValue_CostPerVehicleSize {

    static final class GsonTypeAdapter extends TypeAdapter<CostPerVehicleSize> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(CostPerVehicleSize)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public CostPerVehicleSize read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            CostPerVehicleSize.Builder builder = CostPerVehicleSize.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("small".equals(strNextName)) {
                        TypeAdapter<Double> adapter = this.double__adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter;
                        }
                        builder.small(adapter.read2(jsonReader));
                    } else if ("standard".equals(strNextName)) {
                        TypeAdapter<Double> adapter2 = this.double__adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter2;
                        }
                        builder.standard(adapter2.read2(jsonReader));
                    } else if ("middle".equals(strNextName)) {
                        TypeAdapter<Double> adapter3 = this.double__adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter3;
                        }
                        builder.middle(adapter3.read2(jsonReader));
                    } else if ("large".equals(strNextName)) {
                        TypeAdapter<Double> adapter4 = this.double__adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter4;
                        }
                        builder.large(adapter4.read2(jsonReader));
                    } else if ("jumbo".equals(strNextName)) {
                        TypeAdapter<Double> adapter5 = this.double__adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter5;
                        }
                        builder.jumbo(adapter5.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, CostPerVehicleSize costPerVehicleSize) throws IOException {
            if (costPerVehicleSize == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (costPerVehicleSize.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : costPerVehicleSize.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("small");
            if (costPerVehicleSize.small() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter = this.double__adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter;
                }
                adapter.write(jsonWriter, costPerVehicleSize.small());
            }
            jsonWriter.name("standard");
            if (costPerVehicleSize.standard() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, costPerVehicleSize.standard());
            }
            jsonWriter.name("middle");
            if (costPerVehicleSize.middle() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter3 = this.double__adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter3;
                }
                adapter3.write(jsonWriter, costPerVehicleSize.middle());
            }
            jsonWriter.name("large");
            if (costPerVehicleSize.large() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter4 = this.double__adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter4;
                }
                adapter4.write(jsonWriter, costPerVehicleSize.large());
            }
            jsonWriter.name("jumbo");
            if (costPerVehicleSize.jumbo() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter5 = this.double__adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter5;
                }
                adapter5.write(jsonWriter, costPerVehicleSize.jumbo());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_CostPerVehicleSize(@Nullable Map<String, SerializableJsonElement> map, @Nullable Double d7, @Nullable Double d8, @Nullable Double d9, @Nullable Double d10, @Nullable Double d11) {
        new CostPerVehicleSize(map, d7, d8, d9, d10, d11) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_CostPerVehicleSize
            private final Double jumbo;
            private final Double large;
            private final Double middle;
            private final Double small;
            private final Double standard;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_CostPerVehicleSize$Builder */
            static class Builder extends CostPerVehicleSize.Builder {
                private Double jumbo;
                private Double large;
                private Double middle;
                private Double small;
                private Double standard;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize build() {
                    return new AutoValue_CostPerVehicleSize(this.unrecognized, this.small, this.standard, this.middle, this.large, this.jumbo);
                }

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize.Builder jumbo(@Nullable Double d7) {
                    this.jumbo = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize.Builder large(@Nullable Double d7) {
                    this.large = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize.Builder middle(@Nullable Double d7) {
                    this.middle = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize.Builder small(@Nullable Double d7) {
                    this.small = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize.Builder
                public CostPerVehicleSize.Builder standard(@Nullable Double d7) {
                    this.standard = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                CostPerVehicleSize.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(CostPerVehicleSize costPerVehicleSize) {
                    this.unrecognized = costPerVehicleSize.unrecognized();
                    this.small = costPerVehicleSize.small();
                    this.standard = costPerVehicleSize.standard();
                    this.middle = costPerVehicleSize.middle();
                    this.large = costPerVehicleSize.large();
                    this.jumbo = costPerVehicleSize.jumbo();
                }
            }

            {
                this.unrecognized = map;
                this.small = d7;
                this.standard = d8;
                this.middle = d9;
                this.large = d10;
                this.jumbo = d11;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CostPerVehicleSize)) {
                    return false;
                }
                CostPerVehicleSize costPerVehicleSize = (CostPerVehicleSize) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(costPerVehicleSize.unrecognized()) : costPerVehicleSize.unrecognized() == null) {
                    Double d12 = this.small;
                    if (d12 != null ? d12.equals(costPerVehicleSize.small()) : costPerVehicleSize.small() == null) {
                        Double d13 = this.standard;
                        if (d13 != null ? d13.equals(costPerVehicleSize.standard()) : costPerVehicleSize.standard() == null) {
                            Double d14 = this.middle;
                            if (d14 != null ? d14.equals(costPerVehicleSize.middle()) : costPerVehicleSize.middle() == null) {
                                Double d15 = this.large;
                                if (d15 != null ? d15.equals(costPerVehicleSize.large()) : costPerVehicleSize.large() == null) {
                                    Double d16 = this.jumbo;
                                    if (d16 == null) {
                                        if (costPerVehicleSize.jumbo() == null) {
                                            return true;
                                        }
                                    } else if (d16.equals(costPerVehicleSize.jumbo())) {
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
                Double d12 = this.small;
                int iHashCode2 = (iHashCode ^ (d12 == null ? 0 : d12.hashCode())) * 1000003;
                Double d13 = this.standard;
                int iHashCode3 = (iHashCode2 ^ (d13 == null ? 0 : d13.hashCode())) * 1000003;
                Double d14 = this.middle;
                int iHashCode4 = (iHashCode3 ^ (d14 == null ? 0 : d14.hashCode())) * 1000003;
                Double d15 = this.large;
                int iHashCode5 = (iHashCode4 ^ (d15 == null ? 0 : d15.hashCode())) * 1000003;
                Double d16 = this.jumbo;
                return iHashCode5 ^ (d16 != null ? d16.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            @Nullable
            public Double jumbo() {
                return this.jumbo;
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            @Nullable
            public Double large() {
                return this.large;
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            @Nullable
            public Double middle() {
                return this.middle;
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            @Nullable
            public Double small() {
                return this.small;
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            @Nullable
            public Double standard() {
                return this.standard;
            }

            @Override // com.mapbox.api.directions.v5.models.CostPerVehicleSize
            public CostPerVehicleSize.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "CostPerVehicleSize{unrecognized=" + this.unrecognized + ", small=" + this.small + ", standard=" + this.standard + ", middle=" + this.middle + ", large=" + this.large + ", jumbo=" + this.jumbo + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
