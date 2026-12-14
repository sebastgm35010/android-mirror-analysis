package com.mapbox.common.location;

import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.bindgen.Value;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Location implements Serializable {

    @Nullable
    private Double altitude;

    @Nullable
    private Double bearing;

    @Nullable
    private Double bearingAccuracy;

    @Nullable
    private final Value extra;

    @Nullable
    private Long floor;

    @Nullable
    private Double horizontalAccuracy;
    private final double latitude;
    private final double longitude;

    @Nullable
    private Long monotonicTimestamp;

    @Nullable
    private String source;

    @Nullable
    private Double speed;

    @Nullable
    private Double speedAccuracy;
    private final long timestamp;

    @Nullable
    private Double verticalAccuracy;

    public static final class Builder {

        @Nullable
        private Double altitude;

        @Nullable
        private Double bearing;

        @Nullable
        private Double bearingAccuracy;

        @Nullable
        private Value extra;

        @Nullable
        private Long floor;

        @Nullable
        private Double horizontalAccuracy;
        private double latitude;
        private double longitude;

        @Nullable
        private Long monotonicTimestamp;

        @Nullable
        private String source;

        @Nullable
        private Double speed;

        @Nullable
        private Double speedAccuracy;
        private long timestamp;

        @Nullable
        private Double verticalAccuracy;

        public Builder altitude(@Nullable Double d7) {
            this.altitude = d7;
            return this;
        }

        public Builder bearing(@Nullable Double d7) {
            this.bearing = d7;
            return this;
        }

        public Builder bearingAccuracy(@Nullable Double d7) {
            this.bearingAccuracy = d7;
            return this;
        }

        public Location build() {
            return new Location(this.latitude, this.longitude, this.timestamp, this.monotonicTimestamp, this.altitude, this.horizontalAccuracy, this.verticalAccuracy, this.speed, this.speedAccuracy, this.bearing, this.bearingAccuracy, this.floor, this.source, this.extra);
        }

        public Builder extra(@Nullable Value value) {
            this.extra = value;
            return this;
        }

        public Builder floor(@Nullable Long l6) {
            this.floor = l6;
            return this;
        }

        public Builder horizontalAccuracy(@Nullable Double d7) {
            this.horizontalAccuracy = d7;
            return this;
        }

        public Builder latitude(double d7) {
            this.latitude = d7;
            return this;
        }

        public Builder longitude(double d7) {
            this.longitude = d7;
            return this;
        }

        public Builder monotonicTimestamp(@Nullable Long l6) {
            this.monotonicTimestamp = l6;
            return this;
        }

        public Builder source(@Nullable String str) {
            this.source = str;
            return this;
        }

        public Builder speed(@Nullable Double d7) {
            this.speed = d7;
            return this;
        }

        public Builder speedAccuracy(@Nullable Double d7) {
            this.speedAccuracy = d7;
            return this;
        }

        public Builder timestamp(long j7) {
            this.timestamp = j7;
            return this;
        }

        public Builder verticalAccuracy(@Nullable Double d7) {
            this.verticalAccuracy = d7;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Location location = (Location) obj;
        return Double.compare(this.latitude, location.latitude) == 0 && Double.compare(this.longitude, location.longitude) == 0 && this.timestamp == location.timestamp && Objects.equals(this.monotonicTimestamp, location.monotonicTimestamp) && Objects.equals(this.altitude, location.altitude) && Objects.equals(this.horizontalAccuracy, location.horizontalAccuracy) && Objects.equals(this.verticalAccuracy, location.verticalAccuracy) && Objects.equals(this.speed, location.speed) && Objects.equals(this.speedAccuracy, location.speedAccuracy) && Objects.equals(this.bearing, location.bearing) && Objects.equals(this.bearingAccuracy, location.bearingAccuracy) && Objects.equals(this.floor, location.floor) && Objects.equals(this.source, location.source) && Objects.equals(this.extra, location.extra);
    }

    @Nullable
    public Double getAltitude() {
        return this.altitude;
    }

    @Nullable
    public Double getBearing() {
        return this.bearing;
    }

    @Nullable
    public Double getBearingAccuracy() {
        return this.bearingAccuracy;
    }

    @Nullable
    public Value getExtra() {
        return this.extra;
    }

    @Nullable
    public Long getFloor() {
        return this.floor;
    }

    @Nullable
    public Double getHorizontalAccuracy() {
        return this.horizontalAccuracy;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public Long getMonotonicTimestamp() {
        return this.monotonicTimestamp;
    }

    @Nullable
    public String getSource() {
        return this.source;
    }

    @Nullable
    public Double getSpeed() {
        return this.speed;
    }

    @Nullable
    public Double getSpeedAccuracy() {
        return this.speedAccuracy;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public Double getVerticalAccuracy() {
        return this.verticalAccuracy;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.latitude), Double.valueOf(this.longitude), Long.valueOf(this.timestamp), this.monotonicTimestamp, this.altitude, this.horizontalAccuracy, this.verticalAccuracy, this.speed, this.speedAccuracy, this.bearing, this.bearingAccuracy, this.floor, this.source, this.extra);
    }

    public void setAltitude(@Nullable Double d7) {
        this.altitude = d7;
    }

    public void setBearing(@Nullable Double d7) {
        this.bearing = d7;
    }

    public void setBearingAccuracy(@Nullable Double d7) {
        this.bearingAccuracy = d7;
    }

    public void setFloor(@Nullable Long l6) {
        this.floor = l6;
    }

    public void setHorizontalAccuracy(@Nullable Double d7) {
        this.horizontalAccuracy = d7;
    }

    public void setMonotonicTimestamp(@Nullable Long l6) {
        this.monotonicTimestamp = l6;
    }

    public void setSource(@Nullable String str) {
        this.source = str;
    }

    public void setSpeed(@Nullable Double d7) {
        this.speed = d7;
    }

    public void setSpeedAccuracy(@Nullable Double d7) {
        this.speedAccuracy = d7;
    }

    public void setVerticalAccuracy(@Nullable Double d7) {
        this.verticalAccuracy = d7;
    }

    public Builder toBuilder() {
        return new Builder().latitude(this.latitude).longitude(this.longitude).timestamp(this.timestamp).monotonicTimestamp(this.monotonicTimestamp).altitude(this.altitude).horizontalAccuracy(this.horizontalAccuracy).verticalAccuracy(this.verticalAccuracy).speed(this.speed).speedAccuracy(this.speedAccuracy).bearing(this.bearing).bearingAccuracy(this.bearingAccuracy).floor(this.floor).source(this.source).extra(this.extra);
    }

    public String toString() {
        return "[latitude: " + RecordUtils.fieldToString(Double.valueOf(this.latitude)) + ", longitude: " + RecordUtils.fieldToString(Double.valueOf(this.longitude)) + ", timestamp: " + RecordUtils.fieldToString(Long.valueOf(this.timestamp)) + ", monotonicTimestamp: " + RecordUtils.fieldToString(this.monotonicTimestamp) + ", altitude: " + RecordUtils.fieldToString(this.altitude) + ", horizontalAccuracy: " + RecordUtils.fieldToString(this.horizontalAccuracy) + ", verticalAccuracy: " + RecordUtils.fieldToString(this.verticalAccuracy) + ", speed: " + RecordUtils.fieldToString(this.speed) + ", speedAccuracy: " + RecordUtils.fieldToString(this.speedAccuracy) + ", bearing: " + RecordUtils.fieldToString(this.bearing) + ", bearingAccuracy: " + RecordUtils.fieldToString(this.bearingAccuracy) + ", floor: " + RecordUtils.fieldToString(this.floor) + ", source: " + RecordUtils.fieldToString(this.source) + ", extra: " + RecordUtils.fieldToString(this.extra) + "]";
    }

    private Location(double d7, double d8, long j7, @Nullable Long l6, @Nullable Double d9, @Nullable Double d10, @Nullable Double d11, @Nullable Double d12, @Nullable Double d13, @Nullable Double d14, @Nullable Double d15, @Nullable Long l7, @Nullable String str, @Nullable Value value) {
        this.latitude = d7;
        this.longitude = d8;
        this.timestamp = j7;
        this.monotonicTimestamp = l6;
        this.altitude = d9;
        this.horizontalAccuracy = d10;
        this.verticalAccuracy = d11;
        this.speed = d12;
        this.speedAccuracy = d13;
        this.bearing = d14;
        this.bearingAccuracy = d15;
        this.floor = l7;
        this.source = str;
        this.extra = value;
    }
}
