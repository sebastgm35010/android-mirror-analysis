package com.mapbox.navigation.core.trip.session;

import android.location.Location;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.base.speed.model.SpeedLimit;
import com.mapbox.navigation.base.speed.model.SpeedLimitInfo;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001Bq\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0007\u0012\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0002\u0010\u0016J\u0013\u0010+\u001a\u00020\u00072\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010-\u001a\u00020\u0011H\u0016J\b\u0010.\u001a\u00020/H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)¨\u00060"}, d2 = {"Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "", "enhancedLocation", "Landroid/location/Location;", "keyPoints", "", "isOffRoad", "", "offRoadProbability", "", "isTeleport", "speedLimit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "speedLimitInfo", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", "roadEdgeMatchProbability", "zLevel", "", "road", "Lcom/mapbox/navigation/base/road/model/Road;", "isDegradedMapMatching", "inTunnel", "(Landroid/location/Location;Ljava/util/List;ZFZLcom/mapbox/navigation/base/speed/model/SpeedLimit;Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;FLjava/lang/Integer;Lcom/mapbox/navigation/base/road/model/Road;ZZ)V", "getEnhancedLocation", "()Landroid/location/Location;", "getInTunnel", "()Z", "getKeyPoints", "()Ljava/util/List;", "getOffRoadProbability", "()F", "getRoad", "()Lcom/mapbox/navigation/base/road/model/Road;", "getRoadEdgeMatchProbability", "getSpeedLimit$annotations", "()V", "getSpeedLimit", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "getSpeedLimitInfo", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", "getZLevel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationMatcherResult {

    @NotNull
    private final Location enhancedLocation;
    private final boolean inTunnel;
    private final boolean isDegradedMapMatching;
    private final boolean isOffRoad;
    private final boolean isTeleport;

    @NotNull
    private final List<Location> keyPoints;
    private final float offRoadProbability;

    @NotNull
    private final Road road;
    private final float roadEdgeMatchProbability;

    @Nullable
    private final SpeedLimit speedLimit;

    @NotNull
    private final SpeedLimitInfo speedLimitInfo;

    @Nullable
    private final Integer zLevel;

    /* JADX WARN: Multi-variable type inference failed */
    public LocationMatcherResult(@NotNull Location enhancedLocation, @NotNull List<? extends Location> keyPoints, boolean z6, float f7, boolean z7, @Nullable SpeedLimit speedLimit, @NotNull SpeedLimitInfo speedLimitInfo, float f8, @Nullable Integer num, @NotNull Road road, boolean z8, boolean z9) {
        Intrinsics.j(enhancedLocation, "enhancedLocation");
        Intrinsics.j(keyPoints, "keyPoints");
        Intrinsics.j(speedLimitInfo, "speedLimitInfo");
        Intrinsics.j(road, "road");
        this.enhancedLocation = enhancedLocation;
        this.keyPoints = keyPoints;
        this.isOffRoad = z6;
        this.offRoadProbability = f7;
        this.isTeleport = z7;
        this.speedLimit = speedLimit;
        this.speedLimitInfo = speedLimitInfo;
        this.roadEdgeMatchProbability = f8;
        this.zLevel = num;
        this.road = road;
        this.isDegradedMapMatching = z8;
        this.inTunnel = z9;
    }

    @Deprecated(message = "Use speedLimitInfo")
    public static /* synthetic */ void getSpeedLimit$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LocationMatcherResult.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.trip.session.LocationMatcherResult");
        }
        LocationMatcherResult locationMatcherResult = (LocationMatcherResult) other;
        return Intrinsics.e(this.enhancedLocation, locationMatcherResult.enhancedLocation) && Intrinsics.e(this.keyPoints, locationMatcherResult.keyPoints) && this.isOffRoad == locationMatcherResult.isOffRoad && this.offRoadProbability == locationMatcherResult.offRoadProbability && this.isTeleport == locationMatcherResult.isTeleport && Intrinsics.e(this.speedLimit, locationMatcherResult.speedLimit) && Intrinsics.e(this.speedLimitInfo, locationMatcherResult.speedLimitInfo) && this.roadEdgeMatchProbability == locationMatcherResult.roadEdgeMatchProbability && Intrinsics.e(this.road, locationMatcherResult.road) && this.isDegradedMapMatching == locationMatcherResult.isDegradedMapMatching && this.inTunnel == locationMatcherResult.inTunnel;
    }

    @NotNull
    public final Location getEnhancedLocation() {
        return this.enhancedLocation;
    }

    public final boolean getInTunnel() {
        return this.inTunnel;
    }

    @NotNull
    public final List<Location> getKeyPoints() {
        return this.keyPoints;
    }

    public final float getOffRoadProbability() {
        return this.offRoadProbability;
    }

    @NotNull
    public final Road getRoad() {
        return this.road;
    }

    public final float getRoadEdgeMatchProbability() {
        return this.roadEdgeMatchProbability;
    }

    @Nullable
    public final SpeedLimit getSpeedLimit() {
        return this.speedLimit;
    }

    @NotNull
    public final SpeedLimitInfo getSpeedLimitInfo() {
        return this.speedLimitInfo;
    }

    @Nullable
    public final Integer getZLevel() {
        return this.zLevel;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.enhancedLocation.hashCode() * 31) + this.keyPoints.hashCode()) * 31) + Boolean.hashCode(this.isOffRoad)) * 31) + Float.hashCode(this.offRoadProbability)) * 31) + Boolean.hashCode(this.isTeleport)) * 31;
        SpeedLimit speedLimit = this.speedLimit;
        return ((((((((((iHashCode + (speedLimit != null ? speedLimit.hashCode() : 0)) * 31) + this.speedLimitInfo.hashCode()) * 31) + Float.hashCode(this.roadEdgeMatchProbability)) * 31) + this.road.hashCode()) * 31) + Boolean.hashCode(this.isDegradedMapMatching)) * 31) + Boolean.hashCode(this.inTunnel);
    }

    /* JADX INFO: renamed from: isDegradedMapMatching, reason: from getter */
    public final boolean getIsDegradedMapMatching() {
        return this.isDegradedMapMatching;
    }

    /* JADX INFO: renamed from: isOffRoad, reason: from getter */
    public final boolean getIsOffRoad() {
        return this.isOffRoad;
    }

    /* JADX INFO: renamed from: isTeleport, reason: from getter */
    public final boolean getIsTeleport() {
        return this.isTeleport;
    }

    @NotNull
    public String toString() {
        return "LocationMatcherResult(enhancedLocation=" + this.enhancedLocation + ", keyPoints=" + this.keyPoints + ", isOffRoad=" + this.isOffRoad + ", offRoadProbability=" + this.offRoadProbability + ", isTeleport=" + this.isTeleport + ", speedLimit=" + this.speedLimit + ", speedLimitInfo=" + this.speedLimitInfo + ", roadEdgeMatchProbability=" + this.roadEdgeMatchProbability + ", road=" + this.road + ", isDegradedMapMatching=" + this.isDegradedMapMatching + ", inTunnel=" + this.inTunnel + ')';
    }
}
