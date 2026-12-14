package com.mapbox.search.record;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.search.SearchResultMetadata;
import com.mapbox.search.common.RoutablePoint;
import com.mapbox.search.result.SearchAddress;
import com.mapbox.search.result.SearchResultType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u0082\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\t\u0010(\u001a\u00020)HÖ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0096\u0002J\b\u0010.\u001a\u00020)H\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J\u0019\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)HÖ\u0001R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u00065"}, d2 = {"Lcom/mapbox/search/record/FavoriteRecord;", "Lcom/mapbox/search/record/IndexableRecord;", "Landroid/os/Parcelable;", "id", "", "name", "descriptionText", "address", "Lcom/mapbox/search/result/SearchAddress;", "routablePoints", "", "Lcom/mapbox/search/common/RoutablePoint;", "categories", "makiIcon", "coordinate", "Lcom/mapbox/geojson/Point;", "type", "Lcom/mapbox/search/result/SearchResultType;", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/SearchResultMetadata;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/result/SearchAddress;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/result/SearchResultType;Lcom/mapbox/search/SearchResultMetadata;)V", "getAddress", "()Lcom/mapbox/search/result/SearchAddress;", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDescriptionText", "()Ljava/lang/String;", "getId", "indexTokens", "getIndexTokens", "getMakiIcon", "getMetadata", "()Lcom/mapbox/search/SearchResultMetadata;", "getName", "getRoutablePoints", "getType", "()Lcom/mapbox/search/result/SearchResultType;", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FavoriteRecord implements IndexableRecord, Parcelable {

    @NotNull
    public static final Parcelable.Creator<FavoriteRecord> CREATOR = new Creator();

    @Nullable
    private final SearchAddress address;

    @Nullable
    private final List<String> categories;

    @NotNull
    private final Point coordinate;

    @Nullable
    private final String descriptionText;

    @NotNull
    private final String id;

    @Nullable
    private final String makiIcon;

    @Nullable
    private final SearchResultMetadata metadata;

    @NotNull
    private final String name;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @NotNull
    private final SearchResultType type;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<FavoriteRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FavoriteRecord createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            SearchAddress searchAddressCreateFromParcel = parcel.readInt() == 0 ? null : SearchAddress.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(FavoriteRecord.class.getClassLoader()));
                }
            }
            return new FavoriteRecord(string, string2, string3, searchAddressCreateFromParcel, arrayList, parcel.createStringArrayList(), parcel.readString(), (Point) parcel.readSerializable(), SearchResultType.valueOf(parcel.readString()), parcel.readInt() != 0 ? SearchResultMetadata.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final FavoriteRecord[] newArray(int i7) {
            return new FavoriteRecord[i7];
        }
    }

    public FavoriteRecord(@NotNull String id, @NotNull String name, @Nullable String str, @Nullable SearchAddress searchAddress, @Nullable List<RoutablePoint> list, @Nullable List<String> list2, @Nullable String str2, @NotNull Point coordinate, @NotNull SearchResultType type, @Nullable SearchResultMetadata searchResultMetadata) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        this.id = id;
        this.name = name;
        this.descriptionText = str;
        this.address = searchAddress;
        this.routablePoints = list;
        this.categories = list2;
        this.makiIcon = str2;
        this.coordinate = coordinate;
        this.type = type;
        this.metadata = searchResultMetadata;
    }

    public final /* synthetic */ FavoriteRecord copy(String id, String name, String descriptionText, SearchAddress address, List routablePoints, List categories, String makiIcon, Point coordinate, SearchResultType type, SearchResultMetadata metadata) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        return new FavoriteRecord(id, name, descriptionText, address, routablePoints, categories, makiIcon, coordinate, type, metadata);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(FavoriteRecord.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.record.FavoriteRecord");
        }
        FavoriteRecord favoriteRecord = (FavoriteRecord) other;
        return Intrinsics.e(getId(), favoriteRecord.getId()) && Intrinsics.e(getName(), favoriteRecord.getName()) && Intrinsics.e(getDescriptionText(), favoriteRecord.getDescriptionText()) && Intrinsics.e(getAddress(), favoriteRecord.getAddress()) && Intrinsics.e(getRoutablePoints(), favoriteRecord.getRoutablePoints()) && Intrinsics.e(getCategories(), favoriteRecord.getCategories()) && Intrinsics.e(getMakiIcon(), favoriteRecord.getMakiIcon()) && Intrinsics.e(getCoordinate(), favoriteRecord.getCoordinate()) && getType() == favoriteRecord.getType() && Intrinsics.e(getMetadata(), favoriteRecord.getMetadata());
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public SearchAddress getAddress() {
        return this.address;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public List<String> getCategories() {
        return this.categories;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @NotNull
    public Point getCoordinate() {
        return this.coordinate;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public String getDescriptionText() {
        return this.descriptionText;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @NotNull
    public List<String> getIndexTokens() {
        String[] strArr = new String[3];
        SearchAddress address = getAddress();
        strArr[0] = address == null ? null : address.getPlace();
        SearchAddress address2 = getAddress();
        strArr[1] = address2 == null ? null : address2.getStreet();
        SearchAddress address3 = getAddress();
        strArr[2] = address3 != null ? address3.getHouseNumber() : null;
        return kotlin.collections.f.p(strArr);
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public String getMakiIcon() {
        return this.makiIcon;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public SearchResultMetadata getMetadata() {
        return this.metadata;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @Nullable
    public List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @Override // com.mapbox.search.record.IndexableRecord
    @NotNull
    public SearchResultType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((getId().hashCode() * 31) + getName().hashCode()) * 31;
        String descriptionText = getDescriptionText();
        int iHashCode2 = (iHashCode + (descriptionText == null ? 0 : descriptionText.hashCode())) * 31;
        SearchAddress address = getAddress();
        int iHashCode3 = (iHashCode2 + (address == null ? 0 : address.hashCode())) * 31;
        List<RoutablePoint> routablePoints = getRoutablePoints();
        int iHashCode4 = (iHashCode3 + (routablePoints == null ? 0 : routablePoints.hashCode())) * 31;
        List<String> categories = getCategories();
        int iHashCode5 = (iHashCode4 + (categories == null ? 0 : categories.hashCode())) * 31;
        String makiIcon = getMakiIcon();
        int iHashCode6 = (((((iHashCode5 + (makiIcon == null ? 0 : makiIcon.hashCode())) * 31) + getCoordinate().hashCode()) * 31) + getType().hashCode()) * 31;
        SearchResultMetadata metadata = getMetadata();
        return iHashCode6 + (metadata != null ? metadata.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FavoriteRecord(id='" + getId() + "', name='" + getName() + "', descriptionText=" + ((Object) getDescriptionText()) + ", address=" + getAddress() + ", routablePoints=" + getRoutablePoints() + ", categories=" + getCategories() + ", makiIcon=" + ((Object) getMakiIcon()) + ", coordinate=" + getCoordinate() + ", type=" + getType() + ", metadata=" + getMetadata() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.descriptionText);
        SearchAddress searchAddress = this.address;
        if (searchAddress == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            searchAddress.writeToParcel(parcel, flags);
        }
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
        parcel.writeStringList(this.categories);
        parcel.writeString(this.makiIcon);
        parcel.writeSerializable(this.coordinate);
        parcel.writeString(this.type.name());
        SearchResultMetadata searchResultMetadata = this.metadata;
        if (searchResultMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            searchResultMetadata.writeToParcel(parcel, flags);
        }
    }
}
