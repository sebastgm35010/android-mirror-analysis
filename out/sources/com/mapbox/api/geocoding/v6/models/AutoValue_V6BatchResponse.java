package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.umeng.ccg.a;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6BatchResponse extends C$AutoValue_V6BatchResponse {

    static final class GsonTypeAdapter extends TypeAdapter<V6BatchResponse> {
        private final Gson gson;
        private volatile TypeAdapter<List<V6Response>> list__v6Response_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6BatchResponse)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6BatchResponse read2(JsonReader jsonReader) throws IOException {
            List<V6Response> list = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals(a.f46638v)) {
                        TypeAdapter<List<V6Response>> adapter = this.list__v6Response_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6Response.class));
                            this.list__v6Response_adapter = adapter;
                        }
                        list = adapter.read2(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return new AutoValue_V6BatchResponse(list);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6BatchResponse v6BatchResponse) throws IOException {
            if (v6BatchResponse == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name(a.f46638v);
            if (v6BatchResponse.responses() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<V6Response>> adapter = this.list__v6Response_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6Response.class));
                    this.list__v6Response_adapter = adapter;
                }
                adapter.write(jsonWriter, v6BatchResponse.responses());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6BatchResponse(final List<V6Response> list) {
        new V6BatchResponse(list) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6BatchResponse
            private final List<V6Response> responses;

            {
                if (list == null) {
                    throw new NullPointerException("Null responses");
                }
                this.responses = list;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof V6BatchResponse) {
                    return this.responses.equals(((V6BatchResponse) obj).responses());
                }
                return false;
            }

            public int hashCode() {
                return this.responses.hashCode() ^ 1000003;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6BatchResponse
            @NonNull
            @SerializedName(a.f46638v)
            public List<V6Response> responses() {
                return this.responses;
            }

            public String toString() {
                return "V6BatchResponse{responses=" + this.responses + "}";
            }
        };
    }
}
