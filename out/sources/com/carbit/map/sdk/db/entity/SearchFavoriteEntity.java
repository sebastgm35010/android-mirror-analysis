package com.carbit.map.sdk.db.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Entity(tableName = "search_favorite")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/carbit/map/sdk/db/entity/SearchFavoriteEntity;", "", "id", "", "time", "", "data", "(Ljava/lang/String;JLjava/lang/String;)V", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "getId", "setId", "getTime", "()J", "setTime", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class SearchFavoriteEntity {

    @NotNull
    private String data;

    @PrimaryKey
    @NotNull
    private String id;
    private long time;

    public SearchFavoriteEntity() {
        this(null, 0L, null, 7, null);
    }

    public static /* synthetic */ SearchFavoriteEntity copy$default(SearchFavoriteEntity searchFavoriteEntity, String str, long j7, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = searchFavoriteEntity.id;
        }
        if ((i7 & 2) != 0) {
            j7 = searchFavoriteEntity.time;
        }
        if ((i7 & 4) != 0) {
            str2 = searchFavoriteEntity.data;
        }
        return searchFavoriteEntity.copy(str, j7, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final SearchFavoriteEntity copy(@NotNull String id, long time, @NotNull String data) {
        Intrinsics.j(id, "id");
        Intrinsics.j(data, "data");
        return new SearchFavoriteEntity(id, time, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchFavoriteEntity)) {
            return false;
        }
        SearchFavoriteEntity searchFavoriteEntity = (SearchFavoriteEntity) other;
        return Intrinsics.e(this.id, searchFavoriteEntity.id) && this.time == searchFavoriteEntity.time && Intrinsics.e(this.data, searchFavoriteEntity.data);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + Long.hashCode(this.time)) * 31) + this.data.hashCode();
    }

    public final void setData(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.data = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.id = str;
    }

    public final void setTime(long j7) {
        this.time = j7;
    }

    @NotNull
    public String toString() {
        return "SearchFavoriteEntity(id=" + this.id + ", time=" + this.time + ", data=" + this.data + ')';
    }

    public SearchFavoriteEntity(@NotNull String id, long j7, @NotNull String data) {
        Intrinsics.j(id, "id");
        Intrinsics.j(data, "data");
        this.id = id;
        this.time = j7;
        this.data = data;
    }

    public /* synthetic */ SearchFavoriteEntity(String str, long j7, String str2, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? 0L : j7, (i7 & 4) != 0 ? "" : str2);
    }
}
