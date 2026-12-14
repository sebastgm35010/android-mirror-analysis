package com.mapbox.navigation.base.internal.factory;

import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectMapperKt;
import com.mapbox.navigation.base.trip.model.roadobject.RoadObjectMatcherError;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import com.mapbox.navigation.base.trip.model.roadobject.distanceinfo.RoadObjectDistanceInfo;
import com.mapbox.navigator.RoadObject;
import com.mapbox.navigator.RoadObjectType;
import com.mapbox.navigator.UpcomingRouteAlert;
import com.mapbox.navigator.UpcomingRouteAlertUpdate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.g;
import kotlin.collections.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019*\b\u0012\u0004\u0012\u00020\u00120\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019*\b\u0012\u0004\u0012\u00020\u001d0\u0019R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/base/internal/factory/RoadObjectFactory;", "", "()V", "SUPPORTED_ROAD_OBJECTS", "", "Lcom/mapbox/navigator/RoadObjectType;", "[Lcom/mapbox/navigator/RoadObjectType;", "buildNativeRoadObject", "Lcom/mapbox/navigator/RoadObject;", "roadObject", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;", "buildRoadObject", "nativeRoadObject", "buildRoadObjectMatchingError", "Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObjectMatcherError;", "nativeError", "Lcom/mapbox/navigator/RoadObjectMatcherError;", "buildUpcomingRoadObject", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "distanceToStart", "", "distanceInfo", "Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;", "(Lcom/mapbox/navigation/base/trip/model/roadobject/RoadObject;Ljava/lang/Double;Lcom/mapbox/navigation/base/trip/model/roadobject/distanceinfo/RoadObjectDistanceInfo;)Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "getUpdatedObjectsAhead", "", "upcomingRouteAlertUpdates", "Lcom/mapbox/navigator/UpcomingRouteAlertUpdate;", "toUpcomingRoadObjects", "Lcom/mapbox/navigator/UpcomingRouteAlert;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadObjectFactory {

    @NotNull
    public static final RoadObjectFactory INSTANCE = new RoadObjectFactory();

    @NotNull
    private static final RoadObjectType[] SUPPORTED_ROAD_OBJECTS = {RoadObjectType.INCIDENT, RoadObjectType.TOLL_COLLECTION_POINT, RoadObjectType.BORDER_CROSSING, RoadObjectType.TUNNEL, RoadObjectType.RESTRICTED_AREA, RoadObjectType.SERVICE_AREA, RoadObjectType.BRIDGE, RoadObjectType.CUSTOM, RoadObjectType.RAILWAY_CROSSING, RoadObjectType.IC, RoadObjectType.JCT, RoadObjectType.MERGING_AREA};

    private RoadObjectFactory() {
    }

    @NotNull
    public final RoadObject buildNativeRoadObject(@NotNull com.mapbox.navigation.base.trip.model.roadobject.RoadObject roadObject) {
        Intrinsics.j(roadObject, "roadObject");
        return roadObject.getNativeRoadObject();
    }

    @NotNull
    public final com.mapbox.navigation.base.trip.model.roadobject.RoadObject buildRoadObject(@NotNull RoadObject nativeRoadObject) {
        Intrinsics.j(nativeRoadObject, "nativeRoadObject");
        return RoadObjectMapperKt.mapToRoadObject(nativeRoadObject);
    }

    @NotNull
    public final RoadObjectMatcherError buildRoadObjectMatchingError(@NotNull com.mapbox.navigator.RoadObjectMatcherError nativeError) {
        Intrinsics.j(nativeError, "nativeError");
        String roadObjectId = nativeError.getRoadObjectId();
        Intrinsics.i(roadObjectId, "roadObjectId");
        String description = nativeError.getDescription();
        Intrinsics.i(description, "description");
        return new RoadObjectMatcherError(roadObjectId, description);
    }

    @NotNull
    public final UpcomingRoadObject buildUpcomingRoadObject(@NotNull com.mapbox.navigation.base.trip.model.roadobject.RoadObject roadObject, @Nullable Double distanceToStart, @Nullable RoadObjectDistanceInfo distanceInfo) {
        Intrinsics.j(roadObject, "roadObject");
        return new UpcomingRoadObject(roadObject, distanceToStart, distanceInfo);
    }

    @NotNull
    public final List<UpcomingRoadObject> getUpdatedObjectsAhead(@NotNull List<UpcomingRoadObject> list, @NotNull List<? extends UpcomingRouteAlertUpdate> upcomingRouteAlertUpdates) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(upcomingRouteAlertUpdates, "upcomingRouteAlertUpdates");
        List<? extends UpcomingRouteAlertUpdate> list2 = upcomingRouteAlertUpdates;
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.f(s.e(g.v(list2, 10)), 16));
        for (UpcomingRouteAlertUpdate upcomingRouteAlertUpdate : list2) {
            Pair pairA = TuplesKt.a(upcomingRouteAlertUpdate.getId(), Double.valueOf(upcomingRouteAlertUpdate.getDistanceToStart()));
            linkedHashMap.put(pairA.h(), pairA.i());
        }
        ArrayList arrayList = new ArrayList();
        for (UpcomingRoadObject upcomingRoadObject : list) {
            if (linkedHashMap.keySet().contains(upcomingRoadObject.getRoadObject().getId())) {
                arrayList.add(INSTANCE.buildUpcomingRoadObject(upcomingRoadObject.getRoadObject(), (Double) linkedHashMap.get(upcomingRoadObject.getRoadObject().getId()), null));
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<UpcomingRoadObject> toUpcomingRoadObjects(@NotNull List<? extends UpcomingRouteAlert> list) {
        Intrinsics.j(list, "<this>");
        ArrayList<UpcomingRouteAlert> arrayList = new ArrayList();
        for (Object obj : list) {
            RoadObjectType[] roadObjectTypeArr = SUPPORTED_ROAD_OBJECTS;
            RoadObjectType type = ((UpcomingRouteAlert) obj).getRoadObject().getType();
            Intrinsics.i(type, "it.roadObject.type");
            if (ArraysKt___ArraysKt.D(roadObjectTypeArr, type)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        for (UpcomingRouteAlert upcomingRouteAlert : arrayList) {
            RoadObjectFactory roadObjectFactory = INSTANCE;
            RoadObject roadObject = upcomingRouteAlert.getRoadObject();
            Intrinsics.i(roadObject, "it.roadObject");
            arrayList2.add(roadObjectFactory.buildUpcomingRoadObject(roadObjectFactory.buildRoadObject(roadObject), Double.valueOf(upcomingRouteAlert.getDistanceToStart()), null));
        }
        return arrayList2;
    }
}
