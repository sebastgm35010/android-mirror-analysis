package com.mapbox.search;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.search.base.MetadataExtKt;
import com.mapbox.search.common.metadata.ImageInfo;
import com.mapbox.search.common.metadata.OpenHours;
import com.mapbox.search.common.metadata.ParkingData;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B±\u0001\b\u0010\u0012$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0016B\u0013\b\u0000\u0012\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019¢\u0006\u0002\u0010\u001aJ\t\u0010E\u001a\u00020\u0007HÖ\u0001J\u0013\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IH\u0096\u0002J\b\u0010J\u001a\u00020\u0007H\u0016J\b\u0010K\u001a\u00020\u0004H\u0016J\u0019\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u0007HÖ\u0001R\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0010\n\u0002\u0010\u001f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010%R\u0019\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010%R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\u001c\u001a\u0004\b,\u0010%R#\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040.¢\u0006\u000e\n\u0000\u0012\u0004\b/\u0010\u001c\u001a\u0004\b0\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\u001c\u001a\u0004\b3\u00104R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b5\u0010\u001c\u001a\u0004\b6\u00107R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\u001c\u001a\u0004\b9\u0010:R\u0019\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b;\u0010\u001c\u001a\u0004\b<\u0010%R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b=\u0010\u001c\u001a\u0004\b>\u00107R\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0010\n\u0002\u0010B\u0012\u0004\b?\u0010\u001c\u001a\u0004\b@\u0010AR\u0019\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bC\u0010\u001c\u001a\u0004\bD\u0010%¨\u0006Q"}, d2 = {"Lcom/mapbox/search/SearchResultMetadata;", "Landroid/os/Parcelable;", TtmlNode.TAG_METADATA, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "reviewCount", "", PalaceGridItemLocal.KEY_PHONE, "website", "averageRating", "", "description", "primaryPhotos", "", "Lcom/mapbox/search/common/metadata/ImageInfo;", "otherPhotos", "openHours", "Lcom/mapbox/search/common/metadata/OpenHours;", PlaceTypes.PARKING, "Lcom/mapbox/search/common/metadata/ParkingData;", "cpsJson", "(Ljava/util/HashMap;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/mapbox/search/common/metadata/OpenHours;Lcom/mapbox/search/common/metadata/ParkingData;Ljava/lang/String;)V", "coreMetadata", "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "(Lcom/mapbox/search/internal/bindgen/ResultMetadata;)V", "getAverageRating$annotations", "()V", "getAverageRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCoreMetadata$mapbox_search_android_ndk27_release", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "countryIso1", "getCountryIso1$annotations", "getCountryIso1", "()Ljava/lang/String;", "countryIso2", "getCountryIso2$annotations", "getCountryIso2", "getCpsJson$annotations", "getCpsJson", "getDescription$annotations", "getDescription", "extraData", "", "getExtraData$annotations", "getExtraData", "()Ljava/util/Map;", "getOpenHours$annotations", "getOpenHours", "()Lcom/mapbox/search/common/metadata/OpenHours;", "getOtherPhotos$annotations", "getOtherPhotos", "()Ljava/util/List;", "getParking$annotations", "getParking", "()Lcom/mapbox/search/common/metadata/ParkingData;", "getPhone$annotations", "getPhone", "getPrimaryPhotos$annotations", "getPrimaryPhotos", "getReviewCount$annotations", "getReviewCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWebsite$annotations", "getWebsite", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchResultMetadata implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SearchResultMetadata> CREATOR = new Creator();

    @Nullable
    private final Double averageRating;

    @NotNull
    private final ResultMetadata coreMetadata;

    @Nullable
    private final String countryIso1;

    @Nullable
    private final String countryIso2;

    @Nullable
    private final String cpsJson;

    @Nullable
    private final String description;

    @NotNull
    private final Map<String, String> extraData;

    @Nullable
    private final OpenHours openHours;

    @Nullable
    private final List<ImageInfo> otherPhotos;

    @Nullable
    private final ParkingData parking;

    @Nullable
    private final String phone;

    @Nullable
    private final List<ImageInfo> primaryPhotos;

    @Nullable
    private final Integer reviewCount;

    @Nullable
    private final String website;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SearchResultMetadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResultMetadata createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new SearchResultMetadata((ResultMetadata) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final SearchResultMetadata[] newArray(int i7) {
            return new SearchResultMetadata[i7];
        }
    }

    public SearchResultMetadata(@NotNull ResultMetadata coreMetadata) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.j(coreMetadata, "coreMetadata");
        this.coreMetadata = coreMetadata;
        HashMap<String, String> data = coreMetadata.getData();
        Intrinsics.i(data, "coreMetadata.data");
        this.extraData = data;
        this.reviewCount = coreMetadata.getReviewCount();
        this.phone = coreMetadata.getPhone();
        this.website = coreMetadata.getWebsite();
        this.averageRating = coreMetadata.getAvRating();
        this.description = coreMetadata.getDescription();
        List<com.mapbox.search.internal.bindgen.ImageInfo> primaryPhoto = coreMetadata.getPrimaryPhoto();
        if (primaryPhoto == null) {
            arrayList = null;
        } else {
            List<com.mapbox.search.internal.bindgen.ImageInfo> list = primaryPhoto;
            arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
            for (com.mapbox.search.internal.bindgen.ImageInfo it : list) {
                Intrinsics.i(it, "it");
                arrayList.add(MetadataExtKt.mapToPlatform(it));
            }
        }
        this.primaryPhotos = arrayList;
        List<com.mapbox.search.internal.bindgen.ImageInfo> otherPhoto = this.coreMetadata.getOtherPhoto();
        if (otherPhoto == null) {
            arrayList2 = null;
        } else {
            List<com.mapbox.search.internal.bindgen.ImageInfo> list2 = otherPhoto;
            arrayList2 = new ArrayList(kotlin.collections.g.v(list2, 10));
            for (com.mapbox.search.internal.bindgen.ImageInfo it2 : list2) {
                Intrinsics.i(it2, "it");
                arrayList2.add(MetadataExtKt.mapToPlatform(it2));
            }
        }
        this.otherPhotos = arrayList2;
        com.mapbox.search.internal.bindgen.OpenHours openHours = this.coreMetadata.getOpenHours();
        this.openHours = openHours == null ? null : MetadataExtKt.mapToPlatform(openHours);
        com.mapbox.search.internal.bindgen.ParkingData parking = this.coreMetadata.getParking();
        this.parking = parking != null ? MetadataExtKt.mapToPlatform(parking) : null;
        this.cpsJson = this.coreMetadata.getCpsJson();
        this.countryIso1 = this.coreMetadata.getData().get("iso_3166_1");
        this.countryIso2 = this.coreMetadata.getData().get("iso_3166_2");
    }

    public static /* synthetic */ void getAverageRating$annotations() {
    }

    public static /* synthetic */ void getCountryIso1$annotations() {
    }

    public static /* synthetic */ void getCountryIso2$annotations() {
    }

    public static /* synthetic */ void getCpsJson$annotations() {
    }

    public static /* synthetic */ void getDescription$annotations() {
    }

    public static /* synthetic */ void getExtraData$annotations() {
    }

    public static /* synthetic */ void getOpenHours$annotations() {
    }

    public static /* synthetic */ void getOtherPhotos$annotations() {
    }

    public static /* synthetic */ void getParking$annotations() {
    }

    public static /* synthetic */ void getPhone$annotations() {
    }

    public static /* synthetic */ void getPrimaryPhotos$annotations() {
    }

    public static /* synthetic */ void getReviewCount$annotations() {
    }

    public static /* synthetic */ void getWebsite$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SearchResultMetadata.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.coreMetadata, ((SearchResultMetadata) other).coreMetadata);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.SearchResultMetadata");
    }

    @Nullable
    public final Double getAverageRating() {
        return this.averageRating;
    }

    /* JADX INFO: renamed from: getCoreMetadata$mapbox_search_android_ndk27_release, reason: from getter */
    public final /* synthetic */ ResultMetadata getCoreMetadata() {
        return this.coreMetadata;
    }

    @Nullable
    public final String getCountryIso1() {
        return this.countryIso1;
    }

    @Nullable
    public final String getCountryIso2() {
        return this.countryIso2;
    }

    @Nullable
    public final String getCpsJson() {
        return this.cpsJson;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final Map<String, String> getExtraData() {
        return this.extraData;
    }

    @Nullable
    public final OpenHours getOpenHours() {
        return this.openHours;
    }

    @Nullable
    public final List<ImageInfo> getOtherPhotos() {
        return this.otherPhotos;
    }

    @Nullable
    public final ParkingData getParking() {
        return this.parking;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final List<ImageInfo> getPrimaryPhotos() {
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
        return this.coreMetadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchResultMetadata(extraData=" + this.extraData + ", reviewCount=" + this.reviewCount + ", phone=" + ((Object) this.phone) + ", website=" + ((Object) this.website) + ", averageRating=" + this.averageRating + ", description=" + ((Object) this.description) + ", primaryPhotos=" + this.primaryPhotos + ", otherPhotos=" + this.otherPhotos + ", openHours=" + this.openHours + ", parking=" + this.parking + ", cpsJson=" + ((Object) this.cpsJson) + ", countryIso1=" + ((Object) this.countryIso1) + ", countryIso2=" + ((Object) this.countryIso2) + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeSerializable(this.coreMetadata);
    }

    public /* synthetic */ SearchResultMetadata(HashMap map, Integer num, String str, String str2, Double d7, String str3, List list, List list2, OpenHours openHours, ParkingData parkingData, String str4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new HashMap() : map, (i7 & 2) != 0 ? null : num, (i7 & 4) != 0 ? null : str, (i7 & 8) != 0 ? null : str2, (i7 & 16) != 0 ? null : d7, (i7 & 32) != 0 ? null : str3, (i7 & 64) != 0 ? null : list, (i7 & 128) != 0 ? null : list2, (i7 & 256) != 0 ? null : openHours, (i7 & 512) != 0 ? null : parkingData, (i7 & 1024) == 0 ? str4 : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchResultMetadata(@NotNull HashMap<String, String> metadata, @Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Double d7, @Nullable String str3, @Nullable List<ImageInfo> list, @Nullable List<ImageInfo> list2, @Nullable OpenHours openHours, @Nullable ParkingData parkingData, @Nullable String str4) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Intrinsics.j(metadata, "metadata");
        com.mapbox.search.internal.bindgen.OpenHours openHoursMapToCore = openHours == null ? null : MetadataExtKt.mapToCore(openHours);
        if (list == null) {
            arrayList = null;
        } else {
            List<ImageInfo> list3 = list;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.g.v(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList3.add(MetadataExtKt.mapToCore((ImageInfo) it.next()));
            }
            arrayList = arrayList3;
        }
        if (list2 == null) {
            arrayList2 = null;
        } else {
            List<ImageInfo> list4 = list2;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList4.add(MetadataExtKt.mapToCore((ImageInfo) it2.next()));
            }
            arrayList2 = arrayList4;
        }
        this(new ResultMetadata(num, str, str2, d7, str3, openHoursMapToCore, arrayList, arrayList2, str4, parkingData != null ? MetadataExtKt.mapToCore(parkingData) : null, metadata));
    }
}
