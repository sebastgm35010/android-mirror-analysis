package com.mapbox.search.base.result;

import com.mapbox.search.internal.bindgen.ResultType;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00020\u0007\u001a\u0010\u0010\b\u001a\u00020\u0002*\u00060\tj\u0002`\nH\u0000\u001a\u0010\u0010\u000b\u001a\u00060\tj\u0002`\n*\u00020\u0002H\u0000\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\f"}, d2 = {"ALLOWED_MULTI_PLACE_TYPES", "", "Lcom/mapbox/search/base/result/BaseRawResultType;", "getALLOWED_MULTI_PLACE_TYPES", "()Ljava/util/List;", "isValidMultiType", "", "", "mapToBase", "Lcom/mapbox/search/internal/bindgen/ResultType;", "Lcom/mapbox/search/base/core/CoreResultType;", "mapToCore", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseRawResultTypeKt {

    @NotNull
    private static final List<BaseRawResultType> ALLOWED_MULTI_PLACE_TYPES = f.n(BaseRawResultType.COUNTRY, BaseRawResultType.REGION, BaseRawResultType.POSTCODE, BaseRawResultType.DISTRICT, BaseRawResultType.PLACE, BaseRawResultType.LOCALITY);

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BaseRawResultType.values().length];
            iArr[BaseRawResultType.UNKNOWN.ordinal()] = 1;
            iArr[BaseRawResultType.COUNTRY.ordinal()] = 2;
            iArr[BaseRawResultType.REGION.ordinal()] = 3;
            iArr[BaseRawResultType.PLACE.ordinal()] = 4;
            iArr[BaseRawResultType.DISTRICT.ordinal()] = 5;
            iArr[BaseRawResultType.LOCALITY.ordinal()] = 6;
            iArr[BaseRawResultType.NEIGHBORHOOD.ordinal()] = 7;
            iArr[BaseRawResultType.ADDRESS.ordinal()] = 8;
            iArr[BaseRawResultType.POI.ordinal()] = 9;
            iArr[BaseRawResultType.CATEGORY.ordinal()] = 10;
            iArr[BaseRawResultType.BRAND.ordinal()] = 11;
            iArr[BaseRawResultType.USER_RECORD.ordinal()] = 12;
            iArr[BaseRawResultType.STREET.ordinal()] = 13;
            iArr[BaseRawResultType.POSTCODE.ordinal()] = 14;
            iArr[BaseRawResultType.BLOCK.ordinal()] = 15;
            iArr[BaseRawResultType.QUERY.ordinal()] = 16;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ResultType.values().length];
            iArr2[ResultType.UNKNOWN.ordinal()] = 1;
            iArr2[ResultType.COUNTRY.ordinal()] = 2;
            iArr2[ResultType.REGION.ordinal()] = 3;
            iArr2[ResultType.PLACE.ordinal()] = 4;
            iArr2[ResultType.DISTRICT.ordinal()] = 5;
            iArr2[ResultType.LOCALITY.ordinal()] = 6;
            iArr2[ResultType.NEIGHBORHOOD.ordinal()] = 7;
            iArr2[ResultType.ADDRESS.ordinal()] = 8;
            iArr2[ResultType.POI.ordinal()] = 9;
            iArr2[ResultType.BRAND.ordinal()] = 10;
            iArr2[ResultType.CATEGORY.ordinal()] = 11;
            iArr2[ResultType.USER_RECORD.ordinal()] = 12;
            iArr2[ResultType.STREET.ordinal()] = 13;
            iArr2[ResultType.POSTCODE.ordinal()] = 14;
            iArr2[ResultType.BLOCK.ordinal()] = 15;
            iArr2[ResultType.QUERY.ordinal()] = 16;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final List<BaseRawResultType> getALLOWED_MULTI_PLACE_TYPES() {
        return ALLOWED_MULTI_PLACE_TYPES;
    }

    public static final boolean isValidMultiType(@NotNull Collection<? extends BaseRawResultType> collection) {
        Intrinsics.j(collection, "<this>");
        return (collection.isEmpty() ^ true) && (ALLOWED_MULTI_PLACE_TYPES.containsAll(collection) || collection.size() == 1);
    }

    @NotNull
    public static final BaseRawResultType mapToBase(@NotNull ResultType resultType) {
        Intrinsics.j(resultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[resultType.ordinal()]) {
            case 1:
                return BaseRawResultType.UNKNOWN;
            case 2:
                return BaseRawResultType.COUNTRY;
            case 3:
                return BaseRawResultType.REGION;
            case 4:
                return BaseRawResultType.PLACE;
            case 5:
                return BaseRawResultType.DISTRICT;
            case 6:
                return BaseRawResultType.LOCALITY;
            case 7:
                return BaseRawResultType.NEIGHBORHOOD;
            case 8:
                return BaseRawResultType.ADDRESS;
            case 9:
                return BaseRawResultType.POI;
            case 10:
                return BaseRawResultType.BRAND;
            case 11:
                return BaseRawResultType.CATEGORY;
            case 12:
                return BaseRawResultType.USER_RECORD;
            case 13:
                return BaseRawResultType.STREET;
            case 14:
                return BaseRawResultType.POSTCODE;
            case 15:
                return BaseRawResultType.BLOCK;
            case 16:
                return BaseRawResultType.QUERY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final ResultType mapToCore(@NotNull BaseRawResultType baseRawResultType) {
        Intrinsics.j(baseRawResultType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[baseRawResultType.ordinal()]) {
            case 1:
                return ResultType.UNKNOWN;
            case 2:
                return ResultType.COUNTRY;
            case 3:
                return ResultType.REGION;
            case 4:
                return ResultType.PLACE;
            case 5:
                return ResultType.DISTRICT;
            case 6:
                return ResultType.LOCALITY;
            case 7:
                return ResultType.NEIGHBORHOOD;
            case 8:
                return ResultType.ADDRESS;
            case 9:
                return ResultType.POI;
            case 10:
                return ResultType.CATEGORY;
            case 11:
                return ResultType.BRAND;
            case 12:
                return ResultType.USER_RECORD;
            case 13:
                return ResultType.STREET;
            case 14:
                return ResultType.POSTCODE;
            case 15:
                return ResultType.BLOCK;
            case 16:
                return ResultType.QUERY;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
