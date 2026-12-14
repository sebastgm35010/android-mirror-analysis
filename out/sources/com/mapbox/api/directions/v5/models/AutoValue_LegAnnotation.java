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
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_LegAnnotation extends C$AutoValue_LegAnnotation {

    static final class GsonTypeAdapter extends TypeAdapter<LegAnnotation> {
        private final Gson gson;
        private volatile TypeAdapter<List<Double>> list__double_adapter;
        private volatile TypeAdapter<List<Integer>> list__integer_adapter;
        private volatile TypeAdapter<List<MaxSpeed>> list__maxSpeed_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(LegAnnotation)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public LegAnnotation read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            LegAnnotation.Builder builder = LegAnnotation.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "congestion_numeric":
                            TypeAdapter<List<Integer>> adapter = this.list__integer_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                this.list__integer_adapter = adapter;
                            }
                            builder.congestionNumeric(adapter.read2(jsonReader));
                            break;
                        case "current_speed":
                            TypeAdapter<List<Integer>> adapter2 = this.list__integer_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                this.list__integer_adapter = adapter2;
                            }
                            builder.currentSpeed(adapter2.read2(jsonReader));
                            break;
                        case "freeflow_speed":
                            TypeAdapter<List<Integer>> adapter3 = this.list__integer_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                this.list__integer_adapter = adapter3;
                            }
                            builder.freeflowSpeed(adapter3.read2(jsonReader));
                            break;
                        case "traffic_tendency":
                            TypeAdapter<List<Integer>> adapter4 = this.list__integer_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                this.list__integer_adapter = adapter4;
                            }
                            builder.trafficTendency(adapter4.read2(jsonReader));
                            break;
                        default:
                            if ("distance".equals(strNextName)) {
                                TypeAdapter<List<Double>> adapter5 = this.list__double_adapter;
                                if (adapter5 == null) {
                                    adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                                    this.list__double_adapter = adapter5;
                                }
                                builder.distance(adapter5.read2(jsonReader));
                                break;
                            } else {
                                if ("duration".equals(strNextName)) {
                                    TypeAdapter<List<Double>> adapter6 = this.list__double_adapter;
                                    if (adapter6 == null) {
                                        adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                                        this.list__double_adapter = adapter6;
                                    }
                                    builder.duration(adapter6.read2(jsonReader));
                                } else if (DirectionsCriteria.ANNOTATION_SPEED.equals(strNextName)) {
                                    TypeAdapter<List<Double>> adapter7 = this.list__double_adapter;
                                    if (adapter7 == null) {
                                        adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                                        this.list__double_adapter = adapter7;
                                    }
                                    builder.speed(adapter7.read2(jsonReader));
                                } else if (DirectionsCriteria.ANNOTATION_MAXSPEED.equals(strNextName)) {
                                    TypeAdapter<List<MaxSpeed>> adapter8 = this.list__maxSpeed_adapter;
                                    if (adapter8 == null) {
                                        adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MaxSpeed.class));
                                        this.list__maxSpeed_adapter = adapter8;
                                    }
                                    builder.maxspeed(adapter8.read2(jsonReader));
                                } else if (!"congestion".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<List<String>> adapter9 = this.list__string_adapter;
                                    if (adapter9 == null) {
                                        adapter9 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                        this.list__string_adapter = adapter9;
                                    }
                                    builder.congestion(adapter9.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, LegAnnotation legAnnotation) throws IOException {
            if (legAnnotation == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (legAnnotation.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : legAnnotation.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("distance");
            if (legAnnotation.distance() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter = this.list__double_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter;
                }
                adapter.write(jsonWriter, legAnnotation.distance());
            }
            jsonWriter.name("duration");
            if (legAnnotation.duration() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter2 = this.list__double_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter2;
                }
                adapter2.write(jsonWriter, legAnnotation.duration());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_SPEED);
            if (legAnnotation.speed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter3 = this.list__double_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter3;
                }
                adapter3.write(jsonWriter, legAnnotation.speed());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_MAXSPEED);
            if (legAnnotation.maxspeed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<MaxSpeed>> adapter4 = this.list__maxSpeed_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, MaxSpeed.class));
                    this.list__maxSpeed_adapter = adapter4;
                }
                adapter4.write(jsonWriter, legAnnotation.maxspeed());
            }
            jsonWriter.name("congestion");
            if (legAnnotation.congestion() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter5 = this.list__string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, legAnnotation.congestion());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_CONGESTION_NUMERIC);
            if (legAnnotation.congestionNumeric() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter6 = this.list__integer_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter6;
                }
                adapter6.write(jsonWriter, legAnnotation.congestionNumeric());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_TRAFFIC_TENDENCY);
            if (legAnnotation.trafficTendency() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter7 = this.list__integer_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter7;
                }
                adapter7.write(jsonWriter, legAnnotation.trafficTendency());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_FREEFLOW_SPEED);
            if (legAnnotation.freeflowSpeed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter8 = this.list__integer_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter8;
                }
                adapter8.write(jsonWriter, legAnnotation.freeflowSpeed());
            }
            jsonWriter.name(DirectionsCriteria.ANNOTATION_CURRENT_SPEED);
            if (legAnnotation.currentSpeed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter9 = this.list__integer_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter9;
                }
                adapter9.write(jsonWriter, legAnnotation.currentSpeed());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_LegAnnotation(@Nullable Map<String, SerializableJsonElement> map, @Nullable List<Double> list, @Nullable List<Double> list2, @Nullable List<Double> list3, @Nullable List<MaxSpeed> list4, @Nullable List<String> list5, @Nullable List<Integer> list6, @Nullable List<Integer> list7, @Nullable List<Integer> list8, @Nullable List<Integer> list9) {
        new LegAnnotation(map, list, list2, list3, list4, list5, list6, list7, list8, list9) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_LegAnnotation
            private final List<String> congestion;
            private final List<Integer> congestionNumeric;
            private final List<Integer> currentSpeed;
            private final List<Double> distance;
            private final List<Double> duration;
            private final List<Integer> freeflowSpeed;
            private final List<MaxSpeed> maxspeed;
            private final List<Double> speed;
            private final List<Integer> trafficTendency;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_LegAnnotation$Builder */
            static class Builder extends LegAnnotation.Builder {
                private List<String> congestion;
                private List<Integer> congestionNumeric;
                private List<Integer> currentSpeed;
                private List<Double> distance;
                private List<Double> duration;
                private List<Integer> freeflowSpeed;
                private List<MaxSpeed> maxspeed;
                private List<Double> speed;
                private List<Integer> trafficTendency;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation build() {
                    return new AutoValue_LegAnnotation(this.unrecognized, this.distance, this.duration, this.speed, this.maxspeed, this.congestion, this.congestionNumeric, this.trafficTendency, this.freeflowSpeed, this.currentSpeed);
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder congestion(@Nullable List<String> list) {
                    this.congestion = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder congestionNumeric(@Nullable List<Integer> list) {
                    this.congestionNumeric = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder currentSpeed(@Nullable List<Integer> list) {
                    this.currentSpeed = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder distance(@Nullable List<Double> list) {
                    this.distance = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder duration(@Nullable List<Double> list) {
                    this.duration = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder freeflowSpeed(@Nullable List<Integer> list) {
                    this.freeflowSpeed = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder maxspeed(@Nullable List<MaxSpeed> list) {
                    this.maxspeed = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder speed(@Nullable List<Double> list) {
                    this.speed = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegAnnotation.Builder
                public LegAnnotation.Builder trafficTendency(@Nullable List<Integer> list) {
                    this.trafficTendency = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                LegAnnotation.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(LegAnnotation legAnnotation) {
                    this.unrecognized = legAnnotation.unrecognized();
                    this.distance = legAnnotation.distance();
                    this.duration = legAnnotation.duration();
                    this.speed = legAnnotation.speed();
                    this.maxspeed = legAnnotation.maxspeed();
                    this.congestion = legAnnotation.congestion();
                    this.congestionNumeric = legAnnotation.congestionNumeric();
                    this.trafficTendency = legAnnotation.trafficTendency();
                    this.freeflowSpeed = legAnnotation.freeflowSpeed();
                    this.currentSpeed = legAnnotation.currentSpeed();
                }
            }

            {
                this.unrecognized = map;
                this.distance = list;
                this.duration = list2;
                this.speed = list3;
                this.maxspeed = list4;
                this.congestion = list5;
                this.congestionNumeric = list6;
                this.trafficTendency = list7;
                this.freeflowSpeed = list8;
                this.currentSpeed = list9;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            public List<String> congestion() {
                return this.congestion;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            @SerializedName(DirectionsCriteria.ANNOTATION_CONGESTION_NUMERIC)
            public List<Integer> congestionNumeric() {
                return this.congestionNumeric;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            @SerializedName(DirectionsCriteria.ANNOTATION_CURRENT_SPEED)
            public List<Integer> currentSpeed() {
                return this.currentSpeed;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            public List<Double> distance() {
                return this.distance;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            public List<Double> duration() {
                return this.duration;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof LegAnnotation)) {
                    return false;
                }
                LegAnnotation legAnnotation = (LegAnnotation) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(legAnnotation.unrecognized()) : legAnnotation.unrecognized() == null) {
                    List<Double> list10 = this.distance;
                    if (list10 != null ? list10.equals(legAnnotation.distance()) : legAnnotation.distance() == null) {
                        List<Double> list11 = this.duration;
                        if (list11 != null ? list11.equals(legAnnotation.duration()) : legAnnotation.duration() == null) {
                            List<Double> list12 = this.speed;
                            if (list12 != null ? list12.equals(legAnnotation.speed()) : legAnnotation.speed() == null) {
                                List<MaxSpeed> list13 = this.maxspeed;
                                if (list13 != null ? list13.equals(legAnnotation.maxspeed()) : legAnnotation.maxspeed() == null) {
                                    List<String> list14 = this.congestion;
                                    if (list14 != null ? list14.equals(legAnnotation.congestion()) : legAnnotation.congestion() == null) {
                                        List<Integer> list15 = this.congestionNumeric;
                                        if (list15 != null ? list15.equals(legAnnotation.congestionNumeric()) : legAnnotation.congestionNumeric() == null) {
                                            List<Integer> list16 = this.trafficTendency;
                                            if (list16 != null ? list16.equals(legAnnotation.trafficTendency()) : legAnnotation.trafficTendency() == null) {
                                                List<Integer> list17 = this.freeflowSpeed;
                                                if (list17 != null ? list17.equals(legAnnotation.freeflowSpeed()) : legAnnotation.freeflowSpeed() == null) {
                                                    List<Integer> list18 = this.currentSpeed;
                                                    if (list18 == null) {
                                                        if (legAnnotation.currentSpeed() == null) {
                                                            return true;
                                                        }
                                                    } else if (list18.equals(legAnnotation.currentSpeed())) {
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
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            @SerializedName(DirectionsCriteria.ANNOTATION_FREEFLOW_SPEED)
            public List<Integer> freeflowSpeed() {
                return this.freeflowSpeed;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                List<Double> list10 = this.distance;
                int iHashCode2 = (iHashCode ^ (list10 == null ? 0 : list10.hashCode())) * 1000003;
                List<Double> list11 = this.duration;
                int iHashCode3 = (iHashCode2 ^ (list11 == null ? 0 : list11.hashCode())) * 1000003;
                List<Double> list12 = this.speed;
                int iHashCode4 = (iHashCode3 ^ (list12 == null ? 0 : list12.hashCode())) * 1000003;
                List<MaxSpeed> list13 = this.maxspeed;
                int iHashCode5 = (iHashCode4 ^ (list13 == null ? 0 : list13.hashCode())) * 1000003;
                List<String> list14 = this.congestion;
                int iHashCode6 = (iHashCode5 ^ (list14 == null ? 0 : list14.hashCode())) * 1000003;
                List<Integer> list15 = this.congestionNumeric;
                int iHashCode7 = (iHashCode6 ^ (list15 == null ? 0 : list15.hashCode())) * 1000003;
                List<Integer> list16 = this.trafficTendency;
                int iHashCode8 = (iHashCode7 ^ (list16 == null ? 0 : list16.hashCode())) * 1000003;
                List<Integer> list17 = this.freeflowSpeed;
                int iHashCode9 = (iHashCode8 ^ (list17 == null ? 0 : list17.hashCode())) * 1000003;
                List<Integer> list18 = this.currentSpeed;
                return iHashCode9 ^ (list18 != null ? list18.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            public List<MaxSpeed> maxspeed() {
                return this.maxspeed;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            public List<Double> speed() {
                return this.speed;
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            public LegAnnotation.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "LegAnnotation{unrecognized=" + this.unrecognized + ", distance=" + this.distance + ", duration=" + this.duration + ", speed=" + this.speed + ", maxspeed=" + this.maxspeed + ", congestion=" + this.congestion + ", congestionNumeric=" + this.congestionNumeric + ", trafficTendency=" + this.trafficTendency + ", freeflowSpeed=" + this.freeflowSpeed + ", currentSpeed=" + this.currentSpeed + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.LegAnnotation
            @Nullable
            @SerializedName(DirectionsCriteria.ANNOTATION_TRAFFIC_TENDENCY)
            public List<Integer> trafficTendency() {
                return this.trafficTendency;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
