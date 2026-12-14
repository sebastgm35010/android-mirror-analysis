package com.mapbox.navigator;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class EdgeMetadata implements Serializable {
    private final boolean bridge;

    @Nullable
    private final String countryCodeIso2;

    @Nullable
    private final String countryCodeIso3;
    private final byte curvature;

    @NonNull
    private final FunctionalRoadClass frc;
    private final double heading;
    private final boolean isOneway;
    private final boolean isRightHandTraffic;
    private final boolean isUrban;

    @Nullable
    private final Byte laneCount;
    private final double length;

    @Nullable
    private final Double meanElevation;
    private final boolean motorway;

    @NonNull
    private final List<RoadName> names;
    private final boolean ramp;
    private final boolean roundabout;
    private final double speed;

    @Nullable
    private final Double speedLimit;

    @Nullable
    private final String stateCode;

    @NonNull
    private final RoadSurface surface;
    private final boolean toll;
    private final boolean tunnel;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public EdgeMetadata(double d7, double d8, @NonNull FunctionalRoadClass functionalRoadClass, @Nullable Double d9, double d10, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, @NonNull List<RoadName> list, @Nullable Byte b7, @Nullable Double d11, byte b8, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z12, boolean z13, @NonNull RoadSurface roadSurface, boolean z14) {
        this.heading = d7;
        this.length = d8;
        this.frc = functionalRoadClass;
        this.speedLimit = d9;
        this.speed = d10;
        this.ramp = z6;
        this.motorway = z7;
        this.bridge = z8;
        this.tunnel = z9;
        this.toll = z10;
        this.roundabout = z11;
        this.names = list;
        this.laneCount = b7;
        this.meanElevation = d11;
        this.curvature = b8;
        this.countryCodeIso3 = str;
        this.countryCodeIso2 = str2;
        this.stateCode = str3;
        this.isRightHandTraffic = z12;
        this.isOneway = z13;
        this.surface = roadSurface;
        this.isUrban = z14;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        EdgeMetadata edgeMetadata = (EdgeMetadata) obj;
        return Double.compare(this.heading, edgeMetadata.heading) == 0 && Double.compare(this.length, edgeMetadata.length) == 0 && Objects.equals(this.frc, edgeMetadata.frc) && Objects.equals(this.speedLimit, edgeMetadata.speedLimit) && Double.compare(this.speed, edgeMetadata.speed) == 0 && this.ramp == edgeMetadata.ramp && this.motorway == edgeMetadata.motorway && this.bridge == edgeMetadata.bridge && this.tunnel == edgeMetadata.tunnel && this.toll == edgeMetadata.toll && this.roundabout == edgeMetadata.roundabout && Objects.equals(this.names, edgeMetadata.names) && Objects.equals(this.laneCount, edgeMetadata.laneCount) && Objects.equals(this.meanElevation, edgeMetadata.meanElevation) && this.curvature == edgeMetadata.curvature && Objects.equals(this.countryCodeIso3, edgeMetadata.countryCodeIso3) && Objects.equals(this.countryCodeIso2, edgeMetadata.countryCodeIso2) && Objects.equals(this.stateCode, edgeMetadata.stateCode) && this.isRightHandTraffic == edgeMetadata.isRightHandTraffic && this.isOneway == edgeMetadata.isOneway && Objects.equals(this.surface, edgeMetadata.surface) && this.isUrban == edgeMetadata.isUrban;
    }

    public boolean getBridge() {
        return this.bridge;
    }

    @Nullable
    public String getCountryCodeIso2() {
        return this.countryCodeIso2;
    }

    @Nullable
    public String getCountryCodeIso3() {
        return this.countryCodeIso3;
    }

    public byte getCurvature() {
        return this.curvature;
    }

    @NonNull
    public FunctionalRoadClass getFrc() {
        return this.frc;
    }

    public double getHeading() {
        return this.heading;
    }

    public boolean getIsOneway() {
        return this.isOneway;
    }

    public boolean getIsRightHandTraffic() {
        return this.isRightHandTraffic;
    }

    public boolean getIsUrban() {
        return this.isUrban;
    }

    @Nullable
    public Byte getLaneCount() {
        return this.laneCount;
    }

    public double getLength() {
        return this.length;
    }

    @Nullable
    public Double getMeanElevation() {
        return this.meanElevation;
    }

    public boolean getMotorway() {
        return this.motorway;
    }

    @NonNull
    public List<RoadName> getNames() {
        return this.names;
    }

    public boolean getRamp() {
        return this.ramp;
    }

    public boolean getRoundabout() {
        return this.roundabout;
    }

    public double getSpeed() {
        return this.speed;
    }

    @Nullable
    public Double getSpeedLimit() {
        return this.speedLimit;
    }

    @Nullable
    public String getStateCode() {
        return this.stateCode;
    }

    @NonNull
    public RoadSurface getSurface() {
        return this.surface;
    }

    public boolean getToll() {
        return this.toll;
    }

    public boolean getTunnel() {
        return this.tunnel;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.heading), Double.valueOf(this.length), this.frc, this.speedLimit, Double.valueOf(this.speed), Boolean.valueOf(this.ramp), Boolean.valueOf(this.motorway), Boolean.valueOf(this.bridge), Boolean.valueOf(this.tunnel), Boolean.valueOf(this.toll), Boolean.valueOf(this.roundabout), this.names, this.laneCount, this.meanElevation, Byte.valueOf(this.curvature), this.countryCodeIso3, this.countryCodeIso2, this.stateCode, Boolean.valueOf(this.isRightHandTraffic), Boolean.valueOf(this.isOneway), this.surface, Boolean.valueOf(this.isUrban));
    }

    public String toString() {
        return "[heading: " + RecordUtils.fieldToString(Double.valueOf(this.heading)) + ", length: " + RecordUtils.fieldToString(Double.valueOf(this.length)) + ", frc: " + RecordUtils.fieldToString(this.frc) + ", speedLimit: " + RecordUtils.fieldToString(this.speedLimit) + ", speed: " + RecordUtils.fieldToString(Double.valueOf(this.speed)) + ", ramp: " + RecordUtils.fieldToString(Boolean.valueOf(this.ramp)) + ", motorway: " + RecordUtils.fieldToString(Boolean.valueOf(this.motorway)) + ", bridge: " + RecordUtils.fieldToString(Boolean.valueOf(this.bridge)) + ", tunnel: " + RecordUtils.fieldToString(Boolean.valueOf(this.tunnel)) + ", toll: " + RecordUtils.fieldToString(Boolean.valueOf(this.toll)) + ", roundabout: " + RecordUtils.fieldToString(Boolean.valueOf(this.roundabout)) + ", names: " + RecordUtils.fieldToString(this.names) + ", laneCount: " + RecordUtils.fieldToString(this.laneCount) + ", meanElevation: " + RecordUtils.fieldToString(this.meanElevation) + ", curvature: " + RecordUtils.fieldToString(Byte.valueOf(this.curvature)) + ", countryCodeIso3: " + RecordUtils.fieldToString(this.countryCodeIso3) + ", countryCodeIso2: " + RecordUtils.fieldToString(this.countryCodeIso2) + ", stateCode: " + RecordUtils.fieldToString(this.stateCode) + ", isRightHandTraffic: " + RecordUtils.fieldToString(Boolean.valueOf(this.isRightHandTraffic)) + ", isOneway: " + RecordUtils.fieldToString(Boolean.valueOf(this.isOneway)) + ", surface: " + RecordUtils.fieldToString(this.surface) + ", isUrban: " + RecordUtils.fieldToString(Boolean.valueOf(this.isUrban)) + "]";
    }
}
