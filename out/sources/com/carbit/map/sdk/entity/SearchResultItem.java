package com.carbit.map.sdk.entity;

import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.api.geocoding.v5.models.CarmenFeature;
import com.mapbox.geojson.Point;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResult;
import com.mapbox.search.result.SearchResultType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u000f\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB\u000f\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010B\u000f\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\u001bJ\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019HÆ\u0003J\t\u0010B\u001a\u00020\tHÆ\u0003Jg\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00192\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\r\u0010D\u001a\u0004\u0018\u00010E¢\u0006\u0002\u0010FJ\u0006\u0010G\u001a\u00020\u0003J\u0013\u0010H\u001a\u00020\t2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u000200HÖ\u0001J\u0016\u0010&\u001a\u00020L2\u0006\u0010M\u001a\u00020E2\u0006\u0010N\u001a\u00020EJ\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u00105\"\u0004\b6\u00107R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010*\"\u0004\b9\u0010,R\"\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#¨\u0006P"}, d2 = {"Lcom/carbit/map/sdk/entity/SearchResultItem;", "Ljava/io/Serializable;", "id", "", H5PersonalNormalWebCover.KEY_TITLE, "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "name", "isHistoryWord", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "feature", "Lcom/mapbox/api/geocoding/v5/models/CarmenFeature;", "(Lcom/mapbox/api/geocoding/v5/models/CarmenFeature;)V", "searchResult", "Lcom/mapbox/search/result/SearchResult;", "(Lcom/mapbox/search/result/SearchResult;)V", "searchRetrieveResult", "Lcom/carbit/map/sdk/entity/Feature;", "(Lcom/carbit/map/sdk/entity/Feature;)V", "coordinate", "Lcom/mapbox/geojson/Point;", "address", "Lcom/carbit/map/sdk/entity/SearchResultAddress;", "types", "", "categories", "(Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/String;Lcom/carbit/map/sdk/entity/SearchResultAddress;Ljava/util/List;Ljava/util/List;Z)V", "getAddress", "()Lcom/carbit/map/sdk/entity/SearchResultAddress;", "setAddress", "(Lcom/carbit/map/sdk/entity/SearchResultAddress;)V", "getCategories", "()Ljava/util/List;", "setCategories", "(Ljava/util/List;)V", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "setCoordinate", "(Lcom/mapbox/geojson/Point;)V", "descriptionText", "getDescriptionText", "()Ljava/lang/String;", "setDescriptionText", "(Ljava/lang/String;)V", "getId", "setId", "index", "", "getIndex", "()I", "setIndex", "(I)V", "()Z", "setHistoryWord", "(Z)V", "getName", "setName", "getTypes", "setTypes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "distance", "", "()Ljava/lang/Double;", "distanceUnit", "equals", "other", "", "hashCode", "", EasyDriveProp.LAT, EasyDriveProp.LIT, "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchResultItem implements Serializable {

    @Nullable
    private SearchResultAddress address;

    @Nullable
    private List<String> categories;

    @Nullable
    private Point coordinate;

    @Nullable
    private String descriptionText;

    @Nullable
    private String id;
    private int index;
    private boolean isHistoryWord;

    @Nullable
    private String name;

    @Nullable
    private List<String> types;

    public SearchResultItem(@Nullable String str, @Nullable Point point, @Nullable String str2, @Nullable SearchResultAddress searchResultAddress, @Nullable List<String> list, @Nullable List<String> list2, boolean z6) {
        this.id = str;
        this.coordinate = point;
        this.name = str2;
        this.address = searchResultAddress;
        this.types = list;
        this.categories = list2;
        this.isHistoryWord = z6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResultItem copy$default(SearchResultItem searchResultItem, String str, Point point, String str2, SearchResultAddress searchResultAddress, List list, List list2, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchResultItem.id;
        }
        if ((i7 & 2) != 0) {
            point = searchResultItem.coordinate;
        }
        Point point2 = point;
        if ((i7 & 4) != 0) {
            str2 = searchResultItem.name;
        }
        String str3 = str2;
        if ((i7 & 8) != 0) {
            searchResultAddress = searchResultItem.address;
        }
        SearchResultAddress searchResultAddress2 = searchResultAddress;
        if ((i7 & 16) != 0) {
            list = searchResultItem.types;
        }
        List list3 = list;
        if ((i7 & 32) != 0) {
            list2 = searchResultItem.categories;
        }
        List list4 = list2;
        if ((i7 & 64) != 0) {
            z6 = searchResultItem.isHistoryWord;
        }
        return searchResultItem.copy(str, point2, str3, searchResultAddress2, list3, list4, z6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SearchResultAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final List<String> component5() {
        return this.types;
    }

    @Nullable
    public final List<String> component6() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsHistoryWord() {
        return this.isHistoryWord;
    }

    @NotNull
    public final SearchResultItem copy(@Nullable String id, @Nullable Point coordinate, @Nullable String name, @Nullable SearchResultAddress address, @Nullable List<String> types, @Nullable List<String> categories, boolean isHistoryWord) {
        return new SearchResultItem(id, coordinate, name, address, types, categories, isHistoryWord);
    }

    @Nullable
    public final Double distance() {
        if (this.coordinate == null) {
            return null;
        }
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        if (carbitMapSDK.getLocationPoint() == null) {
            return null;
        }
        DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
        Point locationPoint = carbitMapSDK.getLocationPoint();
        Intrinsics.g(locationPoint);
        Point point = this.coordinate;
        Intrinsics.g(point);
        double dDistanceFrom = distanceCalculator.distanceFrom(locationPoint, point);
        return MapSettingUtil.INSTANCE.isMetricUnits() ? Double.valueOf(dDistanceFrom) : Double.valueOf(distanceCalculator.kmToMiles(dDistanceFrom));
    }

    @NotNull
    public final String distanceUnit() {
        if (MapSettingUtil.INSTANCE.isMetricUnits()) {
            String string = Utils.getApp().getString(R.string.distance_unit_km);
            Intrinsics.i(string, "{\n            Utils.getA…stance_unit_km)\n        }");
            return string;
        }
        String string2 = Utils.getApp().getString(R.string.distance_unit_mile);
        Intrinsics.i(string2, "{\n            Utils.getA…ance_unit_mile)\n        }");
        return string2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultItem)) {
            return false;
        }
        SearchResultItem searchResultItem = (SearchResultItem) other;
        return Intrinsics.e(this.id, searchResultItem.id) && Intrinsics.e(this.coordinate, searchResultItem.coordinate) && Intrinsics.e(this.name, searchResultItem.name) && Intrinsics.e(this.address, searchResultItem.address) && Intrinsics.e(this.types, searchResultItem.types) && Intrinsics.e(this.categories, searchResultItem.categories) && this.isHistoryWord == searchResultItem.isHistoryWord;
    }

    @Nullable
    public final SearchResultAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final List<String> getCategories() {
        return this.categories;
    }

    @Nullable
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @Nullable
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<String> getTypes() {
        return this.types;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Point point = this.coordinate;
        int iHashCode2 = (iHashCode + (point == null ? 0 : point.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SearchResultAddress searchResultAddress = this.address;
        int iHashCode4 = (iHashCode3 + (searchResultAddress == null ? 0 : searchResultAddress.hashCode())) * 31;
        List<String> list = this.types;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.categories;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        boolean z6 = this.isHistoryWord;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode6 + r6;
    }

    public final boolean isHistoryWord() {
        return this.isHistoryWord;
    }

    public final void setAddress(@Nullable SearchResultAddress searchResultAddress) {
        this.address = searchResultAddress;
    }

    public final void setCategories(@Nullable List<String> list) {
        this.categories = list;
    }

    public final void setCoordinate(@Nullable Point point) {
        this.coordinate = point;
    }

    public final void setDescriptionText(@Nullable String str) {
        this.descriptionText = str;
    }

    public final void setHistoryWord(boolean z6) {
        this.isHistoryWord = z6;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setIndex(int i7) {
        this.index = i7;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setTypes(@Nullable List<String> list) {
        this.types = list;
    }

    @NotNull
    public String toString() {
        return "SearchResultItem(id=" + ((Object) this.id) + ", coordinate=" + this.coordinate + ", name=" + ((Object) this.name) + ", address=" + this.address + ", types=" + this.types + ", categories=" + this.categories + ", isHistoryWord=" + this.isHistoryWord + ')';
    }

    public final void setCoordinate(double latitude, double longitude) {
        this.coordinate = Point.fromLngLat(longitude, latitude);
    }

    public /* synthetic */ SearchResultItem(String str, Point point, String str2, SearchResultAddress searchResultAddress, List list, List list2, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : point, (i7 & 4) != 0 ? null : str2, (i7 & 8) != 0 ? null : searchResultAddress, (i7 & 16) != 0 ? null : list, (i7 & 32) == 0 ? list2 : null, (i7 & 64) != 0 ? false : z6);
    }

    public SearchResultItem(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, null, null, null, null, null, false, 126, null);
        this.name = str2;
        this.descriptionText = str3;
    }

    public SearchResultItem(@Nullable String str, @Nullable String str2, boolean z6) {
        this(str, null, null, null, null, null, false, 126, null);
        this.name = str2;
        this.isHistoryWord = z6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchResultItem(@NotNull CarmenFeature feature) {
        JsonElement jsonElement;
        JsonElement jsonElement2;
        String asString;
        Intrinsics.j(feature, "feature");
        String strId = feature.id();
        Point pointCenter = feature.center();
        String strMatchingText = feature.matchingText();
        this(strId, pointCenter, strMatchingText == null ? feature.text() : strMatchingText, null, null, null, false, 120, null);
        JsonObject jsonObjectProperties = feature.properties();
        this.address = new SearchResultAddress((jsonObjectProperties == null || (jsonElement = jsonObjectProperties.get("address")) == null) ? null : jsonElement.getAsString(), feature.context());
        List<String> listPlaceType = feature.placeType();
        this.types = listPlaceType;
        List<String> list = listPlaceType;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = this.types;
            if (Intrinsics.e(list2 == null ? null : (String) CollectionsKt___CollectionsKt.g0(list2), "postcode")) {
                SearchResultAddress searchResultAddress = this.address;
                if ((searchResultAddress == null ? null : searchResultAddress.getPlace()) != null) {
                    SearchResultAddress searchResultAddress2 = this.address;
                    String place = searchResultAddress2 == null ? null : searchResultAddress2.getPlace();
                    Intrinsics.g(place);
                    this.name = place;
                }
            }
        }
        JsonObject jsonObjectProperties2 = feature.properties();
        this.categories = (jsonObjectProperties2 == null || (jsonElement2 = jsonObjectProperties2.get("category")) == null || (asString = jsonElement2.getAsString()) == null) ? null : StringsKt__StringsKt.D0(asString, new String[]{SearchAddress.SEPARATOR}, false, 0, 6, null);
        SearchResultAddress searchResultAddress3 = this.address;
        this.descriptionText = searchResultAddress3 != null ? searchResultAddress3.descriptionText() : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchResultItem(@NotNull SearchResult searchResult) {
        this(searchResult.getId(), searchResult.getCoordinate(), searchResult.getName(), null, null, null, false, 120, null);
        Intrinsics.j(searchResult, "searchResult");
        List<SearchResultType> types = searchResult.getTypes();
        ArrayList arrayList = new ArrayList(g.v(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(((SearchResultType) it.next()).toString());
        }
        this.types = arrayList;
        SearchAddress address = searchResult.getAddress();
        SearchResultAddress searchResultAddress = address == null ? null : new SearchResultAddress(address);
        this.address = searchResultAddress;
        this.descriptionText = searchResultAddress != null ? searchResultAddress.getAddress() : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchResultItem(@NotNull Feature searchRetrieveResult) {
        SearchResultAddress searchResultAddress;
        this(searchRetrieveResult.getProperties().getMapbox_id(), Point.fromJson(GsonUtils.toJson(searchRetrieveResult.getGeometry())), searchRetrieveResult.getProperties().getName(), null, null, null, false, 120, null);
        Intrinsics.j(searchRetrieveResult, "searchRetrieveResult");
        String address = searchRetrieveResult.getProperties().getAddress();
        if (address == null) {
            searchResultAddress = null;
        } else {
            searchResultAddress = new SearchResultAddress(address, null, null, null, null, 30, null);
        }
        this.address = searchResultAddress;
        this.descriptionText = searchRetrieveResult.getProperties().getPlace_formatted();
    }
}
