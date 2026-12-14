package com.mapbox.api.routetiles.v1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.mapbox.core.MapboxService;
import com.mapbox.core.exceptions.ServicesException;
import com.mapbox.core.utils.ApiCallHelper;
import com.mapbox.core.utils.MapboxUtils;
import com.mapbox.geojson.BoundingBox;
import java.util.Locale;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxRouteTiles extends MapboxService<ResponseBody, RouteTilesService> {

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract Builder accessToken(@NonNull String str);

        abstract MapboxRouteTiles autoBuild();

        public abstract Builder baseUrl(@NonNull String str);

        public abstract Builder boundingBox(@NonNull BoundingBox boundingBox);

        public MapboxRouteTiles build() {
            MapboxRouteTiles mapboxRouteTilesAutoBuild = autoBuild();
            if (MapboxUtils.isAccessTokenValid(mapboxRouteTilesAutoBuild.accessToken())) {
                return mapboxRouteTilesAutoBuild;
            }
            throw new ServicesException("Using Mapbox Services requires setting a valid access token.");
        }

        public abstract Builder clientAppName(@NonNull String str);

        public abstract Builder interceptor(Interceptor interceptor);

        public abstract Builder networkInterceptor(Interceptor interceptor);

        public abstract Builder version(@NonNull String str);
    }

    protected MapboxRouteTiles() {
        super(RouteTilesService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxRouteTiles.Builder().baseUrl("https://api.mapbox.com");
    }

    private String formatBoundingBox(BoundingBox boundingBox) {
        return String.format(Locale.US, "%f,%f;%f,%f", Double.valueOf(boundingBox.west()), Double.valueOf(boundingBox.south()), Double.valueOf(boundingBox.east()), Double.valueOf(boundingBox.north()));
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    protected abstract String baseUrl();

    @NonNull
    abstract BoundingBox boundingBox();

    @Nullable
    abstract String clientAppName();

    @Override // com.mapbox.core.MapboxService
    protected synchronized OkHttpClient getOkHttpClient() {
        try {
            if (this.okHttpClient == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                if (isEnableDebug()) {
                    HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
                    httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
                    builder.addInterceptor(httpLoggingInterceptor);
                }
                Interceptor interceptor = interceptor();
                if (interceptor != null) {
                    builder.addInterceptor(interceptor);
                }
                Interceptor interceptorNetworkInterceptor = networkInterceptor();
                if (interceptorNetworkInterceptor != null) {
                    builder.addNetworkInterceptor(interceptorNetworkInterceptor);
                }
                this.okHttpClient = builder.build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.okHttpClient;
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<ResponseBody> initializeCall() {
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), formatBoundingBox(boundingBox()), version(), accessToken());
    }

    @Nullable
    abstract Interceptor interceptor();

    @Nullable
    abstract Interceptor networkInterceptor();

    public abstract Builder toBuilder();

    @NonNull
    abstract String version();
}
