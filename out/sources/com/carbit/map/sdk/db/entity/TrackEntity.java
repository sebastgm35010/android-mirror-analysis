package com.carbit.map.sdk.db.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.blankj.utilcode.util.TimeUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.entity.LoginUserInfo;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Entity(tableName = "track")
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t¢\u0006\u0002\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\u000fHÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\tHÆ\u0003J\t\u0010>\u001a\u00020\tHÆ\u0003J\t\u0010?\u001a\u00020\fHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\u008f\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\tHÆ\u0001J\u0013\u0010B\u001a\u00020\u000f2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\f\u0010D\u001a\b\u0012\u0004\u0012\u00020F0EJ\u0006\u0010G\u001a\u00020\u0003J\u0006\u0010H\u001a\u00020\u0003J\u0006\u0010I\u001a\u00020JJ\u0006\u0010K\u001a\u00020\u0003J\t\u0010L\u001a\u00020MHÖ\u0001J\u0006\u0010N\u001a\u00020\u000fJ\u000e\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020JJ\t\u0010R\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010$\"\u0004\b'\u0010&R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010$\"\u0004\b3\u0010&¨\u0006S"}, d2 = {"Lcom/carbit/map/sdk/db/entity/TrackEntity;", "", "id", "", "name", "owner", "nickname", HttpConstants.AVATAR, "time", "", "duration", "distance", "", "geojson", "visible", "", "isLog", "isPlan", "updateTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJDLjava/lang/String;ZZZJ)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getDistance", "()D", "setDistance", "(D)V", "getDuration", "()J", "setDuration", "(J)V", "getGeojson", "setGeojson", "getId", "setId", "()Z", "setLog", "(Z)V", "setPlan", "getName", "setName", "getNickname", "setNickname", "getOwner", "setOwner", "getTime", "setTime", "getUpdateTime", "setUpdateTime", "getVisible", "setVisible", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getCoordinates", "", "Lcom/mapbox/geojson/Point;", "getDistanceStr", "getDurationStr", "getFeature", "Lcom/mapbox/geojson/Feature;", "getTimeStr", "hashCode", "", "isMine", "setFeature", "", "feature", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TrackEntity {

    @Nullable
    private String avatar;
    private double distance;
    private long duration;

    @NotNull
    private String geojson;

    @PrimaryKey
    @NotNull
    private String id;
    private boolean isLog;
    private boolean isPlan;

    @NotNull
    private String name;

    @Nullable
    private String nickname;

    @NotNull
    private String owner;
    private long time;
    private long updateTime;
    private boolean visible;

    public TrackEntity() {
        this(null, null, null, null, null, 0L, 0L, 0.0d, null, false, false, false, 0L, 8191, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsLog() {
        return this.isLog;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getIsPlan() {
        return this.isPlan;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getUpdateTime() {
        return this.updateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getGeojson() {
        return this.geojson;
    }

    @NotNull
    public final TrackEntity copy(@NotNull String id, @NotNull String name, @NotNull String owner, @Nullable String nickname, @Nullable String avatar, long time, long duration, double distance, @NotNull String geojson, boolean visible, boolean isLog, boolean isPlan, long updateTime) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(owner, "owner");
        Intrinsics.j(geojson, "geojson");
        return new TrackEntity(id, name, owner, nickname, avatar, time, duration, distance, geojson, visible, isLog, isPlan, updateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackEntity)) {
            return false;
        }
        TrackEntity trackEntity = (TrackEntity) other;
        return Intrinsics.e(this.id, trackEntity.id) && Intrinsics.e(this.name, trackEntity.name) && Intrinsics.e(this.owner, trackEntity.owner) && Intrinsics.e(this.nickname, trackEntity.nickname) && Intrinsics.e(this.avatar, trackEntity.avatar) && this.time == trackEntity.time && this.duration == trackEntity.duration && Intrinsics.e(Double.valueOf(this.distance), Double.valueOf(trackEntity.distance)) && Intrinsics.e(this.geojson, trackEntity.geojson) && this.visible == trackEntity.visible && this.isLog == trackEntity.isLog && this.isPlan == trackEntity.isPlan && this.updateTime == trackEntity.updateTime;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final List<Point> getCoordinates() {
        Geometry geometry = getFeature().geometry();
        if (geometry == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.geojson.LineString");
        }
        List<Point> listCoordinates = ((LineString) geometry).coordinates();
        Intrinsics.i(listCoordinates, "getFeature().geometry() …LineString).coordinates()");
        return listCoordinates;
    }

    public final double getDistance() {
        return this.distance;
    }

    @NotNull
    public final String getDistanceStr() {
        return MapSettingUtil.INSTANCE.isMetricUnits() ? Intrinsics.s(NumberUtilsKt.digits$default(this.distance, 1, 0, 2, (Object) null), "km") : Intrinsics.s(NumberUtilsKt.digits$default(DistanceCalculator.INSTANCE.kmToMiles(this.distance), 1, 0, 2, (Object) null), "mi");
    }

    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getDurationStr() {
        return DistanceCalculator.INSTANCE.getDurationStr(this.duration);
    }

    @NotNull
    public final Feature getFeature() {
        Feature featureFromJson = Feature.fromJson(this.geojson);
        Intrinsics.i(featureFromJson, "fromJson(geojson)");
        return featureFromJson;
    }

    @NotNull
    public final String getGeojson() {
        return this.geojson;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getOwner() {
        return this.owner;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getTimeStr() {
        String strMillis2String = TimeUtils.millis2String(this.time, "yyyy-MM-dd");
        Intrinsics.i(strMillis2String, "millis2String(time, \"yyyy-MM-dd\")");
        return strMillis2String;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.owner.hashCode()) * 31;
        String str = this.nickname;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatar;
        int iHashCode3 = (((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.time)) * 31) + Long.hashCode(this.duration)) * 31) + Double.hashCode(this.distance)) * 31) + this.geojson.hashCode()) * 31;
        boolean z6 = this.visible;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (iHashCode3 + r6) * 31;
        boolean z7 = this.isLog;
        ?? r7 = z7;
        if (z7) {
            r7 = 1;
        }
        int i8 = (i7 + r7) * 31;
        boolean z8 = this.isPlan;
        return ((i8 + (z8 ? 1 : z8)) * 31) + Long.hashCode(this.updateTime);
    }

    public final boolean isLog() {
        return this.isLog;
    }

    public final boolean isMine() {
        StringBuilder sb = new StringBuilder();
        sb.append("owner:");
        sb.append(this.owner);
        sb.append("  id:");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        LoginUserInfo loginUserInfo = carbitMapSDK.getLoginUserInfo();
        sb.append((Object) (loginUserInfo == null ? null : loginUserInfo.getId()));
        L.d("isMine", sb.toString());
        String str = this.owner;
        LoginUserInfo loginUserInfo2 = carbitMapSDK.getLoginUserInfo();
        return Intrinsics.e(str, loginUserInfo2 != null ? loginUserInfo2.getId() : null) || Intrinsics.e(this.owner, "");
    }

    public final boolean isPlan() {
        return this.isPlan;
    }

    public final void setAvatar(@Nullable String str) {
        this.avatar = str;
    }

    public final void setDistance(double d7) {
        this.distance = d7;
    }

    public final void setDuration(long j7) {
        this.duration = j7;
    }

    public final void setFeature(@NotNull Feature feature) {
        Intrinsics.j(feature, "feature");
        String json = feature.toJson();
        Intrinsics.i(json, "feature.toJson()");
        this.geojson = json;
    }

    public final void setGeojson(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.geojson = str;
    }

    public final void setId(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.id = str;
    }

    public final void setLog(boolean z6) {
        this.isLog = z6;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.name = str;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setOwner(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.owner = str;
    }

    public final void setPlan(boolean z6) {
        this.isPlan = z6;
    }

    public final void setTime(long j7) {
        this.time = j7;
    }

    public final void setUpdateTime(long j7) {
        this.updateTime = j7;
    }

    public final void setVisible(boolean z6) {
        this.visible = z6;
    }

    @NotNull
    public String toString() {
        return "TrackEntity(id=" + this.id + ", name=" + this.name + ", owner=" + this.owner + ", nickname=" + ((Object) this.nickname) + ", avatar=" + ((Object) this.avatar) + ", time=" + this.time + ", duration=" + this.duration + ", distance=" + this.distance + ", geojson=" + this.geojson + ", visible=" + this.visible + ", isLog=" + this.isLog + ", isPlan=" + this.isPlan + ", updateTime=" + this.updateTime + ')';
    }

    public TrackEntity(@NotNull String id, @NotNull String name, @NotNull String owner, @Nullable String str, @Nullable String str2, long j7, long j8, double d7, @NotNull String geojson, boolean z6, boolean z7, boolean z8, long j9) {
        Intrinsics.j(id, "id");
        Intrinsics.j(name, "name");
        Intrinsics.j(owner, "owner");
        Intrinsics.j(geojson, "geojson");
        this.id = id;
        this.name = name;
        this.owner = owner;
        this.nickname = str;
        this.avatar = str2;
        this.time = j7;
        this.duration = j8;
        this.distance = d7;
        this.geojson = geojson;
        this.visible = z6;
        this.isLog = z7;
        this.isPlan = z8;
        this.updateTime = j9;
    }

    public /* synthetic */ TrackEntity(String str, String str2, String str3, String str4, String str5, long j7, long j8, double d7, String str6, boolean z6, boolean z7, boolean z8, long j9, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? "" : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) == 0 ? str5 : null, (i7 & 32) != 0 ? 0L : j7, (i7 & 64) != 0 ? 0L : j8, (i7 & 128) != 0 ? 0.0d : d7, (i7 & 256) == 0 ? str6 : "", (i7 & 512) != 0 ? true : z6, (i7 & 1024) != 0 ? false : z7, (i7 & 2048) != 0 ? false : z8, (i7 & 4096) != 0 ? 0L : j9);
    }
}
