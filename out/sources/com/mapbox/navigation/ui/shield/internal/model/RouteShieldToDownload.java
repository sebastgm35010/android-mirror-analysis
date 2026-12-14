package com.mapbox.navigation.ui.shield.internal.model;

import com.mapbox.api.directions.v5.models.MapboxShield;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "", "()V", "url", "", "getUrl", "()Ljava/lang/String;", "MapboxDesign", "MapboxLegacy", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxDesign;", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class RouteShieldToDownload {

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxDesign;", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "shieldSpriteToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/ShieldSpriteToDownload;", "accessToken", "", "mapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "legacyFallback", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;", "(Lcom/mapbox/navigation/ui/shield/internal/model/ShieldSpriteToDownload;Ljava/lang/String;Lcom/mapbox/api/directions/v5/models/MapboxShield;Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;)V", "getAccessToken", "()Ljava/lang/String;", "getLegacyFallback", "()Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;", "getMapboxShield", "()Lcom/mapbox/api/directions/v5/models/MapboxShield;", "getShieldSpriteToDownload", "()Lcom/mapbox/navigation/ui/shield/internal/model/ShieldSpriteToDownload;", "url", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class MapboxDesign extends RouteShieldToDownload {

        @NotNull
        private final String accessToken;

        @Nullable
        private final MapboxLegacy legacyFallback;

        @NotNull
        private final MapboxShield mapboxShield;

        @NotNull
        private final ShieldSpriteToDownload shieldSpriteToDownload;

        @NotNull
        private final String url;

        public /* synthetic */ MapboxDesign(ShieldSpriteToDownload shieldSpriteToDownload, String str, MapboxShield mapboxShield, MapboxLegacy mapboxLegacy, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(shieldSpriteToDownload, str, mapboxShield, (i7 & 8) != 0 ? null : mapboxLegacy);
        }

        public static /* synthetic */ MapboxDesign copy$default(MapboxDesign mapboxDesign, ShieldSpriteToDownload shieldSpriteToDownload, String str, MapboxShield mapboxShield, MapboxLegacy mapboxLegacy, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                shieldSpriteToDownload = mapboxDesign.shieldSpriteToDownload;
            }
            if ((i7 & 2) != 0) {
                str = mapboxDesign.accessToken;
            }
            if ((i7 & 4) != 0) {
                mapboxShield = mapboxDesign.mapboxShield;
            }
            if ((i7 & 8) != 0) {
                mapboxLegacy = mapboxDesign.legacyFallback;
            }
            return mapboxDesign.copy(shieldSpriteToDownload, str, mapboxShield, mapboxLegacy);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ShieldSpriteToDownload getShieldSpriteToDownload() {
            return this.shieldSpriteToDownload;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessToken() {
            return this.accessToken;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MapboxShield getMapboxShield() {
            return this.mapboxShield;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MapboxLegacy getLegacyFallback() {
            return this.legacyFallback;
        }

        @NotNull
        public final MapboxDesign copy(@NotNull ShieldSpriteToDownload shieldSpriteToDownload, @NotNull String accessToken, @NotNull MapboxShield mapboxShield, @Nullable MapboxLegacy legacyFallback) {
            Intrinsics.j(shieldSpriteToDownload, "shieldSpriteToDownload");
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(mapboxShield, "mapboxShield");
            return new MapboxDesign(shieldSpriteToDownload, accessToken, mapboxShield, legacyFallback);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapboxDesign)) {
                return false;
            }
            MapboxDesign mapboxDesign = (MapboxDesign) other;
            return Intrinsics.e(this.shieldSpriteToDownload, mapboxDesign.shieldSpriteToDownload) && Intrinsics.e(this.accessToken, mapboxDesign.accessToken) && Intrinsics.e(this.mapboxShield, mapboxDesign.mapboxShield) && Intrinsics.e(this.legacyFallback, mapboxDesign.legacyFallback);
        }

        @NotNull
        public final String getAccessToken() {
            return this.accessToken;
        }

        @Nullable
        public final MapboxLegacy getLegacyFallback() {
            return this.legacyFallback;
        }

        @NotNull
        public final MapboxShield getMapboxShield() {
            return this.mapboxShield;
        }

        @NotNull
        public final ShieldSpriteToDownload getShieldSpriteToDownload() {
            return this.shieldSpriteToDownload;
        }

        @Override // com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload
        @NotNull
        public String getUrl() {
            return this.url;
        }

        public int hashCode() {
            int iHashCode = ((((this.shieldSpriteToDownload.hashCode() * 31) + this.accessToken.hashCode()) * 31) + this.mapboxShield.hashCode()) * 31;
            MapboxLegacy mapboxLegacy = this.legacyFallback;
            return iHashCode + (mapboxLegacy == null ? 0 : mapboxLegacy.hashCode());
        }

        @NotNull
        public String toString() {
            return "MapboxDesign(shieldSpriteToDownload=" + this.shieldSpriteToDownload + ", accessToken=" + this.accessToken + ", mapboxShield=" + this.mapboxShield + ", legacyFallback=" + this.legacyFallback + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxDesign(@NotNull ShieldSpriteToDownload shieldSpriteToDownload, @NotNull String accessToken, @NotNull MapboxShield mapboxShield, @Nullable MapboxLegacy mapboxLegacy) {
            super(null);
            Intrinsics.j(shieldSpriteToDownload, "shieldSpriteToDownload");
            Intrinsics.j(accessToken, "accessToken");
            Intrinsics.j(mapboxShield, "mapboxShield");
            this.shieldSpriteToDownload = shieldSpriteToDownload;
            this.accessToken = accessToken;
            this.mapboxShield = mapboxShield;
            this.legacyFallback = mapboxLegacy;
            this.url = mapboxShield.baseUrl() + '/' + shieldSpriteToDownload.getUserId() + '/' + shieldSpriteToDownload.getStyleId() + "/sprite/" + ((Object) mapboxShield.name()) + '-' + MapboxShieldExKt.getRefLen(mapboxShield) + "?access_token=" + accessToken;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload$MapboxLegacy;", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "initialUrl", "", "(Ljava/lang/String;)V", "getInitialUrl", "()Ljava/lang/String;", "url", "getUrl", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class MapboxLegacy extends RouteShieldToDownload {

        @NotNull
        private final String initialUrl;

        @NotNull
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxLegacy(@NotNull String initialUrl) {
            super(null);
            Intrinsics.j(initialUrl, "initialUrl");
            this.initialUrl = initialUrl;
            this.url = Intrinsics.s(initialUrl, ".svg");
        }

        public static /* synthetic */ MapboxLegacy copy$default(MapboxLegacy mapboxLegacy, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = mapboxLegacy.initialUrl;
            }
            return mapboxLegacy.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInitialUrl() {
            return this.initialUrl;
        }

        @NotNull
        public final MapboxLegacy copy(@NotNull String initialUrl) {
            Intrinsics.j(initialUrl, "initialUrl");
            return new MapboxLegacy(initialUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MapboxLegacy) && Intrinsics.e(this.initialUrl, ((MapboxLegacy) other).initialUrl);
        }

        @NotNull
        public final String getInitialUrl() {
            return this.initialUrl;
        }

        @Override // com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload
        @NotNull
        public String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.initialUrl.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapboxLegacy(initialUrl=" + this.initialUrl + ')';
        }
    }

    public /* synthetic */ RouteShieldToDownload(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getUrl();

    private RouteShieldToDownload() {
    }
}
