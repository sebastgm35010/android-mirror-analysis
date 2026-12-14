package com.mapbox.search.base.record;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.result.BaseSearchResultType;
import com.mapbox.search.internal.bindgen.ResultMetadata;
import com.mapbox.search.internal.bindgen.RoutablePoint;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\b\u0012\u00060\nj\u0002`\u000b\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u000e\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\u0016\u001a\u00020\u0001¢\u0006\u0002\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0011\u0010,\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010.\u001a\u00020\u0001HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u00102\u001a\u000e\u0012\b\u0012\u00060\nj\u0002`\u000b\u0018\u00010\tHÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u0011HÆ\u0003J©\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\b\u0012\u00060\nj\u0002`\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0010\b\u0002\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0001HÆ\u0001J\t\u00108\u001a\u000209HÖ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u000209HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001J\u0019\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u000209HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0019\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u0014¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u001d\u0010\b\u001a\u000e\u0012\b\u0012\u00060\nj\u0002`\u000b\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\u0016\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u0006E"}, d2 = {"Lcom/mapbox/search/base/record/BaseIndexableRecord;", "Landroid/os/Parcelable;", "id", "", "name", "descriptionText", "address", "Lcom/mapbox/search/base/result/BaseSearchAddress;", "routablePoints", "", "Lcom/mapbox/search/internal/bindgen/RoutablePoint;", "Lcom/mapbox/search/base/core/CoreRoutablePoint;", "categories", "makiIcon", "coordinate", "Lcom/mapbox/geojson/Point;", "type", "Lcom/mapbox/search/base/result/BaseSearchResultType;", TtmlNode.TAG_METADATA, "Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "Lcom/mapbox/search/base/core/CoreResultMetadata;", "indexTokens", "sdkResolvedRecord", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/search/base/result/BaseSearchAddress;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/mapbox/geojson/Point;Lcom/mapbox/search/base/result/BaseSearchResultType;Lcom/mapbox/search/internal/bindgen/ResultMetadata;Ljava/util/List;Landroid/os/Parcelable;)V", "getAddress", "()Lcom/mapbox/search/base/result/BaseSearchAddress;", "getCategories", "()Ljava/util/List;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "getDescriptionText", "()Ljava/lang/String;", "getId", "getIndexTokens", "getMakiIcon", "getMetadata", "()Lcom/mapbox/search/internal/bindgen/ResultMetadata;", "getName", "getRoutablePoints", "getSdkResolvedRecord", "()Landroid/os/Parcelable;", "getType", "()Lcom/mapbox/search/base/result/BaseSearchResultType;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class BaseIndexableRecord implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<BaseIndexableRecord> CREATOR = new Creator();

    @Nullable
    private final BaseSearchAddress address;

    @Nullable
    private final List<String> categories;

    @NotNull
    private final Point coordinate;

    @Nullable
    private final String descriptionText;

    @NotNull
    private final String id;

    @NotNull
    private final List<String> indexTokens;

    @Nullable
    private final String makiIcon;

    @Nullable
    private final ResultMetadata metadata;

    @NotNull
    private final String name;

    @Nullable
    private final List<RoutablePoint> routablePoints;

    @NotNull
    private final Parcelable sdkResolvedRecord;

    @NotNull
    private final BaseSearchResultType type;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<BaseIndexableRecord> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecord createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList arrayList = null;
            BaseSearchAddress baseSearchAddressCreateFromParcel = parcel.readInt() == 0 ? null : BaseSearchAddress.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new BaseIndexableRecord(string, string2, string3, baseSearchAddressCreateFromParcel, arrayList, parcel.createStringArrayList(), parcel.readString(), (Point) parcel.readSerializable(), BaseSearchResultType.valueOf(parcel.readString()), (ResultMetadata) parcel.readSerializable(), parcel.createStringArrayList(), parcel.readParcelable(BaseIndexableRecord.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final BaseIndexableRecord[] newArray(int i7) {
            return new BaseIndexableRecord[i7];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseIndexableRecord(@NotNull String id, @NotNull String name, @Nullable String str, @Nullable BaseSearchAddress baseSearchAddress, @Nullable List<? extends RoutablePoint> list, @Nullable List<String> list2, @Nullable String str2, @NotNull Point coordinate, @NotNull BaseSearchResultType type, @Nullable ResultMetadata resultMetadata, @NotNull List<String> indexTokens, @NotNull Parcelable sdkResolvedRecord) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        Intrinsics.j(indexTokens, "indexTokens");
        Intrinsics.j(sdkResolvedRecord, "sdkResolvedRecord");
        this.id = id;
        this.name = name;
        this.descriptionText = str;
        this.address = baseSearchAddress;
        this.routablePoints = list;
        this.categories = list2;
        this.makiIcon = str2;
        this.coordinate = coordinate;
        this.type = type;
        this.metadata = resultMetadata;
        this.indexTokens = indexTokens;
        this.sdkResolvedRecord = sdkResolvedRecord;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ResultMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<String> component11() {
        return this.indexTokens;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Parcelable getSdkResolvedRecord() {
        return this.sdkResolvedRecord;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescriptionText() {
        return this.descriptionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BaseSearchAddress getAddress() {
        return this.address;
    }

    @Nullable
    public final List<RoutablePoint> component5() {
        return this.routablePoints;
    }

    @Nullable
    public final List<String> component6() {
        return this.categories;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Point getCoordinate() {
        return this.coordinate;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BaseSearchResultType getType() {
        return this.type;
    }

    @NotNull
    public final BaseIndexableRecord copy(@NotNull String id, @NotNull String name, @Nullable String descriptionText, @Nullable BaseSearchAddress address, @Nullable List<? extends RoutablePoint> routablePoints, @Nullable List<String> categories, @Nullable String makiIcon, @NotNull Point coordinate, @NotNull BaseSearchResultType type, @Nullable ResultMetadata metadata, @NotNull List<String> indexTokens, @NotNull Parcelable sdkResolvedRecord) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(coordinate, "coordinate");
        Intrinsics.j(type, "type");
        Intrinsics.j(indexTokens, "indexTokens");
        Intrinsics.j(sdkResolvedRecord, "sdkResolvedRecord");
        return new BaseIndexableRecord(id, name, descriptionText, address, routablePoints, categories, makiIcon, coordinate, type, metadata, indexTokens, sdkResolvedRecord);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseIndexableRecord)) {
            return false;
        }
        BaseIndexableRecord baseIndexableRecord = (BaseIndexableRecord) other;
        return Intrinsics.e(this.id, baseIndexableRecord.id) && Intrinsics.e(this.name, baseIndexableRecord.name) && Intrinsics.e(this.descriptionText, baseIndexableRecord.descriptionText) && Intrinsics.e(this.address, baseIndexableRecord.address) && Intrinsics.e(this.routablePoints, baseIndexableRecord.routablePoints) && Intrinsics.e(this.categories, baseIndexableRecord.categories) && Intrinsics.e(this.makiIcon, baseIndexableRecord.makiIcon) && Intrinsics.e(this.coordinate, baseIndexableRecord.coordinate) && this.type == baseIndexableRecord.type && Intrinsics.e(this.metadata, baseIndexableRecord.metadata) && Intrinsics.e(this.indexTokens, baseIndexableRecord.indexTokens) && Intrinsics.e(this.sdkResolvedRecord, baseIndexableRecord.sdkResolvedRecord);
    }

    @Nullable
    public final BaseSearchAddress getAddress() {
        return this.address;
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

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<String> getIndexTokens() {
        return this.indexTokens;
    }

    @Nullable
    public final String getMakiIcon() {
        return this.makiIcon;
    }

    @Nullable
    public final ResultMetadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<RoutablePoint> getRoutablePoints() {
        return this.routablePoints;
    }

    @NotNull
    public final Parcelable getSdkResolvedRecord() {
        return this.sdkResolvedRecord;
    }

    @NotNull
    public final BaseSearchResultType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.descriptionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        BaseSearchAddress baseSearchAddress = this.address;
        int iHashCode3 = (iHashCode2 + (baseSearchAddress == null ? 0 : baseSearchAddress.hashCode())) * 31;
        List<RoutablePoint> list = this.routablePoints;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.categories;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.makiIcon;
        int iHashCode6 = (((((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.coordinate.hashCode()) * 31) + this.type.hashCode()) * 31;
        ResultMetadata resultMetadata = this.metadata;
        return ((((iHashCode6 + (resultMetadata != null ? resultMetadata.hashCode() : 0)) * 31) + this.indexTokens.hashCode()) * 31) + this.sdkResolvedRecord.hashCode();
    }

    @NotNull
    public String toString() {
        return "BaseIndexableRecord(id=" + this.id + ", name=" + this.name + ", descriptionText=" + ((Object) this.descriptionText) + ", address=" + this.address + ", routablePoints=" + this.routablePoints + ", categories=" + this.categories + ", makiIcon=" + ((Object) this.makiIcon) + ", coordinate=" + this.coordinate + ", type=" + this.type + ", metadata=" + this.metadata + ", indexTokens=" + this.indexTokens + ", sdkResolvedRecord=" + this.sdkResolvedRecord + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.descriptionText);
        BaseSearchAddress baseSearchAddress = this.address;
        if (baseSearchAddress == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseSearchAddress.writeToParcel(parcel, flags);
        }
        List<RoutablePoint> list = this.routablePoints;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<RoutablePoint> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeSerializable(it.next());
            }
        }
        parcel.writeStringList(this.categories);
        parcel.writeString(this.makiIcon);
        parcel.writeSerializable(this.coordinate);
        parcel.writeString(this.type.name());
        parcel.writeSerializable(this.metadata);
        parcel.writeStringList(this.indexTokens);
        parcel.writeParcelable(this.sdkResolvedRecord, flags);
    }
}
