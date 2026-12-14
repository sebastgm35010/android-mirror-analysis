package com.carbit.map.sdk.entity;

import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.TimeUtils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.library.adapter.base.entity.MultiItemEntity;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.google.gson.annotations.SerializedName;
import com.mapbox.api.tilequery.TilequeryCriteria;
import java.io.Serializable;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bU\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 |2\u00020\u00012\u00020\u0002:\u0001|Bá\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0002\u0010\u001eJ\u000b\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010[\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010\\\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010]\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010=J\u000b\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u000b\u0010d\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010e\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010=J\t\u0010f\u001a\u00020\u001cHÆ\u0003J\t\u0010g\u001a\u00020\u001cHÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010m\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0010\u0010n\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010*J\u0092\u0002\u0010o\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cHÆ\u0001¢\u0006\u0002\u0010pJ\u0013\u0010q\u001a\u00020r2\b\u0010s\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\u0006\u0010t\u001a\u00020\u0012J\u0006\u0010u\u001a\u00020\u0004J\u0006\u0010v\u001a\u00020\u0004J\u0006\u0010w\u001a\u00020\u0004J\u0006\u0010x\u001a\u00020\u0004J\u0006\u0010y\u001a\u00020\u0004J\b\u0010O\u001a\u0004\u0018\u00010\u0004J\t\u0010z\u001a\u00020\u001cHÖ\u0001J\t\u0010{\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R \u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R\"\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u000f\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R \u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00103\"\u0004\b7\u00105R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R\u0014\u0010:\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u00103R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010@\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010 \"\u0004\bB\u0010\"R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bC\u0010*\"\u0004\bD\u0010,R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bE\u0010*\"\u0004\bF\u0010,R\"\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bG\u0010*\"\u0004\bH\u0010,R \u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010 \"\u0004\bJ\u0010\"R\"\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\bK\u0010*\"\u0004\bL\u0010,R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010@\u001a\u0004\bM\u0010=\"\u0004\bN\u0010?R \u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR \u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010 \"\u0004\bT\u0010\"R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010 \"\u0004\bV\u0010\"R \u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010 \"\u0004\bX\u0010\"¨\u0006}"}, d2 = {"Lcom/carbit/map/sdk/entity/ExploreItem;", "Lcom/carbit/library/adapter/base/entity/MultiItemEntity;", "Ljava/io/Serializable;", "id", "", "userId", "userName", "userAvatar", "category", "code", "name", "originLat", "", "originLng", "destLat", "destLng", "trackDistance", "trackDuration", "", "createTime", "thumbPath", "trackGeojson", "", "geojson", "description", "rateNum", "likeNum", "iLike", "", "iRate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;II)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getCode", "setCode", "getCreateTime", "setCreateTime", "getDescription", "setDescription", "getDestLat", "()Ljava/lang/Double;", "setDestLat", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getDestLng", "setDestLng", "getGeojson", "setGeojson", "getILike", "()I", "setILike", "(I)V", "getIRate", "setIRate", "getId", "setId", "itemType", "getItemType", "getLikeNum", "()Ljava/lang/Long;", "setLikeNum", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getName", "setName", "getOriginLat", "setOriginLat", "getOriginLng", "setOriginLng", "getRateNum", "setRateNum", "getThumbPath", "setThumbPath", "getTrackDistance", "setTrackDistance", "getTrackDuration", "setTrackDuration", "getTrackGeojson", "()Ljava/lang/Object;", "setTrackGeojson", "(Ljava/lang/Object;)V", "getUserAvatar", "setUserAvatar", "getUserId", "setUserId", "getUserName", "setUserName", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;II)Lcom/carbit/map/sdk/entity/ExploreItem;", "equals", "", "other", "getCreateTimestamp", "getDistanceStr", "getDurationStr", "getLikeNumStr", "getLocationStr", "getTimeStr", "hashCode", "toString", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExploreItem implements MultiItemEntity, Serializable {
    public static final int TYPE_POINT = 1;
    public static final int TYPE_TRACK = 0;

    @Nullable
    private String category;

    @SerializedName(alternate = {"way_point_code"}, value = "track_code")
    @Nullable
    private String code;

    @SerializedName(alternate = {"point_time"}, value = "track_time")
    @Nullable
    private String createTime;

    @Nullable
    private String description;

    @SerializedName("dest_lat")
    @Nullable
    private Double destLat;

    @SerializedName("dest_lng")
    @Nullable
    private Double destLng;

    @SerializedName("ext_info")
    @Nullable
    private String geojson;

    @SerializedName("i_like")
    private int iLike;

    @SerializedName("i_rate")
    private int iRate;

    @SerializedName(alternate = {"item_id"}, value = "id")
    @Nullable
    private String id;

    @SerializedName("like_num")
    @Nullable
    private Long likeNum;

    @SerializedName(alternate = {"track_name", "way_point_name"}, value = "name")
    @Nullable
    private String name;

    @SerializedName(alternate = {EasyDriveProp.LAT}, value = "origin_lat")
    @Nullable
    private Double originLat;

    @SerializedName(alternate = {EasyDriveProp.LIT}, value = "origin_lng")
    @Nullable
    private Double originLng;

    @SerializedName("rate_num")
    @Nullable
    private Double rateNum;

    @SerializedName("thumb_path")
    @Nullable
    private String thumbPath;

    @SerializedName("track_distance")
    @Nullable
    private Double trackDistance;

    @SerializedName("track_duration")
    @Nullable
    private Long trackDuration;

    @SerializedName("track_points")
    @Nullable
    private Object trackGeojson;

    @SerializedName("user_avatar")
    @Nullable
    private String userAvatar;

    @SerializedName(HttpConstants.USER_ID)
    @Nullable
    private String userId;

    @SerializedName("user_name")
    @Nullable
    private String userName;

    public ExploreItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Double d7, @Nullable Double d8, @Nullable Double d9, @Nullable Double d10, @Nullable Double d11, @Nullable Long l6, @Nullable String str8, @Nullable String str9, @Nullable Object obj, @Nullable String str10, @Nullable String str11, @Nullable Double d12, @Nullable Long l7, int i7, int i8) {
        this.id = str;
        this.userId = str2;
        this.userName = str3;
        this.userAvatar = str4;
        this.category = str5;
        this.code = str6;
        this.name = str7;
        this.originLat = d7;
        this.originLng = d8;
        this.destLat = d9;
        this.destLng = d10;
        this.trackDistance = d11;
        this.trackDuration = l6;
        this.createTime = str8;
        this.thumbPath = str9;
        this.trackGeojson = obj;
        this.geojson = str10;
        this.description = str11;
        this.rateNum = d12;
        this.likeNum = l7;
        this.iLike = i7;
        this.iRate = i8;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getDestLat() {
        return this.destLat;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getDestLng() {
        return this.destLng;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Double getTrackDistance() {
        return this.trackDistance;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Long getTrackDuration() {
        return this.trackDuration;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCreateTime() {
        return this.createTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getThumbPath() {
        return this.thumbPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Object getTrackGeojson() {
        return this.trackGeojson;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getGeojson() {
        return this.geojson;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Double getRateNum() {
        return this.rateNum;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Long getLikeNum() {
        return this.likeNum;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getILike() {
        return this.iLike;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getIRate() {
        return this.iRate;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUserAvatar() {
        return this.userAvatar;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getOriginLat() {
        return this.originLat;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getOriginLng() {
        return this.originLng;
    }

    @NotNull
    public final ExploreItem copy(@Nullable String id, @Nullable String userId, @Nullable String userName, @Nullable String userAvatar, @Nullable String category, @Nullable String code, @Nullable String name, @Nullable Double originLat, @Nullable Double originLng, @Nullable Double destLat, @Nullable Double destLng, @Nullable Double trackDistance, @Nullable Long trackDuration, @Nullable String createTime, @Nullable String thumbPath, @Nullable Object trackGeojson, @Nullable String geojson, @Nullable String description, @Nullable Double rateNum, @Nullable Long likeNum, int iLike, int iRate) {
        return new ExploreItem(id, userId, userName, userAvatar, category, code, name, originLat, originLng, destLat, destLng, trackDistance, trackDuration, createTime, thumbPath, trackGeojson, geojson, description, rateNum, likeNum, iLike, iRate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExploreItem)) {
            return false;
        }
        ExploreItem exploreItem = (ExploreItem) other;
        return Intrinsics.e(this.id, exploreItem.id) && Intrinsics.e(this.userId, exploreItem.userId) && Intrinsics.e(this.userName, exploreItem.userName) && Intrinsics.e(this.userAvatar, exploreItem.userAvatar) && Intrinsics.e(this.category, exploreItem.category) && Intrinsics.e(this.code, exploreItem.code) && Intrinsics.e(this.name, exploreItem.name) && Intrinsics.e(this.originLat, exploreItem.originLat) && Intrinsics.e(this.originLng, exploreItem.originLng) && Intrinsics.e(this.destLat, exploreItem.destLat) && Intrinsics.e(this.destLng, exploreItem.destLng) && Intrinsics.e(this.trackDistance, exploreItem.trackDistance) && Intrinsics.e(this.trackDuration, exploreItem.trackDuration) && Intrinsics.e(this.createTime, exploreItem.createTime) && Intrinsics.e(this.thumbPath, exploreItem.thumbPath) && Intrinsics.e(this.trackGeojson, exploreItem.trackGeojson) && Intrinsics.e(this.geojson, exploreItem.geojson) && Intrinsics.e(this.description, exploreItem.description) && Intrinsics.e(this.rateNum, exploreItem.rateNum) && Intrinsics.e(this.likeNum, exploreItem.likeNum) && this.iLike == exploreItem.iLike && this.iRate == exploreItem.iRate;
    }

    @Nullable
    public final String getCategory() {
        return this.category;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getCreateTime() {
        return this.createTime;
    }

    public final long getCreateTimestamp() {
        long time;
        try {
            String str = this.createTime;
            if (str == null || str.length() == 0) {
                time = new Date().getTime();
            } else {
                String str2 = this.createTime;
                Intrinsics.g(str2);
                time = Long.parseLong(str2) * ((long) 1000);
            }
            return time;
        } catch (Exception unused) {
            return new Date().getTime();
        }
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Double getDestLat() {
        return this.destLat;
    }

    @Nullable
    public final Double getDestLng() {
        return this.destLng;
    }

    @NotNull
    public final String getDistanceStr() {
        if (MapSettingUtil.INSTANCE.isMetricUnits()) {
            Double d7 = this.trackDistance;
            return Intrinsics.s(d7 != null ? NumberUtilsKt.digits$default(d7.doubleValue(), 1, 0, 2, (Object) null) : null, "km");
        }
        Double d8 = this.trackDistance;
        return Intrinsics.s(d8 != null ? NumberUtilsKt.digits$default(DistanceCalculator.INSTANCE.kmToMiles(d8.doubleValue()), 1, 0, 2, (Object) null) : null, "mi");
    }

    @NotNull
    public final String getDurationStr() {
        String durationStr;
        Long l6 = this.trackDuration;
        return (l6 == null || (durationStr = DistanceCalculator.INSTANCE.getDurationStr(l6.longValue())) == null) ? "" : durationStr;
    }

    @Nullable
    public final String getGeojson() {
        return this.geojson;
    }

    public final int getILike() {
        return this.iLike;
    }

    public final int getIRate() {
        return this.iRate;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Override // com.carbit.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return Intrinsics.e(this.category, TilequeryCriteria.TILEQUERY_GEOMETRY_POINT) ? 1 : 0;
    }

    @Nullable
    public final Long getLikeNum() {
        return this.likeNum;
    }

    @NotNull
    public final String getLikeNumStr() {
        String string;
        Long l6 = this.likeNum;
        return (l6 == null || (string = l6.toString()) == null) ? "0" : string;
    }

    @NotNull
    public final String getLocationStr() {
        StringBuilder sb = new StringBuilder();
        Double d7 = this.originLat;
        sb.append((Object) (d7 == null ? null : NumberUtilsKt.digits$default(d7.doubleValue(), 5, 0, 2, (Object) null)));
        sb.append(' ');
        Double d8 = this.originLng;
        sb.append((Object) (d8 != null ? NumberUtilsKt.digits$default(d8.doubleValue(), 5, 0, 2, (Object) null) : null));
        return sb.toString();
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Double getOriginLat() {
        return this.originLat;
    }

    @Nullable
    public final Double getOriginLng() {
        return this.originLng;
    }

    @Nullable
    public final Double getRateNum() {
        return this.rateNum;
    }

    @Nullable
    public final String getThumbPath() {
        return this.thumbPath;
    }

    @NotNull
    public final String getTimeStr() {
        String strMillis2String;
        try {
            String str = this.createTime;
            if (str == null || str.length() == 0) {
                strMillis2String = "";
            } else {
                String str2 = this.createTime;
                Intrinsics.g(str2);
                strMillis2String = TimeUtils.millis2String(Long.parseLong(str2) * ((long) 1000), "yyyy-MM-dd");
            }
            Intrinsics.i(strMillis2String, "{\n            if (create…)\n            }\n        }");
            return strMillis2String;
        } catch (Exception unused) {
            return "";
        }
    }

    @Nullable
    public final Double getTrackDistance() {
        return this.trackDistance;
    }

    @Nullable
    public final Long getTrackDuration() {
        return this.trackDuration;
    }

    @Nullable
    public final Object getTrackGeojson() {
        return this.trackGeojson;
    }

    @Nullable
    public final String getUserAvatar() {
        return this.userAvatar;
    }

    @Nullable
    public final String getUserId() {
        return this.userId;
    }

    @Nullable
    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userAvatar;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.category;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.code;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.name;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d7 = this.originLat;
        int iHashCode8 = (iHashCode7 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.originLng;
        int iHashCode9 = (iHashCode8 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.destLat;
        int iHashCode10 = (iHashCode9 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.destLng;
        int iHashCode11 = (iHashCode10 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.trackDistance;
        int iHashCode12 = (iHashCode11 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Long l6 = this.trackDuration;
        int iHashCode13 = (iHashCode12 + (l6 == null ? 0 : l6.hashCode())) * 31;
        String str8 = this.createTime;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.thumbPath;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Object obj = this.trackGeojson;
        int iHashCode16 = (iHashCode15 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str10 = this.geojson;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.description;
        int iHashCode18 = (iHashCode17 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Double d12 = this.rateNum;
        int iHashCode19 = (iHashCode18 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Long l7 = this.likeNum;
        return ((((iHashCode19 + (l7 != null ? l7.hashCode() : 0)) * 31) + Integer.hashCode(this.iLike)) * 31) + Integer.hashCode(this.iRate);
    }

    public final void setCategory(@Nullable String str) {
        this.category = str;
    }

    public final void setCode(@Nullable String str) {
        this.code = str;
    }

    public final void setCreateTime(@Nullable String str) {
        this.createTime = str;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setDestLat(@Nullable Double d7) {
        this.destLat = d7;
    }

    public final void setDestLng(@Nullable Double d7) {
        this.destLng = d7;
    }

    public final void setGeojson(@Nullable String str) {
        this.geojson = str;
    }

    public final void setILike(int i7) {
        this.iLike = i7;
    }

    public final void setIRate(int i7) {
        this.iRate = i7;
    }

    public final void setId(@Nullable String str) {
        this.id = str;
    }

    public final void setLikeNum(@Nullable Long l6) {
        this.likeNum = l6;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setOriginLat(@Nullable Double d7) {
        this.originLat = d7;
    }

    public final void setOriginLng(@Nullable Double d7) {
        this.originLng = d7;
    }

    public final void setRateNum(@Nullable Double d7) {
        this.rateNum = d7;
    }

    public final void setThumbPath(@Nullable String str) {
        this.thumbPath = str;
    }

    public final void setTrackDistance(@Nullable Double d7) {
        this.trackDistance = d7;
    }

    public final void setTrackDuration(@Nullable Long l6) {
        this.trackDuration = l6;
    }

    public final void setTrackGeojson(@Nullable Object obj) {
        this.trackGeojson = obj;
    }

    public final void setUserAvatar(@Nullable String str) {
        this.userAvatar = str;
    }

    public final void setUserId(@Nullable String str) {
        this.userId = str;
    }

    public final void setUserName(@Nullable String str) {
        this.userName = str;
    }

    @NotNull
    public String toString() {
        return "ExploreItem(id=" + ((Object) this.id) + ", userId=" + ((Object) this.userId) + ", userName=" + ((Object) this.userName) + ", userAvatar=" + ((Object) this.userAvatar) + ", category=" + ((Object) this.category) + ", code=" + ((Object) this.code) + ", name=" + ((Object) this.name) + ", originLat=" + this.originLat + ", originLng=" + this.originLng + ", destLat=" + this.destLat + ", destLng=" + this.destLng + ", trackDistance=" + this.trackDistance + ", trackDuration=" + this.trackDuration + ", createTime=" + ((Object) this.createTime) + ", thumbPath=" + ((Object) this.thumbPath) + ", trackGeojson=" + this.trackGeojson + ", geojson=" + ((Object) this.geojson) + ", description=" + ((Object) this.description) + ", rateNum=" + this.rateNum + ", likeNum=" + this.likeNum + ", iLike=" + this.iLike + ", iRate=" + this.iRate + ')';
    }

    @Nullable
    /* JADX INFO: renamed from: getTrackGeojson, reason: collision with other method in class */
    public final String m1376getTrackGeojson() {
        Object obj = this.trackGeojson;
        if (obj == null || Intrinsics.e(obj, "")) {
            return null;
        }
        return GsonUtils.toJson(this.trackGeojson);
    }

    public /* synthetic */ ExploreItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, Double d7, Double d8, Double d9, Double d10, Double d11, Long l6, String str8, String str9, Object obj, String str10, String str11, Double d12, Long l7, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, d7, d8, d9, d10, d11, l6, str8, str9, obj, str10, str11, d12, l7, (i9 & 1048576) != 0 ? 0 : i7, (i9 & 2097152) != 0 ? 0 : i8);
    }
}
