package com.mapbox.api.directions.v5.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.mapbox.api.directions.v5.DirectionsAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.PointAsCoordinatesTypeAdapter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class DirectionsResponse extends DirectionsJsonObject {

    @AutoValue.Builder
    public static abstract class Builder extends DirectionsJsonObject.Builder<Builder> {
        abstract DirectionsResponse autoBuild();

        public DirectionsResponse build() {
            ArrayList arrayList = new ArrayList(routes().size());
            for (int i7 = 0; i7 < routes().size(); i7++) {
                arrayList.add(i7, routes().get(i7).toBuilder().routeIndex(String.valueOf(i7)).requestUuid(uuid()).build());
            }
            routes(arrayList);
            return autoBuild();
        }

        public abstract Builder code(@NonNull String str);

        public abstract Builder message(@Nullable String str);

        public abstract Builder metadata(@Nullable Metadata metadata);

        public abstract Builder routes(@NonNull List<DirectionsRoute> list);

        @NonNull
        abstract List<DirectionsRoute> routes();

        public abstract Builder uuid(@Nullable String str);

        @Nullable
        abstract String uuid();

        public abstract Builder waypoints(@Nullable List<DirectionsWaypoint> list);
    }

    @NonNull
    public static Builder builder() {
        return new C$AutoValue_DirectionsResponse.Builder();
    }

    @NonNull
    private static Gson createGson() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapterFactory(DirectionsAdapterFactory.create());
        gsonBuilder.registerTypeAdapter(Point.class, new PointAsCoordinatesTypeAdapter());
        return gsonBuilder.create();
    }

    public static DirectionsResponse fromJson(@NonNull String str) {
        return ((DirectionsResponse) createGson().fromJson(str, DirectionsResponse.class)).toBuilder().build();
    }

    public static TypeAdapter<DirectionsResponse> typeAdapter(Gson gson) {
        return new AutoValue_DirectionsResponse.GsonTypeAdapter(gson);
    }

    @NonNull
    public abstract String code();

    @Nullable
    public abstract String message();

    @Nullable
    public abstract Metadata metadata();

    @NonNull
    public abstract List<DirectionsRoute> routes();

    public abstract Builder toBuilder();

    @NonNull
    public DirectionsResponse updateWithRequestData(@NonNull RouteOptions routeOptions) {
        ArrayList arrayList = new ArrayList();
        Iterator<DirectionsRoute> it = routes().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toBuilder().routeOptions(routeOptions).build());
        }
        return toBuilder().routes(arrayList).build();
    }

    @Nullable
    public abstract String uuid();

    @Nullable
    public abstract List<DirectionsWaypoint> waypoints();

    public static DirectionsResponse fromJson(@NonNull Reader reader) {
        return ((DirectionsResponse) createGson().fromJson(reader, DirectionsResponse.class)).toBuilder().build();
    }

    @Deprecated
    public static DirectionsResponse fromJson(@NonNull String str, @Nullable RouteOptions routeOptions, @Nullable String str2) {
        DirectionsResponse directionsResponseUpdateWithRequestData = (DirectionsResponse) createGson().fromJson(str, DirectionsResponse.class);
        if (routeOptions != null) {
            directionsResponseUpdateWithRequestData = directionsResponseUpdateWithRequestData.updateWithRequestData(routeOptions);
        }
        return directionsResponseUpdateWithRequestData.toBuilder().uuid(str2).build();
    }

    public static DirectionsResponse fromJson(@NonNull String str, @NonNull RouteOptions routeOptions) {
        return ((DirectionsResponse) createGson().fromJson(str, DirectionsResponse.class)).updateWithRequestData(routeOptions);
    }

    public static DirectionsResponse fromJson(@NonNull Reader reader, @NonNull RouteOptions routeOptions) {
        return ((DirectionsResponse) createGson().fromJson(reader, DirectionsResponse.class)).updateWithRequestData(routeOptions);
    }
}
