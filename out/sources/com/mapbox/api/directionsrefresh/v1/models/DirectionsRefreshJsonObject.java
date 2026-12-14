package com.mapbox.api.directionsrefresh.v1.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.api.directions.v5.utils.UnrecognizedPropertiesUtils;
import com.mapbox.api.directionsrefresh.v1.DirectionsRefreshAdapterFactory;
import com.mapbox.auto.value.gson.SerializableJsonElement;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.PointAsCoordinatesTypeAdapter;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DirectionsRefreshJsonObject implements Serializable {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static abstract class Builder<T extends Builder> {
        Builder() {
        }

        @NonNull
        abstract T unrecognized(@Nullable Map<String, SerializableJsonElement> map);

        @NonNull
        public T unrecognizedJsonProperties(@Nullable Map<String, JsonElement> map) {
            return (T) unrecognized(UnrecognizedPropertiesUtils.toSerializableProperties(map));
        }
    }

    @Nullable
    public final Map<String, JsonElement> getUnrecognizedJsonProperties() {
        return UnrecognizedPropertiesUtils.fromSerializableProperties(unrecognized());
    }

    public String toJson() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        gsonBuilder.registerTypeAdapter(Point.class, new PointAsCoordinatesTypeAdapter());
        gsonBuilder.registerTypeAdapterFactory(DirectionsRefreshAdapterFactory.create());
        return gsonBuilder.create().toJson(this);
    }

    @Nullable
    abstract Map<String, SerializableJsonElement> unrecognized();
}
