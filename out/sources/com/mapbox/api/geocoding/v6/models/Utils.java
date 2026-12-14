package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class Utils {
    Utils() {
    }

    @Nullable
    static Map<String, JsonElement> fromSerializableProperties(@Nullable Map<String, SerializableJsonElement> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, SerializableJsonElement> entry : map.entrySet()) {
            map2.put(entry.getKey(), entry.getValue().getElement());
        }
        return Collections.unmodifiableMap(map2);
    }

    @Nullable
    static Map<String, SerializableJsonElement> toSerializableProperties(@Nullable Map<String, JsonElement> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, JsonElement> entry : map.entrySet()) {
            map2.put(entry.getKey(), new SerializableJsonElement(entry.getValue()));
        }
        return Collections.unmodifiableMap(map2);
    }
}
