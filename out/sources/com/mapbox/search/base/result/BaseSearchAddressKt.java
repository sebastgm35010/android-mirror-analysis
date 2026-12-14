package com.mapbox.search.base.result;

import com.mapbox.search.base.utils.extension.StringKt;
import com.mapbox.search.internal.bindgen.SearchAddress;
import com.mapbox.search.internal.bindgen.SearchAddressCountry;
import com.mapbox.search.internal.bindgen.SearchAddressRegion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\u001a\u000e\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003*\u00020\u0001¨\u0006\u0005"}, d2 = {"mapToBaseSearchAddress", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "Lcom/mapbox/search/internal/bindgen/SearchAddress;", "Lcom/mapbox/search/base/core/CoreSearchAddress;", "mapToCore", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BaseSearchAddressKt {
    public static final /* synthetic */ BaseSearchAddress mapToBaseSearchAddress(SearchAddress searchAddress) {
        String name;
        String name2;
        Intrinsics.j(searchAddress, "<this>");
        String houseNumber = searchAddress.getHouseNumber();
        String strNullIfEmpty = houseNumber == null ? null : StringKt.nullIfEmpty(houseNumber);
        String street = searchAddress.getStreet();
        String strNullIfEmpty2 = street == null ? null : StringKt.nullIfEmpty(street);
        String neighborhood = searchAddress.getNeighborhood();
        String strNullIfEmpty3 = neighborhood == null ? null : StringKt.nullIfEmpty(neighborhood);
        String locality = searchAddress.getLocality();
        String strNullIfEmpty4 = locality == null ? null : StringKt.nullIfEmpty(locality);
        String postcode = searchAddress.getPostcode();
        String strNullIfEmpty5 = postcode == null ? null : StringKt.nullIfEmpty(postcode);
        String place = searchAddress.getPlace();
        String strNullIfEmpty6 = place == null ? null : StringKt.nullIfEmpty(place);
        String district = searchAddress.getDistrict();
        String strNullIfEmpty7 = district == null ? null : StringKt.nullIfEmpty(district);
        SearchAddressRegion region = searchAddress.getRegion();
        String strNullIfEmpty8 = (region == null || (name = region.getName()) == null) ? null : StringKt.nullIfEmpty(name);
        SearchAddressCountry country = searchAddress.getCountry();
        return new BaseSearchAddress(strNullIfEmpty, strNullIfEmpty2, strNullIfEmpty3, strNullIfEmpty4, strNullIfEmpty5, strNullIfEmpty6, strNullIfEmpty7, strNullIfEmpty8, (country == null || (name2 = country.getName()) == null) ? null : StringKt.nullIfEmpty(name2));
    }

    public static final /* synthetic */ SearchAddress mapToCore(BaseSearchAddress baseSearchAddress) {
        Intrinsics.j(baseSearchAddress, "<this>");
        String houseNumber = baseSearchAddress.getHouseNumber();
        String street = baseSearchAddress.getStreet();
        String neighborhood = baseSearchAddress.getNeighborhood();
        String locality = baseSearchAddress.getLocality();
        String postcode = baseSearchAddress.getPostcode();
        String place = baseSearchAddress.getPlace();
        String district = baseSearchAddress.getDistrict();
        String region = baseSearchAddress.getRegion();
        SearchAddressRegion searchAddressRegion = region == null ? null : new SearchAddressRegion(region, null, null);
        String country = baseSearchAddress.getCountry();
        return new SearchAddress(houseNumber, street, neighborhood, locality, postcode, place, district, searchAddressRegion, country == null ? null : new SearchAddressCountry(country, null, null));
    }
}
