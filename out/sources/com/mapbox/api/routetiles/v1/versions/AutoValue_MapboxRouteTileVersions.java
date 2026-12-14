package com.mapbox.api.routetiles.v1.versions;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapboxRouteTileVersions extends MapboxRouteTileVersions {
    private final String accessToken;
    private final String baseUrl;
    private final String clientAppName;

    static final class Builder extends MapboxRouteTileVersions.Builder {
        private String accessToken;
        private String baseUrl;
        private String clientAppName;

        @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions.Builder
        public MapboxRouteTileVersions.Builder accessToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null accessToken");
            }
            this.accessToken = str;
            return this;
        }

        @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions.Builder
        MapboxRouteTileVersions autoBuild() {
            String str = "";
            if (this.accessToken == null) {
                str = " accessToken";
            }
            if (this.baseUrl == null) {
                str = str + " baseUrl";
            }
            if (str.isEmpty()) {
                return new AutoValue_MapboxRouteTileVersions(this.clientAppName, this.accessToken, this.baseUrl);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions.Builder
        public MapboxRouteTileVersions.Builder baseUrl(String str) {
            if (str == null) {
                throw new NullPointerException("Null baseUrl");
            }
            this.baseUrl = str;
            return this;
        }

        @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions.Builder
        public MapboxRouteTileVersions.Builder clientAppName(String str) {
            this.clientAppName = str;
            return this;
        }

        Builder() {
        }

        private Builder(MapboxRouteTileVersions mapboxRouteTileVersions) {
            this.clientAppName = mapboxRouteTileVersions.clientAppName();
            this.accessToken = mapboxRouteTileVersions.accessToken();
            this.baseUrl = mapboxRouteTileVersions.baseUrl();
        }
    }

    @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions
    @NonNull
    String accessToken() {
        return this.accessToken;
    }

    @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions, com.mapbox.core.MapboxService
    protected String baseUrl() {
        return this.baseUrl;
    }

    @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions
    @Nullable
    String clientAppName() {
        return this.clientAppName;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapboxRouteTileVersions)) {
            return false;
        }
        MapboxRouteTileVersions mapboxRouteTileVersions = (MapboxRouteTileVersions) obj;
        String str = this.clientAppName;
        if (str != null ? str.equals(mapboxRouteTileVersions.clientAppName()) : mapboxRouteTileVersions.clientAppName() == null) {
            if (this.accessToken.equals(mapboxRouteTileVersions.accessToken()) && this.baseUrl.equals(mapboxRouteTileVersions.baseUrl())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.clientAppName;
        return (((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.accessToken.hashCode()) * 1000003) ^ this.baseUrl.hashCode();
    }

    @Override // com.mapbox.api.routetiles.v1.versions.MapboxRouteTileVersions
    public MapboxRouteTileVersions.Builder toBuilder() {
        return new Builder(this);
    }

    public String toString() {
        return "MapboxRouteTileVersions{clientAppName=" + this.clientAppName + ", accessToken=" + this.accessToken + ", baseUrl=" + this.baseUrl + "}";
    }

    private AutoValue_MapboxRouteTileVersions(@Nullable String str, String str2, String str3) {
        this.clientAppName = str;
        this.accessToken = str2;
        this.baseUrl = str3;
    }
}
