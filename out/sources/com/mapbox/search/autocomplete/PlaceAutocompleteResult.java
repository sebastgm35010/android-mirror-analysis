package com.mapbox.search.autocomplete;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.utils.extension.DoubleKt;
import com.mapbox.search.common.RoutablePoint;
import com.mapbox.search.common.metadata.ImageInfo;
import com.mapbox.search.common.metadata.OpenHours;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Parcelize
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BË\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t¢\u0006\u0002\u0010\u001eJ\t\u0010;\u001a\u00020\u0017HÖ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010?H\u0096\u0002J\b\u0010@\u001a\u00020\u0017H\u0016J\b\u0010A\u001a\u00020\u0003H\u0016J\u0019\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b(\u0010\"R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010#\u001a\u0004\b)\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010+R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0019\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b3\u0010%R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010+¨\u0006G"}, d2 = {"Lcom/mapbox/search/autocomplete/PlaceAutocompleteResult;", "Landroid/os/Parcelable;", "id", "", "mapboxId", "name", "coordinate", "Lcom/mapbox/geojson/Point;", "routablePoints", "", "Lcom/mapbox/search/common/RoutablePoint;", "makiIcon", "distanceMeters", "", "etaMinutes", "address", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteAddress;", "type", "Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "categories", PalaceGridItemLocal.KEY_PHONE, "website", "reviewCount", "", "averageRating", "openHours", "Lcom/mapbox/search/common/metadata/OpenHours;", "primaryPhotos", "Lcom/mapbox/search/common/metadata/ImageInfo;", "otherPhotos", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Lcom/mapbox/search/autocomplete/PlaceAutocompleteAddress;Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Lcom/mapbox/search/common/metadata/OpenHours;Ljava/util/List;Ljava/util/List;)V", "getAddress", "()Lcom/mapbox/search/autocomplete/PlaceAutocompleteAddress;", "getAverageRating", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDistanceMeters", "getEtaMinutes", "getId", "()Ljava/lang/String;", "getMakiIcon", "getMapboxId", "getName", "getOpenHours", "()Lcom/mapbox/search/common/metadata/OpenHours;", "getOtherPhotos", "getPhone", "getPrimaryPhotos", "getReviewCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRoutablePoints", "getType", "()Lcom/mapbox/search/autocomplete/PlaceAutocompleteType;", "getWebsite", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "place-autocomplete-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceAutocompleteResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlaceAutocompleteResult> CREATOR = new Creator();

    @Nullable
    private final PlaceAutocompleteAddress address;

    @Nullable
    private final Double averageRating;

    @Nullable
    private final List<String> categories;

    @NotNull
    private final Point coordinate;

    @Nullable
    private final Double distanceMeters;

    @Nullable
    private final Double etaMinutes;

    @NotNull
    private final String id;

    @Nullable
    private final String makiIcon;

    @Nullable
    private final String mapboxId;

    @NotNull
    private final String name;

    @Nullable
    private final OpenHours openHours;

    @Nullable
    private final List<ImageInfo> otherPhotos;

    @Nullable
    private final String phone;

    @Nullable
    private final List<ImageInfo> primaryPhotos;

    @Nullable
    private final Integer reviewCount;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @NotNull
    private final PlaceAutocompleteType type;

    @Nullable
    private final String website;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlaceAutocompleteResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteResult createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Point point = (Point) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(PlaceAutocompleteResult.class.getClassLoader()));
                }
            }
            String string4 = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Double dValueOf2 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            PlaceAutocompleteAddress placeAutocompleteAddressCreateFromParcel = parcel.readInt() == 0 ? null : PlaceAutocompleteAddress.CREATOR.createFromParcel(parcel);
            PlaceAutocompleteType placeAutocompleteType = (PlaceAutocompleteType) parcel.readParcelable(PlaceAutocompleteResult.class.getClassLoader());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Double dValueOf3 = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            OpenHours openHours = (OpenHours) parcel.readParcelable(PlaceAutocompleteResult.class.getClassLoader());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i9 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i9);
                int i10 = 0;
                while (i10 != i9) {
                    arrayList4.add(parcel.readParcelable(PlaceAutocompleteResult.class.getClassLoader()));
                    i10++;
                    i9 = i9;
                }
                arrayList2 = arrayList4;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i11);
                int i12 = 0;
                while (i12 != i11) {
                    arrayList5.add(parcel.readParcelable(PlaceAutocompleteResult.class.getClassLoader()));
                    i12++;
                    i11 = i11;
                }
                arrayList3 = arrayList5;
            }
            return new PlaceAutocompleteResult(string, string2, string3, point, arrayList, string4, dValueOf, dValueOf2, placeAutocompleteAddressCreateFromParcel, placeAutocompleteType, arrayListCreateStringArrayList, string5, string6, numValueOf, dValueOf3, openHours, arrayList2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final PlaceAutocompleteResult[] newArray(int i7) {
            return new PlaceAutocompleteResult[i7];
        }
    }

    public PlaceAutocompleteResult(@NotNull String id, @Nullable String str, @NotNull String name, @NotNull Point coordinate, @Nullable List<RoutablePoint> list, @Nullable String str2, @Nullable Double d7, @Nullable Double d8, @Nullable PlaceAutocompleteAddress placeAutocompleteAddress, @NotNull PlaceAutocompleteType type, @Nullable List<String> list2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, @Nullable Double d9, @Nullable OpenHours openHours, @Nullable List<ImageInfo> list3, @Nullable List<ImageInfo> list4) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        this.id = id;
        this.mapboxId = str;
        this.name = name;
        this.coordinate = coordinate;
        this.routablePoints = list;
        this.makiIcon = str2;
        this.distanceMeters = d7;
        this.etaMinutes = d8;
        this.address = placeAutocompleteAddress;
        this.type = type;
        this.categories = list2;
        this.phone = str3;
        this.website = str4;
        this.reviewCount = num;
        this.averageRating = d9;
        this.openHours = openHours;
        this.primaryPhotos = list3;
        this.otherPhotos = list4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(PlaceAutocompleteResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.autocomplete.PlaceAutocompleteResult");
        }
        PlaceAutocompleteResult placeAutocompleteResult = (PlaceAutocompleteResult) other;
        return Intrinsics.e(this.id, placeAutocompleteResult.id) && Intrinsics.e(this.mapboxId, placeAutocompleteResult.mapboxId) && Intrinsics.e(this.name, placeAutocompleteResult.name) && Intrinsics.e(this.coordinate, placeAutocompleteResult.coordinate) && Intrinsics.e(this.routablePoints, placeAutocompleteResult.routablePoints) && Intrinsics.e(this.makiIcon, placeAutocompleteResult.makiIcon) && DoubleKt.safeCompareTo(this.distanceMeters, placeAutocompleteResult.distanceMeters) && DoubleKt.safeCompareTo(this.etaMinutes, placeAutocompleteResult.etaMinutes) && Intrinsics.e(this.address, placeAutocompleteResult.address) && Intrinsics.e(this.type, placeAutocompleteResult.type) && Intrinsics.e(this.categories, placeAutocompleteResult.categories) && Intrinsics.e(this.phone, placeAutocompleteResult.phone) && Intrinsics.e(this.website, placeAutocompleteResult.website) && Intrinsics.e(this.reviewCount, placeAutocompleteResult.reviewCount) && DoubleKt.safeCompareTo(this.averageRating, placeAutocompleteResult.averageRating) && Intrinsics.e(this.openHours, placeAutocompleteResult.openHours) && Intrinsics.e(this.primaryPhotos, placeAutocompleteResult.primaryPhotos) && Intrinsics.e(this.otherPhotos, placeAutocompleteResult.otherPhotos);
    }

    @Nullable
    public final PlaceAutocompleteAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final Double getAverageRating() {
        return this.averageRating;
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
    public final Double getDistanceMeters() {
        return this.distanceMeters;
    }

    @Nullable
    public final Double getEtaMinutes() {
        return this.etaMinutes;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @Nullable
    public final String getMapboxId() {
        return this.mapboxId;
    }

    @NotNull
    public final String getName() {
        return this.name;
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
    public final List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @NotNull
    public final PlaceAutocompleteType getType() {
        return this.type;
    }

    @Nullable
    public final String getWebsite() {
        return this.website;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.mapboxId;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.name.hashCode()) * 31) + this.coordinate.hashCode()) * 31;
        List<RoutablePoint> list = this.routablePoints;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.makiIcon;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d7 = this.distanceMeters;
        int iHashCode5 = (iHashCode4 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.etaMinutes;
        int iHashCode6 = (iHashCode5 + (d8 == null ? 0 : d8.hashCode())) * 31;
        PlaceAutocompleteAddress placeAutocompleteAddress = this.address;
        int iHashCode7 = (((iHashCode6 + (placeAutocompleteAddress == null ? 0 : placeAutocompleteAddress.hashCode())) * 31) + this.type.hashCode()) * 31;
        List<String> list2 = this.categories;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.phone;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.website;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.reviewCount;
        int iIntValue = (iHashCode10 + (num == null ? 0 : num.intValue())) * 31;
        Double d9 = this.averageRating;
        int iHashCode11 = (iIntValue + (d9 == null ? 0 : d9.hashCode())) * 31;
        OpenHours openHours = this.openHours;
        int iHashCode12 = (iHashCode11 + (openHours == null ? 0 : openHours.hashCode())) * 31;
        List<ImageInfo> list3 = this.primaryPhotos;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ImageInfo> list4 = this.otherPhotos;
        return iHashCode13 + (list4 != null ? list4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlaceAutocompleteResult(id=" + this.id + ", mapboxId=" + ((Object) this.mapboxId) + ", name='" + this.name + "', coordinate=" + this.coordinate + ", routablePoints=" + this.routablePoints + ", makiIcon=" + ((Object) this.makiIcon) + ", distanceMeters=" + this.distanceMeters + ", etaMinutes=" + this.etaMinutes + ", address=" + this.address + ", type=" + this.type + ", categories=" + this.categories + ", phone=" + ((Object) this.phone) + ", website=" + ((Object) this.website) + ", reviewCount=" + this.reviewCount + ", averageRating=" + this.averageRating + ", openHours=" + this.openHours + ", primaryPhotos=" + this.primaryPhotos + ", otherPhotos=" + this.otherPhotos + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.mapboxId);
        parcel.writeString(this.name);
        parcel.writeSerializable(this.coordinate);
        List<RoutablePoint> list = this.routablePoints;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<RoutablePoint> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable(it.next(), flags);
            }
        }
        parcel.writeString(this.makiIcon);
        Double d7 = this.distanceMeters;
        if (d7 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d7.doubleValue());
        }
        Double d8 = this.etaMinutes;
        if (d8 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d8.doubleValue());
        }
        PlaceAutocompleteAddress placeAutocompleteAddress = this.address;
        if (placeAutocompleteAddress == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            placeAutocompleteAddress.writeToParcel(parcel, flags);
        }
        parcel.writeParcelable(this.type, flags);
        parcel.writeStringList(this.categories);
        parcel.writeString(this.phone);
        parcel.writeString(this.website);
        Integer num = this.reviewCount;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Double d9 = this.averageRating;
        if (d9 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d9.doubleValue());
        }
        parcel.writeParcelable(this.openHours, flags);
        List<ImageInfo> list2 = this.primaryPhotos;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            Iterator<ImageInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                parcel.writeParcelable(it2.next(), flags);
            }
        }
        List<ImageInfo> list3 = this.otherPhotos;
        if (list3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list3.size());
        Iterator<ImageInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            parcel.writeParcelable(it3.next(), flags);
        }
    }
}
