package com.mapbox.api.optimization.v1.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.navigation.base.internal.utils.Constants;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_OptimizationResponse extends C$AutoValue_OptimizationResponse {

    static final class GsonTypeAdapter extends TypeAdapter<OptimizationResponse> {
        private final Gson gson;
        private volatile TypeAdapter<List<DirectionsRoute>> list__directionsRoute_adapter;
        private volatile TypeAdapter<List<OptimizationWaypoint>> list__optimizationWaypoint_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(OptimizationResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public OptimizationResponse read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            OptimizationResponse.Builder builder = OptimizationResponse.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("code".equals(strNextName)) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.code(adapter.read2(jsonReader));
                    } else if (Constants.RouteResponse.KEY_WAYPOINTS.equals(strNextName)) {
                        TypeAdapter<List<OptimizationWaypoint>> adapter2 = this.list__optimizationWaypoint_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, OptimizationWaypoint.class));
                            this.list__optimizationWaypoint_adapter = adapter2;
                        }
                        builder.waypoints(adapter2.read2(jsonReader));
                    } else if ("trips".equals(strNextName)) {
                        TypeAdapter<List<DirectionsRoute>> adapter3 = this.list__directionsRoute_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsRoute.class));
                            this.list__directionsRoute_adapter = adapter3;
                        }
                        builder.trips(adapter3.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, OptimizationResponse optimizationResponse) throws IOException {
            if (optimizationResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("code");
            if (optimizationResponse.code() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, optimizationResponse.code());
            }
            jsonWriter.name(Constants.RouteResponse.KEY_WAYPOINTS);
            if (optimizationResponse.waypoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<OptimizationWaypoint>> adapter2 = this.list__optimizationWaypoint_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, OptimizationWaypoint.class));
                    this.list__optimizationWaypoint_adapter = adapter2;
                }
                adapter2.write(jsonWriter, optimizationResponse.waypoints());
            }
            jsonWriter.name("trips");
            if (optimizationResponse.trips() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<DirectionsRoute>> adapter3 = this.list__directionsRoute_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsRoute.class));
                    this.list__directionsRoute_adapter = adapter3;
                }
                adapter3.write(jsonWriter, optimizationResponse.trips());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_OptimizationResponse(@Nullable String str, @Nullable List<OptimizationWaypoint> list, @Nullable List<DirectionsRoute> list2) {
        new OptimizationResponse(str, list, list2) { // from class: com.mapbox.api.optimization.v1.models.$AutoValue_OptimizationResponse
            private final String code;
            private final List<DirectionsRoute> trips;
            private final List<OptimizationWaypoint> waypoints;

            /* JADX INFO: renamed from: com.mapbox.api.optimization.v1.models.$AutoValue_OptimizationResponse$Builder */
            static class Builder extends OptimizationResponse.Builder {
                private String code;
                private List<DirectionsRoute> trips;
                private List<OptimizationWaypoint> waypoints;

                @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse.Builder
                public OptimizationResponse build() {
                    return new AutoValue_OptimizationResponse(this.code, this.waypoints, this.trips);
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse.Builder
                public OptimizationResponse.Builder code(@Nullable String str) {
                    this.code = str;
                    return this;
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse.Builder
                public OptimizationResponse.Builder trips(@Nullable List<DirectionsRoute> list) {
                    this.trips = list;
                    return this;
                }

                @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse.Builder
                public OptimizationResponse.Builder waypoints(@Nullable List<OptimizationWaypoint> list) {
                    this.waypoints = list;
                    return this;
                }

                Builder() {
                }

                private Builder(OptimizationResponse optimizationResponse) {
                    this.code = optimizationResponse.code();
                    this.waypoints = optimizationResponse.waypoints();
                    this.trips = optimizationResponse.trips();
                }
            }

            {
                this.code = str;
                this.waypoints = list;
                this.trips = list2;
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse
            @Nullable
            public String code() {
                return this.code;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof OptimizationResponse)) {
                    return false;
                }
                OptimizationResponse optimizationResponse = (OptimizationResponse) obj;
                String str2 = this.code;
                if (str2 != null ? str2.equals(optimizationResponse.code()) : optimizationResponse.code() == null) {
                    List<OptimizationWaypoint> list3 = this.waypoints;
                    if (list3 != null ? list3.equals(optimizationResponse.waypoints()) : optimizationResponse.waypoints() == null) {
                        List<DirectionsRoute> list4 = this.trips;
                        if (list4 == null) {
                            if (optimizationResponse.trips() == null) {
                                return true;
                            }
                        } else if (list4.equals(optimizationResponse.trips())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                String str2 = this.code;
                int iHashCode = ((str2 == null ? 0 : str2.hashCode()) ^ 1000003) * 1000003;
                List<OptimizationWaypoint> list3 = this.waypoints;
                int iHashCode2 = (iHashCode ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                List<DirectionsRoute> list4 = this.trips;
                return iHashCode2 ^ (list4 != null ? list4.hashCode() : 0);
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse
            public OptimizationResponse.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "OptimizationResponse{code=" + this.code + ", waypoints=" + this.waypoints + ", trips=" + this.trips + "}";
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse
            @Nullable
            public List<DirectionsRoute> trips() {
                return this.trips;
            }

            @Override // com.mapbox.api.optimization.v1.models.OptimizationResponse
            @Nullable
            public List<OptimizationWaypoint> waypoints() {
                return this.waypoints;
            }
        };
    }
}
