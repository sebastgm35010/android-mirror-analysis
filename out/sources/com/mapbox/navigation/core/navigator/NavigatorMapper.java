package com.mapbox.navigation.core.navigator;

import android.location.Location;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.LegStep;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.SpeedLimit;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.factory.RouteIndicesFactory;
import com.mapbox.navigation.base.internal.factory.RouteLegProgressFactory;
import com.mapbox.navigation.base.internal.factory.RouteProgressFactory;
import com.mapbox.navigation.base.internal.factory.RouteStepProgressFactory;
import com.mapbox.navigation.base.internal.factory.SpeedLimitInfoFactory;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.base.route.LegWaypoint;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.speed.model.SpeedLimitInfo;
import com.mapbox.navigation.base.speed.model.SpeedUnit;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import com.mapbox.navigation.base.utils.DecodeUtils;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.navigator.internal.TripStatus;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.ActiveGuidanceInfo;
import com.mapbox.navigator.BannerInstruction;
import com.mapbox.navigator.MapMatch;
import com.mapbox.navigator.NavigationStatus;
import com.mapbox.navigator.RouteIndices;
import com.mapbox.navigator.RouteState;
import com.mapbox.navigator.SpeedLimitSign;
import com.mapbox.navigator.SpeedLimitUnit;
import com.mapbox.navigator.VoiceInstruction;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002\u001a]\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0002\u0010\u001b\u001a\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0002\u0010\u001e\u001a\f\u0010\u001f\u001a\u00020 *\u00020!H\u0000\u001a\u0018\u0010\"\u001a\u0004\u0018\u00010\u0012*\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\rH\u0000\u001a*\u0010$\u001a\u00020%*\u00020&2\u0006\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010*\u001a\u00020+H\u0000\u001aY\u0010,\u001a\u0004\u0018\u00010\u000b*\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0002\u0010-\u001a\u0016\u0010.\u001a\u00020&*\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0000\u001a\u000e\u0010/\u001a\u0004\u0018\u00010\u0015*\u000200H\u0000\u001a\u000e\u00101\u001a\u0004\u0018\u000102*\u00020\u000fH\u0000\u001a\f\u00103\u001a\u000204*\u00020\u000fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"LOG_CATEGORY", "", "ONE_INDEX", "", "ONE_SECOND_IN_MILLISECONDS", "", "convertSign", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitSign;", "nativeSign", "Lcom/mapbox/navigator/SpeedLimitSign;", "getRouteProgressFrom", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", PlaceTypes.ROUTE, "Lcom/mapbox/navigation/base/route/NavigationRoute;", "status", "Lcom/mapbox/navigator/NavigationStatus;", "remainingWaypoints", "bannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "instructionIndex", "lastVoiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "upcomingRoadObjects", "", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "currentLegDestination", "Lcom/mapbox/navigation/base/route/LegWaypoint;", "(Lcom/mapbox/navigation/base/route/NavigationRoute;Lcom/mapbox/navigator/NavigationStatus;ILcom/mapbox/api/directions/v5/models/BannerInstructions;Ljava/lang/Integer;Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Ljava/util/List;Lcom/mapbox/navigation/base/route/LegWaypoint;)Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "mphToKmph", SpeedLimit.MPH, "(Ljava/lang/Integer;)Ljava/lang/Integer;", "convertState", "Lcom/mapbox/navigation/base/trip/model/RouteProgressState;", "Lcom/mapbox/navigator/RouteState;", "getCurrentBannerInstructions", "currentRoute", "getLocationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "Lcom/mapbox/navigation/navigator/internal/TripStatus;", "enhancedLocation", "Landroid/location/Location;", "keyPoints", "road", "Lcom/mapbox/navigation/base/road/model/Road;", "getRouteProgress", "(Lcom/mapbox/navigator/NavigationStatus;Lcom/mapbox/navigation/base/route/NavigationRoute;ILcom/mapbox/api/directions/v5/models/BannerInstructions;Ljava/lang/Integer;Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Ljava/util/List;Lcom/mapbox/navigation/base/route/LegWaypoint;)Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "getTripStatusFrom", "mapToDirectionsApi", "Lcom/mapbox/navigator/VoiceInstruction;", "prepareSpeedLimit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "prepareSpeedLimitInfo", "Lcom/mapbox/navigation/base/speed/model/SpeedLimitInfo;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = NavigatorMapper.LOG_CATEGORY)
public final class NavigatorMapper {

    @NotNull
    private static final String LOG_CATEGORY = "NavigatorMapper";
    private static final int ONE_INDEX = 1;
    private static final double ONE_SECOND_IN_MILLISECONDS = 1000.0d;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[RouteState.values().length];
            iArr[RouteState.INVALID.ordinal()] = 1;
            iArr[RouteState.INITIALIZED.ordinal()] = 2;
            iArr[RouteState.TRACKING.ordinal()] = 3;
            iArr[RouteState.COMPLETE.ordinal()] = 4;
            iArr[RouteState.OFF_ROUTE.ordinal()] = 5;
            iArr[RouteState.UNCERTAIN.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SpeedLimitUnit.values().length];
            iArr2[SpeedLimitUnit.KILOMETRES_PER_HOUR.ordinal()] = 1;
            iArr2[SpeedLimitUnit.MILES_PER_HOUR.ordinal()] = 2;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.mapbox.navigation.base.speed.model.SpeedLimitUnit.values().length];
            iArr3[com.mapbox.navigation.base.speed.model.SpeedLimitUnit.KILOMETRES_PER_HOUR.ordinal()] = 1;
            iArr3[com.mapbox.navigation.base.speed.model.SpeedLimitUnit.MILES_PER_HOUR.ordinal()] = 2;
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[SpeedLimitSign.values().length];
            iArr4[SpeedLimitSign.MUTCD.ordinal()] = 1;
            iArr4[SpeedLimitSign.VIENNA.ordinal()] = 2;
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private static final com.mapbox.navigation.base.speed.model.SpeedLimitSign convertSign(SpeedLimitSign speedLimitSign) {
        int i7 = WhenMappings.$EnumSwitchMapping$3[speedLimitSign.ordinal()];
        if (i7 == 1) {
            return com.mapbox.navigation.base.speed.model.SpeedLimitSign.MUTCD;
        }
        if (i7 == 2) {
            return com.mapbox.navigation.base.speed.model.SpeedLimitSign.VIENNA;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final RouteProgressState convertState(@NotNull RouteState routeState) {
        Intrinsics.j(routeState, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[routeState.ordinal()]) {
            case 1:
                throw new IllegalArgumentException("invalid route progress state not supported");
            case 2:
                return RouteProgressState.INITIALIZED;
            case 3:
                return RouteProgressState.TRACKING;
            case 4:
                return RouteProgressState.COMPLETE;
            case 5:
                return RouteProgressState.OFF_ROUTE;
            case 6:
                return RouteProgressState.UNCERTAIN;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Nullable
    public static final BannerInstructions getCurrentBannerInstructions(@NotNull NavigationStatus navigationStatus, @Nullable NavigationRoute navigationRoute) {
        List<RouteLeg> listLegs;
        Intrinsics.j(navigationStatus, "<this>");
        BannerInstruction bannerInstruction = navigationStatus.getBannerInstruction();
        if (navigationRoute == null || bannerInstruction == null || (listLegs = navigationRoute.getDirectionsRoute().legs()) == null) {
            return null;
        }
        if (listLegs.size() <= 0) {
            LoggerProviderKt.logW("Legs cannot be null or empty", LOG_CATEGORY);
            return null;
        }
        List<LegStep> listSteps = listLegs.get(navigationStatus.getLegIndex()).steps();
        if (listSteps == null) {
            return null;
        }
        if (listSteps.size() <= 0) {
            LoggerProviderKt.logW("Steps cannot be null or empty", LOG_CATEGORY);
            return null;
        }
        List<BannerInstructions> listBannerInstructions = listSteps.get(navigationStatus.getStepIndex()).bannerInstructions();
        if (listBannerInstructions == null) {
            return null;
        }
        return listBannerInstructions.get(bannerInstruction.getIndex()).toBuilder().distanceAlongGeometry(bannerInstruction.getRemainingStepDistance()).build();
    }

    @NotNull
    public static final LocationMatcherResult getLocationMatcherResult(@NotNull TripStatus tripStatus, @NotNull Location enhancedLocation, @NotNull List<? extends Location> keyPoints, @NotNull Road road) {
        Intrinsics.j(tripStatus, "<this>");
        Intrinsics.j(enhancedLocation, "enhancedLocation");
        Intrinsics.j(keyPoints, "keyPoints");
        Intrinsics.j(road, "road");
        boolean z6 = ((double) tripStatus.getNavigationStatus().getOffRoadProba()) > 0.5d;
        float offRoadProba = tripStatus.getNavigationStatus().getOffRoadProba();
        boolean isTeleport = tripStatus.getNavigationStatus().getMapMatcherOutput().getIsTeleport();
        com.mapbox.navigation.base.speed.model.SpeedLimit speedLimitPrepareSpeedLimit = prepareSpeedLimit(tripStatus.getNavigationStatus());
        SpeedLimitInfo speedLimitInfoPrepareSpeedLimitInfo = prepareSpeedLimitInfo(tripStatus.getNavigationStatus());
        List<MapMatch> matches = tripStatus.getNavigationStatus().getMapMatcherOutput().getMatches();
        Intrinsics.i(matches, "navigationStatus.mapMatcherOutput.matches");
        MapMatch mapMatch = (MapMatch) CollectionsKt___CollectionsKt.i0(matches);
        return new LocationMatcherResult(enhancedLocation, keyPoints, z6, offRoadProba, isTeleport, speedLimitPrepareSpeedLimit, speedLimitInfoPrepareSpeedLimitInfo, mapMatch == null ? 0.0f : mapMatch.getProba(), tripStatus.getNavigationStatus().getLayer(), road, tripStatus.getNavigationStatus().getIsFallback(), tripStatus.getNavigationStatus().getInTunnel());
    }

    private static final RouteProgress getRouteProgress(NavigationStatus navigationStatus, NavigationRoute navigationRoute, int i7, BannerInstructions bannerInstructions, Integer num, VoiceInstructions voiceInstructions, List<UpcomingRoadObject> list, LegWaypoint legWaypoint) {
        RouteProgressState routeProgressState;
        LegStep legStep;
        List<Point> list2;
        float f7;
        float f8;
        float f9;
        double d7;
        RouteLeg routeLeg;
        float f10;
        float f11;
        double d8;
        float f12;
        LegStep legStep2;
        List<Point> list3;
        float f13;
        float f14;
        double d9;
        float f15;
        VoiceInstructions voiceInstructionsMapToDirectionsApi;
        float distanceTraveled;
        RouteLeg routeLeg2;
        float f16;
        double d10;
        float fractionTraveled;
        float fractionTraveled2;
        float remainingDistance;
        double remainingDuration;
        float f17;
        LegStep legStep3;
        List<Point> list4;
        float f18;
        float distanceTraveled2;
        List<Point> list5;
        double d11;
        float f19;
        RouteProgressState routeProgressStateConvertState;
        LegStep legStep4;
        List<Point> list6;
        float fractionTraveled3;
        LegStep legStep5;
        List<Point> listStepGeometryToPoints;
        List<Point> listStepGeometryToPoints2;
        if (navigationStatus.getRouteState() == RouteState.INVALID) {
            return null;
        }
        int stepIndex = navigationStatus.getStepIndex() + 1;
        RouteProgressState routeProgressState2 = RouteProgressState.INITIALIZED;
        List<RouteLeg> listLegs = navigationRoute.getDirectionsRoute().legs();
        ActiveGuidanceInfo activeGuidanceInfo = navigationStatus.getActiveGuidanceInfo();
        if (listLegs == null || activeGuidanceInfo == null) {
            routeProgressState = routeProgressState2;
            legStep = null;
            list2 = null;
            f7 = 0.0f;
            f8 = 0.0f;
            f9 = 0.0f;
            d7 = 0.0d;
            routeLeg = null;
            f10 = 0.0f;
            f11 = 0.0f;
            d8 = 0.0d;
            f12 = 0.0f;
            legStep2 = null;
            list3 = null;
            f13 = 0.0f;
            f14 = 0.0f;
            d9 = 0.0d;
            f15 = 0.0f;
        } else {
            if (navigationStatus.getLegIndex() < listLegs.size()) {
                RouteLeg routeLeg3 = listLegs.get(navigationStatus.getLegIndex());
                float distanceTraveled3 = (float) activeGuidanceInfo.getLegProgress().getDistanceTraveled();
                fractionTraveled2 = (float) activeGuidanceInfo.getLegProgress().getFractionTraveled();
                remainingDistance = (float) activeGuidanceInfo.getLegProgress().getRemainingDistance();
                remainingDuration = activeGuidanceInfo.getLegProgress().getRemainingDuration() / 1000.0d;
                distanceTraveled = (float) activeGuidanceInfo.getRouteProgress().getDistanceTraveled();
                float remainingDistance2 = (float) activeGuidanceInfo.getRouteProgress().getRemainingDistance();
                double remainingDuration2 = activeGuidanceInfo.getRouteProgress().getRemainingDuration() / 1000.0d;
                f17 = distanceTraveled3;
                fractionTraveled = (float) activeGuidanceInfo.getRouteProgress().getFractionTraveled();
                d10 = remainingDuration2;
                f16 = remainingDistance2;
                routeLeg2 = routeLeg3;
            } else {
                distanceTraveled = 0.0f;
                routeLeg2 = null;
                f16 = 0.0f;
                d10 = 0.0d;
                fractionTraveled = 0.0f;
                fractionTraveled2 = 0.0f;
                remainingDistance = 0.0f;
                remainingDuration = 0.0d;
                f17 = 0.0f;
            }
            RouteLeg routeLeg4 = routeLeg2;
            List<LegStep> listSteps = routeLeg4 == null ? null : routeLeg4.steps();
            if (listSteps != null) {
                if (navigationStatus.getStepIndex() < listSteps.size()) {
                    LegStep legStep6 = listSteps.get(navigationStatus.getStepIndex());
                    LegStep legStep7 = legStep6;
                    if (legStep7.geometry() == null) {
                        listStepGeometryToPoints2 = null;
                    } else {
                        DirectionsRoute directionsRoute = navigationRoute.getDirectionsRoute();
                        Intrinsics.i(legStep7, "legStep");
                        listStepGeometryToPoints2 = DecodeUtils.stepGeometryToPoints(directionsRoute, legStep7);
                    }
                    RouteState routeState = navigationStatus.getRouteState();
                    Intrinsics.i(routeState, "routeState");
                    routeProgressStateConvertState = convertState(routeState);
                    Unit unit = Unit.f48771a;
                    list6 = listStepGeometryToPoints2;
                    distanceTraveled2 = (float) activeGuidanceInfo.getStepProgress().getDistanceTraveled();
                    fractionTraveled3 = (float) activeGuidanceInfo.getStepProgress().getFractionTraveled();
                    legStep4 = legStep6;
                } else {
                    routeProgressStateConvertState = routeProgressState2;
                    legStep4 = null;
                    distanceTraveled2 = 0.0f;
                    list6 = null;
                    fractionTraveled3 = 0.0f;
                }
                if (stepIndex < listSteps.size()) {
                    LegStep upcomingStep = listSteps.get(stepIndex);
                    if (upcomingStep.geometry() == null) {
                        legStep5 = upcomingStep;
                    } else {
                        DirectionsRoute directionsRoute2 = navigationRoute.getDirectionsRoute();
                        Intrinsics.i(upcomingStep, "upcomingStep");
                        listStepGeometryToPoints = DecodeUtils.stepGeometryToPoints(directionsRoute2, upcomingStep);
                        legStep5 = upcomingStep;
                    }
                    LegStep legStep8 = legStep4;
                    float remainingDistance3 = (float) activeGuidanceInfo.getStepProgress().getRemainingDistance();
                    double remainingDuration3 = activeGuidanceInfo.getStepProgress().getRemainingDuration() / 1000.0d;
                    legStep3 = legStep5;
                    routeProgressState2 = routeProgressStateConvertState;
                    legStep = legStep8;
                    f18 = fractionTraveled3;
                    f19 = remainingDistance3;
                    list4 = listStepGeometryToPoints;
                    list5 = list6;
                    d11 = remainingDuration3;
                } else {
                    legStep5 = null;
                }
                listStepGeometryToPoints = null;
                LegStep legStep9 = legStep4;
                float remainingDistance4 = (float) activeGuidanceInfo.getStepProgress().getRemainingDistance();
                double remainingDuration4 = activeGuidanceInfo.getStepProgress().getRemainingDuration() / 1000.0d;
                legStep3 = legStep5;
                routeProgressState2 = routeProgressStateConvertState;
                legStep = legStep9;
                f18 = fractionTraveled3;
                f19 = remainingDistance4;
                list4 = listStepGeometryToPoints;
                list5 = list6;
                d11 = remainingDuration4;
            } else {
                distanceTraveled = distanceTraveled;
                legStep3 = null;
                legStep = null;
                list4 = null;
                f18 = 0.0f;
                distanceTraveled2 = 0.0f;
                list5 = null;
                d11 = 0.0d;
                f19 = 0.0f;
            }
            legStep2 = legStep3;
            routeProgressState = routeProgressState2;
            list3 = list4;
            f13 = f16;
            d9 = d10;
            f15 = fractionTraveled;
            d8 = remainingDuration;
            list2 = list5;
            f14 = distanceTraveled;
            routeLeg = routeLeg2;
            f12 = fractionTraveled2;
            f7 = f19;
            f10 = f17;
            f11 = remainingDistance;
            d7 = d11;
            float f20 = distanceTraveled2;
            f9 = f18;
            f8 = f20;
        }
        RouteLegProgress routeLegProgressBuildRouteLegProgressObject = RouteLegProgressFactory.INSTANCE.buildRouteLegProgressObject(navigationStatus.getLegIndex(), routeLeg, f10, f11, d8, f12, RouteStepProgressFactory.INSTANCE.buildRouteStepProgressObject(navigationStatus.getStepIndex(), navigationStatus.getIntersectionIndex(), num, legStep, list2, f7, f8, f9, d7), legStep2, navigationStatus.getShapeIndex(), legWaypoint);
        List<RouteIndices> alternativeRouteIndices = navigationStatus.getAlternativeRouteIndices();
        Intrinsics.i(alternativeRouteIndices, "alternativeRouteIndices");
        List<RouteIndices> list7 = alternativeRouteIndices;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(list7, 10)), 16));
        for (RouteIndices routeIndices : list7) {
            Pair pairA = TuplesKt.a(routeIndices.getRouteId(), RouteIndicesFactory.INSTANCE.buildRouteIndices(routeIndices.getLegIndex(), routeIndices.getStepIndex(), routeIndices.getGeometryIndex(), routeIndices.getShapeIndex(), routeIndices.getIntersectionIndex()));
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        RouteProgressFactory routeProgressFactory = RouteProgressFactory.INSTANCE;
        VoiceInstruction voiceInstruction = navigationStatus.getVoiceInstruction();
        return routeProgressFactory.buildRouteProgressObject(navigationRoute, bannerInstructions, (voiceInstruction == null || (voiceInstructionsMapToDirectionsApi = mapToDirectionsApi(voiceInstruction)) == null) ? voiceInstructions : voiceInstructionsMapToDirectionsApi, routeProgressState, routeLegProgressBuildRouteLegProgressObject, list3, navigationStatus.getInTunnel(), f13, f14, d9, f15, i7, list, navigationStatus.getStale(), navigationStatus.getLocatedAlternativeRouteId(), navigationStatus.getGeometryIndex(), navigationStatus.getInParkingAisle(), linkedHashMap);
    }

    @Nullable
    public static final RouteProgress getRouteProgressFrom(@NotNull NavigationRoute route, @NotNull NavigationStatus status, int i7, @Nullable BannerInstructions bannerInstructions, @Nullable Integer num, @Nullable VoiceInstructions voiceInstructions, @NotNull List<UpcomingRoadObject> upcomingRoadObjects, @Nullable LegWaypoint legWaypoint) {
        Intrinsics.j(route, "route");
        Intrinsics.j(status, "status");
        Intrinsics.j(upcomingRoadObjects, "upcomingRoadObjects");
        return getRouteProgress(status, route, i7, bannerInstructions, num, voiceInstructions, upcomingRoadObjects, legWaypoint);
    }

    @NotNull
    public static final TripStatus getTripStatusFrom(@NotNull NavigationStatus navigationStatus, @Nullable NavigationRoute navigationRoute) {
        Intrinsics.j(navigationStatus, "<this>");
        return new TripStatus(navigationRoute, navigationStatus);
    }

    @Nullable
    public static final VoiceInstructions mapToDirectionsApi(@NotNull VoiceInstruction voiceInstruction) {
        Intrinsics.j(voiceInstruction, "<this>");
        return VoiceInstructions.builder().announcement(voiceInstruction.getAnnouncement()).distanceAlongGeometry(Double.valueOf(voiceInstruction.getRemainingStepDistance())).ssmlAnnouncement(voiceInstruction.getSsmlAnnouncement()).build();
    }

    private static final Integer mphToKmph(Integer num) {
        if (num == null) {
            return null;
        }
        return Integer.valueOf(c.b(((double) num.intValue()) * 1.60934d));
    }

    @Nullable
    public static final com.mapbox.navigation.base.speed.model.SpeedLimit prepareSpeedLimit(@NotNull NavigationStatus navigationStatus) {
        Integer speed;
        Intrinsics.j(navigationStatus, "<this>");
        com.mapbox.navigator.SpeedLimit speedLimit = navigationStatus.getSpeedLimit();
        if (speedLimit == null) {
            return null;
        }
        com.mapbox.navigation.base.speed.model.SpeedLimitUnit speedLimitUnit = WhenMappings.$EnumSwitchMapping$1[speedLimit.getLocaleUnit().ordinal()] == 1 ? com.mapbox.navigation.base.speed.model.SpeedLimitUnit.KILOMETRES_PER_HOUR : com.mapbox.navigation.base.speed.model.SpeedLimitUnit.MILES_PER_HOUR;
        SpeedLimitSign localeSign = speedLimit.getLocaleSign();
        Intrinsics.i(localeSign, "limit.localeSign");
        com.mapbox.navigation.base.speed.model.SpeedLimitSign speedLimitSignConvertSign = convertSign(localeSign);
        int i7 = WhenMappings.$EnumSwitchMapping$2[speedLimitUnit.ordinal()];
        if (i7 == 1) {
            speed = speedLimit.getSpeed();
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            speed = mphToKmph(speedLimit.getSpeed());
        }
        return new com.mapbox.navigation.base.speed.model.SpeedLimit(speed, speedLimitUnit, speedLimitSignConvertSign);
    }

    @NotNull
    public static final SpeedLimitInfo prepareSpeedLimitInfo(@NotNull NavigationStatus navigationStatus) {
        SpeedUnit speedUnit;
        Intrinsics.j(navigationStatus, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$1[navigationStatus.getSpeedLimit().getLocaleUnit().ordinal()];
        if (i7 == 1) {
            speedUnit = SpeedUnit.KILOMETERS_PER_HOUR;
        } else {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            speedUnit = SpeedUnit.MILES_PER_HOUR;
        }
        SpeedLimitSign localeSign = navigationStatus.getSpeedLimit().getLocaleSign();
        Intrinsics.i(localeSign, "speedLimit.localeSign");
        return SpeedLimitInfoFactory.INSTANCE.createSpeedLimitInfo(navigationStatus.getSpeedLimit().getSpeed(), speedUnit, convertSign(localeSign));
    }
}
