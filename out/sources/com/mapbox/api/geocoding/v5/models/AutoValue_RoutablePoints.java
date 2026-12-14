package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RoutablePoints extends C$AutoValue_RoutablePoints {

    static final class GsonTypeAdapter extends TypeAdapter<RoutablePoints> {
        private final Gson gson;
        private volatile TypeAdapter<List<RoutablePoint>> list__routablePoint_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RoutablePoints)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RoutablePoints read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_RoutablePoints.Builder builder = new C$AutoValue_RoutablePoints.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("points")) {
                        TypeAdapter<List<RoutablePoint>> adapter = this.list__routablePoint_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, RoutablePoint.class));
                            this.list__routablePoint_adapter = adapter;
                        }
                        builder.points(adapter.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, RoutablePoints routablePoints) throws IOException {
            if (routablePoints == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("points");
            if (routablePoints.points() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<RoutablePoint>> adapter = this.list__routablePoint_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, RoutablePoint.class));
                    this.list__routablePoint_adapter = adapter;
                }
                adapter.write(jsonWriter, routablePoints.points());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RoutablePoints(@Nullable final List<RoutablePoint> list) {
        new RoutablePoints(list) { // from class: com.mapbox.api.geocoding.v5.models.$AutoValue_RoutablePoints
            private final List<RoutablePoint> points;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v5.models.$AutoValue_RoutablePoints$Builder */
            static class Builder extends RoutablePoints.Builder {
                private List<RoutablePoint> points;

                @Override // com.mapbox.api.geocoding.v5.models.RoutablePoints.Builder
                public RoutablePoints build() {
                    return new AutoValue_RoutablePoints(this.points);
                }

                @Override // com.mapbox.api.geocoding.v5.models.RoutablePoints.Builder
                public RoutablePoints.Builder points(@Nullable List<RoutablePoint> list) {
                    this.points = list;
                    return this;
                }

                Builder() {
                }

                private Builder(RoutablePoints routablePoints) {
                    this.points = routablePoints.points();
                }
            }

            {
                this.points = list;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RoutablePoints)) {
                    return false;
                }
                List<RoutablePoint> list2 = this.points;
                List<RoutablePoint> listPoints = ((RoutablePoints) obj).points();
                if (list2 == null) {
                    return listPoints == null;
                }
                return list2.equals(listPoints);
            }

            public int hashCode() {
                List<RoutablePoint> list2 = this.points;
                return (list2 == null ? 0 : list2.hashCode()) ^ 1000003;
            }

            @Override // com.mapbox.api.geocoding.v5.models.RoutablePoints
            @Nullable
            @SerializedName("points")
            public List<RoutablePoint> points() {
                return this.points;
            }

            @Override // com.mapbox.api.geocoding.v5.models.RoutablePoints
            public RoutablePoints.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RoutablePoints{points=" + this.points + "}";
            }
        };
    }
}
