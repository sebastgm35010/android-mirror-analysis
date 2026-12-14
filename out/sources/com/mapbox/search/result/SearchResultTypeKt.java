package com.mapbox.search.result;

import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.internal.bindgen.ResultType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "Lcom/mapbox/search/result/SearchResultType;", "mapToCore", "Lcom/mapbox/search/internal/bindgen/ResultType;", "Lcom/mapbox/search/base/core/CoreResultType;", "mapToPlatform", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchResultTypeKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SearchResultType.values().length];
            iArr[SearchResultType.COUNTRY.ordinal()] = 1;
            iArr[SearchResultType.REGION.ordinal()] = 2;
            iArr[SearchResultType.POSTCODE.ordinal()] = 3;
            iArr[SearchResultType.BLOCK.ordinal()] = 4;
            iArr[SearchResultType.PLACE.ordinal()] = 5;
            iArr[SearchResultType.DISTRICT.ordinal()] = 6;
            iArr[SearchResultType.LOCALITY.ordinal()] = 7;
            iArr[SearchResultType.NEIGHBORHOOD.ordinal()] = 8;
            iArr[SearchResultType.STREET.ordinal()] = 9;
            iArr[SearchResultType.ADDRESS.ordinal()] = 10;
            iArr[SearchResultType.POI.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[BaseSearchResultType.values().length];
            iArr2[BaseSearchResultType.COUNTRY.ordinal()] = 1;
            iArr2[BaseSearchResultType.REGION.ordinal()] = 2;
            iArr2[BaseSearchResultType.POSTCODE.ordinal()] = 3;
            iArr2[BaseSearchResultType.BLOCK.ordinal()] = 4;
            iArr2[BaseSearchResultType.PLACE.ordinal()] = 5;
            iArr2[BaseSearchResultType.DISTRICT.ordinal()] = 6;
            iArr2[BaseSearchResultType.LOCALITY.ordinal()] = 7;
            iArr2[BaseSearchResultType.NEIGHBORHOOD.ordinal()] = 8;
            iArr2[BaseSearchResultType.STREET.ordinal()] = 9;
            iArr2[BaseSearchResultType.ADDRESS.ordinal()] = 10;
            iArr2[BaseSearchResultType.POI.ordinal()] = 11;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final /* synthetic */ BaseSearchResultType mapToBase(SearchResultType searchResultType) {
        Intrinsics.j(searchResultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[searchResultType.ordinal()]) {
            case 1:
                return BaseSearchResultType.COUNTRY;
            case 2:
                return BaseSearchResultType.REGION;
            case 3:
                return BaseSearchResultType.POSTCODE;
            case 4:
                return BaseSearchResultType.BLOCK;
            case 5:
                return BaseSearchResultType.PLACE;
            case 6:
                return BaseSearchResultType.DISTRICT;
            case 7:
                return BaseSearchResultType.LOCALITY;
            case 8:
                return BaseSearchResultType.NEIGHBORHOOD;
            case 9:
                return BaseSearchResultType.STREET;
            case 10:
                return BaseSearchResultType.ADDRESS;
            case 11:
                return BaseSearchResultType.POI;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final /* synthetic */ ResultType mapToCore(SearchResultType searchResultType) {
        Intrinsics.j(searchResultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[searchResultType.ordinal()]) {
            case 1:
                return ResultType.COUNTRY;
            case 2:
                return ResultType.REGION;
            case 3:
                return ResultType.POSTCODE;
            case 4:
                return ResultType.BLOCK;
            case 5:
                return ResultType.PLACE;
            case 6:
                return ResultType.DISTRICT;
            case 7:
                return ResultType.LOCALITY;
            case 8:
                return ResultType.NEIGHBORHOOD;
            case 9:
                return ResultType.STREET;
            case 10:
                return ResultType.ADDRESS;
            case 11:
                return ResultType.POI;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final /* synthetic */ SearchResultType mapToPlatform(BaseSearchResultType baseSearchResultType) {
        Intrinsics.j(baseSearchResultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[baseSearchResultType.ordinal()]) {
            case 1:
                return SearchResultType.COUNTRY;
            case 2:
                return SearchResultType.REGION;
            case 3:
                return SearchResultType.POSTCODE;
            case 4:
                return SearchResultType.BLOCK;
            case 5:
                return SearchResultType.PLACE;
            case 6:
                return SearchResultType.DISTRICT;
            case 7:
                return SearchResultType.LOCALITY;
            case 8:
                return SearchResultType.NEIGHBORHOOD;
            case 9:
                return SearchResultType.STREET;
            case 10:
                return SearchResultType.ADDRESS;
            case 11:
                return SearchResultType.POI;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
