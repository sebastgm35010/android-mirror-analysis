package com.mapbox.search.offline;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.geojson.Point;
import com.mapbox.search.base.logger.LogKt;
import com.mapbox.search.base.result.BaseRawResultType;
import com.mapbox.search.base.result.BaseRawSearchResult;
import com.mapbox.search.base.result.BaseSearchAddress;
import com.mapbox.search.base.utils.extension.RoutablePointKt;
import com.mapbox.search.common.RoutablePoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Parcelize
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010)\u001a\u00020*HÖ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0096\u0002J\b\u0010/\u001a\u00020*H\u0016J\b\u00100\u001a\u00020\u000eH\u0016J\u0019\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020*HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u00066"}, d2 = {"Lcom/mapbox/search/offline/OfflineSearchResult;", "Landroid/os/Parcelable;", "rawSearchResult", "Lcom/mapbox/search/base/result/BaseRawSearchResult;", "(Lcom/mapbox/search/base/result/BaseRawSearchResult;)V", "address", "Lcom/mapbox/search/offline/OfflineSearchAddress;", "getAddress", "()Lcom/mapbox/search/offline/OfflineSearchAddress;", "coordinate", "Lcom/mapbox/geojson/Point;", "getCoordinate", "()Lcom/mapbox/geojson/Point;", "descriptionText", "", "getDescriptionText", "()Ljava/lang/String;", "distanceMeters", "", "getDistanceMeters", "()Ljava/lang/Double;", "id", "getId", "mapboxId", "getMapboxId", "name", "getName", "offlineType", "Lcom/mapbox/search/offline/OfflineSearchResultType;", "getOfflineType$annotations", "()V", "getRawSearchResult$offline_ndk27_release", "()Lcom/mapbox/search/base/result/BaseRawSearchResult;", "routablePoints", "", "Lcom/mapbox/search/common/RoutablePoint;", "getRoutablePoints", "()Ljava/util/List;", "type", "getType", "()Lcom/mapbox/search/offline/OfflineSearchResultType;", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "offline-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineSearchResult implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OfflineSearchResult> CREATOR = new Creator();

    @NotNull
    private final OfflineSearchResultType offlineType;

    @NotNull
    private final BaseRawSearchResult rawSearchResult;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OfflineSearchResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineSearchResult createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.j(parcel, "parcel");
            return new OfflineSearchResult((BaseRawSearchResult) parcel.readParcelable(OfflineSearchResult.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final OfflineSearchResult[] newArray(int i7) {
            return new OfflineSearchResult[i7];
        }
    }

    public OfflineSearchResult(@NotNull BaseRawSearchResult rawSearchResult) {
        Intrinsics.j(rawSearchResult, "rawSearchResult");
        this.rawSearchResult = rawSearchResult;
        if (!(rawSearchResult.getCenter() != null)) {
            throw new IllegalStateException("Server search result must have a coordinate".toString());
        }
        List<BaseRawResultType> types = rawSearchResult.getTypes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            OfflineSearchResultType offlineSearchResultTypeTryMapToOfflineSdkType = OfflineSearchResultTypeKt.tryMapToOfflineSdkType((BaseRawResultType) it.next());
            if (offlineSearchResultTypeTryMapToOfflineSdkType != null) {
                arrayList.add(offlineSearchResultTypeTryMapToOfflineSdkType);
            }
        }
        OfflineSearchResultType offlineSearchResultType = (OfflineSearchResultType) CollectionsKt___CollectionsKt.i0(arrayList);
        if (offlineSearchResultType == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Unsupported in offline SDK result types: ");
            sb.append(getRawSearchResult());
            sb.append(".types. Fallback to ");
            OfflineSearchResultType offlineSearchResultType2 = OfflineSearchResultType.PLACE;
            sb.append(offlineSearchResultType2);
            new IllegalStateException(sb.toString().toString(), null);
            LogKt.logw$default(("Unsupported in offline SDK result types: " + getRawSearchResult() + ".types. Fallback to " + offlineSearchResultType2).toString(), null, 2, null);
            offlineSearchResultType = offlineSearchResultType2;
        }
        this.offlineType = offlineSearchResultType;
    }

    private static /* synthetic */ void getOfflineType$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(OfflineSearchResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other != null) {
            return Intrinsics.e(this.rawSearchResult, ((OfflineSearchResult) other).rawSearchResult);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.search.offline.OfflineSearchResult");
    }

    @Nullable
    public final OfflineSearchAddress getAddress() {
        BaseSearchAddress baseSearchAddress;
        List<BaseSearchAddress> addresses = this.rawSearchResult.getAddresses();
        if (addresses == null || (baseSearchAddress = (BaseSearchAddress) CollectionsKt___CollectionsKt.i0(addresses)) == null) {
            return null;
        }
        return OfflineSearchAddressKt.mapToOfflineSdkType(baseSearchAddress);
    }

    @NotNull
    public final Point getCoordinate() {
        Point center = this.rawSearchResult.getCenter();
        if (center != null) {
            return center;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @Nullable
    public final String getDescriptionText() {
        return this.rawSearchResult.getDescriptionAddress();
    }

    @Nullable
    public final Double getDistanceMeters() {
        return this.rawSearchResult.getDistanceMeters();
    }

    @NotNull
    public final String getId() {
        return this.rawSearchResult.getId();
    }

    @Nullable
    public final String getMapboxId() {
        return this.rawSearchResult.getMapboxId();
    }

    @NotNull
    public final String getName() {
        return this.rawSearchResult.getNames().get(0);
    }

    @NotNull
    /* JADX INFO: renamed from: getRawSearchResult$offline_ndk27_release, reason: from getter */
    public final BaseRawSearchResult getRawSearchResult() {
        return this.rawSearchResult;
    }

    @Nullable
    public final List<RoutablePoint> getRoutablePoints() {
        List<com.mapbox.search.internal.bindgen.RoutablePoint> routablePoints = this.rawSearchResult.getRoutablePoints();
        if (routablePoints == null) {
            return null;
        }
        List<com.mapbox.search.internal.bindgen.RoutablePoint> list = routablePoints;
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(RoutablePointKt.mapToPlatform((com.mapbox.search.internal.bindgen.RoutablePoint) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final OfflineSearchResultType getOfflineType() {
        return this.offlineType;
    }

    public int hashCode() {
        return this.rawSearchResult.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfflineSearchResult(id='" + getId() + "', mapboxId='" + ((Object) getMapboxId()) + "', name='" + getName() + "', descriptionText=" + ((Object) getDescriptionText()) + ", address=" + getAddress() + ", coordinate=" + getCoordinate() + ", routablePoints=" + getRoutablePoints() + ", type=" + getOfflineType() + ", distanceMeters=" + getDistanceMeters() + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.j(parcel, "out");
        parcel.writeParcelable(this.rawSearchResult, flags);
    }
}
