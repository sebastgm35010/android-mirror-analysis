package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.umeng.analytics.pro.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/copilot/SearchResultUsed;", "Lcom/mapbox/navigation/copilot/EventDTO;", f.M, "", "id", "name", "address", "coordinates", "Lcom/mapbox/navigation/copilot/HistoryPoint;", "routablePoint", "", "Lcom/mapbox/navigation/copilot/HistoryRoutablePoint;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/copilot/HistoryPoint;Ljava/util/List;)V", "getAddress", "()Ljava/lang/String;", "getCoordinates", "()Lcom/mapbox/navigation/copilot/HistoryPoint;", "getId", "getName", "getProvider", "getRoutablePoint", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final /* data */ class SearchResultUsed implements EventDTO {

    @NotNull
    private final String address;

    @NotNull
    private final HistoryPoint coordinates;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @NotNull
    private final String provider;

    @Nullable
    private final List<HistoryRoutablePoint> routablePoint;

    public SearchResultUsed(@NotNull String provider, @NotNull String id, @NotNull String name, @NotNull String address, @NotNull HistoryPoint coordinates, @Nullable List<HistoryRoutablePoint> list) {
        Intrinsics.j(provider, "provider");
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(address, "address");
        Intrinsics.j(coordinates, "coordinates");
        this.provider = provider;
        this.id = id;
        this.name = name;
        this.address = address;
        this.coordinates = coordinates;
        this.routablePoint = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchResultUsed copy$default(SearchResultUsed searchResultUsed, String str, String str2, String str3, String str4, HistoryPoint historyPoint, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchResultUsed.provider;
        }
        if ((i7 & 2) != 0) {
            str2 = searchResultUsed.id;
        }
        String str5 = str2;
        if ((i7 & 4) != 0) {
            str3 = searchResultUsed.name;
        }
        String str6 = str3;
        if ((i7 & 8) != 0) {
            str4 = searchResultUsed.address;
        }
        String str7 = str4;
        if ((i7 & 16) != 0) {
            historyPoint = searchResultUsed.coordinates;
        }
        HistoryPoint historyPoint2 = historyPoint;
        if ((i7 & 32) != 0) {
            list = searchResultUsed.routablePoint;
        }
        return searchResultUsed.copy(str, str5, str6, str7, historyPoint2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final HistoryPoint getCoordinates() {
        return this.coordinates;
    }

    @Nullable
    public final List<HistoryRoutablePoint> component6() {
        return this.routablePoint;
    }

    @NotNull
    public final SearchResultUsed copy(@NotNull String provider, @NotNull String id, @NotNull String name, @NotNull String address, @NotNull HistoryPoint coordinates, @Nullable List<HistoryRoutablePoint> routablePoint) {
        Intrinsics.j(provider, "provider");
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(address, "address");
        Intrinsics.j(coordinates, "coordinates");
        return new SearchResultUsed(provider, id, name, address, coordinates, routablePoint);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultUsed)) {
            return false;
        }
        SearchResultUsed searchResultUsed = (SearchResultUsed) other;
        return Intrinsics.e(this.provider, searchResultUsed.provider) && Intrinsics.e(this.id, searchResultUsed.id) && Intrinsics.e(this.name, searchResultUsed.name) && Intrinsics.e(this.address, searchResultUsed.address) && Intrinsics.e(this.coordinates, searchResultUsed.coordinates) && Intrinsics.e(this.routablePoint, searchResultUsed.routablePoint);
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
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

    @NotNull
    public final String getProvider() {
        return this.provider;
    }

    @Nullable
    public final List<HistoryRoutablePoint> getRoutablePoint() {
        return this.routablePoint;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.provider.hashCode() * 31) + this.id.hashCode()) * 31) + this.name.hashCode()) * 31) + this.address.hashCode()) * 31) + this.coordinates.hashCode()) * 31;
        List<HistoryRoutablePoint> list = this.routablePoint;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "SearchResultUsed(provider=" + this.provider + ", id=" + this.id + ", name=" + this.name + ", address=" + this.address + ", coordinates=" + this.coordinates + ", routablePoint=" + this.routablePoint + ')';
    }
}
