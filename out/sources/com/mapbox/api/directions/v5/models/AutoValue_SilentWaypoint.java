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
final class AutoValue_SilentWaypoint extends C$AutoValue_SilentWaypoint {

    static final class GsonTypeAdapter extends TypeAdapter<SilentWaypoint> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> int__adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(SilentWaypoint)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public SilentWaypoint read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            SilentWaypoint.Builder builder = SilentWaypoint.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "distance_from_start":
                            TypeAdapter<Double> adapter = this.double__adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter;
                            }
                            builder.distanceFromStart(adapter.read2(jsonReader).doubleValue());
                            break;
                        case "waypoint_index":
                            TypeAdapter<Integer> adapter2 = this.int__adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Integer.class);
                                this.int__adapter = adapter2;
                            }
                            builder.waypointIndex(adapter2.read2(jsonReader).intValue());
                            break;
                        case "geometry_index":
                            TypeAdapter<Integer> adapter3 = this.int__adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Integer.class);
                                this.int__adapter = adapter3;
                            }
                            builder.geometryIndex(adapter3.read2(jsonReader).intValue());
                            break;
                        default:
                            if (linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap();
                                builder.unrecognized(linkedHashMap);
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
        public void write(JsonWriter jsonWriter, SilentWaypoint silentWaypoint) throws IOException {
            if (silentWaypoint == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (silentWaypoint.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : silentWaypoint.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("waypoint_index");
            TypeAdapter<Integer> adapter = this.int__adapter;
            if (adapter == null) {
                adapter = this.gson.getAdapter(Integer.class);
                this.int__adapter = adapter;
            }
            adapter.write(jsonWriter, Integer.valueOf(silentWaypoint.waypointIndex()));
            jsonWriter.name("distance_from_start");
            TypeAdapter<Double> adapter2 = this.double__adapter;
            if (adapter2 == null) {
                adapter2 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter2;
            }
            adapter2.write(jsonWriter, Double.valueOf(silentWaypoint.distanceFromStart()));
            jsonWriter.name("geometry_index");
            TypeAdapter<Integer> adapter3 = this.int__adapter;
            if (adapter3 == null) {
                adapter3 = this.gson.getAdapter(Integer.class);
                this.int__adapter = adapter3;
            }
            adapter3.write(jsonWriter, Integer.valueOf(silentWaypoint.geometryIndex()));
            jsonWriter.endObject();
        }
    }

    AutoValue_SilentWaypoint(@Nullable final Map<String, SerializableJsonElement> map, final int i7, final double d7, final int i8) {
        new SilentWaypoint(map, i7, d7, i8) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_SilentWaypoint
            private final double distanceFromStart;
            private final int geometryIndex;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final int waypointIndex;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_SilentWaypoint$Builder */
            static class Builder extends SilentWaypoint.Builder {
                private Double distanceFromStart;
                private Integer geometryIndex;
                private Map<String, SerializableJsonElement> unrecognized;
                private Integer waypointIndex;

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.SilentWaypoint.Builder
                public SilentWaypoint build() {
                    String str = "";
                    if (this.waypointIndex == null) {
                        str = " waypointIndex";
                    }
                    if (this.distanceFromStart == null) {
                        str = str + " distanceFromStart";
                    }
                    if (this.geometryIndex == null) {
                        str = str + " geometryIndex";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_SilentWaypoint(this.unrecognized, this.waypointIndex.intValue(), this.distanceFromStart.doubleValue(), this.geometryIndex.intValue());
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.SilentWaypoint.Builder
                public SilentWaypoint.Builder distanceFromStart(double d7) {
                    this.distanceFromStart = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.SilentWaypoint.Builder
                public SilentWaypoint.Builder geometryIndex(int i7) {
                    this.geometryIndex = Integer.valueOf(i7);
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.SilentWaypoint.Builder
                public SilentWaypoint.Builder waypointIndex(int i7) {
                    this.waypointIndex = Integer.valueOf(i7);
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                SilentWaypoint.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }
            }

            {
                this.unrecognized = map;
                this.waypointIndex = i7;
                this.distanceFromStart = d7;
                this.geometryIndex = i8;
            }

            @Override // com.mapbox.api.directions.v5.models.SilentWaypoint
            @SerializedName("distance_from_start")
            public double distanceFromStart() {
                return this.distanceFromStart;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SilentWaypoint)) {
                    return false;
                }
                SilentWaypoint silentWaypoint = (SilentWaypoint) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(silentWaypoint.unrecognized()) : silentWaypoint.unrecognized() == null) {
                    if (this.waypointIndex == silentWaypoint.waypointIndex() && Double.doubleToLongBits(this.distanceFromStart) == Double.doubleToLongBits(silentWaypoint.distanceFromStart()) && this.geometryIndex == silentWaypoint.geometryIndex()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.SilentWaypoint
            @SerializedName("geometry_index")
            public int geometryIndex() {
                return this.geometryIndex;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                return (((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.waypointIndex) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.distanceFromStart) >>> 32) ^ Double.doubleToLongBits(this.distanceFromStart)))) * 1000003) ^ this.geometryIndex;
            }

            public String toString() {
                return "SilentWaypoint{unrecognized=" + this.unrecognized + ", waypointIndex=" + this.waypointIndex + ", distanceFromStart=" + this.distanceFromStart + ", geometryIndex=" + this.geometryIndex + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.SilentWaypoint
            @SerializedName("waypoint_index")
            public int waypointIndex() {
                return this.waypointIndex;
            }
        };
    }
}
