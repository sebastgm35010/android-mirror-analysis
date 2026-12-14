package com.mapbox.api.geocoding.v6.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import java.io.Serializable;
import java.util.List;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class V6Coordinates implements Serializable {
    public static TypeAdapter<V6Coordinates> typeAdapter(Gson gson) {
        return new AutoValue_V6Coordinates.GsonTypeAdapter(gson);
    }

    @Nullable
    @SerializedName(LiveTrackingClientSettings.ACCURACY)
    public abstract String accuracy();

    @NonNull
    @SerializedName(EasyDriveProp.LAT)
    public abstract Double latitude();

    @NonNull
    @SerializedName(EasyDriveProp.LIT)
    public abstract Double longitude();

    @NonNull
    public Point point() {
        return Point.fromLngLat(longitude().doubleValue(), latitude().doubleValue());
    }

    @Nullable
    @SerializedName("routable_points")
    public abstract List<V6RoutablePoint> routablePoints();
}
