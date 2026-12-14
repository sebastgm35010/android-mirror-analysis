package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class SearchResult implements Serializable {

    @Nullable
    private final ResultAccuracy accuracy;

    @Nullable
    private final SuggestAction action;

    @Nullable
    private final List<SearchAddress> addresses;

    @Nullable
    private final List<String> brand;

    @Nullable
    private final String brandID;

    @Nullable
    private final List<String> categories;

    @Nullable
    private final List<String> categoryIDs;

    @Nullable
    private final Point center;

    @Nullable
    private final String descrAddress;

    @Nullable
    private final Double distance;

    @Nullable
    private final Double eta;

    @Nullable
    private final HashMap<String, String> externalIDs;

    @Nullable
    private final String fullAddress;

    @Nullable
    private final String icon;

    @NonNull
    private final String id;

    @NonNull
    private final List<String> languages;

    @Nullable
    private final String layer;

    @Nullable
    private final String mapboxId;

    @Nullable
    private final String matchingName;

    @Nullable
    private final ResultMetadata metadata;

    @NonNull
    private final List<String> names;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @Nullable
    private final Integer serverIndex;

    @NonNull
    private final List<ResultType> types;

    @Nullable
    private final String userRecordID;
    private final int userRecordPriority;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SearchResult(@NonNull String str, @Nullable String str2, @NonNull List<ResultType> list, @NonNull List<String> list2, @NonNull List<String> list3, @Nullable List<SearchAddress> list4, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Double d7, @Nullable Double d8, @Nullable Point point, @Nullable ResultAccuracy resultAccuracy, @Nullable List<RoutablePoint> list5, @Nullable List<String> list6, @Nullable List<String> list7, @Nullable List<String> list8, @Nullable String str6, @Nullable String str7, @Nullable ResultMetadata resultMetadata, @Nullable HashMap<String, String> map, @Nullable String str8, @Nullable String str9, int i7, @Nullable SuggestAction suggestAction, @Nullable Integer num) {
        this.id = str;
        this.mapboxId = str2;
        this.types = list;
        this.names = list2;
        this.languages = list3;
        this.addresses = list4;
        this.descrAddress = str3;
        this.matchingName = str4;
        this.fullAddress = str5;
        this.distance = d7;
        this.eta = d8;
        this.center = point;
        this.accuracy = resultAccuracy;
        this.routablePoints = list5;
        this.categories = list6;
        this.categoryIDs = list7;
        this.brand = list8;
        this.brandID = str6;
        this.icon = str7;
        this.metadata = resultMetadata;
        this.externalIDs = map;
        this.layer = str8;
        this.userRecordID = str9;
        this.userRecordPriority = i7;
        this.action = suggestAction;
        this.serverIndex = num;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchResult searchResult = (SearchResult) obj;
        return Objects.equals(this.id, searchResult.id) && Objects.equals(this.mapboxId, searchResult.mapboxId) && Objects.equals(this.types, searchResult.types) && Objects.equals(this.names, searchResult.names) && Objects.equals(this.languages, searchResult.languages) && Objects.equals(this.addresses, searchResult.addresses) && Objects.equals(this.descrAddress, searchResult.descrAddress) && Objects.equals(this.matchingName, searchResult.matchingName) && Objects.equals(this.fullAddress, searchResult.fullAddress) && Objects.equals(this.distance, searchResult.distance) && Objects.equals(this.eta, searchResult.eta) && Objects.equals(this.center, searchResult.center) && Objects.equals(this.accuracy, searchResult.accuracy) && Objects.equals(this.routablePoints, searchResult.routablePoints) && Objects.equals(this.categories, searchResult.categories) && Objects.equals(this.categoryIDs, searchResult.categoryIDs) && Objects.equals(this.brand, searchResult.brand) && Objects.equals(this.brandID, searchResult.brandID) && Objects.equals(this.icon, searchResult.icon) && Objects.equals(this.metadata, searchResult.metadata) && Objects.equals(this.externalIDs, searchResult.externalIDs) && Objects.equals(this.layer, searchResult.layer) && Objects.equals(this.userRecordID, searchResult.userRecordID) && this.userRecordPriority == searchResult.userRecordPriority && Objects.equals(this.action, searchResult.action) && Objects.equals(this.serverIndex, searchResult.serverIndex);
    }

    @Nullable
    public ResultAccuracy getAccuracy() {
        return this.accuracy;
    }

    @Nullable
    public SuggestAction getAction() {
        return this.action;
    }

    @Nullable
    public List<SearchAddress> getAddresses() {
        return this.addresses;
    }

    @Nullable
    public List<String> getBrand() {
        return this.brand;
    }

    @Nullable
    public String getBrandID() {
        return this.brandID;
    }

    @Nullable
    public List<String> getCategories() {
        return this.categories;
    }

    @Nullable
    public List<String> getCategoryIDs() {
        return this.categoryIDs;
    }

    @Nullable
    public Point getCenter() {
        return this.center;
    }

    @Nullable
    public String getDescrAddress() {
        return this.descrAddress;
    }

    @Nullable
    public Double getDistance() {
        return this.distance;
    }

    @Nullable
    public Double getEta() {
        return this.eta;
    }

    @Nullable
    public HashMap<String, String> getExternalIDs() {
        return this.externalIDs;
    }

    @Nullable
    public String getFullAddress() {
        return this.fullAddress;
    }

    @Nullable
    public String getIcon() {
        return this.icon;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public List<String> getLanguages() {
        return this.languages;
    }

    @Nullable
    public String getLayer() {
        return this.layer;
    }

    @Nullable
    public String getMapboxId() {
        return this.mapboxId;
    }

    @Nullable
    public String getMatchingName() {
        return this.matchingName;
    }

    @Nullable
    public ResultMetadata getMetadata() {
        return this.metadata;
    }

    @NonNull
    public List<String> getNames() {
        return this.names;
    }

    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @Nullable
    public Integer getServerIndex() {
        return this.serverIndex;
    }

    @NonNull
    public List<ResultType> getTypes() {
        return this.types;
    }

    @Nullable
    public String getUserRecordID() {
        return this.userRecordID;
    }

    public int getUserRecordPriority() {
        return this.userRecordPriority;
    }

    public int hashCode() {
        return Objects.hash(this.id, this.mapboxId, this.types, this.names, this.languages, this.addresses, this.descrAddress, this.matchingName, this.fullAddress, this.distance, this.eta, this.center, this.accuracy, this.routablePoints, this.categories, this.categoryIDs, this.brand, this.brandID, this.icon, this.metadata, this.externalIDs, this.layer, this.userRecordID, Integer.valueOf(this.userRecordPriority), this.action, this.serverIndex);
    }

    public String toString() {
        return "[id: " + RecordUtils.fieldToString(this.id) + ", mapboxId: " + RecordUtils.fieldToString(this.mapboxId) + ", types: " + RecordUtils.fieldToString(this.types) + ", names: " + RecordUtils.fieldToString(this.names) + ", languages: " + RecordUtils.fieldToString(this.languages) + ", addresses: " + RecordUtils.fieldToString(this.addresses) + ", descrAddress: " + RecordUtils.fieldToString(this.descrAddress) + ", matchingName: " + RecordUtils.fieldToString(this.matchingName) + ", fullAddress: " + RecordUtils.fieldToString(this.fullAddress) + ", distance: " + RecordUtils.fieldToString(this.distance) + ", eta: " + RecordUtils.fieldToString(this.eta) + ", center: " + RecordUtils.fieldToString(this.center) + ", accuracy: " + RecordUtils.fieldToString(this.accuracy) + ", routablePoints: " + RecordUtils.fieldToString(this.routablePoints) + ", categories: " + RecordUtils.fieldToString(this.categories) + ", categoryIDs: " + RecordUtils.fieldToString(this.categoryIDs) + ", brand: " + RecordUtils.fieldToString(this.brand) + ", brandID: " + RecordUtils.fieldToString(this.brandID) + ", icon: " + RecordUtils.fieldToString(this.icon) + ", metadata: " + RecordUtils.fieldToString(this.metadata) + ", externalIDs: " + RecordUtils.fieldToString(this.externalIDs) + ", layer: " + RecordUtils.fieldToString(this.layer) + ", userRecordID: " + RecordUtils.fieldToString(this.userRecordID) + ", userRecordPriority: " + RecordUtils.fieldToString(Integer.valueOf(this.userRecordPriority)) + ", action: " + RecordUtils.fieldToString(this.action) + ", serverIndex: " + RecordUtils.fieldToString(this.serverIndex) + "]";
    }
}
