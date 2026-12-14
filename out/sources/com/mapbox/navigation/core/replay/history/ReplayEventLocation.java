package com.mapbox.navigation.core.replay.history;

import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJj\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0018\u0010\u000e¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/replay/history/ReplayEventLocation;", "", "lon", "", com.umeng.analytics.pro.f.C, com.umeng.analytics.pro.f.M, "", "time", "altitude", "accuracyHorizontal", "bearing", DirectionsCriteria.ANNOTATION_SPEED, "(DDLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getAccuracyHorizontal", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getAltitude", "getBearing", "getLat", "()D", "getLon", "getProvider", "()Ljava/lang/String;", "getSpeed", "getTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(DDLjava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/mapbox/navigation/core/replay/history/ReplayEventLocation;", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ReplayEventLocation {

    @SerializedName("accuracyHorizontal")
    @Nullable
    private final Double accuracyHorizontal;

    @SerializedName("altitude")
    @Nullable
    private final Double altitude;

    @SerializedName("bearing")
    @Nullable
    private final Double bearing;

    @SerializedName(com.umeng.analytics.pro.f.C)
    private final double lat;

    @SerializedName("lon")
    private final double lon;

    @SerializedName(com.umeng.analytics.pro.f.M)
    @Nullable
    private final String provider;

    @SerializedName(DirectionsCriteria.ANNOTATION_SPEED)
    @Nullable
    private final Double speed;

    @SerializedName("time")
    @Nullable
    private final Double time;

    public ReplayEventLocation(double d7, double d8, @Nullable String str, @Nullable Double d9, @Nullable Double d10, @Nullable Double d11, @Nullable Double d12, @Nullable Double d13) {
        this.lon = d7;
        this.lat = d8;
        this.provider = str;
        this.time = d9;
        this.altitude = d10;
        this.accuracyHorizontal = d11;
        this.bearing = d12;
        this.speed = d13;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLon() {
        return this.lon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getTime() {
        return this.time;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getAltitude() {
        return this.altitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getAccuracyHorizontal() {
        return this.accuracyHorizontal;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getBearing() {
        return this.bearing;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getSpeed() {
        return this.speed;
    }

    @NotNull
    public final ReplayEventLocation copy(double lon, double lat, @Nullable String provider, @Nullable Double time, @Nullable Double altitude, @Nullable Double accuracyHorizontal, @Nullable Double bearing, @Nullable Double speed) {
        return new ReplayEventLocation(lon, lat, provider, time, altitude, accuracyHorizontal, bearing, speed);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplayEventLocation)) {
            return false;
        }
        ReplayEventLocation replayEventLocation = (ReplayEventLocation) other;
        return Intrinsics.e(Double.valueOf(this.lon), Double.valueOf(replayEventLocation.lon)) && Intrinsics.e(Double.valueOf(this.lat), Double.valueOf(replayEventLocation.lat)) && Intrinsics.e(this.provider, replayEventLocation.provider) && Intrinsics.e(this.time, replayEventLocation.time) && Intrinsics.e(this.altitude, replayEventLocation.altitude) && Intrinsics.e(this.accuracyHorizontal, replayEventLocation.accuracyHorizontal) && Intrinsics.e(this.bearing, replayEventLocation.bearing) && Intrinsics.e(this.speed, replayEventLocation.speed);
    }

    @Nullable
    public final Double getAccuracyHorizontal() {
        return this.accuracyHorizontal;
    }

    @Nullable
    public final Double getAltitude() {
        return this.altitude;
    }

    @Nullable
    public final Double getBearing() {
        return this.bearing;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLon() {
        return this.lon;
    }

    @Nullable
    public final String getProvider() {
        return this.provider;
    }

    @Nullable
    public final Double getSpeed() {
        return this.speed;
    }

    @Nullable
    public final Double getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.lon) * 31) + Double.hashCode(this.lat)) * 31;
        String str = this.provider;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d7 = this.time;
        int iHashCode3 = (iHashCode2 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.altitude;
        int iHashCode4 = (iHashCode3 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.accuracyHorizontal;
        int iHashCode5 = (iHashCode4 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.bearing;
        int iHashCode6 = (iHashCode5 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.speed;
        return iHashCode6 + (d11 != null ? d11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReplayEventLocation(lon=" + this.lon + ", lat=" + this.lat + ", provider=" + ((Object) this.provider) + ", time=" + this.time + ", altitude=" + this.altitude + ", accuracyHorizontal=" + this.accuracyHorizontal + ", bearing=" + this.bearing + ", speed=" + this.speed + ')';
    }
}
