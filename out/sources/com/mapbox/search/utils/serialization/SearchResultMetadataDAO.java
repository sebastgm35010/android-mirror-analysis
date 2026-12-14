package com.mapbox.search.utils.serialization;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.annotations.SerializedName;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.common.metadata.ImageInfo;
import com.mapbox.search.common.metadata.OpenHours;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0080\b\u0018\u0000 B2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001BB³\u0001\u0012(\b\u0002\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J)\u0010/\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010,J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0013HÆ\u0003J¼\u0001\u0010:\u001a\u00020\u00002(\b\u0002\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010;J\n\u0010<\u001a\u0004\u0018\u00010\u0002H\u0016J\u0013\u0010=\u001a\u00020\u001f2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\bHÖ\u0001J\t\u0010A\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010 R6\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001c¨\u0006C"}, d2 = {"Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;", "Lcom/mapbox/search/utils/serialization/DataAccessObject;", "Lcom/mapbox/search/SearchResultMetadata;", TtmlNode.TAG_METADATA, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "reviewCount", "", PalaceGridItemLocal.KEY_PHONE, "website", "averageRating", "", "description", "primaryPhotos", "", "Lcom/mapbox/search/utils/serialization/ImageInfoDAO;", "otherPhotos", "openHours", "Lcom/mapbox/search/utils/serialization/OpenHoursDAO;", PlaceTypes.PARKING, "Lcom/mapbox/search/utils/serialization/ParkingDataDAO;", "cpsJson", "(Ljava/util/HashMap;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mapbox/search/utils/serialization/OpenHoursDAO;Lcom/mapbox/search/utils/serialization/ParkingDataDAO;Ljava/lang/String;)V", "getAverageRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCpsJson", "()Ljava/lang/String;", "getDescription", SDKConfigParams.KEY_IS_VALID, "", "()Z", "getMetadata", "()Ljava/util/HashMap;", "getOpenHours", "()Lcom/mapbox/search/utils/serialization/OpenHoursDAO;", "getOtherPhotos", "()Ljava/util/List;", "getParking", "()Lcom/mapbox/search/utils/serialization/ParkingDataDAO;", "getPhone", "getPrimaryPhotos", "getReviewCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWebsite", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/util/HashMap;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mapbox/search/utils/serialization/OpenHoursDAO;Lcom/mapbox/search/utils/serialization/ParkingDataDAO;Ljava/lang/String;)Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;", "createData", "equals", "other", "", "hashCode", "toString", "Companion", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchResultMetadataDAO implements DataAccessObject<SearchResultMetadata> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("averageRating")
    @Nullable
    private final Double averageRating;

    @SerializedName("cpsJson")
    @Nullable
    private final String cpsJson;

    @SerializedName("description")
    @Nullable
    private final String description;

    @SerializedName(TtmlNode.TAG_METADATA)
    @Nullable
    private final HashMap<String, String> metadata;

    @SerializedName("openHours")
    @Nullable
    private final OpenHoursDAO openHours;

    @SerializedName("otherPhotos")
    @Nullable
    private final List<ImageInfoDAO> otherPhotos;

    @SerializedName(PlaceTypes.PARKING)
    @Nullable
    private final ParkingDataDAO parking;

    @SerializedName(PalaceGridItemLocal.KEY_PHONE)
    @Nullable
    private final String phone;

    @SerializedName("primaryPhotos")
    @Nullable
    private final List<ImageInfoDAO> primaryPhotos;

    @SerializedName("reviewCount")
    @Nullable
    private final Integer reviewCount;

    @SerializedName("website")
    @Nullable
    private final String website;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO$Companion;", "", "()V", "create", "Lcom/mapbox/search/utils/serialization/SearchResultMetadataDAO;", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/SearchResultMetadata;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final SearchResultMetadataDAO create(@Nullable SearchResultMetadata metadata) {
            ArrayList arrayList;
            ArrayList arrayList2 = null;
            if (metadata == null) {
                return null;
            }
            HashMap<String, String> data = metadata.getCoreMetadata().getData();
            Integer reviewCount = metadata.getReviewCount();
            String phone = metadata.getPhone();
            String website = metadata.getWebsite();
            Double averageRating = metadata.getAverageRating();
            String description = metadata.getDescription();
            List<ImageInfo> primaryPhotos = metadata.getPrimaryPhotos();
            if (primaryPhotos == null) {
                arrayList = null;
            } else {
                List<ImageInfo> list = primaryPhotos;
                arrayList = new ArrayList(g.v(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(ImageInfoDAO.INSTANCE.create((ImageInfo) it.next()));
                }
            }
            List<ImageInfo> otherPhotos = metadata.getOtherPhotos();
            if (otherPhotos != null) {
                List<ImageInfo> list2 = otherPhotos;
                arrayList2 = new ArrayList(g.v(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(ImageInfoDAO.INSTANCE.create((ImageInfo) it2.next()));
                }
            }
            return new SearchResultMetadataDAO(data, reviewCount, phone, website, averageRating, description, arrayList, arrayList2, OpenHoursDAO.INSTANCE.create(metadata.getOpenHours()), ParkingDataDAO.INSTANCE.create(metadata.getParking()), metadata.getCpsJson());
        }

        private Companion() {
        }
    }

    public SearchResultMetadataDAO() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    public final HashMap<String, String> component1() {
        return this.metadata;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ParkingDataDAO getParking() {
        return this.parking;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCpsJson() {
        return this.cpsJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWebsite() {
        return this.website;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAverageRating() {
        return this.averageRating;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final List<ImageInfoDAO> component7() {
        return this.primaryPhotos;
    }

    @Nullable
    public final List<ImageInfoDAO> component8() {
        return this.otherPhotos;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OpenHoursDAO getOpenHours() {
        return this.openHours;
    }

    @NotNull
    public final SearchResultMetadataDAO copy(@Nullable HashMap<String, String> metadata, @Nullable Integer reviewCount, @Nullable String phone, @Nullable String website, @Nullable Double averageRating, @Nullable String description, @Nullable List<ImageInfoDAO> primaryPhotos, @Nullable List<ImageInfoDAO> otherPhotos, @Nullable OpenHoursDAO openHours, @Nullable ParkingDataDAO parking, @Nullable String cpsJson) {
        return new SearchResultMetadataDAO(metadata, reviewCount, phone, website, averageRating, description, primaryPhotos, otherPhotos, openHours, parking, cpsJson);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultMetadataDAO)) {
            return false;
        }
        SearchResultMetadataDAO searchResultMetadataDAO = (SearchResultMetadataDAO) other;
        return Intrinsics.e(this.metadata, searchResultMetadataDAO.metadata) && Intrinsics.e(this.reviewCount, searchResultMetadataDAO.reviewCount) && Intrinsics.e(this.phone, searchResultMetadataDAO.phone) && Intrinsics.e(this.website, searchResultMetadataDAO.website) && Intrinsics.e(this.averageRating, searchResultMetadataDAO.averageRating) && Intrinsics.e(this.description, searchResultMetadataDAO.description) && Intrinsics.e(this.primaryPhotos, searchResultMetadataDAO.primaryPhotos) && Intrinsics.e(this.otherPhotos, searchResultMetadataDAO.otherPhotos) && Intrinsics.e(this.openHours, searchResultMetadataDAO.openHours) && Intrinsics.e(this.parking, searchResultMetadataDAO.parking) && Intrinsics.e(this.cpsJson, searchResultMetadataDAO.cpsJson);
    }

    @Nullable
    public final Double getAverageRating() {
        return this.averageRating;
    }

    @Nullable
    public final String getCpsJson() {
        return this.cpsJson;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final HashMap<String, String> getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final OpenHoursDAO getOpenHours() {
        return this.openHours;
    }

    @Nullable
    public final List<ImageInfoDAO> getOtherPhotos() {
        return this.otherPhotos;
    }

    @Nullable
    public final ParkingDataDAO getParking() {
        return this.parking;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final List<ImageInfoDAO> getPrimaryPhotos() {
        return this.primaryPhotos;
    }

    @Nullable
    public final Integer getReviewCount() {
        return this.reviewCount;
    }

    @Nullable
    public final String getWebsite() {
        return this.website;
    }

    public int hashCode() {
        HashMap<String, String> map = this.metadata;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.reviewCount;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.phone;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.website;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d7 = this.averageRating;
        int iHashCode5 = (iHashCode4 + (d7 == null ? 0 : d7.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ImageInfoDAO> list = this.primaryPhotos;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<ImageInfoDAO> list2 = this.otherPhotos;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        OpenHoursDAO openHoursDAO = this.openHours;
        int iHashCode9 = (iHashCode8 + (openHoursDAO == null ? 0 : openHoursDAO.hashCode())) * 31;
        ParkingDataDAO parkingDataDAO = this.parking;
        int iHashCode10 = (iHashCode9 + (parkingDataDAO == null ? 0 : parkingDataDAO.hashCode())) * 31;
        String str4 = this.cpsJson;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    public boolean isValid() {
        ParkingDataDAO parkingDataDAO;
        OpenHoursDAO openHoursDAO = this.openHours;
        return (openHoursDAO == null || openHoursDAO.isValid()) && ((parkingDataDAO = this.parking) == null || parkingDataDAO.isValid());
    }

    @NotNull
    public String toString() {
        return "SearchResultMetadataDAO(metadata=" + this.metadata + ", reviewCount=" + this.reviewCount + ", phone=" + ((Object) this.phone) + ", website=" + ((Object) this.website) + ", averageRating=" + this.averageRating + ", description=" + ((Object) this.description) + ", primaryPhotos=" + this.primaryPhotos + ", otherPhotos=" + this.otherPhotos + ", openHours=" + this.openHours + ", parking=" + this.parking + ", cpsJson=" + ((Object) this.cpsJson) + ')';
    }

    public SearchResultMetadataDAO(@Nullable HashMap<String, String> map, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Double d7, @Nullable String str3, @Nullable List<ImageInfoDAO> list, @Nullable List<ImageInfoDAO> list2, @Nullable OpenHoursDAO openHoursDAO, @Nullable ParkingDataDAO parkingDataDAO, @Nullable String str4) {
        this.metadata = map;
        this.reviewCount = num;
        this.phone = str;
        this.website = str2;
        this.averageRating = d7;
        this.description = str3;
        this.primaryPhotos = list;
        this.otherPhotos = list2;
        this.openHours = openHoursDAO;
        this.parking = parkingDataDAO;
        this.cpsJson = str4;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mapbox.search.utils.serialization.DataAccessObject
    @Nullable
    public SearchResultMetadata createData() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List<ImageInfoDAO> list = this.primaryPhotos;
        if (list == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (((ImageInfoDAO) obj).isValid()) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(g.v(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((ImageInfoDAO) it.next()).createData());
            }
            arrayList = arrayList4;
        }
        List<ImageInfoDAO> list2 = this.otherPhotos;
        if (list2 == null) {
            arrayList2 = null;
        } else {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : list2) {
                if (((ImageInfoDAO) obj2).isValid()) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList(g.v(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList6.add(((ImageInfoDAO) it2.next()).createData());
            }
            arrayList2 = arrayList6;
        }
        if (this.metadata == null && arrayList == null && arrayList2 == null) {
            return null;
        }
        HashMap<String, String> map = this.metadata;
        if (map == null) {
            map = new HashMap<>();
        }
        HashMap<String, String> map2 = map;
        Integer num = this.reviewCount;
        String str = this.phone;
        String str2 = this.website;
        Double d7 = this.averageRating;
        String str3 = this.description;
        OpenHoursDAO openHoursDAO = this.openHours;
        OpenHours openHoursCreateData = openHoursDAO == null ? null : openHoursDAO.createData();
        ParkingDataDAO parkingDataDAO = this.parking;
        return new SearchResultMetadata(map2, num, str, str2, d7, str3, arrayList, arrayList2, openHoursCreateData, parkingDataDAO != null ? parkingDataDAO.createData() : null, this.cpsJson);
    }

    public /* synthetic */ SearchResultMetadataDAO(HashMap map, Integer num, String str, String str2, Double d7, String str3, List list, List list2, OpenHoursDAO openHoursDAO, ParkingDataDAO parkingDataDAO, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : map, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? null : str, (i7 & 8) != 0 ? null : str2, (i7 & 16) != 0 ? null : d7, (i7 & 32) != 0 ? null : str3, (i7 & 64) != 0 ? null : list, (i7 & 128) != 0 ? null : list2, (i7 & 256) != 0 ? null : openHoursDAO, (i7 & 512) != 0 ? null : parkingDataDAO, (i7 & 1024) == 0 ? str4 : null);
    }
}
