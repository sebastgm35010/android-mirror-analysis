package com.mapbox.search.offline;

import com.mapbox.search.base.result.BaseRawResultType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"tryMapToOfflineSdkType", "Lcom/mapbox/search/offline/OfflineSearchResultType;", "Lcom/mapbox/search/base/result/BaseRawResultType;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchResultTypeKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseRawResultType.values().length];
            iArr[BaseRawResultType.PLACE.ordinal()] = 1;
            iArr[BaseRawResultType.STREET.ordinal()] = 2;
            iArr[BaseRawResultType.ADDRESS.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ OfflineSearchResultType tryMapToOfflineSdkType(BaseRawResultType baseRawResultType) {
        Intrinsics.j(baseRawResultType, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$0[baseRawResultType.ordinal()];
        if (i7 == 1) {
            return OfflineSearchResultType.PLACE;
        }
        if (i7 == 2) {
            return OfflineSearchResultType.STREET;
        }
        if (i7 != 3) {
            return null;
        }
        return OfflineSearchResultType.ADDRESS;
    }
}
