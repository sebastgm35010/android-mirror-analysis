package com.carbit.map.sdk.entity;

import android.graphics.Bitmap;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.map.sdk.db.entity.TrackEntity;
import com.carbit.map.sdk.utils.ImageUtil;
import com.mapbox.geojson.Point;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b>\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B·\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0018J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00103J\u0010\u0010C\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010L\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010M\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010N\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010O\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u00103JÂ\u0001\u0010P\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0014HÖ\u0001J\t\u0010V\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\u0013\u0010$\"\u0004\b%\u0010&R\u001e\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010\u001cR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001a\"\u0004\b/\u0010\u001cR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001cR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001a\"\u0004\b:\u0010\u001cR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u0010\n\u0002\u00106\u001a\u0004\b;\u00103\"\u0004\b<\u00105R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u001a\"\u0004\b>\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010\u001c¨\u0006W"}, d2 = {"Lcom/carbit/map/sdk/entity/TrackRequest;", "", "entity", "Lcom/carbit/map/sdk/db/entity/TrackEntity;", "(Lcom/carbit/map/sdk/db/entity/TrackEntity;)V", "track_code", "", HttpConstants.USER_ID, "user_name", "track_name", "origin_lng", "", "origin_lat", "dest_lng", "dest_lat", "track_time", "", "track_duration", "track_distance", "is_completed", "", "thumb", "track_points", "description", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getDest_lat", "()Ljava/lang/Double;", "setDest_lat", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getDest_lng", "setDest_lng", "()Ljava/lang/Integer;", "set_completed", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOrigin_lat", "setOrigin_lat", "getOrigin_lng", "setOrigin_lng", "getThumb", "setThumb", "getTrack_code", "setTrack_code", "getTrack_distance", "setTrack_distance", "getTrack_duration", "()Ljava/lang/Long;", "setTrack_duration", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTrack_name", "setTrack_name", "getTrack_points", "setTrack_points", "getTrack_time", "setTrack_time", "getUser_id", "setUser_id", "getUser_name", "setUser_name", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/carbit/map/sdk/entity/TrackRequest;", "equals", "", "other", "hashCode", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TrackRequest {

    @Nullable
    private String description;

    @Nullable
    private Double dest_lat;

    @Nullable
    private Double dest_lng;

    @Nullable
    private Integer is_completed;

    @Nullable
    private Double origin_lat;

    @Nullable
    private Double origin_lng;

    @Nullable
    private String thumb;

    @Nullable
    private String track_code;

    @Nullable
    private Double track_distance;

    @Nullable
    private Long track_duration;

    @Nullable
    private String track_name;

    @Nullable
    private String track_points;

    @Nullable
    private Long track_time;

    @Nullable
    private String user_id;

    @Nullable
    private String user_name;

    public TrackRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Double d7, @Nullable Double d8, @Nullable Double d9, @Nullable Double d10, @Nullable Long l6, @Nullable Long l7, @Nullable Double d11, @Nullable Integer num, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.track_code = str;
        this.user_id = str2;
        this.user_name = str3;
        this.track_name = str4;
        this.origin_lng = d7;
        this.origin_lat = d8;
        this.dest_lng = d9;
        this.dest_lat = d10;
        this.track_time = l6;
        this.track_duration = l7;
        this.track_distance = d11;
        this.is_completed = num;
        this.thumb = str5;
        this.track_points = str6;
        this.description = str7;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrack_code() {
        return this.track_code;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getTrack_duration() {
        return this.track_duration;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Double getTrack_distance() {
        return this.track_distance;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getIs_completed() {
        return this.is_completed;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getThumb() {
        return this.thumb;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTrack_points() {
        return this.track_points;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUser_id() {
        return this.user_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUser_name() {
        return this.user_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrack_name() {
        return this.track_name;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getOrigin_lng() {
        return this.origin_lng;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getOrigin_lat() {
        return this.origin_lat;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getDest_lng() {
        return this.dest_lng;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getDest_lat() {
        return this.dest_lat;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getTrack_time() {
        return this.track_time;
    }

    @NotNull
    public final TrackRequest copy(@Nullable String track_code, @Nullable String user_id, @Nullable String user_name, @Nullable String track_name, @Nullable Double origin_lng, @Nullable Double origin_lat, @Nullable Double dest_lng, @Nullable Double dest_lat, @Nullable Long track_time, @Nullable Long track_duration, @Nullable Double track_distance, @Nullable Integer is_completed, @Nullable String thumb, @Nullable String track_points, @Nullable String description) {
        return new TrackRequest(track_code, user_id, user_name, track_name, origin_lng, origin_lat, dest_lng, dest_lat, track_time, track_duration, track_distance, is_completed, thumb, track_points, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackRequest)) {
            return false;
        }
        TrackRequest trackRequest = (TrackRequest) other;
        return Intrinsics.e(this.track_code, trackRequest.track_code) && Intrinsics.e(this.user_id, trackRequest.user_id) && Intrinsics.e(this.user_name, trackRequest.user_name) && Intrinsics.e(this.track_name, trackRequest.track_name) && Intrinsics.e(this.origin_lng, trackRequest.origin_lng) && Intrinsics.e(this.origin_lat, trackRequest.origin_lat) && Intrinsics.e(this.dest_lng, trackRequest.dest_lng) && Intrinsics.e(this.dest_lat, trackRequest.dest_lat) && Intrinsics.e(this.track_time, trackRequest.track_time) && Intrinsics.e(this.track_duration, trackRequest.track_duration) && Intrinsics.e(this.track_distance, trackRequest.track_distance) && Intrinsics.e(this.is_completed, trackRequest.is_completed) && Intrinsics.e(this.thumb, trackRequest.thumb) && Intrinsics.e(this.track_points, trackRequest.track_points) && Intrinsics.e(this.description, trackRequest.description);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Double getDest_lat() {
        return this.dest_lat;
    }

    @Nullable
    public final Double getDest_lng() {
        return this.dest_lng;
    }

    @Nullable
    public final Double getOrigin_lat() {
        return this.origin_lat;
    }

    @Nullable
    public final Double getOrigin_lng() {
        return this.origin_lng;
    }

    @Nullable
    public final String getThumb() {
        return this.thumb;
    }

    @Nullable
    public final String getTrack_code() {
        return this.track_code;
    }

    @Nullable
    public final Double getTrack_distance() {
        return this.track_distance;
    }

    @Nullable
    public final Long getTrack_duration() {
        return this.track_duration;
    }

    @Nullable
    public final String getTrack_name() {
        return this.track_name;
    }

    @Nullable
    public final String getTrack_points() {
        return this.track_points;
    }

    @Nullable
    public final Long getTrack_time() {
        return this.track_time;
    }

    @Nullable
    public final String getUser_id() {
        return this.user_id;
    }

    @Nullable
    public final String getUser_name() {
        return this.user_name;
    }

    public int hashCode() {
        String str = this.track_code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.user_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.user_name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.track_name;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Double d7 = this.origin_lng;
        int iHashCode5 = (iHashCode4 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.origin_lat;
        int iHashCode6 = (iHashCode5 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.dest_lng;
        int iHashCode7 = (iHashCode6 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.dest_lat;
        int iHashCode8 = (iHashCode7 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l6 = this.track_time;
        int iHashCode9 = (iHashCode8 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.track_duration;
        int iHashCode10 = (iHashCode9 + (l7 == null ? 0 : l7.hashCode())) * 31;
        Double d11 = this.track_distance;
        int iHashCode11 = (iHashCode10 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.is_completed;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.thumb;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.track_points;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.description;
        return iHashCode14 + (str7 != null ? str7.hashCode() : 0);
    }

    @Nullable
    public final Integer is_completed() {
        return this.is_completed;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setDest_lat(@Nullable Double d7) {
        this.dest_lat = d7;
    }

    public final void setDest_lng(@Nullable Double d7) {
        this.dest_lng = d7;
    }

    public final void setOrigin_lat(@Nullable Double d7) {
        this.origin_lat = d7;
    }

    public final void setOrigin_lng(@Nullable Double d7) {
        this.origin_lng = d7;
    }

    public final void setThumb(@Nullable String str) {
        this.thumb = str;
    }

    public final void setTrack_code(@Nullable String str) {
        this.track_code = str;
    }

    public final void setTrack_distance(@Nullable Double d7) {
        this.track_distance = d7;
    }

    public final void setTrack_duration(@Nullable Long l6) {
        this.track_duration = l6;
    }

    public final void setTrack_name(@Nullable String str) {
        this.track_name = str;
    }

    public final void setTrack_points(@Nullable String str) {
        this.track_points = str;
    }

    public final void setTrack_time(@Nullable Long l6) {
        this.track_time = l6;
    }

    public final void setUser_id(@Nullable String str) {
        this.user_id = str;
    }

    public final void setUser_name(@Nullable String str) {
        this.user_name = str;
    }

    public final void set_completed(@Nullable Integer num) {
        this.is_completed = num;
    }

    @NotNull
    public String toString() {
        return "TrackRequest(track_code=" + ((Object) this.track_code) + ", user_id=" + ((Object) this.user_id) + ", user_name=" + ((Object) this.user_name) + ", track_name=" + ((Object) this.track_name) + ", origin_lng=" + this.origin_lng + ", origin_lat=" + this.origin_lat + ", dest_lng=" + this.dest_lng + ", dest_lat=" + this.dest_lat + ", track_time=" + this.track_time + ", track_duration=" + this.track_duration + ", track_distance=" + this.track_distance + ", is_completed=" + this.is_completed + ", thumb=" + ((Object) this.thumb) + ", track_points=" + ((Object) this.track_points) + ", description=" + ((Object) this.description) + ')';
    }

    public /* synthetic */ TrackRequest(String str, String str2, String str3, String str4, Double d7, Double d8, Double d9, Double d10, Long l6, Long l7, Double d11, Integer num, String str5, String str6, String str7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? null : str2, (i7 & 4) != 0 ? null : str3, (i7 & 8) != 0 ? null : str4, (i7 & 16) != 0 ? null : d7, (i7 & 32) != 0 ? null : d8, (i7 & 64) != 0 ? null : d9, (i7 & 128) != 0 ? null : d10, (i7 & 256) != 0 ? null : l6, (i7 & 512) != 0 ? null : l7, (i7 & 1024) != 0 ? null : d11, (i7 & 2048) != 0 ? null : num, (i7 & 4096) != 0 ? null : str5, (i7 & 8192) != 0 ? null : str6, (i7 & 16384) == 0 ? str7 : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TrackRequest(@NotNull TrackEntity entity) {
        Intrinsics.j(entity, "entity");
        String id = entity.getId();
        String name = entity.getName();
        Double dValueOf = Double.valueOf(((Point) CollectionsKt___CollectionsKt.g0(entity.getCoordinates())).longitude());
        Double dValueOf2 = Double.valueOf(((Point) CollectionsKt___CollectionsKt.g0(entity.getCoordinates())).latitude());
        Double dValueOf3 = Double.valueOf(((Point) CollectionsKt___CollectionsKt.r0(entity.getCoordinates())).longitude());
        Double dValueOf4 = Double.valueOf(((Point) CollectionsKt___CollectionsKt.r0(entity.getCoordinates())).latitude());
        Long lValueOf = Long.valueOf(entity.getTime() / ((long) 1000));
        Long lValueOf2 = Long.valueOf(entity.getDuration());
        Double dValueOf5 = Double.valueOf(Double.parseDouble(NumberUtilsKt.digits$default(entity.getDistance(), 2, 0, 2, (Object) null)));
        int i7 = 1;
        ImageUtil imageUtil = ImageUtil.INSTANCE;
        Bitmap bitmapBitmap$default = ImageUtil.bitmap$default(imageUtil, entity.getId(), null, 1, null);
        this(id, null, null, name, dValueOf, dValueOf2, dValueOf3, dValueOf4, lValueOf, lValueOf2, dValueOf5, i7, bitmapBitmap$default != null ? imageUtil.toBase64(bitmapBitmap$default) : null, entity.getGeojson(), null, 16384, null);
    }
}
