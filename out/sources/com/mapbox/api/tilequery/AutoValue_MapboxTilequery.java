package com.mapbox.api.tilequery;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_MapboxTilequery extends MapboxTilequery {
    private final String accessToken;
    private final String baseUrl;
    private final Boolean dedupe;
    private final String geometry;
    private final String layers;
    private final Integer limit;
    private final String query;
    private final Integer radius;
    private final String tilesetIds;

    static final class Builder extends MapboxTilequery.Builder {
        private String accessToken;
        private String baseUrl;
        private Boolean dedupe;
        private String geometry;
        private String layers;
        private Integer limit;
        private String query;
        private Integer radius;
        private String tilesetIds;

        Builder() {
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder accessToken(String str) {
            if (str == null) {
                throw new NullPointerException("Null accessToken");
            }
            this.accessToken = str;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        MapboxTilequery autoBuild() {
            String str = "";
            if (this.baseUrl == null) {
                str = " baseUrl";
            }
            if (this.accessToken == null) {
                str = str + " accessToken";
            }
            if (this.tilesetIds == null) {
                str = str + " tilesetIds";
            }
            if (this.query == null) {
                str = str + " query";
            }
            if (str.isEmpty()) {
                return new AutoValue_MapboxTilequery(this.baseUrl, this.accessToken, this.tilesetIds, this.query, this.radius, this.limit, this.dedupe, this.geometry, this.layers);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder baseUrl(String str) {
            if (str == null) {
                throw new NullPointerException("Null baseUrl");
            }
            this.baseUrl = str;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder dedupe(@Nullable Boolean bool) {
            this.dedupe = bool;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder geometry(@Nullable String str) {
            this.geometry = str;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder layers(@Nullable String str) {
            this.layers = str;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder limit(@Nullable Integer num) {
            this.limit = num;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder query(String str) {
            if (str == null) {
                throw new NullPointerException("Null query");
            }
            this.query = str;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder radius(@Nullable Integer num) {
            this.radius = num;
            return this;
        }

        @Override // com.mapbox.api.tilequery.MapboxTilequery.Builder
        public MapboxTilequery.Builder tilesetIds(String str) {
            if (str == null) {
                throw new NullPointerException("Null tilesetIds");
            }
            this.tilesetIds = str;
            return this;
        }
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @NonNull
    String accessToken() {
        return this.accessToken;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery, com.mapbox.core.MapboxService
    @NonNull
    protected String baseUrl() {
        return this.baseUrl;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @Nullable
    Boolean dedupe() {
        return this.dedupe;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        Boolean bool;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapboxTilequery)) {
            return false;
        }
        MapboxTilequery mapboxTilequery = (MapboxTilequery) obj;
        if (this.baseUrl.equals(mapboxTilequery.baseUrl()) && this.accessToken.equals(mapboxTilequery.accessToken()) && this.tilesetIds.equals(mapboxTilequery.tilesetIds()) && this.query.equals(mapboxTilequery.query()) && ((num = this.radius) != null ? num.equals(mapboxTilequery.radius()) : mapboxTilequery.radius() == null) && ((num2 = this.limit) != null ? num2.equals(mapboxTilequery.limit()) : mapboxTilequery.limit() == null) && ((bool = this.dedupe) != null ? bool.equals(mapboxTilequery.dedupe()) : mapboxTilequery.dedupe() == null) && ((str = this.geometry) != null ? str.equals(mapboxTilequery.geometry()) : mapboxTilequery.geometry() == null)) {
            String str2 = this.layers;
            if (str2 == null) {
                if (mapboxTilequery.layers() == null) {
                    return true;
                }
            } else if (str2.equals(mapboxTilequery.layers())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @Nullable
    @TilequeryCriteria.TilequeryGeometry
    String geometry() {
        return this.geometry;
    }

    public int hashCode() {
        int iHashCode = (((((((this.baseUrl.hashCode() ^ 1000003) * 1000003) ^ this.accessToken.hashCode()) * 1000003) ^ this.tilesetIds.hashCode()) * 1000003) ^ this.query.hashCode()) * 1000003;
        Integer num = this.radius;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.limit;
        int iHashCode3 = (iHashCode2 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        Boolean bool = this.dedupe;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        String str = this.geometry;
        int iHashCode5 = (iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.layers;
        return iHashCode5 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @Nullable
    String layers() {
        return this.layers;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @Nullable
    Integer limit() {
        return this.limit;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @NonNull
    String query() {
        return this.query;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @Nullable
    Integer radius() {
        return this.radius;
    }

    @Override // com.mapbox.api.tilequery.MapboxTilequery
    @NonNull
    String tilesetIds() {
        return this.tilesetIds;
    }

    public String toString() {
        return "MapboxTilequery{baseUrl=" + this.baseUrl + ", accessToken=" + this.accessToken + ", tilesetIds=" + this.tilesetIds + ", query=" + this.query + ", radius=" + this.radius + ", limit=" + this.limit + ", dedupe=" + this.dedupe + ", geometry=" + this.geometry + ", layers=" + this.layers + "}";
    }

    private AutoValue_MapboxTilequery(String str, String str2, String str3, String str4, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool, @Nullable String str5, @Nullable String str6) {
        this.baseUrl = str;
        this.accessToken = str2;
        this.tilesetIds = str3;
        this.query = str4;
        this.radius = num;
        this.limit = num2;
        this.dedupe = bool;
        this.geometry = str5;
        this.layers = str6;
    }
}
