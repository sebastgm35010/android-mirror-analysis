package com.mapbox.api.matching.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapMatchingError extends C$AutoValue_MapMatchingError {

    static final class GsonTypeAdapter extends TypeAdapter<MapMatchingError> {
        private final Gson gson;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapMatchingError)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapMatchingError read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapMatchingError.Builder builder = MapMatchingError.builder();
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
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, MapMatchingError mapMatchingError) throws IOException {
            if (mapMatchingError == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("code");
            if (mapMatchingError.code() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, mapMatchingError.code());
            }
            jsonWriter.name(CrashHianalyticsData.MESSAGE);
            if (mapMatchingError.message() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, mapMatchingError.message());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapMatchingError(@Nullable final String str, @Nullable final String str2) {
        new MapMatchingError(str, str2) { // from class: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingError
            private final String code;
            private final String message;

            /* JADX INFO: renamed from: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingError$Builder */
            static class Builder extends MapMatchingError.Builder {
                private String code;
                private String message;

                Builder() {
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingError.Builder
                public MapMatchingError build() {
                    return new AutoValue_MapMatchingError(this.code, this.message);
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingError.Builder
                public MapMatchingError.Builder code(String str) {
                    this.code = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingError.Builder
                public MapMatchingError.Builder message(String str) {
                    this.message = str;
                    return this;
                }
            }

            {
                this.code = str;
                this.message = str2;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingError
            @Nullable
            public String code() {
                return this.code;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapMatchingError)) {
                    return false;
                }
                MapMatchingError mapMatchingError = (MapMatchingError) obj;
                String str3 = this.code;
                if (str3 != null ? str3.equals(mapMatchingError.code()) : mapMatchingError.code() == null) {
                    String str4 = this.message;
                    if (str4 == null) {
                        if (mapMatchingError.message() == null) {
                            return true;
                        }
                    } else if (str4.equals(mapMatchingError.message())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                String str3 = this.code;
                int iHashCode = ((str3 == null ? 0 : str3.hashCode()) ^ 1000003) * 1000003;
                String str4 = this.message;
                return iHashCode ^ (str4 != null ? str4.hashCode() : 0);
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingError
            @Nullable
            public String message() {
                return this.message;
            }

            public String toString() {
                return "MapMatchingError{code=" + this.code + ", message=" + this.message + "}";
            }
        };
    }
}
