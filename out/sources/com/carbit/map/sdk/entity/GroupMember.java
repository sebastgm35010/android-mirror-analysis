package com.carbit.map.sdk.entity;

import android.location.Location;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.group.bean.GroupUser;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.google.gson.JsonObject;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B;\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u000fHÆ\u0003JI\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010.\u001a\u00020\u000f2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u00100\u001a\u0004\u0018\u000101J\t\u00102\u001a\u000203HÖ\u0001J\u000e\u00104\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u00106\u001a\u0002052\u0006\u00107\u001a\u000208J\t\u00109\u001a\u00020\bHÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006:"}, d2 = {"Lcom/carbit/map/sdk/entity/GroupMember;", "", "groupUser", "Lcom/carbit/group/bean/GroupUser;", "(Lcom/carbit/group/bean/GroupUser;)V", "userId", "", "nickName", "", HttpConstants.AVATAR, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/geojson/Point;", "bearing", "", "select", "", "(JLjava/lang/String;Ljava/lang/String;Lcom/mapbox/geojson/Point;FZ)V", "getAvatar", "()Ljava/lang/String;", "setAvatar", "(Ljava/lang/String;)V", "getBearing", "()F", "setBearing", "(F)V", "getNickName", "setNickName", "getPoint", "()Lcom/mapbox/geojson/Point;", "setPoint", "(Lcom/mapbox/geojson/Point;)V", "getSelect", "()Z", "setSelect", "(Z)V", "getUserId", "()J", "setUserId", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "getFeature", "Lcom/mapbox/geojson/Feature;", "hashCode", "", "setGroupUser", "", "setLocation", EasyDriveProp.LOC, "Landroid/location/Location;", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class GroupMember {

    @Nullable
    private String avatar;
    private float bearing;

    @NotNull
    private String nickName;

    @Nullable
    private Point point;
    private boolean select;
    private long userId;

    public GroupMember(long j7, @NotNull String nickName, @Nullable String str, @Nullable Point point, float f7, boolean z6) {
        Intrinsics.j(nickName, "nickName");
        this.userId = j7;
        this.nickName = nickName;
        this.avatar = str;
        this.point = point;
        this.bearing = f7;
        this.select = z6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAvatar() {
        return this.avatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final GroupMember copy(long userId, @NotNull String nickName, @Nullable String avatar, @Nullable Point point, float bearing, boolean select) {
        Intrinsics.j(nickName, "nickName");
        return new GroupMember(userId, nickName, avatar, point, bearing, select);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupMember)) {
            return false;
        }
        GroupMember groupMember = (GroupMember) other;
        return this.userId == groupMember.userId && Intrinsics.e(this.nickName, groupMember.nickName) && Intrinsics.e(this.avatar, groupMember.avatar) && Intrinsics.e(this.point, groupMember.point) && Intrinsics.e(Float.valueOf(this.bearing), Float.valueOf(groupMember.bearing)) && this.select == groupMember.select;
    }

    @Nullable
    public final String getAvatar() {
        return this.avatar;
    }

    public final float getBearing() {
        return this.bearing;
    }

    @Nullable
    public final com.mapbox.geojson.Feature getFeature() {
        String strS;
        String strDigits$default;
        String str;
        Point point = this.point;
        if (point == null) {
            return null;
        }
        com.mapbox.geojson.Feature featureFromGeometry = com.mapbox.geojson.Feature.fromGeometry(point, new JsonObject(), String.valueOf(getUserId()));
        featureFromGeometry.addStringProperty("id", String.valueOf(getUserId()));
        featureFromGeometry.addStringProperty("nickName", getNickName());
        featureFromGeometry.addNumberProperty("bearing", Float.valueOf(getBearing()));
        String avatar = getAvatar();
        featureFromGeometry.addStringProperty(HttpConstants.AVATAR, (avatar == null || avatar.length() == 0) ? "member_avatar_default" : getAvatar());
        if (getPoint() != null) {
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            if (carbitMapSDK.getLocationPoint() != null) {
                DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
                Point point2 = getPoint();
                Intrinsics.g(point2);
                Point locationPoint = carbitMapSDK.getLocationPoint();
                Intrinsics.g(locationPoint);
                double dDistanceFrom = distanceCalculator.distanceFrom(point2, locationPoint);
                if (MapSettingUtil.INSTANCE.isMetricUnits()) {
                    if (dDistanceFrom > 1.0d) {
                        strDigits$default = NumberUtilsKt.digits$default(dDistanceFrom, 1, 0, 2, (Object) null);
                        str = "km";
                    } else {
                        strDigits$default = NumberUtilsKt.digits$default(dDistanceFrom * ((double) 1000), 0, 0, 2, (Object) null);
                        str = "m";
                    }
                    strS = Intrinsics.s(strDigits$default, str);
                } else {
                    strS = distanceCalculator.kmToMiles(dDistanceFrom) > 1.0d ? Intrinsics.s(NumberUtilsKt.digits$default(distanceCalculator.kmToMiles(dDistanceFrom), 1, 0, 2, (Object) null), "mi") : Intrinsics.s(NumberUtilsKt.digits$default(distanceCalculator.kmToFt(dDistanceFrom), 0, 0, 2, (Object) null), "ft");
                }
                featureFromGeometry.addStringProperty("distance", strS);
            }
        }
        featureFromGeometry.addNumberProperty("size", Double.valueOf(getSelect() ? 1.5d : 1.0d));
        return featureFromGeometry;
    }

    @NotNull
    public final String getNickName() {
        return this.nickName;
    }

    @Nullable
    public final Point getPoint() {
        return this.point;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final long getUserId() {
        return this.userId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.userId) * 31) + this.nickName.hashCode()) * 31;
        String str = this.avatar;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Point point = this.point;
        int iHashCode3 = (((iHashCode2 + (point != null ? point.hashCode() : 0)) * 31) + Float.hashCode(this.bearing)) * 31;
        boolean z6 = this.select;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode3 + r6;
    }

    public final void setAvatar(@Nullable String str) {
        this.avatar = str;
    }

    public final void setBearing(float f7) {
        this.bearing = f7;
    }

    public final void setGroupUser(@NotNull GroupUser groupUser) {
        Intrinsics.j(groupUser, "groupUser");
        this.nickName = groupUser.getNickName();
        this.avatar = groupUser.getAvatar();
        Location location = groupUser.getLocation();
        if (location == null) {
            return;
        }
        setPoint(Point.fromLngLat(location.getLongitude(), location.getLatitude()));
        setBearing(location.getBearing());
    }

    public final void setLocation(@NotNull Location location) {
        Intrinsics.j(location, "location");
        this.point = Point.fromLngLat(location.getLongitude(), location.getLatitude());
        this.bearing = location.getBearing();
    }

    public final void setNickName(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.nickName = str;
    }

    public final void setPoint(@Nullable Point point) {
        this.point = point;
    }

    public final void setSelect(boolean z6) {
        this.select = z6;
    }

    public final void setUserId(long j7) {
        this.userId = j7;
    }

    @NotNull
    public String toString() {
        return "GroupMember(userId=" + this.userId + ", nickName=" + this.nickName + ", avatar=" + ((Object) this.avatar) + ", point=" + this.point + ", bearing=" + this.bearing + ", select=" + this.select + ')';
    }

    public /* synthetic */ GroupMember(long j7, String str, String str2, Point point, float f7, boolean z6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j7, str, str2, point, f7, (i7 & 32) != 0 ? false : z6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GroupMember(@NotNull GroupUser groupUser) {
        Point pointFromLngLat;
        float bearing;
        Intrinsics.j(groupUser, "groupUser");
        long userId = groupUser.getUserId();
        String nickName = groupUser.getNickName();
        String avatar = groupUser.getAvatar();
        if (groupUser.getLocation() != null) {
            Location location = groupUser.getLocation();
            Intrinsics.g(location);
            double longitude = location.getLongitude();
            Location location2 = groupUser.getLocation();
            Intrinsics.g(location2);
            pointFromLngLat = Point.fromLngLat(longitude, location2.getLatitude());
        } else {
            pointFromLngLat = null;
        }
        Point point = pointFromLngLat;
        if (groupUser.getLocation() != null) {
            Location location3 = groupUser.getLocation();
            Intrinsics.g(location3);
            bearing = location3.getBearing();
        } else {
            bearing = 0.0f;
        }
        this(userId, nickName, avatar, point, bearing, false);
    }
}
