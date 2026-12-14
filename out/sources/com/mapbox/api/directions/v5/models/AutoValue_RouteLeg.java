package com.mapbox.api.directions.v5.models;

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
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RouteLeg extends C$AutoValue_RouteLeg {

    static final class GsonTypeAdapter extends TypeAdapter<RouteLeg> {
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<LegAnnotation> legAnnotation_adapter;
        private volatile TypeAdapter<List<Admin>> list__admin_adapter;
        private volatile TypeAdapter<List<Closure>> list__closure_adapter;
        private volatile TypeAdapter<List<Incident>> list__incident_adapter;
        private volatile TypeAdapter<List<LegStep>> list__legStep_adapter;
        private volatile TypeAdapter<List<SilentWaypoint>> list__silentWaypoint_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RouteLeg)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RouteLeg read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            RouteLeg.Builder builder = RouteLeg.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("duration_typical")) {
                        TypeAdapter<Double> adapter = this.double__adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter;
                        }
                        builder.durationTypical(adapter.read2(jsonReader));
                    } else if (strNextName.equals("via_waypoints")) {
                        TypeAdapter<List<SilentWaypoint>> adapter2 = this.list__silentWaypoint_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, SilentWaypoint.class));
                            this.list__silentWaypoint_adapter = adapter2;
                        }
                        builder.viaWaypoints(adapter2.read2(jsonReader));
                    } else if ("distance".equals(strNextName)) {
                        TypeAdapter<Double> adapter3 = this.double__adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter3;
                        }
                        builder.distance(adapter3.read2(jsonReader));
                    } else if ("duration".equals(strNextName)) {
                        TypeAdapter<Double> adapter4 = this.double__adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(Double.class);
                            this.double__adapter = adapter4;
                        }
                        builder.duration(adapter4.read2(jsonReader));
                    } else if ("summary".equals(strNextName)) {
                        TypeAdapter<String> adapter5 = this.string_adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter5;
                        }
                        builder.summary(adapter5.read2(jsonReader));
                    } else if ("admins".equals(strNextName)) {
                        TypeAdapter<List<Admin>> adapter6 = this.list__admin_adapter;
                        if (adapter6 == null) {
                            adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Admin.class));
                            this.list__admin_adapter = adapter6;
                        }
                        builder.admins(adapter6.read2(jsonReader));
                    } else if ("steps".equals(strNextName)) {
                        TypeAdapter<List<LegStep>> adapter7 = this.list__legStep_adapter;
                        if (adapter7 == null) {
                            adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, LegStep.class));
                            this.list__legStep_adapter = adapter7;
                        }
                        builder.steps(adapter7.read2(jsonReader));
                    } else if ("incidents".equals(strNextName)) {
                        TypeAdapter<List<Incident>> adapter8 = this.list__incident_adapter;
                        if (adapter8 == null) {
                            adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Incident.class));
                            this.list__incident_adapter = adapter8;
                        }
                        builder.incidents(adapter8.read2(jsonReader));
                    } else if ("annotation".equals(strNextName)) {
                        TypeAdapter<LegAnnotation> adapter9 = this.legAnnotation_adapter;
                        if (adapter9 == null) {
                            adapter9 = this.gson.getAdapter(LegAnnotation.class);
                            this.legAnnotation_adapter = adapter9;
                        }
                        builder.annotation(adapter9.read2(jsonReader));
                    } else if ("closures".equals(strNextName)) {
                        TypeAdapter<List<Closure>> adapter10 = this.list__closure_adapter;
                        if (adapter10 == null) {
                            adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Closure.class));
                            this.list__closure_adapter = adapter10;
                        }
                        builder.closures(adapter10.read2(jsonReader));
                    } else {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                            builder.unrecognized(linkedHashMap);
                        }
                        linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, RouteLeg routeLeg) throws IOException {
            if (routeLeg == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (routeLeg.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : routeLeg.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("via_waypoints");
            if (routeLeg.viaWaypoints() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<SilentWaypoint>> adapter = this.list__silentWaypoint_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, SilentWaypoint.class));
                    this.list__silentWaypoint_adapter = adapter;
                }
                adapter.write(jsonWriter, routeLeg.viaWaypoints());
            }
            jsonWriter.name("distance");
            if (routeLeg.distance() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter2 = this.double__adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter2;
                }
                adapter2.write(jsonWriter, routeLeg.distance());
            }
            jsonWriter.name("duration");
            if (routeLeg.duration() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter3 = this.double__adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter3;
                }
                adapter3.write(jsonWriter, routeLeg.duration());
            }
            jsonWriter.name("duration_typical");
            if (routeLeg.durationTypical() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter4 = this.double__adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter4;
                }
                adapter4.write(jsonWriter, routeLeg.durationTypical());
            }
            jsonWriter.name("summary");
            if (routeLeg.summary() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, routeLeg.summary());
            }
            jsonWriter.name("admins");
            if (routeLeg.admins() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Admin>> adapter6 = this.list__admin_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Admin.class));
                    this.list__admin_adapter = adapter6;
                }
                adapter6.write(jsonWriter, routeLeg.admins());
            }
            jsonWriter.name("steps");
            if (routeLeg.steps() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<LegStep>> adapter7 = this.list__legStep_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, LegStep.class));
                    this.list__legStep_adapter = adapter7;
                }
                adapter7.write(jsonWriter, routeLeg.steps());
            }
            jsonWriter.name("incidents");
            if (routeLeg.incidents() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Incident>> adapter8 = this.list__incident_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Incident.class));
                    this.list__incident_adapter = adapter8;
                }
                adapter8.write(jsonWriter, routeLeg.incidents());
            }
            jsonWriter.name("annotation");
            if (routeLeg.annotation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<LegAnnotation> adapter9 = this.legAnnotation_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(LegAnnotation.class);
                    this.legAnnotation_adapter = adapter9;
                }
                adapter9.write(jsonWriter, routeLeg.annotation());
            }
            jsonWriter.name("closures");
            if (routeLeg.closures() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Closure>> adapter10 = this.list__closure_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Closure.class));
                    this.list__closure_adapter = adapter10;
                }
                adapter10.write(jsonWriter, routeLeg.closures());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RouteLeg(@Nullable Map<String, SerializableJsonElement> map, @Nullable List<SilentWaypoint> list, @Nullable Double d7, @Nullable Double d8, @Nullable Double d9, @Nullable String str, @Nullable List<Admin> list2, @Nullable List<LegStep> list3, @Nullable List<Incident> list4, @Nullable LegAnnotation legAnnotation, @Nullable List<Closure> list5) {
        new RouteLeg(map, list, d7, d8, d9, str, list2, list3, list4, legAnnotation, list5) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_RouteLeg
            private final List<Admin> admins;
            private final LegAnnotation annotation;
            private final List<Closure> closures;
            private final Double distance;
            private final Double duration;
            private final Double durationTypical;
            private final List<Incident> incidents;
            private final List<LegStep> steps;
            private final String summary;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final List<SilentWaypoint> viaWaypoints;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_RouteLeg$Builder */
            static class Builder extends RouteLeg.Builder {
                private List<Admin> admins;
                private LegAnnotation annotation;
                private List<Closure> closures;
                private Double distance;
                private Double duration;
                private Double durationTypical;
                private List<Incident> incidents;
                private List<LegStep> steps;
                private String summary;
                private Map<String, SerializableJsonElement> unrecognized;
                private List<SilentWaypoint> viaWaypoints;

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder admins(@Nullable List<Admin> list) {
                    this.admins = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder annotation(@Nullable LegAnnotation legAnnotation) {
                    this.annotation = legAnnotation;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg build() {
                    return new AutoValue_RouteLeg(this.unrecognized, this.viaWaypoints, this.distance, this.duration, this.durationTypical, this.summary, this.admins, this.steps, this.incidents, this.annotation, this.closures);
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder closures(@Nullable List<Closure> list) {
                    this.closures = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder distance(@Nullable Double d7) {
                    this.distance = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder duration(@Nullable Double d7) {
                    this.duration = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder durationTypical(@Nullable Double d7) {
                    this.durationTypical = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder incidents(@Nullable List<Incident> list) {
                    this.incidents = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder steps(@Nullable List<LegStep> list) {
                    this.steps = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder summary(@Nullable String str) {
                    this.summary = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.RouteLeg.Builder
                public RouteLeg.Builder viaWaypoints(@Nullable List<SilentWaypoint> list) {
                    this.viaWaypoints = list;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                RouteLeg.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(RouteLeg routeLeg) {
                    this.unrecognized = routeLeg.unrecognized();
                    this.viaWaypoints = routeLeg.viaWaypoints();
                    this.distance = routeLeg.distance();
                    this.duration = routeLeg.duration();
                    this.durationTypical = routeLeg.durationTypical();
                    this.summary = routeLeg.summary();
                    this.admins = routeLeg.admins();
                    this.steps = routeLeg.steps();
                    this.incidents = routeLeg.incidents();
                    this.annotation = routeLeg.annotation();
                    this.closures = routeLeg.closures();
                }
            }

            {
                this.unrecognized = map;
                this.viaWaypoints = list;
                this.distance = d7;
                this.duration = d8;
                this.durationTypical = d9;
                this.summary = str;
                this.admins = list2;
                this.steps = list3;
                this.incidents = list4;
                this.annotation = legAnnotation;
                this.closures = list5;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public List<Admin> admins() {
                return this.admins;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public LegAnnotation annotation() {
                return this.annotation;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public List<Closure> closures() {
                return this.closures;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public Double distance() {
                return this.distance;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public Double duration() {
                return this.duration;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            @SerializedName("duration_typical")
            public Double durationTypical() {
                return this.durationTypical;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RouteLeg)) {
                    return false;
                }
                RouteLeg routeLeg = (RouteLeg) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(routeLeg.unrecognized()) : routeLeg.unrecognized() == null) {
                    List<SilentWaypoint> list6 = this.viaWaypoints;
                    if (list6 != null ? list6.equals(routeLeg.viaWaypoints()) : routeLeg.viaWaypoints() == null) {
                        Double d10 = this.distance;
                        if (d10 != null ? d10.equals(routeLeg.distance()) : routeLeg.distance() == null) {
                            Double d11 = this.duration;
                            if (d11 != null ? d11.equals(routeLeg.duration()) : routeLeg.duration() == null) {
                                Double d12 = this.durationTypical;
                                if (d12 != null ? d12.equals(routeLeg.durationTypical()) : routeLeg.durationTypical() == null) {
                                    String str2 = this.summary;
                                    if (str2 != null ? str2.equals(routeLeg.summary()) : routeLeg.summary() == null) {
                                        List<Admin> list7 = this.admins;
                                        if (list7 != null ? list7.equals(routeLeg.admins()) : routeLeg.admins() == null) {
                                            List<LegStep> list8 = this.steps;
                                            if (list8 != null ? list8.equals(routeLeg.steps()) : routeLeg.steps() == null) {
                                                List<Incident> list9 = this.incidents;
                                                if (list9 != null ? list9.equals(routeLeg.incidents()) : routeLeg.incidents() == null) {
                                                    LegAnnotation legAnnotation2 = this.annotation;
                                                    if (legAnnotation2 != null ? legAnnotation2.equals(routeLeg.annotation()) : routeLeg.annotation() == null) {
                                                        List<Closure> list10 = this.closures;
                                                        if (list10 == null) {
                                                            if (routeLeg.closures() == null) {
                                                                return true;
                                                            }
                                                        } else if (list10.equals(routeLeg.closures())) {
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
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                List<SilentWaypoint> list6 = this.viaWaypoints;
                int iHashCode2 = (iHashCode ^ (list6 == null ? 0 : list6.hashCode())) * 1000003;
                Double d10 = this.distance;
                int iHashCode3 = (iHashCode2 ^ (d10 == null ? 0 : d10.hashCode())) * 1000003;
                Double d11 = this.duration;
                int iHashCode4 = (iHashCode3 ^ (d11 == null ? 0 : d11.hashCode())) * 1000003;
                Double d12 = this.durationTypical;
                int iHashCode5 = (iHashCode4 ^ (d12 == null ? 0 : d12.hashCode())) * 1000003;
                String str2 = this.summary;
                int iHashCode6 = (iHashCode5 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
                List<Admin> list7 = this.admins;
                int iHashCode7 = (iHashCode6 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
                List<LegStep> list8 = this.steps;
                int iHashCode8 = (iHashCode7 ^ (list8 == null ? 0 : list8.hashCode())) * 1000003;
                List<Incident> list9 = this.incidents;
                int iHashCode9 = (iHashCode8 ^ (list9 == null ? 0 : list9.hashCode())) * 1000003;
                LegAnnotation legAnnotation2 = this.annotation;
                int iHashCode10 = (iHashCode9 ^ (legAnnotation2 == null ? 0 : legAnnotation2.hashCode())) * 1000003;
                List<Closure> list10 = this.closures;
                return iHashCode10 ^ (list10 != null ? list10.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public List<Incident> incidents() {
                return this.incidents;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public List<LegStep> steps() {
                return this.steps;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            public String summary() {
                return this.summary;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            public RouteLeg.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RouteLeg{unrecognized=" + this.unrecognized + ", viaWaypoints=" + this.viaWaypoints + ", distance=" + this.distance + ", duration=" + this.duration + ", durationTypical=" + this.durationTypical + ", summary=" + this.summary + ", admins=" + this.admins + ", steps=" + this.steps + ", incidents=" + this.incidents + ", annotation=" + this.annotation + ", closures=" + this.closures + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteLeg
            @Nullable
            @SerializedName("via_waypoints")
            public List<SilentWaypoint> viaWaypoints() {
                return this.viaWaypoints;
            }
        };
    }
}
