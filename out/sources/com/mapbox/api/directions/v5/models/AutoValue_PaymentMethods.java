package com.mapbox.api.directions.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_PaymentMethods extends C$AutoValue_PaymentMethods {

    static final class GsonTypeAdapter extends TypeAdapter<PaymentMethods> {
        private volatile TypeAdapter<CostPerVehicleSize> costPerVehicleSize_adapter;
        private final Gson gson;
        private volatile TypeAdapter<Map<String, SerializableJsonElement>> map__string_serializableJsonElement_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(PaymentMethods)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public PaymentMethods read2(JsonReader jsonReader) throws IOException {
            LinkedHashMap linkedHashMap = null;
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            PaymentMethods.Builder builder = PaymentMethods.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (DirectionsCriteria.PAYMENT_METHOD_ETC.equals(strNextName)) {
                        TypeAdapter<CostPerVehicleSize> adapter = this.costPerVehicleSize_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(CostPerVehicleSize.class);
                            this.costPerVehicleSize_adapter = adapter;
                        }
                        builder.etc(adapter.read2(jsonReader));
                    } else if (DirectionsCriteria.PAYMENT_METHOD_CASH.equals(strNextName)) {
                        TypeAdapter<CostPerVehicleSize> adapter2 = this.costPerVehicleSize_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(CostPerVehicleSize.class);
                            this.costPerVehicleSize_adapter = adapter2;
                        }
                        builder.cash(adapter2.read2(jsonReader));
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
        public void write(JsonWriter jsonWriter, PaymentMethods paymentMethods) throws IOException {
            if (paymentMethods == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            if (paymentMethods.unrecognized() != null) {
                for (Map.Entry<String, SerializableJsonElement> entry : paymentMethods.unrecognized().entrySet()) {
                    jsonWriter.name(entry.getKey());
                    JsonElement element = entry.getValue().getElement();
                    this.gson.getAdapter(element.getClass()).write(jsonWriter, element);
                }
            }
            jsonWriter.name(DirectionsCriteria.PAYMENT_METHOD_ETC);
            if (paymentMethods.etc() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<CostPerVehicleSize> adapter = this.costPerVehicleSize_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(CostPerVehicleSize.class);
                    this.costPerVehicleSize_adapter = adapter;
                }
                adapter.write(jsonWriter, paymentMethods.etc());
            }
            jsonWriter.name(DirectionsCriteria.PAYMENT_METHOD_CASH);
            if (paymentMethods.cash() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<CostPerVehicleSize> adapter2 = this.costPerVehicleSize_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(CostPerVehicleSize.class);
                    this.costPerVehicleSize_adapter = adapter2;
                }
                adapter2.write(jsonWriter, paymentMethods.cash());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_PaymentMethods(@Nullable Map<String, SerializableJsonElement> map, @Nullable CostPerVehicleSize costPerVehicleSize, @Nullable CostPerVehicleSize costPerVehicleSize2) {
        new PaymentMethods(map, costPerVehicleSize, costPerVehicleSize2) { // from class: com.mapbox.api.directions.v5.models.$AutoValue_PaymentMethods
            private final CostPerVehicleSize cash;
            private final CostPerVehicleSize etc;
            private final Map<String, SerializableJsonElement> unrecognized;

            /* JADX INFO: renamed from: com.mapbox.api.directions.v5.models.$AutoValue_PaymentMethods$Builder */
            static class Builder extends PaymentMethods.Builder {
                private CostPerVehicleSize cash;
                private CostPerVehicleSize etc;
                private Map<String, SerializableJsonElement> unrecognized;

                @Override // com.mapbox.api.directions.v5.models.PaymentMethods.Builder
                public PaymentMethods build() {
                    return new AutoValue_PaymentMethods(this.unrecognized, this.etc, this.cash);
                }

                @Override // com.mapbox.api.directions.v5.models.PaymentMethods.Builder
                public PaymentMethods.Builder cash(@Nullable CostPerVehicleSize costPerVehicleSize) {
                    this.cash = costPerVehicleSize;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.PaymentMethods.Builder
                public PaymentMethods.Builder etc(@Nullable CostPerVehicleSize costPerVehicleSize) {
                    this.etc = costPerVehicleSize;
                    return this;
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                /* bridge */ /* synthetic */ DirectionsJsonObject.Builder unrecognized(@Nullable Map map) {
                    return unrecognized((Map<String, SerializableJsonElement>) map);
                }

                Builder() {
                }

                @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject.Builder
                PaymentMethods.Builder unrecognized(@Nullable Map<String, SerializableJsonElement> map) {
                    this.unrecognized = map;
                    return this;
                }

                private Builder(PaymentMethods paymentMethods) {
                    this.unrecognized = paymentMethods.unrecognized();
                    this.etc = paymentMethods.etc();
                    this.cash = paymentMethods.cash();
                }
            }

            {
                this.unrecognized = map;
                this.etc = costPerVehicleSize;
                this.cash = costPerVehicleSize2;
            }

            @Override // com.mapbox.api.directions.v5.models.PaymentMethods
            @Nullable
            public CostPerVehicleSize cash() {
                return this.cash;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof PaymentMethods)) {
                    return false;
                }
                PaymentMethods paymentMethods = (PaymentMethods) obj;
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                if (map2 != null ? map2.equals(paymentMethods.unrecognized()) : paymentMethods.unrecognized() == null) {
                    CostPerVehicleSize costPerVehicleSize3 = this.etc;
                    if (costPerVehicleSize3 != null ? costPerVehicleSize3.equals(paymentMethods.etc()) : paymentMethods.etc() == null) {
                        CostPerVehicleSize costPerVehicleSize4 = this.cash;
                        if (costPerVehicleSize4 == null) {
                            if (paymentMethods.cash() == null) {
                                return true;
                            }
                        } else if (costPerVehicleSize4.equals(paymentMethods.cash())) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // com.mapbox.api.directions.v5.models.PaymentMethods
            @Nullable
            public CostPerVehicleSize etc() {
                return this.etc;
            }

            public int hashCode() {
                Map<String, SerializableJsonElement> map2 = this.unrecognized;
                int iHashCode = ((map2 == null ? 0 : map2.hashCode()) ^ 1000003) * 1000003;
                CostPerVehicleSize costPerVehicleSize3 = this.etc;
                int iHashCode2 = (iHashCode ^ (costPerVehicleSize3 == null ? 0 : costPerVehicleSize3.hashCode())) * 1000003;
                CostPerVehicleSize costPerVehicleSize4 = this.cash;
                return iHashCode2 ^ (costPerVehicleSize4 != null ? costPerVehicleSize4.hashCode() : 0);
            }

            @Override // com.mapbox.api.directions.v5.models.PaymentMethods
            public PaymentMethods.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "PaymentMethods{unrecognized=" + this.unrecognized + ", etc=" + this.etc + ", cash=" + this.cash + "}";
            }

            @Override // com.mapbox.api.directions.v5.models.DirectionsJsonObject
            @Nullable
            Map<String, SerializableJsonElement> unrecognized() {
                return this.unrecognized;
            }
        };
    }
}
