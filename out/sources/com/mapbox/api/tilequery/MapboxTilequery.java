package com.mapbox.api.tilequery;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.core.utils.TextUtils;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeometryAdapterFactory;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.gson.GeoJsonAdapterFactory;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxTilequery extends MapboxService<FeatureCollection, TilequeryService> {
    private Call<List<FeatureCollection>> batchCall;

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder accessToken(@NonNull String str);

        abstract MapboxTilequery autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public MapboxTilequery build() {
            MapboxTilequery mapboxTilequeryAutoBuild = autoBuild();
            if (!MapboxUtils.isAccessTokenValid(mapboxTilequeryAutoBuild.accessToken())) {
                throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
            }
            if (mapboxTilequeryAutoBuild.query().isEmpty()) {
                throw new ServicesException("A query with latitude and longitude values is required.");
            }
            return mapboxTilequeryAutoBuild;
        }

        public abstract Builder dedupe(@Nullable Boolean bool);

        public abstract Builder geometry(@Nullable @TilequeryCriteria.TilequeryGeometry String str);

        public abstract Builder layers(@Nullable String str);

        public abstract Builder limit(@Nullable Integer num);

        public Builder query(@NonNull Point point) {
            Locale locale = Locale.US;
            query(String.format(locale, "%s,%s", TextUtils.formatCoordinate(point.longitude()), TextUtils.formatCoordinate(point.latitude())));
            String.format(locale, "%s,%s", TextUtils.formatCoordinate(point.longitude()), TextUtils.formatCoordinate(point.latitude()));
            return this;
        }

        public abstract Builder query(@NonNull String str);

        public abstract Builder radius(@Nullable Integer num);

        public abstract Builder tilesetIds(String str);
    }

    protected MapboxTilequery() {
        super(TilequeryService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxTilequery.Builder().baseUrl("https://api.mapbox.com");
    }

    private Call<List<FeatureCollection>> getBatchCall() {
        Call<List<FeatureCollection>> call = this.batchCall;
        if (call != null) {
            return call;
        }
        Call<List<FeatureCollection>> batchCall = getService().getBatchCall(tilesetIds(), query(), accessToken(), radius(), limit(), dedupe(), geometry(), layers());
        this.batchCall = batchCall;
        return batchCall;
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    @NonNull
    protected abstract String baseUrl();

    public void cancelBatchCall() {
        getBatchCall().cancel();
    }

    public Call<List<FeatureCollection>> cloneBatchCall() {
        return getBatchCall().clone();
    }

    @Nullable
    abstract Boolean dedupe();

    public void enqueueBatchCall(Callback<List<FeatureCollection>> callback) {
        getBatchCall().enqueue(callback);
    }

    public Response<List<FeatureCollection>> executeBatchCall() throws IOException {
        return getBatchCall().execute();
    }

    @Nullable
    @TilequeryCriteria.TilequeryGeometry
    abstract String geometry();

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return new GsonBuilder().registerTypeAdapterFactory(GeoJsonAdapterFactory.create()).registerTypeAdapterFactory(GeometryAdapterFactory.create());
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<FeatureCollection> initializeCall() {
        return getService().getCall(tilesetIds(), query(), accessToken(), radius(), limit(), dedupe(), geometry(), layers());
    }

    @Nullable
    abstract String layers();

    @Nullable
    abstract Integer limit();

    @NonNull
    abstract String query();

    @Nullable
    abstract Integer radius();

    @NonNull
    abstract String tilesetIds();
}
