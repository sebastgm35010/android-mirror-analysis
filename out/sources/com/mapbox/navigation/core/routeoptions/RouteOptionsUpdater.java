package com.mapbox.navigation.core.routeoptions;

import android.location.Location;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.Bearing;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.extensions.WaypointExKt;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.k;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\fH\u0002J \u0010\r\u001a\u00020\u00072\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002J4\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0002J&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002J@\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00160\u0004\"\u0004\b\u0000\u0010\u00162\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u0001H\u0016\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u0007H\u0002J$\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ@\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010%\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0002J$\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\f*\n\u0012\u0004\u0012\u00020'\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater;", "", "()V", "getUpdatedBearingList", "", "Lcom/mapbox/api/directions/v5/models/Bearing;", "remainingCoordinates", "", "nextCoordinateIndex", "currentAngle", "", "legacyBearingList", "", "getUpdatedStartWaypointsListIndex", "waypointIndicesList", "getUpdatedUnrecognizedJsonProperties", "", "", "Lcom/google/gson/JsonElement;", "originalUnrecognizedJsonProperties", "getUpdatedWaypointIndicesList", "getUpdatedWaypointsList", ExifInterface.GPS_DIRECTION_TRUE, "waypointsList", "update", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult;", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "updateCoordinateRelatedListProperty", "", "newMap", "", "oldMap", "key", "withFirstTrue", "", "RouteOptionsResult", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteOptionsUpdater {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult;", "", "()V", "Error", "Success", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult$Success;", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult$Error;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class RouteOptionsResult {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult$Error;", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult;", "error", "", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Error extends RouteOptionsResult {

            @NotNull
            private final Throwable error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull Throwable error) {
                super(null);
                Intrinsics.j(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Error copy$default(Error error, Throwable th, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    th = error.error;
                }
                return error.copy(th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final Error copy(@NotNull Throwable error) {
                Intrinsics.j(error, "error");
                return new Error(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.e(this.error, ((Error) other).error);
            }

            @NotNull
            public final Throwable getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ')';
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult$Success;", "Lcom/mapbox/navigation/core/routeoptions/RouteOptionsUpdater$RouteOptionsResult;", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "(Lcom/mapbox/api/directions/v5/models/RouteOptions;)V", "getRouteOptions", "()Lcom/mapbox/api/directions/v5/models/RouteOptions;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends RouteOptionsResult {

            @NotNull
            private final RouteOptions routeOptions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull RouteOptions routeOptions) {
                super(null);
                Intrinsics.j(routeOptions, "routeOptions");
                this.routeOptions = routeOptions;
            }

            public static /* synthetic */ Success copy$default(Success success, RouteOptions routeOptions, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    routeOptions = success.routeOptions;
                }
                return success.copy(routeOptions);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final RouteOptions getRouteOptions() {
                return this.routeOptions;
            }

            @NotNull
            public final Success copy(@NotNull RouteOptions routeOptions) {
                Intrinsics.j(routeOptions, "routeOptions");
                return new Success(routeOptions);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.e(this.routeOptions, ((Success) other).routeOptions);
            }

            @NotNull
            public final RouteOptions getRouteOptions() {
                return this.routeOptions;
            }

            public int hashCode() {
                return this.routeOptions.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(routeOptions=" + this.routeOptions + ')';
            }
        }

        public /* synthetic */ RouteOptionsResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RouteOptionsResult() {
        }
    }

    private final List<Bearing> getUpdatedBearingList(int remainingCoordinates, int nextCoordinateIndex, double currentAngle, List<? extends Bearing> legacyBearingList) {
        int iM;
        Bearing bearing;
        ArrayList arrayList = new ArrayList();
        double dDegrees = 90.0d;
        if (legacyBearingList != null && (bearing = (Bearing) CollectionsKt___CollectionsKt.j0(legacyBearingList, 0)) != null) {
            dDegrees = bearing.degrees();
        }
        arrayList.add(Bearing.builder().angle(currentAngle).degrees(dDegrees).build());
        if (legacyBearingList != null && nextCoordinateIndex <= (iM = f.m(legacyBearingList))) {
            while (true) {
                int i7 = nextCoordinateIndex + 1;
                arrayList.add(legacyBearingList.get(nextCoordinateIndex));
                if (nextCoordinateIndex == iM) {
                    break;
                }
                nextCoordinateIndex = i7;
            }
        }
        while (arrayList.size() < remainingCoordinates + 1) {
            arrayList.add(null);
        }
        return arrayList;
    }

    private final int getUpdatedStartWaypointsListIndex(List<Integer> waypointIndicesList, int nextCoordinateIndex) {
        int i7 = 0;
        if (waypointIndicesList != null) {
            int i8 = 0;
            for (Object obj : waypointIndicesList) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    f.u();
                }
                if (((Number) obj).intValue() < nextCoordinateIndex) {
                    i7 = i8;
                }
                i8 = i9;
            }
        }
        return i7;
    }

    private final Map<String, JsonElement> getUpdatedUnrecognizedJsonProperties(Map<String, ? extends JsonElement> originalUnrecognizedJsonProperties, int nextCoordinateIndex) {
        if (originalUnrecognizedJsonProperties == null) {
            return null;
        }
        Map<String, JsonElement> mapY = t.y(originalUnrecognizedJsonProperties);
        if (RouteOptionsExKt.isEVRoute(originalUnrecognizedJsonProperties)) {
            Iterator it = f.n("waypoints.charging_station_id", "waypoints.charging_station_power", "waypoints.charging_station_current_type").iterator();
            while (it.hasNext()) {
                updateCoordinateRelatedListProperty(mapY, originalUnrecognizedJsonProperties, (String) it.next(), nextCoordinateIndex);
            }
        }
        return mapY;
    }

    private final List<Integer> getUpdatedWaypointIndicesList(List<Integer> waypointIndicesList, int nextCoordinateIndex) {
        List<Integer> list = waypointIndicesList;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        Iterator<T> it = waypointIndicesList.iterator();
        while (it.hasNext()) {
            int iIntValue = (((Number) it.next()).intValue() - nextCoordinateIndex) + 1;
            if (iIntValue > 0) {
                arrayList.add(Integer.valueOf(iIntValue));
            }
        }
        return arrayList;
    }

    private final <T> List<T> getUpdatedWaypointsList(List<? extends T> waypointsList, List<Integer> waypointIndicesList, int nextCoordinateIndex) {
        IntRange intRangeL;
        List<? extends T> list = waypointsList;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        List<Integer> list2 = waypointIndicesList;
        if (list2 == null || list2.isEmpty()) {
            waypointIndicesList = (waypointsList == null || (intRangeL = f.l(waypointsList)) == null) ? null : CollectionsKt___CollectionsKt.S0(intRangeL);
        }
        ArrayList arrayList = new ArrayList();
        int updatedStartWaypointsListIndex = getUpdatedStartWaypointsListIndex(waypointIndicesList, nextCoordinateIndex);
        arrayList.add(null);
        arrayList.addAll(waypointsList.subList(updatedStartWaypointsListIndex + 1, waypointsList.size()));
        return arrayList;
    }

    private final void updateCoordinateRelatedListProperty(Map<String, JsonElement> newMap, Map<String, ? extends JsonElement> oldMap, String key, int nextCoordinateIndex) {
        if (oldMap.containsKey(key)) {
            JsonElement jsonElement = oldMap.get(key);
            Intrinsics.g(jsonElement);
            String oldValue = jsonElement.getAsString();
            Intrinsics.i(oldValue, "oldValue");
            newMap.put(key, new JsonPrimitive(Intrinsics.s(";", CollectionsKt___CollectionsKt.p0(CollectionsKt___CollectionsKt.a0(StringsKt__StringsKt.D0(oldValue, new String[]{";"}, false, 0, 6, null), nextCoordinateIndex), ";", null, null, 0, null, null, 62, null))));
        }
    }

    private final List<Boolean> withFirstTrue(List<Boolean> list, int i7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Boolean.TRUE);
        List<Boolean> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            k.B(arrayList, new Boolean[i7]);
        } else {
            arrayList.addAll(CollectionsKt___CollectionsKt.N0(list, i7));
        }
        return arrayList;
    }

    @NotNull
    public final RouteOptionsResult update(@Nullable RouteOptions routeOptions, @Nullable RouteProgress routeProgress, @Nullable LocationMatcherResult locationMatcherResult) throws Exception {
        if (routeOptions == null || routeProgress == null || locationMatcherResult == null) {
            LoggerProviderKt.logE("Cannot combine RouteOptions, invalid inputs. routeOptions, routeProgress and locationMatcherResult cannot be null", "RouteOptionsUpdater");
            return new RouteOptionsResult.Error(new Throwable("Cannot combine RouteOptions, invalid inputs. routeOptions, routeProgress and locationMatcherResult cannot be null"));
        }
        List<Point> listCoordinatesList = routeOptions.coordinatesList();
        Intrinsics.i(listCoordinatesList, "routeOptions.coordinatesList()");
        Integer numIndexOfNextRequestedCoordinate = WaypointExKt.indexOfNextRequestedCoordinate(RouterExKt.internalWaypoints(routeProgress.getNavigationRoute()), routeProgress.getRemainingWaypoints());
        if (numIndexOfNextRequestedCoordinate == null) {
            LoggerProviderKt.logE("Index of next coordinate is not defined", "RouteOptionsUpdater");
            return new RouteOptionsResult.Error(new Throwable("Index of next coordinate is not defined"));
        }
        if (f.m(listCoordinatesList) < numIndexOfNextRequestedCoordinate.intValue()) {
            LoggerProviderKt.logE("Index of next coordinate is out of range of coordinates", "RouteOptionsUpdater");
            return new RouteOptionsResult.Error(new Throwable("Index of next coordinate is out of range of coordinates"));
        }
        Pair pairA = TuplesKt.a(numIndexOfNextRequestedCoordinate, Integer.valueOf(listCoordinatesList.size() - numIndexOfNextRequestedCoordinate.intValue()));
        int iIntValue = ((Number) pairA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
        int iIntValue2 = ((Number) pairA.getSecond()).intValue();
        RouteOptions.Builder builder = routeOptions.toBuilder();
        Intrinsics.i(builder, "routeOptions.toBuilder()");
        try {
            Location enhancedLocation = locationMatcherResult.getEnhancedLocation();
            List<Point> listU0 = CollectionsKt___CollectionsKt.U0(listCoordinatesList.subList(iIntValue, listCoordinatesList.size()));
            listU0.add(0, Point.fromLngLat(enhancedLocation.getLongitude(), enhancedLocation.getLatitude()));
            Unit unit = Unit.f48771a;
            RouteOptions.Builder builderBearingsList = builder.coordinatesList(listU0).bearingsList(getUpdatedBearingList(iIntValue2, iIntValue, enhancedLocation.getBearing(), routeOptions.bearingsList()));
            List<Double> listRadiusesList = routeOptions.radiusesList();
            List<Double> list = listRadiusesList;
            RouteOptions.Builder builderRadiusesList = builderBearingsList.radiusesList((list == null || list.isEmpty()) ? f.k() : listRadiusesList.subList(iIntValue - 1, listCoordinatesList.size()));
            List<String> listApproachesList = routeOptions.approachesList();
            List<String> list2 = listApproachesList;
            RouteOptions.Builder builderApproachesList = builderRadiusesList.approachesList((list2 == null || list2.isEmpty()) ? f.k() : CollectionsKt___CollectionsKt.A0(CollectionsKt___CollectionsKt.B0(new ArrayList(), null), CollectionsKt___CollectionsKt.N0(listApproachesList, iIntValue2 - 1)));
            if (Intrinsics.e(routeOptions.profile(), DirectionsCriteria.PROFILE_DRIVING_TRAFFIC)) {
                builderApproachesList.snappingIncludeClosuresList(withFirstTrue(routeOptions.snappingIncludeClosuresList(), iIntValue2));
                builderApproachesList.snappingIncludeStaticClosuresList(withFirstTrue(routeOptions.snappingIncludeStaticClosuresList(), iIntValue2));
            }
            builderApproachesList.waypointNamesList(getUpdatedWaypointsList(routeOptions.waypointNamesList(), routeOptions.waypointIndicesList(), iIntValue)).waypointTargetsList(getUpdatedWaypointsList(routeOptions.waypointTargetsList(), routeOptions.waypointIndicesList(), iIntValue)).waypointIndicesList(getUpdatedWaypointIndicesList(routeOptions.waypointIndicesList(), iIntValue)).unrecognizedJsonProperties(getUpdatedUnrecognizedJsonProperties(routeOptions.getUnrecognizedJsonProperties(), iIntValue));
            if (Intrinsics.e(routeOptions.profile(), "driving") || Intrinsics.e(routeOptions.profile(), DirectionsCriteria.PROFILE_DRIVING_TRAFFIC)) {
                List<Integer> listQ = f.q(locationMatcherResult.getZLevel());
                List<Integer> listLayersList = routeOptions.layersList();
                if (listLayersList != null) {
                    listQ.addAll(listLayersList.subList(iIntValue, listCoordinatesList.size()));
                } else {
                    while (listQ.size() < iIntValue2 + 1) {
                        listQ.add(null);
                    }
                }
                Unit unit2 = Unit.f48771a;
                builder.layersList(listQ);
            }
            builder.arriveBy(null);
            builder.departAt(null);
            RouteOptions routeOptionsBuild = builder.build();
            Intrinsics.i(routeOptionsBuild, "optionsBuilder.build()");
            return new RouteOptionsResult.Success(routeOptionsBuild);
        } catch (Exception e7) {
            LoggerProviderKt.logE("routeOptions=[" + routeOptions + ']', "RouteOptionsUpdater");
            LoggerProviderKt.logE("locationMatcherResult=[" + locationMatcherResult + ']', "RouteOptionsUpdater");
            LoggerProviderKt.logE("routeProgress=[" + routeProgress + ']', "RouteOptionsUpdater");
            throw e7;
        }
    }
}
