package com.carbit.map.server;

import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\b\u0010\u001d\u001a\u00020\u0003H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/carbit/map/server/MbtilesInfo;", "", "name", "", WiseOpenHianalyticsData.UNION_VERSION, "area", "format", "mapType", "copyright", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getArea", "()Ljava/lang/String;", "getCopyright", "getFormat", "getMapType", "getName", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_data_server_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MbtilesInfo {

    @Nullable
    private final String area;

    @Nullable
    private final String copyright;

    @NotNull
    private final String format;

    @Nullable
    private final String mapType;

    @Nullable
    private final String name;

    @NotNull
    private final String version;

    public MbtilesInfo(@Nullable String str, @NotNull String version, @Nullable String str2, @NotNull String format, @Nullable String str3, @Nullable String str4) {
        Intrinsics.j(version, "version");
        Intrinsics.j(format, "format");
        this.name = str;
        this.version = version;
        this.area = str2;
        this.format = format;
        this.mapType = str3;
        this.copyright = str4;
    }

    public static /* synthetic */ MbtilesInfo copy$default(MbtilesInfo mbtilesInfo, String str, String str2, String str3, String str4, String str5, String str6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = mbtilesInfo.name;
        }
        if ((i7 & 2) != 0) {
            str2 = mbtilesInfo.version;
        }
        String str7 = str2;
        if ((i7 & 4) != 0) {
            str3 = mbtilesInfo.area;
        }
        String str8 = str3;
        if ((i7 & 8) != 0) {
            str4 = mbtilesInfo.format;
        }
        String str9 = str4;
        if ((i7 & 16) != 0) {
            str5 = mbtilesInfo.mapType;
        }
        String str10 = str5;
        if ((i7 & 32) != 0) {
            str6 = mbtilesInfo.copyright;
        }
        return mbtilesInfo.copy(str, str7, str8, str9, str10, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArea() {
        return this.area;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMapType() {
        return this.mapType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCopyright() {
        return this.copyright;
    }

    @NotNull
    public final MbtilesInfo copy(@Nullable String name, @NotNull String version, @Nullable String area, @NotNull String format, @Nullable String mapType, @Nullable String copyright) {
        Intrinsics.j(version, "version");
        Intrinsics.j(format, "format");
        return new MbtilesInfo(name, version, area, format, mapType, copyright);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MbtilesInfo)) {
            return false;
        }
        MbtilesInfo mbtilesInfo = (MbtilesInfo) other;
        return Intrinsics.e(this.name, mbtilesInfo.name) && Intrinsics.e(this.version, mbtilesInfo.version) && Intrinsics.e(this.area, mbtilesInfo.area) && Intrinsics.e(this.format, mbtilesInfo.format) && Intrinsics.e(this.mapType, mbtilesInfo.mapType) && Intrinsics.e(this.copyright, mbtilesInfo.copyright);
    }

    @Nullable
    public final String getArea() {
        return this.area;
    }

    @Nullable
    public final String getCopyright() {
        return this.copyright;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    @Nullable
    public final String getMapType() {
        return this.mapType;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.version.hashCode()) * 31;
        String str2 = this.area;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.format.hashCode()) * 31;
        String str3 = this.mapType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.copyright;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "name: " + ((Object) this.name) + ", version: " + this.version + ", area: " + ((Object) this.area) + ", format: " + this.format + ", mapType: " + ((Object) this.mapType) + ", copyright: " + ((Object) this.copyright);
    }
}
