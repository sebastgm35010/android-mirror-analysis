package com.mapbox.search.result;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.geojson.Point;
import com.mapbox.search.RequestOptions;
import com.mapbox.search.RequestOptionsKt;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.base.record.BaseIndexableRecord;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResult;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.base.utils.extension.DoubleKt;
import com.mapbox.search.base.utils.extension.RoutablePointKt;
import com.mapbox.search.common.RoutablePoint;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.record.IndexableRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010]\u001a\u00020THÖ\u0001J\u0013\u0010^\u001a\u00020_2\b\u0010`\u001a\u0004\u0018\u00010aH\u0096\u0002J\b\u0010b\u001a\u00020TH\u0016J\b\u0010c\u001a\u00020\u0014H\u0016J\u0019\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020THÖ\u0001R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u0019¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010 R\u001b\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0010\n\u0002\u0010&\u0012\u0004\b#\u0010\b\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u0004\u0018\u00010\"¢\u0006\u0010\n\u0002\u0010&\u0012\u0004\b(\u0010\b\u001a\u0004\b)\u0010%R#\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140+¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\b\u001a\u0004\b-\u0010.R\u0019\u0010/\u001a\u0004\u0018\u00010\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\b\u001a\u0004\b1\u0010 R\u0017\u00102\u001a\u00020\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b3\u0010\b\u001a\u0004\b4\u0010 R\u0019\u00105\u001a\u0004\u0018\u000106¢\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\b\u001a\u0004\b8\u00109R\u0019\u0010:\u001a\u0004\u0018\u00010\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b;\u0010\b\u001a\u0004\b<\u0010 R\u0013\u0010=\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b>\u0010 R\u0019\u0010?\u001a\u0004\u0018\u00010\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b@\u0010\b\u001a\u0004\bA\u0010 R\u0019\u0010B\u001a\u0004\u0018\u00010C¢\u0006\u000e\n\u0000\u0012\u0004\bD\u0010\b\u001a\u0004\bE\u0010FR\u0017\u0010G\u001a\u00020\u0014¢\u0006\u000e\n\u0000\u0012\u0004\bH\u0010\b\u001a\u0004\bI\u0010 R\u0017\u0010J\u001a\u00020K¢\u0006\u000e\n\u0000\u0012\u0004\bL\u0010\b\u001a\u0004\bM\u0010NR\u001f\u0010O\u001a\n\u0012\u0004\u0012\u00020P\u0018\u00010\u0013¢\u0006\u000e\n\u0000\u0012\u0004\bQ\u0010\b\u001a\u0004\bR\u0010\u0017R\u001b\u0010S\u001a\u0004\u0018\u00010T¢\u0006\u0010\n\u0002\u0010X\u0012\u0004\bU\u0010\b\u001a\u0004\bV\u0010WR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u0013¢\u0006\u000e\n\u0000\u0012\u0004\b[\u0010\b\u001a\u0004\b\\\u0010\u0017¨\u0006i"}, d2 = {"Lcom/mapbox/search/result/SearchResult;", "Landroid/os/Parcelable;", TtmlNode.RUBY_BASE, "Lcom/mapbox/search/base/result/BaseSearchResult;", "(Lcom/mapbox/search/base/result/BaseSearchResult;)V", LiveTrackingClientSettings.ACCURACY, "Lcom/mapbox/search/result/ResultAccuracy;", "getAccuracy$annotations", "()V", "getAccuracy", "()Lcom/mapbox/search/result/ResultAccuracy;", "address", "Lcom/mapbox/search/result/SearchAddress;", "getAddress$annotations", "getAddress", "()Lcom/mapbox/search/result/SearchAddress;", "getBase$mapbox_search_android_ndk27_release", "()Lcom/mapbox/search/base/result/BaseSearchResult;", "categories", "", "", "getCategories$annotations", "getCategories", "()Ljava/util/List;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate$annotations", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "getDescriptionText$annotations", "getDescriptionText", "()Ljava/lang/String;", "distanceMeters", "", "getDistanceMeters$annotations", "getDistanceMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "etaMinutes", "getEtaMinutes$annotations", "getEtaMinutes", "externalIDs", "", "getExternalIDs$annotations", "getExternalIDs", "()Ljava/util/Map;", "fullAddress", "getFullAddress$annotations", "getFullAddress", "id", "getId$annotations", "getId", "indexableRecord", "Lcom/mapbox/search/record/IndexableRecord;", "getIndexableRecord$annotations", "getIndexableRecord", "()Lcom/mapbox/search/record/IndexableRecord;", "makiIcon", "getMakiIcon$annotations", "getMakiIcon", "mapboxId", "getMapboxId", "matchingName", "getMatchingName$annotations", "getMatchingName", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/SearchResultMetadata;", "getMetadata$annotations", "getMetadata", "()Lcom/mapbox/search/SearchResultMetadata;", "name", "getName$annotations", "getName", "requestOptions", "Lcom/mapbox/search/RequestOptions;", "getRequestOptions$annotations", "getRequestOptions", "()Lcom/mapbox/search/RequestOptions;", "routablePoints", "Lcom/mapbox/search/common/RoutablePoint;", "getRoutablePoints$annotations", "getRoutablePoints", "serverIndex", "", "getServerIndex$annotations", "getServerIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "types", "Lcom/mapbox/search/result/SearchResultType;", "getTypes$annotations", "getTypes", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchResult> CREATOR = new Creator();

    @Nullable
    private final ResultAccuracy accuracy;

    @Nullable
    private final SearchAddress address;

    @NotNull
    private final BaseSearchResult base;

    @Nullable
    private final List<String> categories;

    @NotNull
    private final Point coordinate;

    @Nullable
    private final String descriptionText;

    @Nullable
    private final Double distanceMeters;

    @Nullable
    private final Double etaMinutes;

    @NotNull
    private final Map<String, String> externalIDs;

    @Nullable
    private final String fullAddress;

    @NotNull
    private final String id;

    @Nullable
    private final IndexableRecord indexableRecord;

    @Nullable
    private final String makiIcon;

    @Nullable
    private final String matchingName;

    @Nullable
    private final SearchResultMetadata metadata;

    @NotNull
    private final String name;

    @NotNull
    private final RequestOptions requestOptions;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @Nullable
    private final Integer serverIndex;

    @NotNull
    private final List<SearchResultType> types;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchResult((BaseSearchResult) parcel.readParcelable(SearchResult.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResult[] newArray(int i7) {
            return new SearchResult[i7];
        }
    }

    public SearchResult(@NotNull BaseSearchResult base) {
        ArrayList arrayList;
        Intrinsics.j(base, "base");
        this.base = base;
        this.requestOptions = RequestOptionsKt.mapToPlatform(base.getRequestOptions());
        this.id = base.getId();
        this.name = base.getName();
        this.matchingName = base.getMatchingName();
        this.descriptionText = base.getDescriptionText();
        BaseSearchAddress address = base.getAddress();
        this.address = address == null ? null : SearchAddressKt.mapToPlatform(address);
        this.fullAddress = base.getFullAddress();
        List<com.mapbox.search.internal.bindgen.RoutablePoint> routablePoints = base.getRoutablePoints();
        if (routablePoints == null) {
            arrayList = null;
        } else {
            List<com.mapbox.search.internal.bindgen.RoutablePoint> list = routablePoints;
            arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(RoutablePointKt.mapToPlatform((com.mapbox.search.internal.bindgen.RoutablePoint) it.next()));
            }
        }
        this.routablePoints = arrayList;
        this.categories = this.base.getCategories();
        this.makiIcon = this.base.getMakiIcon();
        this.coordinate = this.base.getCoordinate();
        com.mapbox.search.internal.bindgen.ResultAccuracy accuracy = this.base.getAccuracy();
        this.accuracy = accuracy == null ? null : ResultAccuracyKt.mapToPlatform(accuracy);
        List<BaseSearchResultType> types = this.base.getTypes();
        ArrayList arrayList2 = new ArrayList(g.v(types, 10));
        Iterator<T> it2 = types.iterator();
        while (it2.hasNext()) {
            arrayList2.add(SearchResultTypeKt.mapToPlatform((BaseSearchResultType) it2.next()));
        }
        this.types = arrayList2;
        this.etaMinutes = this.base.getEtaMinutes();
        ResultMetadata metadata = this.base.getMetadata();
        this.metadata = metadata == null ? null : new SearchResultMetadata(metadata);
        this.externalIDs = this.base.getExternalIDs();
        this.distanceMeters = this.base.getDistanceMeters();
        this.serverIndex = this.base.getServerIndex();
        BaseIndexableRecord indexableRecord = this.base.getIndexableRecord();
        Parcelable sdkResolvedRecord = indexableRecord == null ? null : indexableRecord.getSdkResolvedRecord();
        this.indexableRecord = sdkResolvedRecord instanceof IndexableRecord ? (IndexableRecord) sdkResolvedRecord : null;
    }

    public static /* synthetic */ void getAccuracy$annotations() {
    }

    public static /* synthetic */ void getAddress$annotations() {
    }

    public static /* synthetic */ void getCategories$annotations() {
    }

    public static /* synthetic */ void getCoordinate$annotations() {
    }

    public static /* synthetic */ void getDescriptionText$annotations() {
    }

    public static /* synthetic */ void getDistanceMeters$annotations() {
    }

    public static /* synthetic */ void getEtaMinutes$annotations() {
    }

    public static /* synthetic */ void getExternalIDs$annotations() {
    }

    public static /* synthetic */ void getFullAddress$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getIndexableRecord$annotations() {
    }

    public static /* synthetic */ void getMakiIcon$annotations() {
    }

    public static /* synthetic */ void getMatchingName$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getRequestOptions$annotations() {
    }

    public static /* synthetic */ void getRoutablePoints$annotations() {
    }

    public static /* synthetic */ void getServerIndex$annotations() {
    }

    public static /* synthetic */ void getTypes$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.result.SearchResult");
        }
        SearchResult searchResult = (SearchResult) other;
        return Intrinsics.e(this.requestOptions, searchResult.requestOptions) && Intrinsics.e(this.id, searchResult.id) && Intrinsics.e(getMapboxId(), searchResult.getMapboxId()) && Intrinsics.e(this.name, searchResult.name) && Intrinsics.e(this.matchingName, searchResult.matchingName) && Intrinsics.e(this.descriptionText, searchResult.descriptionText) && Intrinsics.e(this.address, searchResult.address) && Intrinsics.e(this.fullAddress, searchResult.fullAddress) && Intrinsics.e(this.routablePoints, searchResult.routablePoints) && Intrinsics.e(this.categories, searchResult.categories) && Intrinsics.e(this.makiIcon, searchResult.makiIcon) && Intrinsics.e(this.coordinate, searchResult.coordinate) && Intrinsics.e(this.accuracy, searchResult.accuracy) && Intrinsics.e(this.types, searchResult.types) && DoubleKt.safeCompareTo(this.etaMinutes, searchResult.etaMinutes) && Intrinsics.e(this.metadata, searchResult.metadata) && Intrinsics.e(this.externalIDs, searchResult.externalIDs) && DoubleKt.safeCompareTo(this.distanceMeters, searchResult.distanceMeters) && Intrinsics.e(this.serverIndex, searchResult.serverIndex) && Intrinsics.e(this.indexableRecord, searchResult.indexableRecord);
    }

    @Nullable
    public final ResultAccuracy getAccuracy() {
        return this.accuracy;
    }

    @Nullable
    public final SearchAddress getAddress() {
        return this.address;
    }

    @NotNull
    /* JADX INFO: renamed from: getBase$mapbox_search_android_ndk27_release, reason: from getter */
    public final BaseSearchResult getBase() {
        return this.base;
    }

    @Nullable
    public final List<String> getCategories() {
        return this.categories;
    }

    @NotNull
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @Nullable
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    @Nullable
    public final Double getDistanceMeters() {
        return this.distanceMeters;
    }

    @Nullable
    public final Double getEtaMinutes() {
        return this.etaMinutes;
    }

    @NotNull
    public final Map<String, String> getExternalIDs() {
        return this.externalIDs;
    }

    @Nullable
    public final String getFullAddress() {
        return this.fullAddress;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final IndexableRecord getIndexableRecord() {
        return this.indexableRecord;
    }

    @Nullable
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @Nullable
    public final String getMapboxId() {
        return this.base.getMapboxId();
    }

    @Nullable
    public final String getMatchingName() {
        return this.matchingName;
    }

    @Nullable
    public final SearchResultMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final RequestOptions getRequestOptions() {
        return this.requestOptions;
    }

    @Nullable
    public final List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @Nullable
    public final Integer getServerIndex() {
        return this.serverIndex;
    }

    @NotNull
    public final List<SearchResultType> getTypes() {
        return this.types;
    }

    public int hashCode() {
        int iHashCode = ((this.requestOptions.hashCode() * 31) + this.id.hashCode()) * 31;
        String mapboxId = getMapboxId();
        int iHashCode2 = (((iHashCode + (mapboxId != null ? mapboxId.hashCode() : 0)) * 31) + this.name.hashCode()) * 31;
        String str = this.matchingName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descriptionText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SearchAddress searchAddress = this.address;
        int iHashCode5 = (iHashCode4 + (searchAddress == null ? 0 : searchAddress.hashCode())) * 31;
        String str3 = this.fullAddress;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<RoutablePoint> list = this.routablePoints;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.categories;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.makiIcon;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.coordinate.hashCode()) * 31;
        ResultAccuracy resultAccuracy = this.accuracy;
        int iHashCode10 = (((iHashCode9 + (resultAccuracy == null ? 0 : resultAccuracy.hashCode())) * 31) + this.types.hashCode()) * 31;
        Double d7 = this.etaMinutes;
        int iHashCode11 = (iHashCode10 + (d7 == null ? 0 : d7.hashCode())) * 31;
        SearchResultMetadata searchResultMetadata = this.metadata;
        int iHashCode12 = (((iHashCode11 + (searchResultMetadata == null ? 0 : searchResultMetadata.hashCode())) * 31) + this.externalIDs.hashCode()) * 31;
        Double d8 = this.distanceMeters;
        int iHashCode13 = (iHashCode12 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Integer num = this.serverIndex;
        int iIntValue = (iHashCode13 + (num == null ? 0 : num.intValue())) * 31;
        IndexableRecord indexableRecord = this.indexableRecord;
        return iIntValue + (indexableRecord != null ? indexableRecord.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchResult(requestOptions=" + this.requestOptions + ", id='" + this.id + "', mapboxId='" + ((Object) getMapboxId()) + "', name='" + this.name + "', matchingName=" + ((Object) this.matchingName) + ", descriptionText=" + ((Object) this.descriptionText) + ", address=" + this.address + ", fullAddress=" + ((Object) this.fullAddress) + ", routablePoints=" + this.routablePoints + ", categories=" + this.categories + ", makiIcon=" + ((Object) this.makiIcon) + ", coordinate=" + this.coordinate + ", accuracy=" + this.accuracy + ", types=" + this.types + ", etaMinutes=" + this.etaMinutes + ", metadata=" + this.metadata + ", externalIDs=" + this.externalIDs + ", distanceMeters=" + this.distanceMeters + ", serverIndex=" + this.serverIndex + ", indexableRecord=" + this.indexableRecord + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeParcelable(this.base, flags);
    }
}
