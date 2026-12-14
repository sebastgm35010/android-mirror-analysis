package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/copilot/HistorySearchResult;", "", "id", "", "name", "address", "coordinates", "Lcom/mapbox/navigation/copilot/HistoryPoint;", "routablePoint", "", "Lcom/mapbox/navigation/copilot/HistoryRoutablePoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/copilot/HistoryPoint;Ljava/util/List;)V", "getAddress", "()Ljava/lang/String;", "getCoordinates", "()Lcom/mapbox/navigation/copilot/HistoryPoint;", "getId", "getName", "getRoutablePoint", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final /* data */ class HistorySearchResult {

    @NotNull
    private final String address;

    @Nullable
    private final HistoryPoint coordinates;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @Nullable
    private final List<HistoryRoutablePoint> routablePoint;

    public HistorySearchResult(@NotNull String id, @NotNull String name, @NotNull String address, @Nullable HistoryPoint historyPoint, @Nullable List<HistoryRoutablePoint> list) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(address, "address");
        this.id = id;
        this.name = name;
        this.address = address;
        this.coordinates = historyPoint;
        this.routablePoint = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HistorySearchResult copy$default(HistorySearchResult historySearchResult, String str, String str2, String str3, HistoryPoint historyPoint, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = historySearchResult.id;
        }
        if ((i7 & 2) != 0) {
            str2 = historySearchResult.name;
        }
        String str4 = str2;
        if ((i7 & 4) != 0) {
            str3 = historySearchResult.address;
        }
        String str5 = str3;
        if ((i7 & 8) != 0) {
            historyPoint = historySearchResult.coordinates;
        }
        HistoryPoint historyPoint2 = historyPoint;
        if ((i7 & 16) != 0) {
            list = historySearchResult.routablePoint;
        }
        return historySearchResult.copy(str, str4, str5, historyPoint2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final HistoryPoint getCoordinates() {
        return this.coordinates;
    }

    @Nullable
    public final List<HistoryRoutablePoint> component5() {
        return this.routablePoint;
    }

    @NotNull
    public final HistorySearchResult copy(@NotNull String id, @NotNull String name, @NotNull String address, @Nullable HistoryPoint coordinates, @Nullable List<HistoryRoutablePoint> routablePoint) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(address, "address");
        return new HistorySearchResult(id, name, address, coordinates, routablePoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistorySearchResult)) {
            return false;
        }
        HistorySearchResult historySearchResult = (HistorySearchResult) other;
        return Intrinsics.e(this.id, historySearchResult.id) && Intrinsics.e(this.name, historySearchResult.name) && Intrinsics.e(this.address, historySearchResult.address) && Intrinsics.e(this.coordinates, historySearchResult.coordinates) && Intrinsics.e(this.routablePoint, historySearchResult.routablePoint);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final HistoryPoint getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final List<HistoryRoutablePoint> getRoutablePoint() {
        return this.routablePoint;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.address.hashCode()) * 31;
        HistoryPoint historyPoint = this.coordinates;
        int iHashCode2 = (iHashCode + (historyPoint == null ? 0 : historyPoint.hashCode())) * 31;
        List<HistoryRoutablePoint> list = this.routablePoint;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HistorySearchResult(id=" + this.id + ", name=" + this.name + ", address=" + this.address + ", coordinates=" + this.coordinates + ", routablePoint=" + this.routablePoint + ')';
    }
}
