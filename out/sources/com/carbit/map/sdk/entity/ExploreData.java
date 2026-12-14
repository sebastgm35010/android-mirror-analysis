package com.carbit.map.sdk.entity;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/carbit/map/sdk/entity/ExploreData;", "", "list", "", "Lcom/carbit/map/sdk/entity/ExploreItem;", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "setList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExploreData {

    @Nullable
    private List<ExploreItem> list;

    /* JADX WARN: Multi-variable type inference failed */
    public ExploreData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExploreData copy$default(ExploreData exploreData, List list, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = exploreData.list;
        }
        return exploreData.copy(list);
    }

    @Nullable
    public final List<ExploreItem> component1() {
        return this.list;
    }

    @NotNull
    public final ExploreData copy(@Nullable List<ExploreItem> list) {
        return new ExploreData(list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExploreData) && Intrinsics.e(this.list, ((ExploreData) other).list);
    }

    @Nullable
    public final List<ExploreItem> getList() {
        return this.list;
    }

    public int hashCode() {
        List<ExploreItem> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setList(@Nullable List<ExploreItem> list) {
        this.list = list;
    }

    @NotNull
    public String toString() {
        return "ExploreData(list=" + this.list + ')';
    }

    public ExploreData(@Nullable List<ExploreItem> list) {
        this.list = list;
    }

    public /* synthetic */ ExploreData(List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : list);
    }
}
