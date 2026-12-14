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
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_StepIntersection extends C$AutoValue_StepIntersection {

    static final class GsonTypeAdapter extends TypeAdapter<StepIntersection> {
        private volatile TypeAdapter<double[]> array__double_adapter;
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<Interchange> interchange_adapter;
        private volatile TypeAdapter<Junction> junction_adapter;
        private volatile TypeAdapter<List<Boolean>> list__boolean_adapter;
        private volatile TypeAdapter<List<Integer>> list__integer_adapter;
        private volatile TypeAdapter<List<IntersectionLanes>> list__intersectionLanes_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<MapboxStreetsV8> mapboxStreetsV8_adapter;
        private volatile TypeAdapter<MergingArea> mergingArea_adapter;
        private volatile TypeAdapter<RestStop> restStop_adapter;
        private volatile TypeAdapter<String> string_adapter;
        private volatile TypeAdapter<TollCollection> tollCollection_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(StepIntersection)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public StepIntersection read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            StepIntersection.Builder builder = StepIntersection.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "merging_area":
                            TypeAdapter<MergingArea> adapter = this.mergingArea_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(MergingArea.class);
                                this.mergingArea_adapter = adapter;
                            }
                            builder.mergingArea(adapter.read2(jsonReader));
                            break;
                        case "traffic_signal":
                            TypeAdapter<Boolean> adapter2 = this.boolean__adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter2;
                            }
                            builder.trafficSignal(adapter2.read2(jsonReader));
                            break;
                        case "rest_stop":
                            TypeAdapter<RestStop> adapter3 = this.restStop_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(RestStop.class);
                                this.restStop_adapter = adapter3;
                            }
                            builder.restStop(adapter3.read2(jsonReader));
                            break;
                        case "mapbox_streets_v8":
                            TypeAdapter<MapboxStreetsV8> adapter4 = this.mapboxStreetsV8_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(MapboxStreetsV8.class);
                                this.mapboxStreetsV8_adapter = adapter4;
                            }
                            builder.mapboxStreetsV8(adapter4.read2(jsonReader));
                            break;
                        case "railway_crossing":
                            TypeAdapter<Boolean> adapter5 = this.boolean__adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter5;
                            }
                            builder.railwayCrossing(adapter5.read2(jsonReader));
                            break;
                        case "admin_index":
                            TypeAdapter<Integer> adapter6 = this.integer_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter6;
                            }
                            builder.adminIndex(adapter6.read2(jsonReader));
                            break;
                        case "ic":
                            TypeAdapter<Interchange> adapter7 = this.interchange_adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(Interchange.class);
                                this.interchange_adapter = adapter7;
                            }
                            builder.interchange(adapter7.read2(jsonReader));
                            break;
                        case "jct":
                            TypeAdapter<Junction> adapter8 = this.junction_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(Junction.class);
                                this.junction_adapter = adapter8;
                            }
                            builder.junction(adapter8.read2(jsonReader));
                            break;
                        case "is_urban":
                            TypeAdapter<Boolean> adapter9 = this.boolean__adapter;
                            if (adapter9 == null) {
                                adapter9 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter9;
                            }
                            builder.isUrban(adapter9.read2(jsonReader));
                            break;
                        case "tunnel_name":
                            TypeAdapter<String> adapter10 = this.string_adapter;
                            if (adapter10 == null) {
                                adapter10 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter10;
                            }
                            builder.tunnelName(adapter10.read2(jsonReader));
                            break;
                        case "geometry_index":
                            TypeAdapter<Integer> adapter11 = this.integer_adapter;
                            if (adapter11 == null) {
                                adapter11 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter11;
                            }
                            builder.geometryIndex(adapter11.read2(jsonReader));
                            break;
                        case "yield_sign":
                            TypeAdapter<Boolean> adapter12 = this.boolean__adapter;
                            if (adapter12 == null) {
                                adapter12 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter12;
                            }
                            builder.yieldSign(adapter12.read2(jsonReader));
                            break;
                        case "toll_collection":
                            TypeAdapter<TollCollection> adapter13 = this.tollCollection_adapter;
                            if (adapter13 == null) {
                                adapter13 = this.gson.getAdapter(TollCollection.class);
                                this.tollCollection_adapter = adapter13;
                            }
                            builder.tollCollection(adapter13.read2(jsonReader));
                            break;
                        case "stop_sign":
                            TypeAdapter<Boolean> adapter14 = this.boolean__adapter;
                            if (adapter14 == null) {
                                adapter14 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter14;
                            }
                            builder.stopSign(adapter14.read2(jsonReader));
                            break;
                        case "location":
                            TypeAdapter<double[]> adapter15 = this.array__double_adapter;
                            if (adapter15 == null) {
                                adapter15 = this.gson.getAdapter(double[].class);
                                this.array__double_adapter = adapter15;
                            }
                            builder.rawLocation(adapter15.read2(jsonReader));
                            break;
                        default:
                            if ("bearings".equals(strNextName)) {
                                TypeAdapter<List<Integer>> adapter16 = this.list__integer_adapter;
                                if (adapter16 == null) {
                                    adapter16 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                                    this.list__integer_adapter = adapter16;
                                }
                                builder.bearings(adapter16.read2(jsonReader));
                                break;
                            } else {
                                if ("classes".equals(strNextName)) {
                                    TypeAdapter<List<String>> adapter17 = this.list__string_adapter;
                                    if (adapter17 == null) {
                                        adapter17 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                        this.list__string_adapter = adapter17;
                                    }
                                    builder.classes(adapter17.read2(jsonReader));
                                } else if ("entry".equals(strNextName)) {
                                    TypeAdapter<List<Boolean>> adapter18 = this.list__boolean_adapter;
                                    if (adapter18 == null) {
                                        adapter18 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Boolean.class));
                                        this.list__boolean_adapter = adapter18;
                                    }
                                    builder.entry(adapter18.read2(jsonReader));
                                } else if (V6Worldview.INDIA.equals(strNextName)) {
                                    TypeAdapter<Integer> adapter19 = this.integer_adapter;
                                    if (adapter19 == null) {
                                        adapter19 = this.gson.getAdapter(Integer.class);
                                        this.integer_adapter = adapter19;
                                    }
                                    builder.in(adapter19.read2(jsonReader));
                                } else if ("out".equals(strNextName)) {
                                    TypeAdapter<Integer> adapter20 = this.integer_adapter;
                                    if (adapter20 == null) {
                                        adapter20 = this.gson.getAdapter(Integer.class);
                                        this.integer_adapter = adapter20;
                                    }
                                    builder.out(adapter20.read2(jsonReader));
                                } else if (!"lanes".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<List<IntersectionLanes>> adapter21 = this.list__intersectionLanes_adapter;
                                    if (adapter21 == null) {
                                        adapter21 = this.gson.getAdapter(TypeToken.getParameterized(List.class, IntersectionLanes.class));
                                        this.list__intersectionLanes_adapter = adapter21;
                                    }
                                    builder.lanes(adapter21.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, StepIntersection stepIntersection) throws IOException {
            if (stepIntersection == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (stepIntersection.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : stepIntersection.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name(EasyDriveProp.LOC);
            if (stepIntersection.rawLocation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<double[]> adapter = this.array__double_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(double[].class);
                    this.array__double_adapter = adapter;
                }
                adapter.write(jsonWriter, stepIntersection.rawLocation());
            }
            jsonWriter.name("bearings");
            if (stepIntersection.bearings() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Integer>> adapter2 = this.list__integer_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Integer.class));
                    this.list__integer_adapter = adapter2;
                }
                adapter2.write(jsonWriter, stepIntersection.bearings());
            }
            jsonWriter.name("classes");
            if (stepIntersection.classes() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter3 = this.list__string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, stepIntersection.classes());
            }
            jsonWriter.name("entry");
            if (stepIntersection.entry() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Boolean>> adapter4 = this.list__boolean_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Boolean.class));
                    this.list__boolean_adapter = adapter4;
                }
                adapter4.write(jsonWriter, stepIntersection.entry());
            }
            jsonWriter.name(V6Worldview.INDIA);
            if (stepIntersection.in() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter5 = this.integer_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter5;
                }
                adapter5.write(jsonWriter, stepIntersection.in());
            }
            jsonWriter.name("out");
            if (stepIntersection.out() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter6 = this.integer_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter6;
                }
                adapter6.write(jsonWriter, stepIntersection.out());
            }
            jsonWriter.name("lanes");
            if (stepIntersection.lanes() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<IntersectionLanes>> adapter7 = this.list__intersectionLanes_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(TypeToken.getParameterized(List.class, IntersectionLanes.class));
                    this.list__intersectionLanes_adapter = adapter7;
                }
                adapter7.write(jsonWriter, stepIntersection.lanes());
            }
            jsonWriter.name("geometry_index");
            if (stepIntersection.geometryIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter8 = this.integer_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter8;
                }
                adapter8.write(jsonWriter, stepIntersection.geometryIndex());
            }
            jsonWriter.name("is_urban");
            if (stepIntersection.isUrban() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter9 = this.boolean__adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter9;
                }
                adapter9.write(jsonWriter, stepIntersection.isUrban());
            }
            jsonWriter.name("admin_index");
            if (stepIntersection.adminIndex() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter10 = this.integer_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter10;
                }
                adapter10.write(jsonWriter, stepIntersection.adminIndex());
            }
            jsonWriter.name("rest_stop");
            if (stepIntersection.restStop() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<RestStop> adapter11 = this.restStop_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(RestStop.class);
                    this.restStop_adapter = adapter11;
                }
                adapter11.write(jsonWriter, stepIntersection.restStop());
            }
            jsonWriter.name("toll_collection");
            if (stepIntersection.tollCollection() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<TollCollection> adapter12 = this.tollCollection_adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(TollCollection.class);
                    this.tollCollection_adapter = adapter12;
                }
                adapter12.write(jsonWriter, stepIntersection.tollCollection());
            }
            jsonWriter.name("mapbox_streets_v8");
            if (stepIntersection.mapboxStreetsV8() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<MapboxStreetsV8> adapter13 = this.mapboxStreetsV8_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(MapboxStreetsV8.class);
                    this.mapboxStreetsV8_adapter = adapter13;
                }
                adapter13.write(jsonWriter, stepIntersection.mapboxStreetsV8());
            }
            jsonWriter.name("tunnel_name");
            if (stepIntersection.tunnelName() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter14 = this.string_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter14;
                }
                adapter14.write(jsonWriter, stepIntersection.tunnelName());
            }
            jsonWriter.name("railway_crossing");
            if (stepIntersection.railwayCrossing() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter15 = this.boolean__adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter15;
                }
                adapter15.write(jsonWriter, stepIntersection.railwayCrossing());
            }
            jsonWriter.name("traffic_signal");
            if (stepIntersection.trafficSignal() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter16 = this.boolean__adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter16;
                }
                adapter16.write(jsonWriter, stepIntersection.trafficSignal());
            }
            jsonWriter.name("stop_sign");
            if (stepIntersection.stopSign() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter17 = this.boolean__adapter;
                if (adapter17 == null) {
                    adapter17 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter17;
                }
                adapter17.write(jsonWriter, stepIntersection.stopSign());
            }
            jsonWriter.name("yield_sign");
            if (stepIntersection.yieldSign() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter18 = this.boolean__adapter;
                if (adapter18 == null) {
                    adapter18 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter18;
                }
                adapter18.write(jsonWriter, stepIntersection.yieldSign());
            }
            jsonWriter.name("ic");
            if (stepIntersection.interchange() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Interchange> adapter19 = this.interchange_adapter;
                if (adapter19 == null) {
                    adapter19 = this.gson.getAdapter(Interchange.class);
                    this.interchange_adapter = adapter19;
                }
                adapter19.write(jsonWriter, stepIntersection.interchange());
            }
            jsonWriter.name(BannerComponents.JCT);
            if (stepIntersection.junction() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Junction> adapter20 = this.junction_adapter;
                if (adapter20 == null) {
                    adapter20 = this.gson.getAdapter(Junction.class);
                    this.junction_adapter = adapter20;
                }
                adapter20.write(jsonWriter, stepIntersection.junction());
            }
            jsonWriter.name("merging_area");
            if (stepIntersection.mergingArea() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<MergingArea> adapter21 = this.mergingArea_adapter;
                if (adapter21 == null) {
                    adapter21 = this.gson.getAdapter(MergingArea.class);
                    this.mergingArea_adapter = adapter21;
                }
                adapter21.write(jsonWriter, stepIntersection.mergingArea());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_StepIntersection(@Nullable Map<String, SerializableJsonElement> map, double[] dArr, @Nullable List<Integer> list, @Nullable List<String> list2, @Nullable List<Boolean> list3, @Nullable Integer num, @Nullable Integer num2, @Nullable List<IntersectionLanes> list4, @Nullable Integer num3, @Nullable Boolean bool, @Nullable Integer num4, @Nullable RestStop restStop, @Nullable TollCollection tollCollection, @Nullable MapboxStreetsV8 mapboxStreetsV8, @Nullable String str, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Interchange interchange, @Nullable Junction junction, @Nullable MergingArea mergingArea) {
        new StepIntersection(map, dArr, list, list2, list3, num, num2, list4, num3, bool, num4, restStop, tollCollection, mapboxStreetsV8, str, bool2, bool3, bool4, bool5, interchange, junction, mergingArea) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_StepIntersection
            private final Integer adminIndex;
            private final List<Integer> bearings;
            private final List<String> classes;
            private final List<Boolean> entry;
            private final Integer geometryIndex;
            private final Integer in;
            private final Interchange interchange;
            private final Boolean isUrban;
            private final Junction junction;
            private final List<IntersectionLanes> lanes;
            private final MapboxStreetsV8 mapboxStreetsV8;
            private final MergingArea mergingArea;
            private final Integer out;
            private final Boolean railwayCrossing;
            private final double[] rawLocation;
            private final RestStop restStop;
            private final Boolean stopSign;
            private final TollCollection tollCollection;
            private final Boolean trafficSignal;
            private final String tunnelName;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final Boolean yieldSign;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_StepIntersection$Builder */
            static class Builder extends StepIntersection.Builder {
                private Integer adminIndex;
                private List<Integer> bearings;
                private List<String> classes;
                private List<Boolean> entry;
                private Integer geometryIndex;
                private Integer in;
                private Interchange interchange;
                private Boolean isUrban;
                private Junction junction;
                private List<IntersectionLanes> lanes;
                private MapboxStreetsV8 mapboxStreetsV8;
                private MergingArea mergingArea;
                private Integer out;
                private Boolean railwayCrossing;
                private double[] rawLocation;
                private RestStop restStop;
                private Boolean stopSign;
                private TollCollection tollCollection;
                private Boolean trafficSignal;
                private String tunnelName;
                private Map<String, SerializableJsonElement> unrecognized;
                private Boolean yieldSign;

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder adminIndex(@Nullable Integer num) {
                    this.adminIndex = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder bearings(@Nullable List<Integer> list) {
                    this.bearings = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection build() {
                    String str = "";
                    if (this.rawLocation == null) {
                        str = " rawLocation";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_StepIntersection(this.unrecognized, this.rawLocation, this.bearings, this.classes, this.entry, this.in, this.out, this.lanes, this.geometryIndex, this.isUrban, this.adminIndex, this.restStop, this.tollCollection, this.mapboxStreetsV8, this.tunnelName, this.railwayCrossing, this.trafficSignal, this.stopSign, this.yieldSign, this.interchange, this.junction, this.mergingArea);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder classes(@Nullable List<String> list) {
                    this.classes = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder entry(@Nullable List<Boolean> list) {
                    this.entry = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder geometryIndex(@Nullable Integer num) {
                    this.geometryIndex = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder in(@Nullable Integer num) {
                    this.in = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder interchange(@Nullable Interchange interchange) {
                    this.interchange = interchange;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder isUrban(@Nullable Boolean bool) {
                    this.isUrban = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder junction(@Nullable Junction junction) {
                    this.junction = junction;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder lanes(@Nullable List<IntersectionLanes> list) {
                    this.lanes = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder mapboxStreetsV8(@Nullable MapboxStreetsV8 mapboxStreetsV8) {
                    this.mapboxStreetsV8 = mapboxStreetsV8;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder mergingArea(@Nullable MergingArea mergingArea) {
                    this.mergingArea = mergingArea;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder out(@Nullable Integer num) {
                    this.out = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder railwayCrossing(@Nullable Boolean bool) {
                    this.railwayCrossing = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder rawLocation(double[] dArr) {
                    if (dArr == null) {
                        throw new NullPointerException("Null rawLocation");
                    }
                    this.rawLocation = dArr;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder restStop(@Nullable RestStop restStop) {
                    this.restStop = restStop;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder stopSign(@Nullable Boolean bool) {
                    this.stopSign = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder tollCollection(@Nullable TollCollection tollCollection) {
                    this.tollCollection = tollCollection;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder trafficSignal(@Nullable Boolean bool) {
                    this.trafficSignal = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder tunnelName(@Nullable String str) {
                    this.tunnelName = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.StepIntersection.Builder
                public StepIntersection.Builder yieldSign(@Nullable Boolean bool) {
                    this.yieldSign = bool;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                StepIntersection.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(StepIntersection stepIntersection) {
                    this.unrecognized = stepIntersection.unrecognized();
                    this.rawLocation = stepIntersection.rawLocation();
                    this.bearings = stepIntersection.bearings();
                    this.classes = stepIntersection.classes();
                    this.entry = stepIntersection.entry();
                    this.in = stepIntersection.in();
                    this.out = stepIntersection.out();
                    this.lanes = stepIntersection.lanes();
                    this.geometryIndex = stepIntersection.geometryIndex();
                    this.isUrban = stepIntersection.isUrban();
                    this.adminIndex = stepIntersection.adminIndex();
                    this.restStop = stepIntersection.restStop();
                    this.tollCollection = stepIntersection.tollCollection();
                    this.mapboxStreetsV8 = stepIntersection.mapboxStreetsV8();
                    this.tunnelName = stepIntersection.tunnelName();
                    this.railwayCrossing = stepIntersection.railwayCrossing();
                    this.trafficSignal = stepIntersection.trafficSignal();
                    this.stopSign = stepIntersection.stopSign();
                    this.yieldSign = stepIntersection.yieldSign();
                    this.interchange = stepIntersection.interchange();
                    this.junction = stepIntersection.junction();
                    this.mergingArea = stepIntersection.mergingArea();
                }
            }

            {
                this.unrecognized = map;
                if (dArr == null) {
                    throw new NullPointerException("Null rawLocation");
                }
                this.rawLocation = dArr;
                this.bearings = list;
                this.classes = list2;
                this.entry = list3;
                this.in = num;
                this.out = num2;
                this.lanes = list4;
                this.geometryIndex = num3;
                this.isUrban = bool;
                this.adminIndex = num4;
                this.restStop = restStop;
                this.tollCollection = tollCollection;
                this.mapboxStreetsV8 = mapboxStreetsV8;
                this.tunnelName = str;
                this.railwayCrossing = bool2;
                this.trafficSignal = bool3;
                this.stopSign = bool4;
                this.yieldSign = bool5;
                this.interchange = interchange;
                this.junction = junction;
                this.mergingArea = mergingArea;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("admin_index")
            public Integer adminIndex() {
                return this.adminIndex;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public List<Integer> bearings() {
                return this.bearings;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public List<String> classes() {
                return this.classes;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public List<Boolean> entry() {
                return this.entry;
            }

            public boolean equals(Object obj) {
                List<Integer> list5;
                List<String> list6;
                List<Boolean> list7;
                Integer num5;
                Integer num6;
                List<IntersectionLanes> list8;
                Integer num7;
                Boolean bool6;
                Integer num8;
                RestStop restStop2;
                TollCollection tollCollection2;
                MapboxStreetsV8 mapboxStreetsV9;
                String str2;
                Boolean bool7;
                Boolean bool8;
                Boolean bool9;
                Boolean bool10;
                Interchange interchange2;
                Junction junction2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof StepIntersection)) {
                    return false;
                }
                StepIntersection stepIntersection = (StepIntersection) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(stepIntersection.unrecognized()) : stepIntersection.unrecognized() == null) {
                    if (Arrays.equals(this.rawLocation, stepIntersection instanceof C$AutoValue_StepIntersection ? ((C$AutoValue_StepIntersection) stepIntersection).rawLocation : stepIntersection.rawLocation()) && ((list5 = this.bearings) != null ? list5.equals(stepIntersection.bearings()) : stepIntersection.bearings() == null) && ((list6 = this.classes) != null ? list6.equals(stepIntersection.classes()) : stepIntersection.classes() == null) && ((list7 = this.entry) != null ? list7.equals(stepIntersection.entry()) : stepIntersection.entry() == null) && ((num5 = this.in) != null ? num5.equals(stepIntersection.in()) : stepIntersection.in() == null) && ((num6 = this.out) != null ? num6.equals(stepIntersection.out()) : stepIntersection.out() == null) && ((list8 = this.lanes) != null ? list8.equals(stepIntersection.lanes()) : stepIntersection.lanes() == null) && ((num7 = this.geometryIndex) != null ? num7.equals(stepIntersection.geometryIndex()) : stepIntersection.geometryIndex() == null) && ((bool6 = this.isUrban) != null ? bool6.equals(stepIntersection.isUrban()) : stepIntersection.isUrban() == null) && ((num8 = this.adminIndex) != null ? num8.equals(stepIntersection.adminIndex()) : stepIntersection.adminIndex() == null) && ((restStop2 = this.restStop) != null ? restStop2.equals(stepIntersection.restStop()) : stepIntersection.restStop() == null) && ((tollCollection2 = this.tollCollection) != null ? tollCollection2.equals(stepIntersection.tollCollection()) : stepIntersection.tollCollection() == null) && ((mapboxStreetsV9 = this.mapboxStreetsV8) != null ? mapboxStreetsV9.equals(stepIntersection.mapboxStreetsV8()) : stepIntersection.mapboxStreetsV8() == null) && ((str2 = this.tunnelName) != null ? str2.equals(stepIntersection.tunnelName()) : stepIntersection.tunnelName() == null) && ((bool7 = this.railwayCrossing) != null ? bool7.equals(stepIntersection.railwayCrossing()) : stepIntersection.railwayCrossing() == null) && ((bool8 = this.trafficSignal) != null ? bool8.equals(stepIntersection.trafficSignal()) : stepIntersection.trafficSignal() == null) && ((bool9 = this.stopSign) != null ? bool9.equals(stepIntersection.stopSign()) : stepIntersection.stopSign() == null) && ((bool10 = this.yieldSign) != null ? bool10.equals(stepIntersection.yieldSign()) : stepIntersection.yieldSign() == null) && ((interchange2 = this.interchange) != null ? interchange2.equals(stepIntersection.interchange()) : stepIntersection.interchange() == null) && ((junction2 = this.junction) != null ? junction2.equals(stepIntersection.junction()) : stepIntersection.junction() == null)) {
                        MergingArea mergingArea2 = this.mergingArea;
                        if (mergingArea2 == null) {
                            if (stepIntersection.mergingArea() == null) {
                                return true;
                            }
                        } else if (mergingArea2.equals(stepIntersection.mergingArea())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("geometry_index")
            public Integer geometryIndex() {
                return this.geometryIndex;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.rawLocation)) * 1000003;
                List<Integer> list5 = this.bearings;
                int iHashCode2 = (iHashCode ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
                List<String> list6 = this.classes;
                int iHashCode3 = (iHashCode2 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003;
                List<Boolean> list7 = this.entry;
                int iHashCode4 = (iHashCode3 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
                Integer num5 = this.in;
                int iHashCode5 = (iHashCode4 ^ (num5 == null ? 0 : num5.hashCode())) * 1000003;
                Integer num6 = this.out;
                int iHashCode6 = (iHashCode5 ^ (num6 == null ? 0 : num6.hashCode())) * 1000003;
                List<IntersectionLanes> list8 = this.lanes;
                int iHashCode7 = (iHashCode6 ^ (list8 == null ? 0 : list8.hashCode())) * 1000003;
                Integer num7 = this.geometryIndex;
                int iHashCode8 = (iHashCode7 ^ (num7 == null ? 0 : num7.hashCode())) * 1000003;
                Boolean bool6 = this.isUrban;
                int iHashCode9 = (iHashCode8 ^ (bool6 == null ? 0 : bool6.hashCode())) * 1000003;
                Integer num8 = this.adminIndex;
                int iHashCode10 = (iHashCode9 ^ (num8 == null ? 0 : num8.hashCode())) * 1000003;
                RestStop restStop2 = this.restStop;
                int iHashCode11 = (iHashCode10 ^ (restStop2 == null ? 0 : restStop2.hashCode())) * 1000003;
                TollCollection tollCollection2 = this.tollCollection;
                int iHashCode12 = (iHashCode11 ^ (tollCollection2 == null ? 0 : tollCollection2.hashCode())) * 1000003;
                MapboxStreetsV8 mapboxStreetsV9 = this.mapboxStreetsV8;
                int iHashCode13 = (iHashCode12 ^ (mapboxStreetsV9 == null ? 0 : mapboxStreetsV9.hashCode())) * 1000003;
                String str2 = this.tunnelName;
                int iHashCode14 = (iHashCode13 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
                Boolean bool7 = this.railwayCrossing;
                int iHashCode15 = (iHashCode14 ^ (bool7 == null ? 0 : bool7.hashCode())) * 1000003;
                Boolean bool8 = this.trafficSignal;
                int iHashCode16 = (iHashCode15 ^ (bool8 == null ? 0 : bool8.hashCode())) * 1000003;
                Boolean bool9 = this.stopSign;
                int iHashCode17 = (iHashCode16 ^ (bool9 == null ? 0 : bool9.hashCode())) * 1000003;
                Boolean bool10 = this.yieldSign;
                int iHashCode18 = (iHashCode17 ^ (bool10 == null ? 0 : bool10.hashCode())) * 1000003;
                Interchange interchange2 = this.interchange;
                int iHashCode19 = (iHashCode18 ^ (interchange2 == null ? 0 : interchange2.hashCode())) * 1000003;
                Junction junction2 = this.junction;
                int iHashCode20 = (iHashCode19 ^ (junction2 == null ? 0 : junction2.hashCode())) * 1000003;
                MergingArea mergingArea2 = this.mergingArea;
                return iHashCode20 ^ (mergingArea2 != null ? mergingArea2.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public Integer in() {
                return this.in;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("ic")
            public Interchange interchange() {
                return this.interchange;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("is_urban")
            public Boolean isUrban() {
                return this.isUrban;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName(BannerComponents.JCT)
            public Junction junction() {
                return this.junction;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public List<IntersectionLanes> lanes() {
                return this.lanes;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("mapbox_streets_v8")
            public MapboxStreetsV8 mapboxStreetsV8() {
                return this.mapboxStreetsV8;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("merging_area")
            public MergingArea mergingArea() {
                return this.mergingArea;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            public Integer out() {
                return this.out;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("railway_crossing")
            public Boolean railwayCrossing() {
                return this.railwayCrossing;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @NonNull
            @SerializedName(EasyDriveProp.LOC)
            protected double[] rawLocation() {
                return this.rawLocation;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("rest_stop")
            public RestStop restStop() {
                return this.restStop;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("stop_sign")
            public Boolean stopSign() {
                return this.stopSign;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            public StepIntersection.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "StepIntersection{unrecognized=" + this.unrecognized + ", rawLocation=" + Arrays.toString(this.rawLocation) + ", bearings=" + this.bearings + ", classes=" + this.classes + ", entry=" + this.entry + ", in=" + this.in + ", out=" + this.out + ", lanes=" + this.lanes + ", geometryIndex=" + this.geometryIndex + ", isUrban=" + this.isUrban + ", adminIndex=" + this.adminIndex + ", restStop=" + this.restStop + ", tollCollection=" + this.tollCollection + ", mapboxStreetsV8=" + this.mapboxStreetsV8 + ", tunnelName=" + this.tunnelName + ", railwayCrossing=" + this.railwayCrossing + ", trafficSignal=" + this.trafficSignal + ", stopSign=" + this.stopSign + ", yieldSign=" + this.yieldSign + ", interchange=" + this.interchange + ", junction=" + this.junction + ", mergingArea=" + this.mergingArea + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("toll_collection")
            public TollCollection tollCollection() {
                return this.tollCollection;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("traffic_signal")
            public Boolean trafficSignal() {
                return this.trafficSignal;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("tunnel_name")
            public String tunnelName() {
                return this.tunnelName;
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.StepIntersection
            @Nullable
            @SerializedName("yield_sign")
            public Boolean yieldSign() {
                return this.yieldSign;
            }
        };
    }
}
