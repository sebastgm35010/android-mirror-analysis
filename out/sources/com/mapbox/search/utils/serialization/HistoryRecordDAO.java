package com.mapbox.search.utils.serialization;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.mapbox.geojson.Point;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.common.RoutablePoint;
import com.mapbox.search.record.HistoryRecord;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResultType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u0000 A2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0095\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u000b\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0011HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011HÆ\u0003J\u009e\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020\u0002H\u0016J\u0013\u0010;\u001a\u00020!2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0004HÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+¨\u0006B"}, d2 = {"Lcom/mapbox/search/utils/serialization/HistoryRecordDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/record/HistoryRecord;", "id", "", "name", "coordinate", "Lcom/mapbox/geojson/Point;", "descriptionText", "address", "Lcom/mapbox/search/utils/serialization/SearchAddressDAO;", "timestamp", "", "searchResultType", "Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;", "makiIcon", "categories", "", "routablePoints", "Lcom/mapbox/search/utils/serialization/RoutablePointDAO;", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/String;Lcom/mapbox/search/utils/serialization/SearchAddressDAO;Ljava/lang/Long;Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;)V", "getAddress", "()Lcom/mapbox/search/utils/serialization/SearchAddressDAO;", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDescriptionText", "()Ljava/lang/String;", "getId", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getMakiIcon", "getMetadata", "()Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;", "getName", "getRoutablePoints", "getSearchResultType", "()Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;", "getTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/lang/String;Lcom/mapbox/search/utils/serialization/SearchAddressDAO;Ljava/lang/Long;Lcom/mapbox/search/utils/serialization/SearchResultTypeDAO;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;)Lcom/mapbox/search/utils/serialization/HistoryRecordDAO;", "createData", "equals", "other", "", "hashCode", "", "toString", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class HistoryRecordDAO implements DataAccessObject<HistoryRecord> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("address")
    @Nullable
    private final SearchAddressDAO address;

    @SerializedName("categories")
    @Nullable
    private final List<String> categories;

    @SerializedName("coordinate")
    @Nullable
    private final Point coordinate;

    @SerializedName("descriptionText")
    @Nullable
    private final String descriptionText;

    @SerializedName("id")
    @Nullable
    private final String id;

    @SerializedName("makiIcon")
    @Nullable
    private final String makiIcon;

    @SerializedName(TtmlNode.TAG_METADATA)
    @Nullable
    private final SearchResultMetadataDAO metadata;

    @SerializedName("name")
    @Nullable
    private final String name;

    @SerializedName("routablePoints")
    @Nullable
    private final List<RoutablePointDAO> routablePoints;

    @SerializedName("searchResultType")
    @Nullable
    private final SearchResultTypeDAO searchResultType;

    @SerializedName("timestamp")
    @Nullable
    private final Long timestamp;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/HistoryRecordDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/HistoryRecordDAO;", "historyRecord", "Lcom/mapbox/search/record/HistoryRecord;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HistoryRecordDAO create(@NotNull HistoryRecord historyRecord) {
            ArrayList arrayList;
            Intrinsics.j(historyRecord, "historyRecord");
            String id = historyRecord.getId();
            String name = historyRecord.getName();
            Point coordinate = historyRecord.getCoordinate();
            String descriptionText = historyRecord.getDescriptionText();
            SearchAddressDAO searchAddressDAOCreate = SearchAddressDAO.INSTANCE.create(historyRecord.getAddress());
            long timestamp = historyRecord.getTimestamp();
            String makiIcon = historyRecord.getMakiIcon();
            List<String> categories = historyRecord.getCategories();
            SearchResultTypeDAO searchResultTypeDAOCreate = SearchResultTypeDAO.INSTANCE.create(historyRecord.getType());
            List<RoutablePoint> routablePoints = historyRecord.getRoutablePoints();
            if (routablePoints == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList();
                Iterator<T> it = routablePoints.iterator();
                while (it.hasNext()) {
                    RoutablePointDAO routablePointDAOCreate = RoutablePointDAO.INSTANCE.create((RoutablePoint) it.next());
                    if (routablePointDAOCreate != null) {
                        arrayList.add(routablePointDAOCreate);
                    }
                }
            }
            return new HistoryRecordDAO(id, name, coordinate, descriptionText, searchAddressDAOCreate, Long.valueOf(timestamp), searchResultTypeDAOCreate, makiIcon, categories, arrayList, SearchResultMetadataDAO.INSTANCE.create(historyRecord.getMetadata()));
        }

        private Companion() {
        }
    }

    public HistoryRecordDAO() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<RoutablePointDAO> component10() {
        return this.routablePoints;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SearchResultMetadataDAO getMetadata() {
        return this.metadata;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SearchAddressDAO getAddress() {
        return this.address;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SearchResultTypeDAO getSearchResultType() {
        return this.searchResultType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @Nullable
    public final List<String> component9() {
        return this.categories;
    }

    @NotNull
    public final HistoryRecordDAO copy(@Nullable String id, @Nullable String name, @Nullable Point coordinate, @Nullable String descriptionText, @Nullable SearchAddressDAO address, @Nullable Long timestamp, @Nullable SearchResultTypeDAO searchResultType, @Nullable String makiIcon, @Nullable List<String> categories, @Nullable List<RoutablePointDAO> routablePoints, @Nullable SearchResultMetadataDAO metadata) {
        return new HistoryRecordDAO(id, name, coordinate, descriptionText, address, timestamp, searchResultType, makiIcon, categories, routablePoints, metadata);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryRecordDAO)) {
            return false;
        }
        HistoryRecordDAO historyRecordDAO = (HistoryRecordDAO) other;
        return Intrinsics.e(this.id, historyRecordDAO.id) && Intrinsics.e(this.name, historyRecordDAO.name) && Intrinsics.e(this.coordinate, historyRecordDAO.coordinate) && Intrinsics.e(this.descriptionText, historyRecordDAO.descriptionText) && Intrinsics.e(this.address, historyRecordDAO.address) && Intrinsics.e(this.timestamp, historyRecordDAO.timestamp) && this.searchResultType == historyRecordDAO.searchResultType && Intrinsics.e(this.makiIcon, historyRecordDAO.makiIcon) && Intrinsics.e(this.categories, historyRecordDAO.categories) && Intrinsics.e(this.routablePoints, historyRecordDAO.routablePoints) && Intrinsics.e(this.metadata, historyRecordDAO.metadata);
    }

    @Nullable
    public final SearchAddressDAO getAddress() {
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

    @Nullable
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @Nullable
    public final SearchResultMetadataDAO getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<RoutablePointDAO> getRoutablePoints() {
        return this.routablePoints;
    }

    @Nullable
    public final SearchResultTypeDAO getSearchResultType() {
        return this.searchResultType;
    }

    @Nullable
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Point point = this.coordinate;
        int iHashCode3 = (iHashCode2 + (point == null ? 0 : point.hashCode())) * 31;
        String str3 = this.descriptionText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SearchAddressDAO searchAddressDAO = this.address;
        int iHashCode5 = (iHashCode4 + (searchAddressDAO == null ? 0 : searchAddressDAO.hashCode())) * 31;
        Long l6 = this.timestamp;
        int iHashCode6 = (iHashCode5 + (l6 == null ? 0 : l6.hashCode())) * 31;
        SearchResultTypeDAO searchResultTypeDAO = this.searchResultType;
        int iHashCode7 = (iHashCode6 + (searchResultTypeDAO == null ? 0 : searchResultTypeDAO.hashCode())) * 31;
        String str4 = this.makiIcon;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.categories;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        List<RoutablePointDAO> list2 = this.routablePoints;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        SearchResultMetadataDAO searchResultMetadataDAO = this.metadata;
        return iHashCode10 + (searchResultMetadataDAO != null ? searchResultMetadataDAO.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    /* JADX WARN: Code duplicated, block: B:46:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        SearchAddressDAO searchAddressDAO;
        SearchResultTypeDAO searchResultTypeDAO;
        SearchResultMetadataDAO searchResultMetadataDAO;
        if (this.id != null && this.name != null && this.coordinate != null && this.timestamp != null && (((searchAddressDAO = this.address) == null || searchAddressDAO.isValid()) && (searchResultTypeDAO = this.searchResultType) != null && searchResultTypeDAO.isValid())) {
            List<RoutablePointDAO> list = this.routablePoints;
            if (list == null) {
                searchResultMetadataDAO = this.metadata;
                if (searchResultMetadataDAO != null || searchResultMetadataDAO.isValid()) {
                    return true;
                }
            } else {
                List<RoutablePointDAO> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    searchResultMetadataDAO = this.metadata;
                    if (searchResultMetadataDAO != null) {
                        return true;
                    }
                } else {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (!((RoutablePointDAO) it.next()).isValid()) {
                        }
                    }
                    searchResultMetadataDAO = this.metadata;
                    if (searchResultMetadataDAO != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public String toString() {
        return "HistoryRecordDAO(id=" + ((Object) this.id) + ", name=" + ((Object) this.name) + ", coordinate=" + this.coordinate + ", descriptionText=" + ((Object) this.descriptionText) + ", address=" + this.address + ", timestamp=" + this.timestamp + ", searchResultType=" + this.searchResultType + ", makiIcon=" + ((Object) this.makiIcon) + ", categories=" + this.categories + ", routablePoints=" + this.routablePoints + ", metadata=" + this.metadata + ')';
    }

    public HistoryRecordDAO(@Nullable String str, @Nullable String str2, @Nullable Point point, @Nullable String str3, @Nullable SearchAddressDAO searchAddressDAO, @Nullable Long l6, @Nullable SearchResultTypeDAO searchResultTypeDAO, @Nullable String str4, @Nullable List<String> list, @Nullable List<RoutablePointDAO> list2, @Nullable SearchResultMetadataDAO searchResultMetadataDAO) {
        this.id = str;
        this.name = str2;
        this.coordinate = point;
        this.descriptionText = str3;
        this.address = searchAddressDAO;
        this.timestamp = l6;
        this.searchResultType = searchResultTypeDAO;
        this.makiIcon = str4;
        this.categories = list;
        this.routablePoints = list2;
        this.metadata = searchResultMetadataDAO;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @NotNull
    public HistoryRecord createData() {
        ArrayList arrayList;
        String str = this.id;
        Intrinsics.g(str);
        String str2 = this.name;
        Intrinsics.g(str2);
        String str3 = this.descriptionText;
        SearchAddressDAO searchAddressDAO = this.address;
        SearchAddress searchAddressCreateData = searchAddressDAO == null ? null : searchAddressDAO.createData();
        List<RoutablePointDAO> list = this.routablePoints;
        if (list == null) {
            arrayList = null;
        } else {
            List<RoutablePointDAO> list2 = list;
            arrayList = new ArrayList(g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((RoutablePointDAO) it.next()).createData());
            }
        }
        List<String> list3 = this.categories;
        String str4 = this.makiIcon;
        Point point = this.coordinate;
        Intrinsics.g(point);
        SearchResultTypeDAO searchResultTypeDAO = this.searchResultType;
        Intrinsics.g(searchResultTypeDAO);
        SearchResultType searchResultTypeCreateData = searchResultTypeDAO.createData();
        SearchResultMetadataDAO searchResultMetadataDAO = this.metadata;
        SearchResultMetadata searchResultMetadataCreateData = searchResultMetadataDAO == null ? null : searchResultMetadataDAO.createData();
        Long l6 = this.timestamp;
        Intrinsics.g(l6);
        return new HistoryRecord(str, str2, str3, searchAddressCreateData, arrayList, list3, str4, point, searchResultTypeCreateData, searchResultMetadataCreateData, l6.longValue());
    }

    public /* synthetic */ HistoryRecordDAO(String str, String str2, Point point, String str3, SearchAddressDAO searchAddressDAO, Long l6, SearchResultTypeDAO searchResultTypeDAO, String str4, List list, List list2, SearchResultMetadataDAO searchResultMetadataDAO, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : point, (i7 & 8) != 0 ? null : str3, (i7 & 16) != 0 ? null : searchAddressDAO, (i7 & 32) != 0 ? null : l6, (i7 & 64) != 0 ? null : searchResultTypeDAO, (i7 & 128) != 0 ? null : str4, (i7 & 256) != 0 ? null : list, (i7 & 512) != 0 ? null : list2, (i7 & 1024) == 0 ? searchResultMetadataDAO : null);
    }
}
