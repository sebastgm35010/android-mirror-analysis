package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6RoutablePoint implements Serializable {
    public static TypeAdapter<V6RoutablePoint> typeAdapter(Gson gson) {
        return new AutoValue_V6RoutablePoint.GsonTypeAdapter(gson);
    }

    @NonNull
    @SerializedName(EasyDriveProp.LAT)
    public abstract Double latitude();

    @NonNull
    @SerializedName(EasyDriveProp.LIT)
    public abstract Double longitude();

    @Nullable
    @SerializedName("name")
    public abstract String name();

    @NonNull
    public Point point() {
        return Point.fromLngLat(longitude().doubleValue(), latitude().doubleValue());
    }
}
