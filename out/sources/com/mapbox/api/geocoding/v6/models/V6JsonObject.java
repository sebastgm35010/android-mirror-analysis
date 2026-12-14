package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.Nullable;
import com.google.gson.JsonElement;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class V6JsonObject implements Serializable {

    static abstract class BaseBuilder<T> {
        BaseBuilder() {
        }

        abstract T unrecognized(@Nullable Map<String, SerializableJsonElement> map);

        public T unrecognizedJsonProperties(@Nullable Map<String, JsonElement> map) {
            return unrecognized(Utils.toSerializableProperties(map));
        }
    }

    @Nullable
    public final Map<String, JsonElement> getUnrecognizedJsonProperties() {
        return Utils.fromSerializableProperties(unrecognized());
    }

    @Nullable
    abstract Map<String, SerializableJsonElement> unrecognized();
}
