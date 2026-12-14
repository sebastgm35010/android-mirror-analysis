package com.mapbox.api.matching.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapMatchingTracepoint extends C$AutoValue_MapMatchingTracepoint {

    static final class GsonTypeAdapter extends TypeAdapter<MapMatchingTracepoint> {
        private volatile TypeAdapter<double[]> array__double_adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapMatchingTracepoint)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapMatchingTracepoint read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapMatchingTracepoint.Builder builder = MapMatchingTracepoint.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "matchings_index":
                            TypeAdapter<Integer> adapter = this.integer_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter;
                            }
                            builder.matchingsIndex(adapter.read2(jsonReader));
                            break;
                        case "alternatives_count":
                            TypeAdapter<Integer> adapter2 = this.integer_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter2;
                            }
                            builder.alternativesCount(adapter2.read2(jsonReader));
                            break;
                        case "waypoint_index":
                            TypeAdapter<Integer> adapter3 = this.integer_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter3;
                            }
                            builder.waypointIndex(adapter3.read2(jsonReader));
                            break;
                        case "location":
                            TypeAdapter<double[]> adapter4 = this.array__double_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(double[].class);
                                this.array__double_adapter = adapter4;
                            }
                            builder.rawLocation(adapter4.read2(jsonReader));
                            break;
                        default:
                            if (!"name".equals(strNextName)) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                TypeAdapter<String> adapter5 = this.string_adapter;
                                if (adapter5 == null) {
                                    adapter5 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter5;
                                }
                                builder.name(adapter5.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, MapMatchingTracepoint mapMatchingTracepoint) throws IOException {
            if (mapMatchingTracepoint == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("matchings_index");
            if (mapMatchingTracepoint.matchingsIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter = this.integer_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter;
                }
                adapter.write(jsonWriter, mapMatchingTracepoint.matchingsIndex());
            }
            jsonWriter.name("alternatives_count");
            if (mapMatchingTracepoint.alternativesCount() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter2 = this.integer_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter2;
                }
                adapter2.write(jsonWriter, mapMatchingTracepoint.alternativesCount());
            }
            jsonWriter.name("waypoint_index");
            if (mapMatchingTracepoint.waypointIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter3 = this.integer_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter3;
                }
                adapter3.write(jsonWriter, mapMatchingTracepoint.waypointIndex());
            }
            jsonWriter.name("name");
            if (mapMatchingTracepoint.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, mapMatchingTracepoint.name());
            }
            jsonWriter.name(EasyDriveProp.LOC);
            if (mapMatchingTracepoint.rawLocation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<double[]> adapter5 = this.array__double_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(double[].class);
                    this.array__double_adapter = adapter5;
                }
                adapter5.write(jsonWriter, mapMatchingTracepoint.rawLocation());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapMatchingTracepoint(@Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable String str, @Nullable double[] dArr) {
        new MapMatchingTracepoint(num, num2, num3, str, dArr) { // from class: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingTracepoint
            private final Integer alternativesCount;
            private final Integer matchingsIndex;
            private final String name;
            private final double[] rawLocation;
            private final Integer waypointIndex;

            /* JADX INFO: renamed from: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingTracepoint$Builder */
            static class Builder extends MapMatchingTracepoint.Builder {
                private Integer alternativesCount;
                private Integer matchingsIndex;
                private String name;
                private double[] rawLocation;
                private Integer waypointIndex;

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint.Builder alternativesCount(@Nullable Integer num) {
                    this.alternativesCount = num;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint build() {
                    return new AutoValue_MapMatchingTracepoint(this.matchingsIndex, this.alternativesCount, this.waypointIndex, this.name, this.rawLocation);
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint.Builder matchingsIndex(@Nullable Integer num) {
                    this.matchingsIndex = num;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint.Builder rawLocation(double[] dArr) {
                    this.rawLocation = dArr;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint.Builder
                public MapMatchingTracepoint.Builder waypointIndex(@Nullable Integer num) {
                    this.waypointIndex = num;
                    return this;
                }

                Builder() {
                }

                private Builder(MapMatchingTracepoint mapMatchingTracepoint) {
                    this.matchingsIndex = mapMatchingTracepoint.matchingsIndex();
                    this.alternativesCount = mapMatchingTracepoint.alternativesCount();
                    this.waypointIndex = mapMatchingTracepoint.waypointIndex();
                    this.name = mapMatchingTracepoint.name();
                    this.rawLocation = mapMatchingTracepoint.rawLocation();
                }
            }

            {
                this.matchingsIndex = num;
                this.alternativesCount = num2;
                this.waypointIndex = num3;
                this.name = str;
                this.rawLocation = dArr;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            @Nullable
            @SerializedName("alternatives_count")
            public Integer alternativesCount() {
                return this.alternativesCount;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapMatchingTracepoint)) {
                    return false;
                }
                MapMatchingTracepoint mapMatchingTracepoint = (MapMatchingTracepoint) obj;
                Integer num4 = this.matchingsIndex;
                if (num4 != null ? num4.equals(mapMatchingTracepoint.matchingsIndex()) : mapMatchingTracepoint.matchingsIndex() == null) {
                    Integer num5 = this.alternativesCount;
                    if (num5 != null ? num5.equals(mapMatchingTracepoint.alternativesCount()) : mapMatchingTracepoint.alternativesCount() == null) {
                        Integer num6 = this.waypointIndex;
                        if (num6 != null ? num6.equals(mapMatchingTracepoint.waypointIndex()) : mapMatchingTracepoint.waypointIndex() == null) {
                            String str2 = this.name;
                            if (str2 != null ? str2.equals(mapMatchingTracepoint.name()) : mapMatchingTracepoint.name() == null) {
                                if (Arrays.equals(this.rawLocation, mapMatchingTracepoint instanceof C$AutoValue_MapMatchingTracepoint ? ((C$AutoValue_MapMatchingTracepoint) mapMatchingTracepoint).rawLocation : mapMatchingTracepoint.rawLocation())) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Integer num4 = this.matchingsIndex;
                int iHashCode = ((num4 == null ? 0 : num4.hashCode()) ^ 1000003) * 1000003;
                Integer num5 = this.alternativesCount;
                int iHashCode2 = (iHashCode ^ (num5 == null ? 0 : num5.hashCode())) * 1000003;
                Integer num6 = this.waypointIndex;
                int iHashCode3 = (iHashCode2 ^ (num6 == null ? 0 : num6.hashCode())) * 1000003;
                String str2 = this.name;
                return ((iHashCode3 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.rawLocation);
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            @Nullable
            @SerializedName("matchings_index")
            public Integer matchingsIndex() {
                return this.matchingsIndex;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            @Nullable
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            @Nullable
            @SerializedName(EasyDriveProp.LOC)
            double[] rawLocation() {
                return this.rawLocation;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            public MapMatchingTracepoint.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MapMatchingTracepoint{matchingsIndex=" + this.matchingsIndex + ", alternativesCount=" + this.alternativesCount + ", waypointIndex=" + this.waypointIndex + ", name=" + this.name + ", rawLocation=" + Arrays.toString(this.rawLocation) + "}";
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingTracepoint
            @Nullable
            @SerializedName("waypoint_index")
            public Integer waypointIndex() {
                return this.waypointIndex;
            }
        };
    }
}
