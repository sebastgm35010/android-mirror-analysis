package com.mapbox.navigation.base.options;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.common.TileStore;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001 BC\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001c\u001a\u00020\fH\u0016J\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u00020\u0005H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/base/options/RoutingTilesOptions;", "", "tilesBaseUri", "Ljava/net/URI;", "tilesDataset", "", "tilesProfile", "tilesVersion", "filePath", "tileStore", "Lcom/mapbox/common/TileStore;", "minDaysBetweenServerAndLocalTilesVersion", "", "(Ljava/net/URI;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/common/TileStore;I)V", "getFilePath", "()Ljava/lang/String;", "getMinDaysBetweenServerAndLocalTilesVersion", "()I", "getTileStore", "()Lcom/mapbox/common/TileStore;", "getTilesBaseUri", "()Ljava/net/URI;", "getTilesDataset", "getTilesProfile", "getTilesVersion", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/base/options/RoutingTilesOptions$Builder;", "toString", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutingTilesOptions {

    @Nullable
    private final String filePath;
    private final int minDaysBetweenServerAndLocalTilesVersion;

    @Nullable
    private final TileStore tileStore;

    @NotNull
    private final URI tilesBaseUri;

    @NotNull
    private final String tilesDataset;

    @NotNull
    private final String tilesProfile;

    @NotNull
    private final String tilesVersion;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/base/options/RoutingTilesOptions$Builder;", "", "()V", "filePath", "", "minDaysBetweenServerAndLocalTilesVersion", "", "tileStore", "Lcom/mapbox/common/TileStore;", "tilesBaseUri", "Ljava/net/URI;", "tilesDataset", "tilesProfile", "tilesVersion", "build", "Lcom/mapbox/navigation/base/options/RoutingTilesOptions;", WiseOpenHianalyticsData.UNION_VERSION, "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String filePath;

        @Nullable
        private TileStore tileStore;

        @NotNull
        private URI tilesBaseUri = new URI("https://api.mapbox.com");

        @NotNull
        private String tilesDataset = "mapbox";

        @NotNull
        private String tilesProfile = DirectionsCriteria.PROFILE_DRIVING_TRAFFIC;

        @NotNull
        private String tilesVersion = "";
        private int minDaysBetweenServerAndLocalTilesVersion = 56;

        @NotNull
        public final RoutingTilesOptions build() {
            return new RoutingTilesOptions(this.tilesBaseUri, this.tilesDataset, this.tilesProfile, this.tilesVersion, this.filePath, this.tileStore, this.minDaysBetweenServerAndLocalTilesVersion, null);
        }

        @NotNull
        public final Builder filePath(@Nullable String filePath) {
            this.filePath = filePath;
            return this;
        }

        @NotNull
        public final Builder minDaysBetweenServerAndLocalTilesVersion(int minDaysBetweenServerAndLocalTilesVersion) {
            if (!(minDaysBetweenServerAndLocalTilesVersion >= 0)) {
                throw new IllegalStateException("minDaysBetweenServerAndLocalTilesVersion must be greater than or equal to 0".toString());
            }
            this.minDaysBetweenServerAndLocalTilesVersion = minDaysBetweenServerAndLocalTilesVersion;
            return this;
        }

        @NotNull
        public final Builder tileStore(@Nullable TileStore tileStore) {
            this.tileStore = tileStore;
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:17:0x0045  */
        /* JADX WARN: Code duplicated, block: B:18:0x0047  */
        @NotNull
        public final Builder tilesBaseUri(@NotNull URI tilesBaseUri) {
            boolean z6;
            Intrinsics.j(tilesBaseUri, "tilesBaseUri");
            if (tilesBaseUri.isAbsolute()) {
                String host = tilesBaseUri.getHost();
                Intrinsics.i(host, "tilesBaseUri.host");
                if (host.length() <= 0 || tilesBaseUri.getFragment() != null) {
                    z6 = false;
                } else {
                    String it = tilesBaseUri.getPath();
                    if (it != null && it.length() != 0) {
                        Intrinsics.i(it, "it");
                        if (!new Regex("/*").d(it)) {
                            z6 = false;
                        } else if (tilesBaseUri.getQuery() == null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else if (tilesBaseUri.getQuery() == null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
            } else {
                z6 = false;
            }
            if (!z6) {
                throw new IllegalArgumentException("The base URI should only contain the scheme and host.");
            }
            this.tilesBaseUri = tilesBaseUri;
            return this;
        }

        @NotNull
        public final Builder tilesDataset(@NotNull String tilesDataset) {
            Intrinsics.j(tilesDataset, "tilesDataset");
            this.tilesDataset = tilesDataset;
            return this;
        }

        @NotNull
        public final Builder tilesProfile(@NotNull String tilesProfile) {
            Intrinsics.j(tilesProfile, "tilesProfile");
            this.tilesProfile = tilesProfile;
            return this;
        }

        @NotNull
        public final Builder tilesVersion(@NotNull String version) {
            Intrinsics.j(version, "version");
            this.tilesVersion = version;
            return this;
        }
    }

    public /* synthetic */ RoutingTilesOptions(URI uri, String str, String str2, String str3, String str4, TileStore tileStore, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(uri, str, str2, str3, str4, tileStore, i7);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RoutingTilesOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.RoutingTilesOptions");
        }
        RoutingTilesOptions routingTilesOptions = (RoutingTilesOptions) other;
        return Intrinsics.e(this.tilesBaseUri, routingTilesOptions.tilesBaseUri) && Intrinsics.e(this.tilesDataset, routingTilesOptions.tilesDataset) && Intrinsics.e(this.tilesProfile, routingTilesOptions.tilesProfile) && Intrinsics.e(this.tilesVersion, routingTilesOptions.tilesVersion) && Intrinsics.e(this.filePath, routingTilesOptions.filePath) && Intrinsics.e(this.tileStore, routingTilesOptions.tileStore) && this.minDaysBetweenServerAndLocalTilesVersion == routingTilesOptions.minDaysBetweenServerAndLocalTilesVersion;
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    public final int getMinDaysBetweenServerAndLocalTilesVersion() {
        return this.minDaysBetweenServerAndLocalTilesVersion;
    }

    @Nullable
    public final TileStore getTileStore() {
        return this.tileStore;
    }

    @NotNull
    public final URI getTilesBaseUri() {
        return this.tilesBaseUri;
    }

    @NotNull
    public final String getTilesDataset() {
        return this.tilesDataset;
    }

    @NotNull
    public final String getTilesProfile() {
        return this.tilesProfile;
    }

    @NotNull
    public final String getTilesVersion() {
        return this.tilesVersion;
    }

    public int hashCode() {
        int iHashCode = ((((((this.tilesBaseUri.hashCode() * 31) + this.tilesDataset.hashCode()) * 31) + this.tilesProfile.hashCode()) * 31) + this.tilesVersion.hashCode()) * 31;
        String str = this.filePath;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        TileStore tileStore = this.tileStore;
        return ((iHashCode2 + (tileStore != null ? tileStore.hashCode() : 0)) * 31) + this.minDaysBetweenServerAndLocalTilesVersion;
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.tilesBaseUri(getTilesBaseUri());
        builder.tilesDataset(getTilesDataset());
        builder.tilesProfile(getTilesProfile());
        builder.tilesVersion(getTilesVersion());
        builder.filePath(getFilePath());
        builder.tileStore(getTileStore());
        builder.minDaysBetweenServerAndLocalTilesVersion(getMinDaysBetweenServerAndLocalTilesVersion());
        return builder;
    }

    @NotNull
    public String toString() {
        return "RoutingTilesOptions(tilesBaseUri=" + this.tilesBaseUri + ", tilesDataset='" + this.tilesDataset + "', tilesProfile='" + this.tilesProfile + "', tilesVersion='" + this.tilesVersion + "', filePath=" + ((Object) this.filePath) + ", tileStore=" + this.tileStore + ", minDaysBetweenServerAndLocalTilesVersion=" + this.minDaysBetweenServerAndLocalTilesVersion + ')';
    }

    private RoutingTilesOptions(URI uri, String str, String str2, String str3, String str4, TileStore tileStore, int i7) {
        this.tilesBaseUri = uri;
        this.tilesDataset = str;
        this.tilesProfile = str2;
        this.tilesVersion = str3;
        this.filePath = str4;
        this.tileStore = tileStore;
        this.minDaysBetweenServerAndLocalTilesVersion = i7;
    }
}
