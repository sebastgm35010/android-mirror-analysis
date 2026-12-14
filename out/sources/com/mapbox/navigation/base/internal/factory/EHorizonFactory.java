package com.mapbox.navigation.base.internal.factory;

import com.mapbox.navigation.base.trip.model.eh.EHorizonEdgeMetadata;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPath;
import com.mapbox.navigation.base.trip.model.eh.EHorizonGraphPosition;
import com.mapbox.navigation.base.trip.model.eh.EHorizonMapperKt;
import com.mapbox.navigation.base.trip.model.eh.EHorizonPosition;
import com.mapbox.navigation.base.trip.model.roadobject.EHorizonObjectEdgeLocation;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEnterExitInfo;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPassInfo;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import com.mapbox.navigator.EdgeMetadata;
import com.mapbox.navigator.ElectronicHorizonPosition;
import com.mapbox.navigator.GraphPath;
import com.mapbox.navigator.GraphPosition;
import com.mapbox.navigator.MatchableGeometry;
import com.mapbox.navigator.MatchableOpenLr;
import com.mapbox.navigator.MatchablePoint;
import com.mapbox.navigator.RoadObjectDistance;
import com.mapbox.navigator.RoadObjectEdgeLocation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001cJ\u0012\u0010\u001d\u001a\u00060\u001ej\u0002`\u001f2\u0006\u0010 \u001a\u00020!J\u0012\u0010\"\u001a\u00060#j\u0002`$2\u0006\u0010%\u001a\u00020&J\u0012\u0010'\u001a\u00060(j\u0002`)2\u0006\u0010*\u001a\u00020+J\u0012\u0010,\u001a\u00060-j\u0002`.2\u0006\u0010/\u001a\u000200¨\u00061"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/EHorizonFactory;", "", "()V", "buildEHorizonEdgeMetadata", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdgeMetadata;", "edgeMetadata", "Lcom/mapbox/navigator/EdgeMetadata;", "buildEHorizonPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "position", "Lcom/mapbox/navigator/ElectronicHorizonPosition;", "buildNativeGraphPath", "Lcom/mapbox/navigator/GraphPath;", "graphPath", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "buildNativeGraphPosition", "Lcom/mapbox/navigator/GraphPosition;", "graphPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "buildNativeMatchableGeometry", "Lcom/mapbox/navigator/MatchableGeometry;", "matchable", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableGeometry;", "buildNativeMatchableOpenLr", "Lcom/mapbox/navigator/MatchableOpenLr;", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableOpenLr;", "buildNativeMatchablePoint", "Lcom/mapbox/navigator/MatchablePoint;", "Lcom/mapbox/navigation/base/trip/model/eh/MatchablePoint;", "buildRoadObjectDistance", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectDistanceInfo;", "distance", "Lcom/mapbox/navigator/RoadObjectDistance;", "buildRoadObjectEdgeLocation", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEdgeLocation;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectEdgeLocation;", "edgeLocation", "Lcom/mapbox/navigator/RoadObjectEdgeLocation;", "buildRoadObjectEnterExitInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEnterExitInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectEnterExitInfo;", "enterExitInfo", "Lcom/mapbox/navigator/RoadObjectEnterExitInfo;", "buildRoadObjectPassInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPassInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectPassInfo;", "passInfo", "Lcom/mapbox/navigator/RoadObjectPassInfo;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonFactory {

    @NotNull
    public static final EHorizonFactory INSTANCE = new EHorizonFactory();

    private EHorizonFactory() {
    }

    @NotNull
    public final EHorizonEdgeMetadata buildEHorizonEdgeMetadata(@NotNull EdgeMetadata edgeMetadata) {
        Intrinsics.j(edgeMetadata, "edgeMetadata");
        return EHorizonMapperKt.mapToEHorizonEdgeMetadata(edgeMetadata);
    }

    @NotNull
    public final EHorizonPosition buildEHorizonPosition(@NotNull ElectronicHorizonPosition position) {
        Intrinsics.j(position, "position");
        return EHorizonMapperKt.mapToEHorizonPosition(position);
    }

    @NotNull
    public final GraphPath buildNativeGraphPath(@NotNull EHorizonGraphPath graphPath) {
        Intrinsics.j(graphPath, "graphPath");
        return EHorizonMapperKt.mapToNativeGraphPath(graphPath);
    }

    @NotNull
    public final GraphPosition buildNativeGraphPosition(@NotNull EHorizonGraphPosition graphPosition) {
        Intrinsics.j(graphPosition, "graphPosition");
        return EHorizonMapperKt.mapToNativeGraphPosition(graphPosition);
    }

    @NotNull
    public final MatchableGeometry buildNativeMatchableGeometry(@NotNull com.mapbox.navigation.base.trip.model.eh.MatchableGeometry matchable) {
        Intrinsics.j(matchable, "matchable");
        return EHorizonMapperKt.mapToNativeMatchableGeometry(matchable);
    }

    @NotNull
    public final MatchableOpenLr buildNativeMatchableOpenLr(@NotNull com.mapbox.navigation.base.trip.model.eh.MatchableOpenLr matchable) {
        Intrinsics.j(matchable, "matchable");
        return EHorizonMapperKt.mapToNativeMatchableOpenLr(matchable);
    }

    @NotNull
    public final MatchablePoint buildNativeMatchablePoint(@NotNull com.mapbox.navigation.base.trip.model.eh.MatchablePoint matchable) {
        Intrinsics.j(matchable, "matchable");
        return EHorizonMapperKt.mapToNativeMatchablePoint(matchable);
    }

    @NotNull
    public final RoadObjectDistanceInfo buildRoadObjectDistance(@NotNull RoadObjectDistance distance) {
        Intrinsics.j(distance, "distance");
        return EHorizonMapperKt.mapToRoadObjectDistance(distance);
    }

    @NotNull
    public final EHorizonObjectEdgeLocation buildRoadObjectEdgeLocation(@NotNull RoadObjectEdgeLocation edgeLocation) {
        Intrinsics.j(edgeLocation, "edgeLocation");
        return EHorizonMapperKt.mapToRoadObjectEdgeLocation(edgeLocation);
    }

    @NotNull
    public final RoadObjectEnterExitInfo buildRoadObjectEnterExitInfo(@NotNull com.mapbox.navigator.RoadObjectEnterExitInfo enterExitInfo) {
        Intrinsics.j(enterExitInfo, "enterExitInfo");
        return EHorizonMapperKt.mapToRoadObjectEnterExitInfo(enterExitInfo);
    }

    @NotNull
    public final RoadObjectPassInfo buildRoadObjectPassInfo(@NotNull com.mapbox.navigator.RoadObjectPassInfo passInfo) {
        Intrinsics.j(passInfo, "passInfo");
        return EHorizonMapperKt.mapToRoadObjectPassInfo(passInfo);
    }
}
