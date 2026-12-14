package com.mapbox.api.directionsrefresh.v1.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.Incident;
import com.mapbox.api.directions.v5.models.LegAnnotation;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_RouteLegRefresh extends C$AutoValue_RouteLegRefresh {

    static final class GsonTypeAdapter extends TypeAdapter<RouteLegRefresh> {
        private final Gson gson;
        private volatile TypeAdapter<LegAnnotation> legAnnotation_adapter;
        private volatile TypeAdapter<List<Closure>> list__closure_adapter;
        private volatile TypeAdapter<List<Incident>> list__incident_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(RouteLegRefresh)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public RouteLegRefresh read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            RouteLegRefresh.Builder builder = RouteLegRefresh.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("incidents".equals(strNextName)) {
                        TypeAdapter<List<Incident>> adapter = this.list__incident_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, Incident.class));
                            this.list__incident_adapter = adapter;
                        }
                        builder.incidents(adapter.read2(jsonReader));
                    } else if ("annotation".equals(strNextName)) {
                        TypeAdapter<LegAnnotation> adapter2 = this.legAnnotation_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(LegAnnotation.class);
                            this.legAnnotation_adapter = adapter2;
                        }
                        builder.annotation(adapter2.read2(jsonReader));
                    } else if ("closures".equals(strNextName)) {
                        TypeAdapter<List<Closure>> adapter3 = this.list__closure_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Closure.class));
                            this.list__closure_adapter = adapter3;
                        }
                        builder.closures(adapter3.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, RouteLegRefresh routeLegRefresh) throws IOException {
            if (routeLegRefresh == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (routeLegRefresh.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : routeLegRefresh.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("incidents");
            if (routeLegRefresh.incidents() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Incident>> adapter = this.list__incident_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(TypeToken.getParameterized(List.class, Incident.class));
                    this.list__incident_adapter = adapter;
                }
                adapter.write(jsonWriter, routeLegRefresh.incidents());
            }
            jsonWriter.name("annotation");
            if (routeLegRefresh.annotation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<LegAnnotation> adapter2 = this.legAnnotation_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(LegAnnotation.class);
                    this.legAnnotation_adapter = adapter2;
                }
                adapter2.write(jsonWriter, routeLegRefresh.annotation());
            }
            jsonWriter.name("closures");
            if (routeLegRefresh.closures() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Closure>> adapter3 = this.list__closure_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Closure.class));
                    this.list__closure_adapter = adapter3;
                }
                adapter3.write(jsonWriter, routeLegRefresh.closures());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_RouteLegRefresh(@Nullable Map<String, SerializableJsonElement> map, @Nullable List<Incident> list, @Nullable LegAnnotation legAnnotation, @Nullable List<Closure> list2) {
        new RouteLegRefresh(map, list, legAnnotation, list2) { // from class: com.mapbox.api.directionsrefresh.v1.models.$AutoValue_RouteLegRefresh
            private final LegAnnotation annotation;
            private final List<Closure> closures;
            private final List<Incident> incidents;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directionsrefresh.v1.models.$AutoValue_RouteLegRefresh$Builder */
            static class Builder extends RouteLegRefresh.Builder {
                private LegAnnotation annotation;
                private List<Closure> closures;
                private List<Incident> incidents;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh.Builder
                public RouteLegRefresh.Builder annotation(@Nullable LegAnnotation legAnnotation) {
                    this.annotation = legAnnotation;
                    return this;
                }

                @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh.Builder
                public RouteLegRefresh build() {
                    return new AutoValue_RouteLegRefresh(this.unrecognized, this.incidents, this.annotation, this.closures);
                }

                @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh.Builder
                public RouteLegRefresh.Builder closures(@Nullable List<Closure> list) {
                    this.closures = list;
                    return this;
                }

                @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh.Builder
                public RouteLegRefresh.Builder incidents(@Nullable List<Incident> list) {
                    this.incidents = list;
                    return this;
                }

                @Override // com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsRefreshJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshJsonObject.Builder
                RouteLegRefresh.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(RouteLegRefresh routeLegRefresh) {
                    this.unrecognized = routeLegRefresh.unrecognized();
                    this.incidents = routeLegRefresh.incidents();
                    this.annotation = routeLegRefresh.annotation();
                    this.closures = routeLegRefresh.closures();
                }
            }

            {
                this.unrecognized = map;
                this.incidents = list;
                this.annotation = legAnnotation;
                this.closures = list2;
            }

            @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh
            @Nullable
            public LegAnnotation annotation() {
                return this.annotation;
            }

            @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh
            @Nullable
            public List<Closure> closures() {
                return this.closures;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof RouteLegRefresh)) {
                    return false;
                }
                RouteLegRefresh routeLegRefresh = (RouteLegRefresh) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(routeLegRefresh.unrecognized()) : routeLegRefresh.unrecognized() == null) {
                    List<Incident> list3 = this.incidents;
                    if (list3 != null ? list3.equals(routeLegRefresh.incidents()) : routeLegRefresh.incidents() == null) {
                        LegAnnotation legAnnotation2 = this.annotation;
                        if (legAnnotation2 != null ? legAnnotation2.equals(routeLegRefresh.annotation()) : routeLegRefresh.annotation() == null) {
                            List<Closure> list4 = this.closures;
                            if (list4 == null) {
                                if (routeLegRefresh.closures() == null) {
                                    return true;
                                }
                            } else if (list4.equals(routeLegRefresh.closures())) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                List<Incident> list3 = this.incidents;
                int iHashCode2 = (iHashCode ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
                LegAnnotation legAnnotation2 = this.annotation;
                int iHashCode3 = (iHashCode2 ^ (legAnnotation2 == null ? 0 : legAnnotation2.hashCode())) * 1000003;
                List<Closure> list4 = this.closures;
                return iHashCode3 ^ (list4 != null ? list4.hashCode() : 0);
            }

            @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh
            @Nullable
            public List<Incident> incidents() {
                return this.incidents;
            }

            @Override // com.mapbox.api.directionsrefresh.v1.models.RouteLegRefresh
            public RouteLegRefresh.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "RouteLegRefresh{unrecognized=" + this.unrecognized + ", incidents=" + this.incidents + ", annotation=" + this.annotation + ", closures=" + this.closures + "}";
            }

            @Override // com.mapbox.api.directionsrefresh.v1.models.DirectionsRefreshJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
