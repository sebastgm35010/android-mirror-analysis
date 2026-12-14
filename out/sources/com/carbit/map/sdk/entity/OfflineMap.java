package com.carbit.map.sdk.entity;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/carbit/map/sdk/entity/OfflineMap;", "", WiseOpenHianalyticsData.UNION_VERSION, "", "url", "", "size", "", EasyDriveProp.LOC, "(ILjava/lang/String;JLjava/lang/String;)V", "getLocation", "()Ljava/lang/String;", "setLocation", "(Ljava/lang/String;)V", "getSize", "()J", "setSize", "(J)V", "getUrl", "setUrl", "getVersion", "()I", "setVersion", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class OfflineMap {

    @SerializedName(EasyDriveProp.LOC)
    @Nullable
    private String location;

    @SerializedName("size")
    private long size;

    @SerializedName("package_url")
    @NotNull
    private String url;

    @SerializedName("version_code")
    private int version;

    public OfflineMap(int i7, @NotNull String url, long j7, @Nullable String str) {
        Intrinsics.j(url, "url");
        this.version = i7;
        this.url = url;
        this.size = j7;
        this.location = str;
    }

    public static /* synthetic */ OfflineMap copy$default(OfflineMap offlineMap, int i7, String str, long j7, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = offlineMap.version;
        }
        if ((i8 & 2) != 0) {
            str = offlineMap.url;
        }
        String str3 = str;
        if ((i8 & 4) != 0) {
            j7 = offlineMap.size;
        }
        long j8 = j7;
        if ((i8 & 8) != 0) {
            str2 = offlineMap.location;
        }
        return offlineMap.copy(i7, str3, j8, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final OfflineMap copy(int version, @NotNull String url, long size, @Nullable String location) {
        Intrinsics.j(url, "url");
        return new OfflineMap(version, url, size, location);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfflineMap)) {
            return false;
        }
        OfflineMap offlineMap = (OfflineMap) other;
        return this.version == offlineMap.version && Intrinsics.e(this.url, offlineMap.url) && this.size == offlineMap.size && Intrinsics.e(this.location, offlineMap.location);
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    public final long getSize() {
        return this.size;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.version) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.size)) * 31;
        String str = this.location;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setLocation(@Nullable String str) {
        this.location = str;
    }

    public final void setSize(long j7) {
        this.size = j7;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.url = str;
    }

    public final void setVersion(int i7) {
        this.version = i7;
    }

    @NotNull
    public String toString() {
        return "OfflineMap(version=" + this.version + ", url=" + this.url + ", size=" + this.size + ", location=" + ((Object) this.location) + ')';
    }
}
