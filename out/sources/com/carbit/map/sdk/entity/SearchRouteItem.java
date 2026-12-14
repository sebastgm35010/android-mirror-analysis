package com.carbit.map.sdk.entity;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006 "}, d2 = {"Lcom/carbit/map/sdk/entity/SearchRouteItem;", "Ljava/io/Serializable;", "index", "", "id", "", "time", "distance", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDistance", "()Ljava/lang/String;", "setDistance", "(Ljava/lang/String;)V", "getId", "setId", "getIndex", "()I", "setIndex", "(I)V", "getTime", "setTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchRouteItem implements Serializable {

    @Nullable
    private String distance;

    @Nullable
    private String id;
    private int index;

    @Nullable
    private String time;

    public SearchRouteItem(int i7, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.index = i7;
        this.id = str;
        this.time = str2;
        this.distance = str3;
    }

    public static /* synthetic */ SearchRouteItem copy$default(SearchRouteItem searchRouteItem, int i7, String str, String str2, String str3, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = searchRouteItem.index;
        }
        if ((i8 & 2) != 0) {
            str = searchRouteItem.id;
        }
        if ((i8 & 4) != 0) {
            str2 = searchRouteItem.time;
        }
        if ((i8 & 8) != 0) {
            str3 = searchRouteItem.distance;
        }
        return searchRouteItem.copy(i7, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDistance() {
        return this.distance;
    }

    @NotNull
    public final SearchRouteItem copy(int index, @Nullable String id, @Nullable String time, @Nullable String distance) {
        return new SearchRouteItem(index, id, time, distance);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchRouteItem)) {
            return false;
        }
        SearchRouteItem searchRouteItem = (SearchRouteItem) other;
        return this.index == searchRouteItem.index && Intrinsics.e(this.id, searchRouteItem.id) && Intrinsics.e(this.time, searchRouteItem.time) && Intrinsics.e(this.distance, searchRouteItem.distance);
    }

    @Nullable
    public final String getDistance() {
        return this.distance;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    @Nullable
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.index) * 31;
        String str = this.id;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.time;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.distance;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDistance(@Nullable String str) {
        this.distance = str;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setIndex(int i7) {
        this.index = i7;
    }

    public final void setTime(@Nullable String str) {
        this.time = str;
    }

    @NotNull
    public String toString() {
        return "SearchRouteItem(index=" + this.index + ", id=" + ((Object) this.id) + ", time=" + ((Object) this.time) + ", distance=" + ((Object) this.distance) + ')';
    }
}
