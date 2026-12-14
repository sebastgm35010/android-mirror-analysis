package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.NonNull;
import com.google.android.gms.actions.SearchIntents;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_GeocodingResponse extends C$AutoValue_GeocodingResponse {

    static final class GsonTypeAdapter extends TypeAdapter<GeocodingResponse> {
        private final Gson gson;
        private volatile TypeAdapter<List<CarmenFeature>> list__carmenFeature_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(GeocodingResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public GeocodingResponse read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            GeocodingResponse.Builder builder = GeocodingResponse.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("type".equals(strNextName)) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.type(adapter.read2(jsonReader));
                    } else if (SearchIntents.EXTRA_QUERY.equals(strNextName)) {
                        TypeAdapter<List<String>> adapter2 = this.list__string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                            this.list__string_adapter = adapter2;
                        }
                        builder.query(adapter2.read2(jsonReader));
                    } else if ("features".equals(strNextName)) {
                        TypeAdapter<List<CarmenFeature>> adapter3 = this.list__carmenFeature_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, CarmenFeature.class));
                            this.list__carmenFeature_adapter = adapter3;
                        }
                        builder.features(adapter3.read2(jsonReader));
                    } else if ("attribution".equals(strNextName)) {
                        TypeAdapter<String> adapter4 = this.string_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter4;
                        }
                        builder.attribution(adapter4.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, GeocodingResponse geocodingResponse) throws IOException {
            if (geocodingResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("type");
            if (geocodingResponse.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, geocodingResponse.type());
            }
            jsonWriter.name(SearchIntents.EXTRA_QUERY);
            if (geocodingResponse.query() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter2 = this.list__string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, geocodingResponse.query());
            }
            jsonWriter.name("features");
            if (geocodingResponse.features() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<CarmenFeature>> adapter3 = this.list__carmenFeature_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, CarmenFeature.class));
                    this.list__carmenFeature_adapter = adapter3;
                }
                adapter3.write(jsonWriter, geocodingResponse.features());
            }
            jsonWriter.name("attribution");
            if (geocodingResponse.attribution() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, geocodingResponse.attribution());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_GeocodingResponse(String str, List<String> list, List<CarmenFeature> list2, String str2) {
        new GeocodingResponse(str, list, list2, str2) { // from class: com.mapbox.api.geocoding.v5.models.$AutoValue_GeocodingResponse
            private final String attribution;
            private final List<CarmenFeature> features;
            private final List<String> query;
            private final String type;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v5.models.$AutoValue_GeocodingResponse$Builder */
            static class Builder extends GeocodingResponse.Builder {
                private String attribution;
                private List<CarmenFeature> features;
                private List<String> query;
                private String type;

                @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse.Builder
                public GeocodingResponse.Builder attribution(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null attribution");
                    }
                    this.attribution = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse.Builder
                public GeocodingResponse build() {
                    String str = "";
                    if (this.type == null) {
                        str = " type";
                    }
                    if (this.query == null) {
                        str = str + " query";
                    }
                    if (this.features == null) {
                        str = str + " features";
                    }
                    if (this.attribution == null) {
                        str = str + " attribution";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_GeocodingResponse(this.type, this.query, this.features, this.attribution);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse.Builder
                public GeocodingResponse.Builder features(List<CarmenFeature> list) {
                    if (list == null) {
                        throw new NullPointerException("Null features");
                    }
                    this.features = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse.Builder
                public GeocodingResponse.Builder query(List<String> list) {
                    if (list == null) {
                        throw new NullPointerException("Null query");
                    }
                    this.query = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse.Builder
                GeocodingResponse.Builder type(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null type");
                    }
                    this.type = str;
                    return this;
                }

                Builder() {
                }

                private Builder(GeocodingResponse geocodingResponse) {
                    this.type = geocodingResponse.type();
                    this.query = geocodingResponse.query();
                    this.features = geocodingResponse.features();
                    this.attribution = geocodingResponse.attribution();
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null type");
                }
                this.type = str;
                if (list == null) {
                    throw new NullPointerException("Null query");
                }
                this.query = list;
                if (list2 == null) {
                    throw new NullPointerException("Null features");
                }
                this.features = list2;
                if (str2 == null) {
                    throw new NullPointerException("Null attribution");
                }
                this.attribution = str2;
            }

            @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse
            @NonNull
            public String attribution() {
                return this.attribution;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof GeocodingResponse)) {
                    return false;
                }
                GeocodingResponse geocodingResponse = (GeocodingResponse) obj;
                return this.type.equals(geocodingResponse.type()) && this.query.equals(geocodingResponse.query()) && this.features.equals(geocodingResponse.features()) && this.attribution.equals(geocodingResponse.attribution());
            }

            @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse
            @NonNull
            public List<CarmenFeature> features() {
                return this.features;
            }

            public int hashCode() {
                return ((((((this.type.hashCode() ^ 1000003) * 1000003) ^ this.query.hashCode()) * 1000003) ^ this.features.hashCode()) * 1000003) ^ this.attribution.hashCode();
            }

            @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse
            @NonNull
            public List<String> query() {
                return this.query;
            }

            @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse
            public GeocodingResponse.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "GeocodingResponse{type=" + this.type + ", query=" + this.query + ", features=" + this.features + ", attribution=" + this.attribution + "}";
            }

            @Override // com.mapbox.api.geocoding.v5.models.GeocodingResponse
            @NonNull
            public String type() {
                return this.type;
            }
        };
    }
}
