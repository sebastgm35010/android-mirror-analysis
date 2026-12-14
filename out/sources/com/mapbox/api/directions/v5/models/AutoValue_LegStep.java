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
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_LegStep extends C$AutoValue_LegStep {

    static final class GsonTypeAdapter extends TypeAdapter<LegStep> {
        private volatile TypeAdapter<Double> double___adapter;
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<List<BannerInstructions>> list__bannerInstructions_adapter;
        private volatile TypeAdapter<List<StepIntersection>> list__stepIntersection_adapter;
        private volatile TypeAdapter<List<VoiceInstructions>> list__voiceInstructions_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<StepManeuver> stepManeuver_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(LegStep)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public LegStep read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            LegStep.Builder builder = LegStep.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "rotary_pronunciation":
                            TypeAdapter<String> adapter = this.string_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter;
                            }
                            builder.rotaryPronunciation(adapter.read2(jsonReader));
                            break;
                        case "duration_typical":
                            TypeAdapter<Double> adapter2 = this.double___adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Double.class);
                                this.double___adapter = adapter2;
                            }
                            builder.durationTypical(adapter2.read2(jsonReader));
                            break;
                        case "driving_side":
                            TypeAdapter<String> adapter3 = this.string_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter3;
                            }
                            builder.drivingSide(adapter3.read2(jsonReader));
                            break;
                        case "rotary_name":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.rotaryName(adapter4.read2(jsonReader));
                            break;
                        default:
                            if ("distance".equals(strNextName)) {
                                TypeAdapter<Double> adapter5 = this.double__adapter;
                                if (adapter5 == null) {
                                    adapter5 = this.gson.getAdapter(Double.class);
                                    this.double__adapter = adapter5;
                                }
                                builder.distance(adapter5.read2(jsonReader).doubleValue());
                                break;
                            } else {
                                if ("duration".equals(strNextName)) {
                                    TypeAdapter<Double> adapter6 = this.double__adapter;
                                    if (adapter6 == null) {
                                        adapter6 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter6;
                                    }
                                    builder.duration(adapter6.read2(jsonReader).doubleValue());
                                } else if ("speedLimitUnit".equals(strNextName)) {
                                    TypeAdapter<String> adapter7 = this.string_adapter;
                                    if (adapter7 == null) {
                                        adapter7 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter7;
                                    }
                                    builder.speedLimitUnit(adapter7.read2(jsonReader));
                                } else if ("speedLimitSign".equals(strNextName)) {
                                    TypeAdapter<String> adapter8 = this.string_adapter;
                                    if (adapter8 == null) {
                                        adapter8 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter8;
                                    }
                                    builder.speedLimitSign(adapter8.read2(jsonReader));
                                } else if ("geometry".equals(strNextName)) {
                                    TypeAdapter<String> adapter9 = this.string_adapter;
                                    if (adapter9 == null) {
                                        adapter9 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter9;
                                    }
                                    builder.geometry(adapter9.read2(jsonReader));
                                } else if ("name".equals(strNextName)) {
                                    TypeAdapter<String> adapter10 = this.string_adapter;
                                    if (adapter10 == null) {
                                        adapter10 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter10;
                                    }
                                    builder.name(adapter10.read2(jsonReader));
                                } else if ("ref".equals(strNextName)) {
                                    TypeAdapter<String> adapter11 = this.string_adapter;
                                    if (adapter11 == null) {
                                        adapter11 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter11;
                                    }
                                    builder.ref(adapter11.read2(jsonReader));
                                } else if ("destinations".equals(strNextName)) {
                                    TypeAdapter<String> adapter12 = this.string_adapter;
                                    if (adapter12 == null) {
                                        adapter12 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter12;
                                    }
                                    builder.destinations(adapter12.read2(jsonReader));
                                } else if ("mode".equals(strNextName)) {
                                    TypeAdapter<String> adapter13 = this.string_adapter;
                                    if (adapter13 == null) {
                                        adapter13 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter13;
                                    }
                                    builder.mode(adapter13.read2(jsonReader));
                                } else if ("pronunciation".equals(strNextName)) {
                                    TypeAdapter<String> adapter14 = this.string_adapter;
                                    if (adapter14 == null) {
                                        adapter14 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter14;
                                    }
                                    builder.pronunciation(adapter14.read2(jsonReader));
                                } else if ("maneuver".equals(strNextName)) {
                                    TypeAdapter<StepManeuver> adapter15 = this.stepManeuver_adapter;
                                    if (adapter15 == null) {
                                        adapter15 = this.gson.getAdapter(StepManeuver.class);
                                        this.stepManeuver_adapter = adapter15;
                                    }
                                    builder.maneuver(adapter15.read2(jsonReader));
                                } else if ("voiceInstructions".equals(strNextName)) {
                                    TypeAdapter<List<VoiceInstructions>> adapter16 = this.list__voiceInstructions_adapter;
                                    if (adapter16 == null) {
                                        adapter16 = this.gson.getAdapter(TypeToken.getParameterized(List.class, VoiceInstructions.class));
                                        this.list__voiceInstructions_adapter = adapter16;
                                    }
                                    builder.voiceInstructions(adapter16.read2(jsonReader));
                                } else if ("bannerInstructions".equals(strNextName)) {
                                    TypeAdapter<List<BannerInstructions>> adapter17 = this.list__bannerInstructions_adapter;
                                    if (adapter17 == null) {
                                        adapter17 = this.gson.getAdapter(TypeToken.getParameterized(List.class, BannerInstructions.class));
                                        this.list__bannerInstructions_adapter = adapter17;
                                    }
                                    builder.bannerInstructions(adapter17.read2(jsonReader));
                                } else if ("weight".equals(strNextName)) {
                                    TypeAdapter<Double> adapter18 = this.double__adapter;
                                    if (adapter18 == null) {
                                        adapter18 = this.gson.getAdapter(Double.class);
                                        this.double__adapter = adapter18;
                                    }
                                    builder.weight(adapter18.read2(jsonReader).doubleValue());
                                } else if ("intersections".equals(strNextName)) {
                                    TypeAdapter<List<StepIntersection>> adapter19 = this.list__stepIntersection_adapter;
                                    if (adapter19 == null) {
                                        adapter19 = this.gson.getAdapter(TypeToken.getParameterized(List.class, StepIntersection.class));
                                        this.list__stepIntersection_adapter = adapter19;
                                    }
                                    builder.intersections(adapter19.read2(jsonReader));
                                } else if (!"exits".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<String> adapter20 = this.string_adapter;
                                    if (adapter20 == null) {
                                        adapter20 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter20;
                                    }
                                    builder.exits(adapter20.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, LegStep legStep) throws IOException {
            if (legStep == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (legStep.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : legStep.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("distance");
            TypeAdapter<Double> adapter = this.double__adapter;
            if (adapter == null) {
                adapter = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter;
            }
            adapter.write(jsonWriter, Double.valueOf(legStep.distance()));
            jsonWriter.name("duration");
            TypeAdapter<Double> adapter2 = this.double__adapter;
            if (adapter2 == null) {
                adapter2 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter2;
            }
            adapter2.write(jsonWriter, Double.valueOf(legStep.duration()));
            jsonWriter.name("duration_typical");
            if (legStep.durationTypical() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter3 = this.double___adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Double.class);
                    this.double___adapter = adapter3;
                }
                adapter3.write(jsonWriter, legStep.durationTypical());
            }
            jsonWriter.name("speedLimitUnit");
            if (legStep.speedLimitUnit() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, legStep.speedLimitUnit());
            }
            jsonWriter.name("speedLimitSign");
            if (legStep.speedLimitSign() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, legStep.speedLimitSign());
            }
            jsonWriter.name("geometry");
            if (legStep.geometry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, legStep.geometry());
            }
            jsonWriter.name("name");
            if (legStep.name() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, legStep.name());
            }
            jsonWriter.name("ref");
            if (legStep.ref() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, legStep.ref());
            }
            jsonWriter.name("destinations");
            if (legStep.destinations() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter9 = this.string_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter9;
                }
                adapter9.write(jsonWriter, legStep.destinations());
            }
            jsonWriter.name("mode");
            if (legStep.mode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter10 = this.string_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter10;
                }
                adapter10.write(jsonWriter, legStep.mode());
            }
            jsonWriter.name("pronunciation");
            if (legStep.pronunciation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter11 = this.string_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter11;
                }
                adapter11.write(jsonWriter, legStep.pronunciation());
            }
            jsonWriter.name("rotary_name");
            if (legStep.rotaryName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter12 = this.string_adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter12;
                }
                adapter12.write(jsonWriter, legStep.rotaryName());
            }
            jsonWriter.name("rotary_pronunciation");
            if (legStep.rotaryPronunciation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter13 = this.string_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter13;
                }
                adapter13.write(jsonWriter, legStep.rotaryPronunciation());
            }
            jsonWriter.name("maneuver");
            if (legStep.maneuver() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<StepManeuver> adapter14 = this.stepManeuver_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(StepManeuver.class);
                    this.stepManeuver_adapter = adapter14;
                }
                adapter14.write(jsonWriter, legStep.maneuver());
            }
            jsonWriter.name("voiceInstructions");
            if (legStep.voiceInstructions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<VoiceInstructions>> adapter15 = this.list__voiceInstructions_adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(TypeToken.getParameterized(List.class, VoiceInstructions.class));
                    this.list__voiceInstructions_adapter = adapter15;
                }
                adapter15.write(jsonWriter, legStep.voiceInstructions());
            }
            jsonWriter.name("bannerInstructions");
            if (legStep.bannerInstructions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<BannerInstructions>> adapter16 = this.list__bannerInstructions_adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(TypeToken.getParameterized(List.class, BannerInstructions.class));
                    this.list__bannerInstructions_adapter = adapter16;
                }
                adapter16.write(jsonWriter, legStep.bannerInstructions());
            }
            jsonWriter.name("driving_side");
            if (legStep.drivingSide() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter17 = this.string_adapter;
                if (adapter17 == null) {
                    adapter17 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter17;
                }
                adapter17.write(jsonWriter, legStep.drivingSide());
            }
            jsonWriter.name("weight");
            TypeAdapter<Double> adapter18 = this.double__adapter;
            if (adapter18 == null) {
                adapter18 = this.gson.getAdapter(Double.class);
                this.double__adapter = adapter18;
            }
            adapter18.write(jsonWriter, Double.valueOf(legStep.weight()));
            jsonWriter.name("intersections");
            if (legStep.intersections() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<StepIntersection>> adapter19 = this.list__stepIntersection_adapter;
                if (adapter19 == null) {
                    adapter19 = this.gson.getAdapter(TypeToken.getParameterized(List.class, StepIntersection.class));
                    this.list__stepIntersection_adapter = adapter19;
                }
                adapter19.write(jsonWriter, legStep.intersections());
            }
            jsonWriter.name("exits");
            if (legStep.exits() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter20 = this.string_adapter;
                if (adapter20 == null) {
                    adapter20 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter20;
                }
                adapter20.write(jsonWriter, legStep.exits());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_LegStep(@Nullable Map<String, SerializableJsonElement> map, double d7, double d8, @Nullable Double d9, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, StepManeuver stepManeuver, @Nullable List<VoiceInstructions> list, @Nullable List<BannerInstructions> list2, @Nullable String str11, double d10, @Nullable List<StepIntersection> list3, @Nullable String str12) {
        new LegStep(map, d7, d8, d9, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, stepManeuver, list, list2, str11, d10, list3, str12) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_LegStep
            private final List<BannerInstructions> bannerInstructions;
            private final String destinations;
            private final double distance;
            private final String drivingSide;
            private final double duration;
            private final Double durationTypical;
            private final String exits;
            private final String geometry;
            private final List<StepIntersection> intersections;
            private final StepManeuver maneuver;
            private final String mode;
            private final String name;
            private final String pronunciation;
            private final String ref;
            private final String rotaryName;
            private final String rotaryPronunciation;
            private final String speedLimitSign;
            private final String speedLimitUnit;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final List<VoiceInstructions> voiceInstructions;
            private final double weight;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_LegStep$Builder */
            static class Builder extends LegStep.Builder {
                private List<BannerInstructions> bannerInstructions;
                private String destinations;
                private Double distance;
                private String drivingSide;
                private Double duration;
                private Double durationTypical;
                private String exits;
                private String geometry;
                private List<StepIntersection> intersections;
                private StepManeuver maneuver;
                private String mode;
                private String name;
                private String pronunciation;
                private String ref;
                private String rotaryName;
                private String rotaryPronunciation;
                private String speedLimitSign;
                private String speedLimitUnit;
                private Map<String, SerializableJsonElement> unrecognized;
                private List<VoiceInstructions> voiceInstructions;
                private Double weight;

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder bannerInstructions(List<BannerInstructions> list) {
                    this.bannerInstructions = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep build() {
                    String str = "";
                    if (this.distance == null) {
                        str = " distance";
                    }
                    if (this.duration == null) {
                        str = str + " duration";
                    }
                    if (this.mode == null) {
                        str = str + " mode";
                    }
                    if (this.maneuver == null) {
                        str = str + " maneuver";
                    }
                    if (this.weight == null) {
                        str = str + " weight";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_LegStep(this.unrecognized, this.distance.doubleValue(), this.duration.doubleValue(), this.durationTypical, this.speedLimitUnit, this.speedLimitSign, this.geometry, this.name, this.ref, this.destinations, this.mode, this.pronunciation, this.rotaryName, this.rotaryPronunciation, this.maneuver, this.voiceInstructions, this.bannerInstructions, this.drivingSide, this.weight.doubleValue(), this.intersections, this.exits);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder destinations(@Nullable String str) {
                    this.destinations = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder distance(double d7) {
                    this.distance = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder drivingSide(@Nullable String str) {
                    this.drivingSide = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder duration(double d7) {
                    this.duration = Double.valueOf(d7);
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder durationTypical(@Nullable Double d7) {
                    this.durationTypical = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder exits(@Nullable String str) {
                    this.exits = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder geometry(@Nullable String str) {
                    this.geometry = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder intersections(List<StepIntersection> list) {
                    this.intersections = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder maneuver(StepManeuver stepManeuver) {
                    if (stepManeuver == null) {
                        throw new NullPointerException("Null maneuver");
                    }
                    this.maneuver = stepManeuver;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder mode(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null mode");
                    }
                    this.mode = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder name(@Nullable String str) {
                    this.name = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder pronunciation(@Nullable String str) {
                    this.pronunciation = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder ref(@Nullable String str) {
                    this.ref = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder rotaryName(@Nullable String str) {
                    this.rotaryName = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder rotaryPronunciation(@Nullable String str) {
                    this.rotaryPronunciation = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder speedLimitSign(@Nullable String str) {
                    this.speedLimitSign = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder speedLimitUnit(@Nullable String str) {
                    this.speedLimitUnit = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder voiceInstructions(List<VoiceInstructions> list) {
                    this.voiceInstructions = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.LegStep.Builder
                public LegStep.Builder weight(double d7) {
                    this.weight = Double.valueOf(d7);
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                LegStep.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(LegStep legStep) {
                    this.unrecognized = legStep.unrecognized();
                    this.distance = Double.valueOf(legStep.distance());
                    this.duration = Double.valueOf(legStep.duration());
                    this.durationTypical = legStep.durationTypical();
                    this.speedLimitUnit = legStep.speedLimitUnit();
                    this.speedLimitSign = legStep.speedLimitSign();
                    this.geometry = legStep.geometry();
                    this.name = legStep.name();
                    this.ref = legStep.ref();
                    this.destinations = legStep.destinations();
                    this.mode = legStep.mode();
                    this.pronunciation = legStep.pronunciation();
                    this.rotaryName = legStep.rotaryName();
                    this.rotaryPronunciation = legStep.rotaryPronunciation();
                    this.maneuver = legStep.maneuver();
                    this.voiceInstructions = legStep.voiceInstructions();
                    this.bannerInstructions = legStep.bannerInstructions();
                    this.drivingSide = legStep.drivingSide();
                    this.weight = Double.valueOf(legStep.weight());
                    this.intersections = legStep.intersections();
                    this.exits = legStep.exits();
                }
            }

            {
                this.unrecognized = map;
                this.distance = d7;
                this.duration = d8;
                this.durationTypical = d9;
                this.speedLimitUnit = str;
                this.speedLimitSign = str2;
                this.geometry = str3;
                this.name = str4;
                this.ref = str5;
                this.destinations = str6;
                if (str7 == null) {
                    throw new NullPointerException("Null mode");
                }
                this.mode = str7;
                this.pronunciation = str8;
                this.rotaryName = str9;
                this.rotaryPronunciation = str10;
                if (stepManeuver == null) {
                    throw new NullPointerException("Null maneuver");
                }
                this.maneuver = stepManeuver;
                this.voiceInstructions = list;
                this.bannerInstructions = list2;
                this.drivingSide = str11;
                this.weight = d10;
                this.intersections = list3;
                this.exits = str12;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public List<BannerInstructions> bannerInstructions() {
                return this.bannerInstructions;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String destinations() {
                return this.destinations;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            public double distance() {
                return this.distance;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @SerializedName("driving_side")
            public String drivingSide() {
                return this.drivingSide;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            public double duration() {
                return this.duration;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @SerializedName("duration_typical")
            public Double durationTypical() {
                return this.durationTypical;
            }

            public boolean equals(Object obj) {
                Double d11;
                String str13;
                String str14;
                String str15;
                String str16;
                String str17;
                String str18;
                String str19;
                String str20;
                String str21;
                List<VoiceInstructions> list4;
                List<BannerInstructions> list5;
                String str22;
                List<StepIntersection> list6;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof LegStep)) {
                    return false;
                }
                LegStep legStep = (LegStep) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(legStep.unrecognized()) : legStep.unrecognized() == null) {
                    if (Double.doubleToLongBits(this.distance) == Double.doubleToLongBits(legStep.distance()) && Double.doubleToLongBits(this.duration) == Double.doubleToLongBits(legStep.duration()) && ((d11 = this.durationTypical) != null ? d11.equals(legStep.durationTypical()) : legStep.durationTypical() == null) && ((str13 = this.speedLimitUnit) != null ? str13.equals(legStep.speedLimitUnit()) : legStep.speedLimitUnit() == null) && ((str14 = this.speedLimitSign) != null ? str14.equals(legStep.speedLimitSign()) : legStep.speedLimitSign() == null) && ((str15 = this.geometry) != null ? str15.equals(legStep.geometry()) : legStep.geometry() == null) && ((str16 = this.name) != null ? str16.equals(legStep.name()) : legStep.name() == null) && ((str17 = this.ref) != null ? str17.equals(legStep.ref()) : legStep.ref() == null) && ((str18 = this.destinations) != null ? str18.equals(legStep.destinations()) : legStep.destinations() == null) && this.mode.equals(legStep.mode()) && ((str19 = this.pronunciation) != null ? str19.equals(legStep.pronunciation()) : legStep.pronunciation() == null) && ((str20 = this.rotaryName) != null ? str20.equals(legStep.rotaryName()) : legStep.rotaryName() == null) && ((str21 = this.rotaryPronunciation) != null ? str21.equals(legStep.rotaryPronunciation()) : legStep.rotaryPronunciation() == null) && this.maneuver.equals(legStep.maneuver()) && ((list4 = this.voiceInstructions) != null ? list4.equals(legStep.voiceInstructions()) : legStep.voiceInstructions() == null) && ((list5 = this.bannerInstructions) != null ? list5.equals(legStep.bannerInstructions()) : legStep.bannerInstructions() == null) && ((str22 = this.drivingSide) != null ? str22.equals(legStep.drivingSide()) : legStep.drivingSide() == null) && Double.doubleToLongBits(this.weight) == Double.doubleToLongBits(legStep.weight()) && ((list6 = this.intersections) != null ? list6.equals(legStep.intersections()) : legStep.intersections() == null)) {
                        String str23 = this.exits;
                        if (str23 == null) {
                            if (legStep.exits() == null) {
                                return true;
                            }
                        } else if (str23.equals(legStep.exits())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String exits() {
                return this.exits;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String geometry() {
                return this.geometry;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.distance) >>> 32) ^ Double.doubleToLongBits(this.distance)))) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.duration) >>> 32) ^ Double.doubleToLongBits(this.duration)))) * 1000003;
                Double d11 = this.durationTypical;
                int iHashCode2 = (iHashCode ^ (d11 == null ? 0 : d11.hashCode())) * 1000003;
                String str13 = this.speedLimitUnit;
                int iHashCode3 = (iHashCode2 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
                String str14 = this.speedLimitSign;
                int iHashCode4 = (iHashCode3 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
                String str15 = this.geometry;
                int iHashCode5 = (iHashCode4 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
                String str16 = this.name;
                int iHashCode6 = (iHashCode5 ^ (str16 == null ? 0 : str16.hashCode())) * 1000003;
                String str17 = this.ref;
                int iHashCode7 = (iHashCode6 ^ (str17 == null ? 0 : str17.hashCode())) * 1000003;
                String str18 = this.destinations;
                int iHashCode8 = (((iHashCode7 ^ (str18 == null ? 0 : str18.hashCode())) * 1000003) ^ this.mode.hashCode()) * 1000003;
                String str19 = this.pronunciation;
                int iHashCode9 = (iHashCode8 ^ (str19 == null ? 0 : str19.hashCode())) * 1000003;
                String str20 = this.rotaryName;
                int iHashCode10 = (iHashCode9 ^ (str20 == null ? 0 : str20.hashCode())) * 1000003;
                String str21 = this.rotaryPronunciation;
                int iHashCode11 = (((iHashCode10 ^ (str21 == null ? 0 : str21.hashCode())) * 1000003) ^ this.maneuver.hashCode()) * 1000003;
                List<VoiceInstructions> list4 = this.voiceInstructions;
                int iHashCode12 = (iHashCode11 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
                List<BannerInstructions> list5 = this.bannerInstructions;
                int iHashCode13 = (iHashCode12 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
                String str22 = this.drivingSide;
                int iHashCode14 = (((iHashCode13 ^ (str22 == null ? 0 : str22.hashCode())) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.weight) >>> 32) ^ Double.doubleToLongBits(this.weight)))) * 1000003;
                List<StepIntersection> list6 = this.intersections;
                int iHashCode15 = (iHashCode14 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003;
                String str23 = this.exits;
                return iHashCode15 ^ (str23 != null ? str23.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public List<StepIntersection> intersections() {
                return this.intersections;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @NonNull
            public StepManeuver maneuver() {
                return this.maneuver;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @NonNull
            public String mode() {
                return this.mode;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String name() {
                return this.name;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String pronunciation() {
                return this.pronunciation;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public String ref() {
                return this.ref;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @SerializedName("rotary_name")
            public String rotaryName() {
                return this.rotaryName;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @SerializedName("rotary_pronunciation")
            public String rotaryPronunciation() {
                return this.rotaryPronunciation;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @LegStep.SpeedLimitSign
            public String speedLimitSign() {
                return this.speedLimitSign;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            @SpeedLimit.Unit
            public String speedLimitUnit() {
                return this.speedLimitUnit;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            public LegStep.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "LegStep{unrecognized=" + this.unrecognized + ", distance=" + this.distance + ", duration=" + this.duration + ", durationTypical=" + this.durationTypical + ", speedLimitUnit=" + this.speedLimitUnit + ", speedLimitSign=" + this.speedLimitSign + ", geometry=" + this.geometry + ", name=" + this.name + ", ref=" + this.ref + ", destinations=" + this.destinations + ", mode=" + this.mode + ", pronunciation=" + this.pronunciation + ", rotaryName=" + this.rotaryName + ", rotaryPronunciation=" + this.rotaryPronunciation + ", maneuver=" + this.maneuver + ", voiceInstructions=" + this.voiceInstructions + ", bannerInstructions=" + this.bannerInstructions + ", drivingSide=" + this.drivingSide + ", weight=" + this.weight + ", intersections=" + this.intersections + ", exits=" + this.exits + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            @Nullable
            public List<VoiceInstructions> voiceInstructions() {
                return this.voiceInstructions;
            }

            @Override // com.mapbox.api.directions.v5.models.LegStep
            public double weight() {
                return this.weight;
            }
        };
    }
}
