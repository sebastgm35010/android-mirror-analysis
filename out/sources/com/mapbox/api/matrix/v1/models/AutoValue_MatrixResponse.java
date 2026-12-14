package com.mapbox.api.matrix.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MatrixResponse extends C$AutoValue_MatrixResponse {

    static final class GsonTypeAdapter extends TypeAdapter<MatrixResponse> {
        private final Gson gson;
        private volatile TypeAdapter<List<Double[]>> list__array__double_adapter;
        private volatile TypeAdapter<List<DirectionsWaypoint>> list__directionsWaypoint_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MatrixResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MatrixResponse read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MatrixResponse.Builder builder = MatrixResponse.builder();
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
                    } else if ("destinations".equals(strNextName)) {
                        TypeAdapter<List<DirectionsWaypoint>> adapter2 = this.list__directionsWaypoint_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                            this.list__directionsWaypoint_adapter = adapter2;
                        }
                        builder.destinations(adapter2.read2(jsonReader));
                    } else if ("sources".equals(strNextName)) {
                        TypeAdapter<List<DirectionsWaypoint>> adapter3 = this.list__directionsWaypoint_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                            this.list__directionsWaypoint_adapter = adapter3;
                        }
                        builder.sources(adapter3.read2(jsonReader));
                    } else if ("durations".equals(strNextName)) {
                        TypeAdapter<List<Double[]>> adapter4 = this.list__array__double_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double[].class));
                            this.list__array__double_adapter = adapter4;
                        }
                        builder.durations(adapter4.read2(jsonReader));
                    } else if ("distances".equals(strNextName)) {
                        TypeAdapter<List<Double[]>> adapter5 = this.list__array__double_adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double[].class));
                            this.list__array__double_adapter = adapter5;
                        }
                        builder.distances(adapter5.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, MatrixResponse matrixResponse) throws IOException {
            if (matrixResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("code");
            if (matrixResponse.code() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, matrixResponse.code());
            }
            jsonWriter.name("destinations");
            if (matrixResponse.destinations() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<DirectionsWaypoint>> adapter2 = this.list__directionsWaypoint_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                    this.list__directionsWaypoint_adapter = adapter2;
                }
                adapter2.write(jsonWriter, matrixResponse.destinations());
            }
            jsonWriter.name("sources");
            if (matrixResponse.sources() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<DirectionsWaypoint>> adapter3 = this.list__directionsWaypoint_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                    this.list__directionsWaypoint_adapter = adapter3;
                }
                adapter3.write(jsonWriter, matrixResponse.sources());
            }
            jsonWriter.name("durations");
            if (matrixResponse.durations() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double[]>> adapter4 = this.list__array__double_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double[].class));
                    this.list__array__double_adapter = adapter4;
                }
                adapter4.write(jsonWriter, matrixResponse.durations());
            }
            jsonWriter.name("distances");
            if (matrixResponse.distances() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double[]>> adapter5 = this.list__array__double_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double[].class));
                    this.list__array__double_adapter = adapter5;
                }
                adapter5.write(jsonWriter, matrixResponse.distances());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MatrixResponse(String str, @Nullable List<DirectionsWaypoint> list, @Nullable List<DirectionsWaypoint> list2, @Nullable List<Double[]> list3, @Nullable List<Double[]> list4) {
        new MatrixResponse(str, list, list2, list3, list4) { // from class: com.mapbox.api.matrix.v1.models.$AutoValue_MatrixResponse
            private final String code;
            private final List<DirectionsWaypoint> destinations;
            private final List<Double[]> distances;
            private final List<Double[]> durations;
            private final List<DirectionsWaypoint> sources;

            /* JADX INFO: renamed from: com.mapbox.api.matrix.v1.models.$AutoValue_MatrixResponse$Builder */
            static class Builder extends MatrixResponse.Builder {
                private String code;
                private List<DirectionsWaypoint> destinations;
                private List<Double[]> distances;
                private List<Double[]> durations;
                private List<DirectionsWaypoint> sources;

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse build() {
                    String str = "";
                    if (this.code == null) {
                        str = " code";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_MatrixResponse(this.code, this.destinations, this.sources, this.durations, this.distances);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse.Builder code(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null code");
                    }
                    this.code = str;
                    return this;
                }

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse.Builder destinations(@Nullable List<DirectionsWaypoint> list) {
                    this.destinations = list;
                    return this;
                }

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse.Builder distances(@Nullable List<Double[]> list) {
                    this.distances = list;
                    return this;
                }

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse.Builder durations(@Nullable List<Double[]> list) {
                    this.durations = list;
                    return this;
                }

                @Override // com.mapbox.api.matrix.v1.models.MatrixResponse.Builder
                public MatrixResponse.Builder sources(@Nullable List<DirectionsWaypoint> list) {
                    this.sources = list;
                    return this;
                }

                Builder() {
                }

                private Builder(MatrixResponse matrixResponse) {
                    this.code = matrixResponse.code();
                    this.destinations = matrixResponse.destinations();
                    this.sources = matrixResponse.sources();
                    this.durations = matrixResponse.durations();
                    this.distances = matrixResponse.distances();
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null code");
                }
                this.code = str;
                this.destinations = list;
                this.sources = list2;
                this.durations = list3;
                this.distances = list4;
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            @NonNull
            public String code() {
                return this.code;
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            @Nullable
            public List<DirectionsWaypoint> destinations() {
                return this.destinations;
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            @Nullable
            public List<Double[]> distances() {
                return this.distances;
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            @Nullable
            public List<Double[]> durations() {
                return this.durations;
            }

            public boolean equals(Object obj) {
                List<DirectionsWaypoint> list5;
                List<DirectionsWaypoint> list6;
                List<Double[]> list7;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MatrixResponse)) {
                    return false;
                }
                MatrixResponse matrixResponse = (MatrixResponse) obj;
                if (this.code.equals(matrixResponse.code()) && ((list5 = this.destinations) != null ? list5.equals(matrixResponse.destinations()) : matrixResponse.destinations() == null) && ((list6 = this.sources) != null ? list6.equals(matrixResponse.sources()) : matrixResponse.sources() == null) && ((list7 = this.durations) != null ? list7.equals(matrixResponse.durations()) : matrixResponse.durations() == null)) {
                    List<Double[]> list8 = this.distances;
                    if (list8 == null) {
                        if (matrixResponse.distances() == null) {
                            return true;
                        }
                    } else if (list8.equals(matrixResponse.distances())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int iHashCode = (this.code.hashCode() ^ 1000003) * 1000003;
                List<DirectionsWaypoint> list5 = this.destinations;
                int iHashCode2 = (iHashCode ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
                List<DirectionsWaypoint> list6 = this.sources;
                int iHashCode3 = (iHashCode2 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003;
                List<Double[]> list7 = this.durations;
                int iHashCode4 = (iHashCode3 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
                List<Double[]> list8 = this.distances;
                return iHashCode4 ^ (list8 != null ? list8.hashCode() : 0);
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            @Nullable
            public List<DirectionsWaypoint> sources() {
                return this.sources;
            }

            @Override // com.mapbox.api.matrix.v1.models.MatrixResponse
            public MatrixResponse.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MatrixResponse{code=" + this.code + ", destinations=" + this.destinations + ", sources=" + this.sources + ", durations=" + this.durations + ", distances=" + this.distances + "}";
            }
        };
    }
}
