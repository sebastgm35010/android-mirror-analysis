package com.mapbox.search.autocomplete;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.MetadataExtKt;
import com.mapbox.search.base.core.ExtensionsKt;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.result.BaseSearchSuggestion;
import com.mapbox.search.base.utils.extension.RoutablePointKt;
import com.mapbox.search.base.utils.extension.StringKt;
import com.mapbox.search.internal.bindgen.ImageInfo;
import com.mapbox.search.internal.bindgen.OpenHours;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u001e\u0010\t\u001a\u0012\u0012\b\u0012\u00060\u000bj\u0002`\f\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014J\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u0006H\u0002J\u000e\u0010\u0016\u001a\u0004\u0018\u00010\u0017*\u00020\u0012H\u0002¨\u0006\u0018"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteResultFactory;", "", "()V", "createPlaceAutocompleteAddress", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteAddress;", "result", "Lcom/mapbox/search/base/result/BaseSearchResult;", "createPlaceAutocompleteResult", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteResult;", "createPlaceAutocompleteResultOrError", "Lcom/mapbox/bindgen/Expected;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "createPlaceAutocompleteSuggestion", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteSuggestion;", "type", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "suggestion", "Lcom/mapbox/search/base/result/BaseSearchSuggestion;", "createPlaceAutocompleteSuggestions", "", "results", "formattedAddress", "", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteResultFactory {
    private final PlaceAutocompleteAddress createPlaceAutocompleteAddress(BaseSearchResult result) {
        String houseNumber;
        String street;
        String neighborhood;
        String locality;
        String postcode;
        String place;
        String district;
        String region;
        String country;
        BaseSearchAddress address = result.getAddress();
        String strNullIfEmpty = (address == null || (houseNumber = address.getHouseNumber()) == null) ? null : StringKt.nullIfEmpty(houseNumber);
        BaseSearchAddress address2 = result.getAddress();
        String strNullIfEmpty2 = (address2 == null || (street = address2.getStreet()) == null) ? null : StringKt.nullIfEmpty(street);
        BaseSearchAddress address3 = result.getAddress();
        String strNullIfEmpty3 = (address3 == null || (neighborhood = address3.getNeighborhood()) == null) ? null : StringKt.nullIfEmpty(neighborhood);
        BaseSearchAddress address4 = result.getAddress();
        String strNullIfEmpty4 = (address4 == null || (locality = address4.getLocality()) == null) ? null : StringKt.nullIfEmpty(locality);
        BaseSearchAddress address5 = result.getAddress();
        String strNullIfEmpty5 = (address5 == null || (postcode = address5.getPostcode()) == null) ? null : StringKt.nullIfEmpty(postcode);
        BaseSearchAddress address6 = result.getAddress();
        String strNullIfEmpty6 = (address6 == null || (place = address6.getPlace()) == null) ? null : StringKt.nullIfEmpty(place);
        BaseSearchAddress address7 = result.getAddress();
        String strNullIfEmpty7 = (address7 == null || (district = address7.getDistrict()) == null) ? null : StringKt.nullIfEmpty(district);
        BaseSearchAddress address8 = result.getAddress();
        String strNullIfEmpty8 = (address8 == null || (region = address8.getRegion()) == null) ? null : StringKt.nullIfEmpty(region);
        BaseSearchAddress address9 = result.getAddress();
        String strNullIfEmpty9 = (address9 == null || (country = address9.getCountry()) == null) ? null : StringKt.nullIfEmpty(country);
        String str = formattedAddress(result);
        ResultMetadata metadata = result.getMetadata();
        String countryIso1 = metadata == null ? null : ExtensionsKt.getCountryIso1(metadata);
        ResultMetadata metadata2 = result.getMetadata();
        return new PlaceAutocompleteAddress(strNullIfEmpty, strNullIfEmpty2, strNullIfEmpty3, strNullIfEmpty4, strNullIfEmpty5, strNullIfEmpty6, strNullIfEmpty7, strNullIfEmpty8, strNullIfEmpty9, str, countryIso1, metadata2 == null ? null : ExtensionsKt.getCountryIso2(metadata2));
    }

    private final PlaceAutocompleteResult createPlaceAutocompleteResult(BaseSearchResult result) {
        ArrayList arrayList;
        PlaceAutocompleteType placeAutocompleteType;
        ArrayList arrayList2;
        OpenHours openHours;
        List<ImageInfo> primaryPhoto;
        List<ImageInfo> otherPhoto;
        ArrayList arrayList3;
        Iterator<T> it = result.getTypes().iterator();
        while (true) {
            arrayList = null;
            if (!it.hasNext()) {
                placeAutocompleteType = null;
                break;
            }
            PlaceAutocompleteType placeAutocompleteTypeCreateFromBaseType = PlaceAutocompleteType.INSTANCE.createFromBaseType((BaseSearchResultType) it.next());
            if (placeAutocompleteTypeCreateFromBaseType != null) {
                placeAutocompleteType = placeAutocompleteTypeCreateFromBaseType;
                break;
            }
        }
        if (placeAutocompleteType == null) {
            return null;
        }
        String id = result.getId();
        String mapboxId = result.getMapboxId();
        String name = result.getName();
        Point coordinate = result.getCoordinate();
        List<RoutablePoint> routablePoints = result.getRoutablePoints();
        if (routablePoints == null) {
            arrayList2 = null;
        } else {
            List<RoutablePoint> list = routablePoints;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList4.add(RoutablePointKt.mapToPlatform((RoutablePoint) it2.next()));
            }
            arrayList2 = arrayList4;
        }
        String makiIcon = result.getMakiIcon();
        Double distanceMeters = result.getDistanceMeters();
        Double etaMinutes = result.getEtaMinutes();
        PlaceAutocompleteAddress placeAutocompleteAddressCreatePlaceAutocompleteAddress = createPlaceAutocompleteAddress(result);
        List<String> categories = result.getCategories();
        ResultMetadata metadata = result.getMetadata();
        String phone = metadata == null ? null : metadata.getPhone();
        ResultMetadata metadata2 = result.getMetadata();
        String website = metadata2 == null ? null : metadata2.getWebsite();
        ResultMetadata metadata3 = result.getMetadata();
        Integer reviewCount = metadata3 == null ? null : metadata3.getReviewCount();
        ResultMetadata metadata4 = result.getMetadata();
        Double avRating = metadata4 == null ? null : metadata4.getAvRating();
        ResultMetadata metadata5 = result.getMetadata();
        com.mapbox.search.common.metadata.OpenHours openHoursMapToPlatform = (metadata5 == null || (openHours = metadata5.getOpenHours()) == null) ? null : MetadataExtKt.mapToPlatform(openHours);
        ResultMetadata metadata6 = result.getMetadata();
        if (metadata6 != null && (primaryPhoto = metadata6.getPrimaryPhoto()) != null) {
            List<ImageInfo> list2 = primaryPhoto;
            arrayList = new ArrayList(kotlin.collections.g.v(list2, 10));
            for (ImageInfo it3 : list2) {
                Intrinsics.i(it3, "it");
                arrayList.add(MetadataExtKt.mapToPlatform(it3));
            }
        }
        ResultMetadata metadata7 = result.getMetadata();
        if (metadata7 == null || (otherPhoto = metadata7.getOtherPhoto()) == null) {
            arrayList3 = null;
        } else {
            List<ImageInfo> list3 = otherPhoto;
            ArrayList arrayList5 = new ArrayList(kotlin.collections.g.v(list3, 10));
            for (ImageInfo it4 : list3) {
                Intrinsics.i(it4, "it");
                arrayList5.add(MetadataExtKt.mapToPlatform(it4));
            }
            arrayList3 = arrayList5;
        }
        return new PlaceAutocompleteResult(id, mapboxId, name, coordinate, arrayList2, makiIcon, distanceMeters, etaMinutes, placeAutocompleteAddressCreatePlaceAutocompleteAddress, placeAutocompleteType, categories, phone, website, reviewCount, avRating, openHoursMapToPlatform, arrayList, arrayList3);
    }

    private final String formattedAddress(BaseSearchResult baseSearchResult) {
        String fullAddress = baseSearchResult.getFullAddress();
        return fullAddress == null ? baseSearchResult.getDescriptionText() : fullAddress;
    }

    @NotNull
    public final Expected<Exception, PlaceAutocompleteResult> createPlaceAutocompleteResultOrError(@NotNull BaseSearchResult result) {
        Intrinsics.j(result, "result");
        PlaceAutocompleteResult placeAutocompleteResultCreatePlaceAutocompleteResult = createPlaceAutocompleteResult(result);
        Expected<Exception, PlaceAutocompleteResult> expectedCreateValue = placeAutocompleteResultCreatePlaceAutocompleteResult == null ? null : ExpectedFactory.createValue(placeAutocompleteResultCreatePlaceAutocompleteResult);
        if (expectedCreateValue != null) {
            return expectedCreateValue;
        }
        Expected<Exception, PlaceAutocompleteResult> expectedCreateError = ExpectedFactory.createError(new Exception(Intrinsics.s("Unable to create PlaceAutocompleteResult from ", result)));
        Intrinsics.i(expectedCreateError, "createError(Exception(\"U…eteResult from $result\"))");
        return expectedCreateError;
    }

    @NotNull
    public final PlaceAutocompleteSuggestion createPlaceAutocompleteSuggestion(@NotNull PlaceAutocompleteType type, @NotNull BaseSearchSuggestion suggestion) {
        ArrayList arrayList;
        Intrinsics.j(type, "type");
        Intrinsics.j(suggestion, "suggestion");
        String name = suggestion.getName();
        String str = formattedAddress(suggestion);
        Point coordinate = suggestion.getCoordinate();
        List<RoutablePoint> routablePoints = suggestion.getRoutablePoints();
        if (routablePoints == null) {
            arrayList = null;
        } else {
            List<RoutablePoint> list = routablePoints;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(RoutablePointKt.mapToPlatform((RoutablePoint) it.next()));
            }
            arrayList = arrayList2;
        }
        return new PlaceAutocompleteSuggestion(name, str, coordinate, arrayList, suggestion.getMakiIcon(), suggestion.getDistanceMeters(), suggestion.getEtaMinutes(), type, suggestion.getCategories(), new PlaceAutocompleteSuggestion.Underlying.Suggestion(suggestion));
    }

    @NotNull
    public final List<PlaceAutocompleteSuggestion> createPlaceAutocompleteSuggestions(@NotNull List<? extends BaseSearchResult> results) {
        PlaceAutocompleteType placeAutocompleteTypeCreateFromBaseType;
        Intrinsics.j(results, "results");
        ArrayList arrayList = new ArrayList();
        for (BaseSearchResult baseSearchResult : results) {
            Iterator<T> it = baseSearchResult.getTypes().iterator();
            do {
                if (!it.hasNext()) {
                    placeAutocompleteTypeCreateFromBaseType = null;
                    break;
                }
                placeAutocompleteTypeCreateFromBaseType = PlaceAutocompleteType.INSTANCE.createFromBaseType((BaseSearchResultType) it.next());
            } while (placeAutocompleteTypeCreateFromBaseType == null);
            PlaceAutocompleteSuggestion placeAutocompleteSuggestionCreatePlaceAutocompleteSuggestion = placeAutocompleteTypeCreateFromBaseType != null ? createPlaceAutocompleteSuggestion(placeAutocompleteTypeCreateFromBaseType, baseSearchResult) : null;
            if (placeAutocompleteSuggestionCreatePlaceAutocompleteSuggestion != null) {
                arrayList.add(placeAutocompleteSuggestionCreatePlaceAutocompleteSuggestion);
            }
        }
        return arrayList;
    }

    private final String formattedAddress(BaseSearchSuggestion baseSearchSuggestion) {
        String fullAddress = baseSearchSuggestion.getFullAddress();
        return fullAddress == null ? baseSearchSuggestion.getDescriptionText() : fullAddress;
    }

    @NotNull
    public final PlaceAutocompleteSuggestion createPlaceAutocompleteSuggestion(@NotNull PlaceAutocompleteType type, @NotNull BaseSearchResult result) {
        ArrayList arrayList;
        Intrinsics.j(type, "type");
        Intrinsics.j(result, "result");
        String name = result.getName();
        String str = formattedAddress(result);
        Point coordinate = result.getCoordinate();
        List<RoutablePoint> routablePoints = result.getRoutablePoints();
        if (routablePoints == null) {
            arrayList = null;
        } else {
            List<RoutablePoint> list = routablePoints;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(RoutablePointKt.mapToPlatform((RoutablePoint) it.next()));
            }
            arrayList = arrayList2;
        }
        return new PlaceAutocompleteSuggestion(name, str, coordinate, arrayList, result.getMakiIcon(), result.getDistanceMeters(), result.getEtaMinutes(), type, result.getCategories(), new PlaceAutocompleteSuggestion.Underlying.Result(result));
    }
}
