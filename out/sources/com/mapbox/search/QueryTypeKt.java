package com.mapbox.search;

import com.mapbox.search.base.logger.LogKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000\u001a \u0010\u0004\u001a\u000e\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0018\u00010\u0005*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u0003*\u00060\u0001j\u0002`\u0002H\u0000\u001a \u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005*\u000e\u0012\b\u0012\u00060\u0001j\u0002`\u0002\u0018\u00010\u0005H\u0000¨\u0006\b"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/QueryType;", "Lcom/mapbox/search/base/core/CoreQueryType;", "Lcom/mapbox/search/QueryType;", "mapToCoreTypes", "", "mapToPlatform", "mapToPlatformTypes", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class QueryTypeKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QueryType.values().length];
            iArr[QueryType.COUNTRY.ordinal()] = 1;
            iArr[QueryType.REGION.ordinal()] = 2;
            iArr[QueryType.POSTCODE.ordinal()] = 3;
            iArr[QueryType.DISTRICT.ordinal()] = 4;
            iArr[QueryType.PLACE.ordinal()] = 5;
            iArr[QueryType.LOCALITY.ordinal()] = 6;
            iArr[QueryType.NEIGHBORHOOD.ordinal()] = 7;
            iArr[QueryType.STREET.ordinal()] = 8;
            iArr[QueryType.ADDRESS.ordinal()] = 9;
            iArr[QueryType.POI.ordinal()] = 10;
            iArr[QueryType.CATEGORY.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.mapbox.search.internal.bindgen.QueryType.values().length];
            iArr2[com.mapbox.search.internal.bindgen.QueryType.COUNTRY.ordinal()] = 1;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.REGION.ordinal()] = 2;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.POSTCODE.ordinal()] = 3;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.DISTRICT.ordinal()] = 4;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.PLACE.ordinal()] = 5;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.LOCALITY.ordinal()] = 6;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.NEIGHBORHOOD.ordinal()] = 7;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.STREET.ordinal()] = 8;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.ADDRESS.ordinal()] = 9;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.POI.ordinal()] = 10;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.CATEGORY.ordinal()] = 11;
            iArr2[com.mapbox.search.internal.bindgen.QueryType.BRAND.ordinal()] = 12;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final /* synthetic */ com.mapbox.search.internal.bindgen.QueryType mapToCore(QueryType queryType) {
        Intrinsics.j(queryType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[queryType.ordinal()]) {
            case 1:
                return com.mapbox.search.internal.bindgen.QueryType.COUNTRY;
            case 2:
                return com.mapbox.search.internal.bindgen.QueryType.REGION;
            case 3:
                return com.mapbox.search.internal.bindgen.QueryType.POSTCODE;
            case 4:
                return com.mapbox.search.internal.bindgen.QueryType.DISTRICT;
            case 5:
                return com.mapbox.search.internal.bindgen.QueryType.PLACE;
            case 6:
                return com.mapbox.search.internal.bindgen.QueryType.LOCALITY;
            case 7:
                return com.mapbox.search.internal.bindgen.QueryType.NEIGHBORHOOD;
            case 8:
                return com.mapbox.search.internal.bindgen.QueryType.STREET;
            case 9:
                return com.mapbox.search.internal.bindgen.QueryType.ADDRESS;
            case 10:
                return com.mapbox.search.internal.bindgen.QueryType.POI;
            case 11:
                return com.mapbox.search.internal.bindgen.QueryType.CATEGORY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final /* synthetic */ List mapToCoreTypes(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToCore((QueryType) it.next()));
        }
        return arrayList;
    }

    public static final /* synthetic */ QueryType mapToPlatform(com.mapbox.search.internal.bindgen.QueryType queryType) {
        Intrinsics.j(queryType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[queryType.ordinal()]) {
            case 1:
                return QueryType.COUNTRY;
            case 2:
                return QueryType.REGION;
            case 3:
                return QueryType.POSTCODE;
            case 4:
                return QueryType.DISTRICT;
            case 5:
                return QueryType.PLACE;
            case 6:
                return QueryType.LOCALITY;
            case 7:
                return QueryType.NEIGHBORHOOD;
            case 8:
                return QueryType.STREET;
            case 9:
                return QueryType.ADDRESS;
            case 10:
                return QueryType.POI;
            case 11:
                return QueryType.CATEGORY;
            case 12:
                new IllegalStateException("CoreQueryType.BRAND is not supported".toString(), null);
                LogKt.logw$default("CoreQueryType.BRAND is not supported".toString(), null, 2, null);
                return QueryType.POI;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final /* synthetic */ List mapToPlatformTypes(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToPlatform((com.mapbox.search.internal.bindgen.QueryType) it.next()));
        }
        return arrayList;
    }
}
