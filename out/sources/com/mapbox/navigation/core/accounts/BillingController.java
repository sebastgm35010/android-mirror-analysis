package com.mapbox.navigation.core.accounts;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.common.BillingServiceError;
import com.mapbox.common.BillingServiceErrorCode;
import com.mapbox.common.BillingServiceInterface;
import com.mapbox.common.BillingSessionStatus;
import com.mapbox.common.LoggingLevel;
import com.mapbox.common.OnBillingServiceError;
import com.mapbox.common.SessionSKUIdentifier;
import com.mapbox.common.UserSKUIdentifier;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.internal.extensions.WaypointExKt;
import com.mapbox.navigation.base.internal.route.Waypoint;
import com.mapbox.navigation.base.internal.utils.Constants;
import com.mapbox.navigation.base.internal.utils.RouterExKt;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.arrival.ArrivalProgressObserver;
import com.mapbox.navigation.core.trip.session.NavigationSession;
import com.mapbox.navigation.core.trip.session.NavigationSessionState;
import com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver;
import com.mapbox.navigation.core.trip.session.TripSession;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigation.utils.internal.LoggingLevelUtilKt;
import com.mapbox.turf.TurfConstants;
import com.mapbox.turf.TurfMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\f\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002J5\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0006\u0010!\u001a\u00020\"2\u001d\u0010#\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u001a0$¢\u0006\u0002\b%H\u0002J\u001a\u0010&\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001c2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\n\u0010)\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020\u0013J\u0016\u0010.\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001aJ \u0010/\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J(\u00100\u001a\u0002012\u000e\u00102\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001c2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001cH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/mapbox/navigation/core/accounts/BillingController;", "", "navigationSession", "Lcom/mapbox/navigation/core/trip/session/NavigationSession;", "arrivalProgressObserver", "Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;", "accessToken", "", "tripSession", "Lcom/mapbox/navigation/core/trip/session/TripSession;", "(Lcom/mapbox/navigation/core/trip/session/NavigationSession;Lcom/mapbox/navigation/core/arrival/ArrivalProgressObserver;Ljava/lang/String;Lcom/mapbox/navigation/core/trip/session/TripSession;)V", "arrivalObserver", "com/mapbox/navigation/core/accounts/BillingController$arrivalObserver$1", "Lcom/mapbox/navigation/core/accounts/BillingController$arrivalObserver$1;", "billingService", "Lcom/mapbox/common/BillingServiceInterface;", "navigationSessionStateObserver", "Lcom/mapbox/navigation/core/trip/session/NavigationSessionStateObserver;", "beginBillingSession", "", "skuId", "Lcom/mapbox/common/SessionSKUIdentifier;", "validity", "", "reason", "countWaypointsUpToLegIndex", "", Constants.RouteResponse.KEY_WAYPOINTS, "", "Lcom/mapbox/navigation/base/internal/route/Waypoint;", "initialLegIndex", "getNonServerAddedWaypointsOnRoute", "Lcom/mapbox/geojson/Point;", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "dropCountProvider", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "getRemainingNonEVWaypointsOnRoute", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "getRunningOrPausedSessionSkuId", "handlerError", "error", "Lcom/mapbox/common/BillingServiceError;", "onDestroy", "onExternalRouteSet", "resumeOrBeginBillingSession", "waypointsWithinRange", "", DirectionsCriteria.SOURCE_FIRST, "second", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BillingController {

    @Deprecated
    @NotNull
    private static final String BILLING_EXPLANATION_CATEGORY = "BillingExplanation";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final double MAX_WAYPOINTS_DISTANCE_DIFF_METERS = 100.0d;

    @Deprecated
    @NotNull
    private static final String logCategory = "BillingController";

    @NotNull
    private final String accessToken;

    @NotNull
    private final BillingController$arrivalObserver$1 arrivalObserver;

    @NotNull
    private final ArrivalProgressObserver arrivalProgressObserver;

    @NotNull
    private final BillingServiceInterface billingService;

    @NotNull
    private final NavigationSession navigationSession;

    @NotNull
    private final NavigationSessionStateObserver navigationSessionStateObserver;

    @NotNull
    private final TripSession tripSession;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/core/accounts/BillingController$Companion;", "", "()V", "BILLING_EXPLANATION_CATEGORY", "", "MAX_WAYPOINTS_DISTANCE_DIFF_METERS", "", "logCategory", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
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
            int[] iArr = new int[BillingServiceErrorCode.values().length];
            iArr[BillingServiceErrorCode.RESUME_FAILED.ordinal()] = 1;
            iArr[BillingServiceErrorCode.TOKEN_VALIDATION_FAILED.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\"\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"com/mapbox/navigation/core/accounts/BillingController$getRunningOrPausedSessionSkuId$SkuSessionStatus", "", "skuId", "Lcom/mapbox/common/SessionSKUIdentifier;", "status", "Lcom/mapbox/common/BillingSessionStatus;", "(Lcom/mapbox/common/SessionSKUIdentifier;Lcom/mapbox/common/BillingSessionStatus;)V", "getSkuId", "()Lcom/mapbox/common/SessionSKUIdentifier;", "getStatus", "()Lcom/mapbox/common/BillingSessionStatus;", "component1", "component2", "copy", "(Lcom/mapbox/common/SessionSKUIdentifier;Lcom/mapbox/common/BillingSessionStatus;)Lcom/mapbox/navigation/core/accounts/BillingController$getRunningOrPausedSessionSkuId$SkuSessionStatus;", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class SkuSessionStatus {

        @NotNull
        private final SessionSKUIdentifier skuId;

        @NotNull
        private final BillingSessionStatus status;

        public SkuSessionStatus(@NotNull SessionSKUIdentifier skuId, @NotNull BillingSessionStatus status) {
            Intrinsics.j(skuId, "skuId");
            Intrinsics.j(status, "status");
            this.skuId = skuId;
            this.status = status;
        }

        public static /* synthetic */ SkuSessionStatus copy$default(SkuSessionStatus skuSessionStatus, SessionSKUIdentifier sessionSKUIdentifier, BillingSessionStatus billingSessionStatus, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                sessionSKUIdentifier = skuSessionStatus.skuId;
            }
            if ((i7 & 2) != 0) {
                billingSessionStatus = skuSessionStatus.status;
            }
            return skuSessionStatus.copy(sessionSKUIdentifier, billingSessionStatus);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SessionSKUIdentifier getSkuId() {
            return this.skuId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BillingSessionStatus getStatus() {
            return this.status;
        }

        @NotNull
        public final SkuSessionStatus copy(@NotNull SessionSKUIdentifier skuId, @NotNull BillingSessionStatus status) {
            Intrinsics.j(skuId, "skuId");
            Intrinsics.j(status, "status");
            return new SkuSessionStatus(skuId, status);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkuSessionStatus)) {
                return false;
            }
            SkuSessionStatus skuSessionStatus = (SkuSessionStatus) other;
            return this.skuId == skuSessionStatus.skuId && this.status == skuSessionStatus.status;
        }

        @NotNull
        public final SessionSKUIdentifier getSkuId() {
            return this.skuId;
        }

        @NotNull
        public final BillingSessionStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return (this.skuId.hashCode() * 31) + this.status.hashCode();
        }

        @NotNull
        public String toString() {
            return "SkuSessionStatus(skuId=" + this.skuId + ", status=" + this.status + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.mapbox.navigation.core.accounts.BillingController$arrivalObserver$1, com.mapbox.navigation.core.arrival.ArrivalObserver] */
    public BillingController(@NotNull NavigationSession navigationSession, @NotNull ArrivalProgressObserver arrivalProgressObserver, @NotNull String accessToken, @NotNull TripSession tripSession) {
        Intrinsics.j(navigationSession, "navigationSession");
        Intrinsics.j(arrivalProgressObserver, "arrivalProgressObserver");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(tripSession, "tripSession");
        this.navigationSession = navigationSession;
        this.arrivalProgressObserver = arrivalProgressObserver;
        this.accessToken = accessToken;
        this.tripSession = tripSession;
        this.billingService = BillingServiceProvider.INSTANCE.getInstance();
        NavigationSessionStateObserver navigationSessionStateObserver = new NavigationSessionStateObserver() { // from class: com.mapbox.navigation.core.accounts.d
            @Override // com.mapbox.navigation.core.trip.session.NavigationSessionStateObserver
            public final void onNavigationSessionStateChanged(NavigationSessionState navigationSessionState) {
                BillingController.m1991navigationSessionStateObserver$lambda3(this.f45201a, navigationSessionState);
            }
        };
        this.navigationSessionStateObserver = navigationSessionStateObserver;
        ?? r6 = new ArrivalObserver() { // from class: com.mapbox.navigation.core.accounts.BillingController$arrivalObserver$1
            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
                Intrinsics.j(routeProgress, "routeProgress");
            }

            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
                Intrinsics.j(routeLegProgress, "routeLegProgress");
                SessionSKUIdentifier runningOrPausedSessionSkuId = this.this$0.getRunningOrPausedSessionSkuId();
                SessionSKUIdentifier sessionSKUIdentifier = SessionSKUIdentifier.NAV2_SES_TRIP;
                if (runningOrPausedSessionSkuId == sessionSKUIdentifier) {
                    this.this$0.beginBillingSession(sessionSKUIdentifier, 0L, "Nav SDK switched to the next route leg");
                    return;
                }
                throw new IllegalStateException(f.h("\n                    |Next route leg started while an active guidance session is not running.\n                    |Actual active SKU: " + runningOrPausedSessionSkuId + "\n                ", null, 1, null).toString());
            }

            @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
            public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
                Intrinsics.j(routeProgress, "routeProgress");
            }
        };
        this.arrivalObserver = r6;
        navigationSession.registerNavigationSessionStateObserver$libnavigation_core_release(navigationSessionStateObserver);
        arrivalProgressObserver.registerObserver(r6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginBillingSession(SessionSKUIdentifier skuId, long validity, String reason) {
        SessionSKUIdentifier runningOrPausedSessionSkuId = getRunningOrPausedSessionSkuId();
        if (runningOrPausedSessionSkuId != null) {
            this.billingService.stopBillingSession(runningOrPausedSessionSkuId);
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                LoggerProviderKt.logI(BillingControllerKt.getPublicName(runningOrPausedSessionSkuId) + " has been stopped because " + reason, BILLING_EXPLANATION_CATEGORY);
            }
        }
        this.billingService.beginBillingSession(this.accessToken, "", skuId, new OnBillingServiceError() { // from class: com.mapbox.navigation.core.accounts.a
            @Override // com.mapbox.common.OnBillingServiceError
            public final void run(BillingServiceError billingServiceError) {
                BillingController.m1990beginBillingSession$lambda11(this.f45195a, billingServiceError);
            }
        }, validity);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI(BillingControllerKt.getPublicName(skuId) + " has been started because " + reason, BILLING_EXPLANATION_CATEGORY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: beginBillingSession$lambda-11, reason: not valid java name */
    public static final void m1990beginBillingSession$lambda11(BillingController this$0, BillingServiceError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.i(it, "it");
        this$0.handlerError(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int countWaypointsUpToLegIndex(List<Waypoint> waypoints, int initialLegIndex) {
        if (initialLegIndex >= waypoints.size()) {
            return 1;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 <= initialLegIndex) {
            if (WaypointExKt.isLegWaypoint(waypoints.get(i8))) {
                i7++;
            }
            i8++;
        }
        return i8;
    }

    private final List<Point> getNonServerAddedWaypointsOnRoute(NavigationRoute navigationRoute, Function1<? super List<Waypoint>, Integer> dropCountProvider) {
        List<Waypoint> listInternalWaypoints = RouterExKt.internalWaypoints(navigationRoute);
        List listA0 = CollectionsKt___CollectionsKt.a0(listInternalWaypoints, ((Number) dropCountProvider.invoke(listInternalWaypoints)).intValue());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!WaypointExKt.isServerAddedWaypoint((Waypoint) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Waypoint) it.next()).getLocation());
        }
        return arrayList2;
    }

    private final List<Point> getRemainingNonEVWaypointsOnRoute(final RouteProgress routeProgress) {
        if (routeProgress == null) {
            return null;
        }
        return getNonServerAddedWaypointsOnRoute(routeProgress.getNavigationRoute(), new Function1<List<? extends Waypoint>, Integer>() { // from class: com.mapbox.navigation.core.accounts.BillingController.getRemainingNonEVWaypointsOnRoute.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Integer invoke(@NotNull List<Waypoint> getNonServerAddedWaypointsOnRoute) {
                Intrinsics.j(getNonServerAddedWaypointsOnRoute, "$this$getNonServerAddedWaypointsOnRoute");
                return Integer.valueOf(kotlin.ranges.d.f(getNonServerAddedWaypointsOnRoute.size() - routeProgress.getRemainingWaypoints(), 1));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SessionSKUIdentifier getRunningOrPausedSessionSkuId() {
        List<SessionSKUIdentifier> listN = kotlin.collections.f.n(SessionSKUIdentifier.NAV2_SES_TRIP, SessionSKUIdentifier.NAV2_SES_FDTRIP);
        ArrayList arrayList = new ArrayList(g.v(listN, 10));
        for (SessionSKUIdentifier sessionSKUIdentifier : listN) {
            BillingSessionStatus sessionStatus = this.billingService.getSessionStatus(sessionSKUIdentifier);
            Intrinsics.i(sessionStatus, "billingService.getSessionStatus(skuId)");
            arrayList.add(new SkuSessionStatus(sessionSKUIdentifier, sessionStatus));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((SkuSessionStatus) obj).getStatus() != BillingSessionStatus.NO_SESSION) {
                arrayList2.add(obj);
            }
        }
        if (!(arrayList2.size() <= 1)) {
            throw new IllegalStateException(Intrinsics.s("More than one session is active or paused: ", arrayList).toString());
        }
        SkuSessionStatus skuSessionStatus = (SkuSessionStatus) CollectionsKt___CollectionsKt.i0(arrayList2);
        if (skuSessionStatus == null) {
            return null;
        }
        return skuSessionStatus.getSkuId();
    }

    private final void handlerError(BillingServiceError error) {
        BillingServiceErrorCode code = error.getCode();
        int i7 = code == null ? -1 : WhenMappings.$EnumSwitchMapping$0[code.ordinal()];
        if (i7 == -1) {
            throw new IllegalArgumentException(error.toString());
        }
        if (i7 == 1 || i7 == 2) {
            String string = error.toString();
            Intrinsics.i(string, "error.toString()");
            LoggerProviderKt.logW(string, logCategory);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navigationSessionStateObserver$lambda-3, reason: not valid java name */
    public static final void m1991navigationSessionStateObserver$lambda3(final BillingController this$0, NavigationSessionState navigationSessionState) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(navigationSessionState, "navigationSessionState");
        if (!Intrinsics.e(navigationSessionState, NavigationSessionState.Idle.INSTANCE)) {
            this$0.billingService.triggerUserBillingEvent(this$0.accessToken, "", UserSKUIdentifier.NAV2_SES_MAU, new OnBillingServiceError() { // from class: com.mapbox.navigation.core.accounts.c
                @Override // com.mapbox.common.OnBillingServiceError
                public final void run(BillingServiceError billingServiceError) {
                    BillingController.m1992navigationSessionStateObserver$lambda3$lambda0(this.f45200a, billingServiceError);
                }
            });
        }
        if (!(navigationSessionState instanceof NavigationSessionState.Idle)) {
            if (navigationSessionState instanceof NavigationSessionState.FreeDrive) {
                this$0.resumeOrBeginBillingSession(SessionSKUIdentifier.NAV2_SES_FDTRIP, TimeUnit.HOURS.toMillis(1L), "Nav SDK is in free drive state");
                return;
            } else {
                if (navigationSessionState instanceof NavigationSessionState.ActiveGuidance) {
                    this$0.resumeOrBeginBillingSession(SessionSKUIdentifier.NAV2_SES_TRIP, 0L, "Nav SDK is in Active Guidance state");
                    return;
                }
                return;
            }
        }
        SessionSKUIdentifier runningOrPausedSessionSkuId = this$0.getRunningOrPausedSessionSkuId();
        if (runningOrPausedSessionSkuId == null) {
            return;
        }
        this$0.billingService.pauseBillingSession(runningOrPausedSessionSkuId);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI(Intrinsics.s(BillingControllerKt.getPublicName(runningOrPausedSessionSkuId), " has been paused because Nav SDK is in Idle state"), BILLING_EXPLANATION_CATEGORY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navigationSessionStateObserver$lambda-3$lambda-0, reason: not valid java name */
    public static final void m1992navigationSessionStateObserver$lambda3$lambda0(BillingController this$0, BillingServiceError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.i(it, "it");
        this$0.handlerError(it);
    }

    private final void resumeOrBeginBillingSession(final SessionSKUIdentifier skuId, final long validity, final String reason) {
        SessionSKUIdentifier runningOrPausedSessionSkuId = getRunningOrPausedSessionSkuId();
        if (runningOrPausedSessionSkuId == skuId) {
            this.billingService.resumeBillingSession(runningOrPausedSessionSkuId, new OnBillingServiceError() { // from class: com.mapbox.navigation.core.accounts.b
                @Override // com.mapbox.common.OnBillingServiceError
                public final void run(BillingServiceError billingServiceError) {
                    BillingController.m1993resumeOrBeginBillingSession$lambda9(this.f45196a, skuId, validity, reason, billingServiceError);
                }
            });
        } else {
            beginBillingSession(skuId, validity, reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: resumeOrBeginBillingSession$lambda-9, reason: not valid java name */
    public static final void m1993resumeOrBeginBillingSession$lambda9(BillingController this$0, SessionSKUIdentifier skuId, long j7, String reason, BillingServiceError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(skuId, "$skuId");
        Intrinsics.j(reason, "$reason");
        Intrinsics.i(it, "it");
        this$0.handlerError(it);
        if (it.getCode() != BillingServiceErrorCode.RESUME_FAILED) {
            if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                LoggerProviderKt.logI(BillingControllerKt.getPublicName(skuId) + " has ben resumed because " + reason, BILLING_EXPLANATION_CATEGORY);
                return;
            }
            return;
        }
        LoggerProviderKt.logW("Session resumption failed, starting a new one instead.", logCategory);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI("Failed to resume " + BillingControllerKt.getPublicName(skuId) + '(' + ((Object) it.getMessage()) + ").", BILLING_EXPLANATION_CATEGORY);
        }
        this$0.beginBillingSession(skuId, j7, reason);
    }

    private final boolean waypointsWithinRange(List<Point> first, List<Point> second) {
        List<Point> list;
        List<Point> list2 = first;
        if (list2 == null || list2.isEmpty() || (list = second) == null || list.isEmpty() || first.size() != second.size()) {
            return false;
        }
        int i7 = 0;
        for (Object obj : first) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                kotlin.collections.f.u();
            }
            if (TurfMeasurement.distance((Point) obj, second.get(i7), TurfConstants.UNIT_METRES) > 100.0d) {
                return false;
            }
            i7 = i8;
        }
        return true;
    }

    public final void onDestroy() {
        this.navigationSession.unregisterNavigationSessionStateObserver$libnavigation_core_release(this.navigationSessionStateObserver);
        this.arrivalProgressObserver.unregisterObserver(this.arrivalObserver);
        SessionSKUIdentifier runningOrPausedSessionSkuId = getRunningOrPausedSessionSkuId();
        if (runningOrPausedSessionSkuId == null) {
            return;
        }
        this.billingService.stopBillingSession(runningOrPausedSessionSkuId);
        if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
            LoggerProviderKt.logI(Intrinsics.s(BillingControllerKt.getPublicName(runningOrPausedSessionSkuId), " has been stopped because Nav SDK is destroyed"), BILLING_EXPLANATION_CATEGORY);
        }
    }

    public final void onExternalRouteSet(@NotNull NavigationRoute navigationRoute, final int initialLegIndex) {
        Intrinsics.j(navigationRoute, "navigationRoute");
        SessionSKUIdentifier runningOrPausedSessionSkuId = getRunningOrPausedSessionSkuId();
        SessionSKUIdentifier sessionSKUIdentifier = SessionSKUIdentifier.NAV2_SES_TRIP;
        if (runningOrPausedSessionSkuId == sessionSKUIdentifier) {
            List<Point> remainingNonEVWaypointsOnRoute = getRemainingNonEVWaypointsOnRoute(this.tripSession.getRouteProgress());
            List<Point> nonServerAddedWaypointsOnRoute = getNonServerAddedWaypointsOnRoute(navigationRoute, new Function1<List<? extends Waypoint>, Integer>() { // from class: com.mapbox.navigation.core.accounts.BillingController$onExternalRouteSet$newWaypoints$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Integer invoke(@NotNull List<Waypoint> getNonServerAddedWaypointsOnRoute) {
                    Intrinsics.j(getNonServerAddedWaypointsOnRoute, "$this$getNonServerAddedWaypointsOnRoute");
                    return Integer.valueOf(this.this$0.countWaypointsUpToLegIndex(getNonServerAddedWaypointsOnRoute, initialLegIndex));
                }
            });
            if (waypointsWithinRange(remainingNonEVWaypointsOnRoute, nonServerAddedWaypointsOnRoute)) {
                return;
            }
            boolean z6 = this.billingService.getSessionStatus(sessionSKUIdentifier) == BillingSessionStatus.SESSION_PAUSED;
            beginBillingSession(sessionSKUIdentifier, 0L, "destination has been changed. Old waypoints: " + remainingNonEVWaypointsOnRoute + ",new waypoints: " + nonServerAddedWaypointsOnRoute);
            if (z6) {
                this.billingService.pauseBillingSession(sessionSKUIdentifier);
                if (LoggingLevelUtilKt.accepts(LoggerProviderKt.logLevel(), LoggingLevel.INFO)) {
                    LoggerProviderKt.logI(Intrinsics.s(BillingControllerKt.getPublicName(runningOrPausedSessionSkuId), " has been paused because it used to be paused before destinations update"), BILLING_EXPLANATION_CATEGORY);
                }
            }
        }
    }
}
