package com.mapbox.search.ui.utils.offline;

import com.mapbox.search.offline.OfflineSearchResultType;
import com.mapbox.search.result.SearchResultType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"mapToSdkSearchResultType", "Lcom/mapbox/search/result/SearchResultType;", "Lcom/mapbox/search/offline/OfflineSearchResultType;", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchResultTypeKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfflineSearchResultType.values().length];
            iArr[OfflineSearchResultType.PLACE.ordinal()] = 1;
            iArr[OfflineSearchResultType.STREET.ordinal()] = 2;
            iArr[OfflineSearchResultType.ADDRESS.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ SearchResultType mapToSdkSearchResultType(OfflineSearchResultType offlineSearchResultType) {
        Intrinsics.j(offlineSearchResultType, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[offlineSearchResultType.ordinal()];
        if (i7 == 1) {
            return SearchResultType.PLACE;
        }
        if (i7 == 2) {
            return SearchResultType.STREET;
        }
        if (i7 == 3) {
            return SearchResultType.ADDRESS;
        }
        throw new NoWhenBranchMatchedException();
    }
}
