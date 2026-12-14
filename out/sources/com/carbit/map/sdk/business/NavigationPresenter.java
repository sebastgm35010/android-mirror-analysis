package com.carbit.map.sdk.business;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.Utils;
import com.carbit.base.utils.NumberUtilsKt;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.entity.NavigationInfo;
import com.carbit.map.sdk.eventbus.MessageEvent;
import com.carbit.map.sdk.eventbus.MessageType;
import com.carbit.map.sdk.listen.OnStartNavigation;
import com.carbit.map.sdk.ui.view.NavigationView;
import com.carbit.map.sdk.utils.DistanceCalculator;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.carbit.map.server.MapResourceUtil;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.android.core.location.LocationEngine;
import com.mapbox.android.core.location.LocationEngineProvider;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.api.directions.v5.models.RouteOptions;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.base.formatter.UnitType;
import com.mapbox.navigation.base.options.HistoryRecorderOptions;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteProgressState;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.MapboxNavigationProvider;
import com.mapbox.navigation.core.arrival.ArrivalObserver;
import com.mapbox.navigation.core.directions.session.RoutesObserver;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.formatter.FormattedDistanceData;
import com.mapbox.navigation.core.formatter.MapboxDistanceFormatter;
import com.mapbox.navigation.core.formatter.MapboxDistanceUtil;
import com.mapbox.navigation.core.history.MapboxHistoryRecorder;
import com.mapbox.navigation.core.history.SaveHistoryCallback;
import com.mapbox.navigation.core.replay.MapboxReplayer;
import com.mapbox.navigation.core.replay.ReplayLocationEngine;
import com.mapbox.navigation.core.replay.history.ReplayEventBase;
import com.mapbox.navigation.core.replay.route.ReplayRouteMapper;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.core.trip.session.LocationObserver;
import com.mapbox.navigation.core.trip.session.OffRouteObserver;
import com.mapbox.navigation.core.trip.session.RouteProgressObserver;
import com.mapbox.navigation.core.trip.session.TripSessionState;
import com.mapbox.navigation.core.trip.session.TripSessionStateObserver;
import com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver;
import com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi;
import com.mapbox.navigation.ui.maneuver.api.RoadShieldCallback;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.PrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.StepDistance;
import com.mapbox.navigation.ui.tripprogress.api.MapboxTripProgressApi;
import com.mapbox.navigation.ui.tripprogress.model.DistanceRemainingFormatter;
import com.mapbox.navigation.ui.tripprogress.model.EstimatedTimeToArrivalFormatter;
import com.mapbox.navigation.ui.tripprogress.model.PercentDistanceTraveledFormatter;
import com.mapbox.navigation.ui.tripprogress.model.TimeRemainingFormatter;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateFormatter;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateValue;
import com.umeng.analytics.pro.bc;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s1;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\u0006\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u001eJ\b\u00109\u001a\u0004\u0018\u00010\tJ\b\u0010:\u001a\u00020;H\u0002J\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=J\u0006\u0010?\u001a\u00020@J\u0006\u0010A\u001a\u00020@J\u000e\u0010B\u001a\u0002072\u0006\u00108\u001a\u00020\u001eJ\u000e\u0010C\u001a\u0002072\u0006\u0010D\u001a\u00020#J\u001e\u0010E\u001a\u0002072\f\u0010F\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010G\u001a\u00020HH\u0007J\u0010\u0010I\u001a\u0002072\u0006\u0010J\u001a\u00020>H\u0002J\u0010\u0010K\u001a\u0002072\b\b\u0002\u0010L\u001a\u00020@R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006M"}, d2 = {"Lcom/carbit/map/sdk/business/NavigationPresenter;", "", "()V", "TAG", "", "arrivalObserver", "com/carbit/map/sdk/business/NavigationPresenter$arrivalObserver$1", "Lcom/carbit/map/sdk/business/NavigationPresenter$arrivalObserver$1;", "formatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "getFormatterOptions", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "formatterOptions$delegate", "Lkotlin/Lazy;", "locationObserver", "com/carbit/map/sdk/business/NavigationPresenter$locationObserver$1", "Lcom/carbit/map/sdk/business/NavigationPresenter$locationObserver$1;", "mOffRouteObserver", "Lcom/mapbox/navigation/core/trip/session/OffRouteObserver;", "maneuverApi", "Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;", "getManeuverApi", "()Lcom/mapbox/navigation/ui/maneuver/api/MapboxManeuverApi;", "maneuverApi$delegate", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxReplay", "Lcom/mapbox/navigation/core/replay/MapboxReplayer;", "navigationObserverList", "Ljava/util/ArrayList;", "Lcom/carbit/map/sdk/business/NavigationObserver;", "Lkotlin/collections/ArrayList;", "navigationSpeechPresenter", "Lcom/carbit/map/sdk/business/NavigationSpeechPresenter;", "onStartNavigation", "Lcom/carbit/map/sdk/listen/OnStartNavigation;", "recordFolder", "roadShieldCallback", "Lcom/mapbox/navigation/ui/maneuver/api/RoadShieldCallback;", "routeProgressObserver", "Lcom/mapbox/navigation/core/trip/session/RouteProgressObserver;", "routesObserver", "Lcom/mapbox/navigation/core/directions/session/RoutesObserver;", "tripProgressValue", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;", "tripSessionStateObserver", "Lcom/mapbox/navigation/core/trip/session/TripSessionStateObserver;", "voiceInstructionsObserver", "Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "voiceInstructionsObserverCallback", "getVoiceInstructionsObserverCallback", "()Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;", "setVoiceInstructionsObserverCallback", "(Lcom/mapbox/navigation/core/trip/session/VoiceInstructionsObserver;)V", "addNavigationObserver", "", "observer", "getDistanceFormatterOptions", "getMapboxTripProgressApi", "Lcom/mapbox/navigation/ui/tripprogress/api/MapboxTripProgressApi;", "getRoute", "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "isNavigation", "", "isNavigationDestroyed", "removeNavigationObserver", "setOnStartNavigationListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "startNavi", MapExtensionsKt.ROUTES_SOURCE, "context", "Landroid/content/Context;", "startSimulation", PlaceTypes.ROUTE, "stopNavi", "withUI", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationPresenter {

    @NotNull
    private static final String TAG = "NavigationPresenter";

    @Nullable
    private static MapboxNavigation mapboxNavigation;

    @Nullable
    private static NavigationSpeechPresenter navigationSpeechPresenter;

    @Nullable
    private static OnStartNavigation onStartNavigation;
    private static String recordFolder;

    @Nullable
    private static TripProgressUpdateValue tripProgressValue;

    @Nullable
    private static VoiceInstructionsObserver voiceInstructionsObserverCallback;

    @NotNull
    public static final NavigationPresenter INSTANCE = new NavigationPresenter();

    @NotNull
    private static final ArrayList<NavigationObserver> navigationObserverList = new ArrayList<>();

    @NotNull
    private static final MapboxReplayer mapboxReplay = new MapboxReplayer();

    @NotNull
    private static final RoutesObserver routesObserver = new RoutesObserver() { // from class: com.carbit.map.sdk.business.a
        @Override // com.mapbox.navigation.core.directions.session.RoutesObserver
        public final void onRoutesChanged(RoutesUpdatedResult routesUpdatedResult) {
            NavigationPresenter.m1367routesObserver$lambda1(routesUpdatedResult);
        }
    };

    /* JADX INFO: renamed from: formatterOptions$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy formatterOptions = LazyKt__LazyJVMKt.b(new Function0<DistanceFormatterOptions>() { // from class: com.carbit.map.sdk.business.NavigationPresenter$formatterOptions$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DistanceFormatterOptions invoke() {
            Application app = Utils.getApp();
            Intrinsics.i(app, "getApp()");
            return new DistanceFormatterOptions.Builder(app).build();
        }
    });

    /* JADX INFO: renamed from: maneuverApi$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy maneuverApi = LazyKt__LazyJVMKt.b(new Function0<MapboxManeuverApi>() { // from class: com.carbit.map.sdk.business.NavigationPresenter$maneuverApi$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MapboxManeuverApi invoke() {
            return new MapboxManeuverApi(new MapboxDistanceFormatter(NavigationPresenter.INSTANCE.getFormatterOptions()), null, null, 6, null);
        }
    });

    @NotNull
    private static final RoadShieldCallback roadShieldCallback = new RoadShieldCallback() { // from class: com.carbit.map.sdk.business.b
        @Override // com.mapbox.navigation.ui.maneuver.api.RoadShieldCallback
        public final void onRoadShields(List list, Map map, Map map2) {
            NavigationPresenter.m1364roadShieldCallback$lambda6(list, map, map2);
        }
    };

    @NotNull
    private static final RouteProgressObserver routeProgressObserver = new RouteProgressObserver() { // from class: com.carbit.map.sdk.business.c
        @Override // com.mapbox.navigation.core.trip.session.RouteProgressObserver
        public final void onRouteProgressChanged(RouteProgress routeProgress) {
            NavigationPresenter.m1365routeProgressObserver$lambda9(routeProgress);
        }
    };

    @NotNull
    private static final NavigationPresenter$locationObserver$1 locationObserver = new LocationObserver() { // from class: com.carbit.map.sdk.business.NavigationPresenter$locationObserver$1
        @Override // com.mapbox.navigation.core.trip.session.LocationObserver
        public void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult) {
            Intrinsics.j(locationMatcherResult, "locationMatcherResult");
            Iterator it = NavigationPresenter.navigationObserverList.iterator();
            while (it.hasNext()) {
                ((NavigationObserver) it.next()).onNewLocationMatcherResult(locationMatcherResult);
            }
        }

        @Override // com.mapbox.navigation.core.trip.session.LocationObserver
        public void onNewRawLocation(@NotNull Location rawLocation) {
            Intrinsics.j(rawLocation, "rawLocation");
            L.d("NavigationPresenter", String.valueOf(rawLocation));
        }
    };

    @NotNull
    private static final VoiceInstructionsObserver voiceInstructionsObserver = new VoiceInstructionsObserver() { // from class: com.carbit.map.sdk.business.d
        @Override // com.mapbox.navigation.core.trip.session.VoiceInstructionsObserver
        public final void onNewVoiceInstructions(VoiceInstructions voiceInstructions) {
            NavigationPresenter.m1370voiceInstructionsObserver$lambda10(voiceInstructions);
        }
    };

    @NotNull
    private static final NavigationPresenter$arrivalObserver$1 arrivalObserver = new ArrivalObserver() { // from class: com.carbit.map.sdk.business.NavigationPresenter$arrivalObserver$1
        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onFinalDestinationArrival(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            L.d(NavigationView.TAG, Intrinsics.s("onFinalDestinationArrival: ", routeProgress.getCurrentState()));
            if (routeProgress.getCurrentState() == RouteProgressState.COMPLETE) {
                kotlinx.coroutines.l.d(s1.f53158b, null, null, new NavigationPresenter$arrivalObserver$1$onFinalDestinationArrival$1(null), 3, null);
            }
        }

        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onNextRouteLegStart(@NotNull RouteLegProgress routeLegProgress) {
            Intrinsics.j(routeLegProgress, "routeLegProgress");
            L.e("terra", Intrinsics.s("routeLegProgress : ", GsonUtils.toJson(routeLegProgress)));
        }

        @Override // com.mapbox.navigation.core.arrival.ArrivalObserver
        public void onWaypointArrival(@NotNull RouteProgress routeProgress) {
            Intrinsics.j(routeProgress, "routeProgress");
            L.e("terra", Intrinsics.s("routeProgress : ", GsonUtils.toJson(routeProgress)));
        }
    };

    @NotNull
    private static final TripSessionStateObserver tripSessionStateObserver = new TripSessionStateObserver() { // from class: com.carbit.map.sdk.business.e
        @Override // com.mapbox.navigation.core.trip.session.TripSessionStateObserver
        public final void onSessionStateChanged(TripSessionState tripSessionState) {
            NavigationPresenter.m1369tripSessionStateObserver$lambda12(tripSessionState);
        }
    };

    @NotNull
    private static final OffRouteObserver mOffRouteObserver = new OffRouteObserver() { // from class: com.carbit.map.sdk.business.f
        @Override // com.mapbox.navigation.core.trip.session.OffRouteObserver
        public final void onOffRouteStateChanged(boolean z6) {
            NavigationPresenter.m1363mOffRouteObserver$lambda13(z6);
        }
    };

    private NavigationPresenter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DistanceFormatterOptions getFormatterOptions() {
        return (DistanceFormatterOptions) formatterOptions.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final MapboxManeuverApi getManeuverApi() {
        return (MapboxManeuverApi) maneuverApi.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final MapboxTripProgressApi getMapboxTripProgressApi() {
        Application app = Utils.getApp();
        Intrinsics.i(app, "getApp()");
        TripProgressUpdateFormatter.Builder builder = new TripProgressUpdateFormatter.Builder(app);
        Application app2 = Utils.getApp();
        Intrinsics.i(app2, "getApp()");
        TripProgressUpdateFormatter.Builder builderPercentRouteTraveledFormatter = builder.timeRemainingFormatter(new TimeRemainingFormatter(app2, null, 2, null)).percentRouteTraveledFormatter(new PercentDistanceTraveledFormatter());
        Application app3 = Utils.getApp();
        Intrinsics.i(app3, "getApp()");
        TripProgressUpdateFormatter.Builder builderEstimatedTimeToArrivalFormatter = builderPercentRouteTraveledFormatter.estimatedTimeToArrivalFormatter(new EstimatedTimeToArrivalFormatter(app3, -1));
        DistanceFormatterOptions distanceFormatterOptions = getDistanceFormatterOptions();
        if (distanceFormatterOptions != null) {
            builderEstimatedTimeToArrivalFormatter.distanceRemainingFormatter(new DistanceRemainingFormatter(distanceFormatterOptions));
        }
        return new MapboxTripProgressApi(builderEstimatedTimeToArrivalFormatter.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mOffRouteObserver$lambda-13, reason: not valid java name */
    public static final void m1363mOffRouteObserver$lambda13(boolean z6) {
        L.d(TAG, Intrinsics.s("onOffRouteStateChanged: ", Boolean.valueOf(z6)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: roadShieldCallback$lambda-6, reason: not valid java name */
    public static final void m1364roadShieldCallback$lambda6(List maneuvers, Map shields, Map errors) {
        Intrinsics.j(maneuvers, "maneuvers");
        Intrinsics.j(shields, "shields");
        Intrinsics.j(errors, "errors");
        if (!maneuvers.isEmpty()) {
            PrimaryManeuver primary = ((Maneuver) maneuvers.get(0)).getPrimary();
            StepDistance stepDistance = ((Maneuver) maneuvers.get(0)).getStepDistance();
            Double distanceRemaining = stepDistance.getDistanceRemaining();
            Double dValueOf = primary.getDegrees() == null ? Double.valueOf(0.0d) : primary.getDegrees();
            String modifier = primary.getModifier();
            String type = primary.getType();
            if (distanceRemaining == null || dValueOf == null || modifier == null || type == null) {
                return;
            }
            double dDoubleValue = dValueOf.doubleValue();
            double dDoubleValue2 = distanceRemaining.doubleValue();
            CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
            TripProgressUpdateValue tripProgressUpdateValue = tripProgressValue;
            Intrinsics.g(tripProgressUpdateValue);
            carbitMapSDK.setNavigationInfo(new NavigationInfo(tripProgressUpdateValue, primary.getText(), dDoubleValue2, dDoubleValue, modifier, type));
            NavigationInfo navigationInfo = carbitMapSDK.getNavigationInfo();
            L.d(TAG, Intrinsics.s("nextDistanceRemaining= ", navigationInfo == null ? null : Integer.valueOf((int) navigationInfo.getNextDistanceRemaining())));
            UnitType unitType = !MapSettingUtil.INSTANCE.isMetricUnits() ? UnitType.IMPERIAL : UnitType.METRIC;
            Application app = Utils.getApp();
            Intrinsics.i(app, "getApp()");
            DistanceFormatterOptions distanceFormatterOptionsBuild = new DistanceFormatterOptions.Builder(app).unitType(unitType).build();
            Double distanceRemaining2 = stepDistance.getDistanceRemaining();
            if (distanceRemaining2 == null) {
                return;
            }
            FormattedDistanceData distance = MapboxDistanceUtil.INSTANCE.formatDistance(distanceRemaining2.doubleValue(), distanceFormatterOptionsBuild.getRoundingIncrement(), distanceFormatterOptionsBuild.getUnitType(), distanceFormatterOptionsBuild.getApplicationContext(), distanceFormatterOptionsBuild.getLocale());
            Iterator<T> it = navigationObserverList.iterator();
            while (it.hasNext()) {
                ((NavigationObserver) it.next()).onHudTextChanged(distance.getDistanceAsString(), distance.getDistanceSuffix(), primary.getText());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x00f1  */
    /* JADX INFO: renamed from: routeProgressObserver$lambda-9, reason: not valid java name */
    public static final void m1365routeProgressObserver$lambda9(RouteProgress routeProgress) {
        String str;
        String strValueOf;
        String strDigits$default;
        String strValueOf2;
        String str2;
        Intrinsics.j(routeProgress, "routeProgress");
        NavigationPresenter navigationPresenter = INSTANCE;
        tripProgressValue = navigationPresenter.getMapboxTripProgressApi().getTripProgress(routeProgress);
        navigationPresenter.getManeuverApi().getManeuvers(routeProgress).onValue(new Expected.Action() { // from class: com.carbit.map.sdk.business.h
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                NavigationPresenter.m1366routeProgressObserver$lambda9$lambda7((List) obj);
            }
        });
        TripProgressUpdateValue tripProgressUpdateValue = tripProgressValue;
        Intrinsics.g(tripProgressUpdateValue);
        L.d(NavigationView.TAG, Intrinsics.s("estimatedTimeToArrival:", Long.valueOf(tripProgressUpdateValue.getEstimatedTimeToArrival())));
        TripProgressUpdateValue tripProgressUpdateValue2 = tripProgressValue;
        Intrinsics.g(tripProgressUpdateValue2);
        double totalTimeRemaining = tripProgressUpdateValue2.getTotalTimeRemaining();
        L.d(NavigationView.TAG, Intrinsics.s("totalTimeRemaining:", Double.valueOf(totalTimeRemaining)));
        TripProgressUpdateValue tripProgressUpdateValue3 = tripProgressValue;
        Intrinsics.g(tripProgressUpdateValue3);
        L.d(NavigationView.TAG, Intrinsics.s("distanceRemaining:", Double.valueOf(tripProgressUpdateValue3.getDistanceRemaining())));
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        TripProgressUpdateValue tripProgressUpdateValue4 = tripProgressValue;
        Intrinsics.g(tripProgressUpdateValue4);
        String arriveTime = simpleDateFormat.format(new Date(tripProgressUpdateValue4.getEstimatedTimeToArrival()));
        DistanceCalculator distanceCalculator = DistanceCalculator.INSTANCE;
        String minute = distanceCalculator.isHours(totalTimeRemaining) ? distanceCalculator.getHour(totalTimeRemaining) + ':' + distanceCalculator.getMinuteForHourFormat(totalTimeRemaining) : distanceCalculator.getMinute(totalTimeRemaining);
        String hourMinuteFormat = distanceCalculator.isHours(totalTimeRemaining) ? distanceCalculator.getHourMinuteFormat(totalTimeRemaining) : distanceCalculator.getMinute(totalTimeRemaining);
        String string = distanceCalculator.isHours(totalTimeRemaining) ? Utils.getApp().getString(R.string.remaining_time_label) : Utils.getApp().getString(R.string.time_unit_minute);
        Intrinsics.i(string, "if (totalTimeRemaining.i….string.time_unit_minute)");
        if (distanceCalculator.isHours(totalTimeRemaining)) {
            if (CarbitMapSDK.INSTANCE.getCircularMeter()) {
                str = bc.aM;
            } else {
                str = "";
            }
        } else if (CarbitMapSDK.INSTANCE.getCircularMeter()) {
            str = "min";
        } else {
            str = "";
        }
        if (MapSettingUtil.INSTANCE.isMetricUnits()) {
            TripProgressUpdateValue tripProgressUpdateValue5 = tripProgressValue;
            Intrinsics.g(tripProgressUpdateValue5);
            String strDigits$default2 = NumberUtilsKt.digits$default(distanceCalculator.mToKm(tripProgressUpdateValue5.getDistanceRemaining()), 1, 0, 2, (Object) null);
            String string2 = Utils.getApp().getString(R.string.distance_unit_km);
            Intrinsics.i(string2, "getApp().getString(R.string.distance_unit_km)");
            if (CarbitMapSDK.INSTANCE.getCircularMeter()) {
                Map<String, String> mapCoverDistance = distanceCalculator.coverDistance(Double.parseDouble(strDigits$default2), true);
                strValueOf2 = String.valueOf(mapCoverDistance.get("distance"));
                strValueOf = String.valueOf(mapCoverDistance.get("unit"));
                strDigits$default = strDigits$default2;
            } else {
                strValueOf = "";
                strDigits$default = strDigits$default2;
                strValueOf2 = strDigits$default;
            }
            str2 = string2;
        } else {
            TripProgressUpdateValue tripProgressUpdateValue6 = tripProgressValue;
            Intrinsics.g(tripProgressUpdateValue6);
            strDigits$default = NumberUtilsKt.digits$default(distanceCalculator.mToMiles(tripProgressUpdateValue6.getDistanceRemaining()), 1, 0, 2, (Object) null);
            String string3 = Utils.getApp().getString(R.string.distance_unit_mile);
            Intrinsics.i(string3, "getApp().getString(R.string.distance_unit_mile)");
            strValueOf = CarbitMapSDK.INSTANCE.getCircularMeter() ? "mi" : "";
            str2 = string3;
            strValueOf2 = strDigits$default;
        }
        for (NavigationObserver navigationObserver : navigationObserverList) {
            navigationObserver.onRouteProgressChanged(routeProgress);
            Intrinsics.i(arriveTime, "arriveTime");
            navigationObserver.onNavigationInfoChanged(arriveTime, minute, hourMinuteFormat, string, str, strDigits$default, str2, strValueOf2, strValueOf);
            string = string;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routeProgressObserver$lambda-9$lambda-7, reason: not valid java name */
    public static final void m1366routeProgressObserver$lambda9$lambda7(List maneuverList) {
        Intrinsics.j(maneuverList, "maneuverList");
        INSTANCE.getManeuverApi().getRoadShields((List<Maneuver>) maneuverList, roadShieldCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: routesObserver$lambda-1, reason: not valid java name */
    public static final void m1367routesObserver$lambda1(RoutesUpdatedResult result) {
        Intrinsics.j(result, "result");
        L.d(TAG, "onRoutesChanged");
        Iterator<T> it = navigationObserverList.iterator();
        while (it.hasNext()) {
            ((NavigationObserver) it.next()).onRoutesChanged(result);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startSimulation(DirectionsRoute route) {
        MapboxReplayer mapboxReplayer = mapboxReplay;
        mapboxReplayer.stop();
        mapboxReplayer.clearEvents();
        List<ReplayEventBase> listMapDirectionsRouteGeometry = new ReplayRouteMapper(null, 1, 0 == true ? 1 : 0).mapDirectionsRouteGeometry(route);
        mapboxReplayer.pushEvents(listMapDirectionsRouteGeometry);
        mapboxReplayer.seekTo((ReplayEventBase) CollectionsKt___CollectionsKt.g0(listMapDirectionsRouteGeometry));
        mapboxReplayer.playbackSpeed(2.0d);
        mapboxReplayer.play();
    }

    public static /* synthetic */ void stopNavi$default(NavigationPresenter navigationPresenter, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = true;
        }
        navigationPresenter.stopNavi(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: stopNavi$lambda-16, reason: not valid java name */
    public static final void m1368stopNavi$lambda16(String str) {
        if (str != null) {
            L.d(TAG, Intrinsics.s("historyRecorder filePath: ", str));
        } else {
            L.e(TAG, "historyRecorder filePath is null");
        }
        if (CarbitMapSDK.INSTANCE.getSaveNavigationRecorderLimit()) {
            MapResourceUtil mapResourceUtil = MapResourceUtil.INSTANCE;
            String str2 = recordFolder;
            if (str2 == null) {
                Intrinsics.B("recordFolder");
                str2 = null;
            }
            MapResourceUtil.optimizeRecorderFolder$default(mapResourceUtil, str2, 0, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tripSessionStateObserver$lambda-12, reason: not valid java name */
    public static final void m1369tripSessionStateObserver$lambda12(TripSessionState tripSessionState) {
        Intrinsics.j(tripSessionState, "tripSessionState");
        L.d(TAG, Intrinsics.s("onSessionStateChanged: ", tripSessionState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: voiceInstructionsObserver$lambda-10, reason: not valid java name */
    public static final void m1370voiceInstructionsObserver$lambda10(VoiceInstructions voiceInstructions) {
        Intrinsics.j(voiceInstructions, "voiceInstructions");
        VoiceInstructionsObserver voiceInstructionsObserverCallback2 = INSTANCE.getVoiceInstructionsObserverCallback();
        if (voiceInstructionsObserverCallback2 == null) {
            return;
        }
        voiceInstructionsObserverCallback2.onNewVoiceInstructions(voiceInstructions);
    }

    public final void addNavigationObserver(@NotNull NavigationObserver observer) {
        Intrinsics.j(observer, "observer");
        navigationObserverList.add(observer);
    }

    @Nullable
    public final DistanceFormatterOptions getDistanceFormatterOptions() {
        NavigationOptions navigationOptions;
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 == null || (navigationOptions = mapboxNavigation2.getNavigationOptions()) == null) {
            return null;
        }
        return navigationOptions.getDistanceFormatterOptions();
    }

    @Nullable
    public final List<DirectionsRoute> getRoute() {
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 == null) {
            return null;
        }
        return mapboxNavigation2.getRoutes();
    }

    @Nullable
    public final VoiceInstructionsObserver getVoiceInstructionsObserverCallback() {
        return voiceInstructionsObserverCallback;
    }

    public final boolean isNavigation() {
        return getRoute() != null;
    }

    public final boolean isNavigationDestroyed() {
        MapboxNavigation mapboxNavigation2 = mapboxNavigation;
        if (mapboxNavigation2 == null) {
            return true;
        }
        Intrinsics.g(mapboxNavigation2);
        return mapboxNavigation2.getIsDestroyed();
    }

    public final void removeNavigationObserver(@NotNull NavigationObserver observer) {
        Intrinsics.j(observer, "observer");
        navigationObserverList.remove(observer);
    }

    public final void setOnStartNavigationListener(@NotNull OnStartNavigation listener) {
        Intrinsics.j(listener, "listener");
        onStartNavigation = listener;
    }

    public final void setVoiceInstructionsObserverCallback(@Nullable VoiceInstructionsObserver voiceInstructionsObserver2) {
        voiceInstructionsObserverCallback = voiceInstructionsObserver2;
    }

    @SuppressLint({"MissingPermission"})
    public final void startNavi(@NotNull List<? extends DirectionsRoute> routes, @NotNull Context context) {
        Intrinsics.j(routes, "routes");
        Intrinsics.j(context, "context");
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setNavigation(true);
        OnStartNavigation onStartNavigation2 = onStartNavigation;
        if (onStartNavigation2 != null) {
            onStartNavigation2.startNavigation();
        }
        String strVoiceLanguage = ((DirectionsRoute) CollectionsKt___CollectionsKt.g0(routes)).voiceLanguage();
        L.d(TAG, Intrinsics.s("voiceLanguage is: ", strVoiceLanguage));
        NavigationSpeechPresenter navigationSpeechPresenter2 = new NavigationSpeechPresenter(true ^ TextUtils.isEmpty(strVoiceLanguage));
        navigationSpeechPresenter = navigationSpeechPresenter2;
        navigationSpeechPresenter2.initResources();
        LocationEngine bestLocationEngine = LocationEngineProvider.getBestLocationEngine(Utils.getApp());
        Intrinsics.i(bestLocationEngine, "getBestLocationEngine(Utils.getApp())");
        ReplayLocationEngine replayLocationEngine = new ReplayLocationEngine(mapboxReplay);
        Application app = Utils.getApp();
        Intrinsics.i(app, "getApp()");
        NavigationOptions.Builder builderAccessToken = new NavigationOptions.Builder(app).accessToken(carbitMapSDK.getMapboxAccessToken());
        if (carbitMapSDK.getFakeNavigation()) {
            bestLocationEngine = replayLocationEngine;
        }
        NavigationOptions.Builder builderLocationEngine = builderAccessToken.locationEngine(bestLocationEngine);
        String recorderFolder = MapResourceUtil.INSTANCE.getRecorderFolder(context);
        recordFolder = recorderFolder;
        if (recorderFolder == null) {
            Intrinsics.B("recordFolder");
            recorderFolder = null;
        }
        L.d(TAG, Intrinsics.s("historyRecorder=", recorderFolder));
        HistoryRecorderOptions.Builder builder = new HistoryRecorderOptions.Builder();
        String str = recordFolder;
        if (str == null) {
            Intrinsics.B("recordFolder");
            str = null;
        }
        builderLocationEngine.historyRecorderOptions(builder.fileDirectory(str).build());
        MapboxNavigation mapboxNavigationCreate = MapboxNavigationProvider.create(builderLocationEngine.build());
        mapboxNavigation = mapboxNavigationCreate;
        if (mapboxNavigationCreate == null) {
            return;
        }
        mapboxNavigationCreate.registerRoutesObserver(routesObserver);
        mapboxNavigationCreate.registerRouteProgressObserver(routeProgressObserver);
        mapboxNavigationCreate.registerLocationObserver(locationObserver);
        mapboxNavigationCreate.registerVoiceInstructionsObserver(voiceInstructionsObserver);
        mapboxNavigationCreate.registerArrivalObserver(arrivalObserver);
        mapboxNavigationCreate.registerTripSessionStateObserver(tripSessionStateObserver);
        mapboxNavigationCreate.registerOffRouteObserver(mOffRouteObserver);
        MapboxNavigation.setRoutes$default(mapboxNavigationCreate, routes, 0, 2, null);
        mapboxNavigationCreate.startTripSession(false);
        RouteOptions routeOptions = routes.get(0).routeOptions();
        List<Point> listCoordinatesList = routeOptions == null ? null : routeOptions.coordinatesList();
        MapSettingUtil.INSTANCE.saveDestinationPoint(listCoordinatesList != null ? (Point) CollectionsKt___CollectionsKt.r0(listCoordinatesList) : null);
        if (carbitMapSDK.getFakeNavigation()) {
            INSTANCE.startSimulation((DirectionsRoute) CollectionsKt___CollectionsKt.g0(routes));
        }
        if (carbitMapSDK.getSaveNavigationRecorder()) {
            mapboxNavigationCreate.getHistoryRecorder().startRecording();
        }
    }

    public final void stopNavi(boolean withUI) {
        MapboxNavigation mapboxNavigation2;
        MapboxHistoryRecorder historyRecorder;
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        carbitMapSDK.setNavigation(false);
        OnStartNavigation onStartNavigation2 = onStartNavigation;
        if (onStartNavigation2 != null) {
            onStartNavigation2.stopNavigation();
        }
        if (withUI) {
            EventBus.getDefault().post(new MessageEvent(MessageType.STOP_NAVIGATION));
        }
        MapboxReplayer mapboxReplayer = mapboxReplay;
        mapboxReplayer.stop();
        mapboxReplayer.clearEvents();
        if (carbitMapSDK.getSaveNavigationRecorder() && (mapboxNavigation2 = mapboxNavigation) != null && (historyRecorder = mapboxNavigation2.getHistoryRecorder()) != null) {
            historyRecorder.stopRecording(new SaveHistoryCallback() { // from class: com.carbit.map.sdk.business.g
                @Override // com.mapbox.navigation.core.history.SaveHistoryCallback
                public final void onSaved(String str) {
                    NavigationPresenter.m1368stopNavi$lambda16(str);
                }
            });
        }
        L.d(TAG, Intrinsics.s("stopNavi: ", Boolean.valueOf(withUI)));
        MapboxNavigation mapboxNavigation3 = mapboxNavigation;
        if (mapboxNavigation3 != null) {
            mapboxNavigation3.stopTripSession();
        }
        MapboxNavigation mapboxNavigation4 = mapboxNavigation;
        if (mapboxNavigation4 != null) {
            mapboxNavigation4.onDestroy();
        }
        MapboxNavigation mapboxNavigation5 = mapboxNavigation;
        if (mapboxNavigation5 != null) {
            mapboxNavigation5.unregisterRoutesObserver(routesObserver);
            mapboxNavigation5.unregisterRouteProgressObserver(routeProgressObserver);
            mapboxNavigation5.unregisterLocationObserver(locationObserver);
            mapboxNavigation5.unregisterVoiceInstructionsObserver(voiceInstructionsObserver);
            mapboxNavigation5.unregisterArrivalObserver(arrivalObserver);
            mapboxNavigation5.unregisterTripSessionStateObserver(tripSessionStateObserver);
            mapboxNavigation5.unregisterOffRouteObserver(mOffRouteObserver);
        }
        mapboxNavigation = null;
        NavigationSpeechPresenter navigationSpeechPresenter2 = navigationSpeechPresenter;
        if (navigationSpeechPresenter2 != null) {
            navigationSpeechPresenter2.releaseResources();
        }
        navigationSpeechPresenter = null;
        MapboxNavigationProvider.destroy();
    }
}
