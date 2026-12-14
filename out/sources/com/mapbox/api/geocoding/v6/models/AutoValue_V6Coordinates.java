package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.common.location.LiveTrackingClientSettings;
import java.io.IOException;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6Coordinates extends C$AutoValue_V6Coordinates {

    static final class GsonTypeAdapter extends TypeAdapter<V6Coordinates> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<List<V6RoutablePoint>> list__v6RoutablePoint_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6Coordinates)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6Coordinates read2(JsonReader jsonReader) throws IOException {
            Double d7 = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            Double d8 = null;
            String str = null;
            List<V6RoutablePoint> list = null;
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "accuracy":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            str = adapter.read2(jsonReader);
                            break;
                        case "latitude":
                            TypeAdapter<Double> adapter2 = this.double__adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter2;
                            }
                            d8 = adapter2.read2(jsonReader);
                            break;
                        case "longitude":
                            TypeAdapter<Double> adapter3 = this.double__adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter3;
                            }
                            d7 = adapter3.read2(jsonReader);
                            break;
                        case "routable_points":
                            TypeAdapter<List<V6RoutablePoint>> adapter4 = this.list__v6RoutablePoint_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6RoutablePoint.class));
                                this.list__v6RoutablePoint_adapter = adapter4;
                            }
                            list = adapter4.read2(jsonReader);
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
            return new AutoValue_V6Coordinates(d7, d8, str, list);
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6Coordinates v6Coordinates) throws IOException {
            if (v6Coordinates == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name(EasyDriveProp.LIT);
            if (v6Coordinates.longitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter = this.double__adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter;
                }
                adapter.write(jsonWriter, v6Coordinates.longitude());
            }
            jsonWriter.name(EasyDriveProp.LAT);
            if (v6Coordinates.latitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6Coordinates.latitude());
            }
            jsonWriter.name(LiveTrackingClientSettings.ACCURACY);
            if (v6Coordinates.accuracy() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6Coordinates.accuracy());
            }
            jsonWriter.name("routable_points");
            if (v6Coordinates.routablePoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<V6RoutablePoint>> adapter4 = this.list__v6RoutablePoint_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, V6RoutablePoint.class));
                    this.list__v6RoutablePoint_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6Coordinates.routablePoints());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6Coordinates(final Double d7, final Double d8, @Nullable final String str, @Nullable final List<V6RoutablePoint> list) {
        new V6Coordinates(d7, d8, str, list) { // from class: com.mapbox.api.geocoding.v6.models.$AutoValue_V6Coordinates
            private final String accuracy;
            private final Double latitude;
            private final Double longitude;
            private final List<V6RoutablePoint> routablePoints;

            {
                if (d7 == null) {
                    throw new NullPointerException("Null longitude");
                }
                this.longitude = d7;
                if (d8 == null) {
                    throw new NullPointerException("Null latitude");
                }
                this.latitude = d8;
                this.accuracy = str;
                this.routablePoints = list;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Coordinates
            @Nullable
            @SerializedName(LiveTrackingClientSettings.ACCURACY)
            public String accuracy() {
                return this.accuracy;
            }

            public boolean equals(Object obj) {
                String str2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6Coordinates)) {
                    return false;
                }
                V6Coordinates v6Coordinates = (V6Coordinates) obj;
                if (this.longitude.equals(v6Coordinates.longitude()) && this.latitude.equals(v6Coordinates.latitude()) && ((str2 = this.accuracy) != null ? str2.equals(v6Coordinates.accuracy()) : v6Coordinates.accuracy() == null)) {
                    List<V6RoutablePoint> list2 = this.routablePoints;
                    if (list2 == null) {
                        if (v6Coordinates.routablePoints() == null) {
                            return true;
                        }
                    } else if (list2.equals(v6Coordinates.routablePoints())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int iHashCode = (((this.longitude.hashCode() ^ 1000003) * 1000003) ^ this.latitude.hashCode()) * 1000003;
                String str2 = this.accuracy;
                int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
                List<V6RoutablePoint> list2 = this.routablePoints;
                return iHashCode2 ^ (list2 != null ? list2.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Coordinates
            @NonNull
            @SerializedName(EasyDriveProp.LAT)
            public Double latitude() {
                return this.latitude;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Coordinates
            @NonNull
            @SerializedName(EasyDriveProp.LIT)
            public Double longitude() {
                return this.longitude;
            }

            @Override // com.mapbox.api.geocoding.v6.models.V6Coordinates
            @Nullable
            @SerializedName("routable_points")
            public List<V6RoutablePoint> routablePoints() {
                return this.routablePoints;
            }

            public String toString() {
                return "V6Coordinates{longitude=" + this.longitude + ", latitude=" + this.latitude + ", accuracy=" + this.accuracy + ", routablePoints=" + this.routablePoints + "}";
            }
        };
    }
}
