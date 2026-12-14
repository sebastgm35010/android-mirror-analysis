package com.mapbox.search.offline;

import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.common.TileStore;
import com.mapbox.search.base.location.LocationUtilsKt;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "", "accessToken", "", "tileStore", "Lcom/mapbox/common/TileStore;", "tilesBaseUri", "Ljava/net/URI;", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "(Ljava/lang/String;Lcom/mapbox/common/TileStore;Ljava/net/URI;Lcom/mapbox/android/core/location/LocationEngine;)V", "getAccessToken", "()Ljava/lang/String;", "getLocationEngine", "()Lcom/mapbox/android/core/location/LocationEngine;", "getTileStore", "()Lcom/mapbox/common/TileStore;", "getTilesBaseUri", "()Ljava/net/URI;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/search/offline/OfflineSearchEngineSettings$Builder;", "toString", "Builder", "Companion", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchEngineSettings {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEFAULT_DATASET = "mbx-main";

    @NotNull
    private static final URI DEFAULT_ENDPOINT_URI;

    @NotNull
    public static final String DEFAULT_VERSION = "";

    @NotNull
    private final String accessToken;

    @NotNull
    private final LocationEngine locationEngine;

    @NotNull
    private final TileStore tileStore;

    @NotNull
    private final URI tilesBaseUri;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineSettings$Companion;", "", "()V", "DEFAULT_DATASET", "", "DEFAULT_ENDPOINT_URI", "Ljava/net/URI;", "getDEFAULT_ENDPOINT_URI", "()Ljava/net/URI;", "DEFAULT_VERSION", "defaultTileStore", "Lcom/mapbox/common/TileStore;", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TileStore defaultTileStore() {
            TileStore tileStoreCreate = TileStore.create();
            Intrinsics.i(tileStoreCreate, "create()");
            return tileStoreCreate;
        }

        @NotNull
        public final URI getDEFAULT_ENDPOINT_URI() {
            return OfflineSearchEngineSettings.DEFAULT_ENDPOINT_URI;
        }

        private Companion() {
        }
    }

    static {
        URI uriCreate = URI.create("https://api.mapbox.com");
        Intrinsics.i(uriCreate, "create(\"https://api.mapbox.com\")");
        DEFAULT_ENDPOINT_URI = uriCreate;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfflineSearchEngineSettings(@NotNull String accessToken) {
        this(accessToken, null, null, null, 14, null);
        Intrinsics.j(accessToken, "accessToken");
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineSearchEngineSettings.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineSearchEngineSettings");
        }
        OfflineSearchEngineSettings offlineSearchEngineSettings = (OfflineSearchEngineSettings) other;
        return Intrinsics.e(this.accessToken, offlineSearchEngineSettings.accessToken) && Intrinsics.e(this.locationEngine, offlineSearchEngineSettings.locationEngine) && Intrinsics.e(this.tileStore, offlineSearchEngineSettings.tileStore) && Intrinsics.e(this.tilesBaseUri, offlineSearchEngineSettings.tilesBaseUri);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final LocationEngine getLocationEngine() {
        return this.locationEngine;
    }

    @NotNull
    public final TileStore getTileStore() {
        return this.tileStore;
    }

    @NotNull
    public final URI getTilesBaseUri() {
        return this.tilesBaseUri;
    }

    public int hashCode() {
        return (((((this.accessToken.hashCode() * 31) + this.locationEngine.hashCode()) * 31) + this.tileStore.hashCode()) * 31) + this.tilesBaseUri.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "OfflineSearchEngineSettings(accessToken='" + this.accessToken + "', locationEngine=" + this.locationEngine + ", tileStore=" + this.tileStore + ", tilesBaseUri=" + this.tilesBaseUri + ')';
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchEngineSettings$Builder;", "", "settings", "Lcom/mapbox/search/offline/OfflineSearchEngineSettings;", "(Lcom/mapbox/search/offline/OfflineSearchEngineSettings;)V", "accessToken", "", "(Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "tileStore", "Lcom/mapbox/common/TileStore;", "tilesBaseUri", "Ljava/net/URI;", "build", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String accessToken;

        @Nullable
        private LocationEngine locationEngine;

        @Nullable
        private TileStore tileStore;

        @Nullable
        private URI tilesBaseUri;

        public Builder(@NotNull String accessToken) {
            Intrinsics.j(accessToken, "accessToken");
            this.accessToken = accessToken;
        }

        @NotNull
        public final OfflineSearchEngineSettings build() {
            String str = this.accessToken;
            TileStore tileStoreDefaultTileStore = this.tileStore;
            if (tileStoreDefaultTileStore == null) {
                tileStoreDefaultTileStore = OfflineSearchEngineSettings.INSTANCE.defaultTileStore();
            }
            URI default_endpoint_uri = this.tilesBaseUri;
            if (default_endpoint_uri == null) {
                default_endpoint_uri = OfflineSearchEngineSettings.INSTANCE.getDEFAULT_ENDPOINT_URI();
            }
            LocationEngine locationEngineDefaultLocationEngine$default = this.locationEngine;
            if (locationEngineDefaultLocationEngine$default == null) {
                locationEngineDefaultLocationEngine$default = LocationUtilsKt.defaultLocationEngine$default(null, 1, null);
            }
            return new OfflineSearchEngineSettings(str, tileStoreDefaultTileStore, default_endpoint_uri, locationEngineDefaultLocationEngine$default);
        }

        @NotNull
        public final String getAccessToken() {
            return this.accessToken;
        }

        @NotNull
        public final Builder locationEngine(@NotNull LocationEngine locationEngine) {
            Intrinsics.j(locationEngine, "locationEngine");
            this.locationEngine = locationEngine;
            return this;
        }

        public final void setAccessToken(@NotNull String str) {
            Intrinsics.j(str, "<set-?>");
            this.accessToken = str;
        }

        @NotNull
        public final Builder tileStore(@NotNull TileStore tileStore) {
            Intrinsics.j(tileStore, "tileStore");
            this.tileStore = tileStore;
            return this;
        }

        @NotNull
        public final Builder tilesBaseUri(@Nullable URI tilesBaseUri) {
            this.tilesBaseUri = tilesBaseUri;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull OfflineSearchEngineSettings settings) {
            this(settings.getAccessToken());
            Intrinsics.j(settings, "settings");
            this.locationEngine = settings.getLocationEngine();
            this.tileStore = settings.getTileStore();
            this.tilesBaseUri = settings.getTilesBaseUri();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfflineSearchEngineSettings(@NotNull String accessToken, @NotNull TileStore tileStore) {
        this(accessToken, tileStore, null, null, 12, null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(tileStore, "tileStore");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OfflineSearchEngineSettings(@NotNull String accessToken, @NotNull TileStore tileStore, @NotNull URI tilesBaseUri) {
        this(accessToken, tileStore, tilesBaseUri, null, 8, null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(tilesBaseUri, "tilesBaseUri");
    }

    @JvmOverloads
    public OfflineSearchEngineSettings(@NotNull String accessToken, @NotNull TileStore tileStore, @NotNull URI tilesBaseUri, @NotNull LocationEngine locationEngine) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(tilesBaseUri, "tilesBaseUri");
        Intrinsics.j(locationEngine, "locationEngine");
        this.accessToken = accessToken;
        this.tileStore = tileStore;
        this.tilesBaseUri = tilesBaseUri;
        this.locationEngine = locationEngine;
    }

    public /* synthetic */ OfflineSearchEngineSettings(String str, TileStore tileStore, URI uri, LocationEngine locationEngine, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? INSTANCE.defaultTileStore() : tileStore, (i7 & 4) != 0 ? DEFAULT_ENDPOINT_URI : uri, (i7 & 8) != 0 ? LocationUtilsKt.defaultLocationEngine$default(null, 1, null) : locationEngine);
    }
}
