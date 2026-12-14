package com.mapbox.navigation.base.trip.model;

import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.trip.model.RouteIndices;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B¹\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r\u0012\u0006\u0010\u001b\u001a\u00020\u0010\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u0018\u0012\u0006\u0010\u001f\u001a\u00020\u0010\u0012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\u0010#J\u0013\u0010H\u001a\u00020\u00102\b\u0010I\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010J\u001a\u00020\u0018H\u0016J\b\u0010K\u001a\u00020\u001dH\u0016R \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\"0!X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u001e\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0013\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0016\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u001c\u0010\u001f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00107R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u0011\u0010<\u001a\u00020=8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0011\u0010\u001b\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\bB\u00107R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\r¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\bE\u0010DR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bF\u0010G¨\u0006L"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "bannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "currentState", "Lcom/mapbox/navigation/base/trip/model/RouteProgressState;", "currentLegProgress", "Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "upcomingStepPoints", "", "Lcom/mapbox/geojson/Point;", "inTunnel", "", "distanceRemaining", "", "distanceTraveled", "durationRemaining", "", "fractionTraveled", "remainingWaypoints", "", "upcomingRoadObjects", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "stale", "routeAlternativeId", "", "currentRouteGeometryIndex", "inParkingAisle", "alternativeRoutesIndices", "", "Lcom/mapbox/navigation/base/internal/trip/model/RouteIndices;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/api/directions/v5/models/BannerInstructions;Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lcom/mapbox/navigation/base/trip/model/RouteProgressState;Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;Ljava/util/List;ZFFDFILjava/util/List;ZLjava/lang/String;IZLjava/util/Map;)V", "getAlternativeRoutesIndices$libnavigation_base_release", "()Ljava/util/Map;", "getBannerInstructions", "()Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "getCurrentLegProgress", "()Lcom/mapbox/navigation/base/trip/model/RouteLegProgress;", "getCurrentRouteGeometryIndex", "()I", "getCurrentState", "()Lcom/mapbox/navigation/base/trip/model/RouteProgressState;", "getDistanceRemaining", "()F", "getDistanceTraveled", "getDurationRemaining", "()D", "getFractionTraveled", "getInParkingAisle$annotations", "()V", "getInParkingAisle", "()Z", "getInTunnel", "getNavigationRoute", "()Lcom/mapbox/navigation/base/route/NavigationRoute;", "getRemainingWaypoints", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getRouteAlternativeId", "()Ljava/lang/String;", "getStale", "getUpcomingRoadObjects", "()Ljava/util/List;", "getUpcomingStepPoints", "getVoiceInstructions", "()Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "equals", "other", "hashCode", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteProgress {

    @NotNull
    private final Map<String, RouteIndices> alternativeRoutesIndices;

    @Nullable
    private final BannerInstructions bannerInstructions;

    @Nullable
    private final RouteLegProgress currentLegProgress;
    private final int currentRouteGeometryIndex;

    @NotNull
    private final RouteProgressState currentState;
    private final float distanceRemaining;
    private final float distanceTraveled;
    private final double durationRemaining;
    private final float fractionTraveled;

    /* JADX INFO: renamed from: inParkingAisle, reason: from kotlin metadata and from toString */
    private final boolean isParkingAisle;
    private final boolean inTunnel;

    @NotNull
    private final NavigationRoute navigationRoute;
    private final int remainingWaypoints;

    @Nullable
    private final String routeAlternativeId;
    private final boolean stale;

    @NotNull
    private final List<UpcomingRoadObject> upcomingRoadObjects;

    @Nullable
    private final List<Point> upcomingStepPoints;

    @Nullable
    private final VoiceInstructions voiceInstructions;

    public RouteProgress(@NotNull NavigationRoute navigationRoute, @Nullable BannerInstructions bannerInstructions, @Nullable VoiceInstructions voiceInstructions, @NotNull RouteProgressState currentState, @Nullable RouteLegProgress routeLegProgress, @Nullable List<Point> list, boolean z6, float f7, float f8, double d7, float f9, int i7, @NotNull List<UpcomingRoadObject> upcomingRoadObjects, boolean z7, @Nullable String str, int i8, boolean z8, @NotNull Map<String, RouteIndices> alternativeRoutesIndices) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        Intrinsics.j(currentState, "currentState");
        Intrinsics.j(upcomingRoadObjects, "upcomingRoadObjects");
        Intrinsics.j(alternativeRoutesIndices, "alternativeRoutesIndices");
        this.navigationRoute = navigationRoute;
        this.bannerInstructions = bannerInstructions;
        this.voiceInstructions = voiceInstructions;
        this.currentState = currentState;
        this.currentLegProgress = routeLegProgress;
        this.upcomingStepPoints = list;
        this.inTunnel = z6;
        this.distanceRemaining = f7;
        this.distanceTraveled = f8;
        this.durationRemaining = d7;
        this.fractionTraveled = f9;
        this.remainingWaypoints = i7;
        this.upcomingRoadObjects = upcomingRoadObjects;
        this.stale = z7;
        this.routeAlternativeId = str;
        this.currentRouteGeometryIndex = i8;
        this.isParkingAisle = z8;
        this.alternativeRoutesIndices = alternativeRoutesIndices;
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getInParkingAisle$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteProgress.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.trip.model.RouteProgress");
        }
        RouteProgress routeProgress = (RouteProgress) other;
        return Intrinsics.e(this.navigationRoute, routeProgress.navigationRoute) && Intrinsics.e(this.bannerInstructions, routeProgress.bannerInstructions) && Intrinsics.e(this.voiceInstructions, routeProgress.voiceInstructions) && this.currentState == routeProgress.currentState && Intrinsics.e(this.currentLegProgress, routeProgress.currentLegProgress) && Intrinsics.e(this.upcomingStepPoints, routeProgress.upcomingStepPoints) && this.inTunnel == routeProgress.inTunnel && this.distanceRemaining == routeProgress.distanceRemaining && this.distanceTraveled == routeProgress.distanceTraveled && this.durationRemaining == routeProgress.durationRemaining && this.fractionTraveled == routeProgress.fractionTraveled && this.remainingWaypoints == routeProgress.remainingWaypoints && Intrinsics.e(this.upcomingRoadObjects, routeProgress.upcomingRoadObjects) && this.stale == routeProgress.stale && Intrinsics.e(this.routeAlternativeId, routeProgress.routeAlternativeId) && this.currentRouteGeometryIndex == routeProgress.currentRouteGeometryIndex && this.isParkingAisle == routeProgress.isParkingAisle && Intrinsics.e(this.alternativeRoutesIndices, routeProgress.alternativeRoutesIndices);
    }

    @NotNull
    public final Map<String, RouteIndices> getAlternativeRoutesIndices$libnavigation_base_release() {
        return this.alternativeRoutesIndices;
    }

    @Nullable
    public final BannerInstructions getBannerInstructions() {
        return this.bannerInstructions;
    }

    @Nullable
    public final RouteLegProgress getCurrentLegProgress() {
        return this.currentLegProgress;
    }

    public final int getCurrentRouteGeometryIndex() {
        return this.currentRouteGeometryIndex;
    }

    @NotNull
    public final RouteProgressState getCurrentState() {
        return this.currentState;
    }

    public final float getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final float getDistanceTraveled() {
        return this.distanceTraveled;
    }

    public final double getDurationRemaining() {
        return this.durationRemaining;
    }

    public final float getFractionTraveled() {
        return this.fractionTraveled;
    }

    /* JADX INFO: renamed from: getInParkingAisle, reason: from getter */
    public final boolean getIsParkingAisle() {
        return this.isParkingAisle;
    }

    public final boolean getInTunnel() {
        return this.inTunnel;
    }

    @NotNull
    public final NavigationRoute getNavigationRoute() {
        return this.navigationRoute;
    }

    public final int getRemainingWaypoints() {
        return this.remainingWaypoints;
    }

    @NotNull
    public final DirectionsRoute getRoute() {
        return this.navigationRoute.getDirectionsRoute();
    }

    @Nullable
    public final String getRouteAlternativeId() {
        return this.routeAlternativeId;
    }

    public final boolean getStale() {
        return this.stale;
    }

    @NotNull
    public final List<UpcomingRoadObject> getUpcomingRoadObjects() {
        return this.upcomingRoadObjects;
    }

    @Nullable
    public final List<Point> getUpcomingStepPoints() {
        return this.upcomingStepPoints;
    }

    @Nullable
    public final VoiceInstructions getVoiceInstructions() {
        return this.voiceInstructions;
    }

    public int hashCode() {
        int iHashCode = this.navigationRoute.hashCode() * 31;
        BannerInstructions bannerInstructions = this.bannerInstructions;
        int iHashCode2 = (iHashCode + (bannerInstructions != null ? bannerInstructions.hashCode() : 0)) * 31;
        VoiceInstructions voiceInstructions = this.voiceInstructions;
        int iHashCode3 = (((iHashCode2 + (voiceInstructions != null ? voiceInstructions.hashCode() : 0)) * 31) + this.currentState.hashCode()) * 31;
        RouteLegProgress routeLegProgress = this.currentLegProgress;
        int iHashCode4 = (iHashCode3 + (routeLegProgress != null ? routeLegProgress.hashCode() : 0)) * 31;
        List<Point> list = this.upcomingStepPoints;
        int iHashCode5 = (((((((((((((((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.inTunnel)) * 31) + Float.hashCode(this.distanceRemaining)) * 31) + Float.hashCode(this.distanceTraveled)) * 31) + Double.hashCode(this.durationRemaining)) * 31) + Float.hashCode(this.fractionTraveled)) * 31) + this.remainingWaypoints) * 31) + this.upcomingRoadObjects.hashCode()) * 31) + Boolean.hashCode(this.stale)) * 31;
        String str = this.routeAlternativeId;
        return ((((((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.currentRouteGeometryIndex)) * 31) + Boolean.hashCode(this.isParkingAisle)) * 31) + this.alternativeRoutesIndices.hashCode();
    }

    @NotNull
    public String toString() {
        return "RouteProgress(navigationRoute=" + this.navigationRoute + ", currentState=" + this.currentState + ", inTunnel=" + this.inTunnel + ", distanceRemaining=" + this.distanceRemaining + ", distanceTraveled=" + this.distanceTraveled + ", durationRemaining=" + this.durationRemaining + ", fractionTraveled=" + this.fractionTraveled + ", stale=" + this.stale + ", routeAlternativeId=" + ((Object) this.routeAlternativeId) + ", currentRouteGeometryIndex=" + this.currentRouteGeometryIndex + ", currentLegProgress=" + this.currentLegProgress + ", bannerInstructions=" + this.bannerInstructions + ", voiceInstructions=" + this.voiceInstructions + ", upcomingStepPoints=" + this.upcomingStepPoints + ", remainingWaypoints=" + this.remainingWaypoints + ", upcomingRoadObjects=" + this.upcomingRoadObjects + "isParkingAisle=" + this.isParkingAisle + "alternativeRoutesIndices=" + this.alternativeRoutesIndices + ')';
    }
}
