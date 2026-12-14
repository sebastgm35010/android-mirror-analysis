package com.carbit.map.sdk.entity;

import android.graphics.Bitmap;
import com.carbit.map.sdk.db.entity.WayPointEntity;
import com.carbit.map.sdk.utils.ImageUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0089\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0013J\u000b\u00102\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00108\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010:\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010&J\u000b\u0010;\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0092\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017¨\u0006E"}, d2 = {"Lcom/carbit/map/sdk/entity/WayPointRequest;", "", "entity", "Lcom/carbit/map/sdk/db/entity/WayPointEntity;", "(Lcom/carbit/map/sdk/db/entity/WayPointEntity;)V", HttpConstants.USER_ID, "", "user_name", "way_point_code", "name", EasyDriveProp.LIT, "", EasyDriveProp.LAT, "point_time", "", "ext_info", "thumb", "item_id", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getExt_info", "setExt_info", "getItem_id", "setItem_id", "getLatitude", "()Ljava/lang/Double;", "setLatitude", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getLongitude", "setLongitude", "getName", "setName", "getPoint_time", "()Ljava/lang/Long;", "setPoint_time", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getThumb", "setThumb", "getUser_id", "setUser_id", "getUser_name", "setUser_name", "getWay_point_code", "setWay_point_code", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/carbit/map/sdk/entity/WayPointRequest;", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class WayPointRequest {

    @Nullable
    private String description;

    @Nullable
    private String ext_info;

    @Nullable
    private String item_id;

    @Nullable
    private Double latitude;

    @Nullable
    private Double longitude;

    @Nullable
    private String name;

    @Nullable
    private Long point_time;

    @Nullable
    private String thumb;

    @Nullable
    private String user_id;

    @Nullable
    private String user_name;

    @Nullable
    private String way_point_code;

    public WayPointRequest() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUser_id() {
        return this.user_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getItem_id() {
        return this.item_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUser_name() {
        return this.user_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWay_point_code() {
        return this.way_point_code;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getPoint_time() {
        return this.point_time;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getExt_info() {
        return this.ext_info;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getThumb() {
        return this.thumb;
    }

    @NotNull
    public final WayPointRequest copy(@Nullable String user_id, @Nullable String user_name, @Nullable String way_point_code, @Nullable String name, @Nullable Double longitude, @Nullable Double latitude, @Nullable Long point_time, @Nullable String ext_info, @Nullable String thumb, @Nullable String item_id, @Nullable String description) {
        return new WayPointRequest(user_id, user_name, way_point_code, name, longitude, latitude, point_time, ext_info, thumb, item_id, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WayPointRequest)) {
            return false;
        }
        WayPointRequest wayPointRequest = (WayPointRequest) other;
        return Intrinsics.e(this.user_id, wayPointRequest.user_id) && Intrinsics.e(this.user_name, wayPointRequest.user_name) && Intrinsics.e(this.way_point_code, wayPointRequest.way_point_code) && Intrinsics.e(this.name, wayPointRequest.name) && Intrinsics.e(this.longitude, wayPointRequest.longitude) && Intrinsics.e(this.latitude, wayPointRequest.latitude) && Intrinsics.e(this.point_time, wayPointRequest.point_time) && Intrinsics.e(this.ext_info, wayPointRequest.ext_info) && Intrinsics.e(this.thumb, wayPointRequest.thumb) && Intrinsics.e(this.item_id, wayPointRequest.item_id) && Intrinsics.e(this.description, wayPointRequest.description);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getExt_info() {
        return this.ext_info;
    }

    @Nullable
    public final String getItem_id() {
        return this.item_id;
    }

    @Nullable
    public final Double getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Long getPoint_time() {
        return this.point_time;
    }

    @Nullable
    public final String getThumb() {
        return this.thumb;
    }

    @Nullable
    public final String getUser_id() {
        return this.user_id;
    }

    @Nullable
    public final String getUser_name() {
        return this.user_name;
    }

    @Nullable
    public final String getWay_point_code() {
        return this.way_point_code;
    }

    public int hashCode() {
        String str = this.user_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.user_name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.way_point_code;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d7 = this.longitude;
        int iHashCode5 = (iHashCode4 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.latitude;
        int iHashCode6 = (iHashCode5 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Long l6 = this.point_time;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str5 = this.ext_info;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.thumb;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.item_id;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.description;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setExt_info(@Nullable String str) {
        this.ext_info = str;
    }

    public final void setItem_id(@Nullable String str) {
        this.item_id = str;
    }

    public final void setLatitude(@Nullable Double d7) {
        this.latitude = d7;
    }

    public final void setLongitude(@Nullable Double d7) {
        this.longitude = d7;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setPoint_time(@Nullable Long l6) {
        this.point_time = l6;
    }

    public final void setThumb(@Nullable String str) {
        this.thumb = str;
    }

    public final void setUser_id(@Nullable String str) {
        this.user_id = str;
    }

    public final void setUser_name(@Nullable String str) {
        this.user_name = str;
    }

    public final void setWay_point_code(@Nullable String str) {
        this.way_point_code = str;
    }

    @NotNull
    public String toString() {
        return "WayPointRequest(user_id=" + ((Object) this.user_id) + ", user_name=" + ((Object) this.user_name) + ", way_point_code=" + ((Object) this.way_point_code) + ", name=" + ((Object) this.name) + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", point_time=" + this.point_time + ", ext_info=" + ((Object) this.ext_info) + ", thumb=" + ((Object) this.thumb) + ", item_id=" + ((Object) this.item_id) + ", description=" + ((Object) this.description) + ')';
    }

    public WayPointRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Double d7, @Nullable Double d8, @Nullable Long l6, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.user_id = str;
        this.user_name = str2;
        this.way_point_code = str3;
        this.name = str4;
        this.longitude = d7;
        this.latitude = d8;
        this.point_time = l6;
        this.ext_info = str5;
        this.thumb = str6;
        this.item_id = str7;
        this.description = str8;
    }

    public /* synthetic */ WayPointRequest(String str, String str2, String str3, String str4, Double d7, Double d8, Long l6, String str5, String str6, String str7, String str8, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? null : str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? null : d7, (i7 & 32) != 0 ? null : d8, (i7 & 64) != 0 ? null : l6, (i7 & 128) != 0 ? null : str5, (i7 & 256) != 0 ? null : str6, (i7 & 512) != 0 ? null : str7, (i7 & 1024) == 0 ? str8 : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WayPointRequest(@NotNull WayPointEntity entity) {
        Intrinsics.j(entity, "entity");
        String id = entity.getId();
        String name = entity.getName();
        Double dValueOf = Double.valueOf(entity.getPoint().longitude());
        Double dValueOf2 = Double.valueOf(entity.getPoint().latitude());
        Long lValueOf = Long.valueOf(entity.getTime() / ((long) 1000));
        String geojson = entity.getGeojson();
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Bitmap bitmapBitmap$default = ImageUtil.bitmap$default(imageUtil, entity.getId(), null, 1, null);
        this(null, null, id, name, dValueOf, dValueOf2, lValueOf, geojson, bitmapBitmap$default == null ? null : imageUtil.toBase64(bitmapBitmap$default), null, null, 1536, null);
    }
}
