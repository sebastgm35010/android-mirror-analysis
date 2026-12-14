package com.mapbox.api.directions.v5.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.mapbox.api.directions.v5.utils.ParseUtils;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class IntersectionLanesTypeAdapter extends TypeAdapter<IntersectionLanes> {
    private final TypeAdapter<IntersectionLanes> defaultAdapter;

    IntersectionLanesTypeAdapter(TypeAdapter<IntersectionLanes> typeAdapter) {
        this.defaultAdapter = typeAdapter;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public IntersectionLanes read2(JsonReader jsonReader) throws IOException {
        LinkedHashMap linkedHashMap = null;
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        JsonObject asJsonObject = JsonParser.parseReader(jsonReader).getAsJsonObject();
        IntersectionLanes.Builder builder = IntersectionLanes.builder();
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!value.isJsonNull()) {
                key.hashCode();
                switch (key) {
                    case "payment_methods":
                        builder.paymentMethods(ParseUtils.parseAndInternJsonStringArray(value.getAsJsonArray()));
                        break;
                    case "active":
                        builder.active(Boolean.valueOf(value.getAsBoolean()));
                        break;
                    case "indications":
                        builder.indications(ParseUtils.parseAndInternJsonStringArray(value.getAsJsonArray()));
                        break;
                    case "valid":
                        builder.valid(Boolean.valueOf(value.getAsBoolean()));
                        break;
                    case "valid_indication":
                        builder.validIndication(value.getAsString().intern());
                        break;
                    default:
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        linkedHashMap.put(key, value);
                        break;
                }
            }
        }
        return builder.unrecognizedJsonProperties(linkedHashMap).build();
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, IntersectionLanes intersectionLanes) throws IOException {
        this.defaultAdapter.write(jsonWriter, intersectionLanes);
    }
}
