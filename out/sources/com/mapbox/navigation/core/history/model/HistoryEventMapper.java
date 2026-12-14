package com.mapbox.navigation.core.history.model;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.core.navigator.LocationEx;
import com.mapbox.navigator.FixLocation;
import com.mapbox.navigator.GetStatusHistoryRecord;
import com.mapbox.navigator.HistoryRecord;
import com.mapbox.navigator.HistoryRecordType;
import com.mapbox.navigator.PushHistoryRecord;
import com.mapbox.navigator.RouterOrigin;
import com.mapbox.navigator.SetRouteHistoryRecord;
import com.mapbox.navigator.UpdateLocationHistoryRecord;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u001a\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0003J\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010!\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0003J\u0018\u0010\"\u001a\u00020#2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0002J$\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\n\u0010(\u001a\u00060)j\u0002`*H\u0002¨\u0006,"}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryEventMapper;", "", "()V", "addWaypointNames", "", "response", "map", "Lcom/mapbox/navigation/core/history/model/HistoryEvent;", "historyRecord", "Lcom/mapbox/navigator/HistoryRecord;", "mapGetStatus", "Lcom/mapbox/navigation/core/history/model/HistoryEventGetStatus;", "eventTimestamp", "", "getStatus", "Lcom/mapbox/navigator/GetStatusHistoryRecord;", "mapNavigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "setRoute", "Lcom/mapbox/navigator/SetRouteHistoryRecord;", "mapPushHistoryRecord", "Lcom/mapbox/navigation/core/history/model/HistoryEventPushHistoryRecord;", "pushHistoryRecord", "Lcom/mapbox/navigator/PushHistoryRecord;", "mapSetRoute", "Lcom/mapbox/navigation/core/history/model/HistoryEventSetRoute;", "mapToGeometry", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "mapToHistoryWaypoints", "", "Lcom/mapbox/navigation/core/history/model/HistoryWaypoint;", "navigationRoute", "mapToProfile", "mapUpdateLocation", "Lcom/mapbox/navigation/core/history/model/HistoryEventUpdateLocation;", "updateLocation", "Lcom/mapbox/navigator/UpdateLocationHistoryRecord;", "retrieveNavigationRoute", "jsonResponse", "noOptionsException", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HistoryEventMapper {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "HistoryEventMapper";

    @Deprecated
    @NotNull
    private static final String NAME_JSON_KEY = "name";

    @Deprecated
    private static final double NANOS_PER_SECOND = 1.0E-9d;

    @Deprecated
    @NotNull
    private static final String WAYPOINTS_JSON_KEY = "waypoints";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/history/model/HistoryEventMapper$Companion;", "", "()V", "LOG_CATEGORY", "", "NAME_JSON_KEY", "NANOS_PER_SECOND", "", "WAYPOINTS_JSON_KEY", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HistoryRecordType.values().length];
            iArr[HistoryRecordType.UPDATE_LOCATION.ordinal()] = 1;
            iArr[HistoryRecordType.GET_STATUS.ordinal()] = 2;
            iArr[HistoryRecordType.SET_ROUTE.ordinal()] = 3;
            iArr[HistoryRecordType.PUSH_HISTORY.ordinal()] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.history.model.HistoryEventMapper$retrieveNavigationRoute$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/mapbox/navigation/base/route/NavigationRoute;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.core.history.model.HistoryEventMapper$retrieveNavigationRoute$1", f = "HistoryEventMapper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super NavigationRoute>, Object> {
        final /* synthetic */ DirectionsResponse $directionsResponse;
        final /* synthetic */ RouteOptions $routeOptions;
        final /* synthetic */ SetRouteHistoryRecord $setRoute;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DirectionsResponse directionsResponse, RouteOptions routeOptions, SetRouteHistoryRecord setRouteHistoryRecord, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$directionsResponse = directionsResponse;
            this.$routeOptions = routeOptions;
            this.$setRoute = setRouteHistoryRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$directionsResponse, this.$routeOptions, this.$setRoute, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            NavigationRoute.Companion companion = NavigationRoute.INSTANCE;
            DirectionsResponse directionsResponse = this.$directionsResponse;
            Intrinsics.i(directionsResponse, "directionsResponse");
            RouteOptions routeOptions = this.$routeOptions;
            RouterOrigin origin = this.$setRoute.getOrigin();
            Intrinsics.i(origin, "setRoute.origin");
            return CollectionsKt___CollectionsKt.g0(companion.create(directionsResponse, routeOptions, RouterExKt.mapToSdkRouteOrigin(origin)));
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super NavigationRoute> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    private final String addWaypointNames(String response) {
        JsonArray asJsonArray;
        JsonObject jsonObject = (JsonObject) new GsonBuilder().create().fromJson(response, JsonObject.class);
        ArrayList<JsonObject> arrayList = null;
        if (jsonObject != null && (asJsonArray = jsonObject.getAsJsonArray("waypoints")) != null) {
            arrayList = new ArrayList(g.v(asJsonArray, 10));
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getAsJsonObject());
            }
        }
        if (arrayList != null) {
            for (JsonObject jsonObject2 : arrayList) {
                if (!jsonObject2.has("name")) {
                    jsonObject2.addProperty("name", "");
                }
            }
        }
        String string = jsonObject.toString();
        Intrinsics.i(string, "jsonObject.toString()");
        return string;
    }

    private final GetStatusHistoryEvent mapGetStatus(double eventTimestamp, GetStatusHistoryRecord getStatus) {
        return new GetStatusHistoryEvent(eventTimestamp, getStatus.getMonotonicTimestampNanoseconds());
    }

    private final NavigationRoute mapNavigationRoute(SetRouteHistoryRecord setRoute) {
        String routeResponse = setRoute.getRouteResponse();
        if (routeResponse == null || routeResponse.length() == 0 || Intrinsics.e(routeResponse, "{}")) {
            return null;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("request URL or route options of set route history event cannot be null or empty");
        try {
            return retrieveNavigationRoute(routeResponse, setRoute, illegalArgumentException);
        } catch (Throwable th) {
            if (th == illegalArgumentException) {
                throw th;
            }
            try {
                return retrieveNavigationRoute(addWaypointNames(routeResponse), setRoute, illegalArgumentException);
            } catch (Throwable th2) {
                if (th2 == illegalArgumentException) {
                    throw th2;
                }
                DirectionsRoute directionsRouteBuild = DirectionsRoute.fromJson(routeResponse).toBuilder().routeIndex("0").build();
                Intrinsics.i(directionsRouteBuild, "fromJson(response).toBui…                 .build()");
                RouterOrigin origin = setRoute.getOrigin();
                Intrinsics.i(origin, "setRoute.origin");
                return NavigationRouteEx.toNavigationRoute(directionsRouteBuild, RouterExKt.mapToSdkRouteOrigin(origin));
            }
        }
    }

    private final HistoryEventPushHistoryRecord mapPushHistoryRecord(double eventTimestamp, PushHistoryRecord pushHistoryRecord) {
        String type = pushHistoryRecord.getType();
        Intrinsics.i(type, "pushHistoryRecord.type");
        String properties = pushHistoryRecord.getProperties();
        Intrinsics.i(properties, "pushHistoryRecord.properties");
        return new HistoryEventPushHistoryRecord(eventTimestamp, type, properties);
    }

    private final SetRouteHistoryEvent mapSetRoute(double eventTimestamp, SetRouteHistoryRecord setRoute) {
        NavigationRoute navigationRouteMapNavigationRoute = mapNavigationRoute(setRoute);
        return new SetRouteHistoryEvent(eventTimestamp, navigationRouteMapNavigationRoute, setRoute.getRouteIndex(), setRoute.getLegIndex(), mapToProfile(navigationRouteMapNavigationRoute == null ? null : navigationRouteMapNavigationRoute.getRouteOptions()), mapToGeometry(navigationRouteMapNavigationRoute != null ? navigationRouteMapNavigationRoute.getRouteOptions() : null), mapToHistoryWaypoints(navigationRouteMapNavigationRoute));
    }

    @DirectionsCriteria.GeometriesCriteria
    private final String mapToGeometry(RouteOptions routeOptions) {
        String strGeometries;
        return (routeOptions == null || (strGeometries = routeOptions.geometries()) == null) ? DirectionsCriteria.GEOMETRY_POLYLINE6 : strGeometries;
    }

    private final List<ActiveGuidanceOptionsWaypoint> mapToHistoryWaypoints(NavigationRoute navigationRoute) {
        List<Waypoint> listInternalWaypoints;
        ArrayList arrayList = null;
        if (navigationRoute != null && (listInternalWaypoints = RouterExKt.internalWaypoints(navigationRoute)) != null) {
            List<Waypoint> list = listInternalWaypoints;
            arrayList = new ArrayList(g.v(list, 10));
            for (Waypoint waypoint : list) {
                arrayList.add(new ActiveGuidanceOptionsWaypoint(waypoint.getLocation(), waypoint.getType() == 2));
            }
        }
        return arrayList == null ? f.k() : arrayList;
    }

    @DirectionsCriteria.ProfileCriteria
    private final String mapToProfile(RouteOptions routeOptions) {
        String strProfile;
        return (routeOptions == null || (strProfile = routeOptions.profile()) == null) ? DirectionsCriteria.PROFILE_DRIVING_TRAFFIC : strProfile;
    }

    private final UpdateLocationHistoryEvent mapUpdateLocation(double eventTimestamp, UpdateLocationHistoryRecord updateLocation) {
        FixLocation location = updateLocation.getLocation();
        Intrinsics.i(location, "updateLocation.location");
        return new UpdateLocationHistoryEvent(eventTimestamp, LocationEx.toLocation(location));
    }

    private final NavigationRoute retrieveNavigationRoute(String jsonResponse, SetRouteHistoryRecord setRoute, IllegalArgumentException noOptionsException) {
        DirectionsResponse directionsResponseFromJson = DirectionsResponse.fromJson(jsonResponse);
        String routeRequest = setRoute.getRouteRequest();
        RouteOptions routeOptionsFromUrl = (routeRequest == null || routeRequest.length() == 0) ? null : RouteOptions.fromUrl(new URL(routeRequest));
        if (routeOptionsFromUrl == null) {
            List<DirectionsRoute> listRoutes = directionsResponseFromJson.routes();
            Intrinsics.i(listRoutes, "directionsResponse.routes()");
            DirectionsRoute directionsRoute = (DirectionsRoute) CollectionsKt___CollectionsKt.i0(listRoutes);
            routeOptionsFromUrl = directionsRoute == null ? null : directionsRoute.routeOptions();
            if (routeOptionsFromUrl == null) {
                throw noOptionsException;
            }
        }
        return (NavigationRoute) k.b(null, new AnonymousClass1(directionsResponseFromJson, routeOptionsFromUrl, setRoute, null), 1, null);
    }

    @NotNull
    public final HistoryEvent map(@NotNull HistoryRecord historyRecord) {
        Intrinsics.j(historyRecord, "historyRecord");
        double timestampNanoseconds = historyRecord.getTimestampNanoseconds() * NANOS_PER_SECOND;
        int i7 = WhenMappings.$EnumSwitchMapping$0[historyRecord.getType().ordinal()];
        if (i7 == 1) {
            UpdateLocationHistoryRecord updateLocation = historyRecord.getUpdateLocation();
            Intrinsics.g(updateLocation);
            Intrinsics.i(updateLocation, "historyRecord.updateLocation!!");
            return mapUpdateLocation(timestampNanoseconds, updateLocation);
        }
        if (i7 == 2) {
            GetStatusHistoryRecord getStatus = historyRecord.getGetStatus();
            Intrinsics.g(getStatus);
            Intrinsics.i(getStatus, "historyRecord.getStatus!!");
            return mapGetStatus(timestampNanoseconds, getStatus);
        }
        if (i7 == 3) {
            SetRouteHistoryRecord setRoute = historyRecord.getSetRoute();
            Intrinsics.g(setRoute);
            Intrinsics.i(setRoute, "historyRecord.setRoute!!");
            return mapSetRoute(timestampNanoseconds, setRoute);
        }
        if (i7 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        PushHistoryRecord pushHistory = historyRecord.getPushHistory();
        Intrinsics.g(pushHistory);
        Intrinsics.i(pushHistory, "historyRecord.pushHistory!!");
        return mapPushHistoryRecord(timestampNanoseconds, pushHistory);
    }
}
