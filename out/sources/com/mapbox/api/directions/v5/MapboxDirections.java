package com.mapbox.api.directions.v5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.auto.value.AutoValue;
import com.google.gson.GsonBuilder;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.core.MapboxService;
import com.mapbox.core.utils.ApiCallHelper;
import java.io.IOException;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class MapboxDirections extends MapboxService<DirectionsResponse, DirectionsService> {

    @AutoValue.Builder
    public static abstract class Builder {
        @NonNull
        public abstract Builder accessToken(@NonNull String str);

        public abstract MapboxDirections build();

        public abstract Builder clientAppName(@Nullable String str);

        public abstract Builder eventListener(@Nullable EventListener eventListener);

        public abstract Builder interceptor(@Nullable Interceptor interceptor);

        public abstract Builder networkInterceptor(@Nullable Interceptor interceptor);

        @NonNull
        public abstract Builder routeOptions(@NonNull RouteOptions routeOptions);

        public abstract Builder usePostMethod(@Nullable Boolean bool);
    }

    protected MapboxDirections() {
        super(DirectionsService.class);
    }

    public static Builder builder() {
        return new AutoValue_MapboxDirections.Builder();
    }

    private Call<DirectionsResponse> callForUrlLength() {
        Call<DirectionsResponse> call = get();
        return call.request().url().getUrl().length() < 8192 ? call : post();
    }

    private Call<DirectionsResponse> get() {
        return getService().getCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), routeOptions().user(), routeOptions().profile(), routeOptions().coordinates(), accessToken(), routeOptions().alternatives(), routeOptions().geometries(), routeOptions().overview(), routeOptions().radiuses(), routeOptions().steps(), routeOptions().bearings(), routeOptions().avoidManeuverRadius(), routeOptions().layers(), routeOptions().continueStraight(), routeOptions().annotations(), routeOptions().language(), routeOptions().roundaboutExits(), routeOptions().voiceInstructions(), routeOptions().bannerInstructions(), routeOptions().voiceUnits(), routeOptions().exclude(), routeOptions().include(), routeOptions().approaches(), routeOptions().waypointIndices(), routeOptions().waypointNames(), routeOptions().waypointTargets(), routeOptions().enableRefresh(), routeOptions().walkingSpeed(), routeOptions().walkwayBias(), routeOptions().alleyBias(), routeOptions().snappingIncludeClosures(), routeOptions().snappingIncludeStaticClosures(), routeOptions().arriveBy(), routeOptions().departAt(), routeOptions().maxHeight(), routeOptions().maxWidth(), routeOptions().maxWeight(), routeOptions().computeTollCost(), routeOptions().waypointsPerRoute(), routeOptions().metadata(), routeOptions().paymentMethods(), routeOptions().suppressVoiceInstructionLocalNames());
    }

    private Call<DirectionsResponse> post() {
        return getService().postCall(ApiCallHelper.getHeaderUserAgent(clientAppName()), routeOptions().user(), routeOptions().profile(), routeOptions().coordinates(), accessToken(), routeOptions().alternatives(), routeOptions().geometries(), routeOptions().overview(), routeOptions().radiuses(), routeOptions().steps(), routeOptions().bearings(), routeOptions().avoidManeuverRadius(), routeOptions().layers(), routeOptions().continueStraight(), routeOptions().annotations(), routeOptions().language(), routeOptions().roundaboutExits(), routeOptions().voiceInstructions(), routeOptions().bannerInstructions(), routeOptions().voiceUnits(), routeOptions().exclude(), routeOptions().include(), routeOptions().approaches(), routeOptions().waypointIndices(), routeOptions().waypointNames(), routeOptions().waypointTargets(), routeOptions().enableRefresh(), routeOptions().walkingSpeed(), routeOptions().walkwayBias(), routeOptions().alleyBias(), routeOptions().snappingIncludeClosures(), routeOptions().snappingIncludeStaticClosures(), routeOptions().arriveBy(), routeOptions().departAt(), routeOptions().maxHeight(), routeOptions().maxWidth(), routeOptions().maxWeight(), routeOptions().computeTollCost(), routeOptions().waypointsPerRoute(), routeOptions().metadata(), routeOptions().paymentMethods(), routeOptions().suppressVoiceInstructionLocalNames());
    }

    @NonNull
    abstract String accessToken();

    @Override // com.mapbox.core.MapboxService
    protected String baseUrl() {
        return routeOptions().baseUrl();
    }

    @Nullable
    abstract String clientAppName();

    @Override // com.mapbox.core.MapboxService
    public void enqueueCall(final Callback<DirectionsResponse> callback) {
        getCall().enqueue(new Callback<DirectionsResponse>() { // from class: com.mapbox.api.directions.v5.MapboxDirections.1
            @Override // retrofit2.Callback
            public void onFailure(@NonNull Call<DirectionsResponse> call, @NonNull Throwable th) {
                callback.onFailure(call, th);
            }

            @Override // retrofit2.Callback
            public void onResponse(@NonNull Call<DirectionsResponse> call, @NonNull Response<DirectionsResponse> response) {
                callback.onResponse(call, DirectionsResponseFactory.generate(MapboxDirections.this.routeOptions(), response));
            }
        });
    }

    @Nullable
    abstract EventListener eventListener();

    @Override // com.mapbox.core.MapboxService
    public Response<DirectionsResponse> executeCall() throws IOException {
        return DirectionsResponseFactory.generate(routeOptions(), super.executeCall());
    }

    @Override // com.mapbox.core.MapboxService
    protected GsonBuilder getGsonBuilder() {
        return super.getGsonBuilder().registerTypeAdapterFactory(DirectionsAdapterFactory.create());
    }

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
                EventListener eventListener = eventListener();
                if (eventListener != null) {
                    builder.eventListener(eventListener);
                }
                this.okHttpClient = builder.build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.okHttpClient;
    }

    @Override // com.mapbox.core.MapboxService
    protected Call<DirectionsResponse> initializeCall() {
        if (usePostMethod() == null) {
            return callForUrlLength();
        }
        return usePostMethod().booleanValue() ? post() : get();
    }

    @Nullable
    abstract Interceptor interceptor();

    @Nullable
    abstract Interceptor networkInterceptor();

    @NonNull
    abstract RouteOptions routeOptions();

    public abstract Builder toBuilder();

    @Nullable
    abstract Boolean usePostMethod();
}
