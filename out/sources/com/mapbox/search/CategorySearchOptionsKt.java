package com.mapbox.search;

import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.utils.extension.BoundingBoxKt;
import com.mapbox.search.common.Country;
import com.mapbox.search.common.Language;
import com.mapbox.search.common.SearchNavigationProfile;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToCoreCategory", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "Lcom/mapbox/search/CategorySearchOptions;", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CategorySearchOptionsKt {
    public static final /* synthetic */ com.mapbox.search.internal.bindgen.SearchOptions mapToCoreCategory(CategorySearchOptions categorySearchOptions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        RouteOptions.Deviation deviation;
        RouteOptions.Deviation.SarType sarType;
        Intrinsics.j(categorySearchOptions, "<this>");
        Point proximity = categorySearchOptions.getProximity();
        Point origin = categorySearchOptions.getOrigin();
        SearchNavigationProfile navigationProfile = categorySearchOptions.getNavigationProfile();
        HashMap map = null;
        String rawName = navigationProfile == null ? null : navigationProfile.getRawName();
        BoundingBox boundingBox = categorySearchOptions.getBoundingBox();
        LonLatBBox lonLatBBoxMapToCore = boundingBox == null ? null : BoundingBoxKt.mapToCore(boundingBox);
        List<Country> countries = categorySearchOptions.getCountries();
        if (countries == null) {
            arrayList = null;
        } else {
            List<Country> list = countries;
            arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Country) it.next()).getCode());
            }
        }
        Boolean fuzzyMatch = categorySearchOptions.getFuzzyMatch();
        List<Language> languages = categorySearchOptions.getLanguages();
        if (languages == null) {
            arrayList2 = null;
        } else {
            List<Language> list2 = languages;
            arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Language) it2.next()).getCode());
            }
        }
        Integer limit = categorySearchOptions.getLimit();
        boolean ignoreIndexableRecords = categorySearchOptions.getIgnoreIndexableRecords();
        Double indexableRecordsDistanceThresholdMeters = categorySearchOptions.getIndexableRecordsDistanceThresholdMeters();
        Integer requestDebounce = categorySearchOptions.getRequestDebounce();
        RouteOptions routeOptions = categorySearchOptions.getRouteOptions();
        List<Point> route = routeOptions == null ? null : routeOptions.getRoute();
        RouteOptions routeOptions2 = categorySearchOptions.getRouteOptions();
        String rawName2 = (routeOptions2 == null || (deviation = routeOptions2.getDeviation()) == null || (sarType = deviation.getSarType()) == null) ? null : sarType.getRawName();
        RouteOptions routeOptions3 = categorySearchOptions.getRouteOptions();
        Double dValueOf = routeOptions3 == null ? null : Double.valueOf(routeOptions3.getTimeDeviationMinutes$mapbox_search_android_ndk27_release());
        Map<String, String> unsafeParameters = categorySearchOptions.getUnsafeParameters();
        if (unsafeParameters != null) {
            map = unsafeParameters instanceof HashMap ? (HashMap) unsafeParameters : null;
            if (map == null) {
                map = new HashMap(unsafeParameters);
            }
        }
        return new com.mapbox.search.internal.bindgen.SearchOptions(proximity, origin, rawName, null, lonLatBBoxMapToCore, arrayList, fuzzyMatch, arrayList2, limit, null, ignoreIndexableRecords, indexableRecordsDistanceThresholdMeters, requestDebounce, route, rawName2, dValueOf, map);
    }
}
