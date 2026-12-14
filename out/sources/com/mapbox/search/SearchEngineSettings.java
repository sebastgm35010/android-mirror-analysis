package com.mapbox.search;

import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.search.base.location.LocationUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ<\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/mapbox/search/SearchEngineSettings;", "", "accessToken", "", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "viewportProvider", "Lcom/mapbox/search/ViewportProvider;", "geocodingEndpointBaseUrl", "singleBoxSearchBaseUrl", "(Ljava/lang/String;Lcom/mapbox/android/core/location/LocationEngine;Lcom/mapbox/search/ViewportProvider;Ljava/lang/String;Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "getGeocodingEndpointBaseUrl", "getLocationEngine", "()Lcom/mapbox/android/core/location/LocationEngine;", "getSingleBoxSearchBaseUrl", "getViewportProvider", "()Lcom/mapbox/search/ViewportProvider;", "copy", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/search/SearchEngineSettings$Builder;", "toString", "Builder", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchEngineSettings {

    @NotNull
    public static final String DEFAULT_ENDPOINT_GEOCODING = "https://api.mapbox.com";

    @NotNull
    private final String accessToken;

    @NotNull
    private final String geocodingEndpointBaseUrl;

    @NotNull
    private final LocationEngine locationEngine;

    @Nullable
    private final String singleBoxSearchBaseUrl;

    @Nullable
    private final ViewportProvider viewportProvider;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchEngineSettings(@NotNull String accessToken) {
        this(accessToken, null, null, null, null, 30, null);
        Intrinsics.j(accessToken, "accessToken");
    }

    public static /* synthetic */ SearchEngineSettings copy$default(SearchEngineSettings searchEngineSettings, String str, LocationEngine locationEngine, ViewportProvider viewportProvider, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchEngineSettings.accessToken;
        }
        if ((i7 & 2) != 0) {
            locationEngine = searchEngineSettings.locationEngine;
        }
        LocationEngine locationEngine2 = locationEngine;
        if ((i7 & 4) != 0) {
            viewportProvider = searchEngineSettings.viewportProvider;
        }
        ViewportProvider viewportProvider2 = viewportProvider;
        if ((i7 & 8) != 0) {
            str2 = searchEngineSettings.geocodingEndpointBaseUrl;
        }
        String str4 = str2;
        if ((i7 & 16) != 0) {
            str3 = searchEngineSettings.singleBoxSearchBaseUrl;
        }
        return searchEngineSettings.copy(str, locationEngine2, viewportProvider2, str4, str3);
    }

    public final /* synthetic */ SearchEngineSettings copy(String accessToken, LocationEngine locationEngine, ViewportProvider viewportProvider, String geocodingEndpointBaseUrl, String singleBoxSearchBaseUrl) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(locationEngine, "locationEngine");
        Intrinsics.j(geocodingEndpointBaseUrl, "geocodingEndpointBaseUrl");
        return new SearchEngineSettings(accessToken, locationEngine, viewportProvider, geocodingEndpointBaseUrl, singleBoxSearchBaseUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchEngineSettings.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.SearchEngineSettings");
        }
        SearchEngineSettings searchEngineSettings = (SearchEngineSettings) other;
        return Intrinsics.e(this.accessToken, searchEngineSettings.accessToken) && Intrinsics.e(this.locationEngine, searchEngineSettings.locationEngine) && Intrinsics.e(this.viewportProvider, searchEngineSettings.viewportProvider) && Intrinsics.e(this.geocodingEndpointBaseUrl, searchEngineSettings.geocodingEndpointBaseUrl) && Intrinsics.e(this.singleBoxSearchBaseUrl, searchEngineSettings.singleBoxSearchBaseUrl);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final String getGeocodingEndpointBaseUrl() {
        return this.geocodingEndpointBaseUrl;
    }

    @NotNull
    public final LocationEngine getLocationEngine() {
        return this.locationEngine;
    }

    @Nullable
    public final String getSingleBoxSearchBaseUrl() {
        return this.singleBoxSearchBaseUrl;
    }

    @Nullable
    public final ViewportProvider getViewportProvider() {
        return this.viewportProvider;
    }

    public int hashCode() {
        int iHashCode = ((this.accessToken.hashCode() * 31) + this.locationEngine.hashCode()) * 31;
        ViewportProvider viewportProvider = this.viewportProvider;
        int iHashCode2 = (((iHashCode + (viewportProvider == null ? 0 : viewportProvider.hashCode())) * 31) + this.geocodingEndpointBaseUrl.hashCode()) * 31;
        String str = this.singleBoxSearchBaseUrl;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "SearchEngineSettings(accessToken='" + this.accessToken + "', locationEngine=" + this.locationEngine + ", viewportProvider=" + this.viewportProvider + ", geocodingEndpointBaseUrl='" + this.geocodingEndpointBaseUrl + "', singleBoxSearchBaseUrl=" + ((Object) this.singleBoxSearchBaseUrl) + ')';
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0011\u001a\u00020\u0003J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/search/SearchEngineSettings$Builder;", "", "settings", "Lcom/mapbox/search/SearchEngineSettings;", "(Lcom/mapbox/search/SearchEngineSettings;)V", "accessToken", "", "(Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "geocodingEndpointBaseUrl", "locationEngine", "Lcom/mapbox/android/core/location/LocationEngine;", "singleBoxSearchBaseUrl", "viewportProvider", "Lcom/mapbox/search/ViewportProvider;", "build", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private String accessToken;

        @Nullable
        private String geocodingEndpointBaseUrl;

        @Nullable
        private LocationEngine locationEngine;

        @Nullable
        private String singleBoxSearchBaseUrl;

        @Nullable
        private ViewportProvider viewportProvider;

        public Builder(@NotNull String accessToken) {
            Intrinsics.j(accessToken, "accessToken");
            this.accessToken = accessToken;
        }

        @NotNull
        public final SearchEngineSettings build() {
            String str = this.accessToken;
            LocationEngine locationEngineDefaultLocationEngine$default = this.locationEngine;
            if (locationEngineDefaultLocationEngine$default == null) {
                locationEngineDefaultLocationEngine$default = LocationUtilsKt.defaultLocationEngine$default(null, 1, null);
            }
            LocationEngine locationEngine = locationEngineDefaultLocationEngine$default;
            ViewportProvider viewportProvider = this.viewportProvider;
            String str2 = this.geocodingEndpointBaseUrl;
            if (str2 == null) {
                str2 = "https://api.mapbox.com";
            }
            return new SearchEngineSettings(str, locationEngine, viewportProvider, str2, this.singleBoxSearchBaseUrl);
        }

        @NotNull
        public final Builder geocodingEndpointBaseUrl(@NotNull String geocodingEndpointBaseUrl) {
            Intrinsics.j(geocodingEndpointBaseUrl, "geocodingEndpointBaseUrl");
            this.geocodingEndpointBaseUrl = geocodingEndpointBaseUrl;
            return this;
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
        public final Builder singleBoxSearchBaseUrl(@Nullable String singleBoxSearchBaseUrl) {
            this.singleBoxSearchBaseUrl = singleBoxSearchBaseUrl;
            return this;
        }

        @NotNull
        public final Builder viewportProvider(@Nullable ViewportProvider viewportProvider) {
            this.viewportProvider = viewportProvider;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull SearchEngineSettings settings) {
            this(settings.getAccessToken());
            Intrinsics.j(settings, "settings");
            this.locationEngine = settings.getLocationEngine();
            this.viewportProvider = settings.getViewportProvider();
            this.geocodingEndpointBaseUrl = settings.getGeocodingEndpointBaseUrl();
            this.singleBoxSearchBaseUrl = settings.getSingleBoxSearchBaseUrl();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchEngineSettings(@NotNull String accessToken, @NotNull LocationEngine locationEngine) {
        this(accessToken, locationEngine, null, null, null, 28, null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(locationEngine, "locationEngine");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchEngineSettings(@NotNull String accessToken, @NotNull LocationEngine locationEngine, @Nullable ViewportProvider viewportProvider) {
        this(accessToken, locationEngine, viewportProvider, null, null, 24, null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(locationEngine, "locationEngine");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SearchEngineSettings(@NotNull String accessToken, @NotNull LocationEngine locationEngine, @Nullable ViewportProvider viewportProvider, @NotNull String geocodingEndpointBaseUrl) {
        this(accessToken, locationEngine, viewportProvider, geocodingEndpointBaseUrl, null, 16, null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(locationEngine, "locationEngine");
        Intrinsics.j(geocodingEndpointBaseUrl, "geocodingEndpointBaseUrl");
    }

    @JvmOverloads
    public SearchEngineSettings(@NotNull String accessToken, @NotNull LocationEngine locationEngine, @Nullable ViewportProvider viewportProvider, @NotNull String geocodingEndpointBaseUrl, @Nullable String str) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(locationEngine, "locationEngine");
        Intrinsics.j(geocodingEndpointBaseUrl, "geocodingEndpointBaseUrl");
        this.accessToken = accessToken;
        this.locationEngine = locationEngine;
        this.viewportProvider = viewportProvider;
        this.geocodingEndpointBaseUrl = geocodingEndpointBaseUrl;
        this.singleBoxSearchBaseUrl = str;
    }

    public /* synthetic */ SearchEngineSettings(String str, LocationEngine locationEngine, ViewportProvider viewportProvider, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? LocationUtilsKt.defaultLocationEngine$default(null, 1, null) : locationEngine, (i7 & 4) != 0 ? null : viewportProvider, (i7 & 8) != 0 ? "https://api.mapbox.com" : str2, (i7 & 16) != 0 ? null : str3);
    }
}
