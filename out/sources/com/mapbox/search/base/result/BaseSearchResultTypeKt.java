package com.mapbox.search.base.result;

import com.mapbox.search.internal.bindgen.ResultType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"mapToCore", "Lcom/mapbox/search/internal/bindgen/ResultType;", "Lcom/mapbox/search/base/core/CoreResultType;", "Lcom/mapbox/search/base/result/BaseSearchResultType;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseSearchResultTypeKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseSearchResultType.values().length];
            iArr[BaseSearchResultType.COUNTRY.ordinal()] = 1;
            iArr[BaseSearchResultType.REGION.ordinal()] = 2;
            iArr[BaseSearchResultType.POSTCODE.ordinal()] = 3;
            iArr[BaseSearchResultType.BLOCK.ordinal()] = 4;
            iArr[BaseSearchResultType.PLACE.ordinal()] = 5;
            iArr[BaseSearchResultType.DISTRICT.ordinal()] = 6;
            iArr[BaseSearchResultType.LOCALITY.ordinal()] = 7;
            iArr[BaseSearchResultType.NEIGHBORHOOD.ordinal()] = 8;
            iArr[BaseSearchResultType.STREET.ordinal()] = 9;
            iArr[BaseSearchResultType.ADDRESS.ordinal()] = 10;
            iArr[BaseSearchResultType.POI.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final ResultType mapToCore(@NotNull BaseSearchResultType baseSearchResultType) {
        Intrinsics.j(baseSearchResultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[baseSearchResultType.ordinal()]) {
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
}
