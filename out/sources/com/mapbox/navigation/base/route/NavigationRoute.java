package com.mapbox.navigation.base.route;

import com.mapbox.api.directions.v5.models.Closure;
import com.mapbox.api.directions.v5.models.DirectionsResponse;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.DirectionsWaypoint;
import com.mapbox.api.directions.v5.models.RouteLeg;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.LoggingLevel;
import com.mapbox.navigation.base.internal.SDKRouteParser;
import com.mapbox.navigation.base.internal.factory.RoadObjectFactory;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.base.trip.model.roadobject.UpcomingRoadObject;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.navigator.RouteInterface;
import com.mapbox.navigator.UpcomingRouteAlert;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u0001?B9\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eBM\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0010\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u0012JM\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010=\u001a\u00020\u0005H\u0016J\b\u0010>\u001a\u00020\u001dH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R \u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010%R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u0010¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R#\u00102\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b4\u0010%¨\u0006@"}, d2 = {"Lcom/mapbox/navigation/base/route/NavigationRoute;", "", "directionsResponse", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "routeIndex", "", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "directionsRoute", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "nativeRoute", "Lcom/mapbox/navigator/RouteInterface;", "expirationTimeElapsedSeconds", "", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;ILcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Lcom/mapbox/navigator/RouteInterface;Ljava/lang/Long;)V", "unavoidableClosures", "", "Lcom/mapbox/api/directions/v5/models/Closure;", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;ILcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/api/directions/v5/models/DirectionsRoute;Lcom/mapbox/navigator/RouteInterface;Ljava/util/List;Ljava/lang/Long;)V", "getDirectionsResponse", "()Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "getDirectionsRoute", "()Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "getExpirationTimeElapsedSeconds$libnavigation_base_release", "()Ljava/lang/Long;", "setExpirationTimeElapsedSeconds$libnavigation_base_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "id", "", "getId", "()Ljava/lang/String;", "getNativeRoute$libnavigation_base_release", "()Lcom/mapbox/navigator/RouteInterface;", "nativeWaypoints", "Lcom/mapbox/navigation/base/internal/route/Waypoint;", "getNativeWaypoints$libnavigation_base_release", "()Ljava/util/List;", "origin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "getOrigin", "()Lcom/mapbox/navigation/base/route/RouterOrigin;", "getRouteIndex", "()I", "getRouteOptions", "()Lcom/mapbox/api/directions/v5/models/RouteOptions;", "getUnavoidableClosures$libnavigation_base_release", "upcomingRoadObjects", "Lcom/mapbox/navigation/base/trip/model/roadobject/UpcomingRoadObject;", "getUpcomingRoadObjects", Constants.RouteResponse.KEY_WAYPOINTS, "Lcom/mapbox/api/directions/v5/models/DirectionsWaypoint;", "getWaypoints", "waypoints$delegate", "Lkotlin/Lazy;", "copy", "copy$libnavigation_base_release", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;Lcom/mapbox/api/directions/v5/models/DirectionsRoute;ILcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigator/RouteInterface;Ljava/lang/Long;)Lcom/mapbox/navigation/base/route/NavigationRoute;", "equals", "", "other", "hashCode", "toString", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationRoute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String LOG_CATEGORY = "NavigationRoute";

    @NotNull
    private final DirectionsResponse directionsResponse;

    @NotNull
    private final DirectionsRoute directionsRoute;

    @Nullable
    private Long expirationTimeElapsedSeconds;

    @NotNull
    private final String id;

    @NotNull
    private final RouteInterface nativeRoute;

    @NotNull
    private final List<Waypoint> nativeWaypoints;

    @NotNull
    private final RouterOrigin origin;
    private final int routeIndex;

    @NotNull
    private final RouteOptions routeOptions;

    @NotNull
    private final List<List<Closure>> unavoidableClosures;

    @NotNull
    private final List<UpcomingRoadObject> upcomingRoadObjects;

    /* JADX INFO: renamed from: waypoints$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy waypoints;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J?\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JO\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\f\u001a\u00020\rH\u0002¢\u0006\u0002\u0010\u0016JO\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00060\u00182\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0007J&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0007JO\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0014\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0080@ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/base/route/NavigationRoute$Companion;", "", "()V", "LOG_CATEGORY", "", "create", "", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "directionsResponse", "Lcom/mapbox/api/directions/v5/models/DirectionsResponse;", "routeOptions", "Lcom/mapbox/api/directions/v5/models/RouteOptions;", "routeParser", "Lcom/mapbox/navigation/base/internal/SDKRouteParser;", "routerOrigin", "Lcom/mapbox/navigation/base/route/RouterOrigin;", "responseTimeElapsedSeconds", "", "create$libnavigation_base_release", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;Lcom/mapbox/api/directions/v5/models/RouteOptions;Lcom/mapbox/navigation/base/internal/SDKRouteParser;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/Long;)Ljava/util/List;", "directionsResponseJson", "routeOptionsUrlString", "(Lcom/mapbox/api/directions/v5/models/DirectionsResponse;Ljava/lang/String;Lcom/mapbox/api/directions/v5/models/RouteOptions;Ljava/lang/String;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/Long;Lcom/mapbox/navigation/base/internal/SDKRouteParser;)Ljava/util/List;", "expected", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigator/RouteInterface;", "optimiseMemory", "", "(Lcom/mapbox/bindgen/Expected;Lcom/mapbox/api/directions/v5/models/DirectionsResponse;Lcom/mapbox/api/directions/v5/models/RouteOptions;Ljava/lang/Long;Z)Ljava/util/List;", "routeRequestUrl", "createAsync", "Lcom/mapbox/bindgen/DataRef;", "createAsync$libnavigation_base_release", "(Lcom/mapbox/bindgen/DataRef;Ljava/lang/String;Lcom/mapbox/navigation/base/route/RouterOrigin;Ljava/lang/Long;Lcom/mapbox/navigation/base/internal/SDKRouteParser;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        static /* synthetic */ List create$default(Companion companion, DirectionsResponse directionsResponse, String str, RouteOptions routeOptions, String str2, RouterOrigin routerOrigin, Long l6, SDKRouteParser sDKRouteParser, int i7, Object obj) {
            return companion.create(directionsResponse, str, routeOptions, str2, routerOrigin, l6, (i7 & 64) != 0 ? SDKRouteParser.INSTANCE.getDefault() : sDKRouteParser);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: create$lambda-2, reason: not valid java name */
        public static final List m1974create$lambda2(String error) {
            Intrinsics.j(error, "error");
            LoggerProviderKt.logE(NavigationRoute.LOG_CATEGORY, Intrinsics.s("Failed to parse a route. Reason: ", error));
            return f.k();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: create$lambda-3, reason: not valid java name */
        public static final List m1975create$lambda3(List value) {
            Intrinsics.j(value, "value");
            return value;
        }

        @Deprecated(message = "Navigation route requires RouterOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "create(directionsResponse, routeOptions, routerOrigin)", imports = {}))
        @JvmStatic
        @NotNull
        public final List<NavigationRoute> create(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions) {
            Intrinsics.j(directionsResponse, "directionsResponse");
            Intrinsics.j(routeOptions, "routeOptions");
            return create(directionsResponse, routeOptions, new RouterOrigin.Custom());
        }

        @NotNull
        public final List<NavigationRoute> create$libnavigation_base_release(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions, @NotNull SDKRouteParser routeParser, @NotNull RouterOrigin routerOrigin, @Nullable Long responseTimeElapsedSeconds) {
            Intrinsics.j(directionsResponse, "directionsResponse");
            Intrinsics.j(routeOptions, "routeOptions");
            Intrinsics.j(routeParser, "routeParser");
            Intrinsics.j(routerOrigin, "routerOrigin");
            String json = directionsResponse.toJson();
            Intrinsics.i(json, "directionsResponse.toJson()");
            String string = routeOptions.toUrl("").toString();
            Intrinsics.i(string, "routeOptions.toUrl(\"\").toString()");
            return create(directionsResponse, json, routeOptions, string, routerOrigin, responseTimeElapsedSeconds, routeParser);
        }

        @Nullable
        public final Object createAsync$libnavigation_base_release(@NotNull DataRef dataRef, @NotNull String str, @NotNull RouterOrigin routerOrigin, @Nullable Long l6, @NotNull SDKRouteParser sDKRouteParser, boolean z6, @NotNull Continuation<? super List<NavigationRoute>> continuation) {
            LoggerProviderKt.logI("NavigationRoute.createAsync is called", NavigationRoute.LOG_CATEGORY);
            return o0.e(new NavigationRoute$Companion$createAsync$2(l6, z6, dataRef, sDKRouteParser, str, routerOrigin, null), continuation);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final List<NavigationRoute> create(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions, @NotNull RouterOrigin routerOrigin) {
            Intrinsics.j(directionsResponse, "directionsResponse");
            Intrinsics.j(routeOptions, "routeOptions");
            Intrinsics.j(routerOrigin, "routerOrigin");
            String json = directionsResponse.toJson();
            Intrinsics.i(json, "directionsResponse.toJson()");
            String string = routeOptions.toUrl("").toString();
            Intrinsics.i(string, "routeOptions.toUrl(\"\").toString()");
            return create$default(this, directionsResponse, json, routeOptions, string, routerOrigin, null, null, 64, null);
        }

        @Deprecated(message = "Navigation route requires RouterOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "create(directionsResponseJson, routeRequestUrl, routerOrigin)", imports = {}))
        @JvmStatic
        @NotNull
        public final List<NavigationRoute> create(@NotNull String directionsResponseJson, @NotNull String routeRequestUrl) {
            Intrinsics.j(directionsResponseJson, "directionsResponseJson");
            Intrinsics.j(routeRequestUrl, "routeRequestUrl");
            return create(directionsResponseJson, routeRequestUrl, new RouterOrigin.Custom());
        }

        @JvmStatic
        @NotNull
        public final List<NavigationRoute> create(@NotNull String directionsResponseJson, @NotNull String routeRequestUrl, @NotNull RouterOrigin routerOrigin) throws DirectionsResponseParsingException {
            Intrinsics.j(directionsResponseJson, "directionsResponseJson");
            Intrinsics.j(routeRequestUrl, "routeRequestUrl");
            Intrinsics.j(routerOrigin, "routerOrigin");
            try {
                DirectionsResponse directionsResponse = DirectionsResponse.fromJson(directionsResponseJson);
                Intrinsics.i(directionsResponse, "directionsResponse");
                RouteOptions routeOptionsFromUrl = RouteOptions.fromUrl(new URL(routeRequestUrl));
                Intrinsics.i(routeOptionsFromUrl, "fromUrl(URL(routeRequestUrl))");
                return create$default(this, directionsResponse, directionsResponseJson, routeOptionsFromUrl, routeRequestUrl, routerOrigin, null, null, 64, null);
            } catch (Throwable th) {
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.ERROR)) {
                    LoggerProviderKt.logE("Error parsing directions response", NavigationRoute.LOG_CATEGORY);
                }
                throw new DirectionsResponseParsingException(th);
            }
        }

        private final List<NavigationRoute> create(DirectionsResponse directionsResponse, String directionsResponseJson, RouteOptions routeOptions, String routeOptionsUrlString, RouterOrigin routerOrigin, Long responseTimeElapsedSeconds, SDKRouteParser routeParser) {
            return NavigationRoute.INSTANCE.create(routeParser.parseDirectionsResponse(directionsResponseJson, routeOptionsUrlString, routerOrigin), directionsResponse, routeOptions, responseTimeElapsedSeconds, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<NavigationRoute> create(Expected<String, List<RouteInterface>> expected, DirectionsResponse directionsResponse, RouteOptions routeOptions, Long responseTimeElapsedSeconds, boolean optimiseMemory) {
            Object objFold = expected.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.base.route.a
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return NavigationRoute.Companion.m1974create$lambda2((String) obj);
                }
            }, new Expected.Transformer() { // from class: com.mapbox.navigation.base.route.b
                @Override // com.mapbox.bindgen.Expected.Transformer
                public final Object invoke(Object obj) {
                    return NavigationRoute.Companion.m1975create$lambda3((List) obj);
                }
            });
            Intrinsics.i(objFold, "expected.fold({ error ->…     value\n            })");
            Iterable iterable = (Iterable) objFold;
            ArrayList arrayList = new ArrayList(g.v(iterable, 10));
            int i7 = 0;
            for (Object obj : iterable) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                RouteInterface routeInterface = (RouteInterface) obj;
                DirectionsResponse responseToSaveInRoute = optimiseMemory ? directionsResponse.toBuilder().routes(f.k()).build() : directionsResponse;
                Intrinsics.i(responseToSaveInRoute, "responseToSaveInRoute");
                DirectionsRoute directionsRoute = NavigationRouteEx.getDirectionsRoute(directionsResponse, i7, routeOptions);
                List<DirectionsRoute> listRoutes = directionsResponse.routes();
                Intrinsics.i(listRoutes, "directionsResponse.routes()");
                DirectionsRoute directionsRoute2 = (DirectionsRoute) CollectionsKt___CollectionsKt.j0(listRoutes, i7);
                Integer numRefreshTtl = directionsRoute2 == null ? null : DirectionsRouteEx.refreshTtl(directionsRoute2);
                arrayList.add(new NavigationRoute(responseToSaveInRoute, i7, routeOptions, directionsRoute, routeInterface, (numRefreshTtl == null || responseTimeElapsedSeconds == null) ? null : Long.valueOf(((long) numRefreshTtl.intValue()) + responseTimeElapsedSeconds.longValue())));
                i7 = i8;
            }
            return NavigationRouteEx.cache((List<NavigationRoute>) arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationRoute(@NotNull DirectionsResponse directionsResponse, int i7, @NotNull RouteOptions routeOptions, @NotNull DirectionsRoute directionsRoute, @NotNull RouteInterface nativeRoute, @NotNull List<? extends List<? extends Closure>> unavoidableClosures, @Nullable Long l6) {
        Intrinsics.j(directionsResponse, "directionsResponse");
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(directionsRoute, "directionsRoute");
        Intrinsics.j(nativeRoute, "nativeRoute");
        Intrinsics.j(unavoidableClosures, "unavoidableClosures");
        this.directionsResponse = directionsResponse;
        this.routeIndex = i7;
        this.routeOptions = routeOptions;
        this.directionsRoute = directionsRoute;
        this.nativeRoute = nativeRoute;
        this.unavoidableClosures = unavoidableClosures;
        this.expirationTimeElapsedSeconds = l6;
        String routeId = nativeRoute.getRouteId();
        Intrinsics.i(routeId, "nativeRoute.routeId");
        this.id = routeId;
        com.mapbox.navigator.RouterOrigin routerOrigin = nativeRoute.getRouterOrigin();
        Intrinsics.i(routerOrigin, "nativeRoute.routerOrigin");
        this.origin = com.mapbox.navigation.base.internal.utils.RouterExKt.mapToSdkRouteOrigin(routerOrigin);
        RoadObjectFactory roadObjectFactory = RoadObjectFactory.INSTANCE;
        List<UpcomingRouteAlert> alerts = nativeRoute.getRouteInfo().getAlerts();
        Intrinsics.i(alerts, "nativeRoute.routeInfo.alerts");
        this.upcomingRoadObjects = roadObjectFactory.toUpcomingRoadObjects(alerts);
        this.waypoints = LazyKt__LazyJVMKt.b(new Function0<List<DirectionsWaypoint>>() { // from class: com.mapbox.navigation.base.route.NavigationRoute$waypoints$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final List<DirectionsWaypoint> invoke() {
                if (Intrinsics.e(this.this$0.getRouteOptions().waypointsPerRoute(), Boolean.TRUE)) {
                    return this.this$0.getDirectionsRoute().waypoints() != null ? this.this$0.getDirectionsRoute().waypoints() : this.this$0.getDirectionsResponse().waypoints();
                }
                return this.this$0.getDirectionsResponse().waypoints();
            }
        });
        List<com.mapbox.navigator.Waypoint> waypoints = nativeRoute.getWaypoints();
        Intrinsics.i(waypoints, "nativeRoute.waypoints");
        this.nativeWaypoints = DirectionsRouteEx.mapToSdk(waypoints);
    }

    public static /* synthetic */ NavigationRoute copy$libnavigation_base_release$default(NavigationRoute navigationRoute, DirectionsResponse directionsResponse, DirectionsRoute directionsRoute, int i7, RouteOptions routeOptions, RouteInterface routeInterface, Long l6, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            directionsResponse = navigationRoute.directionsResponse;
        }
        if ((i8 & 2) != 0) {
            directionsRoute = navigationRoute.directionsRoute;
        }
        DirectionsRoute directionsRoute2 = directionsRoute;
        if ((i8 & 4) != 0) {
            i7 = navigationRoute.routeIndex;
        }
        int i9 = i7;
        if ((i8 & 8) != 0) {
            routeOptions = navigationRoute.routeOptions;
        }
        RouteOptions routeOptions2 = routeOptions;
        if ((i8 & 16) != 0) {
            routeInterface = navigationRoute.nativeRoute;
        }
        RouteInterface routeInterface2 = routeInterface;
        if ((i8 & 32) != 0) {
            l6 = navigationRoute.expirationTimeElapsedSeconds;
        }
        return navigationRoute.copy$libnavigation_base_release(directionsResponse, directionsRoute2, i9, routeOptions2, routeInterface2, l6);
    }

    @Deprecated(message = "Navigation route requires RouterOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "create(directionsResponse, routeOptions, routerOrigin)", imports = {}))
    @JvmStatic
    @NotNull
    public static final List<NavigationRoute> create(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions) {
        return INSTANCE.create(directionsResponse, routeOptions);
    }

    @NotNull
    public final NavigationRoute copy$libnavigation_base_release(@NotNull DirectionsResponse directionsResponse, @NotNull DirectionsRoute directionsRoute, int routeIndex, @NotNull RouteOptions routeOptions, @NotNull RouteInterface nativeRoute, @Nullable Long expirationTimeElapsedSeconds) {
        Intrinsics.j(directionsResponse, "directionsResponse");
        Intrinsics.j(directionsRoute, "directionsRoute");
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(nativeRoute, "nativeRoute");
        return NavigationRouteEx.cache(new NavigationRoute(directionsResponse, routeIndex, routeOptions, directionsRoute, nativeRoute, this.unavoidableClosures, expirationTimeElapsedSeconds));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NavigationRoute.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.route.NavigationRoute");
        }
        NavigationRoute navigationRoute = (NavigationRoute) other;
        return Intrinsics.e(this.id, navigationRoute.id) && Intrinsics.e(this.directionsRoute, navigationRoute.directionsRoute) && Intrinsics.e(getWaypoints(), navigationRoute.getWaypoints());
    }

    @NotNull
    public final DirectionsResponse getDirectionsResponse() {
        return this.directionsResponse;
    }

    @NotNull
    public final DirectionsRoute getDirectionsRoute() {
        return this.directionsRoute;
    }

    @Nullable
    /* JADX INFO: renamed from: getExpirationTimeElapsedSeconds$libnavigation_base_release, reason: from getter */
    public final Long getExpirationTimeElapsedSeconds() {
        return this.expirationTimeElapsedSeconds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: getNativeRoute$libnavigation_base_release, reason: from getter */
    public final RouteInterface getNativeRoute() {
        return this.nativeRoute;
    }

    @NotNull
    public final List<Waypoint> getNativeWaypoints$libnavigation_base_release() {
        return this.nativeWaypoints;
    }

    @NotNull
    public final RouterOrigin getOrigin() {
        return this.origin;
    }

    public final int getRouteIndex() {
        return this.routeIndex;
    }

    @NotNull
    public final RouteOptions getRouteOptions() {
        return this.routeOptions;
    }

    @NotNull
    public final List<List<Closure>> getUnavoidableClosures$libnavigation_base_release() {
        return this.unavoidableClosures;
    }

    @NotNull
    public final List<UpcomingRoadObject> getUpcomingRoadObjects() {
        return this.upcomingRoadObjects;
    }

    @Nullable
    public final List<DirectionsWaypoint> getWaypoints() {
        return (List) this.waypoints.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.directionsRoute.hashCode()) * 31;
        List<DirectionsWaypoint> waypoints = getWaypoints();
        return iHashCode + (waypoints != null ? waypoints.hashCode() : 0);
    }

    public final void setExpirationTimeElapsedSeconds$libnavigation_base_release(@Nullable Long l6) {
        this.expirationTimeElapsedSeconds = l6;
    }

    @NotNull
    public String toString() {
        return "NavigationRoute(id=" + this.id + ')';
    }

    @JvmStatic
    @NotNull
    public static final List<NavigationRoute> create(@NotNull DirectionsResponse directionsResponse, @NotNull RouteOptions routeOptions, @NotNull RouterOrigin routerOrigin) {
        return INSTANCE.create(directionsResponse, routeOptions, routerOrigin);
    }

    @Deprecated(message = "Navigation route requires RouterOrigin. If RouterOrigin is not set uses RouterOrigin.Custom()", replaceWith = @ReplaceWith(expression = "create(directionsResponseJson, routeRequestUrl, routerOrigin)", imports = {}))
    @JvmStatic
    @NotNull
    public static final List<NavigationRoute> create(@NotNull String str, @NotNull String str2) {
        return INSTANCE.create(str, str2);
    }

    @JvmStatic
    @NotNull
    public static final List<NavigationRoute> create(@NotNull String str, @NotNull String str2, @NotNull RouterOrigin routerOrigin) {
        return INSTANCE.create(str, str2, routerOrigin);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationRoute(@NotNull DirectionsResponse directionsResponse, int i7, @NotNull RouteOptions routeOptions, @NotNull DirectionsRoute directionsRoute, @NotNull RouteInterface nativeRoute, @Nullable Long l6) {
        List list;
        Intrinsics.j(directionsResponse, "directionsResponse");
        Intrinsics.j(routeOptions, "routeOptions");
        Intrinsics.j(directionsRoute, "directionsRoute");
        Intrinsics.j(nativeRoute, "nativeRoute");
        List<RouteLeg> listLegs = directionsRoute.legs();
        if (listLegs == null) {
            list = null;
        } else {
            List<RouteLeg> list2 = listLegs;
            ArrayList arrayList = new ArrayList(g.v(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                List<Closure> listClosures = ((RouteLeg) it.next()).closures();
                if (listClosures == null) {
                    listClosures = f.k();
                }
                arrayList.add(listClosures);
            }
            list = arrayList;
        }
        this(directionsResponse, i7, routeOptions, directionsRoute, nativeRoute, list == null ? f.k() : list, l6);
    }
}
