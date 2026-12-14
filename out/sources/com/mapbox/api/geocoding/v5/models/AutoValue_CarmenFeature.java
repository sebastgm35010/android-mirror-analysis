package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Geometry;
import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CarmenFeature extends C$AutoValue_CarmenFeature {

    static final class GsonTypeAdapter extends TypeAdapter<CarmenFeature> {
        private volatile TypeAdapter<double[]> array__double_adapter;
        private volatile TypeAdapter<BoundingBox> boundingBox_adapter;
        private volatile TypeAdapter<Double> double__adapter;
        private volatile TypeAdapter<Geometry> geometry_adapter;
        private final Gson gson;
        private volatile TypeAdapter<JsonObject> jsonObject_adapter;
        private volatile TypeAdapter<List<CarmenContext>> list__carmenContext_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<RoutablePoints> routablePoints_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(CarmenFeature)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public CarmenFeature read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            CarmenFeature.Builder builder = CarmenFeature.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "center":
                            TypeAdapter<double[]> adapter = this.array__double_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(double[].class);
                                this.array__double_adapter = adapter;
                            }
                            builder.rawCenter(adapter.read2(jsonReader));
                            break;
                        case "matching_text":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.matchingText(adapter2.read2(jsonReader));
                            break;
                        case "matching_place_name":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.matchingPlaceName(adapter3.read2(jsonReader));
                            break;
                        case "place_name":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.placeName(adapter4.read2(jsonReader));
                            break;
                        case "place_type":
                            TypeAdapter<List<String>> adapter5 = this.list__string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                this.list__string_adapter = adapter5;
                            }
                            builder.placeType(adapter5.read2(jsonReader));
                            break;
                        case "type":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.type(adapter6.read2(jsonReader));
                            break;
                        case "routable_points":
                            TypeAdapter<RoutablePoints> adapter7 = this.routablePoints_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(RoutablePoints.class);
                                this.routablePoints_adapter = adapter7;
                            }
                            builder.routablePoints(adapter7.read2(jsonReader));
                            break;
                        default:
                            if ("bbox".equals(strNextName)) {
                                TypeAdapter<BoundingBox> adapter8 = this.boundingBox_adapter;
                                if (adapter8 == null) {
                                    adapter8 = this.gson.getAdapter(BoundingBox.class);
                                    this.boundingBox_adapter = adapter8;
                                }
                                builder.bbox(adapter8.read2(jsonReader));
                                break;
                            } else {
                                if ("id".equals(strNextName)) {
                                    TypeAdapter<String> adapter9 = this.string_adapter;
                                    if (adapter9 == null) {
                                        adapter9 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter9;
                                    }
                                    builder.id(adapter9.read2(jsonReader));
                                } else if ("geometry".equals(strNextName)) {
                                    TypeAdapter<Geometry> adapter10 = this.geometry_adapter;
                                    if (adapter10 == null) {
                                        adapter10 = this.gson.getAdapter(Geometry.class);
                                        this.geometry_adapter = adapter10;
                                    }
                                    builder.geometry(adapter10.read2(jsonReader));
                                } else if ("properties".equals(strNextName)) {
                                    TypeAdapter<JsonObject> adapter11 = this.jsonObject_adapter;
                                    if (adapter11 == null) {
                                        adapter11 = this.gson.getAdapter(JsonObject.class);
                                        this.jsonObject_adapter = adapter11;
                                    }
                                    builder.properties(adapter11.read2(jsonReader));
                                } else if ("text".equals(strNextName)) {
                                    TypeAdapter<String> adapter12 = this.string_adapter;
                                    if (adapter12 == null) {
                                        adapter12 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter12;
                                    }
                                    builder.text(adapter12.read2(jsonReader));
                                } else if ("address".equals(strNextName)) {
                                    TypeAdapter<String> adapter13 = this.string_adapter;
                                    if (adapter13 == null) {
                                        adapter13 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter13;
                                    }
                                    builder.address(adapter13.read2(jsonReader));
                                } else if ("context".equals(strNextName)) {
                                    TypeAdapter<List<CarmenContext>> adapter14 = this.list__carmenContext_adapter;
                                    if (adapter14 == null) {
                                        adapter14 = this.gson.getAdapter(TypeToken.getParameterized(List.class, CarmenContext.class));
                                        this.list__carmenContext_adapter = adapter14;
                                    }
                                    builder.context(adapter14.read2(jsonReader));
                                } else if ("relevance".equals(strNextName)) {
                                    TypeAdapter<Double> adapter15 = this.double__adapter;
                                    if (adapter15 == null) {
                                        adapter15 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter15;
                                    }
                                    builder.relevance(adapter15.read2(jsonReader));
                                } else if (!bc.N.equals(strNextName)) {
                                    jsonReader.skipValue();
                                } else {
                                    TypeAdapter<String> adapter16 = this.string_adapter;
                                    if (adapter16 == null) {
                                        adapter16 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter16;
                                    }
                                    builder.language(adapter16.read2(jsonReader));
                                }
                                break;
                            }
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
        public void write(JsonWriter jsonWriter, CarmenFeature carmenFeature) throws IOException {
            if (carmenFeature == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("type");
            if (carmenFeature.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, carmenFeature.type());
            }
            jsonWriter.name("bbox");
            if (carmenFeature.bbox() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<BoundingBox> adapter2 = this.boundingBox_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(BoundingBox.class);
                    this.boundingBox_adapter = adapter2;
                }
                adapter2.write(jsonWriter, carmenFeature.bbox());
            }
            jsonWriter.name("id");
            if (carmenFeature.id() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, carmenFeature.id());
            }
            jsonWriter.name("geometry");
            if (carmenFeature.geometry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Geometry> adapter4 = this.geometry_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Geometry.class);
                    this.geometry_adapter = adapter4;
                }
                adapter4.write(jsonWriter, carmenFeature.geometry());
            }
            jsonWriter.name("properties");
            if (carmenFeature.properties() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<JsonObject> adapter5 = this.jsonObject_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(JsonObject.class);
                    this.jsonObject_adapter = adapter5;
                }
                adapter5.write(jsonWriter, carmenFeature.properties());
            }
            jsonWriter.name("text");
            if (carmenFeature.text() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, carmenFeature.text());
            }
            jsonWriter.name("place_name");
            if (carmenFeature.placeName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, carmenFeature.placeName());
            }
            jsonWriter.name("place_type");
            if (carmenFeature.placeType() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter8 = this.list__string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, carmenFeature.placeType());
            }
            jsonWriter.name("address");
            if (carmenFeature.address() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter9 = this.string_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter9;
                }
                adapter9.write(jsonWriter, carmenFeature.address());
            }
            jsonWriter.name(TtmlNode.CENTER);
            if (carmenFeature.rawCenter() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<double[]> adapter10 = this.array__double_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(double[].class);
                    this.array__double_adapter = adapter10;
                }
                adapter10.write(jsonWriter, carmenFeature.rawCenter());
            }
            jsonWriter.name("context");
            if (carmenFeature.context() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<CarmenContext>> adapter11 = this.list__carmenContext_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(TypeToken.getParameterized(List.class, CarmenContext.class));
                    this.list__carmenContext_adapter = adapter11;
                }
                adapter11.write(jsonWriter, carmenFeature.context());
            }
            jsonWriter.name("relevance");
            if (carmenFeature.relevance() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter12 = this.double__adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter12;
                }
                adapter12.write(jsonWriter, carmenFeature.relevance());
            }
            jsonWriter.name("matching_text");
            if (carmenFeature.matchingText() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter13 = this.string_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter13;
                }
                adapter13.write(jsonWriter, carmenFeature.matchingText());
            }
            jsonWriter.name("matching_place_name");
            if (carmenFeature.matchingPlaceName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter14 = this.string_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter14;
                }
                adapter14.write(jsonWriter, carmenFeature.matchingPlaceName());
            }
            jsonWriter.name("routable_points");
            if (carmenFeature.routablePoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<RoutablePoints> adapter15 = this.routablePoints_adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(RoutablePoints.class);
                    this.routablePoints_adapter = adapter15;
                }
                adapter15.write(jsonWriter, carmenFeature.routablePoints());
            }
            jsonWriter.name(bc.N);
            if (carmenFeature.language() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter16 = this.string_adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter16;
                }
                adapter16.write(jsonWriter, carmenFeature.language());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_CarmenFeature(String str, @Nullable BoundingBox boundingBox, @Nullable String str2, @Nullable Geometry geometry, @Nullable JsonObject jsonObject, @Nullable String str3, @Nullable String str4, @Nullable List<String> list, @Nullable String str5, @Nullable double[] dArr, @Nullable List<CarmenContext> list2, @Nullable Double d7, @Nullable String str6, @Nullable String str7, @Nullable RoutablePoints routablePoints, @Nullable String str8) {
        new CarmenFeature(str, boundingBox, str2, geometry, jsonObject, str3, str4, list, str5, dArr, list2, d7, str6, str7, routablePoints, str8) { // from class: com.mapbox.api.geocoding.v5.models.$AutoValue_CarmenFeature
            private final String address;
            private final BoundingBox bbox;
            private final List<CarmenContext> context;
            private final Geometry geometry;
            private final String id;
            private final String language;
            private final String matchingPlaceName;
            private final String matchingText;
            private final String placeName;
            private final List<String> placeType;
            private final JsonObject properties;
            private final double[] rawCenter;
            private final Double relevance;
            private final RoutablePoints routablePoints;
            private final String text;
            private final String type;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v5.models.$AutoValue_CarmenFeature$Builder */
            static class Builder extends CarmenFeature.Builder {
                private String address;
                private BoundingBox bbox;
                private List<CarmenContext> context;
                private Geometry geometry;
                private String id;
                private String language;
                private String matchingPlaceName;
                private String matchingText;
                private String placeName;
                private List<String> placeType;
                private JsonObject properties;
                private double[] rawCenter;
                private Double relevance;
                private RoutablePoints routablePoints;
                private String text;
                private String type;

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder address(@Nullable String str) {
                    this.address = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder bbox(@Nullable BoundingBox boundingBox) {
                    this.bbox = boundingBox;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature build() {
                    String str = "";
                    if (this.type == null) {
                        str = " type";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_CarmenFeature(this.type, this.bbox, this.id, this.geometry, this.properties, this.text, this.placeName, this.placeType, this.address, this.rawCenter, this.context, this.relevance, this.matchingText, this.matchingPlaceName, this.routablePoints, this.language);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder context(@Nullable List<CarmenContext> list) {
                    this.context = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder geometry(@Nullable Geometry geometry) {
                    this.geometry = geometry;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder id(@Nullable String str) {
                    this.id = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder language(@Nullable String str) {
                    this.language = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder matchingPlaceName(@Nullable String str) {
                    this.matchingPlaceName = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder matchingText(@Nullable String str) {
                    this.matchingText = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder placeName(@Nullable String str) {
                    this.placeName = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder placeType(@Nullable List<String> list) {
                    this.placeType = list;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder properties(@Nullable JsonObject jsonObject) {
                    this.properties = jsonObject;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder rawCenter(@Nullable double[] dArr) {
                    this.rawCenter = dArr;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder relevance(@Nullable Double d7) {
                    this.relevance = d7;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder routablePoints(@Nullable RoutablePoints routablePoints) {
                    this.routablePoints = routablePoints;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                public CarmenFeature.Builder text(@Nullable String str) {
                    this.text = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature.Builder
                CarmenFeature.Builder type(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null type");
                    }
                    this.type = str;
                    return this;
                }

                Builder() {
                }

                private Builder(CarmenFeature carmenFeature) {
                    this.type = carmenFeature.type();
                    this.bbox = carmenFeature.bbox();
                    this.id = carmenFeature.id();
                    this.geometry = carmenFeature.geometry();
                    this.properties = carmenFeature.properties();
                    this.text = carmenFeature.text();
                    this.placeName = carmenFeature.placeName();
                    this.placeType = carmenFeature.placeType();
                    this.address = carmenFeature.address();
                    this.rawCenter = carmenFeature.rawCenter();
                    this.context = carmenFeature.context();
                    this.relevance = carmenFeature.relevance();
                    this.matchingText = carmenFeature.matchingText();
                    this.matchingPlaceName = carmenFeature.matchingPlaceName();
                    this.routablePoints = carmenFeature.routablePoints();
                    this.language = carmenFeature.language();
                }
            }

            {
                if (str == null) {
                    throw new NullPointerException("Null type");
                }
                this.type = str;
                this.bbox = boundingBox;
                this.id = str2;
                this.geometry = geometry;
                this.properties = jsonObject;
                this.text = str3;
                this.placeName = str4;
                this.placeType = list;
                this.address = str5;
                this.rawCenter = dArr;
                this.context = list2;
                this.relevance = d7;
                this.matchingText = str6;
                this.matchingPlaceName = str7;
                this.routablePoints = routablePoints;
                this.language = str8;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public String address() {
                return this.address;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature, com.mapbox.geojson.GeoJson
            @Nullable
            public BoundingBox bbox() {
                return this.bbox;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public List<CarmenContext> context() {
                return this.context;
            }

            public boolean equals(Object obj) {
                BoundingBox boundingBox2;
                String str9;
                Geometry geometry2;
                JsonObject jsonObject2;
                String str10;
                String str11;
                List<String> list3;
                String str12;
                List<CarmenContext> list4;
                Double d8;
                String str13;
                String str14;
                RoutablePoints routablePoints2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CarmenFeature)) {
                    return false;
                }
                CarmenFeature carmenFeature = (CarmenFeature) obj;
                if (this.type.equals(carmenFeature.type()) && ((boundingBox2 = this.bbox) != null ? boundingBox2.equals(carmenFeature.bbox()) : carmenFeature.bbox() == null) && ((str9 = this.id) != null ? str9.equals(carmenFeature.id()) : carmenFeature.id() == null) && ((geometry2 = this.geometry) != null ? geometry2.equals(carmenFeature.geometry()) : carmenFeature.geometry() == null) && ((jsonObject2 = this.properties) != null ? jsonObject2.equals(carmenFeature.properties()) : carmenFeature.properties() == null) && ((str10 = this.text) != null ? str10.equals(carmenFeature.text()) : carmenFeature.text() == null) && ((str11 = this.placeName) != null ? str11.equals(carmenFeature.placeName()) : carmenFeature.placeName() == null) && ((list3 = this.placeType) != null ? list3.equals(carmenFeature.placeType()) : carmenFeature.placeType() == null) && ((str12 = this.address) != null ? str12.equals(carmenFeature.address()) : carmenFeature.address() == null)) {
                    if (Arrays.equals(this.rawCenter, carmenFeature instanceof C$AutoValue_CarmenFeature ? ((C$AutoValue_CarmenFeature) carmenFeature).rawCenter : carmenFeature.rawCenter()) && ((list4 = this.context) != null ? list4.equals(carmenFeature.context()) : carmenFeature.context() == null) && ((d8 = this.relevance) != null ? d8.equals(carmenFeature.relevance()) : carmenFeature.relevance() == null) && ((str13 = this.matchingText) != null ? str13.equals(carmenFeature.matchingText()) : carmenFeature.matchingText() == null) && ((str14 = this.matchingPlaceName) != null ? str14.equals(carmenFeature.matchingPlaceName()) : carmenFeature.matchingPlaceName() == null) && ((routablePoints2 = this.routablePoints) != null ? routablePoints2.equals(carmenFeature.routablePoints()) : carmenFeature.routablePoints() == null)) {
                        String str15 = this.language;
                        if (str15 == null) {
                            if (carmenFeature.language() == null) {
                                return true;
                            }
                        } else if (str15.equals(carmenFeature.language())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public Geometry geometry() {
                return this.geometry;
            }

            public int hashCode() {
                int iHashCode = (this.type.hashCode() ^ 1000003) * 1000003;
                BoundingBox boundingBox2 = this.bbox;
                int iHashCode2 = (iHashCode ^ (boundingBox2 == null ? 0 : boundingBox2.hashCode())) * 1000003;
                String str9 = this.id;
                int iHashCode3 = (iHashCode2 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                Geometry geometry2 = this.geometry;
                int iHashCode4 = (iHashCode3 ^ (geometry2 == null ? 0 : geometry2.hashCode())) * 1000003;
                JsonObject jsonObject2 = this.properties;
                int iHashCode5 = (iHashCode4 ^ (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 1000003;
                String str10 = this.text;
                int iHashCode6 = (iHashCode5 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                String str11 = this.placeName;
                int iHashCode7 = (iHashCode6 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
                List<String> list3 = this.placeType;
                int iHashCode8 = (iHashCode7 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                String str12 = this.address;
                int iHashCode9 = (((iHashCode8 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003) ^ Arrays.hashCode(this.rawCenter)) * 1000003;
                List<CarmenContext> list4 = this.context;
                int iHashCode10 = (iHashCode9 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
                Double d8 = this.relevance;
                int iHashCode11 = (iHashCode10 ^ (d8 == null ? 0 : d8.hashCode())) * 1000003;
                String str13 = this.matchingText;
                int iHashCode12 = (iHashCode11 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
                String str14 = this.matchingPlaceName;
                int iHashCode13 = (iHashCode12 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
                RoutablePoints routablePoints2 = this.routablePoints;
                int iHashCode14 = (iHashCode13 ^ (routablePoints2 == null ? 0 : routablePoints2.hashCode())) * 1000003;
                String str15 = this.language;
                return iHashCode14 ^ (str15 != null ? str15.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public String id() {
                return this.id;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public String language() {
                return this.language;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName("matching_place_name")
            public String matchingPlaceName() {
                return this.matchingPlaceName;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName("matching_text")
            public String matchingText() {
                return this.matchingText;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName("place_name")
            public String placeName() {
                return this.placeName;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName("place_type")
            public List<String> placeType() {
                return this.placeType;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public JsonObject properties() {
                return this.properties;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName(TtmlNode.CENTER)
            double[] rawCenter() {
                return this.rawCenter;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public Double relevance() {
                return this.relevance;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            @SerializedName("routable_points")
            public RoutablePoints routablePoints() {
                return this.routablePoints;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            @Nullable
            public String text() {
                return this.text;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature
            public CarmenFeature.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "CarmenFeature{type=" + this.type + ", bbox=" + this.bbox + ", id=" + this.id + ", geometry=" + this.geometry + ", properties=" + this.properties + ", text=" + this.text + ", placeName=" + this.placeName + ", placeType=" + this.placeType + ", address=" + this.address + ", rawCenter=" + Arrays.toString(this.rawCenter) + ", context=" + this.context + ", relevance=" + this.relevance + ", matchingText=" + this.matchingText + ", matchingPlaceName=" + this.matchingPlaceName + ", routablePoints=" + this.routablePoints + ", language=" + this.language + "}";
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenFeature, com.mapbox.geojson.GeoJson
            @NonNull
            @SerializedName("type")
            public String type() {
                return this.type;
            }
        };
    }
}
