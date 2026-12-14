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
final class AutoValue_BannerComponents extends C$AutoValue_BannerComponents {

    static final class GsonTypeAdapter extends TypeAdapter<BannerComponents> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<List<String>> list__string_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<MapboxShield> mapboxShield_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(BannerComponents)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public BannerComponents read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            BannerComponents.Builder builder = BannerComponents.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() != JsonToken.NULL) {
                    strNextName.hashCode();
                    switch (strNextName) {
                        case "mapbox_shield":
                            TypeAdapter<MapboxShield> adapter = this.mapboxShield_adapter;
                            if (adapter == null) {
                                adapter = this.gson.getAdapter(MapboxShield.class);
                                this.mapboxShield_adapter = adapter;
                            }
                            builder.mapboxShield(adapter.read2(jsonReader));
                            break;
                        case "imageURL":
                            TypeAdapter<String> adapter2 = this.string_adapter;
                            if (adapter2 == null) {
                                adapter2 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter2;
                            }
                            builder.imageUrl(adapter2.read2(jsonReader));
                            break;
                        case "abbr_priority":
                            TypeAdapter<Integer> adapter3 = this.integer_adapter;
                            if (adapter3 == null) {
                                adapter3 = this.gson.getAdapter(Integer.class);
                                this.integer_adapter = adapter3;
                            }
                            builder.abbreviationPriority(adapter3.read2(jsonReader));
                            break;
                        case "abbr":
                            TypeAdapter<String> adapter4 = this.string_adapter;
                            if (adapter4 == null) {
                                adapter4 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter4;
                            }
                            builder.abbreviation(adapter4.read2(jsonReader));
                            break;
                        case "imageBaseURL":
                            TypeAdapter<String> adapter5 = this.string_adapter;
                            if (adapter5 == null) {
                                adapter5 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter5;
                            }
                            builder.imageBaseUrl(adapter5.read2(jsonReader));
                            break;
                        case "active_direction":
                            TypeAdapter<String> adapter6 = this.string_adapter;
                            if (adapter6 == null) {
                                adapter6 = this.gson.getAdapter(String.class);
                                this.string_adapter = adapter6;
                            }
                            builder.activeDirection(adapter6.read2(jsonReader));
                            break;
                        default:
                            if ("text".equals(strNextName)) {
                                TypeAdapter<String> adapter7 = this.string_adapter;
                                if (adapter7 == null) {
                                    adapter7 = this.gson.getAdapter(String.class);
                                    this.string_adapter = adapter7;
                                }
                                builder.text(adapter7.read2(jsonReader));
                                break;
                            } else {
                                if ("type".equals(strNextName)) {
                                    TypeAdapter<String> adapter8 = this.string_adapter;
                                    if (adapter8 == null) {
                                        adapter8 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter8;
                                    }
                                    builder.type(adapter8.read2(jsonReader));
                                } else if ("subType".equals(strNextName)) {
                                    TypeAdapter<String> adapter9 = this.string_adapter;
                                    if (adapter9 == null) {
                                        adapter9 = this.gson.getAdapter(String.class);
                                        this.string_adapter = adapter9;
                                    }
                                    builder.subType(adapter9.read2(jsonReader));
                                } else if ("directions".equals(strNextName)) {
                                    TypeAdapter<List<String>> adapter10 = this.list__string_adapter;
                                    if (adapter10 == null) {
                                        adapter10 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                                        this.list__string_adapter = adapter10;
                                    }
                                    builder.directions(adapter10.read2(jsonReader));
                                } else if (!"active".equals(strNextName)) {
                                    if (linkedHashMap == null) {
                                        linkedHashMap = new LinkedHashMap();
                                        builder.unrecognized(linkedHashMap);
                                    }
                                    linkedHashMap.put(strNextName, new SerializableJsonElement((JsonElement) this.gson.fromJson(jsonReader, JsonElement.class)));
                                } else {
                                    TypeAdapter<Boolean> adapter11 = this.boolean__adapter;
                                    if (adapter11 == null) {
                                        adapter11 = this.gson.getAdapter(Boolean.class);
                                        this.boolean__adapter = adapter11;
                                    }
                                    builder.active(adapter11.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, BannerComponents bannerComponents) throws IOException {
            if (bannerComponents == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (bannerComponents.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : bannerComponents.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("text");
            if (bannerComponents.text() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, bannerComponents.text());
            }
            jsonWriter.name("type");
            if (bannerComponents.type() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, bannerComponents.type());
            }
            jsonWriter.name("subType");
            if (bannerComponents.subType() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, bannerComponents.subType());
            }
            jsonWriter.name("abbr");
            if (bannerComponents.abbreviation() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, bannerComponents.abbreviation());
            }
            jsonWriter.name("abbr_priority");
            if (bannerComponents.abbreviationPriority() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter5 = this.integer_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter5;
                }
                adapter5.write(jsonWriter, bannerComponents.abbreviationPriority());
            }
            jsonWriter.name("imageBaseURL");
            if (bannerComponents.imageBaseUrl() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, bannerComponents.imageBaseUrl());
            }
            jsonWriter.name("mapbox_shield");
            if (bannerComponents.mapboxShield() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<MapboxShield> adapter7 = this.mapboxShield_adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(MapboxShield.class);
                    this.mapboxShield_adapter = adapter7;
                }
                adapter7.write(jsonWriter, bannerComponents.mapboxShield());
            }
            jsonWriter.name("imageURL");
            if (bannerComponents.imageUrl() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter8 = this.string_adapter;
                if (adapter8 == null) {
                    adapter8 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter8;
                }
                adapter8.write(jsonWriter, bannerComponents.imageUrl());
            }
            jsonWriter.name("directions");
            if (bannerComponents.directions() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<String>> adapter9 = this.list__string_adapter;
                if (adapter9 == null) {
                    adapter9 = this.gson.getAdapter(TypeToken.getParameterized(List.class, String.class));
                    this.list__string_adapter = adapter9;
                }
                adapter9.write(jsonWriter, bannerComponents.directions());
            }
            jsonWriter.name("active");
            if (bannerComponents.active() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter10 = this.boolean__adapter;
                if (adapter10 == null) {
                    adapter10 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter10;
                }
                adapter10.write(jsonWriter, bannerComponents.active());
            }
            jsonWriter.name("active_direction");
            if (bannerComponents.activeDirection() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter11 = this.string_adapter;
                if (adapter11 == null) {
                    adapter11 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter11;
                }
                adapter11.write(jsonWriter, bannerComponents.activeDirection());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_BannerComponents(@Nullable Map<String, SerializableJsonElement> map, String str, String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable String str5, @Nullable MapboxShield mapboxShield, @Nullable String str6, @Nullable List<String> list, @Nullable Boolean bool, @Nullable String str7) {
        new BannerComponents(map, str, str2, str3, str4, num, str5, mapboxShield, str6, list, bool, str7) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_BannerComponents
            private final String abbreviation;
            private final Integer abbreviationPriority;
            private final Boolean active;
            private final String activeDirection;
            private final List<String> directions;
            private final String imageBaseUrl;
            private final String imageUrl;
            private final MapboxShield mapboxShield;
            private final String subType;
            private final String text;
            private final String type;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_BannerComponents$Builder */
            static class Builder extends BannerComponents.Builder {
                private String abbreviation;
                private Integer abbreviationPriority;
                private Boolean active;
                private String activeDirection;
                private List<String> directions;
                private String imageBaseUrl;
                private String imageUrl;
                private MapboxShield mapboxShield;
                private String subType;
                private String text;
                private String type;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder abbreviation(@Nullable String str) {
                    this.abbreviation = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder abbreviationPriority(@Nullable Integer num) {
                    this.abbreviationPriority = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder active(Boolean bool) {
                    this.active = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder activeDirection(String str) {
                    this.activeDirection = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents build() {
                    String str = "";
                    if (this.text == null) {
                        str = " text";
                    }
                    if (this.type == null) {
                        str = str + " type";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_BannerComponents(this.unrecognized, this.text, this.type, this.subType, this.abbreviation, this.abbreviationPriority, this.imageBaseUrl, this.mapboxShield, this.imageUrl, this.directions, this.active, this.activeDirection);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder directions(List<String> list) {
                    this.directions = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder imageBaseUrl(@Nullable String str) {
                    this.imageBaseUrl = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder imageUrl(@Nullable String str) {
                    this.imageUrl = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder mapboxShield(@Nullable MapboxShield mapboxShield) {
                    this.mapboxShield = mapboxShield;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder subType(@Nullable String str) {
                    this.subType = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder text(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null text");
                    }
                    this.text = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.BannerComponents.Builder
                public BannerComponents.Builder type(String str) {
                    if (str == null) {
                        throw new NullPointerException("Null type");
                    }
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
                BannerComponents.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(BannerComponents bannerComponents) {
                    this.unrecognized = bannerComponents.unrecognized();
                    this.text = bannerComponents.text();
                    this.type = bannerComponents.type();
                    this.subType = bannerComponents.subType();
                    this.abbreviation = bannerComponents.abbreviation();
                    this.abbreviationPriority = bannerComponents.abbreviationPriority();
                    this.imageBaseUrl = bannerComponents.imageBaseUrl();
                    this.mapboxShield = bannerComponents.mapboxShield();
                    this.imageUrl = bannerComponents.imageUrl();
                    this.directions = bannerComponents.directions();
                    this.active = bannerComponents.active();
                    this.activeDirection = bannerComponents.activeDirection();
                }
            }

            {
                this.unrecognized = map;
                if (str == null) {
                    throw new NullPointerException("Null text");
                }
                this.text = str;
                if (str2 == null) {
                    throw new NullPointerException("Null type");
                }
                this.type = str2;
                this.subType = str3;
                this.abbreviation = str4;
                this.abbreviationPriority = num;
                this.imageBaseUrl = str5;
                this.mapboxShield = mapboxShield;
                this.imageUrl = str6;
                this.directions = list;
                this.active = bool;
                this.activeDirection = str7;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("abbr")
            public String abbreviation() {
                return this.abbreviation;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("abbr_priority")
            public Integer abbreviationPriority() {
                return this.abbreviationPriority;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            public Boolean active() {
                return this.active;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("active_direction")
            public String activeDirection() {
                return this.activeDirection;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            public List<String> directions() {
                return this.directions;
            }

            public boolean equals(Object obj) {
                String str8;
                String str9;
                Integer num2;
                String str10;
                MapboxShield mapboxShield2;
                String str11;
                List<String> list2;
                Boolean bool2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BannerComponents)) {
                    return false;
                }
                BannerComponents bannerComponents = (BannerComponents) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(bannerComponents.unrecognized()) : bannerComponents.unrecognized() == null) {
                    if (this.text.equals(bannerComponents.text()) && this.type.equals(bannerComponents.type()) && ((str8 = this.subType) != null ? str8.equals(bannerComponents.subType()) : bannerComponents.subType() == null) && ((str9 = this.abbreviation) != null ? str9.equals(bannerComponents.abbreviation()) : bannerComponents.abbreviation() == null) && ((num2 = this.abbreviationPriority) != null ? num2.equals(bannerComponents.abbreviationPriority()) : bannerComponents.abbreviationPriority() == null) && ((str10 = this.imageBaseUrl) != null ? str10.equals(bannerComponents.imageBaseUrl()) : bannerComponents.imageBaseUrl() == null) && ((mapboxShield2 = this.mapboxShield) != null ? mapboxShield2.equals(bannerComponents.mapboxShield()) : bannerComponents.mapboxShield() == null) && ((str11 = this.imageUrl) != null ? str11.equals(bannerComponents.imageUrl()) : bannerComponents.imageUrl() == null) && ((list2 = this.directions) != null ? list2.equals(bannerComponents.directions()) : bannerComponents.directions() == null) && ((bool2 = this.active) != null ? bool2.equals(bannerComponents.active()) : bannerComponents.active() == null)) {
                        String str12 = this.activeDirection;
                        if (str12 == null) {
                            if (bannerComponents.activeDirection() == null) {
                                return true;
                            }
                        } else if (str12.equals(bannerComponents.activeDirection())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.text.hashCode()) * 1000003) ^ this.type.hashCode()) * 1000003;
                String str8 = this.subType;
                int iHashCode2 = (iHashCode ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
                String str9 = this.abbreviation;
                int iHashCode3 = (iHashCode2 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                Integer num2 = this.abbreviationPriority;
                int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
                String str10 = this.imageBaseUrl;
                int iHashCode5 = (iHashCode4 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                MapboxShield mapboxShield2 = this.mapboxShield;
                int iHashCode6 = (iHashCode5 ^ (mapboxShield2 == null ? 0 : mapboxShield2.hashCode())) * 1000003;
                String str11 = this.imageUrl;
                int iHashCode7 = (iHashCode6 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
                List<String> list2 = this.directions;
                int iHashCode8 = (iHashCode7 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
                Boolean bool2 = this.active;
                int iHashCode9 = (iHashCode8 ^ (bool2 == null ? 0 : bool2.hashCode())) * 1000003;
                String str12 = this.activeDirection;
                return iHashCode9 ^ (str12 != null ? str12.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("imageBaseURL")
            public String imageBaseUrl() {
                return this.imageBaseUrl;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("imageURL")
            public String imageUrl() {
                return this.imageUrl;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @SerializedName("mapbox_shield")
            public MapboxShield mapboxShield() {
                return this.mapboxShield;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @Nullable
            @BannerComponents.BannerComponentsSubType
            public String subType() {
                return this.subType;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @NonNull
            public String text() {
                return this.text;
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            public BannerComponents.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "BannerComponents{unrecognized=" + this.unrecognized + ", text=" + this.text + ", type=" + this.type + ", subType=" + this.subType + ", abbreviation=" + this.abbreviation + ", abbreviationPriority=" + this.abbreviationPriority + ", imageBaseUrl=" + this.imageBaseUrl + ", mapboxShield=" + this.mapboxShield + ", imageUrl=" + this.imageUrl + ", directions=" + this.directions + ", active=" + this.active + ", activeDirection=" + this.activeDirection + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.BannerComponents
            @NonNull
            @BannerComponents.BannerComponentsType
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
