package com.mapbox.navigation.base.trip.model.eh;

import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.extensions.ShieldExtensions;
import com.mapbox.navigation.base.road.model.RoadComponent;
import com.mapbox.navigation.base.trip.model.roadobject.EHorizonObjectEdgeLocation;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectEnterExitInfo;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPassInfo;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectPosition;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.GantryDistanceInfo;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.Gate;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.PointDistanceInfo;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import com.mapbox.navigation.base.trip.model.roadobject.location.GantryLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.OpenLRLineLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.OpenLRPointLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.PointLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.PolygonLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.PolylineLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.RoadObjectLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.RouteAlertLocation;
import com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphLocation;
import com.mapbox.navigator.EdgeMetadata;
import com.mapbox.navigator.ElectronicHorizon;
import com.mapbox.navigator.ElectronicHorizonEdge;
import com.mapbox.navigator.ElectronicHorizonPosition;
import com.mapbox.navigator.ElectronicHorizonResultType;
import com.mapbox.navigator.FunctionalRoadClass;
import com.mapbox.navigator.GraphPath;
import com.mapbox.navigator.GraphPosition;
import com.mapbox.navigator.LineDistanceInfo;
import com.mapbox.navigator.MatchedRoadObjectLocation;
import com.mapbox.navigator.PolygonDistanceInfo;
import com.mapbox.navigator.Position;
import com.mapbox.navigator.RoadName;
import com.mapbox.navigator.RoadObjectDistance;
import com.mapbox.navigator.RoadObjectEdgeLocation;
import com.mapbox.navigator.RoadObjectProvider;
import com.mapbox.navigator.RoadObjectType;
import com.mapbox.navigator.SubGraphDistanceInfo;
import com.mapbox.navigator.SubgraphEdge;
import com.mapbox.navigator.match.openlr.OpenLR;
import com.mapbox.navigator.match.openlr.Orientation;
import com.mapbox.navigator.match.openlr.SideOfRoad;
import com.mapbox.navigator.match.openlr.Standard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ò\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0002\u001a\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0001H\u0002\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0002\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000eH\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0002\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0002\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0000\u001a\f\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0002\u001a\f\u0010\u001b\u001a\u00020\u001c*\u00020\u001dH\u0002\u001a\f\u0010\u001e\u001a\u00020\u0006*\u00020\bH\u0002\u001a\f\u0010\u001f\u001a\u00020\u0011*\u00020\u0010H\u0000\u001a\f\u0010 \u001a\u00020\u0014*\u00020\u0013H\u0000\u001a\u0010\u0010!\u001a\u00020\"*\u00060#j\u0002`$H\u0000\u001a\u0010\u0010%\u001a\u00020&*\u00060'j\u0002`(H\u0000\u001a\u0010\u0010)\u001a\u00020**\u00060+j\u0002`,H\u0000\u001a\f\u0010-\u001a\u00020.*\u00020\u0019H\u0000\u001a\f\u0010/\u001a\u000200*\u000201H\u0000\u001a\f\u00102\u001a\u00020\u0019*\u000203H\u0002\u001a\f\u00104\u001a\u00020\u0002*\u00020\u0004H\u0002\u001a\u0010\u00105\u001a\u000606j\u0002`7*\u000208H\u0000\u001a \u00109\u001a\u000606j\u0002`7*\u00020:2\u0006\u0010;\u001a\u00020\u00192\u0006\u0010<\u001a\u000200H\u0000\u001a\u0010\u0010=\u001a\u00060>j\u0002`?*\u00020@H\u0000\u001a\u0010\u0010A\u001a\u00060Bj\u0002`C*\u00020DH\u0000\u001a\f\u0010E\u001a\u00020F*\u00020GH\u0000\u001a\u0010\u0010H\u001a\u00060Ij\u0002`J*\u00020KH\u0000\u001a\f\u0010L\u001a\u00020M*\u00020NH\u0000\u001a\u0018\u0010O\u001a\b\u0012\u0004\u0012\u00020M0\u0001*\b\u0012\u0004\u0012\u00020N0\u0001H\u0000\u001a\f\u0010P\u001a\u00020\u0019*\u00020QH\u0000\u001a\f\u0010R\u001a\u000200*\u00020SH\u0000\u001a\f\u0010T\u001a\u00020\u0019*\u00020UH\u0002\u001a\f\u0010V\u001a\u000200*\u00020WH\u0000\u001a\u0010\u0010X\u001a\u00060Yj\u0002`Z*\u00020[H\u0000\u001a(\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020^\u0012\b\u0012\u00060Yj\u0002`Z0]*\u000e\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020[0]H\u0000*\f\b\u0000\u0010_\"\u00020#2\u00020#*\f\b\u0000\u0010`\"\u00020'2\u00020'*\f\b\u0000\u0010a\"\u00020+2\u00020+*\f\b\u0000\u0010b\"\u00020c2\u00020c*\f\b\u0000\u0010d\"\u00020e2\u00020e*\f\b\u0000\u0010f\"\u0002062\u000206*\f\b\u0000\u0010g\"\u00020>2\u00020>*\f\b\u0000\u0010h\"\u00020B2\u00020B*\f\b\u0000\u0010i\"\u00020I2\u00020I*\f\b\u0000\u0010j\"\u00020k2\u00020k*\f\b\u0002\u0010l\"\u00020m2\u00020m*\f\b\u0000\u0010n\"\u00020o2\u00020o*\f\b\u0000\u0010p\"\u00020Y2\u00020Y¨\u0006q"}, d2 = {"mapNames", "", "Lcom/mapbox/navigation/base/road/model/RoadComponent;", "names", "Lcom/mapbox/navigator/RoadName;", "mapToGates", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/Gate;", "gates", "Lcom/mapbox/navigator/Gate;", "mapToEHorizon", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizon;", "Lcom/mapbox/navigator/ElectronicHorizon;", "mapToEHorizonEdgeMetadata", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdgeMetadata;", "Lcom/mapbox/navigator/EdgeMetadata;", "mapToEHorizonGraphPath", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPath;", "Lcom/mapbox/navigator/GraphPath;", "mapToEHorizonGraphPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonGraphPosition;", "Lcom/mapbox/navigator/GraphPosition;", "mapToEHorizonPosition", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonPosition;", "Lcom/mapbox/navigator/ElectronicHorizonPosition;", "mapToEHorizonResultType", "", "Lcom/mapbox/navigator/ElectronicHorizonResultType;", "mapToEdge", "Lcom/mapbox/navigation/base/trip/model/eh/EHorizonEdge;", "Lcom/mapbox/navigator/ElectronicHorizonEdge;", "mapToGate", "mapToNativeGraphPath", "mapToNativeGraphPosition", "mapToNativeMatchableGeometry", "Lcom/mapbox/navigator/MatchableGeometry;", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableGeometry;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKMatchableGeometry;", "mapToNativeMatchableOpenLr", "Lcom/mapbox/navigator/MatchableOpenLr;", "Lcom/mapbox/navigation/base/trip/model/eh/MatchableOpenLr;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKMatchableOpenLr;", "mapToNativeMatchablePoint", "Lcom/mapbox/navigator/MatchablePoint;", "Lcom/mapbox/navigation/base/trip/model/eh/MatchablePoint;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKMatchablePoint;", "mapToOpenLRStandard", "Lcom/mapbox/navigator/match/openlr/Standard;", "mapToOrientation", "", "Lcom/mapbox/navigator/match/openlr/Orientation;", "mapToRoadClass", "Lcom/mapbox/navigator/FunctionalRoadClass;", "mapToRoadComponent", "mapToRoadObjectDistance", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectDistanceInfo;", "Lcom/mapbox/navigator/RoadObjectDistance;", "mapToRoadObjectDistanceInfo", "Lcom/mapbox/navigator/RoadObjectDistanceInfo;", "roadObjectId", "roadObjectType", "mapToRoadObjectEdgeLocation", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEdgeLocation;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectEdgeLocation;", "Lcom/mapbox/navigator/RoadObjectEdgeLocation;", "mapToRoadObjectEnterExitInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectEnterExitInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectEnterExitInfo;", "Lcom/mapbox/navigator/RoadObjectEnterExitInfo;", "mapToRoadObjectLocation", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/RoadObjectLocation;", "Lcom/mapbox/navigator/MatchedRoadObjectLocation;", "mapToRoadObjectPassInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPassInfo;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKRoadObjectPassInfo;", "Lcom/mapbox/navigator/RoadObjectPassInfo;", "mapToRoadObjectPosition", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectPosition;", "Lcom/mapbox/navigator/Position;", "mapToRoadObjectPositions", "mapToRoadObjectProvider", "Lcom/mapbox/navigator/RoadObjectProvider;", "mapToRoadObjectType", "Lcom/mapbox/navigator/RoadObjectType;", "mapToRoadSurface", "Lcom/mapbox/navigator/RoadSurface;", "mapToSideOfRoad", "Lcom/mapbox/navigator/match/openlr/SideOfRoad;", "mapToSubgraphEdge", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/SubgraphEdge;", "Lcom/mapbox/navigation/base/trip/model/eh/SDKSubgraphEdge;", "Lcom/mapbox/navigator/SubgraphEdge;", "mapToSubgraphEdges", "", "", "SDKMatchableGeometry", "SDKMatchableOpenLr", "SDKMatchablePoint", "SDKOpenLROrientation", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLROrientation;", "SDKOpenLRSideOfRoad", "Lcom/mapbox/navigation/base/trip/model/roadobject/location/OpenLRSideOfRoad;", "SDKRoadObjectDistanceInfo", "SDKRoadObjectEdgeLocation", "SDKRoadObjectEnterExitInfo", "SDKRoadObjectPassInfo", "SDKRoadObjectProvider", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectProvider;", "SDKRoadObjectType", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectType;", "SDKRoadSurface", "Lcom/mapbox/navigation/base/trip/model/eh/RoadSurface;", "SDKSubgraphEdge", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class EHorizonMapperKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;

        static {
            int[] iArr = new int[RoadObjectType.values().length];
            iArr[RoadObjectType.INCIDENT.ordinal()] = 1;
            iArr[RoadObjectType.TOLL_COLLECTION_POINT.ordinal()] = 2;
            iArr[RoadObjectType.BORDER_CROSSING.ordinal()] = 3;
            iArr[RoadObjectType.TUNNEL.ordinal()] = 4;
            iArr[RoadObjectType.RESTRICTED_AREA.ordinal()] = 5;
            iArr[RoadObjectType.SERVICE_AREA.ordinal()] = 6;
            iArr[RoadObjectType.BRIDGE.ordinal()] = 7;
            iArr[RoadObjectType.CUSTOM.ordinal()] = 8;
            iArr[RoadObjectType.RAILWAY_CROSSING.ordinal()] = 9;
            iArr[RoadObjectType.IC.ordinal()] = 10;
            iArr[RoadObjectType.JCT.ordinal()] = 11;
            iArr[RoadObjectType.NOTIFICATION.ordinal()] = 12;
            iArr[RoadObjectType.MERGING_AREA.ordinal()] = 13;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SideOfRoad.values().length];
            iArr2[SideOfRoad.BOTH.ordinal()] = 1;
            iArr2[SideOfRoad.LEFT.ordinal()] = 2;
            iArr2[SideOfRoad.RIGHT.ordinal()] = 3;
            iArr2[SideOfRoad.ON_ROAD_OR_UNKNOWN.ordinal()] = 4;
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Orientation.values().length];
            iArr3[Orientation.BOTH.ordinal()] = 1;
            iArr3[Orientation.NO_ORIENTATION_OR_UNKNOWN.ordinal()] = 2;
            iArr3[Orientation.WITH_LINE_DIRECTION.ordinal()] = 3;
            iArr3[Orientation.AGAINST_LINE_DIRECTION.ordinal()] = 4;
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[RoadObjectProvider.values().length];
            iArr4[RoadObjectProvider.MAPBOX.ordinal()] = 1;
            iArr4[RoadObjectProvider.CUSTOM.ordinal()] = 2;
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[FunctionalRoadClass.values().length];
            iArr5[FunctionalRoadClass.MOTORWAY.ordinal()] = 1;
            iArr5[FunctionalRoadClass.TRUNK.ordinal()] = 2;
            iArr5[FunctionalRoadClass.PRIMARY.ordinal()] = 3;
            iArr5[FunctionalRoadClass.SECONDARY.ordinal()] = 4;
            iArr5[FunctionalRoadClass.TERTIARY.ordinal()] = 5;
            iArr5[FunctionalRoadClass.UNCLASSIFIED.ordinal()] = 6;
            iArr5[FunctionalRoadClass.RESIDENTIAL.ordinal()] = 7;
            iArr5[FunctionalRoadClass.SERVICE_OTHER.ordinal()] = 8;
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ElectronicHorizonResultType.values().length];
            iArr6[ElectronicHorizonResultType.INITIAL.ordinal()] = 1;
            iArr6[ElectronicHorizonResultType.UPDATE.ordinal()] = 2;
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[com.mapbox.navigator.RoadSurface.values().length];
            iArr7[com.mapbox.navigator.RoadSurface.PAVED_SMOOTH.ordinal()] = 1;
            iArr7[com.mapbox.navigator.RoadSurface.PAVED.ordinal()] = 2;
            iArr7[com.mapbox.navigator.RoadSurface.PAVED_ROUGH.ordinal()] = 3;
            iArr7[com.mapbox.navigator.RoadSurface.COMPACTED.ordinal()] = 4;
            iArr7[com.mapbox.navigator.RoadSurface.DIRT.ordinal()] = 5;
            iArr7[com.mapbox.navigator.RoadSurface.GRAVEL.ordinal()] = 6;
            iArr7[com.mapbox.navigator.RoadSurface.PATH.ordinal()] = 7;
            iArr7[com.mapbox.navigator.RoadSurface.IMPASSABLE.ordinal()] = 8;
            $EnumSwitchMapping$6 = iArr7;
        }
    }

    private static final List<RoadComponent> mapNames(List<? extends RoadName> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToRoadComponent((RoadName) it.next()));
        }
        return CollectionsKt___CollectionsKt.S0(arrayList);
    }

    private static final EHorizon mapToEHorizon(ElectronicHorizon electronicHorizon) {
        ElectronicHorizonEdge start = electronicHorizon.getStart();
        Intrinsics.i(start, "this.start");
        return new EHorizon(mapToEdge(start));
    }

    @NotNull
    public static final EHorizonEdgeMetadata mapToEHorizonEdgeMetadata(@NotNull EdgeMetadata edgeMetadata) {
        Intrinsics.j(edgeMetadata, "<this>");
        double heading = edgeMetadata.getHeading();
        double length = edgeMetadata.getLength();
        FunctionalRoadClass frc = edgeMetadata.getFrc();
        Intrinsics.i(frc, "frc");
        String strMapToRoadClass = mapToRoadClass(frc);
        Double speedLimit = edgeMetadata.getSpeedLimit();
        double speed = edgeMetadata.getSpeed();
        boolean ramp = edgeMetadata.getRamp();
        boolean motorway = edgeMetadata.getMotorway();
        boolean bridge = edgeMetadata.getBridge();
        boolean tunnel = edgeMetadata.getTunnel();
        boolean toll = edgeMetadata.getToll();
        List<RoadName> names = edgeMetadata.getNames();
        Intrinsics.i(names, "names");
        List<RoadComponent> listMapNames = mapNames(names);
        Byte laneCount = edgeMetadata.getLaneCount();
        Double meanElevation = edgeMetadata.getMeanElevation();
        byte curvature = edgeMetadata.getCurvature();
        String countryCodeIso3 = edgeMetadata.getCountryCodeIso3();
        String countryCodeIso2 = edgeMetadata.getCountryCodeIso2();
        String stateCode = edgeMetadata.getStateCode();
        boolean isRightHandTraffic = edgeMetadata.getIsRightHandTraffic();
        boolean isOneway = edgeMetadata.getIsOneway();
        com.mapbox.navigator.RoadSurface surface = edgeMetadata.getSurface();
        Intrinsics.i(surface, "surface");
        return new EHorizonEdgeMetadata(heading, length, strMapToRoadClass, speedLimit, speed, ramp, motorway, bridge, tunnel, toll, listMapNames, laneCount, meanElevation, curvature, countryCodeIso3, countryCodeIso2, stateCode, isRightHandTraffic, isOneway, mapToRoadSurface(surface), edgeMetadata.getIsUrban());
    }

    private static final EHorizonGraphPath mapToEHorizonGraphPath(GraphPath graphPath) {
        List<Long> edges = graphPath.getEdges();
        Intrinsics.i(edges, "edges");
        return new EHorizonGraphPath(edges, graphPath.getPercentAlongBegin(), graphPath.getPercentAlongEnd(), graphPath.getLength());
    }

    private static final EHorizonGraphPosition mapToEHorizonGraphPosition(GraphPosition graphPosition) {
        return new EHorizonGraphPosition(graphPosition.getEdgeId(), graphPosition.getPercentAlong());
    }

    @NotNull
    public static final EHorizonPosition mapToEHorizonPosition(@NotNull ElectronicHorizonPosition electronicHorizonPosition) {
        Intrinsics.j(electronicHorizonPosition, "<this>");
        GraphPosition graphPositionPosition = electronicHorizonPosition.position();
        Intrinsics.i(graphPositionPosition, "position()");
        EHorizonGraphPosition eHorizonGraphPositionMapToEHorizonGraphPosition = mapToEHorizonGraphPosition(graphPositionPosition);
        ElectronicHorizon electronicHorizonTree = electronicHorizonPosition.tree();
        Intrinsics.i(electronicHorizonTree, "tree()");
        EHorizon eHorizonMapToEHorizon = mapToEHorizon(electronicHorizonTree);
        ElectronicHorizonResultType electronicHorizonResultTypeType = electronicHorizonPosition.type();
        Intrinsics.i(electronicHorizonResultTypeType, "type()");
        return new EHorizonPosition(eHorizonGraphPositionMapToEHorizonGraphPosition, eHorizonMapToEHorizon, mapToEHorizonResultType(electronicHorizonResultTypeType));
    }

    private static final String mapToEHorizonResultType(ElectronicHorizonResultType electronicHorizonResultType) {
        int i7 = WhenMappings.$EnumSwitchMapping$5[electronicHorizonResultType.ordinal()];
        if (i7 == 1) {
            return EHorizonResultType.INITIAL;
        }
        if (i7 == 2) {
            return EHorizonResultType.UPDATE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Edge mapToEdge(ElectronicHorizonEdge electronicHorizonEdge) {
        ArrayList arrayList = new ArrayList();
        Edge edge = new Edge(electronicHorizonEdge.getId(), electronicHorizonEdge.getLevel(), electronicHorizonEdge.getProbability(), arrayList);
        List<ElectronicHorizonEdge> out = electronicHorizonEdge.getOut();
        Intrinsics.i(out, "out");
        for (ElectronicHorizonEdge it : out) {
            Intrinsics.i(it, "it");
            arrayList.add(mapToEdge(it));
        }
        return edge;
    }

    private static final Gate mapToGate(com.mapbox.navigator.Gate gate) {
        int id = gate.getId();
        Position position = gate.getPosition();
        Intrinsics.i(position, "position");
        return new Gate(id, mapToRoadObjectPosition(position), gate.getProbability(), gate.getDistance());
    }

    private static final List<Gate> mapToGates(List<? extends com.mapbox.navigator.Gate> list) {
        List<? extends com.mapbox.navigator.Gate> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToGate((com.mapbox.navigator.Gate) it.next()));
        }
        return CollectionsKt___CollectionsKt.S0(arrayList);
    }

    @NotNull
    public static final GraphPath mapToNativeGraphPath(@NotNull EHorizonGraphPath eHorizonGraphPath) {
        Intrinsics.j(eHorizonGraphPath, "<this>");
        return new GraphPath(eHorizonGraphPath.getEdges(), eHorizonGraphPath.getPercentAlongBegin(), eHorizonGraphPath.getPercentAlongEnd(), eHorizonGraphPath.getLength());
    }

    @NotNull
    public static final GraphPosition mapToNativeGraphPosition(@NotNull EHorizonGraphPosition eHorizonGraphPosition) {
        Intrinsics.j(eHorizonGraphPosition, "<this>");
        return new GraphPosition(eHorizonGraphPosition.getEdgeId(), eHorizonGraphPosition.getPercentAlong());
    }

    @NotNull
    public static final com.mapbox.navigator.MatchableGeometry mapToNativeMatchableGeometry(@NotNull MatchableGeometry matchableGeometry) {
        Intrinsics.j(matchableGeometry, "<this>");
        return new com.mapbox.navigator.MatchableGeometry(matchableGeometry.getRoadObjectId(), matchableGeometry.getCoordinates());
    }

    @NotNull
    public static final com.mapbox.navigator.MatchableOpenLr mapToNativeMatchableOpenLr(@NotNull MatchableOpenLr matchableOpenLr) {
        Intrinsics.j(matchableOpenLr, "<this>");
        return new com.mapbox.navigator.MatchableOpenLr(new OpenLR(matchableOpenLr.getOpenLRLocation(), mapToOpenLRStandard(matchableOpenLr.getOpenLRStandard())), matchableOpenLr.getRoadObjectId());
    }

    @NotNull
    public static final com.mapbox.navigator.MatchablePoint mapToNativeMatchablePoint(@NotNull MatchablePoint matchablePoint) {
        Intrinsics.j(matchablePoint, "<this>");
        return new com.mapbox.navigator.MatchablePoint(matchablePoint.getRoadObjectId(), matchablePoint.getPoint(), matchablePoint.getBearing());
    }

    @NotNull
    public static final Standard mapToOpenLRStandard(@NotNull String str) throws Exception {
        Intrinsics.j(str, "<this>");
        if (Intrinsics.e(str, OpenLRStandard.TOM_TOM)) {
            return Standard.TOM_TOM;
        }
        if (Intrinsics.e(str, OpenLRStandard.TPEG)) {
            return Standard.TPEG;
        }
        throw new Exception("Invalid OpenLRStandard.");
    }

    public static final int mapToOrientation(@NotNull Orientation orientation) {
        Intrinsics.j(orientation, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$2[orientation.ordinal()];
        if (i7 == 1) {
            return 3;
        }
        if (i7 == 2) {
            return 0;
        }
        if (i7 == 3) {
            return 1;
        }
        if (i7 == 4) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final String mapToRoadClass(FunctionalRoadClass functionalRoadClass) {
        switch (WhenMappings.$EnumSwitchMapping$4[functionalRoadClass.ordinal()]) {
            case 1:
                return RoadClass.MOTORWAY;
            case 2:
                return RoadClass.TRUNK;
            case 3:
                return RoadClass.PRIMARY;
            case 4:
                return RoadClass.SECONDARY;
            case 5:
                return RoadClass.TERTIARY;
            case 6:
                return RoadClass.UNCLASSIFIED;
            case 7:
                return RoadClass.RESIDENTIAL;
            case 8:
                return RoadClass.SERVICE_OTHER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final RoadComponent mapToRoadComponent(RoadName roadName) {
        String text = roadName.getText();
        Intrinsics.i(text, "text");
        String language = roadName.getLanguage();
        Intrinsics.i(language, "language");
        return new RoadComponent(text, language, ShieldExtensions.toMapboxShield(roadName.getShield()), roadName.getImageBaseUrl());
    }

    @NotNull
    public static final RoadObjectDistanceInfo mapToRoadObjectDistance(@NotNull RoadObjectDistance roadObjectDistance) {
        Intrinsics.j(roadObjectDistance, "<this>");
        com.mapbox.navigator.RoadObjectDistanceInfo distanceInfo = roadObjectDistance.getDistanceInfo();
        Intrinsics.i(distanceInfo, "distanceInfo");
        String roadObjectId = roadObjectDistance.getRoadObjectId();
        Intrinsics.i(roadObjectId, "roadObjectId");
        RoadObjectType type = roadObjectDistance.getType();
        Intrinsics.i(type, "type");
        return mapToRoadObjectDistanceInfo(distanceInfo, roadObjectId, mapToRoadObjectType(type));
    }

    @NotNull
    public static final RoadObjectDistanceInfo mapToRoadObjectDistanceInfo(@NotNull com.mapbox.navigator.RoadObjectDistanceInfo roadObjectDistanceInfo, @NotNull String roadObjectId, int i7) {
        Intrinsics.j(roadObjectDistanceInfo, "<this>");
        Intrinsics.j(roadObjectId, "roadObjectId");
        if (roadObjectDistanceInfo.isGantryDistanceInfo()) {
            return new GantryDistanceInfo(roadObjectId, i7, roadObjectDistanceInfo.getGantryDistanceInfo().getDistance());
        }
        if (roadObjectDistanceInfo.isLineDistanceInfo()) {
            LineDistanceInfo lineDistanceInfo = roadObjectDistanceInfo.getLineDistanceInfo();
            return new com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.LineDistanceInfo(roadObjectId, i7, lineDistanceInfo.getDistanceToEntry(), lineDistanceInfo.getDistanceToExit(), lineDistanceInfo.getDistanceToEnd(), lineDistanceInfo.getEntryFromStart(), lineDistanceInfo.getLength());
        }
        if (roadObjectDistanceInfo.isPointDistanceInfo()) {
            return new PointDistanceInfo(roadObjectId, i7, roadObjectDistanceInfo.getPointDistanceInfo().getDistance());
        }
        if (roadObjectDistanceInfo.isPolygonDistanceInfo()) {
            PolygonDistanceInfo polygonDistanceInfo = roadObjectDistanceInfo.getPolygonDistanceInfo();
            List<com.mapbox.navigator.Gate> entrances = polygonDistanceInfo.getEntrances();
            Intrinsics.i(entrances, "entrances");
            List<Gate> listMapToGates = mapToGates(entrances);
            List<com.mapbox.navigator.Gate> exits = polygonDistanceInfo.getExits();
            Intrinsics.i(exits, "exits");
            return new com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.PolygonDistanceInfo(roadObjectId, i7, listMapToGates, mapToGates(exits), polygonDistanceInfo.getInside());
        }
        if (!roadObjectDistanceInfo.isSubGraphDistanceInfo()) {
            throw new IllegalArgumentException("Unsupported distance info type.");
        }
        SubGraphDistanceInfo subGraphDistanceInfo = roadObjectDistanceInfo.getSubGraphDistanceInfo();
        List<com.mapbox.navigator.Gate> entrances2 = subGraphDistanceInfo.getEntrances();
        Intrinsics.i(entrances2, "entrances");
        List<Gate> listMapToGates2 = mapToGates(entrances2);
        List<com.mapbox.navigator.Gate> exits2 = subGraphDistanceInfo.getExits();
        Intrinsics.i(exits2, "exits");
        return new com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.SubGraphDistanceInfo(roadObjectId, i7, listMapToGates2, mapToGates(exits2), subGraphDistanceInfo.getInside());
    }

    @NotNull
    public static final EHorizonObjectEdgeLocation mapToRoadObjectEdgeLocation(@NotNull RoadObjectEdgeLocation roadObjectEdgeLocation) {
        Intrinsics.j(roadObjectEdgeLocation, "<this>");
        return new EHorizonObjectEdgeLocation(roadObjectEdgeLocation.getPercentAlongBegin(), roadObjectEdgeLocation.getPercentAlongEnd());
    }

    @NotNull
    public static final RoadObjectEnterExitInfo mapToRoadObjectEnterExitInfo(@NotNull com.mapbox.navigator.RoadObjectEnterExitInfo roadObjectEnterExitInfo) {
        Intrinsics.j(roadObjectEnterExitInfo, "<this>");
        String roadObjectId = roadObjectEnterExitInfo.getRoadObjectId();
        Intrinsics.i(roadObjectId, "roadObjectId");
        boolean enterFromStartOrExitFromEnd = roadObjectEnterExitInfo.getEnterFromStartOrExitFromEnd();
        RoadObjectType type = roadObjectEnterExitInfo.getType();
        Intrinsics.i(type, "type");
        return new RoadObjectEnterExitInfo(roadObjectId, enterFromStartOrExitFromEnd, mapToRoadObjectType(type));
    }

    @NotNull
    public static final RoadObjectLocation mapToRoadObjectLocation(@NotNull MatchedRoadObjectLocation matchedRoadObjectLocation) {
        Intrinsics.j(matchedRoadObjectLocation, "<this>");
        if (matchedRoadObjectLocation.isMatchedGantryLocation()) {
            List<Position> positions = matchedRoadObjectLocation.getMatchedGantryLocation().getPositions();
            Intrinsics.i(positions, "matchedGantryLocation.positions");
            List<RoadObjectPosition> listMapToRoadObjectPositions = mapToRoadObjectPositions(positions);
            Geometry shape = matchedRoadObjectLocation.getMatchedGantryLocation().getShape();
            Intrinsics.i(shape, "matchedGantryLocation.shape");
            return new GantryLocation(listMapToRoadObjectPositions, shape);
        }
        if (matchedRoadObjectLocation.isMatchedPointLocation()) {
            Position position = matchedRoadObjectLocation.getMatchedPointLocation().getPosition();
            Intrinsics.i(position, "matchedPointLocation.position");
            RoadObjectPosition roadObjectPositionMapToRoadObjectPosition = mapToRoadObjectPosition(position);
            return new PointLocation(roadObjectPositionMapToRoadObjectPosition, roadObjectPositionMapToRoadObjectPosition.getCoordinate());
        }
        if (matchedRoadObjectLocation.isMatchedPolygonLocation()) {
            List<Position> entries = matchedRoadObjectLocation.getMatchedPolygonLocation().getEntries();
            Intrinsics.i(entries, "matchedPolygonLocation.entries");
            List<RoadObjectPosition> listMapToRoadObjectPositions2 = mapToRoadObjectPositions(entries);
            List<Position> exits = matchedRoadObjectLocation.getMatchedPolygonLocation().getExits();
            Intrinsics.i(exits, "matchedPolygonLocation.exits");
            List<RoadObjectPosition> listMapToRoadObjectPositions3 = mapToRoadObjectPositions(exits);
            Geometry shape2 = matchedRoadObjectLocation.getMatchedPolygonLocation().getShape();
            Intrinsics.i(shape2, "matchedPolygonLocation.shape");
            return new PolygonLocation(listMapToRoadObjectPositions2, listMapToRoadObjectPositions3, shape2);
        }
        if (matchedRoadObjectLocation.isMatchedPolylineLocation()) {
            GraphPath path = matchedRoadObjectLocation.getMatchedPolylineLocation().getPath();
            Intrinsics.i(path, "matchedPolylineLocation.path");
            EHorizonGraphPath eHorizonGraphPathMapToEHorizonGraphPath = mapToEHorizonGraphPath(path);
            Geometry shape3 = matchedRoadObjectLocation.getMatchedPolylineLocation().getShape();
            Intrinsics.i(shape3, "matchedPolylineLocation.shape");
            return new PolylineLocation(eHorizonGraphPathMapToEHorizonGraphPath, shape3);
        }
        if (matchedRoadObjectLocation.isOpenLRLineLocation()) {
            GraphPath path2 = matchedRoadObjectLocation.getOpenLRLineLocation().getPath();
            Intrinsics.i(path2, "openLRLineLocation.path");
            EHorizonGraphPath eHorizonGraphPathMapToEHorizonGraphPath2 = mapToEHorizonGraphPath(path2);
            Geometry shape4 = matchedRoadObjectLocation.getOpenLRLineLocation().getShape();
            Intrinsics.i(shape4, "openLRLineLocation.shape");
            return new OpenLRLineLocation(eHorizonGraphPathMapToEHorizonGraphPath2, shape4);
        }
        if (matchedRoadObjectLocation.isOpenLRPointAlongLineLocation()) {
            GraphPosition position2 = matchedRoadObjectLocation.getOpenLRPointAlongLineLocation().getPosition();
            Intrinsics.i(position2, "openLRPointAlongLineLocation.position");
            EHorizonGraphPosition eHorizonGraphPositionMapToEHorizonGraphPosition = mapToEHorizonGraphPosition(position2);
            Point coordinate = matchedRoadObjectLocation.getOpenLRPointAlongLineLocation().getCoordinate();
            Intrinsics.i(coordinate, "openLRPointAlongLineLocation.coordinate");
            SideOfRoad sideOfRoad = matchedRoadObjectLocation.getOpenLRPointAlongLineLocation().getSideOfRoad();
            Intrinsics.i(sideOfRoad, "openLRPointAlongLineLocation.sideOfRoad");
            int iMapToSideOfRoad = mapToSideOfRoad(sideOfRoad);
            Orientation orientation = matchedRoadObjectLocation.getOpenLRPointAlongLineLocation().getOrientation();
            Intrinsics.i(orientation, "openLRPointAlongLineLocation.orientation");
            return new OpenLRPointLocation(eHorizonGraphPositionMapToEHorizonGraphPosition, coordinate, iMapToSideOfRoad, mapToOrientation(orientation));
        }
        if (matchedRoadObjectLocation.isRouteAlertLocation()) {
            Geometry shape5 = matchedRoadObjectLocation.getRouteAlertLocation().getShape();
            Intrinsics.i(shape5, "routeAlertLocation.shape");
            return new RouteAlertLocation(shape5);
        }
        if (!matchedRoadObjectLocation.isMatchedSubgraphLocation()) {
            throw new IllegalArgumentException("Unsupported object location type.");
        }
        List<Position> enters = matchedRoadObjectLocation.getMatchedSubgraphLocation().getEnters();
        Intrinsics.i(enters, "matchedSubgraphLocation.enters");
        List<RoadObjectPosition> listMapToRoadObjectPositions4 = mapToRoadObjectPositions(enters);
        List<Position> exits2 = matchedRoadObjectLocation.getMatchedSubgraphLocation().getExits();
        Intrinsics.i(exits2, "matchedSubgraphLocation.exits");
        List<RoadObjectPosition> listMapToRoadObjectPositions5 = mapToRoadObjectPositions(exits2);
        HashMap<Long, SubgraphEdge> edges = matchedRoadObjectLocation.getMatchedSubgraphLocation().getEdges();
        Intrinsics.i(edges, "matchedSubgraphLocation.edges");
        Map<Long, com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphEdge> mapMapToSubgraphEdges = mapToSubgraphEdges(edges);
        Geometry shape6 = matchedRoadObjectLocation.getMatchedSubgraphLocation().getShape();
        Intrinsics.i(shape6, "matchedSubgraphLocation.shape");
        return new SubgraphLocation(listMapToRoadObjectPositions4, listMapToRoadObjectPositions5, mapMapToSubgraphEdges, shape6);
    }

    @NotNull
    public static final RoadObjectPassInfo mapToRoadObjectPassInfo(@NotNull com.mapbox.navigator.RoadObjectPassInfo roadObjectPassInfo) {
        Intrinsics.j(roadObjectPassInfo, "<this>");
        String roadObjectId = roadObjectPassInfo.getRoadObjectId();
        Intrinsics.i(roadObjectId, "roadObjectId");
        RoadObjectType type = roadObjectPassInfo.getType();
        Intrinsics.i(type, "type");
        return new RoadObjectPassInfo(roadObjectId, mapToRoadObjectType(type));
    }

    @NotNull
    public static final RoadObjectPosition mapToRoadObjectPosition(@NotNull Position position) {
        Intrinsics.j(position, "<this>");
        GraphPosition position2 = position.getPosition();
        Intrinsics.i(position2, "position");
        EHorizonGraphPosition eHorizonGraphPositionMapToEHorizonGraphPosition = mapToEHorizonGraphPosition(position2);
        Point coordinate = position.getCoordinate();
        Intrinsics.i(coordinate, "coordinate");
        return new RoadObjectPosition(eHorizonGraphPositionMapToEHorizonGraphPosition, coordinate);
    }

    @NotNull
    public static final List<RoadObjectPosition> mapToRoadObjectPositions(@NotNull List<? extends Position> list) {
        Intrinsics.j(list, "<this>");
        List<? extends Position> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToRoadObjectPosition((Position) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final String mapToRoadObjectProvider(@NotNull RoadObjectProvider roadObjectProvider) {
        Intrinsics.j(roadObjectProvider, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$3[roadObjectProvider.ordinal()];
        if (i7 == 1) {
            return com.mapbox.navigation.base.trip.model.roadobject.RoadObjectProvider.MAPBOX;
        }
        if (i7 == 2) {
            return "CUSTOM";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int mapToRoadObjectType(@NotNull RoadObjectType roadObjectType) {
        Intrinsics.j(roadObjectType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[roadObjectType.ordinal()]) {
            case 1:
                return 6;
            case 2:
                return 2;
            case 3:
                return 1;
            case 4:
                return 0;
            case 5:
                return 4;
            case 6:
                return 3;
            case 7:
                return 5;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final String mapToRoadSurface(com.mapbox.navigator.RoadSurface roadSurface) {
        switch (WhenMappings.$EnumSwitchMapping$6[roadSurface.ordinal()]) {
            case 1:
                return RoadSurface.PAVED_SMOOTH;
            case 2:
                return RoadSurface.PAVED;
            case 3:
                return RoadSurface.PAVED_ROUGH;
            case 4:
                return RoadSurface.COMPACTED;
            case 5:
                return RoadSurface.DIRT;
            case 6:
                return RoadSurface.GRAVEL;
            case 7:
                return RoadSurface.PATH;
            case 8:
                return RoadSurface.IMPASSABLE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final int mapToSideOfRoad(@NotNull SideOfRoad sideOfRoad) {
        Intrinsics.j(sideOfRoad, "<this>");
        int i7 = WhenMappings.$EnumSwitchMapping$1[sideOfRoad.ordinal()];
        if (i7 == 1) {
            return 3;
        }
        if (i7 == 2) {
            return 2;
        }
        if (i7 == 3) {
            return 1;
        }
        if (i7 == 4) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphEdge mapToSubgraphEdge(@NotNull SubgraphEdge subgraphEdge) {
        Intrinsics.j(subgraphEdge, "<this>");
        long id = subgraphEdge.getId();
        List<Long> innerEdgeIds = subgraphEdge.getInnerEdgeIds();
        Intrinsics.i(innerEdgeIds, "innerEdgeIds");
        List<Long> outerEdgeIds = subgraphEdge.getOuterEdgeIds();
        Intrinsics.i(outerEdgeIds, "outerEdgeIds");
        Geometry shape = subgraphEdge.getShape();
        Intrinsics.i(shape, "shape");
        return new com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphEdge(id, innerEdgeIds, outerEdgeIds, shape, subgraphEdge.getLength());
    }

    @NotNull
    public static final Map<Long, com.mapbox.navigation.base.trip.model.roadobject.location.SubgraphEdge> mapToSubgraphEdges(@NotNull Map<Long, ? extends SubgraphEdge> map) {
        Intrinsics.j(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, ? extends SubgraphEdge> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), mapToSubgraphEdge(entry.getValue()));
        }
        return linkedHashMap;
    }
}
