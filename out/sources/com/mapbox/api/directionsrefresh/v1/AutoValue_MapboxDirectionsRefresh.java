package com.mapbox.api.directionsrefresh.v1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapboxDirectionsRefresh extends MapboxDirectionsRefresh {
    private final String accessToken;
    private final String baseUrl;
    private final String clientAppName;
    private final Interceptor interceptor;
    private final int legIndex;
    private final String requestId;
    private final int routeIndex;

    static final class Builder extends MapboxDirectionsRefresh.Builder {
        private String accessToken;
        private String baseUrl;
        private String clientAppName;
        private Interceptor interceptor;
        private Integer legIndex;
        private String requestId;
        private Integer routeIndex;

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder accessToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null accessToken");
            }
            this.accessToken = str;
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder baseUrl(String str) {
            if (str == null) {
                throw new NullPointerException("Null baseUrl");
            }
            this.baseUrl = str;
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh build() {
            String str = "";
            if (this.requestId == null) {
                str = " requestId";
            }
            if (this.routeIndex == null) {
                str = str + " routeIndex";
            }
            if (this.legIndex == null) {
                str = str + " legIndex";
            }
            if (this.accessToken == null) {
                str = str + " accessToken";
            }
            if (this.baseUrl == null) {
                str = str + " baseUrl";
            }
            if (str.isEmpty()) {
                return new AutoValue_MapboxDirectionsRefresh(this.requestId, this.routeIndex.intValue(), this.legIndex.intValue(), this.accessToken, this.clientAppName, this.baseUrl, this.interceptor);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder clientAppName(String str) {
            this.clientAppName = str;
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder interceptor(Interceptor interceptor) {
            this.interceptor = interceptor;
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder legIndex(int i7) {
            this.legIndex = Integer.valueOf(i7);
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder requestId(String str) {
            if (str == null) {
                throw new NullPointerException("Null requestId");
            }
            this.requestId = str;
            return this;
        }

        @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh.Builder
        public MapboxDirectionsRefresh.Builder routeIndex(int i7) {
            this.routeIndex = Integer.valueOf(i7);
            return this;
        }

        Builder() {
        }

        private Builder(MapboxDirectionsRefresh mapboxDirectionsRefresh) {
            this.requestId = mapboxDirectionsRefresh.requestId();
            this.routeIndex = Integer.valueOf(mapboxDirectionsRefresh.routeIndex());
            this.legIndex = Integer.valueOf(mapboxDirectionsRefresh.legIndex());
            this.accessToken = mapboxDirectionsRefresh.accessToken();
            this.clientAppName = mapboxDirectionsRefresh.clientAppName();
            this.baseUrl = mapboxDirectionsRefresh.baseUrl();
            this.interceptor = mapboxDirectionsRefresh.interceptor();
        }
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    String accessToken() {
        return this.accessToken;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh, com.mapbox.core.MapboxService
    @NonNull
    protected String baseUrl() {
        return this.baseUrl;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    @Nullable
    String clientAppName() {
        return this.clientAppName;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapboxDirectionsRefresh)) {
            return false;
        }
        MapboxDirectionsRefresh mapboxDirectionsRefresh = (MapboxDirectionsRefresh) obj;
        if (this.requestId.equals(mapboxDirectionsRefresh.requestId()) && this.routeIndex == mapboxDirectionsRefresh.routeIndex() && this.legIndex == mapboxDirectionsRefresh.legIndex() && this.accessToken.equals(mapboxDirectionsRefresh.accessToken()) && ((str = this.clientAppName) != null ? str.equals(mapboxDirectionsRefresh.clientAppName()) : mapboxDirectionsRefresh.clientAppName() == null) && this.baseUrl.equals(mapboxDirectionsRefresh.baseUrl())) {
            Interceptor interceptor = this.interceptor;
            if (interceptor == null) {
                if (mapboxDirectionsRefresh.interceptor() == null) {
                    return true;
                }
            } else if (interceptor.equals(mapboxDirectionsRefresh.interceptor())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((this.requestId.hashCode() ^ 1000003) * 1000003) ^ this.routeIndex) * 1000003) ^ this.legIndex) * 1000003) ^ this.accessToken.hashCode()) * 1000003;
        String str = this.clientAppName;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.baseUrl.hashCode()) * 1000003;
        Interceptor interceptor = this.interceptor;
        return iHashCode2 ^ (interceptor != null ? interceptor.hashCode() : 0);
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    @Nullable
    Interceptor interceptor() {
        return this.interceptor;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    int legIndex() {
        return this.legIndex;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    String requestId() {
        return this.requestId;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    int routeIndex() {
        return this.routeIndex;
    }

    @Override // com.mapbox.api.directionsrefresh.v1.MapboxDirectionsRefresh
    public MapboxDirectionsRefresh.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "MapboxDirectionsRefresh{requestId=" + this.requestId + ", routeIndex=" + this.routeIndex + ", legIndex=" + this.legIndex + ", accessToken=" + this.accessToken + ", clientAppName=" + this.clientAppName + ", baseUrl=" + this.baseUrl + ", interceptor=" + this.interceptor + "}";
    }

    private AutoValue_MapboxDirectionsRefresh(String str, int i7, int i8, String str2, @Nullable String str3, String str4, @Nullable Interceptor interceptor) {
        this.requestId = str;
        this.routeIndex = i7;
        this.legIndex = i8;
        this.accessToken = str2;
        this.clientAppName = str3;
        this.baseUrl = str4;
        this.interceptor = interceptor;
    }
}
