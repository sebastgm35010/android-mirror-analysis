package com.mapbox.api.geocoding.v6;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.MapboxMap;
import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_V6ForwardGeocodingRequestOptions extends C$AutoValue_V6ForwardGeocodingRequestOptions {

    static final class GsonTypeAdapter extends TypeAdapter<V6ForwardGeocodingRequestOptions> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<List<Double>> list__double_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(V6ForwardGeocodingRequestOptions)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public V6ForwardGeocodingRequestOptions read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            C$AutoValue_V6ForwardGeocodingRequestOptions.Builder builder = new C$AutoValue_V6ForwardGeocodingRequestOptions.Builder();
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
                        case "region":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.region(adapter2.read2(jsonReader));
                            break;
                        case "street":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.street(adapter3.read2(jsonReader));
                            break;
                        case "autocomplete":
                            TypeAdapter<Boolean> adapter4 = this.boolean__adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter4;
                            }
                            builder.autocomplete(adapter4.read2(jsonReader));
                            break;
                        case "proximity":
                            TypeAdapter<String> adapter5 = this.string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter5;
                            }
                            builder.proximity(adapter5.read2(jsonReader));
                            break;
                        case "address_line1":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.addressLine1(adapter6.read2(jsonReader));
                            break;
                        case "q":
                            TypeAdapter<String> adapter7 = this.string_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter7;
                            }
                            builder.query(adapter7.read2(jsonReader));
                            break;
                        case "bbox":
                            TypeAdapter<List<Double>> adapter8 = this.list__double_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                                this.list__double_adapter = adapter8;
                            }
                            builder.bbox(adapter8.read2(jsonReader));
                            break;
                        case "block":
                            TypeAdapter<String> adapter9 = this.string_adapter;
                            if (adapter9 == null) {
                                adapter9 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter9;
                            }
                            builder.block(adapter9.read2(jsonReader));
                            break;
                        case "limit":
                            TypeAdapter<Integer> adapter10 = this.integer_adapter;
                            if (adapter10 == null) {
                                adapter10 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter10;
                            }
                            builder.limit(adapter10.read2(jsonReader));
                            break;
                        case "place":
                            TypeAdapter<String> adapter11 = this.string_adapter;
                            if (adapter11 == null) {
                                adapter11 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter11;
                            }
                            builder.place(adapter11.read2(jsonReader));
                            break;
                        case "types":
                            TypeAdapter<List<String>> adapter12 = this.list__string_adapter;
                            if (adapter12 == null) {
                                adapter12 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                this.list__string_adapter = adapter12;
                            }
                            builder.types(adapter12.read2(jsonReader));
                            break;
                        case "address_number":
                            TypeAdapter<String> adapter13 = this.string_adapter;
                            if (adapter13 == null) {
                                adapter13 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter13;
                            }
                            builder.addressNumber(adapter13.read2(jsonReader));
                            break;
                        case "neighborhood":
                            TypeAdapter<String> adapter14 = this.string_adapter;
                            if (adapter14 == null) {
                                adapter14 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter14;
                            }
                            builder.neighborhood(adapter14.read2(jsonReader));
                            break;
                        case "postcode":
                            TypeAdapter<String> adapter15 = this.string_adapter;
                            if (adapter15 == null) {
                                adapter15 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter15;
                            }
                            builder.postcode(adapter15.read2(jsonReader));
                            break;
                        case "country":
                            TypeAdapter<String> adapter16 = this.string_adapter;
                            if (adapter16 == null) {
                                adapter16 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter16;
                            }
                            builder.country(adapter16.read2(jsonReader));
                            break;
                        case "worldview":
                            TypeAdapter<String> adapter17 = this.string_adapter;
                            if (adapter17 == null) {
                                adapter17 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter17;
                            }
                            builder.worldview(adapter17.read2(jsonReader));
                            break;
                        case "locality":
                            TypeAdapter<String> adapter18 = this.string_adapter;
                            if (adapter18 == null) {
                                adapter18 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter18;
                            }
                            builder.locality(adapter18.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, V6ForwardGeocodingRequestOptions v6ForwardGeocodingRequestOptions) throws IOException {
            if (v6ForwardGeocodingRequestOptions == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("q");
            if (v6ForwardGeocodingRequestOptions.query() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, v6ForwardGeocodingRequestOptions.query());
            }
            jsonWriter.name("address_line1");
            if (v6ForwardGeocodingRequestOptions.addressLine1() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, v6ForwardGeocodingRequestOptions.addressLine1());
            }
            jsonWriter.name("address_number");
            if (v6ForwardGeocodingRequestOptions.addressNumber() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, v6ForwardGeocodingRequestOptions.addressNumber());
            }
            jsonWriter.name(V6FeatureType.STREET);
            if (v6ForwardGeocodingRequestOptions.street() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, v6ForwardGeocodingRequestOptions.street());
            }
            jsonWriter.name(V6FeatureType.BLOCK);
            if (v6ForwardGeocodingRequestOptions.block() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, v6ForwardGeocodingRequestOptions.block());
            }
            jsonWriter.name("place");
            if (v6ForwardGeocodingRequestOptions.place() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, v6ForwardGeocodingRequestOptions.place());
            }
            jsonWriter.name("region");
            if (v6ForwardGeocodingRequestOptions.region() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, v6ForwardGeocodingRequestOptions.region());
            }
            jsonWriter.name("postcode");
            if (v6ForwardGeocodingRequestOptions.postcode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, v6ForwardGeocodingRequestOptions.postcode());
            }
            jsonWriter.name("locality");
            if (v6ForwardGeocodingRequestOptions.locality() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter9 = this.string_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter9;
                }
                adapter9.write(jsonWriter, v6ForwardGeocodingRequestOptions.locality());
            }
            jsonWriter.name("neighborhood");
            if (v6ForwardGeocodingRequestOptions.neighborhood() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter10 = this.string_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter10;
                }
                adapter10.write(jsonWriter, v6ForwardGeocodingRequestOptions.neighborhood());
            }
            jsonWriter.name("autocomplete");
            if (v6ForwardGeocodingRequestOptions.autocomplete() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter11 = this.boolean__adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter11;
                }
                adapter11.write(jsonWriter, v6ForwardGeocodingRequestOptions.autocomplete());
            }
            jsonWriter.name("bbox");
            if (v6ForwardGeocodingRequestOptions.bbox() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter12 = this.list__double_adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter12;
                }
                adapter12.write(jsonWriter, v6ForwardGeocodingRequestOptions.bbox());
            }
            jsonWriter.name("country");
            if (v6ForwardGeocodingRequestOptions.country() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter13 = this.string_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter13;
                }
                adapter13.write(jsonWriter, v6ForwardGeocodingRequestOptions.country());
            }
            jsonWriter.name(bc.N);
            if (v6ForwardGeocodingRequestOptions.language() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter14 = this.string_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter14;
                }
                adapter14.write(jsonWriter, v6ForwardGeocodingRequestOptions.language());
            }
            jsonWriter.name(MapboxMap.QFE_LIMIT);
            if (v6ForwardGeocodingRequestOptions.limit() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter15 = this.integer_adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter15;
                }
                adapter15.write(jsonWriter, v6ForwardGeocodingRequestOptions.limit());
            }
            jsonWriter.name("proximity");
            if (v6ForwardGeocodingRequestOptions.proximity() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter16 = this.string_adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter16;
                }
                adapter16.write(jsonWriter, v6ForwardGeocodingRequestOptions.proximity());
            }
            jsonWriter.name("types");
            if (v6ForwardGeocodingRequestOptions.types() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter17 = this.list__string_adapter;
                if (adapter17 == null) {
                    adapter17 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter17;
                }
                adapter17.write(jsonWriter, v6ForwardGeocodingRequestOptions.types());
            }
            jsonWriter.name("worldview");
            if (v6ForwardGeocodingRequestOptions.worldview() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter18 = this.string_adapter;
                if (adapter18 == null) {
                    adapter18 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter18;
                }
                adapter18.write(jsonWriter, v6ForwardGeocodingRequestOptions.worldview());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_V6ForwardGeocodingRequestOptions(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable Boolean bool, @Nullable List<Double> list, @Nullable String str11, @Nullable String str12, @Nullable Integer num, @Nullable String str13, @Nullable List<String> list2, @Nullable String str14) {
        new V6ForwardGeocodingRequestOptions(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, bool, list, str11, str12, num, str13, list2, str14) { // from class: com.mapbox.api.geocoding.v6.$AutoValue_V6ForwardGeocodingRequestOptions
            private final String addressLine1;
            private final String addressNumber;
            private final Boolean autocomplete;
            private final List<Double> bbox;
            private final String block;
            private final String country;
            private final String language;
            private final Integer limit;
            private final String locality;
            private final String neighborhood;
            private final String place;
            private final String postcode;
            private final String proximity;
            private final String query;
            private final String region;
            private final String street;
            private final List<String> types;
            private final String worldview;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v6.$AutoValue_V6ForwardGeocodingRequestOptions$Builder */
            static class Builder extends V6ForwardGeocodingRequestOptions.Builder {
                private String addressLine1;
                private String addressNumber;
                private Boolean autocomplete;
                private List<Double> bbox;
                private String block;
                private String country;
                private String language;
                private Integer limit;
                private String locality;
                private String neighborhood;
                private String place;
                private String postcode;
                private String proximity;
                private String query;
                private String region;
                private String street;
                private List<String> types;
                private String worldview;

                Builder() {
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder addressLine1(String str) {
                    this.addressLine1 = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder addressNumber(String str) {
                    this.addressNumber = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                public V6ForwardGeocodingRequestOptions.Builder autocomplete(@Nullable Boolean bool) {
                    this.autocomplete = bool;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder bbox(List<Double> list) {
                    this.bbox = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder block(String str) {
                    this.block = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                public V6ForwardGeocodingRequestOptions build() {
                    return new AutoValue_V6ForwardGeocodingRequestOptions(this.query, this.addressLine1, this.addressNumber, this.street, this.block, this.place, this.region, this.postcode, this.locality, this.neighborhood, this.autocomplete, this.bbox, this.country, this.language, this.limit, this.proximity, this.types, this.worldview);
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder country(String str) {
                    this.country = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                public V6ForwardGeocodingRequestOptions.Builder language(String str) {
                    this.language = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                public V6ForwardGeocodingRequestOptions.Builder limit(Integer num) {
                    this.limit = num;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder locality(String str) {
                    this.locality = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder neighborhood(String str) {
                    this.neighborhood = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder place(String str) {
                    this.place = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder postcode(String str) {
                    this.postcode = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder proximity(String str) {
                    this.proximity = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder query(String str) {
                    this.query = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder region(String str) {
                    this.region = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder street(String str) {
                    this.street = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                V6ForwardGeocodingRequestOptions.Builder types(List<String> list) {
                    this.types = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions.Builder
                public V6ForwardGeocodingRequestOptions.Builder worldview(String str) {
                    this.worldview = str;
                    return this;
                }
            }

            {
                this.query = str;
                this.addressLine1 = str2;
                this.addressNumber = str3;
                this.street = str4;
                this.block = str5;
                this.place = str6;
                this.region = str7;
                this.postcode = str8;
                this.locality = str9;
                this.neighborhood = str10;
                this.autocomplete = bool;
                this.bbox = list;
                this.country = str11;
                this.language = str12;
                this.limit = num;
                this.proximity = str13;
                this.types = list2;
                this.worldview = str14;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("address_line1")
            String addressLine1() {
                return this.addressLine1;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("address_number")
            String addressNumber() {
                return this.addressNumber;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("autocomplete")
            Boolean autocomplete() {
                return this.autocomplete;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("bbox")
            List<Double> bbox() {
                return this.bbox;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName(V6FeatureType.BLOCK)
            String block() {
                return this.block;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("country")
            String country() {
                return this.country;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof V6ForwardGeocodingRequestOptions)) {
                    return false;
                }
                V6ForwardGeocodingRequestOptions v6ForwardGeocodingRequestOptions = (V6ForwardGeocodingRequestOptions) obj;
                String str15 = this.query;
                if (str15 != null ? str15.equals(v6ForwardGeocodingRequestOptions.query()) : v6ForwardGeocodingRequestOptions.query() == null) {
                    String str16 = this.addressLine1;
                    if (str16 != null ? str16.equals(v6ForwardGeocodingRequestOptions.addressLine1()) : v6ForwardGeocodingRequestOptions.addressLine1() == null) {
                        String str17 = this.addressNumber;
                        if (str17 != null ? str17.equals(v6ForwardGeocodingRequestOptions.addressNumber()) : v6ForwardGeocodingRequestOptions.addressNumber() == null) {
                            String str18 = this.street;
                            if (str18 != null ? str18.equals(v6ForwardGeocodingRequestOptions.street()) : v6ForwardGeocodingRequestOptions.street() == null) {
                                String str19 = this.block;
                                if (str19 != null ? str19.equals(v6ForwardGeocodingRequestOptions.block()) : v6ForwardGeocodingRequestOptions.block() == null) {
                                    String str20 = this.place;
                                    if (str20 != null ? str20.equals(v6ForwardGeocodingRequestOptions.place()) : v6ForwardGeocodingRequestOptions.place() == null) {
                                        String str21 = this.region;
                                        if (str21 != null ? str21.equals(v6ForwardGeocodingRequestOptions.region()) : v6ForwardGeocodingRequestOptions.region() == null) {
                                            String str22 = this.postcode;
                                            if (str22 != null ? str22.equals(v6ForwardGeocodingRequestOptions.postcode()) : v6ForwardGeocodingRequestOptions.postcode() == null) {
                                                String str23 = this.locality;
                                                if (str23 != null ? str23.equals(v6ForwardGeocodingRequestOptions.locality()) : v6ForwardGeocodingRequestOptions.locality() == null) {
                                                    String str24 = this.neighborhood;
                                                    if (str24 != null ? str24.equals(v6ForwardGeocodingRequestOptions.neighborhood()) : v6ForwardGeocodingRequestOptions.neighborhood() == null) {
                                                        Boolean bool2 = this.autocomplete;
                                                        if (bool2 != null ? bool2.equals(v6ForwardGeocodingRequestOptions.autocomplete()) : v6ForwardGeocodingRequestOptions.autocomplete() == null) {
                                                            List<Double> list3 = this.bbox;
                                                            if (list3 != null ? list3.equals(v6ForwardGeocodingRequestOptions.bbox()) : v6ForwardGeocodingRequestOptions.bbox() == null) {
                                                                String str25 = this.country;
                                                                if (str25 != null ? str25.equals(v6ForwardGeocodingRequestOptions.country()) : v6ForwardGeocodingRequestOptions.country() == null) {
                                                                    String str26 = this.language;
                                                                    if (str26 != null ? str26.equals(v6ForwardGeocodingRequestOptions.language()) : v6ForwardGeocodingRequestOptions.language() == null) {
                                                                        Integer num2 = this.limit;
                                                                        if (num2 != null ? num2.equals(v6ForwardGeocodingRequestOptions.limit()) : v6ForwardGeocodingRequestOptions.limit() == null) {
                                                                            String str27 = this.proximity;
                                                                            if (str27 != null ? str27.equals(v6ForwardGeocodingRequestOptions.proximity()) : v6ForwardGeocodingRequestOptions.proximity() == null) {
                                                                                List<String> list4 = this.types;
                                                                                if (list4 != null ? list4.equals(v6ForwardGeocodingRequestOptions.types()) : v6ForwardGeocodingRequestOptions.types() == null) {
                                                                                    String str28 = this.worldview;
                                                                                    if (str28 == null) {
                                                                                        if (v6ForwardGeocodingRequestOptions.worldview() == null) {
                                                                                            return true;
                                                                                        }
                                                                                    } else if (str28.equals(v6ForwardGeocodingRequestOptions.worldview())) {
                                                                                        return true;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                String str15 = this.query;
                int iHashCode = ((str15 == null ? 0 : str15.hashCode()) ^ 1000003) * 1000003;
                String str16 = this.addressLine1;
                int iHashCode2 = (iHashCode ^ (str16 == null ? 0 : str16.hashCode())) * 1000003;
                String str17 = this.addressNumber;
                int iHashCode3 = (iHashCode2 ^ (str17 == null ? 0 : str17.hashCode())) * 1000003;
                String str18 = this.street;
                int iHashCode4 = (iHashCode3 ^ (str18 == null ? 0 : str18.hashCode())) * 1000003;
                String str19 = this.block;
                int iHashCode5 = (iHashCode4 ^ (str19 == null ? 0 : str19.hashCode())) * 1000003;
                String str20 = this.place;
                int iHashCode6 = (iHashCode5 ^ (str20 == null ? 0 : str20.hashCode())) * 1000003;
                String str21 = this.region;
                int iHashCode7 = (iHashCode6 ^ (str21 == null ? 0 : str21.hashCode())) * 1000003;
                String str22 = this.postcode;
                int iHashCode8 = (iHashCode7 ^ (str22 == null ? 0 : str22.hashCode())) * 1000003;
                String str23 = this.locality;
                int iHashCode9 = (iHashCode8 ^ (str23 == null ? 0 : str23.hashCode())) * 1000003;
                String str24 = this.neighborhood;
                int iHashCode10 = (iHashCode9 ^ (str24 == null ? 0 : str24.hashCode())) * 1000003;
                Boolean bool2 = this.autocomplete;
                int iHashCode11 = (iHashCode10 ^ (bool2 == null ? 0 : bool2.hashCode())) * 1000003;
                List<Double> list3 = this.bbox;
                int iHashCode12 = (iHashCode11 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                String str25 = this.country;
                int iHashCode13 = (iHashCode12 ^ (str25 == null ? 0 : str25.hashCode())) * 1000003;
                String str26 = this.language;
                int iHashCode14 = (iHashCode13 ^ (str26 == null ? 0 : str26.hashCode())) * 1000003;
                Integer num2 = this.limit;
                int iHashCode15 = (iHashCode14 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
                String str27 = this.proximity;
                int iHashCode16 = (iHashCode15 ^ (str27 == null ? 0 : str27.hashCode())) * 1000003;
                List<String> list4 = this.types;
                int iHashCode17 = (iHashCode16 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
                String str28 = this.worldview;
                return iHashCode17 ^ (str28 != null ? str28.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName(bc.N)
            String language() {
                return this.language;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName(MapboxMap.QFE_LIMIT)
            Integer limit() {
                return this.limit;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("locality")
            String locality() {
                return this.locality;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("neighborhood")
            String neighborhood() {
                return this.neighborhood;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("place")
            String place() {
                return this.place;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("postcode")
            String postcode() {
                return this.postcode;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("proximity")
            String proximity() {
                return this.proximity;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("q")
            String query() {
                return this.query;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("region")
            String region() {
                return this.region;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName(V6FeatureType.STREET)
            String street() {
                return this.street;
            }

            public String toString() {
                return "V6ForwardGeocodingRequestOptions{query=" + this.query + ", addressLine1=" + this.addressLine1 + ", addressNumber=" + this.addressNumber + ", street=" + this.street + ", block=" + this.block + ", place=" + this.place + ", region=" + this.region + ", postcode=" + this.postcode + ", locality=" + this.locality + ", neighborhood=" + this.neighborhood + ", autocomplete=" + this.autocomplete + ", bbox=" + this.bbox + ", country=" + this.country + ", language=" + this.language + ", limit=" + this.limit + ", proximity=" + this.proximity + ", types=" + this.types + ", worldview=" + this.worldview + "}";
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("types")
            List<String> types() {
                return this.types;
            }

            @Override // com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions
            @Nullable
            @SerializedName("worldview")
            String worldview() {
                return this.worldview;
            }
        };
    }
}
