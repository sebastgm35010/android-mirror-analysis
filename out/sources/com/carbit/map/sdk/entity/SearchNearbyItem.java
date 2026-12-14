package com.carbit.map.sdk.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/SearchNearbyItem;", "", "strId", "", "resId", "(II)V", "getResId", "()I", "getStrId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchNearbyItem {
    private final int resId;
    private final int strId;

    public SearchNearbyItem(int i7, int i8) {
        this.strId = i7;
        this.resId = i8;
    }

    public static /* synthetic */ SearchNearbyItem copy$default(SearchNearbyItem searchNearbyItem, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = searchNearbyItem.strId;
        }
        if ((i9 & 2) != 0) {
            i8 = searchNearbyItem.resId;
        }
        return searchNearbyItem.copy(i7, i8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStrId() {
        return this.strId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getResId() {
        return this.resId;
    }

    @NotNull
    public final SearchNearbyItem copy(int strId, int resId) {
        return new SearchNearbyItem(strId, resId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchNearbyItem)) {
            return false;
        }
        SearchNearbyItem searchNearbyItem = (SearchNearbyItem) other;
        return this.strId == searchNearbyItem.strId && this.resId == searchNearbyItem.resId;
    }

    public final int getResId() {
        return this.resId;
    }

    public final int getStrId() {
        return this.strId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.strId) * 31) + Integer.hashCode(this.resId);
    }

    @NotNull
    public String toString() {
        return "SearchNearbyItem(strId=" + this.strId + ", resId=" + this.resId + ')';
    }
}
