package com.mapbox.api.matching.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapMatchingResponse extends C$AutoValue_MapMatchingResponse {

    static final class GsonTypeAdapter extends TypeAdapter<MapMatchingResponse> {
        private final Gson gson;
        private volatile TypeAdapter<List<MapMatchingMatching>> list__mapMatchingMatching_adapter;
        private volatile TypeAdapter<List<MapMatchingTracepoint>> list__mapMatchingTracepoint_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapMatchingResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapMatchingResponse read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapMatchingResponse.Builder builder = MapMatchingResponse.builder();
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
                    } else if (CrashHianalyticsData.MESSAGE.equals(strNextName)) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.message(adapter2.read2(jsonReader));
                    } else if ("matchings".equals(strNextName)) {
                        TypeAdapter<List<MapMatchingMatching>> adapter3 = this.list__mapMatchingMatching_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MapMatchingMatching.class));
                            this.list__mapMatchingMatching_adapter = adapter3;
                        }
                        builder.matchings(adapter3.read2(jsonReader));
                    } else if ("tracepoints".equals(strNextName)) {
                        TypeAdapter<List<MapMatchingTracepoint>> adapter4 = this.list__mapMatchingTracepoint_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MapMatchingTracepoint.class));
                            this.list__mapMatchingTracepoint_adapter = adapter4;
                        }
                        builder.tracepoints(adapter4.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, MapMatchingResponse mapMatchingResponse) throws IOException {
            if (mapMatchingResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("code");
            if (mapMatchingResponse.code() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, mapMatchingResponse.code());
            }
            jsonWriter.name(CrashHianalyticsData.MESSAGE);
            if (mapMatchingResponse.message() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, mapMatchingResponse.message());
            }
            jsonWriter.name("matchings");
            if (mapMatchingResponse.matchings() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<MapMatchingMatching>> adapter3 = this.list__mapMatchingMatching_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MapMatchingMatching.class));
                    this.list__mapMatchingMatching_adapter = adapter3;
                }
                adapter3.write(jsonWriter, mapMatchingResponse.matchings());
            }
            jsonWriter.name("tracepoints");
            if (mapMatchingResponse.tracepoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<MapMatchingTracepoint>> adapter4 = this.list__mapMatchingTracepoint_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MapMatchingTracepoint.class));
                    this.list__mapMatchingTracepoint_adapter = adapter4;
                }
                adapter4.write(jsonWriter, mapMatchingResponse.tracepoints());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapMatchingResponse(String str, @Nullable String str2, @Nullable List<MapMatchingMatching> list, @Nullable List<MapMatchingTracepoint> list2) {
        new MapMatchingResponse(str, str2, list, list2) { // from class: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingResponse
            private final String code;
            private final List<MapMatchingMatching> matchings;
            private final String message;
            private final List<MapMatchingTracepoint> tracepoints;

            /* JADX INFO: renamed from: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingResponse$Builder */
            static class Builder extends MapMatchingResponse.Builder {
                private String code;
                private List<MapMatchingMatching> matchings;
                private String message;
                private List<MapMatchingTracepoint> tracepoints;

                @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse.Builder
                public MapMatchingResponse build() {
                    String str = "";
                    if (this.code == null) {
                        str = " code";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_MapMatchingResponse(this.code, this.message, this.matchings, this.tracepoints);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse.Builder
                public MapMatchingResponse.Builder code(@Nullable String str) {
                    if (str == null) {
                        throw new NullPointerException("Null code");
                    }
                    this.code = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse.Builder
                public MapMatchingResponse.Builder matchings(@Nullable List<MapMatchingMatching> list) {
                    this.matchings = list;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse.Builder
                public MapMatchingResponse.Builder message(@Nullable String str) {
                    this.message = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse.Builder
                public MapMatchingResponse.Builder tracepoints(@Nullable List<MapMatchingTracepoint> list) {
                    this.tracepoints = list;
                    return this;
                }

                Builder() {
                }

                private Builder(MapMatchingResponse mapMatchingResponse) {
                    this.code = mapMatchingResponse.code();
                    this.message = mapMatchingResponse.message();
                    this.matchings = mapMatchingResponse.matchings();
                    this.tracepoints = mapMatchingResponse.tracepoints();
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null code");
                }
                this.code = str;
                this.message = str2;
                this.matchings = list;
                this.tracepoints = list2;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse
            @NonNull
            public String code() {
                return this.code;
            }

            public boolean equals(Object obj) {
                String str3;
                List<MapMatchingMatching> list3;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapMatchingResponse)) {
                    return false;
                }
                MapMatchingResponse mapMatchingResponse = (MapMatchingResponse) obj;
                if (this.code.equals(mapMatchingResponse.code()) && ((str3 = this.message) != null ? str3.equals(mapMatchingResponse.message()) : mapMatchingResponse.message() == null) && ((list3 = this.matchings) != null ? list3.equals(mapMatchingResponse.matchings()) : mapMatchingResponse.matchings() == null)) {
                    List<MapMatchingTracepoint> list4 = this.tracepoints;
                    if (list4 == null) {
                        if (mapMatchingResponse.tracepoints() == null) {
                            return true;
                        }
                    } else if (list4.equals(mapMatchingResponse.tracepoints())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int iHashCode = (this.code.hashCode() ^ 1000003) * 1000003;
                String str3 = this.message;
                int iHashCode2 = (iHashCode ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
                List<MapMatchingMatching> list3 = this.matchings;
                int iHashCode3 = (iHashCode2 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                List<MapMatchingTracepoint> list4 = this.tracepoints;
                return iHashCode3 ^ (list4 != null ? list4.hashCode() : 0);
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse
            @Nullable
            public List<MapMatchingMatching> matchings() {
                return this.matchings;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse
            @Nullable
            public String message() {
                return this.message;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse
            public MapMatchingResponse.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MapMatchingResponse{code=" + this.code + ", message=" + this.message + ", matchings=" + this.matchings + ", tracepoints=" + this.tracepoints + "}";
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingResponse
            @Nullable
            public List<MapMatchingTracepoint> tracepoints() {
                return this.tracepoints;
            }
        };
    }
}
