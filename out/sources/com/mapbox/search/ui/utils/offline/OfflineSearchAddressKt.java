package com.mapbox.search.ui.utils.offline;

import com.mapbox.search.offline.OfflineSearchAddress;
import com.mapbox.search.result.SearchAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"mapToSdkSearchResultType", "Lcom/mapbox/search/result/SearchAddress;", "Lcom/mapbox/search/offline/OfflineSearchAddress;", "mapbox-search-android-ui-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchAddressKt {
    public static final /* synthetic */ SearchAddress mapToSdkSearchResultType(OfflineSearchAddress offlineSearchAddress) {
        Intrinsics.j(offlineSearchAddress, "<this>");
        return new SearchAddress(offlineSearchAddress.getHouseNumber(), offlineSearchAddress.getStreet(), offlineSearchAddress.getNeighborhood(), offlineSearchAddress.getLocality(), null, offlineSearchAddress.getPlace(), null, offlineSearchAddress.getRegion(), offlineSearchAddress.getCountry());
    }
}
