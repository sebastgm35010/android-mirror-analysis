package com.mapbox.search.result;

import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.utils.extension.StringKt;
import com.mapbox.search.internal.bindgen.SearchAddressCountry;
import com.mapbox.search.internal.bindgen.SearchAddressRegion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0010\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"mapToBase", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "Lcom/mapbox/search/result/SearchAddress;", "mapToCore", "Lcom/mapbox/search/internal/bindgen/SearchAddress;", "Lcom/mapbox/search/base/core/CoreSearchAddress;", "mapToPlatform", "mapbox-search-android-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class SearchAddressKt {
    public static final /* synthetic */ BaseSearchAddress mapToBase(SearchAddress searchAddress) {
        Intrinsics.j(searchAddress, "<this>");
        return new BaseSearchAddress(searchAddress.getHouseNumber(), searchAddress.getStreet(), searchAddress.getNeighborhood(), searchAddress.getLocality(), searchAddress.getPostcode(), searchAddress.getPlace(), searchAddress.getDistrict(), searchAddress.getRegion(), searchAddress.getCountry());
    }

    public static final /* synthetic */ com.mapbox.search.internal.bindgen.SearchAddress mapToCore(SearchAddress searchAddress) {
        Intrinsics.j(searchAddress, "<this>");
        String houseNumber = searchAddress.getHouseNumber();
        String street = searchAddress.getStreet();
        String neighborhood = searchAddress.getNeighborhood();
        String locality = searchAddress.getLocality();
        String postcode = searchAddress.getPostcode();
        String place = searchAddress.getPlace();
        String district = searchAddress.getDistrict();
        String region = searchAddress.getRegion();
        SearchAddressRegion searchAddressRegion = region == null ? null : new SearchAddressRegion(region, null, null);
        String country = searchAddress.getCountry();
        return new com.mapbox.search.internal.bindgen.SearchAddress(houseNumber, street, neighborhood, locality, postcode, place, district, searchAddressRegion, country == null ? null : new SearchAddressCountry(country, null, null));
    }

    public static final /* synthetic */ SearchAddress mapToPlatform(BaseSearchAddress baseSearchAddress) {
        Intrinsics.j(baseSearchAddress, "<this>");
        String houseNumber = baseSearchAddress.getHouseNumber();
        String strNullIfEmpty = houseNumber == null ? null : StringKt.nullIfEmpty(houseNumber);
        String street = baseSearchAddress.getStreet();
        String strNullIfEmpty2 = street == null ? null : StringKt.nullIfEmpty(street);
        String neighborhood = baseSearchAddress.getNeighborhood();
        String strNullIfEmpty3 = neighborhood == null ? null : StringKt.nullIfEmpty(neighborhood);
        String locality = baseSearchAddress.getLocality();
        String strNullIfEmpty4 = locality == null ? null : StringKt.nullIfEmpty(locality);
        String postcode = baseSearchAddress.getPostcode();
        String strNullIfEmpty5 = postcode == null ? null : StringKt.nullIfEmpty(postcode);
        String place = baseSearchAddress.getPlace();
        String strNullIfEmpty6 = place == null ? null : StringKt.nullIfEmpty(place);
        String district = baseSearchAddress.getDistrict();
        String strNullIfEmpty7 = district == null ? null : StringKt.nullIfEmpty(district);
        String region = baseSearchAddress.getRegion();
        String strNullIfEmpty8 = region == null ? null : StringKt.nullIfEmpty(region);
        String country = baseSearchAddress.getCountry();
        return new SearchAddress(strNullIfEmpty, strNullIfEmpty2, strNullIfEmpty3, strNullIfEmpty4, strNullIfEmpty5, strNullIfEmpty6, strNullIfEmpty7, strNullIfEmpty8, country == null ? null : StringKt.nullIfEmpty(country));
    }
}
