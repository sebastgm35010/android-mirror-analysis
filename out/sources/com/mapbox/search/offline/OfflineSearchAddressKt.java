package com.mapbox.search.offline;

import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.utils.extension.StringKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"mapToOfflineSdkType", "Lcom/mapbox/search/offline/OfflineSearchAddress;", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "offline-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchAddressKt {
    public static final /* synthetic */ OfflineSearchAddress mapToOfflineSdkType(BaseSearchAddress baseSearchAddress) {
        Intrinsics.j(baseSearchAddress, "<this>");
        String houseNumber = baseSearchAddress.getHouseNumber();
        String strNullIfEmpty = houseNumber == null ? null : StringKt.nullIfEmpty(houseNumber);
        String street = baseSearchAddress.getStreet();
        String strNullIfEmpty2 = street == null ? null : StringKt.nullIfEmpty(street);
        String neighborhood = baseSearchAddress.getNeighborhood();
        String strNullIfEmpty3 = neighborhood == null ? null : StringKt.nullIfEmpty(neighborhood);
        String locality = baseSearchAddress.getLocality();
        String strNullIfEmpty4 = locality == null ? null : StringKt.nullIfEmpty(locality);
        String place = baseSearchAddress.getPlace();
        String strNullIfEmpty5 = place == null ? null : StringKt.nullIfEmpty(place);
        String region = baseSearchAddress.getRegion();
        String strNullIfEmpty6 = region == null ? null : StringKt.nullIfEmpty(region);
        String country = baseSearchAddress.getCountry();
        return new OfflineSearchAddress(strNullIfEmpty, strNullIfEmpty2, strNullIfEmpty3, strNullIfEmpty4, strNullIfEmpty5, strNullIfEmpty6, country == null ? null : StringKt.nullIfEmpty(country));
    }
}
