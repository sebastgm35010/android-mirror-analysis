package com.mapbox.api.routetiles.v1.versions;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.routetiles.v1.versions.models.RouteTileVersionsAdapterFactory;
import com.mapbox.api.routetiles.v1.versions.models.RouteTileVersionsResponse;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxRouteTileVersions extends MapboxService<RouteTileVersionsResponse, RouteTileVersionsService> {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder accessToken(@NonNull String str);

        abstract MapboxRouteTileVersions autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public MapboxRouteTileVersions build() {
            MapboxRouteTileVersions mapboxRouteTileVersionsAutoBuild = autoBuild();
            if (MapboxUtils.isAccessTokenValid(mapboxRouteTileVersionsAutoBuild.accessToken())) {
                return mapboxRouteTileVersionsAutoBuild;
            }
            throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
        }

        public abstract Builder clientAppName(@NonNull String str);
    }

    protected MapboxRouteTileVersions() {
        super(RouteTileVersionsService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxRouteTileVersions.Builder().baseUrl("https://api.mapbox.com");
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    protected abstract String baseUrl();

    @Nullable
    abstract String clientAppName();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(RouteTileVersionsAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<RouteTileVersionsResponse> initializeCall() {
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), accessToken());
    }

    public abstract Builder toBuilder();
}
