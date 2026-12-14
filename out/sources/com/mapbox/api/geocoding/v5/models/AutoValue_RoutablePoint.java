package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RoutablePoint extends C$AutoValue_RoutablePoint {

    static final class GsonTypeAdapter extends TypeAdapter<RoutablePoint> {
        private volatile TypeAdapter<double[]> array__double_adapter;
        private final Gson gson;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RoutablePoint)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RoutablePoint read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_RoutablePoint.Builder builder = new C$AutoValue_RoutablePoint.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("name")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.name(adapter.read2(jsonReader));
                    } else if (strNextName.equals("coordinates")) {
                        TypeAdapter<double[]> adapter2 = this.array__double_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(double[].class);
                            this.array__double_adapter = adapter2;
                        }
                        builder.rawCoordinate(adapter2.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, RoutablePoint routablePoint) throws IOException {
            if (routablePoint == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("name");
            if (routablePoint.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, routablePoint.name());
            }
            jsonWriter.name("coordinates");
            if (routablePoint.rawCoordinate() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<double[]> adapter2 = this.array__double_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(double[].class);
                    this.array__double_adapter = adapter2;
                }
                adapter2.write(jsonWriter, routablePoint.rawCoordinate());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RoutablePoint(@Nullable final String str, @Nullable final double[] dArr) {
        new RoutablePoint(str, dArr) { // from class: com.mapbox.api.geocoding.v5.models.$AutoValue_RoutablePoint
            private final String name;
            private final double[] rawCoordinate;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v5.models.$AutoValue_RoutablePoint$Builder */
            static class Builder extends RoutablePoint.Builder {
                private String name;
                private double[] rawCoordinate;

                @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint.Builder
                public RoutablePoint build() {
                    return new AutoValue_RoutablePoint(this.name, this.rawCoordinate);
                }

                @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint.Builder
                public RoutablePoint.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint.Builder
                public RoutablePoint.Builder rawCoordinate(@Nullable double[] dArr) {
                    this.rawCoordinate = dArr;
                    return this;
                }

                Builder() {
                }

                private Builder(RoutablePoint routablePoint) {
                    this.name = routablePoint.name();
                    this.rawCoordinate = routablePoint.rawCoordinate();
                }
            }

            {
                this.name = str;
                this.rawCoordinate = dArr;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RoutablePoint)) {
                    return false;
                }
                RoutablePoint routablePoint = (RoutablePoint) obj;
                String str2 = this.name;
                if (str2 != null ? str2.equals(routablePoint.name()) : routablePoint.name() == null) {
                    if (Arrays.equals(this.rawCoordinate, routablePoint instanceof C$AutoValue_RoutablePoint ? ((C$AutoValue_RoutablePoint) routablePoint).rawCoordinate : routablePoint.rawCoordinate())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                String str2 = this.name;
                return (((str2 == null ? 0 : str2.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.rawCoordinate);
            }

            @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint
            @Nullable
            @SerializedName("name")
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint
            @Nullable
            @SerializedName("coordinates")
            double[] rawCoordinate() {
                return this.rawCoordinate;
            }

            @Override // com.mapbox.api.geocoding.v5.models.RoutablePoint
            public RoutablePoint.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RoutablePoint{name=" + this.name + ", rawCoordinate=" + Arrays.toString(this.rawCoordinate) + "}";
            }
        };
    }
}
