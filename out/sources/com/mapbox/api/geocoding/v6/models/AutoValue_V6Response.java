package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6Response extends C$AutoValue_V6Response {

    static final class GsonTypeAdapter extends TypeAdapter<V6Response> {
        private final Gson gson;
        private volatile TypeAdapter<List<V6Feature>> list__v6Feature_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6Response)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6Response read2(JsonReader jsonReader) throws IOException {
            String str = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            List<V6Feature> list = null;
            String str2 = null;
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
                        str = adapter.read2(jsonReader);
                    } else if ("features".equals(strNextName)) {
                        TypeAdapter<List<V6Feature>> adapter2 = this.list__v6Feature_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6Feature.class));
                            this.list__v6Feature_adapter = adapter2;
                        }
                        list = adapter2.read2(jsonReader);
                    } else if ("attribution".equals(strNextName)) {
                        TypeAdapter<String> adapter3 = this.string_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter3;
                        }
                        str2 = adapter3.read2(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return new AutoValue_V6Response(str, list, str2);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6Response v6Response) throws IOException {
            if (v6Response == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("type");
            if (v6Response.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6Response.type());
            }
            jsonWriter.name("features");
            if (v6Response.features() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<V6Feature>> adapter2 = this.list__v6Feature_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6Feature.class));
                    this.list__v6Feature_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6Response.features());
            }
            jsonWriter.name("attribution");
            if (v6Response.attribution() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6Response.attribution());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6Response(final String str, final List<V6Feature> list, final String str2) {
        new V6Response(str, list, str2) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Response
            private final String attribution;
            private final List<V6Feature> features;
            private final String type;

            {
                if (str == null) {
                    throw new NullPointerException("Null type");
                }
                this.type = str;
                if (list == null) {
                    throw new NullPointerException("Null features");
                }
                this.features = list;
                if (str2 == null) {
                    throw new NullPointerException("Null attribution");
                }
                this.attribution = str2;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Response
            @NonNull
            public String attribution() {
                return this.attribution;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6Response)) {
                    return false;
                }
                V6Response v6Response = (V6Response) obj;
                return this.type.equals(v6Response.type()) && this.features.equals(v6Response.features()) && this.attribution.equals(v6Response.attribution());
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Response
            @NonNull
            public List<V6Feature> features() {
                return this.features;
            }

            public int hashCode() {
                return ((((this.type.hashCode() ^ 1000003) * 1000003) ^ this.features.hashCode()) * 1000003) ^ this.attribution.hashCode();
            }

            public String toString() {
                return "V6Response{type=" + this.type + ", features=" + this.features + ", attribution=" + this.attribution + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Response
            @NonNull
            public String type() {
                return this.type;
            }
        };
    }
}
