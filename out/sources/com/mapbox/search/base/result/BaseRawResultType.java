package com.mapbox.search.base.result;

import com.google.android.gms.maps.model.FeatureType;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/base/result/BaseRawResultType;", "", "(Ljava/lang/String;I)V", "isSearchResultType", "", "()Z", "tryMapToSearchResultType", "Lcom/mapbox/search/base/result/BaseSearchResultType;", GrsBaseInfo.CountryCodeSource.UNKNOWN, FeatureType.COUNTRY, "REGION", "PLACE", "DISTRICT", FeatureType.LOCALITY, "NEIGHBORHOOD", "ADDRESS", "POI", "STREET", "POSTCODE", "BLOCK", "CATEGORY", "BRAND", "QUERY", "USER_RECORD", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum BaseRawResultType {
    UNKNOWN,
    COUNTRY,
    REGION,
    PLACE,
    DISTRICT,
    LOCALITY,
    NEIGHBORHOOD,
    ADDRESS,
    POI,
    STREET,
    POSTCODE,
    BLOCK,
    CATEGORY,
    BRAND,
    QUERY,
    USER_RECORD;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseRawResultType.values().length];
            iArr[BaseRawResultType.COUNTRY.ordinal()] = 1;
            iArr[BaseRawResultType.REGION.ordinal()] = 2;
            iArr[BaseRawResultType.PLACE.ordinal()] = 3;
            iArr[BaseRawResultType.DISTRICT.ordinal()] = 4;
            iArr[BaseRawResultType.LOCALITY.ordinal()] = 5;
            iArr[BaseRawResultType.NEIGHBORHOOD.ordinal()] = 6;
            iArr[BaseRawResultType.ADDRESS.ordinal()] = 7;
            iArr[BaseRawResultType.POI.ordinal()] = 8;
            iArr[BaseRawResultType.STREET.ordinal()] = 9;
            iArr[BaseRawResultType.POSTCODE.ordinal()] = 10;
            iArr[BaseRawResultType.BLOCK.ordinal()] = 11;
            iArr[BaseRawResultType.UNKNOWN.ordinal()] = 12;
            iArr[BaseRawResultType.USER_RECORD.ordinal()] = 13;
            iArr[BaseRawResultType.CATEGORY.ordinal()] = 14;
            iArr[BaseRawResultType.BRAND.ordinal()] = 15;
            iArr[BaseRawResultType.QUERY.ordinal()] = 16;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final boolean isSearchResultType() {
        return tryMapToSearchResultType() != null;
    }

    @Nullable
    public final BaseSearchResultType tryMapToSearchResultType() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return BaseSearchResultType.COUNTRY;
            case 2:
                return BaseSearchResultType.REGION;
            case 3:
                return BaseSearchResultType.PLACE;
            case 4:
                return BaseSearchResultType.DISTRICT;
            case 5:
                return BaseSearchResultType.LOCALITY;
            case 6:
                return BaseSearchResultType.NEIGHBORHOOD;
            case 7:
                return BaseSearchResultType.ADDRESS;
            case 8:
                return BaseSearchResultType.POI;
            case 9:
                return BaseSearchResultType.STREET;
            case 10:
                return BaseSearchResultType.POSTCODE;
            case 11:
                return BaseSearchResultType.BLOCK;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
