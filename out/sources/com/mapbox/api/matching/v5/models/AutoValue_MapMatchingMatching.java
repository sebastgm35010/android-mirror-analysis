package com.mapbox.api.matching.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapMatchingMatching extends C$AutoValue_MapMatchingMatching {

    static final class GsonTypeAdapter extends TypeAdapter<MapMatchingMatching> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<List<RouteLeg>> list__routeLeg_adapter;
        private volatile TypeAdapter<RouteOptions> routeOptions_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(MapMatchingMatching)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public MapMatchingMatching read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            MapMatchingMatching.Builder builder = MapMatchingMatching.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("voiceLocale")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.voiceLanguage(adapter.read2(jsonReader));
                    } else if (strNextName.equals("weight_name")) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.weightName(adapter2.read2(jsonReader));
                    } else if ("routeIndex".equals(strNextName)) {
                        TypeAdapter<String> adapter3 = this.string_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter3;
                        }
                        builder.routeIndex(adapter3.read2(jsonReader));
                    } else if ("distance".equals(strNextName)) {
                        TypeAdapter<Double> adapter4 = this.double__adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter4;
                        }
                        builder.distance(adapter4.read2(jsonReader).doubleValue());
                    } else if ("duration".equals(strNextName)) {
                        TypeAdapter<Double> adapter5 = this.double__adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter5;
                        }
                        builder.duration(adapter5.read2(jsonReader).doubleValue());
                    } else if ("geometry".equals(strNextName)) {
                        TypeAdapter<String> adapter6 = this.string_adapter;
                        if (adapter6 == null) {
                            adapter6 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter6;
                        }
                        builder.geometry(adapter6.read2(jsonReader));
                    } else if ("weight".equals(strNextName)) {
                        TypeAdapter<Double> adapter7 = this.double__adapter;
                        if (adapter7 == null) {
                            adapter7 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter7;
                        }
                        builder.weight(adapter7.read2(jsonReader).doubleValue());
                    } else if ("legs".equals(strNextName)) {
                        TypeAdapter<List<RouteLeg>> adapter8 = this.list__routeLeg_adapter;
                        if (adapter8 == null) {
                            adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, RouteLeg.class));
                            this.list__routeLeg_adapter = adapter8;
                        }
                        builder.legs(adapter8.read2(jsonReader));
                    } else if ("confidence".equals(strNextName)) {
                        TypeAdapter<Double> adapter9 = this.double__adapter;
                        if (adapter9 == null) {
                            adapter9 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter9;
                        }
                        builder.confidence(adapter9.read2(jsonReader).doubleValue());
                    } else if ("routeOptions".equals(strNextName)) {
                        TypeAdapter<RouteOptions> adapter10 = this.routeOptions_adapter;
                        if (adapter10 == null) {
                            adapter10 = this.gson.getAdapter(RouteOptions.class);
                            this.routeOptions_adapter = adapter10;
                        }
                        builder.routeOptions(adapter10.read2(jsonReader));
                    } else if ("requestUuid".equals(strNextName)) {
                        TypeAdapter<String> adapter11 = this.string_adapter;
                        if (adapter11 == null) {
                            adapter11 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter11;
                        }
                        builder.requestUuid(adapter11.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, MapMatchingMatching mapMatchingMatching) throws IOException {
            if (mapMatchingMatching == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("routeIndex");
            if (mapMatchingMatching.routeIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, mapMatchingMatching.routeIndex());
            }
            jsonWriter.name("distance");
            TypeAdapter<Double> adapter2 = this.double__adapter;
            if (adapter2 == null) {
                adapter2 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter2;
            }
            adapter2.write(jsonWriter, Double.valueOf(mapMatchingMatching.distance()));
            jsonWriter.name("duration");
            TypeAdapter<Double> adapter3 = this.double__adapter;
            if (adapter3 == null) {
                adapter3 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter3;
            }
            adapter3.write(jsonWriter, Double.valueOf(mapMatchingMatching.duration()));
            jsonWriter.name("geometry");
            if (mapMatchingMatching.geometry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, mapMatchingMatching.geometry());
            }
            jsonWriter.name("weight");
            TypeAdapter<Double> adapter5 = this.double__adapter;
            if (adapter5 == null) {
                adapter5 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter5;
            }
            adapter5.write(jsonWriter, Double.valueOf(mapMatchingMatching.weight()));
            jsonWriter.name("weight_name");
            if (mapMatchingMatching.weightName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, mapMatchingMatching.weightName());
            }
            jsonWriter.name("legs");
            if (mapMatchingMatching.legs() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<RouteLeg>> adapter7 = this.list__routeLeg_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, RouteLeg.class));
                    this.list__routeLeg_adapter = adapter7;
                }
                adapter7.write(jsonWriter, mapMatchingMatching.legs());
            }
            jsonWriter.name("confidence");
            TypeAdapter<Double> adapter8 = this.double__adapter;
            if (adapter8 == null) {
                adapter8 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter8;
            }
            adapter8.write(jsonWriter, Double.valueOf(mapMatchingMatching.confidence()));
            jsonWriter.name("routeOptions");
            if (mapMatchingMatching.routeOptions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<RouteOptions> adapter9 = this.routeOptions_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(RouteOptions.class);
                    this.routeOptions_adapter = adapter9;
                }
                adapter9.write(jsonWriter, mapMatchingMatching.routeOptions());
            }
            jsonWriter.name("voiceLocale");
            if (mapMatchingMatching.voiceLanguage() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter10 = this.string_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter10;
                }
                adapter10.write(jsonWriter, mapMatchingMatching.voiceLanguage());
            }
            jsonWriter.name("requestUuid");
            if (mapMatchingMatching.requestUuid() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter11 = this.string_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter11;
                }
                adapter11.write(jsonWriter, mapMatchingMatching.requestUuid());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_MapMatchingMatching(@Nullable String str, double d7, double d8, @Nullable String str2, double d9, String str3, List<RouteLeg> list, double d10, @Nullable RouteOptions routeOptions, @Nullable String str4, @Nullable String str5) {
        new MapMatchingMatching(str, d7, d8, str2, d9, str3, list, d10, routeOptions, str4, str5) { // from class: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingMatching
            private final double confidence;
            private final double distance;
            private final double duration;
            private final String geometry;
            private final List<RouteLeg> legs;
            private final String requestUuid;
            private final String routeIndex;
            private final RouteOptions routeOptions;
            private final String voiceLanguage;
            private final double weight;
            private final String weightName;

            /* JADX INFO: renamed from: com.mapbox.api.matching.v5.models.$AutoValue_MapMatchingMatching$Builder */
            static class Builder extends MapMatchingMatching.Builder {
                private Double confidence;
                private Double distance;
                private Double duration;
                private String geometry;
                private List<RouteLeg> legs;
                private String requestUuid;
                private String routeIndex;
                private RouteOptions routeOptions;
                private String voiceLanguage;
                private Double weight;
                private String weightName;

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching build() {
                    String str = "";
                    if (this.distance == null) {
                        str = " distance";
                    }
                    if (this.duration == null) {
                        str = str + " duration";
                    }
                    if (this.weight == null) {
                        str = str + " weight";
                    }
                    if (this.weightName == null) {
                        str = str + " weightName";
                    }
                    if (this.legs == null) {
                        str = str + " legs";
                    }
                    if (this.confidence == null) {
                        str = str + " confidence";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_MapMatchingMatching(this.routeIndex, this.distance.doubleValue(), this.duration.doubleValue(), this.geometry, this.weight.doubleValue(), this.weightName, this.legs, this.confidence.doubleValue(), this.routeOptions, this.voiceLanguage, this.requestUuid);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder confidence(double d7) {
                    this.confidence = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder distance(double d7) {
                    this.distance = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder duration(double d7) {
                    this.duration = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder geometry(@Nullable String str) {
                    this.geometry = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder legs(List<RouteLeg> list) {
                    if (list == null) {
                        throw new NullPointerException("Null legs");
                    }
                    this.legs = list;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder requestUuid(@Nullable String str) {
                    this.requestUuid = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder routeIndex(String str) {
                    this.routeIndex = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder routeOptions(@Nullable RouteOptions routeOptions) {
                    this.routeOptions = routeOptions;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder voiceLanguage(@Nullable String str) {
                    this.voiceLanguage = str;
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder weight(double d7) {
                    this.weight = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching.Builder
                public MapMatchingMatching.Builder weightName(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null weightName");
                    }
                    this.weightName = str;
                    return this;
                }

                Builder() {
                }

                private Builder(MapMatchingMatching mapMatchingMatching) {
                    this.routeIndex = mapMatchingMatching.routeIndex();
                    this.distance = Double.valueOf(mapMatchingMatching.distance());
                    this.duration = Double.valueOf(mapMatchingMatching.duration());
                    this.geometry = mapMatchingMatching.geometry();
                    this.weight = Double.valueOf(mapMatchingMatching.weight());
                    this.weightName = mapMatchingMatching.weightName();
                    this.legs = mapMatchingMatching.legs();
                    this.confidence = Double.valueOf(mapMatchingMatching.confidence());
                    this.routeOptions = mapMatchingMatching.routeOptions();
                    this.voiceLanguage = mapMatchingMatching.voiceLanguage();
                    this.requestUuid = mapMatchingMatching.requestUuid();
                }
            }

            {
                this.routeIndex = str;
                this.distance = d7;
                this.duration = d8;
                this.geometry = str2;
                this.weight = d9;
                if (str3 == null) {
                    throw new NullPointerException("Null weightName");
                }
                this.weightName = str3;
                if (list == null) {
                    throw new NullPointerException("Null legs");
                }
                this.legs = list;
                this.confidence = d10;
                this.routeOptions = routeOptions;
                this.voiceLanguage = str4;
                this.requestUuid = str5;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public double confidence() {
                return this.confidence;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public double distance() {
                return this.distance;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public double duration() {
                return this.duration;
            }

            public boolean equals(Object obj) {
                String str6;
                RouteOptions routeOptions2;
                String str7;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof MapMatchingMatching)) {
                    return false;
                }
                MapMatchingMatching mapMatchingMatching = (MapMatchingMatching) obj;
                String str8 = this.routeIndex;
                if (str8 != null ? str8.equals(mapMatchingMatching.routeIndex()) : mapMatchingMatching.routeIndex() == null) {
                    if (Double.doubleToLongBits(this.distance) == Double.doubleToLongBits(mapMatchingMatching.distance()) && Double.doubleToLongBits(this.duration) == Double.doubleToLongBits(mapMatchingMatching.duration()) && ((str6 = this.geometry) != null ? str6.equals(mapMatchingMatching.geometry()) : mapMatchingMatching.geometry() == null) && Double.doubleToLongBits(this.weight) == Double.doubleToLongBits(mapMatchingMatching.weight()) && this.weightName.equals(mapMatchingMatching.weightName()) && this.legs.equals(mapMatchingMatching.legs()) && Double.doubleToLongBits(this.confidence) == Double.doubleToLongBits(mapMatchingMatching.confidence()) && ((routeOptions2 = this.routeOptions) != null ? routeOptions2.equals(mapMatchingMatching.routeOptions()) : mapMatchingMatching.routeOptions() == null) && ((str7 = this.voiceLanguage) != null ? str7.equals(mapMatchingMatching.voiceLanguage()) : mapMatchingMatching.voiceLanguage() == null)) {
                        String str9 = this.requestUuid;
                        if (str9 == null) {
                            if (mapMatchingMatching.requestUuid() == null) {
                                return true;
                            }
                        } else if (str9.equals(mapMatchingMatching.requestUuid())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @Nullable
            public String geometry() {
                return this.geometry;
            }

            public int hashCode() {
                String str6 = this.routeIndex;
                int iHashCode = ((((((str6 == null ? 0 : str6.hashCode()) ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.distance) >>> 32) ^ Double.doubleToLongBits(this.distance)))) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.duration) >>> 32) ^ Double.doubleToLongBits(this.duration)))) * 1000003;
                String str7 = this.geometry;
                int iHashCode2 = (((((((((iHashCode ^ (str7 == null ? 0 : str7.hashCode())) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.weight) >>> 32) ^ Double.doubleToLongBits(this.weight)))) * 1000003) ^ this.weightName.hashCode()) * 1000003) ^ this.legs.hashCode()) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.confidence) >>> 32) ^ Double.doubleToLongBits(this.confidence)))) * 1000003;
                RouteOptions routeOptions2 = this.routeOptions;
                int iHashCode3 = (iHashCode2 ^ (routeOptions2 == null ? 0 : routeOptions2.hashCode())) * 1000003;
                String str8 = this.voiceLanguage;
                int iHashCode4 = (iHashCode3 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
                String str9 = this.requestUuid;
                return iHashCode4 ^ (str9 != null ? str9.hashCode() : 0);
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public List<RouteLeg> legs() {
                return this.legs;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @Nullable
            public String requestUuid() {
                return this.requestUuid;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @Nullable
            public String routeIndex() {
                return this.routeIndex;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @Nullable
            public RouteOptions routeOptions() {
                return this.routeOptions;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public MapMatchingMatching.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "MapMatchingMatching{routeIndex=" + this.routeIndex + ", distance=" + this.distance + ", duration=" + this.duration + ", geometry=" + this.geometry + ", weight=" + this.weight + ", weightName=" + this.weightName + ", legs=" + this.legs + ", confidence=" + this.confidence + ", routeOptions=" + this.routeOptions + ", voiceLanguage=" + this.voiceLanguage + ", requestUuid=" + this.requestUuid + "}";
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @Nullable
            @SerializedName("voiceLocale")
            public String voiceLanguage() {
                return this.voiceLanguage;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            public double weight() {
                return this.weight;
            }

            @Override // com.mapbox.api.matching.v5.models.MapMatchingMatching
            @SerializedName("weight_name")
            public String weightName() {
                return this.weightName;
            }
        };
    }
}
