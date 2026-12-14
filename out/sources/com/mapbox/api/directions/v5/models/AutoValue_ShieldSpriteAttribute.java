package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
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
final class AutoValue_ShieldSpriteAttribute extends C$AutoValue_ShieldSpriteAttribute {

    static final class GsonTypeAdapter extends TypeAdapter<ShieldSpriteAttribute> {
        private volatile TypeAdapter<Boolean> boolean__adapter;
        private final Gson gson;
        private volatile TypeAdapter<Integer> integer_adapter;
        private volatile TypeAdapter<List<Double>> list__double_adapter;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(ShieldSpriteAttribute)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public ShieldSpriteAttribute read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            ShieldSpriteAttribute.Builder builder = ShieldSpriteAttribute.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if ("width".equals(strNextName)) {
                        TypeAdapter<Integer> adapter = this.integer_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter;
                        }
                        builder.width(adapter.read2(jsonReader));
                    } else if ("height".equals(strNextName)) {
                        TypeAdapter<Integer> adapter2 = this.integer_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter2;
                        }
                        builder.height(adapter2.read2(jsonReader));
                    } else if ("x".equals(strNextName)) {
                        TypeAdapter<Integer> adapter3 = this.integer_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter3;
                        }
                        builder.x(adapter3.read2(jsonReader));
                    } else if ("y".equals(strNextName)) {
                        TypeAdapter<Integer> adapter4 = this.integer_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter4;
                        }
                        builder.y(adapter4.read2(jsonReader));
                    } else if ("pixelRatio".equals(strNextName)) {
                        TypeAdapter<Integer> adapter5 = this.integer_adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(Integer.class);
                            this.integer_adapter = adapter5;
                        }
                        builder.pixelRatio(adapter5.read2(jsonReader));
                    } else if ("placeholder".equals(strNextName)) {
                        TypeAdapter<List<Double>> adapter6 = this.list__double_adapter;
                        if (adapter6 == null) {
                            adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                            this.list__double_adapter = adapter6;
                        }
                        builder.placeholder(adapter6.read2(jsonReader));
                    } else if ("visible".equals(strNextName)) {
                        TypeAdapter<Boolean> adapter7 = this.boolean__adapter;
                        if (adapter7 == null) {
                            adapter7 = this.gson.getAdapter(Boolean.class);
                            this.boolean__adapter = adapter7;
                        }
                        builder.visible(adapter7.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, ShieldSpriteAttribute shieldSpriteAttribute) throws IOException {
            if (shieldSpriteAttribute == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (shieldSpriteAttribute.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : shieldSpriteAttribute.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("width");
            if (shieldSpriteAttribute.width() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter = this.integer_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter;
                }
                adapter.write(jsonWriter, shieldSpriteAttribute.width());
            }
            jsonWriter.name("height");
            if (shieldSpriteAttribute.height() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter2 = this.integer_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter2;
                }
                adapter2.write(jsonWriter, shieldSpriteAttribute.height());
            }
            jsonWriter.name("x");
            if (shieldSpriteAttribute.x() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter3 = this.integer_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter3;
                }
                adapter3.write(jsonWriter, shieldSpriteAttribute.x());
            }
            jsonWriter.name("y");
            if (shieldSpriteAttribute.y() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter4 = this.integer_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter4;
                }
                adapter4.write(jsonWriter, shieldSpriteAttribute.y());
            }
            jsonWriter.name("pixelRatio");
            if (shieldSpriteAttribute.pixelRatio() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Integer> adapter5 = this.integer_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(Integer.class);
                    this.integer_adapter = adapter5;
                }
                adapter5.write(jsonWriter, shieldSpriteAttribute.pixelRatio());
            }
            jsonWriter.name("placeholder");
            if (shieldSpriteAttribute.placeholder() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<List<Double>> adapter6 = this.list__double_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(TypeToken.getParameterized(List.class, Double.class));
                    this.list__double_adapter = adapter6;
                }
                adapter6.write(jsonWriter, shieldSpriteAttribute.placeholder());
            }
            jsonWriter.name("visible");
            if (shieldSpriteAttribute.visible() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<Boolean> adapter7 = this.boolean__adapter;
                if (adapter7 == null) {
                    adapter7 = this.gson.getAdapter(Boolean.class);
                    this.boolean__adapter = adapter7;
                }
                adapter7.write(jsonWriter, shieldSpriteAttribute.visible());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_ShieldSpriteAttribute(@Nullable Map<String, SerializableJsonElement> map, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, @Nullable List<Double> list, Boolean bool) {
        new ShieldSpriteAttribute(map, num, num2, num3, num4, num5, list, bool) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_ShieldSpriteAttribute
            private final Integer height;
            private final Integer pixelRatio;
            private final List<Double> placeholder;
            private final Map<String, SerializableJsonElement> unrecognized;
            private final Boolean visible;
            private final Integer width;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            private final Integer f44961x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            private final Integer f44962y;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_ShieldSpriteAttribute$Builder */
            static class Builder extends ShieldSpriteAttribute.Builder {
                private Integer height;
                private Integer pixelRatio;
                private List<Double> placeholder;
                private Map<String, SerializableJsonElement> unrecognized;
                private Boolean visible;
                private Integer width;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                private Integer f44963x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                private Integer f44964y;

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute build() {
                    String str = "";
                    if (this.width == null) {
                        str = " width";
                    }
                    if (this.height == null) {
                        str = str + " height";
                    }
                    if (this.f44963x == null) {
                        str = str + " x";
                    }
                    if (this.f44964y == null) {
                        str = str + " y";
                    }
                    if (this.pixelRatio == null) {
                        str = str + " pixelRatio";
                    }
                    if (this.visible == null) {
                        str = str + " visible";
                    }
                    if (str.isEmpty()) {
                        return new AutoValue_ShieldSpriteAttribute(this.unrecognized, this.width, this.height, this.f44963x, this.f44964y, this.pixelRatio, this.placeholder, this.visible);
                    }
                    throw new IllegalStateException("Missing required properties:" + str);
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder height(Integer num) {
                    if (num == null) {
                        throw new NullPointerException("Null height");
                    }
                    this.height = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder pixelRatio(Integer num) {
                    if (num == null) {
                        throw new NullPointerException("Null pixelRatio");
                    }
                    this.pixelRatio = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder placeholder(@Nullable List<Double> list) {
                    this.placeholder = list;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder visible(Boolean bool) {
                    if (bool == null) {
                        throw new NullPointerException("Null visible");
                    }
                    this.visible = bool;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder width(Integer num) {
                    if (num == null) {
                        throw new NullPointerException("Null width");
                    }
                    this.width = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder x(Integer num) {
                    if (num == null) {
                        throw new NullPointerException("Null x");
                    }
                    this.f44963x = num;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute.Builder
                public ShieldSpriteAttribute.Builder y(Integer num) {
                    if (num == null) {
                        throw new NullPointerException("Null y");
                    }
                    this.f44964y = num;
                    return this;
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                ShieldSpriteAttribute.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(ShieldSpriteAttribute shieldSpriteAttribute) {
                    this.unrecognized = shieldSpriteAttribute.unrecognized();
                    this.width = shieldSpriteAttribute.width();
                    this.height = shieldSpriteAttribute.height();
                    this.f44963x = shieldSpriteAttribute.x();
                    this.f44964y = shieldSpriteAttribute.y();
                    this.pixelRatio = shieldSpriteAttribute.pixelRatio();
                    this.placeholder = shieldSpriteAttribute.placeholder();
                    this.visible = shieldSpriteAttribute.visible();
                }
            }

            {
                this.unrecognized = map;
                if (num == null) {
                    throw new NullPointerException("Null width");
                }
                this.width = num;
                if (num2 == null) {
                    throw new NullPointerException("Null height");
                }
                this.height = num2;
                if (num3 == null) {
                    throw new NullPointerException("Null x");
                }
                this.f44961x = num3;
                if (num4 == null) {
                    throw new NullPointerException("Null y");
                }
                this.f44962y = num4;
                if (num5 == null) {
                    throw new NullPointerException("Null pixelRatio");
                }
                this.pixelRatio = num5;
                this.placeholder = list;
                if (bool == null) {
                    throw new NullPointerException("Null visible");
                }
                this.visible = bool;
            }

            public boolean equals(Object obj) {
                List<Double> list2;
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof ShieldSpriteAttribute)) {
                    return false;
                }
                ShieldSpriteAttribute shieldSpriteAttribute = (ShieldSpriteAttribute) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(shieldSpriteAttribute.unrecognized()) : shieldSpriteAttribute.unrecognized() == null) {
                    if (this.width.equals(shieldSpriteAttribute.width()) && this.height.equals(shieldSpriteAttribute.height()) && this.f44961x.equals(shieldSpriteAttribute.x()) && this.f44962y.equals(shieldSpriteAttribute.y()) && this.pixelRatio.equals(shieldSpriteAttribute.pixelRatio()) && ((list2 = this.placeholder) != null ? list2.equals(shieldSpriteAttribute.placeholder()) : shieldSpriteAttribute.placeholder() == null) && this.visible.equals(shieldSpriteAttribute.visible())) {
                        return true;
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((((((((((((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003) ^ this.width.hashCode()) * 1000003) ^ this.height.hashCode()) * 1000003) ^ this.f44961x.hashCode()) * 1000003) ^ this.f44962y.hashCode()) * 1000003) ^ this.pixelRatio.hashCode()) * 1000003;
                List<Double> list2 = this.placeholder;
                return ((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.visible.hashCode();
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Integer height() {
                return this.height;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Integer pixelRatio() {
                return this.pixelRatio;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @Nullable
            public List<Double> placeholder() {
                return this.placeholder;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            public ShieldSpriteAttribute.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "ShieldSpriteAttribute{unrecognized=" + this.unrecognized + ", width=" + this.width + ", height=" + this.height + ", x=" + this.f44961x + ", y=" + this.f44962y + ", pixelRatio=" + this.pixelRatio + ", placeholder=" + this.placeholder + ", visible=" + this.visible + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Boolean visible() {
                return this.visible;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Integer width() {
                return this.width;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Integer x() {
                return this.f44961x;
            }

            @Override // com.mapbox.api.directions.v5.models.ShieldSpriteAttribute
            @NonNull
            public Integer y() {
                return this.f44962y;
            }
        };
    }
}
