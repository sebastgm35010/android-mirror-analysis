package com.mapbox.api.matrix.v1;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.mapbox.api.geocoding.v5.models.CarmenContext;
import com.mapbox.api.geocoding.v5.models.CarmenFeature;
import com.mapbox.api.geocoding.v5.models.GeocodingResponse;
import com.mapbox.api.geocoding.v5.models.RoutablePoint;
import com.mapbox.api.geocoding.v5.models.RoutablePoints;
import com.mapbox.api.geocoding.v6.V6ForwardGeocodingRequestOptions;
import com.mapbox.api.geocoding.v6.V6ReverseGeocodingRequestOptions;
import com.mapbox.api.geocoding.v6.models.V6BatchResponse;
import com.mapbox.api.geocoding.v6.models.V6Context;
import com.mapbox.api.geocoding.v6.models.V6ContextAddress;
import com.mapbox.api.geocoding.v6.models.V6ContextElement;
import com.mapbox.api.geocoding.v6.models.V6Coordinates;
import com.mapbox.api.geocoding.v6.models.V6Feature;
import com.mapbox.api.geocoding.v6.models.V6MatchCode;
import com.mapbox.api.geocoding.v6.models.V6Properties;
import com.mapbox.api.geocoding.v6.models.V6Response;
import com.mapbox.api.geocoding.v6.models.V6RoutablePoint;
import com.mapbox.api.matching.v5.models.MapMatchingError;
import com.mapbox.api.matching.v5.models.MapMatchingMatching;
import com.mapbox.api.matching.v5.models.MapMatchingResponse;
import com.mapbox.api.matching.v5.models.MapMatchingTracepoint;
import com.mapbox.api.matrix.v1.models.MatrixResponse;
import com.mapbox.api.optimization.v1.models.OptimizationResponse;
import com.mapbox.api.optimization.v1.models.OptimizationWaypoint;
import com.mapbox.api.routetiles.v1.versions.models.RouteTileVersionsResponse;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValueGson_MatrixAdapterFactory extends MatrixAdapterFactory {
    AutoValueGson_MatrixAdapterFactory() {
    }

    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (CarmenContext.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) CarmenContext.typeAdapter(gson);
        }
        if (CarmenFeature.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) CarmenFeature.typeAdapter(gson);
        }
        if (GeocodingResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) GeocodingResponse.typeAdapter(gson);
        }
        if (RoutablePoint.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) RoutablePoint.typeAdapter(gson);
        }
        if (RoutablePoints.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) RoutablePoints.typeAdapter(gson);
        }
        if (V6ForwardGeocodingRequestOptions.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6ForwardGeocodingRequestOptions.typeAdapter(gson);
        }
        if (V6ReverseGeocodingRequestOptions.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6ReverseGeocodingRequestOptions.typeAdapter(gson);
        }
        if (V6BatchResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6BatchResponse.typeAdapter(gson);
        }
        if (V6Context.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6Context.typeAdapter(gson);
        }
        if (V6ContextAddress.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6ContextAddress.typeAdapter(gson);
        }
        if (V6ContextElement.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6ContextElement.typeAdapter(gson);
        }
        if (V6Coordinates.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6Coordinates.typeAdapter(gson);
        }
        if (V6Feature.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6Feature.typeAdapter(gson);
        }
        if (V6MatchCode.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6MatchCode.typeAdapter(gson);
        }
        if (V6Properties.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6Properties.typeAdapter(gson);
        }
        if (V6Response.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6Response.typeAdapter(gson);
        }
        if (V6RoutablePoint.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) V6RoutablePoint.typeAdapter(gson);
        }
        if (MapMatchingError.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) MapMatchingError.typeAdapter(gson);
        }
        if (MapMatchingMatching.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) MapMatchingMatching.typeAdapter(gson);
        }
        if (MapMatchingResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) MapMatchingResponse.typeAdapter(gson);
        }
        if (MapMatchingTracepoint.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) MapMatchingTracepoint.typeAdapter(gson);
        }
        if (MatrixResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) MatrixResponse.typeAdapter(gson);
        }
        if (OptimizationResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) OptimizationResponse.typeAdapter(gson);
        }
        if (OptimizationWaypoint.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) OptimizationWaypoint.typeAdapter(gson);
        }
        if (RouteTileVersionsResponse.class.isAssignableFrom(rawType)) {
            return (TypeAdapter<T>) RouteTileVersionsResponse.typeAdapter(gson);
        }
        return null;
    }
}
