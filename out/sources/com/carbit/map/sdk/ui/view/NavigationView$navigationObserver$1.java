package com.carbit.map.sdk.ui.view;

import android.app.Application;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.widget.ImageView;
import com.blankj.utilcode.util.Utils;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.NavigationObserver;
import com.carbit.map.sdk.databinding.ViewHudInfoBinding;
import com.carbit.map.sdk.databinding.ViewNavigationBinding;
import com.carbit.map.sdk.databinding.ViewNavigationLandBinding;
import com.carbit.map.sdk.utils.MapSettingUtil;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapView;
import com.mapbox.maps.Style;
import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.base.formatter.UnitType;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.core.directions.session.RoutesUpdatedResult;
import com.mapbox.navigation.core.formatter.MapboxDistanceFormatter;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maneuver.api.MapboxManeuverApi;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverError;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.data.MapboxNavigationViewportDataSource;
import com.mapbox.navigation.ui.maps.location.NavigationLocationProvider;
import com.mapbox.navigation.ui.maps.route.arrow.api.MapboxRouteArrowView;
import com.mapbox.navigation.ui.maps.route.arrow.model.InvalidPointError;
import com.mapbox.navigation.ui.maps.route.arrow.model.UpdateManeuverArrowValue;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineError;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLineUpdateValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J \u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016JP\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020#H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006$"}, d2 = {"com/carbit/map/sdk/ui/view/NavigationView$navigationObserver$1", "Lcom/carbit/map/sdk/business/NavigationObserver;", "firstLocationUpdateReceived", "", "getFirstLocationUpdateReceived", "()Z", "setFirstLocationUpdateReceived", "(Z)V", "onHudIconChanged", "", BannerComponents.ICON, "", "onHudTextChanged", "distance", "", "distanceSuffix", "road", "onNavigationInfoChanged", "arriveTime", "remainingTime", "hudRemainingTime", "remainingTimeUnit", "hudRemainingTimeUnit", "remainingDistance", "distanceUnit", "hudDistance", "hudDistanceUnit", "onNewLocationMatcherResult", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "onRouteProgressChanged", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "onRoutesChanged", "result", "Lcom/mapbox/navigation/core/directions/session/RoutesUpdatedResult;", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationView$navigationObserver$1 implements NavigationObserver {
    final /* synthetic */ MapView $mapView;
    private boolean firstLocationUpdateReceived;
    final /* synthetic */ NavigationView this$0;

    NavigationView$navigationObserver$1(NavigationView navigationView, MapView mapView) {
        this.this$0 = navigationView;
        this.$mapView = mapView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onRouteProgressChanged$lambda-2, reason: not valid java name */
    public static final void m1470onRouteProgressChanged$lambda2(MapView mapView, NavigationView this$0, Expected result) {
        Intrinsics.j(mapView, "$mapView");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(result, "result");
        Style style = mapView.getMapboxMap().getStyle();
        if (style == null) {
            return;
        }
        MapboxRouteLineView mapboxRouteLineView = this$0.routeLineView;
        if (mapboxRouteLineView == null) {
            Intrinsics.B("routeLineView");
            mapboxRouteLineView = null;
        }
        mapboxRouteLineView.renderRouteLineUpdate(style, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onRouteProgressChanged$lambda-3, reason: not valid java name */
    public static final Unit m1471onRouteProgressChanged$lambda3(ManeuverError error) {
        Intrinsics.j(error, "error");
        L.e(NavigationView.TAG, error.getErrorMessage());
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onRouteProgressChanged$lambda-4, reason: not valid java name */
    public static final Unit m1472onRouteProgressChanged$lambda4(NavigationView this$0, Expected maneuvers, List it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(maneuvers, "$maneuvers");
        Intrinsics.j(it, "it");
        ViewNavigationBinding viewNavigationBinding = this$0.viewNavigationBinding;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setHudVisiable(Boolean.TRUE);
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding != null) {
            viewNavigationLandBinding.setHudVisiable(Boolean.TRUE);
        }
        MapboxManeuverView mapboxManeuverView = this$0.maneuverView;
        if (mapboxManeuverView != null) {
            mapboxManeuverView.renderManeuvers(maneuvers);
        }
        return Unit.f48771a;
    }

    public final boolean getFirstLocationUpdateReceived() {
        return this.firstLocationUpdateReceived;
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onHudIconChanged(int icon) {
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onHudTextChanged(@NotNull String distance, @NotNull String distanceSuffix, @NotNull String road) {
        Intrinsics.j(distance, "distance");
        Intrinsics.j(distanceSuffix, "distanceSuffix");
        Intrinsics.j(road, "road");
        ViewHudInfoBinding viewHudInfoBinding = this.this$0.vHudInfoBinding;
        if (viewHudInfoBinding != null) {
            viewHudInfoBinding.setHudDistance(Intrinsics.s(distance, distanceSuffix));
        }
        ViewHudInfoBinding viewHudInfoBinding2 = this.this$0.vHudInfoBinding;
        if (viewHudInfoBinding2 != null) {
            viewHudInfoBinding2.setHudDistanceSuffix(distanceSuffix);
        }
        ViewHudInfoBinding viewHudInfoBinding3 = this.this$0.vHudInfoBinding;
        if (viewHudInfoBinding3 != null) {
            viewHudInfoBinding3.setRoadName(road);
        }
        L.d(NavigationView.TAG, "onHudTextChanged: " + distance + ' ' + distanceSuffix + ' ' + road);
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onNavigationInfoChanged(@NotNull String arriveTime, @NotNull String remainingTime, @NotNull String hudRemainingTime, @NotNull String remainingTimeUnit, @NotNull String hudRemainingTimeUnit, @NotNull String remainingDistance, @NotNull String distanceUnit, @NotNull String hudDistance, @NotNull String hudDistanceUnit) {
        Drawable drawable;
        ViewHudInfoBinding viewHudInfoBinding;
        ImageView imageView;
        Intrinsics.j(arriveTime, "arriveTime");
        Intrinsics.j(remainingTime, "remainingTime");
        Intrinsics.j(hudRemainingTime, "hudRemainingTime");
        Intrinsics.j(remainingTimeUnit, "remainingTimeUnit");
        Intrinsics.j(hudRemainingTimeUnit, "hudRemainingTimeUnit");
        Intrinsics.j(remainingDistance, "remainingDistance");
        Intrinsics.j(distanceUnit, "distanceUnit");
        Intrinsics.j(hudDistance, "hudDistance");
        Intrinsics.j(hudDistanceUnit, "hudDistanceUnit");
        ViewNavigationBinding viewNavigationBinding = this.this$0.viewNavigationBinding;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setArriveTimeText(arriveTime);
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding != null) {
            viewNavigationLandBinding.setArriveTimeText(arriveTime);
        }
        ViewNavigationBinding viewNavigationBinding2 = this.this$0.viewNavigationBinding;
        if (viewNavigationBinding2 != null) {
            viewNavigationBinding2.setRemainingTimeText(remainingTime);
        }
        ViewNavigationLandBinding viewNavigationLandBinding2 = this.this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding2 != null) {
            viewNavigationLandBinding2.setRemainingTimeText(remainingTime);
        }
        ViewNavigationBinding viewNavigationBinding3 = this.this$0.viewNavigationBinding;
        if (viewNavigationBinding3 != null) {
            viewNavigationBinding3.setRemainingTimeUnit(remainingTimeUnit);
        }
        ViewNavigationLandBinding viewNavigationLandBinding3 = this.this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding3 != null) {
            viewNavigationLandBinding3.setRemainingTimeUnit(remainingTimeUnit);
        }
        ViewNavigationBinding viewNavigationBinding4 = this.this$0.viewNavigationBinding;
        if (viewNavigationBinding4 != null) {
            viewNavigationBinding4.setRemainingDistanceText(remainingDistance);
        }
        ViewNavigationLandBinding viewNavigationLandBinding4 = this.this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding4 != null) {
            viewNavigationLandBinding4.setRemainingDistanceText(remainingDistance);
        }
        ViewNavigationBinding viewNavigationBinding5 = this.this$0.viewNavigationBinding;
        if (viewNavigationBinding5 != null) {
            viewNavigationBinding5.setDistanceUnit(distanceUnit);
        }
        ViewNavigationLandBinding viewNavigationLandBinding5 = this.this$0.viewNavigationLandBinding;
        if (viewNavigationLandBinding5 != null) {
            viewNavigationLandBinding5.setDistanceUnit(distanceUnit);
        }
        ViewHudInfoBinding viewHudInfoBinding2 = this.this$0.vHudInfoBinding;
        if (viewHudInfoBinding2 != null) {
            viewHudInfoBinding2.setTotalTime(Intrinsics.s(hudRemainingTime, hudRemainingTimeUnit));
        }
        ViewHudInfoBinding viewHudInfoBinding3 = this.this$0.vHudInfoBinding;
        if (viewHudInfoBinding3 != null) {
            viewHudInfoBinding3.setTotalDistance(Intrinsics.s(hudDistance, hudDistanceUnit));
        }
        MapboxManeuverView mapboxManeuverView = this.this$0.maneuverView;
        ImageView imageView2 = mapboxManeuverView == null ? null : (ImageView) mapboxManeuverView.findViewById(R.id.maneuverIcon);
        if (imageView2 == null || (drawable = imageView2.getDrawable()) == null || (viewHudInfoBinding = this.this$0.vHudInfoBinding) == null || (imageView = viewHudInfoBinding.ivIcon) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onNewLocationMatcherResult(@NotNull LocationMatcherResult locationMatcherResult) {
        Intrinsics.j(locationMatcherResult, "locationMatcherResult");
        Location enhancedLocation = locationMatcherResult.getEnhancedLocation();
        NavigationLocationProvider.changePosition$default(this.this$0.navigationLocationProvider, enhancedLocation, locationMatcherResult.getKeyPoints(), null, null, 12, null);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = this.this$0.viewportDataSource;
        MapboxRouteLineView mapboxRouteLineView = null;
        if (mapboxNavigationViewportDataSource == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource = null;
        }
        mapboxNavigationViewportDataSource.onLocationChanged(enhancedLocation);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource2 = this.this$0.viewportDataSource;
        if (mapboxNavigationViewportDataSource2 == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource2 = null;
        }
        mapboxNavigationViewportDataSource2.evaluate();
        if (!this.firstLocationUpdateReceived) {
            this.firstLocationUpdateReceived = true;
            NavigationView navigationView = this.this$0;
            NavigationCamera navigationCamera = navigationView.navigationCamera;
            if (navigationCamera == null) {
                Intrinsics.B("navigationCamera");
                navigationCamera = null;
            }
            navigationView.requestNavigationCameraToFollowingEx(navigationCamera);
        }
        Point point = Point.fromLngLat(enhancedLocation.getLongitude(), enhancedLocation.getLatitude());
        MapboxRouteLineApi mapboxRouteLineApi = this.this$0.routeLineApi;
        if (mapboxRouteLineApi == null) {
            Intrinsics.B("routeLineApi");
            mapboxRouteLineApi = null;
        }
        Intrinsics.i(point, "point");
        Expected<RouteLineError, RouteLineUpdateValue> expectedUpdateTraveledRouteLine = mapboxRouteLineApi.updateTraveledRouteLine(point);
        if (expectedUpdateTraveledRouteLine.isError()) {
            RouteLineError error = expectedUpdateTraveledRouteLine.getError();
            L.d(NavigationView.TAG, Intrinsics.s("traveledResult error: ", error != null ? error.getErrorMessage() : null));
            return;
        }
        Style style = this.$mapView.getMapboxMap().getStyle();
        if (style == null) {
            return;
        }
        MapboxRouteLineView mapboxRouteLineView2 = this.this$0.routeLineView;
        if (mapboxRouteLineView2 == null) {
            Intrinsics.B("routeLineView");
        } else {
            mapboxRouteLineView = mapboxRouteLineView2;
        }
        mapboxRouteLineView.renderRouteLineUpdate(style, expectedUpdateTraveledRouteLine);
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onRouteProgressChanged(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        MapboxRouteLineApi mapboxRouteLineApi = this.this$0.routeLineApi;
        MapboxRouteArrowView mapboxRouteArrowView = null;
        if (mapboxRouteLineApi == null) {
            Intrinsics.B("routeLineApi");
            mapboxRouteLineApi = null;
        }
        final MapView mapView = this.$mapView;
        final NavigationView navigationView = this.this$0;
        mapboxRouteLineApi.updateWithRouteProgress(routeProgress, new MapboxNavigationConsumer() { // from class: com.carbit.map.sdk.ui.view.e1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(Object obj) {
                NavigationView$navigationObserver$1.m1470onRouteProgressChanged$lambda2(mapView, navigationView, (Expected) obj);
            }
        });
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = this.this$0.viewportDataSource;
        if (mapboxNavigationViewportDataSource == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource = null;
        }
        mapboxNavigationViewportDataSource.onRouteProgressChanged(routeProgress);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource2 = this.this$0.viewportDataSource;
        if (mapboxNavigationViewportDataSource2 == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource2 = null;
        }
        mapboxNavigationViewportDataSource2.evaluate();
        UnitType unitType = !MapSettingUtil.INSTANCE.isMetricUnits() ? UnitType.IMPERIAL : UnitType.METRIC;
        Application app = Utils.getApp();
        Intrinsics.i(app, "getApp()");
        DistanceFormatterOptions distanceFormatterOptionsBuild = new DistanceFormatterOptions.Builder(app).unitType(unitType).build();
        Style style = this.$mapView.getMapboxMap().getStyle();
        if (style != null) {
            Expected<InvalidPointError, UpdateManeuverArrowValue> expectedAddUpcomingManeuverArrow = this.this$0.routeArrowApi.addUpcomingManeuverArrow(routeProgress);
            MapboxRouteArrowView mapboxRouteArrowView2 = this.this$0.routeArrowView;
            if (mapboxRouteArrowView2 == null) {
                Intrinsics.B("routeArrowView");
            } else {
                mapboxRouteArrowView = mapboxRouteArrowView2;
            }
            mapboxRouteArrowView.renderManeuverUpdate(style, expectedAddUpcomingManeuverArrow);
        }
        final Expected<ManeuverError, List<Maneuver>> maneuvers = new MapboxManeuverApi(new MapboxDistanceFormatter(distanceFormatterOptionsBuild), null, null, 6, null).getManeuvers(routeProgress);
        Expected.Transformer<ManeuverError, R> transformer = new Expected.Transformer() { // from class: com.carbit.map.sdk.ui.view.f1
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return NavigationView$navigationObserver$1.m1471onRouteProgressChanged$lambda3((ManeuverError) obj);
            }
        };
        final NavigationView navigationView2 = this.this$0;
        maneuvers.fold(transformer, new Expected.Transformer() { // from class: com.carbit.map.sdk.ui.view.g1
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return NavigationView$navigationObserver$1.m1472onRouteProgressChanged$lambda4(navigationView2, maneuvers, (List) obj);
            }
        });
    }

    @Override // com.carbit.map.sdk.business.NavigationObserver
    public void onRoutesChanged(@NotNull RoutesUpdatedResult result) {
        Intrinsics.j(result, "result");
        L.d(NavigationView.TAG, Intrinsics.s("onRoutesChanged: ", Boolean.valueOf(result.getRoutes().isEmpty())));
        if (!result.getRoutes().isEmpty()) {
            this.this$0.addRouteLineOnMap(result.getRoutes());
        } else {
            this.this$0.clearRouteLineOnMap();
        }
    }

    public final void setFirstLocationUpdateReceived(boolean z6) {
        this.firstLocationUpdateReceived = z6;
    }
}
