package com.mapbox.api.geocoding.v6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.maps.MapboxMap;
import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6ReverseGeocodingRequestOptions extends C$AutoValue_V6ReverseGeocodingRequestOptions {

    static final class GsonTypeAdapter extends TypeAdapter<V6ReverseGeocodingRequestOptions> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6ReverseGeocodingRequestOptions)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6ReverseGeocodingRequestOptions read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6ReverseGeocodingRequestOptions.Builder builder = new C$AutoValue_V6ReverseGeocodingRequestOptions.Builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "language":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.language(adapter.read2(jsonReader));
                            break;
                        case "latitude":
                            TypeAdapter<Double> adapter2 = this.double__adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter2;
                            }
                            builder.latitude(adapter2.read2(jsonReader));
                            break;
                        case "limit":
                            TypeAdapter<Integer> adapter3 = this.integer_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter3;
                            }
                            builder.limit(adapter3.read2(jsonReader));
                            break;
                        case "types":
                            TypeAdapter<List<String>> adapter4 = this.list__string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                this.list__string_adapter = adapter4;
                            }
                            builder.types(adapter4.read2(jsonReader));
                            break;
                        case "longitude":
                            TypeAdapter<Double> adapter5 = this.double__adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter5;
                            }
                            builder.longitude(adapter5.read2(jsonReader));
                            break;
                        case "country":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.country(adapter6.read2(jsonReader));
                            break;
                        case "worldview":
                            TypeAdapter<String> adapter7 = this.string_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter7;
                            }
                            builder.worldview(adapter7.read2(jsonReader));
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
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, V6ReverseGeocodingRequestOptions v6ReverseGeocodingRequestOptions) throws IOException {
            if (v6ReverseGeocodingRequestOptions == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name(EasyDriveProp.LIT);
            if (v6ReverseGeocodingRequestOptions.longitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter = this.double__adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter;
                }
                adapter.write(jsonWriter, v6ReverseGeocodingRequestOptions.longitude());
            }
            jsonWriter.name(EasyDriveProp.LAT);
            if (v6ReverseGeocodingRequestOptions.latitude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6ReverseGeocodingRequestOptions.latitude());
            }
            jsonWriter.name("country");
            if (v6ReverseGeocodingRequestOptions.country() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6ReverseGeocodingRequestOptions.country());
            }
            jsonWriter.name(bc.N);
            if (v6ReverseGeocodingRequestOptions.language() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6ReverseGeocodingRequestOptions.language());
            }
            jsonWriter.name(MapboxMap.QFE_LIMIT);
            if (v6ReverseGeocodingRequestOptions.limit() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter5 = this.integer_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter5;
                }
                adapter5.write(jsonWriter, v6ReverseGeocodingRequestOptions.limit());
            }
            jsonWriter.name("types");
            if (v6ReverseGeocodingRequestOptions.types() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter6 = this.list__string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, v6ReverseGeocodingRequestOptions.types());
            }
            jsonWriter.name("worldview");
            if (v6ReverseGeocodingRequestOptions.worldview() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, v6ReverseGeocodingRequestOptions.worldview());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6ReverseGeocodingRequestOptions(Double d7, Double d8, @Nullable String str, @Nullable String str2, @Nullable Integer num, @Nullable List<String> list, @Nullable String str3) {
        new V6ReverseGeocodingRequestOptions(d7, d8, str, str2, num, list, str3) { // from class: com.mapbox.api.geocoding.v6.$AutoValue_V6ReverseGeocodingRequestOptions
            private final String country;
            private final String language;
            private final Double latitude;
            private final Integer limit;
            private final Double longitude;
            private final List<String> types;
            private final String worldview;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.$AutoValue_V6ReverseGeocodingRequestOptions$Builder */
            static class Builder extends V6ReverseGeocodingRequestOptions.Builder {
                private String country;
                private String language;
                private Double latitude;
                private Integer limit;
                private Double longitude;
                private List<String> types;
                private String worldview;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                public V6ReverseGeocodingRequestOptions build() {
                    String str = "";
                    if (this.longitude == null) {
                        str = " longitude";
                    }
                    if (this.latitude == null) {
                        str = str + " latitude";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_V6ReverseGeocodingRequestOptions(this.longitude, this.latitude, this.country, this.language, this.limit, this.types, this.worldview);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                V6ReverseGeocodingRequestOptions.Builder country(String str) {
                    this.country = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                public V6ReverseGeocodingRequestOptions.Builder language(String str) {
                    this.language = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                V6ReverseGeocodingRequestOptions.Builder latitude(Double d7) {
                    if (d7 == null) {
                        throw new NullPointerException("Null latitude");
                    }
                    this.latitude = d7;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                public V6ReverseGeocodingRequestOptions.Builder limit(Integer num) {
                    this.limit = num;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                V6ReverseGeocodingRequestOptions.Builder longitude(Double d7) {
                    if (d7 == null) {
                        throw new NullPointerException("Null longitude");
                    }
                    this.longitude = d7;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                V6ReverseGeocodingRequestOptions.Builder types(List<String> list) {
                    this.types = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions.Builder
                public V6ReverseGeocodingRequestOptions.Builder worldview(String str) {
                    this.worldview = str;
                    return this;
                }
            }

            {
                if (d7 == null) {
                    throw new NullPointerException("Null longitude");
                }
                this.longitude = d7;
                if (d8 == null) {
                    throw new NullPointerException("Null latitude");
                }
                this.latitude = d8;
                this.country = str;
                this.language = str2;
                this.limit = num;
                this.types = list;
                this.worldview = str3;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @Nullable
            @SerializedName("country")
            String country() {
                return this.country;
            }

            public boolean equals(Object obj) {
                String str4;
                String str5;
                Integer num2;
                List<String> list2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6ReverseGeocodingRequestOptions)) {
                    return false;
                }
                V6ReverseGeocodingRequestOptions v6ReverseGeocodingRequestOptions = (V6ReverseGeocodingRequestOptions) obj;
                if (this.longitude.equals(v6ReverseGeocodingRequestOptions.longitude()) && this.latitude.equals(v6ReverseGeocodingRequestOptions.latitude()) && ((str4 = this.country) != null ? str4.equals(v6ReverseGeocodingRequestOptions.country()) : v6ReverseGeocodingRequestOptions.country() == null) && ((str5 = this.language) != null ? str5.equals(v6ReverseGeocodingRequestOptions.language()) : v6ReverseGeocodingRequestOptions.language() == null) && ((num2 = this.limit) != null ? num2.equals(v6ReverseGeocodingRequestOptions.limit()) : v6ReverseGeocodingRequestOptions.limit() == null) && ((list2 = this.types) != null ? list2.equals(v6ReverseGeocodingRequestOptions.types()) : v6ReverseGeocodingRequestOptions.types() == null)) {
                    String str6 = this.worldview;
                    if (str6 == null) {
                        if (v6ReverseGeocodingRequestOptions.worldview() == null) {
                            return true;
                        }
                    } else if (str6.equals(v6ReverseGeocodingRequestOptions.worldview())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                int iHashCode = (((this.longitude.hashCode() ^ 1000003) * 1000003) ^ this.latitude.hashCode()) * 1000003;
                String str4 = this.country;
                int iHashCode2 = (iHashCode ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
                String str5 = this.language;
                int iHashCode3 = (iHashCode2 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
                Integer num2 = this.limit;
                int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
                List<String> list2 = this.types;
                int iHashCode5 = (iHashCode4 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
                String str6 = this.worldview;
                return iHashCode5 ^ (str6 != null ? str6.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @Nullable
            @SerializedName(bc.N)
            String language() {
                return this.language;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @NonNull
            @SerializedName(EasyDriveProp.LAT)
            Double latitude() {
                return this.latitude;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @Nullable
            @SerializedName(MapboxMap.QFE_LIMIT)
            Integer limit() {
                return this.limit;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @NonNull
            @SerializedName(EasyDriveProp.LIT)
            Double longitude() {
                return this.longitude;
            }

            public String toString() {
                return "V6ReverseGeocodingRequestOptions{longitude=" + this.longitude + ", latitude=" + this.latitude + ", country=" + this.country + ", language=" + this.language + ", limit=" + this.limit + ", types=" + this.types + ", worldview=" + this.worldview + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @Nullable
            @SerializedName("types")
            List<String> types() {
                return this.types;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions
            @Nullable
            @SerializedName("worldview")
            String worldview() {
                return this.worldview;
            }
        };
    }
}
