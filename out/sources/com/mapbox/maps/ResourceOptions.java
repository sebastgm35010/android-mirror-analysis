package com.mapbox.maps;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.TileStore;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ResourceOptions implements Serializable {

    @NonNull
    private final String accessToken;

    @Nullable
    private final String assetPath;

    @Nullable
    private final String baseURL;

    @Nullable
    private final String dataPath;

    @Nullable
    private final TileStore tileStore;

    @NonNull
    private final TileStoreUsageMode tileStoreUsageMode;

    public static final class Builder {

        @NonNull
        private String accessToken;

        @Nullable
        private String assetPath;

        @Nullable
        private String baseURL;

        @Nullable
        private String dataPath;

        @Nullable
        private TileStore tileStore;

        @NonNull
        private TileStoreUsageMode tileStoreUsageMode = TileStoreUsageMode.READ_ONLY;

        public Builder accessToken(@NonNull String str) {
            this.accessToken = str;
            return this;
        }

        public Builder assetPath(@Nullable String str) {
            this.assetPath = str;
            return this;
        }

        public Builder baseURL(@Nullable String str) {
            this.baseURL = str;
            return this;
        }

        public ResourceOptions build() {
            if (this.accessToken == null) {
                throw new NullPointerException("accessToken shouldn't be null");
            }
            if (this.tileStoreUsageMode != null) {
                return new ResourceOptions(this.accessToken, this.baseURL, this.dataPath, this.assetPath, this.tileStore, this.tileStoreUsageMode);
            }
            throw new NullPointerException("tileStoreUsageMode shouldn't be null");
        }

        public Builder dataPath(@Nullable String str) {
            this.dataPath = str;
            return this;
        }

        public Builder tileStore(@Nullable TileStore tileStore) {
            this.tileStore = tileStore;
            return this;
        }

        public Builder tileStoreUsageMode(@NonNull TileStoreUsageMode tileStoreUsageMode) {
            this.tileStoreUsageMode = tileStoreUsageMode;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ResourceOptions.class != obj.getClass()) {
            return false;
        }
        ResourceOptions resourceOptions = (ResourceOptions) obj;
        return Objects.equals(this.accessToken, resourceOptions.accessToken) && Objects.equals(this.baseURL, resourceOptions.baseURL) && Objects.equals(this.dataPath, resourceOptions.dataPath) && Objects.equals(this.assetPath, resourceOptions.assetPath) && Objects.equals(this.tileStore, resourceOptions.tileStore) && Objects.equals(this.tileStoreUsageMode, resourceOptions.tileStoreUsageMode);
    }

    @NonNull
    public String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public String getAssetPath() {
        return this.assetPath;
    }

    @Nullable
    public String getBaseURL() {
        return this.baseURL;
    }

    @Nullable
    public String getDataPath() {
        return this.dataPath;
    }

    @Nullable
    public TileStore getTileStore() {
        return this.tileStore;
    }

    @NonNull
    public TileStoreUsageMode getTileStoreUsageMode() {
        return this.tileStoreUsageMode;
    }

    public int hashCode() {
        return Objects.hash(this.accessToken, this.baseURL, this.dataPath, this.assetPath, this.tileStore, this.tileStoreUsageMode);
    }

    public Builder toBuilder() {
        return new Builder().accessToken(this.accessToken).baseURL(this.baseURL).dataPath(this.dataPath).assetPath(this.assetPath).tileStore(this.tileStore).tileStoreUsageMode(this.tileStoreUsageMode);
    }

    public String toString() {
        return "[accessToken: " + RecordUtils.fieldToString(this.accessToken) + ", baseURL: " + RecordUtils.fieldToString(this.baseURL) + ", dataPath: " + RecordUtils.fieldToString(this.dataPath) + ", assetPath: " + RecordUtils.fieldToString(this.assetPath) + ", tileStore: " + RecordUtils.fieldToString(this.tileStore) + ", tileStoreUsageMode: " + RecordUtils.fieldToString(this.tileStoreUsageMode) + "]";
    }

    private ResourceOptions(@NonNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable TileStore tileStore, @NonNull TileStoreUsageMode tileStoreUsageMode) {
        this.accessToken = str;
        this.baseURL = str2;
        this.dataPath = str3;
        this.assetPath = str4;
        this.tileStore = tileStore;
        this.tileStoreUsageMode = tileStoreUsageMode;
    }

    private ResourceOptions(@NonNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable TileStore tileStore) {
        this.accessToken = str;
        this.baseURL = str2;
        this.dataPath = str3;
        this.assetPath = str4;
        this.tileStore = tileStore;
        this.tileStoreUsageMode = TileStoreUsageMode.READ_ONLY;
    }
}
