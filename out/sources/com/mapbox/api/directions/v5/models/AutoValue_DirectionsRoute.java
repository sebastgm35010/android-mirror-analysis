package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.navigation.base.internal.utils.Constants;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_DirectionsRoute extends C$AutoValue_DirectionsRoute {

    static final class GsonTypeAdapter extends TypeAdapter<DirectionsRoute> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<List<DirectionsWaypoint>> list__directionsWaypoint_adapter;
        private volatile TypeAdapter<List<RouteLeg>> list__routeLeg_adapter;
        private volatile TypeAdapter<List<TollCost>> list__tollCost_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<RouteOptions> routeOptions_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(DirectionsRoute)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public DirectionsRoute read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            DirectionsRoute.Builder builder = DirectionsRoute.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "duration_typical":
                            TypeAdapter<Double> adapter = this.double__adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter;
                            }
                            builder.durationTypical(adapter.read2(jsonReader));
                            break;
                        case "toll_costs":
                            TypeAdapter<List<TollCost>> adapter2 = this.list__tollCost_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, TollCost.class));
                                this.list__tollCost_adapter = adapter2;
                            }
                            builder.tollCosts(adapter2.read2(jsonReader));
                            break;
                        case "voiceLocale":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.voiceLanguage(adapter3.read2(jsonReader));
                            break;
                        case "weight_name":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.weightName(adapter4.read2(jsonReader));
                            break;
                        default:
                            if ("routeIndex".equals(strNextName)) {
                                TypeAdapter<String> adapter5 = this.string_adapter;
                                if (adapter5 == null) {
                                    adapter5 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter5;
                                }
                                builder.routeIndex(adapter5.read2(jsonReader));
                                break;
                            } else {
                                if ("distance".equals(strNextName)) {
                                    TypeAdapter<Double> adapter6 = this.double__adapter;
                                    if (adapter6 == null) {
                                        adapter6 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter6;
                                    }
                                    builder.distance(adapter6.read2(jsonReader));
                                } else if ("duration".equals(strNextName)) {
                                    TypeAdapter<Double> adapter7 = this.double__adapter;
                                    if (adapter7 == null) {
                                        adapter7 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter7;
                                    }
                                    builder.duration(adapter7.read2(jsonReader));
                                } else if ("geometry".equals(strNextName)) {
                                    TypeAdapter<String> adapter8 = this.string_adapter;
                                    if (adapter8 == null) {
                                        adapter8 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter8;
                                    }
                                    builder.geometry(adapter8.read2(jsonReader));
                                } else if ("weight".equals(strNextName)) {
                                    TypeAdapter<Double> adapter9 = this.double__adapter;
                                    if (adapter9 == null) {
                                        adapter9 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter9;
                                    }
                                    builder.weight(adapter9.read2(jsonReader));
                                } else if ("legs".equals(strNextName)) {
                                    TypeAdapter<List<RouteLeg>> adapter10 = this.list__routeLeg_adapter;
                                    if (adapter10 == null) {
                                        adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, RouteLeg.class));
                                        this.list__routeLeg_adapter = adapter10;
                                    }
                                    builder.legs(adapter10.read2(jsonReader));
                                } else if (Constants.RouteResponse.KEY_WAYPOINTS.equals(strNextName)) {
                                    TypeAdapter<List<DirectionsWaypoint>> adapter11 = this.list__directionsWaypoint_adapter;
                                    if (adapter11 == null) {
                                        adapter11 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                                        this.list__directionsWaypoint_adapter = adapter11;
                                    }
                                    builder.waypoints(adapter11.read2(jsonReader));
                                } else if ("routeOptions".equals(strNextName)) {
                                    TypeAdapter<RouteOptions> adapter12 = this.routeOptions_adapter;
                                    if (adapter12 == null) {
                                        adapter12 = this.gson.getAdapter(RouteOptions.class);
                                        this.routeOptions_adapter = adapter12;
                                    }
                                    builder.routeOptions(adapter12.read2(jsonReader));
                                } else if (!"requestUuid".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<String> adapter13 = this.string_adapter;
                                    if (adapter13 == null) {
                                        adapter13 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter13;
                                    }
                                    builder.requestUuid(adapter13.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, DirectionsRoute directionsRoute) throws IOException {
            if (directionsRoute == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (directionsRoute.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : directionsRoute.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("routeIndex");
            if (directionsRoute.routeIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, directionsRoute.routeIndex());
            }
            jsonWriter.name("distance");
            if (directionsRoute.distance() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, directionsRoute.distance());
            }
            jsonWriter.name("duration");
            if (directionsRoute.duration() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter3 = this.double__adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter3;
                }
                adapter3.write(jsonWriter, directionsRoute.duration());
            }
            jsonWriter.name("duration_typical");
            if (directionsRoute.durationTypical() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter4 = this.double__adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter4;
                }
                adapter4.write(jsonWriter, directionsRoute.durationTypical());
            }
            jsonWriter.name("geometry");
            if (directionsRoute.geometry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, directionsRoute.geometry());
            }
            jsonWriter.name("weight");
            if (directionsRoute.weight() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter6 = this.double__adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter6;
                }
                adapter6.write(jsonWriter, directionsRoute.weight());
            }
            jsonWriter.name("weight_name");
            if (directionsRoute.weightName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, directionsRoute.weightName());
            }
            jsonWriter.name("legs");
            if (directionsRoute.legs() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<RouteLeg>> adapter8 = this.list__routeLeg_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, RouteLeg.class));
                    this.list__routeLeg_adapter = adapter8;
                }
                adapter8.write(jsonWriter, directionsRoute.legs());
            }
            jsonWriter.name(Constants.RouteResponse.KEY_WAYPOINTS);
            if (directionsRoute.waypoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<DirectionsWaypoint>> adapter9 = this.list__directionsWaypoint_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(TypeToken.getParameterized(List.class, DirectionsWaypoint.class));
                    this.list__directionsWaypoint_adapter = adapter9;
                }
                adapter9.write(jsonWriter, directionsRoute.waypoints());
            }
            jsonWriter.name("routeOptions");
            if (directionsRoute.routeOptions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<RouteOptions> adapter10 = this.routeOptions_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(RouteOptions.class);
                    this.routeOptions_adapter = adapter10;
                }
                adapter10.write(jsonWriter, directionsRoute.routeOptions());
            }
            jsonWriter.name("voiceLocale");
            if (directionsRoute.voiceLanguage() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter11 = this.string_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter11;
                }
                adapter11.write(jsonWriter, directionsRoute.voiceLanguage());
            }
            jsonWriter.name("requestUuid");
            if (directionsRoute.requestUuid() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter12 = this.string_adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter12;
                }
                adapter12.write(jsonWriter, directionsRoute.requestUuid());
            }
            jsonWriter.name("toll_costs");
            if (directionsRoute.tollCosts() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<TollCost>> adapter13 = this.list__tollCost_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(TypeToken.getParameterized(List.class, TollCost.class));
                    this.list__tollCost_adapter = adapter13;
                }
                adapter13.write(jsonWriter, directionsRoute.tollCosts());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_DirectionsRoute(@Nullable Map<String, SerializableJsonElement> map, @Nullable String str, Double d7, Double d8, @Nullable Double d9, @Nullable String str2, @Nullable Double d10, @Nullable String str3, @Nullable List<RouteLeg> list, @Nullable List<DirectionsWaypoint> list2, @Nullable RouteOptions routeOptions, @Nullable String str4, @Nullable String str5, @Nullable List<TollCost> list3) {
        new DirectionsRoute(map, str, d7, d8, d9, str2, d10, str3, list, list2, routeOptions, str4, str5, list3) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_DirectionsRoute
            private final Double distance;
            private final Double duration;
            private final Double durationTypical;
            private final String geometry;
            private final List<RouteLeg> legs;
            private final String requestUuid;
            private final String routeIndex;
            private final RouteOptions routeOptions;
            private final List<TollCost> tollCosts;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final String voiceLanguage;
            private final List<DirectionsWaypoint> waypoints;
            private final Double weight;
            private final String weightName;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_DirectionsRoute$Builder */
            static class Builder extends DirectionsRoute.Builder {
                private Double distance;
                private Double duration;
                private Double durationTypical;
                private String geometry;
                private List<RouteLeg> legs;
                private String requestUuid;
                private String routeIndex;
                private RouteOptions routeOptions;
                private List<TollCost> tollCosts;
                private Map<String, SerializableJsonElement> unrecognized;
                private String voiceLanguage;
                private List<DirectionsWaypoint> waypoints;
                private Double weight;
                private String weightName;

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute build() {
                    String str = "";
                    if (this.distance == null) {
                        str = " distance";
                    }
                    if (this.duration == null) {
                        str = str + " duration";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_DirectionsRoute(this.unrecognized, this.routeIndex, this.distance, this.duration, this.durationTypical, this.geometry, this.weight, this.weightName, this.legs, this.waypoints, this.routeOptions, this.voiceLanguage, this.requestUuid, this.tollCosts);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder distance(Double d7) {
                    if (d7 == null) {
                        throw new NullPointerException("Null distance");
                    }
                    this.distance = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder duration(Double d7) {
                    if (d7 == null) {
                        throw new NullPointerException("Null duration");
                    }
                    this.duration = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder durationTypical(@Nullable Double d7) {
                    this.durationTypical = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder geometry(@Nullable String str) {
                    this.geometry = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder legs(@Nullable List<RouteLeg> list) {
                    this.legs = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder requestUuid(@Nullable String str) {
                    this.requestUuid = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder routeIndex(String str) {
                    this.routeIndex = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder routeOptions(@Nullable RouteOptions routeOptions) {
                    this.routeOptions = routeOptions;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder tollCosts(@Nullable List<TollCost> list) {
                    this.tollCosts = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder voiceLanguage(@Nullable String str) {
                    this.voiceLanguage = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder waypoints(@Nullable List<DirectionsWaypoint> list) {
                    this.waypoints = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder weight(@Nullable Double d7) {
                    this.weight = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsRoute.Builder
                public DirectionsRoute.Builder weightName(@Nullable String str) {
                    this.weightName = str;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                DirectionsRoute.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(DirectionsRoute directionsRoute) {
                    this.unrecognized = directionsRoute.unrecognized();
                    this.routeIndex = directionsRoute.routeIndex();
                    this.distance = directionsRoute.distance();
                    this.duration = directionsRoute.duration();
                    this.durationTypical = directionsRoute.durationTypical();
                    this.geometry = directionsRoute.geometry();
                    this.weight = directionsRoute.weight();
                    this.weightName = directionsRoute.weightName();
                    this.legs = directionsRoute.legs();
                    this.waypoints = directionsRoute.waypoints();
                    this.routeOptions = directionsRoute.routeOptions();
                    this.voiceLanguage = directionsRoute.voiceLanguage();
                    this.requestUuid = directionsRoute.requestUuid();
                    this.tollCosts = directionsRoute.tollCosts();
                }
            }

            {
                this.unrecognized = map;
                this.routeIndex = str;
                if (d7 == null) {
                    throw new NullPointerException("Null distance");
                }
                this.distance = d7;
                if (d8 == null) {
                    throw new NullPointerException("Null duration");
                }
                this.duration = d8;
                this.durationTypical = d9;
                this.geometry = str2;
                this.weight = d10;
                this.weightName = str3;
                this.legs = list;
                this.waypoints = list2;
                this.routeOptions = routeOptions;
                this.voiceLanguage = str4;
                this.requestUuid = str5;
                this.tollCosts = list3;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @NonNull
            public Double distance() {
                return this.distance;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @NonNull
            public Double duration() {
                return this.duration;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            @SerializedName("duration_typical")
            public Double durationTypical() {
                return this.durationTypical;
            }

            public boolean equals(Object obj) {
                Double d11;
                String str6;
                Double d12;
                String str7;
                List<RouteLeg> list4;
                List<DirectionsWaypoint> list5;
                RouteOptions routeOptions2;
                String str8;
                String str9;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof DirectionsRoute)) {
                    return false;
                }
                DirectionsRoute directionsRoute = (DirectionsRoute) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(directionsRoute.unrecognized()) : directionsRoute.unrecognized() == null) {
                    String str10 = this.routeIndex;
                    if (str10 != null ? str10.equals(directionsRoute.routeIndex()) : directionsRoute.routeIndex() == null) {
                        if (this.distance.equals(directionsRoute.distance()) && this.duration.equals(directionsRoute.duration()) && ((d11 = this.durationTypical) != null ? d11.equals(directionsRoute.durationTypical()) : directionsRoute.durationTypical() == null) && ((str6 = this.geometry) != null ? str6.equals(directionsRoute.geometry()) : directionsRoute.geometry() == null) && ((d12 = this.weight) != null ? d12.equals(directionsRoute.weight()) : directionsRoute.weight() == null) && ((str7 = this.weightName) != null ? str7.equals(directionsRoute.weightName()) : directionsRoute.weightName() == null) && ((list4 = this.legs) != null ? list4.equals(directionsRoute.legs()) : directionsRoute.legs() == null) && ((list5 = this.waypoints) != null ? list5.equals(directionsRoute.waypoints()) : directionsRoute.waypoints() == null) && ((routeOptions2 = this.routeOptions) != null ? routeOptions2.equals(directionsRoute.routeOptions()) : directionsRoute.routeOptions() == null) && ((str8 = this.voiceLanguage) != null ? str8.equals(directionsRoute.voiceLanguage()) : directionsRoute.voiceLanguage() == null) && ((str9 = this.requestUuid) != null ? str9.equals(directionsRoute.requestUuid()) : directionsRoute.requestUuid() == null)) {
                            List<TollCost> list6 = this.tollCosts;
                            if (list6 == null) {
                                if (directionsRoute.tollCosts() == null) {
                                    return true;
                                }
                            } else if (list6.equals(directionsRoute.tollCosts())) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public String geometry() {
                return this.geometry;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str6 = this.routeIndex;
                int iHashCode2 = (((((iHashCode ^ (str6 == null ? 0 : str6.hashCode())) * 1000003) ^ this.distance.hashCode()) * 1000003) ^ this.duration.hashCode()) * 1000003;
                Double d11 = this.durationTypical;
                int iHashCode3 = (iHashCode2 ^ (d11 == null ? 0 : d11.hashCode())) * 1000003;
                String str7 = this.geometry;
                int iHashCode4 = (iHashCode3 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
                Double d12 = this.weight;
                int iHashCode5 = (iHashCode4 ^ (d12 == null ? 0 : d12.hashCode())) * 1000003;
                String str8 = this.weightName;
                int iHashCode6 = (iHashCode5 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
                List<RouteLeg> list4 = this.legs;
                int iHashCode7 = (iHashCode6 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
                List<DirectionsWaypoint> list5 = this.waypoints;
                int iHashCode8 = (iHashCode7 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
                RouteOptions routeOptions2 = this.routeOptions;
                int iHashCode9 = (iHashCode8 ^ (routeOptions2 == null ? 0 : routeOptions2.hashCode())) * 1000003;
                String str9 = this.voiceLanguage;
                int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                String str10 = this.requestUuid;
                int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                List<TollCost> list6 = this.tollCosts;
                return iHashCode11 ^ (list6 != null ? list6.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public List<RouteLeg> legs() {
                return this.legs;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public String requestUuid() {
                return this.requestUuid;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public String routeIndex() {
                return this.routeIndex;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public RouteOptions routeOptions() {
                return this.routeOptions;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            public DirectionsRoute.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "DirectionsRoute{unrecognized=" + this.unrecognized + ", routeIndex=" + this.routeIndex + ", distance=" + this.distance + ", duration=" + this.duration + ", durationTypical=" + this.durationTypical + ", geometry=" + this.geometry + ", weight=" + this.weight + ", weightName=" + this.weightName + ", legs=" + this.legs + ", waypoints=" + this.waypoints + ", routeOptions=" + this.routeOptions + ", voiceLanguage=" + this.voiceLanguage + ", requestUuid=" + this.requestUuid + ", tollCosts=" + this.tollCosts + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            @SerializedName("toll_costs")
            public List<TollCost> tollCosts() {
                return this.tollCosts;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            @SerializedName("voiceLocale")
            public String voiceLanguage() {
                return this.voiceLanguage;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public List<DirectionsWaypoint> waypoints() {
                return this.waypoints;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            public Double weight() {
                return this.weight;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsRoute
            @Nullable
            @SerializedName("weight_name")
            public String weightName() {
                return this.weightName;
            }
        };
    }
}
