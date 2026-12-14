package com.mapbox.search;

import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.search.base.logger.LogKt;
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
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\u0007\u001a\u00060\bj\u0002`\t*\u00020\nH\u0000\u001a\u0010\u0010\u000b\u001a\u00020\n*\u00060\bj\u0002`\tH\u0000¨\u0006\f"}, d2 = {"defaultSearchOptionsLanguage", "", "Lcom/mapbox/search/common/IsoLanguageCode;", "validateLimit", "", MapboxMap.QFE_LIMIT, "(Ljava/lang/Integer;)Ljava/lang/Integer;", "mapToCore", "Lcom/mapbox/search/internal/bindgen/SearchOptions;", "Lcom/mapbox/search/base/core/CoreSearchOptions;", "Lcom/mapbox/search/SearchOptions;", "mapToPlatform", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchOptionsKt {
    public static final /* synthetic */ com.mapbox.search.internal.bindgen.SearchOptions mapToCore(SearchOptions searchOptions) {
        SearchNavigationProfile navigationProfile;
        EtaType etaType;
        ArrayList arrayList;
        ArrayList arrayList2;
        RouteOptions.Deviation deviation;
        RouteOptions.Deviation.SarType sarType;
        Intrinsics.j(searchOptions, "<this>");
        Point proximity = searchOptions.getProximity();
        Point origin = searchOptions.getOrigin();
        SearchNavigationOptions navigationOptions = searchOptions.getNavigationOptions();
        HashMap map = null;
        String rawName = (navigationOptions == null || (navigationProfile = navigationOptions.getNavigationProfile()) == null) ? null : navigationProfile.getRawName();
        SearchNavigationOptions navigationOptions2 = searchOptions.getNavigationOptions();
        String rawName2 = (navigationOptions2 == null || (etaType = navigationOptions2.getEtaType()) == null) ? null : etaType.getRawName();
        BoundingBox boundingBox = searchOptions.getBoundingBox();
        LonLatBBox lonLatBBoxMapToCore = boundingBox == null ? null : BoundingBoxKt.mapToCore(boundingBox);
        List<Country> countries = searchOptions.getCountries();
        if (countries == null) {
            arrayList = null;
        } else {
            List<Country> list = countries;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList3.add(((Country) it.next()).getCode());
            }
            arrayList = arrayList3;
        }
        Boolean fuzzyMatch = searchOptions.getFuzzyMatch();
        List<Language> languages = searchOptions.getLanguages();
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
        Integer limit = searchOptions.getLimit();
        List<QueryType> types = searchOptions.getTypes();
        List listMapToCoreTypes = types == null ? null : QueryTypeKt.mapToCoreTypes(types);
        boolean ignoreIndexableRecords = searchOptions.getIgnoreIndexableRecords();
        Double indexableRecordsDistanceThresholdMeters = searchOptions.getIndexableRecordsDistanceThresholdMeters();
        Integer requestDebounce = searchOptions.getRequestDebounce();
        RouteOptions routeOptions = searchOptions.getRouteOptions();
        List<Point> route = routeOptions == null ? null : routeOptions.getRoute();
        RouteOptions routeOptions2 = searchOptions.getRouteOptions();
        String rawName3 = (routeOptions2 == null || (deviation = routeOptions2.getDeviation()) == null || (sarType = deviation.getSarType()) == null) ? null : sarType.getRawName();
        RouteOptions routeOptions3 = searchOptions.getRouteOptions();
        Double dValueOf = routeOptions3 == null ? null : Double.valueOf(routeOptions3.getTimeDeviationMinutes$mapbox_search_android_ndk27_release());
        Map<String, String> unsafeParameters = searchOptions.getUnsafeParameters();
        if (unsafeParameters != null) {
            map = unsafeParameters instanceof HashMap ? (HashMap) unsafeParameters : null;
            if (map == null) {
                map = new HashMap(unsafeParameters);
            }
        }
        return new com.mapbox.search.internal.bindgen.SearchOptions(proximity, origin, rawName, rawName2, lonLatBBoxMapToCore, arrayList, fuzzyMatch, arrayList2, limit, listMapToCoreTypes, ignoreIndexableRecords, indexableRecordsDistanceThresholdMeters, requestDebounce, route, rawName3, dValueOf, map);
    }

    public static final /* synthetic */ SearchOptions mapToPlatform(com.mapbox.search.internal.bindgen.SearchOptions searchOptions) {
        ArrayList arrayList;
        ArrayList arrayList2;
        SearchNavigationOptions searchNavigationOptions;
        RouteOptions routeOptions;
        Intrinsics.j(searchOptions, "<this>");
        Point proximity = searchOptions.getProximity();
        LonLatBBox bbox = searchOptions.getBbox();
        BoundingBox boundingBoxMapToPlatform = bbox == null ? null : BoundingBoxKt.mapToPlatform(bbox);
        List<String> countries = searchOptions.getCountries();
        if (countries == null) {
            arrayList = null;
        } else {
            List<String> list = countries;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(list, 10));
            for (String it : list) {
                Intrinsics.i(it, "it");
                arrayList3.add(new Country(it));
            }
            arrayList = arrayList3;
        }
        Boolean fuzzyMatch = searchOptions.getFuzzyMatch();
        List<String> language = searchOptions.getLanguage();
        if (language == null) {
            arrayList2 = null;
        } else {
            List<String> list2 = language;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(list2, 10));
            for (String it2 : list2) {
                Intrinsics.i(it2, "it");
                arrayList4.add(new Language(it2));
            }
            arrayList2 = arrayList4;
        }
        Integer numValidateLimit = validateLimit(searchOptions.getLimit());
        List<com.mapbox.search.internal.bindgen.QueryType> types = searchOptions.getTypes();
        List listMapToPlatformTypes = types == null ? null : QueryTypeKt.mapToPlatformTypes(types);
        Integer requestDebounce = searchOptions.getRequestDebounce();
        Point origin = searchOptions.getOrigin();
        String navProfile = searchOptions.getNavProfile();
        if (navProfile == null) {
            searchNavigationOptions = null;
        } else {
            SearchNavigationProfile searchNavigationProfile = new SearchNavigationProfile(navProfile);
            String etaType = searchOptions.getEtaType();
            searchNavigationOptions = new SearchNavigationOptions(searchNavigationProfile, etaType == null ? null : new EtaType(etaType));
        }
        if (searchOptions.getRoute() == null || searchOptions.getTimeDeviation() == null) {
            routeOptions = null;
        } else {
            List<Point> route = searchOptions.getRoute();
            Intrinsics.g(route);
            Intrinsics.i(route, "route!!");
            RouteOptions.Deviation.Time.Companion companion = RouteOptions.Deviation.Time.INSTANCE;
            Double timeDeviation = searchOptions.getTimeDeviation();
            Intrinsics.g(timeDeviation);
            Intrinsics.i(timeDeviation, "timeDeviation!!");
            double dDoubleValue = timeDeviation.doubleValue();
            String sarType = searchOptions.getSarType();
            routeOptions = new RouteOptions(route, companion.fromMinutes(dDoubleValue, sarType == null ? null : new RouteOptions.Deviation.SarType(sarType)));
        }
        return new SearchOptions(proximity, boundingBoxMapToPlatform, arrayList, fuzzyMatch, arrayList2, numValidateLimit, listMapToPlatformTypes, requestDebounce, origin, searchNavigationOptions, routeOptions, searchOptions.getAddonAPI(), searchOptions.getIgnoreUR(), searchOptions.getUrDistanceThreshold());
    }

    public static final /* synthetic */ Integer validateLimit(Integer num) {
        if (num == null || num.intValue() > 0) {
            return num;
        }
        LogKt.logw$default(("Provided limit should be greater than 0 (was found: " + num + ").").toString(), null, 2, null);
        return null;
    }
}
