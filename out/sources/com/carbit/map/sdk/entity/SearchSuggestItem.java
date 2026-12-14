package com.carbit.map.sdk.entity;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B7\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0010JJ\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0014HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000e¨\u0006("}, d2 = {"Lcom/carbit/map/sdk/entity/SearchSuggestItem;", "Ljava/io/Serializable;", "suggestion", "Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion;", "(Lcom/carbit/map/sdk/entity/SuggestResponse$Suggestion;)V", "name", "", "mapbox_id", "feature_type", "address", "distance", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "getAddress", "()Ljava/lang/String;", "getDistance", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getFeature_type", "index", "", "getIndex", "()I", "setIndex", "(I)V", "getMapbox_id", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Lcom/carbit/map/sdk/entity/SearchSuggestItem;", "equals", "", "other", "", "hashCode", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchSuggestItem implements Serializable {

    @Nullable
    private final String address;

    @Nullable
    private final Double distance;

    @Nullable
    private final String feature_type;
    private int index;

    @Nullable
    private final String mapbox_id;

    @Nullable
    private final String name;

    public SearchSuggestItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Double d7) {
        this.name = str;
        this.mapbox_id = str2;
        this.feature_type = str3;
        this.address = str4;
        this.distance = d7;
    }

    public static /* synthetic */ SearchSuggestItem copy$default(SearchSuggestItem searchSuggestItem, String str, String str2, String str3, String str4, Double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchSuggestItem.name;
        }
        if ((i7 & 2) != 0) {
            str2 = searchSuggestItem.mapbox_id;
        }
        String str5 = str2;
        if ((i7 & 4) != 0) {
            str3 = searchSuggestItem.feature_type;
        }
        String str6 = str3;
        if ((i7 & 8) != 0) {
            str4 = searchSuggestItem.address;
        }
        String str7 = str4;
        if ((i7 & 16) != 0) {
            d7 = searchSuggestItem.distance;
        }
        return searchSuggestItem.copy(str, str5, str6, str7, d7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMapbox_id() {
        return this.mapbox_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFeature_type() {
        return this.feature_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getDistance() {
        return this.distance;
    }

    @NotNull
    public final SearchSuggestItem copy(@Nullable String name, @Nullable String mapbox_id, @Nullable String feature_type, @Nullable String address, @Nullable Double distance) {
        return new SearchSuggestItem(name, mapbox_id, feature_type, address, distance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchSuggestItem)) {
            return false;
        }
        SearchSuggestItem searchSuggestItem = (SearchSuggestItem) other;
        return Intrinsics.e(this.name, searchSuggestItem.name) && Intrinsics.e(this.mapbox_id, searchSuggestItem.mapbox_id) && Intrinsics.e(this.feature_type, searchSuggestItem.feature_type) && Intrinsics.e(this.address, searchSuggestItem.address) && Intrinsics.e(this.distance, searchSuggestItem.distance);
    }

    @Nullable
    public final String getAddress() {
        return this.address;
    }

    @Nullable
    public final Double getDistance() {
        return this.distance;
    }

    @Nullable
    public final String getFeature_type() {
        return this.feature_type;
    }

    public final int getIndex() {
        return this.index;
    }

    @Nullable
    public final String getMapbox_id() {
        return this.mapbox_id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mapbox_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.feature_type;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.address;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d7 = this.distance;
        return iHashCode4 + (d7 != null ? d7.hashCode() : 0);
    }

    public final void setIndex(int i7) {
        this.index = i7;
    }

    @NotNull
    public String toString() {
        return "SearchSuggestItem(name=" + ((Object) this.name) + ", mapbox_id=" + ((Object) this.mapbox_id) + ", feature_type=" + ((Object) this.feature_type) + ", address=" + ((Object) this.address) + ", distance=" + this.distance + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchSuggestItem(@NotNull SuggestResponse.Suggestion suggestion) {
        this(suggestion.getName(), suggestion.getMapbox_id(), suggestion.getFeature_type(), suggestion.getPlace_formatted(), Double.valueOf(suggestion.getDistance()));
        Intrinsics.j(suggestion, "suggestion");
    }
}
