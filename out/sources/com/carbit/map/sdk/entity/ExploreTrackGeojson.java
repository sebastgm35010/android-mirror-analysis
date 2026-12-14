package com.carbit.map.sdk.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/carbit/map/sdk/entity/ExploreTrackGeojson;", "", "geojson", "", "(Ljava/lang/String;)V", "getGeojson", "()Ljava/lang/String;", "setGeojson", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExploreTrackGeojson {

    @SerializedName("all_points")
    @Nullable
    private String geojson;

    /* JADX WARN: Multi-variable type inference failed */
    public ExploreTrackGeojson() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExploreTrackGeojson copy$default(ExploreTrackGeojson exploreTrackGeojson, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = exploreTrackGeojson.geojson;
        }
        return exploreTrackGeojson.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGeojson() {
        return this.geojson;
    }

    @NotNull
    public final ExploreTrackGeojson copy(@Nullable String geojson) {
        return new ExploreTrackGeojson(geojson);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExploreTrackGeojson) && Intrinsics.e(this.geojson, ((ExploreTrackGeojson) other).geojson);
    }

    @Nullable
    public final String getGeojson() {
        return this.geojson;
    }

    public int hashCode() {
        String str = this.geojson;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setGeojson(@Nullable String str) {
        this.geojson = str;
    }

    @NotNull
    public String toString() {
        return "ExploreTrackGeojson(geojson=" + ((Object) this.geojson) + ')';
    }

    public ExploreTrackGeojson(@Nullable String str) {
        this.geojson = str;
    }

    public /* synthetic */ ExploreTrackGeojson(String str, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str);
    }
}
