package com.mapbox.api.optimization.v1.models;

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
final class AutoValue_OptimizationWaypoint extends C$AutoValue_OptimizationWaypoint {

    static final class GsonTypeAdapter extends TypeAdapter<OptimizationWaypoint> {
        private volatile TypeAdapter<double[]> array__double_adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> int__adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(OptimizationWaypoint)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public OptimizationWaypoint read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            OptimizationWaypoint.Builder builder = OptimizationWaypoint.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "trips_index":
                            TypeAdapter<Integer> adapter = this.int__adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Integer.class);
                                this.int__adapter = adapter;
                            }
                            builder.tripsIndex(adapter.read2(jsonReader).intValue());
                            break;
                        case "waypoint_index":
                            TypeAdapter<Integer> adapter2 = this.int__adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Integer.class);
                                this.int__adapter = adapter2;
                            }
                            builder.waypointIndex(adapter2.read2(jsonReader).intValue());
                            break;
                        case "location":
                            TypeAdapter<double[]> adapter3 = this.array__double_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(double[].class);
                                this.array__double_adapter = adapter3;
                            }
                            builder.rawLocation(adapter3.read2(jsonReader));
                            break;
                        default:
                            if (!"name".equals(strNextName)) {
                                jsonReader.skipValue();
                                break;
                            } else {
                                TypeAdapter<String> adapter4 = this.string_adapter;
                                if (adapter4 == null) {
                                    adapter4 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter4;
                                }
                                builder.name(adapter4.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, OptimizationWaypoint optimizationWaypoint) throws IOException {
            if (optimizationWaypoint == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("waypoint_index");
            TypeAdapter<Integer> adapter = this.int__adapter;
            if (adapter == null) {
                adapter = this.gson.getAdapter(Integer.class);
                this.int__adapter = adapter;
            }
            adapter.write(jsonWriter, Integer.valueOf(optimizationWaypoint.waypointIndex()));
            jsonWriter.name("trips_index");
            TypeAdapter<Integer> adapter2 = this.int__adapter;
            if (adapter2 == null) {
                adapter2 = this.gson.getAdapter(Integer.class);
                this.int__adapter = adapter2;
            }
            adapter2.write(jsonWriter, Integer.valueOf(optimizationWaypoint.tripsIndex()));
            jsonWriter.name("name");
            if (optimizationWaypoint.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, optimizationWaypoint.name());
            }
            jsonWriter.name(EasyDriveProp.LOC);
            if (optimizationWaypoint.rawLocation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<double[]> adapter4 = this.array__double_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(double[].class);
                    this.array__double_adapter = adapter4;
                }
                adapter4.write(jsonWriter, optimizationWaypoint.rawLocation());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_OptimizationWaypoint(int i7, int i8, @Nullable String str, @Nullable double[] dArr) {
        new OptimizationWaypoint(i7, i8, str, dArr) { // from class: com.mapbox.api.optimization.v1.models.$AutoValue_OptimizationWaypoint
            private final String name;
            private final double[] rawLocation;
            private final int tripsIndex;
            private final int waypointIndex;

            /* JADX INFO: renamed from: com.mapbox.api.optimization.v1.models.$AutoValue_OptimizationWaypoint$Builder */
            static class Builder extends OptimizationWaypoint.Builder {
                private String name;
                private double[] rawLocation;
                private Integer tripsIndex;
                private Integer waypointIndex;

                @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint.Builder
                public OptimizationWaypoint build() {
                    String str = "";
                    if (this.waypointIndex == null) {
                        str = " waypointIndex";
                    }
                    if (this.tripsIndex == null) {
                        str = str + " tripsIndex";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_OptimizationWaypoint(this.waypointIndex.intValue(), this.tripsIndex.intValue(), this.name, this.rawLocation);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint.Builder
                public OptimizationWaypoint.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint.Builder
                public OptimizationWaypoint.Builder rawLocation(double[] dArr) {
                    this.rawLocation = dArr;
                    return this;
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint.Builder
                public OptimizationWaypoint.Builder tripsIndex(int i7) {
                    this.tripsIndex = Integer.valueOf(i7);
                    return this;
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint.Builder
                public OptimizationWaypoint.Builder waypointIndex(int i7) {
                    this.waypointIndex = Integer.valueOf(i7);
                    return this;
                }

                Builder() {
                }

                private Builder(OptimizationWaypoint optimizationWaypoint) {
                    this.waypointIndex = Integer.valueOf(optimizationWaypoint.waypointIndex());
                    this.tripsIndex = Integer.valueOf(optimizationWaypoint.tripsIndex());
                    this.name = optimizationWaypoint.name();
                    this.rawLocation = optimizationWaypoint.rawLocation();
                }
            }

            {
                this.waypointIndex = i7;
                this.tripsIndex = i8;
                this.name = str;
                this.rawLocation = dArr;
            }

            public boolean equals(Object obj) {
                String str2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof OptimizationWaypoint)) {
                    return false;
                }
                OptimizationWaypoint optimizationWaypoint = (OptimizationWaypoint) obj;
                if (this.waypointIndex == optimizationWaypoint.waypointIndex() && this.tripsIndex == optimizationWaypoint.tripsIndex() && ((str2 = this.name) != null ? str2.equals(optimizationWaypoint.name()) : optimizationWaypoint.name() == null)) {
                    if (Arrays.equals(this.rawLocation, optimizationWaypoint instanceof C$AutoValue_OptimizationWaypoint ? ((C$AutoValue_OptimizationWaypoint) optimizationWaypoint).rawLocation : optimizationWaypoint.rawLocation())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int i9 = (((this.waypointIndex ^ 1000003) * 1000003) ^ this.tripsIndex) * 1000003;
                String str2 = this.name;
                return ((i9 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003) ^ Arrays.hashCode(this.rawLocation);
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint
            @Nullable
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint
            @Nullable
            @SerializedName(EasyDriveProp.LOC)
            double[] rawLocation() {
                return this.rawLocation;
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint
            public OptimizationWaypoint.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "OptimizationWaypoint{waypointIndex=" + this.waypointIndex + ", tripsIndex=" + this.tripsIndex + ", name=" + this.name + ", rawLocation=" + Arrays.toString(this.rawLocation) + "}";
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint
            @SerializedName("trips_index")
            public int tripsIndex() {
                return this.tripsIndex;
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationWaypoint
            @SerializedName("waypoint_index")
            public int waypointIndex() {
                return this.waypointIndex;
            }
        };
    }
}
