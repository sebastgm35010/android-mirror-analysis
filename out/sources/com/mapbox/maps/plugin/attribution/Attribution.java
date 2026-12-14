package com.mapbox.maps.plugin.attribution;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/plugin/attribution/Attribution;", "", H5PersonalNormalWebCover.KEY_TITLE, "", "url", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "titleAbbreviated", "getTitleAbbreviated", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class Attribution {

    @NotNull
    public static final String ABOUT_MAPS_URL = "https://www.mapbox.com/about/maps/";

    @NotNull
    public static final String ABOUT_TELEMETRY_URL = "https://www.mapbox.com/telemetry/";

    @NotNull
    public static final String OSM = "OpenStreetMap";

    @NotNull
    public static final String OSM_ABBR = "OSM";

    @NotNull
    public static final String PRIVACY_POLICY = "Mapbox Privacy Policy";

    @NotNull
    public static final String PRIVACY_POLICY_URL = "https://www.mapbox.com/legal/privacy#product-privacy-policy/";

    @NotNull
    public static final String TELEMETRY_SETTINGS = "Telemetry Settings";

    @NotNull
    private final String title;

    @NotNull
    private final String url;

    public Attribution(@NotNull String title, @NotNull String url) {
        Intrinsics.j(title, "title");
        Intrinsics.j(url, "url");
        this.title = title;
        this.url = url;
    }

    public static /* synthetic */ Attribution copy$default(Attribution attribution, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = attribution.title;
        }
        if ((i7 & 2) != 0) {
            str2 = attribution.url;
        }
        return attribution.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final Attribution copy(@NotNull String title, @NotNull String url) {
        Intrinsics.j(title, "title");
        Intrinsics.j(url, "url");
        return new Attribution(title, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attribution)) {
            return false;
        }
        Attribution attribution = (Attribution) other;
        return Intrinsics.e(this.title, attribution.title) && Intrinsics.e(this.url, attribution.url);
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleAbbreviated() {
        return Intrinsics.e(this.title, OSM) ? OSM_ABBR : this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "Attribution(title=" + this.title + ", url=" + this.url + ')';
    }
}
