package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_TollCost extends C$AutoValue_TollCost {

    static final class GsonTypeAdapter extends TypeAdapter<TollCost> {
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;
        private volatile TypeAdapter<PaymentMethods> paymentMethods_adapter;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(TollCost)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public TollCost read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            TollCost.Builder builder = TollCost.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("payment_methods")) {
                        TypeAdapter<PaymentMethods> adapter = this.paymentMethods_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(PaymentMethods.class);
                            this.paymentMethods_adapter = adapter;
                        }
                        builder.paymentMethods(adapter.read2(jsonReader));
                    } else if ("currency".equals(strNextName)) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.currency(adapter2.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, TollCost tollCost) throws IOException {
            if (tollCost == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (tollCost.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : tollCost.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name("currency");
            if (tollCost.currency() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, tollCost.currency());
            }
            jsonWriter.name("payment_methods");
            if (tollCost.paymentMethods() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<PaymentMethods> adapter2 = this.paymentMethods_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(PaymentMethods.class);
                    this.paymentMethods_adapter = adapter2;
                }
                adapter2.write(jsonWriter, tollCost.paymentMethods());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_TollCost(@Nullable Map<String, SerializableJsonElement> map, @Nullable String str, @Nullable PaymentMethods paymentMethods) {
        new TollCost(map, str, paymentMethods) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_TollCost
            private final String currency;
            private final PaymentMethods paymentMethods;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_TollCost$Builder */
            static class Builder extends TollCost.Builder {
                private String currency;
                private PaymentMethods paymentMethods;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.TollCost.Builder
                public TollCost build() {
                    return new AutoValue_TollCost(this.unrecognized, this.currency, this.paymentMethods);
                }

                @Override // com.mapbox.api.directions.v5.models.TollCost.Builder
                public TollCost.Builder currency(@Nullable String str) {
                    this.currency = str;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.TollCost.Builder
                public TollCost.Builder paymentMethods(@Nullable PaymentMethods paymentMethods) {
                    this.paymentMethods = paymentMethods;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                TollCost.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(TollCost tollCost) {
                    this.unrecognized = tollCost.unrecognized();
                    this.currency = tollCost.currency();
                    this.paymentMethods = tollCost.paymentMethods();
                }
            }

            {
                this.unrecognized = map;
                this.currency = str;
                this.paymentMethods = paymentMethods;
            }

            @Override // com.mapbox.api.directions.v5.models.TollCost
            @Nullable
            public String currency() {
                return this.currency;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof TollCost)) {
                    return false;
                }
                TollCost tollCost = (TollCost) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(tollCost.unrecognized()) : tollCost.unrecognized() == null) {
                    String str2 = this.currency;
                    if (str2 != null ? str2.equals(tollCost.currency()) : tollCost.currency() == null) {
                        PaymentMethods paymentMethods2 = this.paymentMethods;
                        if (paymentMethods2 == null) {
                            if (tollCost.paymentMethods() == null) {
                                return true;
                            }
                        } else if (paymentMethods2.equals(tollCost.paymentMethods())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                String str2 = this.currency;
                int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
                PaymentMethods paymentMethods2 = this.paymentMethods;
                return iHashCode2 ^ (paymentMethods2 != null ? paymentMethods2.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.TollCost
            @Nullable
            @SerializedName("payment_methods")
            public PaymentMethods paymentMethods() {
                return this.paymentMethods;
            }

            @Override // com.mapbox.api.directions.v5.models.TollCost
            public TollCost.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "TollCost{unrecognized=" + this.unrecognized + ", currency=" + this.currency + ", paymentMethods=" + this.paymentMethods + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
