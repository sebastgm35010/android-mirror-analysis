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
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import com.umeng.analytics.pro.f;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_Incident extends C$AutoValue_Incident {

    static final class GsonTypeAdapter extends TypeAdapter<Incident> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private volatile TypeAdapter<Congestion> congestion_adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<List<Integer>> list__integer_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;
        private volatile TypeAdapter<TrafficCodes> trafficCodes_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(Incident)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public Incident read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            Incident.Builder builder = Incident.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "sub_type":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.subType(adapter.read2(jsonReader));
                            break;
                        case "affected_road_names":
                            TypeAdapter<List<String>> adapter2 = this.list__string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                this.list__string_adapter = adapter2;
                            }
                            builder.affectedRoadNames(adapter2.read2(jsonReader));
                            break;
                        case "long_description":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.longDescription(adapter3.read2(jsonReader));
                            break;
                        case "start_time":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.startTime(adapter4.read2(jsonReader));
                            break;
                        case "num_lanes_blocked":
                            TypeAdapter<Integer> adapter5 = this.integer_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter5;
                            }
                            builder.numLanesBlocked(adapter5.read2(jsonReader));
                            break;
                        case "lanes_blocked":
                            TypeAdapter<List<String>> adapter6 = this.list__string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                this.list__string_adapter = adapter6;
                            }
                            builder.lanesBlocked(adapter6.read2(jsonReader));
                            break;
                        case "traffic_codes":
                            TypeAdapter<TrafficCodes> adapter7 = this.trafficCodes_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(TrafficCodes.class);
                                this.trafficCodes_adapter = adapter7;
                            }
                            builder.trafficCodes(adapter7.read2(jsonReader));
                            break;
                        case "geometry_index_start":
                            TypeAdapter<Integer> adapter8 = this.integer_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter8;
                            }
                            builder.geometryIndexStart(adapter8.read2(jsonReader));
                            break;
                        case "sub_type_description":
                            TypeAdapter<String> adapter9 = this.string_adapter;
                            if (adapter9 == null) {
                                adapter9 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter9;
                            }
                            builder.subTypeDescription(adapter9.read2(jsonReader));
                            break;
                        case "alertc_codes":
                            TypeAdapter<List<Integer>> adapter10 = this.list__integer_adapter;
                            if (adapter10 == null) {
                                adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                this.list__integer_adapter = adapter10;
                            }
                            builder.alertcCodes(adapter10.read2(jsonReader));
                            break;
                        case "iso_3166_1_alpha2":
                            TypeAdapter<String> adapter11 = this.string_adapter;
                            if (adapter11 == null) {
                                adapter11 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter11;
                            }
                            builder.countryCodeAlpha2(adapter11.read2(jsonReader));
                            break;
                        case "iso_3166_1_alpha3":
                            TypeAdapter<String> adapter12 = this.string_adapter;
                            if (adapter12 == null) {
                                adapter12 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter12;
                            }
                            builder.countryCodeAlpha3(adapter12.read2(jsonReader));
                            break;
                        case "end_time":
                            TypeAdapter<String> adapter13 = this.string_adapter;
                            if (adapter13 == null) {
                                adapter13 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter13;
                            }
                            builder.endTime(adapter13.read2(jsonReader));
                            break;
                        case "geometry_index_end":
                            TypeAdapter<Integer> adapter14 = this.integer_adapter;
                            if (adapter14 == null) {
                                adapter14 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter14;
                            }
                            builder.geometryIndexEnd(adapter14.read2(jsonReader));
                            break;
                        case "creation_time":
                            TypeAdapter<String> adapter15 = this.string_adapter;
                            if (adapter15 == null) {
                                adapter15 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter15;
                            }
                            builder.creationTime(adapter15.read2(jsonReader));
                            break;
                        default:
                            if ("id".equals(strNextName)) {
                                TypeAdapter<String> adapter16 = this.string_adapter;
                                if (adapter16 == null) {
                                    adapter16 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter16;
                                }
                                builder.id(adapter16.read2(jsonReader));
                                break;
                            } else {
                                if ("type".equals(strNextName)) {
                                    TypeAdapter<String> adapter17 = this.string_adapter;
                                    if (adapter17 == null) {
                                        adapter17 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter17;
                                    }
                                    builder.type(adapter17.read2(jsonReader));
                                } else if (RouteLayerConstants.CLOSURE_CONGESTION_VALUE.equals(strNextName)) {
                                    TypeAdapter<Boolean> adapter18 = this.boolean__adapter;
                                    if (adapter18 == null) {
                                        adapter18 = this.gson.getAdapter(Boolean.class);
                                        this.boolean__adapter = adapter18;
                                    }
                                    builder.closed(adapter18.read2(jsonReader));
                                } else if ("congestion".equals(strNextName)) {
                                    TypeAdapter<Congestion> adapter19 = this.congestion_adapter;
                                    if (adapter19 == null) {
                                        adapter19 = this.gson.getAdapter(Congestion.class);
                                        this.congestion_adapter = adapter19;
                                    }
                                    builder.congestion(adapter19.read2(jsonReader));
                                } else if ("description".equals(strNextName)) {
                                    TypeAdapter<String> adapter20 = this.string_adapter;
                                    if (adapter20 == null) {
                                        adapter20 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter20;
                                    }
                                    builder.description(adapter20.read2(jsonReader));
                                } else if (!"impact".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<String> adapter21 = this.string_adapter;
                                    if (adapter21 == null) {
                                        adapter21 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter21;
                                    }
                                    builder.impact(adapter21.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, Incident incident) throws IOException {
            if (incident == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (incident.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : incident.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("id");
            if (incident.id() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, incident.id());
            }
            jsonWriter.name("type");
            if (incident.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, incident.type());
            }
            jsonWriter.name(RouteLayerConstants.CLOSURE_CONGESTION_VALUE);
            if (incident.closed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter3 = this.boolean__adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter3;
                }
                adapter3.write(jsonWriter, incident.closed());
            }
            jsonWriter.name("congestion");
            if (incident.congestion() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Congestion> adapter4 = this.congestion_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Congestion.class);
                    this.congestion_adapter = adapter4;
                }
                adapter4.write(jsonWriter, incident.congestion());
            }
            jsonWriter.name("description");
            if (incident.description() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, incident.description());
            }
            jsonWriter.name("long_description");
            if (incident.longDescription() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, incident.longDescription());
            }
            jsonWriter.name("impact");
            if (incident.impact() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, incident.impact());
            }
            jsonWriter.name("sub_type");
            if (incident.subType() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, incident.subType());
            }
            jsonWriter.name("sub_type_description");
            if (incident.subTypeDescription() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter9 = this.string_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter9;
                }
                adapter9.write(jsonWriter, incident.subTypeDescription());
            }
            jsonWriter.name("alertc_codes");
            if (incident.alertcCodes() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter10 = this.list__integer_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter10;
                }
                adapter10.write(jsonWriter, incident.alertcCodes());
            }
            jsonWriter.name("traffic_codes");
            if (incident.trafficCodes() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<TrafficCodes> adapter11 = this.trafficCodes_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(TrafficCodes.class);
                    this.trafficCodes_adapter = adapter11;
                }
                adapter11.write(jsonWriter, incident.trafficCodes());
            }
            jsonWriter.name("geometry_index_start");
            if (incident.geometryIndexStart() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter12 = this.integer_adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter12;
                }
                adapter12.write(jsonWriter, incident.geometryIndexStart());
            }
            jsonWriter.name("geometry_index_end");
            if (incident.geometryIndexEnd() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter13 = this.integer_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter13;
                }
                adapter13.write(jsonWriter, incident.geometryIndexEnd());
            }
            jsonWriter.name("creation_time");
            if (incident.creationTime() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter14 = this.string_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter14;
                }
                adapter14.write(jsonWriter, incident.creationTime());
            }
            jsonWriter.name(f.f46312p);
            if (incident.startTime() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter15 = this.string_adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter15;
                }
                adapter15.write(jsonWriter, incident.startTime());
            }
            jsonWriter.name(f.f46313q);
            if (incident.endTime() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter16 = this.string_adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter16;
                }
                adapter16.write(jsonWriter, incident.endTime());
            }
            jsonWriter.name("iso_3166_1_alpha2");
            if (incident.countryCodeAlpha2() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter17 = this.string_adapter;
                if (adapter17 == null) {
                    adapter17 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter17;
                }
                adapter17.write(jsonWriter, incident.countryCodeAlpha2());
            }
            jsonWriter.name("iso_3166_1_alpha3");
            if (incident.countryCodeAlpha3() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter18 = this.string_adapter;
                if (adapter18 == null) {
                    adapter18 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter18;
                }
                adapter18.write(jsonWriter, incident.countryCodeAlpha3());
            }
            jsonWriter.name("lanes_blocked");
            if (incident.lanesBlocked() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter19 = this.list__string_adapter;
                if (adapter19 == null) {
                    adapter19 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter19;
                }
                adapter19.write(jsonWriter, incident.lanesBlocked());
            }
            jsonWriter.name("num_lanes_blocked");
            if (incident.numLanesBlocked() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter20 = this.integer_adapter;
                if (adapter20 == null) {
                    adapter20 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter20;
                }
                adapter20.write(jsonWriter, incident.numLanesBlocked());
            }
            jsonWriter.name("affected_road_names");
            if (incident.affectedRoadNames() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter21 = this.list__string_adapter;
                if (adapter21 == null) {
                    adapter21 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter21;
                }
                adapter21.write(jsonWriter, incident.affectedRoadNames());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_Incident(@Nullable Map<String, SerializableJsonElement> map, String str, @Nullable String str2, @Nullable Boolean bool, @Nullable Congestion congestion, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable List<Integer> list, @Nullable TrafficCodes trafficCodes, @Nullable Integer num, @Nullable Integer num2, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable List<String> list2, @Nullable Integer num3, @Nullable List<String> list3) {
        new Incident(map, str, str2, bool, congestion, str3, str4, str5, str6, str7, list, trafficCodes, num, num2, str8, str9, str10, str11, str12, list2, num3, list3) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_Incident
            private final List<String> affectedRoadNames;
            private final List<Integer> alertcCodes;
            private final Boolean closed;
            private final Congestion congestion;
            private final String countryCodeAlpha2;
            private final String countryCodeAlpha3;
            private final String creationTime;
            private final String description;
            private final String endTime;
            private final Integer geometryIndexEnd;
            private final Integer geometryIndexStart;
            private final String id;
            private final String impact;
            private final List<String> lanesBlocked;
            private final String longDescription;
            private final Integer numLanesBlocked;
            private final String startTime;
            private final String subType;
            private final String subTypeDescription;
            private final TrafficCodes trafficCodes;
            private final String type;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_Incident$Builder */
            static class Builder extends Incident.Builder {
                private List<String> affectedRoadNames;
                private List<Integer> alertcCodes;
                private Boolean closed;
                private Congestion congestion;
                private String countryCodeAlpha2;
                private String countryCodeAlpha3;
                private String creationTime;
                private String description;
                private String endTime;
                private Integer geometryIndexEnd;
                private Integer geometryIndexStart;
                private String id;
                private String impact;
                private List<String> lanesBlocked;
                private String longDescription;
                private Integer numLanesBlocked;
                private String startTime;
                private String subType;
                private String subTypeDescription;
                private TrafficCodes trafficCodes;
                private String type;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder affectedRoadNames(@Nullable List<String> list) {
                    this.affectedRoadNames = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder alertcCodes(@Nullable List<Integer> list) {
                    this.alertcCodes = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident build() {
                    String str = "";
                    if (this.id == null) {
                        str = " id";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_Incident(this.unrecognized, this.id, this.type, this.closed, this.congestion, this.description, this.longDescription, this.impact, this.subType, this.subTypeDescription, this.alertcCodes, this.trafficCodes, this.geometryIndexStart, this.geometryIndexEnd, this.creationTime, this.startTime, this.endTime, this.countryCodeAlpha2, this.countryCodeAlpha3, this.lanesBlocked, this.numLanesBlocked, this.affectedRoadNames);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder closed(@Nullable Boolean bool) {
                    this.closed = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder congestion(@Nullable Congestion congestion) {
                    this.congestion = congestion;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder countryCodeAlpha2(@Nullable String str) {
                    this.countryCodeAlpha2 = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder countryCodeAlpha3(@Nullable String str) {
                    this.countryCodeAlpha3 = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder creationTime(@Nullable String str) {
                    this.creationTime = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder description(@Nullable String str) {
                    this.description = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder endTime(@Nullable String str) {
                    this.endTime = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder geometryIndexEnd(@Nullable Integer num) {
                    this.geometryIndexEnd = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder geometryIndexStart(@Nullable Integer num) {
                    this.geometryIndexStart = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder id(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null id");
                    }
                    this.id = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder impact(@Nullable String str) {
                    this.impact = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder lanesBlocked(@Nullable List<String> list) {
                    this.lanesBlocked = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder longDescription(@Nullable String str) {
                    this.longDescription = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder numLanesBlocked(@Nullable Integer num) {
                    this.numLanesBlocked = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder startTime(@Nullable String str) {
                    this.startTime = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder subType(@Nullable String str) {
                    this.subType = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder subTypeDescription(@Nullable String str) {
                    this.subTypeDescription = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder trafficCodes(@Nullable TrafficCodes trafficCodes) {
                    this.trafficCodes = trafficCodes;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.Incident.Builder
                public Incident.Builder type(@Nullable String str) {
                    this.type = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                Incident.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(Incident incident) {
                    this.unrecognized = incident.unrecognized();
                    this.id = incident.id();
                    this.type = incident.type();
                    this.closed = incident.closed();
                    this.congestion = incident.congestion();
                    this.description = incident.description();
                    this.longDescription = incident.longDescription();
                    this.impact = incident.impact();
                    this.subType = incident.subType();
                    this.subTypeDescription = incident.subTypeDescription();
                    this.alertcCodes = incident.alertcCodes();
                    this.trafficCodes = incident.trafficCodes();
                    this.geometryIndexStart = incident.geometryIndexStart();
                    this.geometryIndexEnd = incident.geometryIndexEnd();
                    this.creationTime = incident.creationTime();
                    this.startTime = incident.startTime();
                    this.endTime = incident.endTime();
                    this.countryCodeAlpha2 = incident.countryCodeAlpha2();
                    this.countryCodeAlpha3 = incident.countryCodeAlpha3();
                    this.lanesBlocked = incident.lanesBlocked();
                    this.numLanesBlocked = incident.numLanesBlocked();
                    this.affectedRoadNames = incident.affectedRoadNames();
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null id");
                }
                this.id = str;
                this.type = str2;
                this.closed = bool;
                this.congestion = congestion;
                this.description = str3;
                this.longDescription = str4;
                this.impact = str5;
                this.subType = str6;
                this.subTypeDescription = str7;
                this.alertcCodes = list;
                this.trafficCodes = trafficCodes;
                this.geometryIndexStart = num;
                this.geometryIndexEnd = num2;
                this.creationTime = str8;
                this.startTime = str9;
                this.endTime = str10;
                this.countryCodeAlpha2 = str11;
                this.countryCodeAlpha3 = str12;
                this.lanesBlocked = list2;
                this.numLanesBlocked = num3;
                this.affectedRoadNames = list3;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("affected_road_names")
            public List<String> affectedRoadNames() {
                return this.affectedRoadNames;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("alertc_codes")
            public List<Integer> alertcCodes() {
                return this.alertcCodes;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            public Boolean closed() {
                return this.closed;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            public Congestion congestion() {
                return this.congestion;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("iso_3166_1_alpha2")
            public String countryCodeAlpha2() {
                return this.countryCodeAlpha2;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("iso_3166_1_alpha3")
            public String countryCodeAlpha3() {
                return this.countryCodeAlpha3;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("creation_time")
            public String creationTime() {
                return this.creationTime;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            public String description() {
                return this.description;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName(f.f46313q)
            public String endTime() {
                return this.endTime;
            }

            public boolean equals(Object obj) {
                String str13;
                Boolean bool2;
                Congestion congestion2;
                String str14;
                String str15;
                String str16;
                String str17;
                String str18;
                List<Integer> list4;
                TrafficCodes trafficCodes2;
                Integer num4;
                Integer num5;
                String str19;
                String str20;
                String str21;
                String str22;
                String str23;
                List<String> list5;
                Integer num6;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof Incident)) {
                    return false;
                }
                Incident incident = (Incident) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(incident.unrecognized()) : incident.unrecognized() == null) {
                    if (this.id.equals(incident.id()) && ((str13 = this.type) != null ? str13.equals(incident.type()) : incident.type() == null) && ((bool2 = this.closed) != null ? bool2.equals(incident.closed()) : incident.closed() == null) && ((congestion2 = this.congestion) != null ? congestion2.equals(incident.congestion()) : incident.congestion() == null) && ((str14 = this.description) != null ? str14.equals(incident.description()) : incident.description() == null) && ((str15 = this.longDescription) != null ? str15.equals(incident.longDescription()) : incident.longDescription() == null) && ((str16 = this.impact) != null ? str16.equals(incident.impact()) : incident.impact() == null) && ((str17 = this.subType) != null ? str17.equals(incident.subType()) : incident.subType() == null) && ((str18 = this.subTypeDescription) != null ? str18.equals(incident.subTypeDescription()) : incident.subTypeDescription() == null) && ((list4 = this.alertcCodes) != null ? list4.equals(incident.alertcCodes()) : incident.alertcCodes() == null) && ((trafficCodes2 = this.trafficCodes) != null ? trafficCodes2.equals(incident.trafficCodes()) : incident.trafficCodes() == null) && ((num4 = this.geometryIndexStart) != null ? num4.equals(incident.geometryIndexStart()) : incident.geometryIndexStart() == null) && ((num5 = this.geometryIndexEnd) != null ? num5.equals(incident.geometryIndexEnd()) : incident.geometryIndexEnd() == null) && ((str19 = this.creationTime) != null ? str19.equals(incident.creationTime()) : incident.creationTime() == null) && ((str20 = this.startTime) != null ? str20.equals(incident.startTime()) : incident.startTime() == null) && ((str21 = this.endTime) != null ? str21.equals(incident.endTime()) : incident.endTime() == null) && ((str22 = this.countryCodeAlpha2) != null ? str22.equals(incident.countryCodeAlpha2()) : incident.countryCodeAlpha2() == null) && ((str23 = this.countryCodeAlpha3) != null ? str23.equals(incident.countryCodeAlpha3()) : incident.countryCodeAlpha3() == null) && ((list5 = this.lanesBlocked) != null ? list5.equals(incident.lanesBlocked()) : incident.lanesBlocked() == null) && ((num6 = this.numLanesBlocked) != null ? num6.equals(incident.numLanesBlocked()) : incident.numLanesBlocked() == null)) {
                        List<String> list6 = this.affectedRoadNames;
                        if (list6 == null) {
                            if (incident.affectedRoadNames() == null) {
                                return true;
                            }
                        } else if (list6.equals(incident.affectedRoadNames())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("geometry_index_end")
            public Integer geometryIndexEnd() {
                return this.geometryIndexEnd;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("geometry_index_start")
            public Integer geometryIndexStart() {
                return this.geometryIndexStart;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.id.hashCode()) * 1000003;
                String str13 = this.type;
                int iHashCode2 = (iHashCode ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
                Boolean bool2 = this.closed;
                int iHashCode3 = (iHashCode2 ^ (bool2 == null ? 0 : bool2.hashCode())) * 1000003;
                Congestion congestion2 = this.congestion;
                int iHashCode4 = (iHashCode3 ^ (congestion2 == null ? 0 : congestion2.hashCode())) * 1000003;
                String str14 = this.description;
                int iHashCode5 = (iHashCode4 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
                String str15 = this.longDescription;
                int iHashCode6 = (iHashCode5 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
                String str16 = this.impact;
                int iHashCode7 = (iHashCode6 ^ (str16 == null ? 0 : str16.hashCode())) * 1000003;
                String str17 = this.subType;
                int iHashCode8 = (iHashCode7 ^ (str17 == null ? 0 : str17.hashCode())) * 1000003;
                String str18 = this.subTypeDescription;
                int iHashCode9 = (iHashCode8 ^ (str18 == null ? 0 : str18.hashCode())) * 1000003;
                List<Integer> list4 = this.alertcCodes;
                int iHashCode10 = (iHashCode9 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
                TrafficCodes trafficCodes2 = this.trafficCodes;
                int iHashCode11 = (iHashCode10 ^ (trafficCodes2 == null ? 0 : trafficCodes2.hashCode())) * 1000003;
                Integer num4 = this.geometryIndexStart;
                int iHashCode12 = (iHashCode11 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
                Integer num5 = this.geometryIndexEnd;
                int iHashCode13 = (iHashCode12 ^ (num5 == null ? 0 : num5.hashCode())) * 1000003;
                String str19 = this.creationTime;
                int iHashCode14 = (iHashCode13 ^ (str19 == null ? 0 : str19.hashCode())) * 1000003;
                String str20 = this.startTime;
                int iHashCode15 = (iHashCode14 ^ (str20 == null ? 0 : str20.hashCode())) * 1000003;
                String str21 = this.endTime;
                int iHashCode16 = (iHashCode15 ^ (str21 == null ? 0 : str21.hashCode())) * 1000003;
                String str22 = this.countryCodeAlpha2;
                int iHashCode17 = (iHashCode16 ^ (str22 == null ? 0 : str22.hashCode())) * 1000003;
                String str23 = this.countryCodeAlpha3;
                int iHashCode18 = (iHashCode17 ^ (str23 == null ? 0 : str23.hashCode())) * 1000003;
                List<String> list5 = this.lanesBlocked;
                int iHashCode19 = (iHashCode18 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
                Integer num6 = this.numLanesBlocked;
                int iHashCode20 = (iHashCode19 ^ (num6 == null ? 0 : num6.hashCode())) * 1000003;
                List<String> list6 = this.affectedRoadNames;
                return iHashCode20 ^ (list6 != null ? list6.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @NonNull
            public String id() {
                return this.id;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @Incident.ImpactType
            public String impact() {
                return this.impact;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("lanes_blocked")
            public List<String> lanesBlocked() {
                return this.lanesBlocked;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("long_description")
            public String longDescription() {
                return this.longDescription;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("num_lanes_blocked")
            public Integer numLanesBlocked() {
                return this.numLanesBlocked;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName(f.f46312p)
            public String startTime() {
                return this.startTime;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("sub_type")
            public String subType() {
                return this.subType;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("sub_type_description")
            public String subTypeDescription() {
                return this.subTypeDescription;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            public Incident.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "Incident{unrecognized=" + this.unrecognized + ", id=" + this.id + ", type=" + this.type + ", closed=" + this.closed + ", congestion=" + this.congestion + ", description=" + this.description + ", longDescription=" + this.longDescription + ", impact=" + this.impact + ", subType=" + this.subType + ", subTypeDescription=" + this.subTypeDescription + ", alertcCodes=" + this.alertcCodes + ", trafficCodes=" + this.trafficCodes + ", geometryIndexStart=" + this.geometryIndexStart + ", geometryIndexEnd=" + this.geometryIndexEnd + ", creationTime=" + this.creationTime + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", countryCodeAlpha2=" + this.countryCodeAlpha2 + ", countryCodeAlpha3=" + this.countryCodeAlpha3 + ", lanesBlocked=" + this.lanesBlocked + ", numLanesBlocked=" + this.numLanesBlocked + ", affectedRoadNames=" + this.affectedRoadNames + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @SerializedName("traffic_codes")
            public TrafficCodes trafficCodes() {
                return this.trafficCodes;
            }

            @Override // com.mapbox.api.directions.v5.models.Incident
            @Nullable
            @Incident.IncidentType
            public String type() {
                return this.type;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
