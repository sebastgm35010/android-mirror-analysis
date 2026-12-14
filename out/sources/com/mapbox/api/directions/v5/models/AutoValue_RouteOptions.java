package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.umeng.analytics.pro.bc;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RouteOptions extends C$AutoValue_RouteOptions {

    static final class GsonTypeAdapter extends TypeAdapter<RouteOptions> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private volatile TypeAdapter<Double> double__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RouteOptions)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RouteOptions read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            RouteOptions.Builder builder = RouteOptions.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "banner_instructions":
                            TypeAdapter<Boolean> adapter = this.boolean__adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter;
                            }
                            builder.bannerInstructions(adapter.read2(jsonReader));
                            break;
                        case "payment_methods":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.paymentMethods(adapter2.read2(jsonReader));
                            break;
                        case "alley_bias":
                            TypeAdapter<Double> adapter3 = this.double__adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter3;
                            }
                            builder.alleyBias(adapter3.read2(jsonReader));
                            break;
                        case "voice_instructions":
                            TypeAdapter<Boolean> adapter4 = this.boolean__adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter4;
                            }
                            builder.voiceInstructions(adapter4.read2(jsonReader));
                            break;
                        case "depart_at":
                            TypeAdapter<String> adapter5 = this.string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter5;
                            }
                            builder.departAt(adapter5.read2(jsonReader));
                            break;
                        case "arrive_by":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.arriveBy(adapter6.read2(jsonReader));
                            break;
                        case "avoid_maneuver_radius":
                            TypeAdapter<Double> adapter7 = this.double__adapter;
                            if (adapter7 == null) {
                                adapter7 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter7;
                            }
                            builder.avoidManeuverRadius(adapter7.read2(jsonReader));
                            break;
                        case "waypoint_targets":
                            TypeAdapter<String> adapter8 = this.string_adapter;
                            if (adapter8 == null) {
                                adapter8 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter8;
                            }
                            builder.waypointTargets(adapter8.read2(jsonReader));
                            break;
                        case "suppress_voice_instruction_local_names":
                            TypeAdapter<Boolean> adapter9 = this.boolean__adapter;
                            if (adapter9 == null) {
                                adapter9 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter9;
                            }
                            builder.suppressVoiceInstructionLocalNames(adapter9.read2(jsonReader));
                            break;
                        case "enable_refresh":
                            TypeAdapter<Boolean> adapter10 = this.boolean__adapter;
                            if (adapter10 == null) {
                                adapter10 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter10;
                            }
                            builder.enableRefresh(adapter10.read2(jsonReader));
                            break;
                        case "metadata":
                            TypeAdapter<Boolean> adapter11 = this.boolean__adapter;
                            if (adapter11 == null) {
                                adapter11 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter11;
                            }
                            builder.metadata(adapter11.read2(jsonReader));
                            break;
                        case "max_width":
                            TypeAdapter<Double> adapter12 = this.double__adapter;
                            if (adapter12 == null) {
                                adapter12 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter12;
                            }
                            builder.maxWidth(adapter12.read2(jsonReader));
                            break;
                        case "continue_straight":
                            TypeAdapter<Boolean> adapter13 = this.boolean__adapter;
                            if (adapter13 == null) {
                                adapter13 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter13;
                            }
                            builder.continueStraight(adapter13.read2(jsonReader));
                            break;
                        case "snapping_include_closures":
                            TypeAdapter<String> adapter14 = this.string_adapter;
                            if (adapter14 == null) {
                                adapter14 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter14;
                            }
                            builder.snappingIncludeClosures(adapter14.read2(jsonReader));
                            break;
                        case "waypoints":
                            TypeAdapter<String> adapter15 = this.string_adapter;
                            if (adapter15 == null) {
                                adapter15 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter15;
                            }
                            builder.waypointIndices(adapter15.read2(jsonReader));
                            break;
                        case "voice_units":
                            TypeAdapter<String> adapter16 = this.string_adapter;
                            if (adapter16 == null) {
                                adapter16 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter16;
                            }
                            builder.voiceUnits(adapter16.read2(jsonReader));
                            break;
                        case "waypoints_per_route":
                            TypeAdapter<Boolean> adapter17 = this.boolean__adapter;
                            if (adapter17 == null) {
                                adapter17 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter17;
                            }
                            builder.waypointsPerRoute(adapter17.read2(jsonReader));
                            break;
                        case "walking_speed":
                            TypeAdapter<Double> adapter18 = this.double__adapter;
                            if (adapter18 == null) {
                                adapter18 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter18;
                            }
                            builder.walkingSpeed(adapter18.read2(jsonReader));
                            break;
                        case "waypoint_names":
                            TypeAdapter<String> adapter19 = this.string_adapter;
                            if (adapter19 == null) {
                                adapter19 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter19;
                            }
                            builder.waypointNames(adapter19.read2(jsonReader));
                            break;
                        case "walkway_bias":
                            TypeAdapter<Double> adapter20 = this.double__adapter;
                            if (adapter20 == null) {
                                adapter20 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter20;
                            }
                            builder.walkwayBias(adapter20.read2(jsonReader));
                            break;
                        case "max_height":
                            TypeAdapter<Double> adapter21 = this.double__adapter;
                            if (adapter21 == null) {
                                adapter21 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter21;
                            }
                            builder.maxHeight(adapter21.read2(jsonReader));
                            break;
                        case "compute_toll_cost":
                            TypeAdapter<Boolean> adapter22 = this.boolean__adapter;
                            if (adapter22 == null) {
                                adapter22 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter22;
                            }
                            builder.computeTollCost(adapter22.read2(jsonReader));
                            break;
                        case "max_weight":
                            TypeAdapter<Double> adapter23 = this.double__adapter;
                            if (adapter23 == null) {
                                adapter23 = this.gson.getAdapter(Double.class);
                                this.double__adapter = adapter23;
                            }
                            builder.maxWeight(adapter23.read2(jsonReader));
                            break;
                        case "snapping_include_static_closures":
                            TypeAdapter<String> adapter24 = this.string_adapter;
                            if (adapter24 == null) {
                                adapter24 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter24;
                            }
                            builder.snappingIncludeStaticClosures(adapter24.read2(jsonReader));
                            break;
                        case "roundabout_exits":
                            TypeAdapter<Boolean> adapter25 = this.boolean__adapter;
                            if (adapter25 == null) {
                                adapter25 = this.gson.getAdapter(Boolean.class);
                                this.boolean__adapter = adapter25;
                            }
                            builder.roundaboutExits(adapter25.read2(jsonReader));
                            break;
                        default:
                            if ("baseUrl".equals(strNextName)) {
                                TypeAdapter<String> adapter26 = this.string_adapter;
                                if (adapter26 == null) {
                                    adapter26 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter26;
                                }
                                builder.baseUrl(adapter26.read2(jsonReader));
                                break;
                            } else {
                                if ("user".equals(strNextName)) {
                                    TypeAdapter<String> adapter27 = this.string_adapter;
                                    if (adapter27 == null) {
                                        adapter27 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter27;
                                    }
                                    builder.user(adapter27.read2(jsonReader));
                                } else if (Scopes.PROFILE.equals(strNextName)) {
                                    TypeAdapter<String> adapter28 = this.string_adapter;
                                    if (adapter28 == null) {
                                        adapter28 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter28;
                                    }
                                    builder.profile(adapter28.read2(jsonReader));
                                } else if ("coordinates".equals(strNextName)) {
                                    TypeAdapter<String> adapter29 = this.string_adapter;
                                    if (adapter29 == null) {
                                        adapter29 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter29;
                                    }
                                    builder.coordinates(adapter29.read2(jsonReader));
                                } else if ("alternatives".equals(strNextName)) {
                                    TypeAdapter<Boolean> adapter30 = this.boolean__adapter;
                                    if (adapter30 == null) {
                                        adapter30 = this.gson.getAdapter(Boolean.class);
                                        this.boolean__adapter = adapter30;
                                    }
                                    builder.alternatives(adapter30.read2(jsonReader));
                                } else if (bc.N.equals(strNextName)) {
                                    TypeAdapter<String> adapter31 = this.string_adapter;
                                    if (adapter31 == null) {
                                        adapter31 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter31;
                                    }
                                    builder.language(adapter31.read2(jsonReader));
                                } else if ("radiuses".equals(strNextName)) {
                                    TypeAdapter<String> adapter32 = this.string_adapter;
                                    if (adapter32 == null) {
                                        adapter32 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter32;
                                    }
                                    builder.radiuses(adapter32.read2(jsonReader));
                                } else if ("bearings".equals(strNextName)) {
                                    TypeAdapter<String> adapter33 = this.string_adapter;
                                    if (adapter33 == null) {
                                        adapter33 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter33;
                                    }
                                    builder.bearings(adapter33.read2(jsonReader));
                                } else if ("layers".equals(strNextName)) {
                                    TypeAdapter<String> adapter34 = this.string_adapter;
                                    if (adapter34 == null) {
                                        adapter34 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter34;
                                    }
                                    builder.layers(adapter34.read2(jsonReader));
                                } else if ("geometries".equals(strNextName)) {
                                    TypeAdapter<String> adapter35 = this.string_adapter;
                                    if (adapter35 == null) {
                                        adapter35 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter35;
                                    }
                                    builder.geometries(adapter35.read2(jsonReader));
                                } else if ("overview".equals(strNextName)) {
                                    TypeAdapter<String> adapter36 = this.string_adapter;
                                    if (adapter36 == null) {
                                        adapter36 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter36;
                                    }
                                    builder.overview(adapter36.read2(jsonReader));
                                } else if ("steps".equals(strNextName)) {
                                    TypeAdapter<Boolean> adapter37 = this.boolean__adapter;
                                    if (adapter37 == null) {
                                        adapter37 = this.gson.getAdapter(Boolean.class);
                                        this.boolean__adapter = adapter37;
                                    }
                                    builder.steps(adapter37.read2(jsonReader));
                                } else if ("annotations".equals(strNextName)) {
                                    TypeAdapter<String> adapter38 = this.string_adapter;
                                    if (adapter38 == null) {
                                        adapter38 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter38;
                                    }
                                    builder.annotations(adapter38.read2(jsonReader));
                                } else if ("exclude".equals(strNextName)) {
                                    TypeAdapter<String> adapter39 = this.string_adapter;
                                    if (adapter39 == null) {
                                        adapter39 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter39;
                                    }
                                    builder.exclude(adapter39.read2(jsonReader));
                                } else if ("include".equals(strNextName)) {
                                    TypeAdapter<String> adapter40 = this.string_adapter;
                                    if (adapter40 == null) {
                                        adapter40 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter40;
                                    }
                                    builder.include(adapter40.read2(jsonReader));
                                } else if (!"approaches".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<String> adapter41 = this.string_adapter;
                                    if (adapter41 == null) {
                                        adapter41 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter41;
                                    }
                                    builder.approaches(adapter41.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, RouteOptions routeOptions) throws IOException {
            if (routeOptions == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (routeOptions.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : routeOptions.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("baseUrl");
            if (routeOptions.baseUrl() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, routeOptions.baseUrl());
            }
            jsonWriter.name("user");
            if (routeOptions.user() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, routeOptions.user());
            }
            jsonWriter.name(Scopes.PROFILE);
            if (routeOptions.profile() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, routeOptions.profile());
            }
            jsonWriter.name("coordinates");
            if (routeOptions.coordinates() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, routeOptions.coordinates());
            }
            jsonWriter.name("alternatives");
            if (routeOptions.alternatives() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter5 = this.boolean__adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter5;
                }
                adapter5.write(jsonWriter, routeOptions.alternatives());
            }
            jsonWriter.name(bc.N);
            if (routeOptions.language() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, routeOptions.language());
            }
            jsonWriter.name("radiuses");
            if (routeOptions.radiuses() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter7 = this.string_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter7;
                }
                adapter7.write(jsonWriter, routeOptions.radiuses());
            }
            jsonWriter.name("bearings");
            if (routeOptions.bearings() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, routeOptions.bearings());
            }
            jsonWriter.name("avoid_maneuver_radius");
            if (routeOptions.avoidManeuverRadius() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter9 = this.double__adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter9;
                }
                adapter9.write(jsonWriter, routeOptions.avoidManeuverRadius());
            }
            jsonWriter.name("layers");
            if (routeOptions.layers() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter10 = this.string_adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter10;
                }
                adapter10.write(jsonWriter, routeOptions.layers());
            }
            jsonWriter.name("continue_straight");
            if (routeOptions.continueStraight() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter11 = this.boolean__adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter11;
                }
                adapter11.write(jsonWriter, routeOptions.continueStraight());
            }
            jsonWriter.name("roundabout_exits");
            if (routeOptions.roundaboutExits() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter12 = this.boolean__adapter;
                if (adapter12 == null) {
                    adapter12 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter12;
                }
                adapter12.write(jsonWriter, routeOptions.roundaboutExits());
            }
            jsonWriter.name("geometries");
            if (routeOptions.geometries() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter13 = this.string_adapter;
                if (adapter13 == null) {
                    adapter13 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter13;
                }
                adapter13.write(jsonWriter, routeOptions.geometries());
            }
            jsonWriter.name("overview");
            if (routeOptions.overview() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter14 = this.string_adapter;
                if (adapter14 == null) {
                    adapter14 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter14;
                }
                adapter14.write(jsonWriter, routeOptions.overview());
            }
            jsonWriter.name("steps");
            if (routeOptions.steps() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter15 = this.boolean__adapter;
                if (adapter15 == null) {
                    adapter15 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter15;
                }
                adapter15.write(jsonWriter, routeOptions.steps());
            }
            jsonWriter.name("annotations");
            if (routeOptions.annotations() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter16 = this.string_adapter;
                if (adapter16 == null) {
                    adapter16 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter16;
                }
                adapter16.write(jsonWriter, routeOptions.annotations());
            }
            jsonWriter.name("exclude");
            if (routeOptions.exclude() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter17 = this.string_adapter;
                if (adapter17 == null) {
                    adapter17 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter17;
                }
                adapter17.write(jsonWriter, routeOptions.exclude());
            }
            jsonWriter.name("include");
            if (routeOptions.include() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter18 = this.string_adapter;
                if (adapter18 == null) {
                    adapter18 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter18;
                }
                adapter18.write(jsonWriter, routeOptions.include());
            }
            jsonWriter.name("voice_instructions");
            if (routeOptions.voiceInstructions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter19 = this.boolean__adapter;
                if (adapter19 == null) {
                    adapter19 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter19;
                }
                adapter19.write(jsonWriter, routeOptions.voiceInstructions());
            }
            jsonWriter.name("banner_instructions");
            if (routeOptions.bannerInstructions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter20 = this.boolean__adapter;
                if (adapter20 == null) {
                    adapter20 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter20;
                }
                adapter20.write(jsonWriter, routeOptions.bannerInstructions());
            }
            jsonWriter.name("voice_units");
            if (routeOptions.voiceUnits() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter21 = this.string_adapter;
                if (adapter21 == null) {
                    adapter21 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter21;
                }
                adapter21.write(jsonWriter, routeOptions.voiceUnits());
            }
            jsonWriter.name("approaches");
            if (routeOptions.approaches() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter22 = this.string_adapter;
                if (adapter22 == null) {
                    adapter22 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter22;
                }
                adapter22.write(jsonWriter, routeOptions.approaches());
            }
            jsonWriter.name(Constants.RouteResponse.KEY_WAYPOINTS);
            if (routeOptions.waypointIndices() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter23 = this.string_adapter;
                if (adapter23 == null) {
                    adapter23 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter23;
                }
                adapter23.write(jsonWriter, routeOptions.waypointIndices());
            }
            jsonWriter.name("waypoint_names");
            if (routeOptions.waypointNames() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter24 = this.string_adapter;
                if (adapter24 == null) {
                    adapter24 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter24;
                }
                adapter24.write(jsonWriter, routeOptions.waypointNames());
            }
            jsonWriter.name("waypoint_targets");
            if (routeOptions.waypointTargets() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter25 = this.string_adapter;
                if (adapter25 == null) {
                    adapter25 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter25;
                }
                adapter25.write(jsonWriter, routeOptions.waypointTargets());
            }
            jsonWriter.name("waypoints_per_route");
            if (routeOptions.waypointsPerRoute() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter26 = this.boolean__adapter;
                if (adapter26 == null) {
                    adapter26 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter26;
                }
                adapter26.write(jsonWriter, routeOptions.waypointsPerRoute());
            }
            jsonWriter.name("alley_bias");
            if (routeOptions.alleyBias() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter27 = this.double__adapter;
                if (adapter27 == null) {
                    adapter27 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter27;
                }
                adapter27.write(jsonWriter, routeOptions.alleyBias());
            }
            jsonWriter.name("walking_speed");
            if (routeOptions.walkingSpeed() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter28 = this.double__adapter;
                if (adapter28 == null) {
                    adapter28 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter28;
                }
                adapter28.write(jsonWriter, routeOptions.walkingSpeed());
            }
            jsonWriter.name("walkway_bias");
            if (routeOptions.walkwayBias() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter29 = this.double__adapter;
                if (adapter29 == null) {
                    adapter29 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter29;
                }
                adapter29.write(jsonWriter, routeOptions.walkwayBias());
            }
            jsonWriter.name("snapping_include_closures");
            if (routeOptions.snappingIncludeClosures() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter30 = this.string_adapter;
                if (adapter30 == null) {
                    adapter30 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter30;
                }
                adapter30.write(jsonWriter, routeOptions.snappingIncludeClosures());
            }
            jsonWriter.name("snapping_include_static_closures");
            if (routeOptions.snappingIncludeStaticClosures() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter31 = this.string_adapter;
                if (adapter31 == null) {
                    adapter31 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter31;
                }
                adapter31.write(jsonWriter, routeOptions.snappingIncludeStaticClosures());
            }
            jsonWriter.name("arrive_by");
            if (routeOptions.arriveBy() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter32 = this.string_adapter;
                if (adapter32 == null) {
                    adapter32 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter32;
                }
                adapter32.write(jsonWriter, routeOptions.arriveBy());
            }
            jsonWriter.name("depart_at");
            if (routeOptions.departAt() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter33 = this.string_adapter;
                if (adapter33 == null) {
                    adapter33 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter33;
                }
                adapter33.write(jsonWriter, routeOptions.departAt());
            }
            jsonWriter.name("max_height");
            if (routeOptions.maxHeight() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter34 = this.double__adapter;
                if (adapter34 == null) {
                    adapter34 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter34;
                }
                adapter34.write(jsonWriter, routeOptions.maxHeight());
            }
            jsonWriter.name("max_width");
            if (routeOptions.maxWidth() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter35 = this.double__adapter;
                if (adapter35 == null) {
                    adapter35 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter35;
                }
                adapter35.write(jsonWriter, routeOptions.maxWidth());
            }
            jsonWriter.name("max_weight");
            if (routeOptions.maxWeight() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Double> adapter36 = this.double__adapter;
                if (adapter36 == null) {
                    adapter36 = this.gson.getAdapter(Double.class);
                    this.double__adapter = adapter36;
                }
                adapter36.write(jsonWriter, routeOptions.maxWeight());
            }
            jsonWriter.name("enable_refresh");
            if (routeOptions.enableRefresh() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter37 = this.boolean__adapter;
                if (adapter37 == null) {
                    adapter37 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter37;
                }
                adapter37.write(jsonWriter, routeOptions.enableRefresh());
            }
            jsonWriter.name("compute_toll_cost");
            if (routeOptions.computeTollCost() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter38 = this.boolean__adapter;
                if (adapter38 == null) {
                    adapter38 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter38;
                }
                adapter38.write(jsonWriter, routeOptions.computeTollCost());
            }
            jsonWriter.name(TtmlNode.TAG_METADATA);
            if (routeOptions.metadata() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter39 = this.boolean__adapter;
                if (adapter39 == null) {
                    adapter39 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter39;
                }
                adapter39.write(jsonWriter, routeOptions.metadata());
            }
            jsonWriter.name("payment_methods");
            if (routeOptions.paymentMethods() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter40 = this.string_adapter;
                if (adapter40 == null) {
                    adapter40 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter40;
                }
                adapter40.write(jsonWriter, routeOptions.paymentMethods());
            }
            jsonWriter.name("suppress_voice_instruction_local_names");
            if (routeOptions.suppressVoiceInstructionLocalNames() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter41 = this.boolean__adapter;
                if (adapter41 == null) {
                    adapter41 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter41;
                }
                adapter41.write(jsonWriter, routeOptions.suppressVoiceInstructionLocalNames());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RouteOptions(@Nullable Map<String, SerializableJsonElement> map, String str, String str2, String str3, String str4, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Double d7, @Nullable String str8, @Nullable Boolean bool2, @Nullable Boolean bool3, String str9, @Nullable String str10, @Nullable Boolean bool4, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable Boolean bool7, @Nullable Double d8, @Nullable Double d9, @Nullable Double d10, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable Double d11, @Nullable Double d12, @Nullable Double d13, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10, @Nullable String str23, @Nullable Boolean bool11) {
        new RouteOptions(map, str, str2, str3, str4, bool, str5, str6, str7, d7, str8, bool2, bool3, str9, str10, bool4, str11, str12, str13, bool5, bool6, str14, str15, str16, str17, str18, bool7, d8, d9, d10, str19, str20, str21, str22, d11, d12, d13, bool8, bool9, bool10, str23, bool11) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_RouteOptions
            private final Double alleyBias;
            private final Boolean alternatives;
            private final String annotations;
            private final String approaches;
            private final String arriveBy;
            private final Double avoidManeuverRadius;
            private final Boolean bannerInstructions;
            private final String baseUrl;
            private final String bearings;
            private final Boolean computeTollCost;
            private final Boolean continueStraight;
            private final String coordinates;
            private final String departAt;
            private final Boolean enableRefresh;
            private final String exclude;
            private final String geometries;
            private final String include;
            private final String language;
            private final String layers;
            private final Double maxHeight;
            private final Double maxWeight;
            private final Double maxWidth;
            private final Boolean metadata;
            private final String overview;
            private final String paymentMethods;
            private final String profile;
            private final String radiuses;
            private final Boolean roundaboutExits;
            private final String snappingIncludeClosures;
            private final String snappingIncludeStaticClosures;
            private final Boolean steps;
            private final Boolean suppressVoiceInstructionLocalNames;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final String user;
            private final Boolean voiceInstructions;
            private final String voiceUnits;
            private final Double walkingSpeed;
            private final Double walkwayBias;
            private final String waypointIndices;
            private final String waypointNames;
            private final String waypointTargets;
            private final Boolean waypointsPerRoute;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_RouteOptions$Builder */
            static class Builder extends RouteOptions.Builder {
                private Double alleyBias;
                private Boolean alternatives;
                private String annotations;
                private String approaches;
                private String arriveBy;
                private Double avoidManeuverRadius;
                private Boolean bannerInstructions;
                private String baseUrl;
                private String bearings;
                private Boolean computeTollCost;
                private Boolean continueStraight;
                private String coordinates;
                private String departAt;
                private Boolean enableRefresh;
                private String exclude;
                private String geometries;
                private String include;
                private String language;
                private String layers;
                private Double maxHeight;
                private Double maxWeight;
                private Double maxWidth;
                private Boolean metadata;
                private String overview;
                private String paymentMethods;
                private String profile;
                private String radiuses;
                private Boolean roundaboutExits;
                private String snappingIncludeClosures;
                private String snappingIncludeStaticClosures;
                private Boolean steps;
                private Boolean suppressVoiceInstructionLocalNames;
                private Map<String, SerializableJsonElement> unrecognized;
                private String user;
                private Boolean voiceInstructions;
                private String voiceUnits;
                private Double walkingSpeed;
                private Double walkwayBias;
                private String waypointIndices;
                private String waypointNames;
                private String waypointTargets;
                private Boolean waypointsPerRoute;

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder alleyBias(@Nullable Double d7) {
                    this.alleyBias = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder alternatives(@Nullable Boolean bool) {
                    this.alternatives = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder annotations(@Nullable String str) {
                    this.annotations = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder approaches(@Nullable String str) {
                    this.approaches = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder arriveBy(@Nullable String str) {
                    this.arriveBy = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder avoidManeuverRadius(@Nullable Double d7) {
                    this.avoidManeuverRadius = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder bannerInstructions(@Nullable Boolean bool) {
                    this.bannerInstructions = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder baseUrl(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null baseUrl");
                    }
                    this.baseUrl = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder bearings(@Nullable String str) {
                    this.bearings = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions build() {
                    String str = "";
                    if (this.baseUrl == null) {
                        str = " baseUrl";
                    }
                    if (this.user == null) {
                        str = str + " user";
                    }
                    if (this.profile == null) {
                        str = str + " profile";
                    }
                    if (this.coordinates == null) {
                        str = str + " coordinates";
                    }
                    if (this.geometries == null) {
                        str = str + " geometries";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_RouteOptions(this.unrecognized, this.baseUrl, this.user, this.profile, this.coordinates, this.alternatives, this.language, this.radiuses, this.bearings, this.avoidManeuverRadius, this.layers, this.continueStraight, this.roundaboutExits, this.geometries, this.overview, this.steps, this.annotations, this.exclude, this.include, this.voiceInstructions, this.bannerInstructions, this.voiceUnits, this.approaches, this.waypointIndices, this.waypointNames, this.waypointTargets, this.waypointsPerRoute, this.alleyBias, this.walkingSpeed, this.walkwayBias, this.snappingIncludeClosures, this.snappingIncludeStaticClosures, this.arriveBy, this.departAt, this.maxHeight, this.maxWidth, this.maxWeight, this.enableRefresh, this.computeTollCost, this.metadata, this.paymentMethods, this.suppressVoiceInstructionLocalNames);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder computeTollCost(@Nullable Boolean bool) {
                    this.computeTollCost = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder continueStraight(@Nullable Boolean bool) {
                    this.continueStraight = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder coordinates(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null coordinates");
                    }
                    this.coordinates = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder departAt(@Nullable String str) {
                    this.departAt = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder enableRefresh(@Nullable Boolean bool) {
                    this.enableRefresh = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder exclude(@Nullable String str) {
                    this.exclude = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder geometries(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null geometries");
                    }
                    this.geometries = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder include(@Nullable String str) {
                    this.include = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder language(@Nullable String str) {
                    this.language = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder layers(@Nullable String str) {
                    this.layers = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder maxHeight(@Nullable Double d7) {
                    this.maxHeight = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder maxWeight(@Nullable Double d7) {
                    this.maxWeight = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder maxWidth(@Nullable Double d7) {
                    this.maxWidth = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder metadata(@Nullable Boolean bool) {
                    this.metadata = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder overview(@Nullable String str) {
                    this.overview = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder paymentMethods(@Nullable String str) {
                    this.paymentMethods = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder profile(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null profile");
                    }
                    this.profile = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder radiuses(@Nullable String str) {
                    this.radiuses = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder roundaboutExits(@Nullable Boolean bool) {
                    this.roundaboutExits = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder snappingIncludeClosures(@Nullable String str) {
                    this.snappingIncludeClosures = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder snappingIncludeStaticClosures(@Nullable String str) {
                    this.snappingIncludeStaticClosures = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder steps(@Nullable Boolean bool) {
                    this.steps = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder suppressVoiceInstructionLocalNames(@Nullable Boolean bool) {
                    this.suppressVoiceInstructionLocalNames = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder user(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null user");
                    }
                    this.user = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder voiceInstructions(@Nullable Boolean bool) {
                    this.voiceInstructions = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder voiceUnits(@Nullable String str) {
                    this.voiceUnits = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder walkingSpeed(@Nullable Double d7) {
                    this.walkingSpeed = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder walkwayBias(@Nullable Double d7) {
                    this.walkwayBias = d7;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder waypointIndices(@Nullable String str) {
                    this.waypointIndices = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder waypointNames(@Nullable String str) {
                    this.waypointNames = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder waypointTargets(@Nullable String str) {
                    this.waypointTargets = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.RouteOptions.Builder
                public RouteOptions.Builder waypointsPerRoute(@Nullable Boolean bool) {
                    this.waypointsPerRoute = bool;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                RouteOptions.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(RouteOptions routeOptions) {
                    this.unrecognized = routeOptions.unrecognized();
                    this.baseUrl = routeOptions.baseUrl();
                    this.user = routeOptions.user();
                    this.profile = routeOptions.profile();
                    this.coordinates = routeOptions.coordinates();
                    this.alternatives = routeOptions.alternatives();
                    this.language = routeOptions.language();
                    this.radiuses = routeOptions.radiuses();
                    this.bearings = routeOptions.bearings();
                    this.avoidManeuverRadius = routeOptions.avoidManeuverRadius();
                    this.layers = routeOptions.layers();
                    this.continueStraight = routeOptions.continueStraight();
                    this.roundaboutExits = routeOptions.roundaboutExits();
                    this.geometries = routeOptions.geometries();
                    this.overview = routeOptions.overview();
                    this.steps = routeOptions.steps();
                    this.annotations = routeOptions.annotations();
                    this.exclude = routeOptions.exclude();
                    this.include = routeOptions.include();
                    this.voiceInstructions = routeOptions.voiceInstructions();
                    this.bannerInstructions = routeOptions.bannerInstructions();
                    this.voiceUnits = routeOptions.voiceUnits();
                    this.approaches = routeOptions.approaches();
                    this.waypointIndices = routeOptions.waypointIndices();
                    this.waypointNames = routeOptions.waypointNames();
                    this.waypointTargets = routeOptions.waypointTargets();
                    this.waypointsPerRoute = routeOptions.waypointsPerRoute();
                    this.alleyBias = routeOptions.alleyBias();
                    this.walkingSpeed = routeOptions.walkingSpeed();
                    this.walkwayBias = routeOptions.walkwayBias();
                    this.snappingIncludeClosures = routeOptions.snappingIncludeClosures();
                    this.snappingIncludeStaticClosures = routeOptions.snappingIncludeStaticClosures();
                    this.arriveBy = routeOptions.arriveBy();
                    this.departAt = routeOptions.departAt();
                    this.maxHeight = routeOptions.maxHeight();
                    this.maxWidth = routeOptions.maxWidth();
                    this.maxWeight = routeOptions.maxWeight();
                    this.enableRefresh = routeOptions.enableRefresh();
                    this.computeTollCost = routeOptions.computeTollCost();
                    this.metadata = routeOptions.metadata();
                    this.paymentMethods = routeOptions.paymentMethods();
                    this.suppressVoiceInstructionLocalNames = routeOptions.suppressVoiceInstructionLocalNames();
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null baseUrl");
                }
                this.baseUrl = str;
                if (str2 == null) {
                    throw new NullPointerException("Null user");
                }
                this.user = str2;
                if (str3 == null) {
                    throw new NullPointerException("Null profile");
                }
                this.profile = str3;
                if (str4 == null) {
                    throw new NullPointerException("Null coordinates");
                }
                this.coordinates = str4;
                this.alternatives = bool;
                this.language = str5;
                this.radiuses = str6;
                this.bearings = str7;
                this.avoidManeuverRadius = d7;
                this.layers = str8;
                this.continueStraight = bool2;
                this.roundaboutExits = bool3;
                if (str9 == null) {
                    throw new NullPointerException("Null geometries");
                }
                this.geometries = str9;
                this.overview = str10;
                this.steps = bool4;
                this.annotations = str11;
                this.exclude = str12;
                this.include = str13;
                this.voiceInstructions = bool5;
                this.bannerInstructions = bool6;
                this.voiceUnits = str14;
                this.approaches = str15;
                this.waypointIndices = str16;
                this.waypointNames = str17;
                this.waypointTargets = str18;
                this.waypointsPerRoute = bool7;
                this.alleyBias = d8;
                this.walkingSpeed = d9;
                this.walkwayBias = d10;
                this.snappingIncludeClosures = str19;
                this.snappingIncludeStaticClosures = str20;
                this.arriveBy = str21;
                this.departAt = str22;
                this.maxHeight = d11;
                this.maxWidth = d12;
                this.maxWeight = d13;
                this.enableRefresh = bool8;
                this.computeTollCost = bool9;
                this.metadata = bool10;
                this.paymentMethods = str23;
                this.suppressVoiceInstructionLocalNames = bool11;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("alley_bias")
            public Double alleyBias() {
                return this.alleyBias;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public Boolean alternatives() {
                return this.alternatives;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String annotations() {
                return this.annotations;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String approaches() {
                return this.approaches;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("arrive_by")
            public String arriveBy() {
                return this.arriveBy;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("avoid_maneuver_radius")
            public Double avoidManeuverRadius() {
                return this.avoidManeuverRadius;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("banner_instructions")
            public Boolean bannerInstructions() {
                return this.bannerInstructions;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @NonNull
            public String baseUrl() {
                return this.baseUrl;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String bearings() {
                return this.bearings;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("compute_toll_cost")
            public Boolean computeTollCost() {
                return this.computeTollCost;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("continue_straight")
            public Boolean continueStraight() {
                return this.continueStraight;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @NonNull
            public String coordinates() {
                return this.coordinates;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("depart_at")
            public String departAt() {
                return this.departAt;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("enable_refresh")
            public Boolean enableRefresh() {
                return this.enableRefresh;
            }

            public boolean equals(Object obj) {
                Boolean bool12;
                String str24;
                String str25;
                String str26;
                Double d14;
                String str27;
                Boolean bool13;
                Boolean bool14;
                String str28;
                Boolean bool15;
                String str29;
                String str30;
                String str31;
                Boolean bool16;
                Boolean bool17;
                String str32;
                String str33;
                String str34;
                String str35;
                String str36;
                Boolean bool18;
                Double d15;
                Double d16;
                Double d17;
                String str37;
                String str38;
                String str39;
                String str40;
                Double d18;
                Double d19;
                Double d20;
                Boolean bool19;
                Boolean bool20;
                Boolean bool21;
                String str41;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RouteOptions)) {
                    return false;
                }
                RouteOptions routeOptions = (RouteOptions) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(routeOptions.unrecognized()) : routeOptions.unrecognized() == null) {
                    if (this.baseUrl.equals(routeOptions.baseUrl()) && this.user.equals(routeOptions.user()) && this.profile.equals(routeOptions.profile()) && this.coordinates.equals(routeOptions.coordinates()) && ((bool12 = this.alternatives) != null ? bool12.equals(routeOptions.alternatives()) : routeOptions.alternatives() == null) && ((str24 = this.language) != null ? str24.equals(routeOptions.language()) : routeOptions.language() == null) && ((str25 = this.radiuses) != null ? str25.equals(routeOptions.radiuses()) : routeOptions.radiuses() == null) && ((str26 = this.bearings) != null ? str26.equals(routeOptions.bearings()) : routeOptions.bearings() == null) && ((d14 = this.avoidManeuverRadius) != null ? d14.equals(routeOptions.avoidManeuverRadius()) : routeOptions.avoidManeuverRadius() == null) && ((str27 = this.layers) != null ? str27.equals(routeOptions.layers()) : routeOptions.layers() == null) && ((bool13 = this.continueStraight) != null ? bool13.equals(routeOptions.continueStraight()) : routeOptions.continueStraight() == null) && ((bool14 = this.roundaboutExits) != null ? bool14.equals(routeOptions.roundaboutExits()) : routeOptions.roundaboutExits() == null) && this.geometries.equals(routeOptions.geometries()) && ((str28 = this.overview) != null ? str28.equals(routeOptions.overview()) : routeOptions.overview() == null) && ((bool15 = this.steps) != null ? bool15.equals(routeOptions.steps()) : routeOptions.steps() == null) && ((str29 = this.annotations) != null ? str29.equals(routeOptions.annotations()) : routeOptions.annotations() == null) && ((str30 = this.exclude) != null ? str30.equals(routeOptions.exclude()) : routeOptions.exclude() == null) && ((str31 = this.include) != null ? str31.equals(routeOptions.include()) : routeOptions.include() == null) && ((bool16 = this.voiceInstructions) != null ? bool16.equals(routeOptions.voiceInstructions()) : routeOptions.voiceInstructions() == null) && ((bool17 = this.bannerInstructions) != null ? bool17.equals(routeOptions.bannerInstructions()) : routeOptions.bannerInstructions() == null) && ((str32 = this.voiceUnits) != null ? str32.equals(routeOptions.voiceUnits()) : routeOptions.voiceUnits() == null) && ((str33 = this.approaches) != null ? str33.equals(routeOptions.approaches()) : routeOptions.approaches() == null) && ((str34 = this.waypointIndices) != null ? str34.equals(routeOptions.waypointIndices()) : routeOptions.waypointIndices() == null) && ((str35 = this.waypointNames) != null ? str35.equals(routeOptions.waypointNames()) : routeOptions.waypointNames() == null) && ((str36 = this.waypointTargets) != null ? str36.equals(routeOptions.waypointTargets()) : routeOptions.waypointTargets() == null) && ((bool18 = this.waypointsPerRoute) != null ? bool18.equals(routeOptions.waypointsPerRoute()) : routeOptions.waypointsPerRoute() == null) && ((d15 = this.alleyBias) != null ? d15.equals(routeOptions.alleyBias()) : routeOptions.alleyBias() == null) && ((d16 = this.walkingSpeed) != null ? d16.equals(routeOptions.walkingSpeed()) : routeOptions.walkingSpeed() == null) && ((d17 = this.walkwayBias) != null ? d17.equals(routeOptions.walkwayBias()) : routeOptions.walkwayBias() == null) && ((str37 = this.snappingIncludeClosures) != null ? str37.equals(routeOptions.snappingIncludeClosures()) : routeOptions.snappingIncludeClosures() == null) && ((str38 = this.snappingIncludeStaticClosures) != null ? str38.equals(routeOptions.snappingIncludeStaticClosures()) : routeOptions.snappingIncludeStaticClosures() == null) && ((str39 = this.arriveBy) != null ? str39.equals(routeOptions.arriveBy()) : routeOptions.arriveBy() == null) && ((str40 = this.departAt) != null ? str40.equals(routeOptions.departAt()) : routeOptions.departAt() == null) && ((d18 = this.maxHeight) != null ? d18.equals(routeOptions.maxHeight()) : routeOptions.maxHeight() == null) && ((d19 = this.maxWidth) != null ? d19.equals(routeOptions.maxWidth()) : routeOptions.maxWidth() == null) && ((d20 = this.maxWeight) != null ? d20.equals(routeOptions.maxWeight()) : routeOptions.maxWeight() == null) && ((bool19 = this.enableRefresh) != null ? bool19.equals(routeOptions.enableRefresh()) : routeOptions.enableRefresh() == null) && ((bool20 = this.computeTollCost) != null ? bool20.equals(routeOptions.computeTollCost()) : routeOptions.computeTollCost() == null) && ((bool21 = this.metadata) != null ? bool21.equals(routeOptions.metadata()) : routeOptions.metadata() == null) && ((str41 = this.paymentMethods) != null ? str41.equals(routeOptions.paymentMethods()) : routeOptions.paymentMethods() == null)) {
                        Boolean bool22 = this.suppressVoiceInstructionLocalNames;
                        if (bool22 == null) {
                            if (routeOptions.suppressVoiceInstructionLocalNames() == null) {
                                return true;
                            }
                        } else if (bool22.equals(routeOptions.suppressVoiceInstructionLocalNames())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String exclude() {
                return this.exclude;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @NonNull
            @DirectionsCriteria.GeometriesCriteria
            public String geometries() {
                return this.geometries;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.baseUrl.hashCode()) * 1000003) ^ this.user.hashCode()) * 1000003) ^ this.profile.hashCode()) * 1000003) ^ this.coordinates.hashCode()) * 1000003;
                Boolean bool12 = this.alternatives;
                int iHashCode2 = (iHashCode ^ (bool12 == null ? 0 : bool12.hashCode())) * 1000003;
                String str24 = this.language;
                int iHashCode3 = (iHashCode2 ^ (str24 == null ? 0 : str24.hashCode())) * 1000003;
                String str25 = this.radiuses;
                int iHashCode4 = (iHashCode3 ^ (str25 == null ? 0 : str25.hashCode())) * 1000003;
                String str26 = this.bearings;
                int iHashCode5 = (iHashCode4 ^ (str26 == null ? 0 : str26.hashCode())) * 1000003;
                Double d14 = this.avoidManeuverRadius;
                int iHashCode6 = (iHashCode5 ^ (d14 == null ? 0 : d14.hashCode())) * 1000003;
                String str27 = this.layers;
                int iHashCode7 = (iHashCode6 ^ (str27 == null ? 0 : str27.hashCode())) * 1000003;
                Boolean bool13 = this.continueStraight;
                int iHashCode8 = (iHashCode7 ^ (bool13 == null ? 0 : bool13.hashCode())) * 1000003;
                Boolean bool14 = this.roundaboutExits;
                int iHashCode9 = (((iHashCode8 ^ (bool14 == null ? 0 : bool14.hashCode())) * 1000003) ^ this.geometries.hashCode()) * 1000003;
                String str28 = this.overview;
                int iHashCode10 = (iHashCode9 ^ (str28 == null ? 0 : str28.hashCode())) * 1000003;
                Boolean bool15 = this.steps;
                int iHashCode11 = (iHashCode10 ^ (bool15 == null ? 0 : bool15.hashCode())) * 1000003;
                String str29 = this.annotations;
                int iHashCode12 = (iHashCode11 ^ (str29 == null ? 0 : str29.hashCode())) * 1000003;
                String str30 = this.exclude;
                int iHashCode13 = (iHashCode12 ^ (str30 == null ? 0 : str30.hashCode())) * 1000003;
                String str31 = this.include;
                int iHashCode14 = (iHashCode13 ^ (str31 == null ? 0 : str31.hashCode())) * 1000003;
                Boolean bool16 = this.voiceInstructions;
                int iHashCode15 = (iHashCode14 ^ (bool16 == null ? 0 : bool16.hashCode())) * 1000003;
                Boolean bool17 = this.bannerInstructions;
                int iHashCode16 = (iHashCode15 ^ (bool17 == null ? 0 : bool17.hashCode())) * 1000003;
                String str32 = this.voiceUnits;
                int iHashCode17 = (iHashCode16 ^ (str32 == null ? 0 : str32.hashCode())) * 1000003;
                String str33 = this.approaches;
                int iHashCode18 = (iHashCode17 ^ (str33 == null ? 0 : str33.hashCode())) * 1000003;
                String str34 = this.waypointIndices;
                int iHashCode19 = (iHashCode18 ^ (str34 == null ? 0 : str34.hashCode())) * 1000003;
                String str35 = this.waypointNames;
                int iHashCode20 = (iHashCode19 ^ (str35 == null ? 0 : str35.hashCode())) * 1000003;
                String str36 = this.waypointTargets;
                int iHashCode21 = (iHashCode20 ^ (str36 == null ? 0 : str36.hashCode())) * 1000003;
                Boolean bool18 = this.waypointsPerRoute;
                int iHashCode22 = (iHashCode21 ^ (bool18 == null ? 0 : bool18.hashCode())) * 1000003;
                Double d15 = this.alleyBias;
                int iHashCode23 = (iHashCode22 ^ (d15 == null ? 0 : d15.hashCode())) * 1000003;
                Double d16 = this.walkingSpeed;
                int iHashCode24 = (iHashCode23 ^ (d16 == null ? 0 : d16.hashCode())) * 1000003;
                Double d17 = this.walkwayBias;
                int iHashCode25 = (iHashCode24 ^ (d17 == null ? 0 : d17.hashCode())) * 1000003;
                String str37 = this.snappingIncludeClosures;
                int iHashCode26 = (iHashCode25 ^ (str37 == null ? 0 : str37.hashCode())) * 1000003;
                String str38 = this.snappingIncludeStaticClosures;
                int iHashCode27 = (iHashCode26 ^ (str38 == null ? 0 : str38.hashCode())) * 1000003;
                String str39 = this.arriveBy;
                int iHashCode28 = (iHashCode27 ^ (str39 == null ? 0 : str39.hashCode())) * 1000003;
                String str40 = this.departAt;
                int iHashCode29 = (iHashCode28 ^ (str40 == null ? 0 : str40.hashCode())) * 1000003;
                Double d18 = this.maxHeight;
                int iHashCode30 = (iHashCode29 ^ (d18 == null ? 0 : d18.hashCode())) * 1000003;
                Double d19 = this.maxWidth;
                int iHashCode31 = (iHashCode30 ^ (d19 == null ? 0 : d19.hashCode())) * 1000003;
                Double d20 = this.maxWeight;
                int iHashCode32 = (iHashCode31 ^ (d20 == null ? 0 : d20.hashCode())) * 1000003;
                Boolean bool19 = this.enableRefresh;
                int iHashCode33 = (iHashCode32 ^ (bool19 == null ? 0 : bool19.hashCode())) * 1000003;
                Boolean bool20 = this.computeTollCost;
                int iHashCode34 = (iHashCode33 ^ (bool20 == null ? 0 : bool20.hashCode())) * 1000003;
                Boolean bool21 = this.metadata;
                int iHashCode35 = (iHashCode34 ^ (bool21 == null ? 0 : bool21.hashCode())) * 1000003;
                String str41 = this.paymentMethods;
                int iHashCode36 = (iHashCode35 ^ (str41 == null ? 0 : str41.hashCode())) * 1000003;
                Boolean bool22 = this.suppressVoiceInstructionLocalNames;
                return iHashCode36 ^ (bool22 != null ? bool22.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String include() {
                return this.include;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String language() {
                return this.language;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String layers() {
                return this.layers;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("max_height")
            public Double maxHeight() {
                return this.maxHeight;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("max_weight")
            public Double maxWeight() {
                return this.maxWeight;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("max_width")
            public Double maxWidth() {
                return this.maxWidth;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName(TtmlNode.TAG_METADATA)
            public Boolean metadata() {
                return this.metadata;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @DirectionsCriteria.OverviewCriteria
            public String overview() {
                return this.overview;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("payment_methods")
            public String paymentMethods() {
                return this.paymentMethods;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @NonNull
            @DirectionsCriteria.ProfileCriteria
            public String profile() {
                return this.profile;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public String radiuses() {
                return this.radiuses;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("roundabout_exits")
            public Boolean roundaboutExits() {
                return this.roundaboutExits;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("snapping_include_closures")
            public String snappingIncludeClosures() {
                return this.snappingIncludeClosures;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("snapping_include_static_closures")
            public String snappingIncludeStaticClosures() {
                return this.snappingIncludeStaticClosures;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            public Boolean steps() {
                return this.steps;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("suppress_voice_instruction_local_names")
            public Boolean suppressVoiceInstructionLocalNames() {
                return this.suppressVoiceInstructionLocalNames;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            public RouteOptions.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RouteOptions{unrecognized=" + this.unrecognized + ", baseUrl=" + this.baseUrl + ", user=" + this.user + ", profile=" + this.profile + ", coordinates=" + this.coordinates + ", alternatives=" + this.alternatives + ", language=" + this.language + ", radiuses=" + this.radiuses + ", bearings=" + this.bearings + ", avoidManeuverRadius=" + this.avoidManeuverRadius + ", layers=" + this.layers + ", continueStraight=" + this.continueStraight + ", roundaboutExits=" + this.roundaboutExits + ", geometries=" + this.geometries + ", overview=" + this.overview + ", steps=" + this.steps + ", annotations=" + this.annotations + ", exclude=" + this.exclude + ", include=" + this.include + ", voiceInstructions=" + this.voiceInstructions + ", bannerInstructions=" + this.bannerInstructions + ", voiceUnits=" + this.voiceUnits + ", approaches=" + this.approaches + ", waypointIndices=" + this.waypointIndices + ", waypointNames=" + this.waypointNames + ", waypointTargets=" + this.waypointTargets + ", waypointsPerRoute=" + this.waypointsPerRoute + ", alleyBias=" + this.alleyBias + ", walkingSpeed=" + this.walkingSpeed + ", walkwayBias=" + this.walkwayBias + ", snappingIncludeClosures=" + this.snappingIncludeClosures + ", snappingIncludeStaticClosures=" + this.snappingIncludeStaticClosures + ", arriveBy=" + this.arriveBy + ", departAt=" + this.departAt + ", maxHeight=" + this.maxHeight + ", maxWidth=" + this.maxWidth + ", maxWeight=" + this.maxWeight + ", enableRefresh=" + this.enableRefresh + ", computeTollCost=" + this.computeTollCost + ", metadata=" + this.metadata + ", paymentMethods=" + this.paymentMethods + ", suppressVoiceInstructionLocalNames=" + this.suppressVoiceInstructionLocalNames + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @NonNull
            public String user() {
                return this.user;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("voice_instructions")
            public Boolean voiceInstructions() {
                return this.voiceInstructions;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("voice_units")
            @DirectionsCriteria.VoiceUnitCriteria
            public String voiceUnits() {
                return this.voiceUnits;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("walking_speed")
            public Double walkingSpeed() {
                return this.walkingSpeed;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("walkway_bias")
            public Double walkwayBias() {
                return this.walkwayBias;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName(Constants.RouteResponse.KEY_WAYPOINTS)
            public String waypointIndices() {
                return this.waypointIndices;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("waypoint_names")
            public String waypointNames() {
                return this.waypointNames;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("waypoint_targets")
            public String waypointTargets() {
                return this.waypointTargets;
            }

            @Override // com.mapbox.api.directions.v5.models.RouteOptions
            @Nullable
            @SerializedName("waypoints_per_route")
            public Boolean waypointsPerRoute() {
                return this.waypointsPerRoute;
            }
        };
    }
}
