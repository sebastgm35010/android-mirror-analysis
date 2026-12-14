package com.carbit.map.sdk.utils;

import com.carbit.group.bean.GroupCoordinate;
import com.carbit.group.bean.GroupDestination;
import com.carbit.map.sdk.entity.SearchResultAddress;
import com.carbit.map.sdk.entity.SearchResultItem;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0007"}, d2 = {"toGroupDestination", "Lcom/carbit/group/bean/GroupDestination;", "Lcom/carbit/map/sdk/entity/SearchResultItem;", "toPoint", "Lcom/mapbox/geojson/Point;", "Lcom/carbit/group/bean/GroupCoordinate;", "toSearchResultItem", "module_map_sdk_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class GroupUtilKt {
    @NotNull
    public static final GroupDestination toGroupDestination(@NotNull SearchResultItem searchResultItem) {
        String address;
        String locality;
        String place;
        String region;
        String country;
        Intrinsics.j(searchResultItem, "<this>");
        GroupDestination groupDestination = new GroupDestination();
        groupDestination.setPoiId(searchResultItem.getId());
        String name = searchResultItem.getName();
        String str = "";
        if (name == null) {
            name = "";
        }
        groupDestination.setName(name);
        groupDestination.setDescriptionText(searchResultItem.getDescriptionText());
        GroupDestination.District district = new GroupDestination.District();
        SearchResultAddress address2 = searchResultItem.getAddress();
        if (address2 == null || (address = address2.getAddress()) == null) {
            address = "";
        }
        district.setAddress(address);
        SearchResultAddress address3 = searchResultItem.getAddress();
        if (address3 == null || (locality = address3.getLocality()) == null) {
            locality = "";
        }
        district.setLocality(locality);
        SearchResultAddress address4 = searchResultItem.getAddress();
        if (address4 == null || (place = address4.getPlace()) == null) {
            place = "";
        }
        district.setPlace(place);
        SearchResultAddress address5 = searchResultItem.getAddress();
        if (address5 == null || (region = address5.getRegion()) == null) {
            region = "";
        }
        district.setRegion(region);
        SearchResultAddress address6 = searchResultItem.getAddress();
        if (address6 != null && (country = address6.getCountry()) != null) {
            str = country;
        }
        district.setCountry(str);
        Unit unit = Unit.f48771a;
        groupDestination.setDistrict(district);
        Point coordinate = searchResultItem.getCoordinate();
        Intrinsics.g(coordinate);
        double dLatitude = coordinate.latitude();
        Point coordinate2 = searchResultItem.getCoordinate();
        Intrinsics.g(coordinate2);
        groupDestination.setCoordinate(new GroupCoordinate(dLatitude, coordinate2.longitude()));
        return groupDestination;
    }

    @NotNull
    public static final Point toPoint(@NotNull GroupCoordinate groupCoordinate) {
        Intrinsics.j(groupCoordinate, "<this>");
        Point pointFromLngLat = Point.fromLngLat(groupCoordinate.getLongitude(), groupCoordinate.getLatitude());
        Intrinsics.i(pointFromLngLat, "fromLngLat(\n        this…      this.latitude\n    )");
        return pointFromLngLat;
    }

    @NotNull
    public static final SearchResultItem toSearchResultItem(@NotNull GroupDestination groupDestination) {
        Intrinsics.j(groupDestination, "<this>");
        String poiId = groupDestination.getPoiId();
        GroupCoordinate coordinate = groupDestination.getCoordinate();
        Point point = coordinate == null ? null : toPoint(coordinate);
        String name = groupDestination.getName();
        GroupDestination.District district = groupDestination.getDistrict();
        String address = district == null ? null : district.getAddress();
        GroupDestination.District district2 = groupDestination.getDistrict();
        String locality = district2 == null ? null : district2.getLocality();
        GroupDestination.District district3 = groupDestination.getDistrict();
        String place = district3 == null ? null : district3.getPlace();
        GroupDestination.District district4 = groupDestination.getDistrict();
        String region = district4 == null ? null : district4.getRegion();
        GroupDestination.District district5 = groupDestination.getDistrict();
        SearchResultItem searchResultItem = new SearchResultItem(poiId, point, name, new SearchResultAddress(address, locality, place, region, district5 != null ? district5.getCountry() : null), null, null, false, 112, null);
        searchResultItem.setDescriptionText(groupDestination.getDescriptionText());
        return searchResultItem;
    }
}
