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
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001HBË\u0001\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\n\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010\u001dJÏ\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\b\u0002\u0010\u001a\u001a\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010:J\t\u0010;\u001a\u00020\u000eHÖ\u0001J\u0013\u0010<\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010>H\u0096\u0002J\b\u0010?\u001a\u00020\u000eH\u0016J\u0006\u0010@\u001a\u00020AJ\b\u0010B\u001a\u00020\u0019H\u0016J\u0019\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u000eHÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010-\u001a\u0004\b3\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u001f\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b7\u00108¨\u0006I"}, d2 = {"Lcom/mapbox/search/SearchOptions;", "Landroid/os/Parcelable;", "proximity", "Lcom/mapbox/geojson/Point;", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "fuzzyMatch", "", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "types", "Lcom/mapbox/search/QueryType;", "requestDebounce", "origin", "navigationOptions", "Lcom/mapbox/search/SearchNavigationOptions;", "routeOptions", "Lcom/mapbox/search/RouteOptions;", "unsafeParameters", "", "", "ignoreIndexableRecords", "indexableRecordsDistanceThresholdMeters", "", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/BoundingBox;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/SearchNavigationOptions;Lcom/mapbox/search/RouteOptions;Ljava/util/Map;ZLjava/lang/Double;)V", "getBoundingBox", "()Lcom/mapbox/geojson/BoundingBox;", "getCountries", "()Ljava/util/List;", "getFuzzyMatch", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getIgnoreIndexableRecords", "()Z", "getIndexableRecordsDistanceThresholdMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLanguages", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNavigationOptions", "()Lcom/mapbox/search/SearchNavigationOptions;", "getOrigin", "()Lcom/mapbox/geojson/Point;", "getProximity", "getRequestDebounce", "getRouteOptions", "()Lcom/mapbox/search/RouteOptions;", "getTypes", "getUnsafeParameters", "()Ljava/util/Map;", "copy", "(Lcom/mapbox/geojson/Point;Lcom/mapbox/geojson/BoundingBox;Ljava/util/List;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/SearchNavigationOptions;Lcom/mapbox/search/RouteOptions;Ljava/util/Map;ZLjava/lang/Double;)Lcom/mapbox/search/SearchOptions;", "describeContents", "equals", "other", "", "hashCode", "toBuilder", "Lcom/mapbox/search/SearchOptions$Builder;", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Builder", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchOptions implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchOptions> CREATOR = new Creator();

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
    private final SearchNavigationOptions navigationOptions;

    @Nullable
    private final Point origin;

    @Nullable
    private final Point proximity;

    @Nullable
    private final Integer requestDebounce;

    @Nullable
    private final RouteOptions routeOptions;

    @Nullable
    private final List<QueryType> types;

    @Nullable
    private final Map<String, String> unsafeParameters;

    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010$\u001a\u00020\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0%\"\u00020\n¢\u0006\u0002\u0010&J\u0014\u0010\b\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\fJ\u0015\u0010\u000f\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010(J\u001f\u0010\u0012\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130%\"\u00020\u0013¢\u0006\u0002\u0010)J\u0014\u0010\u0012\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0015J\u0010\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001f\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0%\"\u00020 ¢\u0006\u0002\u0010+J\u0014\u0010\u001f\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\tJ\u001a\u0010!\u001a\u00020\u00002\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\"R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/mapbox/search/SearchOptions$Builder;", "", "options", "Lcom/mapbox/search/SearchOptions;", "(Lcom/mapbox/search/SearchOptions;)V", "()V", "boundingBox", "Lcom/mapbox/geojson/BoundingBox;", "countries", "", "Lcom/mapbox/search/common/IsoCountryCode;", "fuzzyMatch", "", "Ljava/lang/Boolean;", "ignoreIndexableRecords", "indexableRecordsDistanceThresholdMeters", "", "Ljava/lang/Double;", "languages", "Lcom/mapbox/search/common/IsoLanguageCode;", MapboxMap.QFE_LIMIT, "", "Ljava/lang/Integer;", "navigationOptions", "Lcom/mapbox/search/SearchNavigationOptions;", "origin", "Lcom/mapbox/geojson/Point;", "proximity", "requestDebounce", "routeOptions", "Lcom/mapbox/search/RouteOptions;", "types", "Lcom/mapbox/search/QueryType;", "unsafeParameters", "", "", "build", "", "([Lcom/mapbox/search/common/IsoCountryCode;)Lcom/mapbox/search/SearchOptions$Builder;", "threshold", "(Ljava/lang/Double;)Lcom/mapbox/search/SearchOptions$Builder;", "([Lcom/mapbox/search/common/IsoLanguageCode;)Lcom/mapbox/search/SearchOptions$Builder;", "debounce", "([Lcom/mapbox/search/QueryType;)Lcom/mapbox/search/SearchOptions$Builder;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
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
        private SearchNavigationOptions navigationOptions;

        @Nullable
        private Point origin;

        @Nullable
        private Point proximity;

        @Nullable
        private Integer requestDebounce;

        @Nullable
        private RouteOptions routeOptions;

        @Nullable
        private List<? extends QueryType> types;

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
        public final SearchOptions build() {
            return new SearchOptions(this.proximity, this.boundingBox, this.countries, this.fuzzyMatch, this.languages, this.limit, this.types, this.requestDebounce, this.origin, this.navigationOptions, this.routeOptions, this.unsafeParameters, this.ignoreIndexableRecords, this.indexableRecordsDistanceThresholdMeters);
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
        public final Builder navigationOptions(@NotNull SearchNavigationOptions navigationOptions) {
            Intrinsics.j(navigationOptions, "navigationOptions");
            this.navigationOptions = navigationOptions;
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
        public final Builder types(@NotNull QueryType... types) {
            Intrinsics.j(types, "types");
            this.types = ArraysKt___ArraysKt.z0(types);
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

        @NotNull
        public final Builder types(@NotNull List<? extends QueryType> types) {
            Intrinsics.j(types, "types");
            this.types = types;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull SearchOptions options) {
            this();
            Intrinsics.j(options, "options");
            this.proximity = options.getProximity();
            this.boundingBox = options.getBoundingBox();
            this.countries = options.getCountries();
            this.fuzzyMatch = options.getFuzzyMatch();
            this.languages = options.getLanguages();
            this.limit = options.getLimit();
            this.types = options.getTypes();
            this.requestDebounce = options.getRequestDebounce();
            this.origin = options.getOrigin();
            this.navigationOptions = options.getNavigationOptions();
            this.routeOptions = options.getRouteOptions();
            this.unsafeParameters = options.getUnsafeParameters();
            this.ignoreIndexableRecords = options.getIgnoreIndexableRecords();
            this.indexableRecordsDistanceThresholdMeters = options.getIndexableRecordsDistanceThresholdMeters();
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchOptions createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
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
                    arrayList.add(parcel.readParcelable(SearchOptions.class.getClassLoader()));
                }
            }
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i9 = parcel.readInt();
                arrayList2 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList2.add(parcel.readParcelable(SearchOptions.class.getClassLoader()));
                }
            }
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i11 = parcel.readInt();
                arrayList3 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList3.add(QueryType.valueOf(parcel.readString()));
                }
            }
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Point point2 = (Point) parcel.readSerializable();
            SearchNavigationOptions searchNavigationOptionsCreateFromParcel = parcel.readInt() == 0 ? null : SearchNavigationOptions.CREATOR.createFromParcel(parcel);
            RouteOptions routeOptionsCreateFromParcel = parcel.readInt() == 0 ? null : RouteOptions.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i13 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new SearchOptions(point, boundingBox, arrayList, boolValueOf, arrayList2, numValueOf, arrayList3, numValueOf2, point2, searchNavigationOptionsCreateFromParcel, routeOptionsCreateFromParcel, linkedHashMap, parcel.readInt() != 0, parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchOptions[] newArray(int i7) {
            return new SearchOptions[i7];
        }
    }

    @JvmOverloads
    public SearchOptions() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, false, null, 16383, null);
    }

    public final /* synthetic */ SearchOptions copy(Point proximity, BoundingBox boundingBox, List countries, Boolean fuzzyMatch, List languages, Integer limit, List types, Integer requestDebounce, Point origin, SearchNavigationOptions navigationOptions, RouteOptions routeOptions, Map unsafeParameters, boolean ignoreIndexableRecords, Double indexableRecordsDistanceThresholdMeters) {
        return new SearchOptions(proximity, boundingBox, countries, fuzzyMatch, languages, limit, types, requestDebounce, origin, navigationOptions, routeOptions, unsafeParameters, ignoreIndexableRecords, indexableRecordsDistanceThresholdMeters);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.SearchOptions");
        }
        SearchOptions searchOptions = (SearchOptions) other;
        return Intrinsics.e(this.proximity, searchOptions.proximity) && Intrinsics.e(this.boundingBox, searchOptions.boundingBox) && Intrinsics.e(this.countries, searchOptions.countries) && Intrinsics.e(this.fuzzyMatch, searchOptions.fuzzyMatch) && Intrinsics.e(this.languages, searchOptions.languages) && Intrinsics.e(this.limit, searchOptions.limit) && Intrinsics.e(this.types, searchOptions.types) && Intrinsics.e(this.requestDebounce, searchOptions.requestDebounce) && Intrinsics.e(this.origin, searchOptions.origin) && Intrinsics.e(this.navigationOptions, searchOptions.navigationOptions) && Intrinsics.e(this.routeOptions, searchOptions.routeOptions) && Intrinsics.e(this.unsafeParameters, searchOptions.unsafeParameters) && this.ignoreIndexableRecords == searchOptions.ignoreIndexableRecords && DoubleKt.safeCompareTo(this.indexableRecordsDistanceThresholdMeters, searchOptions.indexableRecordsDistanceThresholdMeters);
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
    public final SearchNavigationOptions getNavigationOptions() {
        return this.navigationOptions;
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
    public final List<QueryType> getTypes() {
        return this.types;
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
        List<QueryType> list3 = this.types;
        int iHashCode6 = (iIntValue + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num2 = this.requestDebounce;
        int iIntValue2 = (iHashCode6 + (num2 == null ? 0 : num2.intValue())) * 31;
        Point point2 = this.origin;
        int iHashCode7 = (iIntValue2 + (point2 == null ? 0 : point2.hashCode())) * 31;
        SearchNavigationOptions searchNavigationOptions = this.navigationOptions;
        int iHashCode8 = (iHashCode7 + (searchNavigationOptions == null ? 0 : searchNavigationOptions.hashCode())) * 31;
        RouteOptions routeOptions = this.routeOptions;
        int iHashCode9 = (iHashCode8 + (routeOptions == null ? 0 : routeOptions.hashCode())) * 31;
        Map<String, String> map = this.unsafeParameters;
        int iHashCode10 = (((iHashCode9 + (map == null ? 0 : map.hashCode())) * 31) + Boolean.hashCode(this.ignoreIndexableRecords)) * 31;
        Double d7 = this.indexableRecordsDistanceThresholdMeters;
        return iHashCode10 + (d7 != null ? d7.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this);
    }

    @NotNull
    public String toString() {
        return "SearchOptions(proximity=" + this.proximity + ", boundingBox=" + this.boundingBox + ", countries=" + this.countries + ", fuzzyMatch=" + this.fuzzyMatch + ", languages=" + this.languages + ", limit=" + this.limit + ", types=" + this.types + ", requestDebounce=" + this.requestDebounce + ", origin=" + this.origin + ", navigationOptions=" + this.navigationOptions + ", routeOptions=" + this.routeOptions + ", unsafeParameters=" + this.unsafeParameters + ", ignoreIndexableRecords=" + this.ignoreIndexableRecords + ", indexableRecordsDistanceThresholdMeters=" + this.indexableRecordsDistanceThresholdMeters + ')';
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
        List<QueryType> list3 = this.types;
        if (list3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list3.size());
            Iterator<QueryType> it3 = list3.iterator();
            while (it3.hasNext()) {
                parcel.writeString(it3.next().name());
            }
        }
        Integer num2 = this.requestDebounce;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeSerializable(this.origin);
        SearchNavigationOptions searchNavigationOptions = this.navigationOptions;
        if (searchNavigationOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            searchNavigationOptions.writeToParcel(parcel, flags);
        }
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
    public SearchOptions(@Nullable Point point) {
        this(point, null, null, null, null, null, null, null, null, null, null, null, false, null, 16382, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox) {
        this(point, boundingBox, null, null, null, null, null, null, null, null, null, null, false, null, 16380, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list) {
        this(point, boundingBox, list, null, null, null, null, null, null, null, null, null, false, null, 16376, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool) {
        this(point, boundingBox, list, bool, null, null, null, null, null, null, null, null, false, null, 16368, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2) {
        this(point, boundingBox, list, bool, list2, null, null, null, null, null, null, null, false, null, 16352, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num) {
        this(point, boundingBox, list, bool, list2, num, null, null, null, null, null, null, false, null, 16320, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3) {
        this(point, boundingBox, list, bool, list2, num, list3, null, null, null, null, null, false, null, 16256, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, null, null, null, null, false, null, 16128, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, point2, null, null, null, false, null, 15872, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationOptions searchNavigationOptions) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, point2, searchNavigationOptions, null, null, false, null, 15360, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationOptions searchNavigationOptions, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, point2, searchNavigationOptions, routeOptions, null, false, null, 14336, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationOptions searchNavigationOptions, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, point2, searchNavigationOptions, routeOptions, map, false, null, 12288, null);
    }

    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationOptions searchNavigationOptions, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map, boolean z6) {
        this(point, boundingBox, list, bool, list2, num, list3, num2, point2, searchNavigationOptions, routeOptions, map, z6, null, 8192, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SearchOptions(@Nullable Point point, @Nullable BoundingBox boundingBox, @Nullable List<Country> list, @Nullable Boolean bool, @Nullable List<Language> list2, @Nullable Integer num, @Nullable List<? extends QueryType> list3, @Nullable Integer num2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable Point point2, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable SearchNavigationOptions searchNavigationOptions, @Reserved(flags = {Reserved.Flags.SBS}) @Nullable RouteOptions routeOptions, @Nullable Map<String, String> map, boolean z6, @Nullable Double d7) {
        this.proximity = point;
        this.boundingBox = boundingBox;
        this.countries = list;
        this.fuzzyMatch = bool;
        this.languages = list2;
        this.limit = num;
        this.types = list3;
        this.requestDebounce = num2;
        this.origin = point2;
        this.navigationOptions = searchNavigationOptions;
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

    public /* synthetic */ SearchOptions(Point point, BoundingBox boundingBox, List list, Boolean bool, List list2, Integer num, List list3, Integer num2, Point point2, SearchNavigationOptions searchNavigationOptions, RouteOptions routeOptions, Map map, boolean z6, Double d7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : point, (i7 & 2) != 0 ? null : boundingBox, (i7 & 4) != 0 ? null : list, (i7 & 8) != 0 ? null : bool, (i7 & 16) != 0 ? kotlin.collections.e.e(IsoLanguageKt.defaultLocaleLanguage()) : list2, (i7 & 32) != 0 ? null : num, (i7 & 64) != 0 ? null : list3, (i7 & 128) != 0 ? null : num2, (i7 & 256) != 0 ? null : point2, (i7 & 512) != 0 ? null : searchNavigationOptions, (i7 & 1024) != 0 ? null : routeOptions, (i7 & 2048) != 0 ? null : map, (i7 & 4096) != 0 ? false : z6, (i7 & 8192) == 0 ? d7 : null);
    }
}
