package com.mapbox.api.directions.v5.utils;

import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class UnrecognizedPropertiesUtils {
    @Nullable
    public static Map<String, JsonElement> fromSerializableProperties(@Nullable Map<String, SerializableJsonElement> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            map2.put(str, map.get(str).getElement());
        }
        return map2;
    }

    @Nullable
    public static Map<String, SerializableJsonElement> toSerializableProperties(@Nullable Map<String, JsonElement> map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, JsonElement> entry : map.entrySet()) {
            map2.put(entry.getKey(), new SerializableJsonElement(entry.getValue()));
        }
        return map2;
    }
}
