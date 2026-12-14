package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6RoutablePoint extends C$AutoValue_V6RoutablePoint {

    static final class GsonTypeAdapter extends TypeAdapter<V6RoutablePoint> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6RoutablePoint)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6RoutablePoint read2(JsonReader jsonReader) throws IOException {
            Double d7 = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            Double d8 = null;
            String str = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "latitude":
                            TypeAdapter<Double> adapter = this.double__adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter;
                            }
                            d8 = adapter.read2(jsonReader);
                            break;
                        case "name":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            str = adapter2.read2(jsonReader);
                            break;
                        case "longitude":
                            TypeAdapter<Double> adapter3 = this.double__adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter3;
                            }
                            d7 = adapter3.read2(jsonReader);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } else {
                    jsonReader.nextNull();
                }
            }
            jsonReader.endObject();
            return new AutoValue_V6RoutablePoint(d7, d8, str);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6RoutablePoint v6RoutablePoint) throws IOException {
            if (v6RoutablePoint == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name(EasyDriveProp.LIT);
            if (v6RoutablePoint.longitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter = this.double__adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter;
                }
                adapter.write(jsonWriter, v6RoutablePoint.longitude());
            }
            jsonWriter.name(EasyDriveProp.LAT);
            if (v6RoutablePoint.latitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6RoutablePoint.latitude());
            }
            jsonWriter.name("name");
            if (v6RoutablePoint.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6RoutablePoint.name());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6RoutablePoint(final Double d7, final Double d8, @Nullable final String str) {
        new V6RoutablePoint(d7, d8, str) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6RoutablePoint
            private final Double latitude;
            private final Double longitude;
            private final String name;

            {
                if (d7 == null) {
                    throw new NullPointerException("Null longitude");
                }
                this.longitude = d7;
                if (d8 == null) {
                    throw new NullPointerException("Null latitude");
                }
                this.latitude = d8;
                this.name = str;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6RoutablePoint)) {
                    return false;
                }
                V6RoutablePoint v6RoutablePoint = (V6RoutablePoint) obj;
                if (this.longitude.equals(v6RoutablePoint.longitude()) && this.latitude.equals(v6RoutablePoint.latitude())) {
                    String str2 = this.name;
                    if (str2 == null) {
                        if (v6RoutablePoint.name() == null) {
                            return true;
                        }
                    } else if (str2.equals(v6RoutablePoint.name())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int iHashCode = (((this.longitude.hashCode() ^ 1000003) * 1000003) ^ this.latitude.hashCode()) * 1000003;
                String str2 = this.name;
                return iHashCode ^ (str2 == null ? 0 : str2.hashCode());
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6RoutablePoint
            @NonNull
            @SerializedName(EasyDriveProp.LAT)
            public Double latitude() {
                return this.latitude;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6RoutablePoint
            @NonNull
            @SerializedName(EasyDriveProp.LIT)
            public Double longitude() {
                return this.longitude;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6RoutablePoint
            @Nullable
            @SerializedName("name")
            public String name() {
                return this.name;
            }

            public String toString() {
                return "V6RoutablePoint{longitude=" + this.longitude + ", latitude=" + this.latitude + ", name=" + this.name + "}";
            }
        };
    }
}
