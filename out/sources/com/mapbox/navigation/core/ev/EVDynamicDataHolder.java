package com.mapbox.navigation.core.ev;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\bJ(\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\bH\u0002J<\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0002J\u001a\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bJ\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u0005*\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/ev/EVDynamicDataHolder;", "", "()V", "currentData", "", "", "evRefreshKeys", "", "", "initialData", "Lcom/google/gson/JsonElement;", "extractEvRefreshData", "unrecognizedProperties", "mergeEvData", "latestUpdate", "updateData", "", "data", "asStringOrNull", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EVDynamicDataHolder {

    @NotNull
    private final Map<String, String> currentData = new LinkedHashMap();

    @NotNull
    private final Set<String> evRefreshKeys = x.h("energy_consumption_curve", "ev_initial_charge", "auxiliary_consumption", "ev_pre_conditioning_time");

    private final String asStringOrNull(JsonElement jsonElement) {
        try {
            return jsonElement.getAsString();
        } catch (Throwable unused) {
            return null;
        }
    }

    private final Map<String, String> extractEvRefreshData(Map<String, ? extends JsonElement> unrecognizedProperties) {
        String strAsStringOrNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : this.evRefreshKeys) {
            JsonElement jsonElement = unrecognizedProperties.get(str);
            if (jsonElement != null && (strAsStringOrNull = asStringOrNull(jsonElement)) != null) {
                linkedHashMap.put(str, strAsStringOrNull);
            }
        }
        return linkedHashMap;
    }

    private final Map<String, String> mergeEvData(Map<String, ? extends JsonElement> initialData, Map<String, String> latestUpdate) {
        HashMap map = new HashMap(latestUpdate);
        for (Map.Entry<String, String> entry : extractEvRefreshData(initialData).entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!map.keySet().contains(key)) {
                map.put(key, value);
            }
        }
        return map;
    }

    @NotNull
    public final synchronized Map<String, String> currentData(@NotNull Map<String, ? extends JsonElement> initialData) {
        Intrinsics.j(initialData, "initialData");
        return mergeEvData(initialData, new HashMap(this.currentData));
    }

    public final synchronized void updateData(@NotNull Map<String, String> data) {
        Intrinsics.j(data, "data");
        this.currentData.putAll(data);
    }
}
