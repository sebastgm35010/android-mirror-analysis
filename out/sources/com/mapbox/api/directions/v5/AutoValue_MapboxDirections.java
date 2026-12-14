package com.mapbox.api.directions.v5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.api.directions.v5.models.RouteOptions;
import okhttp3.EventListener;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapboxDirections extends MapboxDirections {
    private final String accessToken;
    private final String clientAppName;
    private final EventListener eventListener;
    private final Interceptor interceptor;
    private final Interceptor networkInterceptor;
    private final RouteOptions routeOptions;
    private final Boolean usePostMethod;

    static final class Builder extends MapboxDirections.Builder {
        private String accessToken;
        private String clientAppName;
        private EventListener eventListener;
        private Interceptor interceptor;
        private Interceptor networkInterceptor;
        private RouteOptions routeOptions;
        private Boolean usePostMethod;

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder accessToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null accessToken");
            }
            this.accessToken = str;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections build() {
            String str = "";
            if (this.accessToken == null) {
                str = " accessToken";
            }
            if (this.routeOptions == null) {
                str = str + " routeOptions";
            }
            if (str.isEmpty()) {
                return new AutoValue_MapboxDirections(this.accessToken, this.routeOptions, this.clientAppName, this.interceptor, this.networkInterceptor, this.eventListener, this.usePostMethod);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder clientAppName(@Nullable String str) {
            this.clientAppName = str;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder eventListener(@Nullable EventListener eventListener) {
            this.eventListener = eventListener;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder interceptor(@Nullable Interceptor interceptor) {
            this.interceptor = interceptor;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder networkInterceptor(@Nullable Interceptor interceptor) {
            this.networkInterceptor = interceptor;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder routeOptions(RouteOptions routeOptions) {
            if (routeOptions == null) {
                throw new NullPointerException("Null routeOptions");
            }
            this.routeOptions = routeOptions;
            return this;
        }

        @Override // com.mapbox.api.directions.v5.MapboxDirections.Builder
        public MapboxDirections.Builder usePostMethod(@Nullable Boolean bool) {
            this.usePostMethod = bool;
            return this;
        }

        Builder() {
        }

        private Builder(MapboxDirections mapboxDirections) {
            this.accessToken = mapboxDirections.accessToken();
            this.routeOptions = mapboxDirections.routeOptions();
            this.clientAppName = mapboxDirections.clientAppName();
            this.interceptor = mapboxDirections.interceptor();
            this.networkInterceptor = mapboxDirections.networkInterceptor();
            this.eventListener = mapboxDirections.eventListener();
            this.usePostMethod = mapboxDirections.usePostMethod();
        }
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @NonNull
    String accessToken() {
        return this.accessToken;
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @Nullable
    String clientAppName() {
        return this.clientAppName;
    }

    public boolean equals(Object obj) {
        String str;
        Interceptor interceptor;
        Interceptor interceptor2;
        EventListener eventListener;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapboxDirections)) {
            return false;
        }
        MapboxDirections mapboxDirections = (MapboxDirections) obj;
        if (this.accessToken.equals(mapboxDirections.accessToken()) && this.routeOptions.equals(mapboxDirections.routeOptions()) && ((str = this.clientAppName) != null ? str.equals(mapboxDirections.clientAppName()) : mapboxDirections.clientAppName() == null) && ((interceptor = this.interceptor) != null ? interceptor.equals(mapboxDirections.interceptor()) : mapboxDirections.interceptor() == null) && ((interceptor2 = this.networkInterceptor) != null ? interceptor2.equals(mapboxDirections.networkInterceptor()) : mapboxDirections.networkInterceptor() == null) && ((eventListener = this.eventListener) != null ? eventListener.equals(mapboxDirections.eventListener()) : mapboxDirections.eventListener() == null)) {
            Boolean bool = this.usePostMethod;
            if (bool == null) {
                if (mapboxDirections.usePostMethod() == null) {
                    return true;
                }
            } else if (bool.equals(mapboxDirections.usePostMethod())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @Nullable
    EventListener eventListener() {
        return this.eventListener;
    }

    public int hashCode() {
        int iHashCode = (((this.accessToken.hashCode() ^ 1000003) * 1000003) ^ this.routeOptions.hashCode()) * 1000003;
        String str = this.clientAppName;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        Interceptor interceptor = this.interceptor;
        int iHashCode3 = (iHashCode2 ^ (interceptor == null ? 0 : interceptor.hashCode())) * 1000003;
        Interceptor interceptor2 = this.networkInterceptor;
        int iHashCode4 = (iHashCode3 ^ (interceptor2 == null ? 0 : interceptor2.hashCode())) * 1000003;
        EventListener eventListener = this.eventListener;
        int iHashCode5 = (iHashCode4 ^ (eventListener == null ? 0 : eventListener.hashCode())) * 1000003;
        Boolean bool = this.usePostMethod;
        return iHashCode5 ^ (bool != null ? bool.hashCode() : 0);
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @Nullable
    Interceptor interceptor() {
        return this.interceptor;
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @Nullable
    Interceptor networkInterceptor() {
        return this.networkInterceptor;
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @NonNull
    RouteOptions routeOptions() {
        return this.routeOptions;
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    public MapboxDirections.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "MapboxDirections{accessToken=" + this.accessToken + ", routeOptions=" + this.routeOptions + ", clientAppName=" + this.clientAppName + ", interceptor=" + this.interceptor + ", networkInterceptor=" + this.networkInterceptor + ", eventListener=" + this.eventListener + ", usePostMethod=" + this.usePostMethod + "}";
    }

    @Override // com.mapbox.api.directions.v5.MapboxDirections
    @Nullable
    Boolean usePostMethod() {
        return this.usePostMethod;
    }

    private AutoValue_MapboxDirections(String str, RouteOptions routeOptions, @Nullable String str2, @Nullable Interceptor interceptor, @Nullable Interceptor interceptor2, @Nullable EventListener eventListener, @Nullable Boolean bool) {
        this.accessToken = str;
        this.routeOptions = routeOptions;
        this.clientAppName = str2;
        this.interceptor = interceptor;
        this.networkInterceptor = interceptor2;
        this.eventListener = eventListener;
        this.usePostMethod = bool;
    }
}
