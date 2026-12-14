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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u008c\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\t\u0010,\u001a\u00020-HÖ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0096\u0002J\b\u00102\u001a\u00020-H\u0016J\b\u00103\u001a\u00020\u0004H\u0016J\u0019\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020-HÖ\u0001R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001aR\u0016\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u00069"}, d2 = {"Lcom/mapbox/search/record/HistoryRecord;", "Lcom/mapbox/search/record/IndexableRecord;", "Landroid/os/Parcelable;", "id", "", "name", "descriptionText", "address", "Lcom/mapbox/search/result/SearchAddress;", "routablePoints", "", "Lcom/mapbox/search/common/RoutablePoint;", "categories", "makiIcon", "coordinate", "Lcom/mapbox/geojson/Point;", "type", "Lcom/mapbox/search/result/SearchResultType;", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/SearchResultMetadata;", "timestamp", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/result/SearchAddress;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/result/SearchResultType;Lcom/mapbox/search/SearchResultMetadata;J)V", "getAddress", "()Lcom/mapbox/search/result/SearchAddress;", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDescriptionText", "()Ljava/lang/String;", "getId", "indexTokens", "getIndexTokens", "getMakiIcon", "getMetadata", "()Lcom/mapbox/search/SearchResultMetadata;", "getName", "getRoutablePoints", "getTimestamp", "()J", "getType", "()Lcom/mapbox/search/result/SearchResultType;", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryRecord implements IndexableRecord, Parcelable {

    @NotNull
    public static final Parcelable.Creator<HistoryRecord> CREATOR = new Creator();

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
    private final long timestamp;

    @NotNull
    private final SearchResultType type;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<HistoryRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final HistoryRecord createFromParcel(@NotNull Parcel parcel) {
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
                    arrayList.add(parcel.readParcelable(HistoryRecord.class.getClassLoader()));
                }
            }
            return new HistoryRecord(string, string2, string3, searchAddressCreateFromParcel, arrayList, parcel.createStringArrayList(), parcel.readString(), (Point) parcel.readSerializable(), SearchResultType.valueOf(parcel.readString()), parcel.readInt() != 0 ? SearchResultMetadata.CREATOR.createFromParcel(parcel) : null, parcel.readLong());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final HistoryRecord[] newArray(int i7) {
            return new HistoryRecord[i7];
        }
    }

    public HistoryRecord(@NotNull String id, @NotNull String name, @Nullable String str, @Nullable SearchAddress searchAddress, @Nullable List<RoutablePoint> list, @Nullable List<String> list2, @Nullable String str2, @NotNull Point coordinate, @NotNull SearchResultType type, @Nullable SearchResultMetadata searchResultMetadata, long j7) {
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
        this.timestamp = j7;
    }

    public final /* synthetic */ HistoryRecord copy(String id, String name, String descriptionText, SearchAddress address, List routablePoints, List categories, String makiIcon, Point coordinate, SearchResultType type, SearchResultMetadata metadata, long timestamp) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        return new HistoryRecord(id, name, descriptionText, address, routablePoints, categories, makiIcon, coordinate, type, metadata, timestamp);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(HistoryRecord.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.record.HistoryRecord");
        }
        HistoryRecord historyRecord = (HistoryRecord) other;
        return Intrinsics.e(getId(), historyRecord.getId()) && Intrinsics.e(getName(), historyRecord.getName()) && Intrinsics.e(getDescriptionText(), historyRecord.getDescriptionText()) && Intrinsics.e(getAddress(), historyRecord.getAddress()) && Intrinsics.e(getRoutablePoints(), historyRecord.getRoutablePoints()) && Intrinsics.e(getCategories(), historyRecord.getCategories()) && Intrinsics.e(getMakiIcon(), historyRecord.getMakiIcon()) && Intrinsics.e(getCoordinate(), historyRecord.getCoordinate()) && getType() == historyRecord.getType() && Intrinsics.e(getMetadata(), historyRecord.getMetadata()) && this.timestamp == historyRecord.timestamp;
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

    public final long getTimestamp() {
        return this.timestamp;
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
        return ((iHashCode6 + (metadata != null ? metadata.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "HistoryRecord(id='" + getId() + "', name='" + getName() + "', descriptionText=" + ((Object) getDescriptionText()) + ", address=" + getAddress() + ", routablePoints=" + getRoutablePoints() + ", categories=" + getCategories() + ", makiIcon=" + ((Object) getMakiIcon()) + ", coordinate=" + getCoordinate() + ", type=" + getType() + ", metadata=" + getMetadata() + ", timestamp=" + this.timestamp + ')';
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
        parcel.writeLong(this.timestamp);
    }
}
