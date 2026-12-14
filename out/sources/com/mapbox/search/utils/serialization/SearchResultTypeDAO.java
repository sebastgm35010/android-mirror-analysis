package com.mapbox.search.utils.serialization;

import com.google.android.gms.maps.model.FeatureType;
import com.mapbox.search.result.SearchResultType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\u0001\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\u0003H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;", "", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/result/SearchResultType;", "(Ljava/lang/String;I)V", SDKConfigParams.KEY_IS_VALID, "", "()Z", "createData", "ADDRESS", "POI", FeatureType.COUNTRY, "REGION", "PLACE", "DISTRICT", FeatureType.LOCALITY, "NEIGHBORHOOD", "STREET", "POSTCODE", "BLOCK", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public enum SearchResultTypeDAO implements DataAccessObject<SearchResultType> {
    ADDRESS,
    POI,
    COUNTRY,
    REGION,
    PLACE,
    DISTRICT,
    LOCALITY,
    NEIGHBORHOOD,
    STREET,
    POSTCODE,
    BLOCK;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;", "type", "Lcom/mapbox/search/result/SearchResultType;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SearchResultType.values().length];
                iArr[SearchResultType.ADDRESS.ordinal()] = 1;
                iArr[SearchResultType.POI.ordinal()] = 2;
                iArr[SearchResultType.COUNTRY.ordinal()] = 3;
                iArr[SearchResultType.REGION.ordinal()] = 4;
                iArr[SearchResultType.PLACE.ordinal()] = 5;
                iArr[SearchResultType.DISTRICT.ordinal()] = 6;
                iArr[SearchResultType.LOCALITY.ordinal()] = 7;
                iArr[SearchResultType.NEIGHBORHOOD.ordinal()] = 8;
                iArr[SearchResultType.STREET.ordinal()] = 9;
                iArr[SearchResultType.POSTCODE.ordinal()] = 10;
                iArr[SearchResultType.BLOCK.ordinal()] = 11;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SearchResultTypeDAO create(@NotNull SearchResultType type) {
            Intrinsics.j(type, "type");
            switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
                case 1:
                    return SearchResultTypeDAO.ADDRESS;
                case 2:
                    return SearchResultTypeDAO.POI;
                case 3:
                    return SearchResultTypeDAO.COUNTRY;
                case 4:
                    return SearchResultTypeDAO.REGION;
                case 5:
                    return SearchResultTypeDAO.PLACE;
                case 6:
                    return SearchResultTypeDAO.DISTRICT;
                case 7:
                    return SearchResultTypeDAO.LOCALITY;
                case 8:
                    return SearchResultTypeDAO.NEIGHBORHOOD;
                case 9:
                    return SearchResultTypeDAO.STREET;
                case 10:
                    return SearchResultTypeDAO.POSTCODE;
                case 11:
                    return SearchResultTypeDAO.BLOCK;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SearchResultTypeDAO.values().length];
            iArr[SearchResultTypeDAO.ADDRESS.ordinal()] = 1;
            iArr[SearchResultTypeDAO.POI.ordinal()] = 2;
            iArr[SearchResultTypeDAO.COUNTRY.ordinal()] = 3;
            iArr[SearchResultTypeDAO.REGION.ordinal()] = 4;
            iArr[SearchResultTypeDAO.PLACE.ordinal()] = 5;
            iArr[SearchResultTypeDAO.DISTRICT.ordinal()] = 6;
            iArr[SearchResultTypeDAO.LOCALITY.ordinal()] = 7;
            iArr[SearchResultTypeDAO.NEIGHBORHOOD.ordinal()] = 8;
            iArr[SearchResultTypeDAO.STREET.ordinal()] = 9;
            iArr[SearchResultTypeDAO.POSTCODE.ordinal()] = 10;
            iArr[SearchResultTypeDAO.BLOCK.ordinal()] = 11;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        return true;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public SearchResultType createData() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return SearchResultType.ADDRESS;
            case 2:
                return SearchResultType.POI;
            case 3:
                return SearchResultType.COUNTRY;
            case 4:
                return SearchResultType.REGION;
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
                return SearchResultType.POSTCODE;
            case 11:
                return SearchResultType.BLOCK;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
