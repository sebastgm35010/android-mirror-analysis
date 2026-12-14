package com.mapbox.navigation.base.trip.model.eh;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.navigation.base.road.model.RoadComponent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BÃ\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0019\u001a\u00020\n\u0012\u0006\u0010\u001a\u001a\u00020\n\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0002\u0010\u001dJ\u0013\u00109\u001a\u00020\n2\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020\u0006H\u0016R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u001a\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001fR\u0011\u0010\u001c\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001fR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010.\u001a\u0004\b,\u0010-R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0011\u0010\u001b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010'R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010.\u001a\u0004\b5\u0010-R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001f¨\u0006>"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdgeMetadata;", "", "heading", "", "length", "functionRoadClass", "", "speedLimit", DirectionsCriteria.ANNOTATION_SPEED, "ramp", "", DirectionsCriteria.EXCLUDE_MOTORWAY, "bridge", DirectionsCriteria.EXCLUDE_TUNNEL, DirectionsCriteria.EXCLUDE_TOLL, "names", "", "Lcom/mapbox/navigation/base/road/model/RoadComponent;", "laneCount", "", "meanElevation", "curvature", "countryCodeIso3", "countryCodeIso2", "stateCode", "isRightHandTraffic", "isOneWay", "roadSurface", "isUrban", "(DDLjava/lang/String;Ljava/lang/Double;DZZZZZLjava/util/List;Ljava/lang/Byte;Ljava/lang/Double;BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Z)V", "getBridge", "()Z", "getCountryCodeIso2", "()Ljava/lang/String;", "getCountryCodeIso3", "getCurvature", "()B", "getFunctionRoadClass", "getHeading", "()D", "getLaneCount", "()Ljava/lang/Byte;", "Ljava/lang/Byte;", "getLength", "getMeanElevation", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getMotorway", "getNames", "()Ljava/util/List;", "getRamp", "getRoadSurface", "getSpeed", "getSpeedLimit", "getStateCode", "getToll", "getTunnel", "equals", "other", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonEdgeMetadata {
    private final boolean bridge;

    @Nullable
    private final String countryCodeIso2;

    @Nullable
    private final String countryCodeIso3;
    private final byte curvature;

    @NotNull
    private final String functionRoadClass;
    private final double heading;
    private final boolean isOneWay;
    private final boolean isRightHandTraffic;
    private final boolean isUrban;

    @Nullable
    private final Byte laneCount;
    private final double length;

    @Nullable
    private final Double meanElevation;
    private final boolean motorway;

    @NotNull
    private final List<RoadComponent> names;
    private final boolean ramp;

    @NotNull
    private final String roadSurface;
    private final double speed;

    @Nullable
    private final Double speedLimit;

    @Nullable
    private final String stateCode;
    private final boolean toll;
    private final boolean tunnel;

    public EHorizonEdgeMetadata(double d7, double d8, @NotNull String functionRoadClass, @Nullable Double d9, double d10, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, @NotNull List<RoadComponent> names, @Nullable Byte b7, @Nullable Double d11, byte b8, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11, boolean z12, @RoadSurface.Type @NotNull String roadSurface, boolean z13) {
        Intrinsics.j(functionRoadClass, "functionRoadClass");
        Intrinsics.j(names, "names");
        Intrinsics.j(roadSurface, "roadSurface");
        this.heading = d7;
        this.length = d8;
        this.functionRoadClass = functionRoadClass;
        this.speedLimit = d9;
        this.speed = d10;
        this.ramp = z6;
        this.motorway = z7;
        this.bridge = z8;
        this.tunnel = z9;
        this.toll = z10;
        this.names = names;
        this.laneCount = b7;
        this.meanElevation = d11;
        this.curvature = b8;
        this.countryCodeIso3 = str;
        this.countryCodeIso2 = str2;
        this.stateCode = str3;
        this.isRightHandTraffic = z11;
        this.isOneWay = z12;
        this.roadSurface = roadSurface;
        this.isUrban = z13;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonEdgeMetadata.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.eh.EHorizonEdgeMetadata");
        }
        EHorizonEdgeMetadata eHorizonEdgeMetadata = (EHorizonEdgeMetadata) other;
        if (this.heading != eHorizonEdgeMetadata.heading || this.length != eHorizonEdgeMetadata.length || !Intrinsics.e(this.functionRoadClass, eHorizonEdgeMetadata.functionRoadClass) || !Intrinsics.c(this.speedLimit, eHorizonEdgeMetadata.speedLimit) || this.speed != eHorizonEdgeMetadata.speed || this.ramp != eHorizonEdgeMetadata.ramp || this.motorway != eHorizonEdgeMetadata.motorway || this.bridge != eHorizonEdgeMetadata.bridge || this.tunnel != eHorizonEdgeMetadata.tunnel || this.toll != eHorizonEdgeMetadata.toll || !Intrinsics.e(this.names, eHorizonEdgeMetadata.names)) {
            return false;
        }
        Byte b7 = this.laneCount;
        Integer numValueOf = b7 == null ? null : Integer.valueOf(b7.byteValue());
        Byte b8 = eHorizonEdgeMetadata.laneCount;
        return Intrinsics.e(numValueOf, b8 != null ? Integer.valueOf(b8.byteValue()) : null) && Intrinsics.c(this.meanElevation, eHorizonEdgeMetadata.meanElevation) && this.curvature == eHorizonEdgeMetadata.curvature && Intrinsics.e(this.countryCodeIso3, eHorizonEdgeMetadata.countryCodeIso3) && Intrinsics.e(this.countryCodeIso2, eHorizonEdgeMetadata.countryCodeIso2) && Intrinsics.e(this.stateCode, eHorizonEdgeMetadata.stateCode) && this.isRightHandTraffic == eHorizonEdgeMetadata.isRightHandTraffic && this.isOneWay == eHorizonEdgeMetadata.isOneWay && Intrinsics.e(this.roadSurface, eHorizonEdgeMetadata.roadSurface) && this.isUrban == eHorizonEdgeMetadata.isUrban;
    }

    public final boolean getBridge() {
        return this.bridge;
    }

    @Nullable
    public final String getCountryCodeIso2() {
        return this.countryCodeIso2;
    }

    @Nullable
    public final String getCountryCodeIso3() {
        return this.countryCodeIso3;
    }

    public final byte getCurvature() {
        return this.curvature;
    }

    @NotNull
    public final String getFunctionRoadClass() {
        return this.functionRoadClass;
    }

    public final double getHeading() {
        return this.heading;
    }

    @Nullable
    public final Byte getLaneCount() {
        return this.laneCount;
    }

    public final double getLength() {
        return this.length;
    }

    @Nullable
    public final Double getMeanElevation() {
        return this.meanElevation;
    }

    public final boolean getMotorway() {
        return this.motorway;
    }

    @NotNull
    public final List<RoadComponent> getNames() {
        return this.names;
    }

    public final boolean getRamp() {
        return this.ramp;
    }

    @NotNull
    public final String getRoadSurface() {
        return this.roadSurface;
    }

    public final double getSpeed() {
        return this.speed;
    }

    @Nullable
    public final Double getSpeedLimit() {
        return this.speedLimit;
    }

    @Nullable
    public final String getStateCode() {
        return this.stateCode;
    }

    public final boolean getToll() {
        return this.toll;
    }

    public final boolean getTunnel() {
        return this.tunnel;
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.heading) * 31) + Double.hashCode(this.length)) * 31) + this.functionRoadClass.hashCode()) * 31;
        Double d7 = this.speedLimit;
        int iHashCode2 = (((((((((((((((iHashCode + (d7 != null ? d7.hashCode() : 0)) * 31) + Double.hashCode(this.speed)) * 31) + Boolean.hashCode(this.ramp)) * 31) + Boolean.hashCode(this.motorway)) * 31) + Boolean.hashCode(this.bridge)) * 31) + Boolean.hashCode(this.tunnel)) * 31) + Boolean.hashCode(this.toll)) * 31) + this.names.hashCode()) * 31;
        Byte b7 = this.laneCount;
        int iHashCode3 = (iHashCode2 + (b7 != null ? b7.hashCode() : 0)) * 31;
        Double d8 = this.meanElevation;
        int iHashCode4 = (((iHashCode3 + (d8 != null ? d8.hashCode() : 0)) * 31) + this.curvature) * 31;
        String str = this.countryCodeIso3;
        int iHashCode5 = (iHashCode4 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.countryCodeIso2;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.stateCode;
        return ((((((((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRightHandTraffic)) * 31) + Boolean.hashCode(this.isOneWay)) * 31) + this.roadSurface.hashCode()) * 31) + Boolean.hashCode(this.isUrban);
    }

    /* JADX INFO: renamed from: isOneWay, reason: from getter */
    public final boolean getIsOneWay() {
        return this.isOneWay;
    }

    /* JADX INFO: renamed from: isRightHandTraffic, reason: from getter */
    public final boolean getIsRightHandTraffic() {
        return this.isRightHandTraffic;
    }

    /* JADX INFO: renamed from: isUrban, reason: from getter */
    public final boolean getIsUrban() {
        return this.isUrban;
    }

    @NotNull
    public String toString() {
        return "EHorizonEdgeMetadata(heading=" + this.heading + ", length=" + this.length + ", functionRoadClass='" + this.functionRoadClass + "', speedLimit=" + this.speedLimit + ", speed=" + this.speed + ", ramp=" + this.ramp + ", motorway=" + this.motorway + ", bridge=" + this.bridge + ", tunnel=" + this.tunnel + ", toll=" + this.toll + ", names=" + this.names + ", laneCount=" + this.laneCount + ", meanElevation=" + this.meanElevation + ", curvature=" + ((int) this.curvature) + ", countryCodeIso3=" + ((Object) this.countryCodeIso3) + ", countryCodeIso2=" + ((Object) this.countryCodeIso2) + ", stateCode=" + ((Object) this.stateCode) + ", isRightHandTraffic=" + this.isRightHandTraffic + ", isOneWay=" + this.isOneWay + ", roadSurface=" + this.roadSurface + ", isUrban=" + this.isUrban + ')';
    }
}
