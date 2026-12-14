package com.mapbox.navigation.core.telemetry.events;

import com.google.gson.annotations.SerializedName;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\nHÖ\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006("}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", "", EasyDriveProp.LAT, "", EasyDriveProp.LIT, DirectionsCriteria.ANNOTATION_SPEED, "", "bearing", "altitude", "timestamp", "", "horizontalAccuracy", "verticalAccuracy", "(DDFFDLjava/lang/String;FF)V", "getAltitude", "()D", "getBearing", "()F", "getHorizontalAccuracy", "getLatitude", "getLongitude", "getSpeed", "getTimestamp", "()Ljava/lang/String;", "getVerticalAccuracy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TelemetryLocation {

    @SerializedName("altitude")
    private final double altitude;

    @SerializedName("course")
    private final float bearing;

    @SerializedName("horizontalAccuracy")
    private final float horizontalAccuracy;

    @SerializedName(f.C)
    private final double latitude;

    @SerializedName(f.D)
    private final double longitude;

    @SerializedName(DirectionsCriteria.ANNOTATION_SPEED)
    private final float speed;

    @SerializedName("timestamp")
    @NotNull
    private final String timestamp;

    @SerializedName("verticalAccuracy")
    private final float verticalAccuracy;

    public TelemetryLocation(double d7, double d8, float f7, float f8, double d9, @NotNull String timestamp, float f9, float f10) {
        Intrinsics.j(timestamp, "timestamp");
        this.latitude = d7;
        this.longitude = d8;
        this.speed = f7;
        this.bearing = f8;
        this.altitude = d9;
        this.timestamp = timestamp;
        this.horizontalAccuracy = f9;
        this.verticalAccuracy = f10;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getAltitude() {
        return this.altitude;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    @NotNull
    public final TelemetryLocation copy(double latitude, double longitude, float speed, float bearing, double altitude, @NotNull String timestamp, float horizontalAccuracy, float verticalAccuracy) {
        Intrinsics.j(timestamp, "timestamp");
        return new TelemetryLocation(latitude, longitude, speed, bearing, altitude, timestamp, horizontalAccuracy, verticalAccuracy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryLocation)) {
            return false;
        }
        TelemetryLocation telemetryLocation = (TelemetryLocation) other;
        return Intrinsics.e(Double.valueOf(this.latitude), Double.valueOf(telemetryLocation.latitude)) && Intrinsics.e(Double.valueOf(this.longitude), Double.valueOf(telemetryLocation.longitude)) && Intrinsics.e(Float.valueOf(this.speed), Float.valueOf(telemetryLocation.speed)) && Intrinsics.e(Float.valueOf(this.bearing), Float.valueOf(telemetryLocation.bearing)) && Intrinsics.e(Double.valueOf(this.altitude), Double.valueOf(telemetryLocation.altitude)) && Intrinsics.e(this.timestamp, telemetryLocation.timestamp) && Intrinsics.e(Float.valueOf(this.horizontalAccuracy), Float.valueOf(telemetryLocation.horizontalAccuracy)) && Intrinsics.e(Float.valueOf(this.verticalAccuracy), Float.valueOf(telemetryLocation.verticalAccuracy));
    }

    public final double getAltitude() {
        return this.altitude;
    }

    public final float getBearing() {
        return this.bearing;
    }

    public final float getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final float getSpeed() {
        return this.speed;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public final float getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        return (((((((((((((Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude)) * 31) + Float.hashCode(this.speed)) * 31) + Float.hashCode(this.bearing)) * 31) + Double.hashCode(this.altitude)) * 31) + this.timestamp.hashCode()) * 31) + Float.hashCode(this.horizontalAccuracy)) * 31) + Float.hashCode(this.verticalAccuracy);
    }

    @NotNull
    public String toString() {
        return "TelemetryLocation(latitude=" + this.latitude + ", longitude=" + this.longitude + ", speed=" + this.speed + ", bearing=" + this.bearing + ", altitude=" + this.altitude + ", timestamp=" + this.timestamp + ", horizontalAccuracy=" + this.horizontalAccuracy + ", verticalAccuracy=" + this.verticalAccuracy + ')';
    }
}
