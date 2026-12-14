package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.search.base.IsoLanguageKt;
import com.mapbox.search.base.utils.extension.DoubleKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.mapbox.search.common.SearchNavigationProfile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001EB¹\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\n\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bJ½\u0001\u00106\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u00107J\t\u00108\u001a\u00020\u000eHÖ\u0001J\u0013\u00109\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010;H\u0096\u0002J\b\u0010<\u001a\u00020\u000eH\u0016J\u0006\u0010=\u001a\u00020>J\b\u0010?\u001a\u00020\u0017H\u0016J\u0019\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u000eHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\u0018\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010+\u001a\u0004\b)\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010+\u001a\u0004\b1\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u00105¨\u0006F"}, d2 = {"Lcom/mapbox/search/CategorySearchOptions;", "Landroid/os/Parcelable;", "proximity", "Lcom/mapbox/geojson/Point;", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "fuzzyMatch", "", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "requestDebounce", "origin", "navigationProfile", "Lcom/mapbox/search/common/NavigationProfile;", "routeOptions", "Lcom/mapbox/search/RouteOptions;", "unsafeParameters", "", "", "ignoreIndexableRecords", "indexableRecordsDistanceThresholdMeters", "", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/BoundingBox;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/common/NavigationProfile;Lcom/mapbox/search/RouteOptions;Ljava/util/Map;ZLjava/lang/Double;)V", "getBoundingBox", "()Lcom/mapbox/geojson/BoundingBox;", "getCountries", "()Ljava/util/List;", "getFuzzyMatch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIgnoreIndexableRecords", "()Z", "getIndexableRecordsDistanceThresholdMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLanguages", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNavigationProfile", "()Lcom/mapbox/search/common/NavigationProfile;", "getOrigin", "()Lcom/mapbox/geojson/Point;", "getProximity", "getRequestDebounce", "getRouteOptions", "()Lcom/mapbox/search/RouteOptions;", "getUnsafeParameters", "()Ljava/util/Map;", "copy", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/BoundingBox;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/common/NavigationProfile;Lcom/mapbox/search/RouteOptions;Ljava/util/Map;ZLjava/lang/Double;)Lcom/mapbox/search/CategorySearchOptions;", "describeContents", "equals", "other", "", "hashCode", "toBuilder", "Lcom/mapbox/search/CategorySearchOptions$Builder;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CategorySearchOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CategorySearchOptions> CREATOR = new Creator();

    @Nullable
    private final BoundingBox boundingBox;

    @Nullable
    private final List<Country> countries;

    @Nullable
    private final Boolean fuzzyMatch;
    private final boolean ignoreIndexableRecords;

    @Nullable
    private final Double indexableRecordsDistanceThresholdMeters;

    @Nullable
    private final List<Language> languages;

    @Nullable
    private final Integer limit;

    @Nullable
    private final SearchNavigationProfile navigationProfile;

    @Nullable
    private final Point origin;

    @Nullable
    private final Point proximity;

    @Nullable
    private final Integer requestDebounce;

    @Nullable
    private final RouteOptions routeOptions;

    @Nullable
    private final Map<String, String> unsafeParameters;

    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\"\u001a\u00020\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0#\"\u00020\n¢\u0006\u0002\u0010$J\u0014\u0010\b\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\fJ\u0015\u0010\u000f\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010&J\u001f\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130#\"\u00020\u0013¢\u0006\u0002\u0010'J\u0014\u0010\u0012\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001a\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/search/CategorySearchOptions$Builder;", "", "options", "Lcom/mapbox/search/CategorySearchOptions;", "(Lcom/mapbox/search/CategorySearchOptions;)V", "()V", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "fuzzyMatch", "", "Ljava/lang/Boolean;", "ignoreIndexableRecords", "indexableRecordsDistanceThresholdMeters", "", "Ljava/lang/Double;", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "Ljava/lang/Integer;", "navigationProfile", "Lcom/mapbox/search/common/NavigationProfile;", "origin", "Lcom/mapbox/geojson/Point;", "proximity", "requestDebounce", "routeOptions", "Lcom/mapbox/search/RouteOptions;", "unsafeParameters", "", "", "build", "", "([Lcom/mapbox/search/common/IsoCountryCode;)Lcom/mapbox/search/CategorySearchOptions$Builder;", "threshold", "(Ljava/lang/Double;)Lcom/mapbox/search/CategorySearchOptions$Builder;", "([Lcom/mapbox/search/common/IsoLanguageCode;)Lcom/mapbox/search/CategorySearchOptions$Builder;", "debounce", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private BoundingBox boundingBox;

        @Nullable
        private List<Country> countries;

        @Nullable
        private Boolean fuzzyMatch;
        private boolean ignoreIndexableRecords;

        @Nullable
        private Double indexableRecordsDistanceThresholdMeters;

        @Nullable
        private List<Language> languages;

        @Nullable
        private Integer limit;

        @Nullable
        private SearchNavigationProfile navigationProfile;

        @Nullable
        private Point origin;

        @Nullable
        private Point proximity;

        @Nullable
        private Integer requestDebounce;

        @Nullable
        private RouteOptions routeOptions;

        @Nullable
        private Map<String, String> unsafeParameters;

        public Builder() {
            this.languages = kotlin.collections.e.e(IsoLanguageKt.defaultLocaleLanguage());
        }

        @NotNull
        public final Builder boundingBox(@NotNull BoundingBox boundingBox) {
            Intrinsics.j(boundingBox, "boundingBox");
            this.boundingBox = boundingBox;
            return this;
        }

        @NotNull
        public final CategorySearchOptions build() {
            return new CategorySearchOptions(this.proximity, this.boundingBox, this.countries, this.fuzzyMatch, this.languages, this.limit, this.requestDebounce, this.origin, this.navigationProfile, this.routeOptions, this.unsafeParameters, this.ignoreIndexableRecords, this.indexableRecordsDistanceThresholdMeters);
        }

        @NotNull
        public final Builder countries(@NotNull Country... countries) {
            Intrinsics.j(countries, "countries");
            this.countries = ArraysKt___ArraysKt.z0(countries);
            return this;
        }

        @NotNull
        public final Builder fuzzyMatch(boolean fuzzyMatch) {
            this.fuzzyMatch = Boolean.valueOf(fuzzyMatch);
            return this;
        }

        @NotNull
        public final Builder ignoreIndexableRecords(boolean ignoreIndexableRecords) {
            this.ignoreIndexableRecords = ignoreIndexableRecords;
            return this;
        }

        @NotNull
        public final Builder indexableRecordsDistanceThresholdMeters(@Nullable Double threshold) {
            this.indexableRecordsDistanceThresholdMeters = threshold;
            return this;
        }

        @NotNull
        public final Builder languages(@NotNull Language... languages) {
            Intrinsics.j(languages, "languages");
            this.languages = ArraysKt___ArraysKt.z0(languages);
            return this;
        }

        @NotNull
        public final Builder limit(int limit) {
            this.limit = Integer.valueOf(limit);
            return this;
        }

        @Reserved(flags = {Reserved.Flags.SBS})
        @NotNull
        public final Builder navigationProfile(@NotNull SearchNavigationProfile navigationProfile) {
            Intrinsics.j(navigationProfile, "navigationProfile");
            this.navigationProfile = navigationProfile;
            return this;
        }

        @Reserved(flags = {Reserved.Flags.SBS})
        @NotNull
        public final Builder origin(@NotNull Point origin) {
            Intrinsics.j(origin, "origin");
            this.origin = origin;
            return this;
        }

        @NotNull
        public final Builder proximity(@Nullable Point proximity) {
            this.proximity = proximity;
            return this;
        }

        @NotNull
        public final Builder requestDebounce(int debounce) {
            this.requestDebounce = Integer.valueOf(debounce);
            return this;
        }

        @Reserved(flags = {Reserved.Flags.SBS})
        @NotNull
        public final Builder routeOptions(@NotNull RouteOptions routeOptions) {
            Intrinsics.j(routeOptions, "routeOptions");
            this.routeOptions = routeOptions;
            return this;
        }

        @NotNull
        public final Builder unsafeParameters(@NotNull Map<String, String> unsafeParameters) {
            Intrinsics.j(unsafeParameters, "unsafeParameters");
            this.unsafeParameters = unsafeParameters;
            return this;
        }

        @NotNull
        public final Builder countries(@NotNull List<Country> countries) {
            Intrinsics.j(countries, "countries");
            this.countries = countries;
            return this;
        }

        @NotNull
        public final Builder languages(@NotNull List<Language> languages) {
            Intrinsics.j(languages, "languages");
            this.languages = languages;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull CategorySearchOptions options) {
            this();
            Intrinsics.j(options, "options");
            this.proximity = options.getProximity();
            this.boundingBox = options.getBoundingBox();
            this.countries = options.getCountries();
            this.fuzzyMatch = options.getFuzzyMatch();
            this.languages = options.getLanguages();
            this.limit = options.getLimit();
            this.requestDebounce = options.getRequestDebounce();
            this.origin = options.getOrigin();
            this.navigationProfile = options.getNavigationProfile();
            this.routeOptions = options.getRouteOptions();
            this.unsafeParameters = options.getUnsafeParameters();
            this.ignoreIndexableRecords = options.getIgnoreIndexableRecords();
            this.indexableRecordsDistanceThresholdMeters = options.getIndexableRecordsDistanceThresholdMeters();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CategorySearchOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CategorySearchOptions createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            LinkedHashMap linkedHashMap;
            Intrinsics.j(parcel, "parcel");
            Point point = (Point) parcel.readSerializable();
            BoundingBox boundingBox = (BoundingBox) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(CategorySearchOptions.class.getClassLoader()));
                }
            }
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i9 = parcel.readInt();
                arrayList2 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList2.add(parcel.readParcelable(CategorySearchOptions.class.getClassLoader()));
                }
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Point point2 = (Point) parcel.readSerializable();
            SearchNavigationProfile searchNavigationProfile = (SearchNavigationProfile) parcel.readParcelable(CategorySearchOptions.class.getClassLoader());
            RouteOptions routeOptionsCreateFromParcel = parcel.readInt() == 0 ? null : RouteOptions.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i11 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            return new CategorySearchOptions(point, boundingBox, arrayList, boolValueOf, arrayList2, numValueOf, numValueOf2, point2, searchNavigationProfile, routeOptionsCreateFromParcel, linkedHashMap, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final CategorySearchOptions[] newArray(int i7) {
            return new CategorySearchOptions[i7];
        }
    }

    @JvmOverloads
    public CategorySearchOptions() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, null, 8191, null);
    }

    public final /* synthetic */ CategorySearchOptions copy(Point proximity, BoundingBox boundingBox, List countries, Boolean fuzzyMatch, List languages, Integer limit, Integer requestDebounce, Point origin, SearchNavigationProfile navigationProfile, RouteOptions routeOptions, Map unsafeParameters, boolean ignoreIndexableRecords, Double indexableRecordsDistanceThresholdMeters) {
        return new CategorySearchOptions(proximity, boundingBox, countries, fuzzyMatch, languages, limit, requestDebounce, origin, navigationProfile, routeOptions, unsafeParameters, ignoreIndexableRecords, indexableRecordsDistanceThresholdMeters);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(CategorySearchOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.CategorySearchOptions");
        }
        CategorySearchOptions categorySearchOptions = (CategorySearchOptions) other;
        return Intrinsics.e(this.proximity, categorySearchOptions.proximity) && Intrinsics.e(this.boundingBox, categorySearchOptions.boundingBox) && Intrinsics.e(this.countries, categorySearchOptions.countries) && Intrinsics.e(this.fuzzyMatch, categorySearchOptions.fuzzyMatch) && Intrinsics.e(this.languages, categorySearchOptions.languages) && Intrinsics.e(this.limit, categorySearchOptions.limit) && Intrinsics.e(this.requestDebounce, categorySearchOptions.requestDebounce) && Intrinsics.e(this.origin, categorySearchOptions.origin) && Intrinsics.e(this.navigationProfile, categorySearchOptions.navigationProfile) && Intrinsics.e(this.routeOptions, categorySearchOptions.routeOptions) && Intrinsics.e(this.unsafeParameters, categorySearchOptions.unsafeParameters) && this.ignoreIndexableRecords == categorySearchOptions.ignoreIndexableRecords && DoubleKt.safeCompareTo(this.indexableRecordsDistanceThresholdMeters, categorySearchOptions.indexableRecordsDistanceThresholdMeters);
    }

    @Nullable
    public final BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @Nullable
    public final List<Country> getCountries() {
        return this.countries;
    }

    @Nullable
    public final Boolean getFuzzyMatch() {
        return this.fuzzyMatch;
    }

    public final boolean getIgnoreIndexableRecords() {
        return this.ignoreIndexableRecords;
    }

    @Nullable
    public final Double getIndexableRecordsDistanceThresholdMeters() {
        return this.indexableRecordsDistanceThresholdMeters;
    }

    @Nullable
    public final List<Language> getLanguages() {
        return this.languages;
    }

    @Nullable
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final SearchNavigationProfile getNavigationProfile() {
        return this.navigationProfile;
    }

    @Nullable
    public final Point getOrigin() {
        return this.origin;
    }

    @Nullable
    public final Point getProximity() {
        return this.proximity;
    }

    @Nullable
    public final Integer getRequestDebounce() {
        return this.requestDebounce;
    }

    @Nullable
    public final RouteOptions getRouteOptions() {
        return this.routeOptions;
    }

    @Nullable
    public final Map<String, String> getUnsafeParameters() {
        return this.unsafeParameters;
    }

    public int hashCode() {
        Point point = this.proximity;
        int iHashCode = (point == null ? 0 : point.hashCode()) * 31;
        BoundingBox boundingBox = this.boundingBox;
        int iHashCode2 = (iHashCode + (boundingBox == null ? 0 : boundingBox.hashCode())) * 31;
        List<Country> list = this.countries;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.fuzzyMatch;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Language> list2 = this.languages;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.limit;
        int iIntValue = (iHashCode5 + (num == null ? 0 : num.intValue())) * 31;
        Integer num2 = this.requestDebounce;
        int iIntValue2 = (iIntValue + (num2 == null ? 0 : num2.intValue())) * 31;
        Point point2 = this.origin;
        int iHashCode6 = (iIntValue2 + (point2 == null ? 0 : point2.hashCode())) * 31;
        SearchNavigationProfile searchNavigationProfile = this.navigationProfile;
        int iHashCode7 = (iHashCode6 + (searchNavigationProfile == null ? 0 : searchNavigationProfile.hashCode())) * 31;
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode8 = (iHashCode7 + (routeOptions == null ? 0 : routeOptions.hashCode())) * 31;
        Map<String, String> map = this.unsafeParameters;
        int iHashCode9 = (((iHashCode8 + (map == null ? 0 : map.hashCode())) * 31) + Boolean.hashCode(this.ignoreIndexableRecords)) * 31;
        Double d7 = this.indexableRecordsDistanceThresholdMeters;
        return iHashCode9 + (d7 != null ? d7.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "CategorySearchOptions(proximity=" + this.proximity + ", boundingBox=" + this.boundingBox + ", countries=" + this.countries + ", fuzzyMatch=" + this.fuzzyMatch + ", languages=" + this.languages + ", limit=" + this.limit + ", requestDebounce=" + this.requestDebounce + ", origin=" + this.origin + ", navigationProfile=" + this.navigationProfile + ", routeOptions=" + this.routeOptions + ", unsafeParameters=" + this.unsafeParameters + ", ignoreIndexableRecords=" + this.ignoreIndexableRecords + ", indexableRecordsDistanceThresholdMeters=" + this.indexableRecordsDistanceThresholdMeters + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.proximity);
        parcel.writeSerializable(this.boundingBox);
        List<Country> list = this.countries;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<Country> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        Boolean bool = this.fuzzyMatch;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<Language> list2 = this.languages;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<Language> it2 = list2.iterator();
            while (it2.hasNext()) {
                parcel.writeParcelable(it2.next(), flags);
            }
        }
        Integer num = this.limit;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.requestDebounce;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeSerializable(this.origin);
        parcel.writeParcelable(this.navigationProfile, flags);
        RouteOptions routeOptions = this.routeOptions;
        if (routeOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            routeOptions.writeToParcel(parcel, flags);
        }
        Map<String, String> map = this.unsafeParameters;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                parcel.writeString(entry.getValue());
            }
        }
        parcel.writeInt(this.ignoreIndexableRecords ? 1 : 0);
        Double d7 = this.indexableRecordsDistanceThresholdMeters;
        if (d7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d7.doubleValue());
        }
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point) {
        this(point, null, null, null, null, null, null, null, null, null, null, false, null, 8190, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox) {
        this(point, boundingBox, null, null, null, null, null, null, null, null, null, false, null, 8188, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list) {
        this(point, boundingBox, list, null, null, null, null, null, null, null, null, false, null, 8184, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool) {
        this(point, boundingBox, list, bool, null, null, null, null, null, null, null, false, null, 8176, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2) {
        this(point, boundingBox, list, bool, list2, null, null, null, null, null, null, false, null, 8160, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num) {
        this(point, boundingBox, list, bool, list2, num, null, null, null, null, null, false, null, 8128, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2) {
        this(point, boundingBox, list, bool, list2, num, num2, null, null, null, null, false, null, 8064, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2) {
        this(point, boundingBox, list, bool, list2, num, num2, point2, null, null, null, false, null, 7936, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationProfile searchNavigationProfile) {
        this(point, boundingBox, list, bool, list2, num, num2, point2, searchNavigationProfile, null, null, false, null, 7680, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationProfile searchNavigationProfile, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions) {
        this(point, boundingBox, list, bool, list2, num, num2, point2, searchNavigationProfile, routeOptions, null, false, null, 7168, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationProfile searchNavigationProfile, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map) {
        this(point, boundingBox, list, bool, list2, num, num2, point2, searchNavigationProfile, routeOptions, map, false, null, 6144, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationProfile searchNavigationProfile, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map, boolean z6) {
        this(point, boundingBox, list, bool, list2, num, num2, point2, searchNavigationProfile, routeOptions, map, z6, null, 4096, null);
    }

    @JvmOverloads
    public CategorySearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationProfile searchNavigationProfile, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map, boolean z6, @Nullable Double d7) {
        this.proximity = point;
        this.boundingBox = boundingBox;
        this.countries = list;
        this.fuzzyMatch = bool;
        this.languages = list2;
        this.limit = num;
        this.requestDebounce = num2;
        this.origin = point2;
        this.navigationProfile = searchNavigationProfile;
        this.routeOptions = routeOptions;
        this.unsafeParameters = map;
        this.ignoreIndexableRecords = z6;
        this.indexableRecordsDistanceThresholdMeters = d7;
        if (num == null || num.intValue() > 0) {
            if (d7 == null || Double.compare(d7.doubleValue(), 0.0d) >= 0) {
                return;
            }
            throw new IllegalArgumentException(("'indexableRecordsDistanceThresholdMeters' can't be negative (passed value: " + getIndexableRecordsDistanceThresholdMeters() + ')').toString());
        }
        throw new IllegalArgumentException(("'limit' should be greater than 0 (passed value: " + getLimit() + ").").toString());
    }

    public /* synthetic */ CategorySearchOptions(Point point, BoundingBox boundingBox, List list, Boolean bool, List list2, Integer num, Integer num2, Point point2, SearchNavigationProfile searchNavigationProfile, RouteOptions routeOptions, Map map, boolean z6, Double d7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : point, (i7 & 2) != 0 ? null : boundingBox, (i7 & 4) != 0 ? null : list, (i7 & 8) != 0 ? null : bool, (i7 & 16) != 0 ? kotlin.collections.e.e(IsoLanguageKt.defaultLocaleLanguage()) : list2, (i7 & 32) != 0 ? null : num, (i7 & 64) != 0 ? null : num2, (i7 & 128) != 0 ? null : point2, (i7 & 256) != 0 ? null : searchNavigationProfile, (i7 & 512) != 0 ? null : routeOptions, (i7 & 1024) != 0 ? null : map, (i7 & 2048) != 0 ? false : z6, (i7 & 4096) == 0 ? d7 : null);
    }
}
