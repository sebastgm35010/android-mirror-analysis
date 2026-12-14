package com.mapbox.navigation.ui.maps.camera.data;

import android.location.Location;
import androidx.annotation.UiThread;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ExtensionUtils;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.Size;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.base.internal.utils.DirectionsRouteEx;
import com.mapbox.navigation.base.route.NavigationRoute;
import com.mapbox.navigation.base.route.NavigationRouteEx;
import com.mapbox.navigation.base.trip.model.RouteLegProgress;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.base.trip.model.RouteStepProgress;
import com.mapbox.navigation.ui.maps.camera.data.debugger.MapboxNavigationViewportDataSourceDebugger;
import com.mapbox.navigation.ui.maps.camera.utils.MapboxNavigationCameraUtilsKt;
import com.mapbox.navigation.utils.internal.ConversionUtilsKt;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 g2\u00020\u0001:\u0001gB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0014\u0010\b\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010E\u001a\u00020CJ\u0006\u0010F\u001a\u00020CJ\b\u0010G\u001a\u00020CH\u0002J\u0006\u0010H\u001a\u00020CJ\u0006\u0010I\u001a\u00020CJ\u0015\u0010J\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\u0007J\u0015\u0010M\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\u0015\u0010N\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\b\u0010O\u001a\u00020<H\u0016J\u000e\u0010P\u001a\u00020C2\u0006\u0010Q\u001a\u00020:J\u0010\u0010R\u001a\u00020C2\u0006\u0010S\u001a\u00020TH\u0007J\u000e\u0010R\u001a\u00020C2\u0006\u0010S\u001a\u00020'J\u000e\u0010U\u001a\u00020C2\u0006\u0010V\u001a\u00020WJ\u0015\u0010X\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\u0010\u0010Y\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\u0007J\u0015\u0010Z\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\u0015\u0010[\u001a\u00020C2\b\u0010;\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010KJ\u0010\u0010\\\u001a\u00020C2\u0006\u0010]\u001a\u00020BH\u0016J\u0010\u0010^\u001a\u00020C2\u0006\u0010]\u001a\u00020BH\u0016J\u0016\u0010_\u001a\u00020C2\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0016\u0010a\u001a\u00020C2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0010\u0010c\u001a\u00020C2\u0006\u0010d\u001a\u00020eH\u0002J\u0010\u0010f\u001a\u00020C2\u0006\u0010d\u001a\u00020eH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u000e\u00102\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00060\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020<@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b>\u0010?R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportDataSource;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "(Lcom/mapbox/maps/MapboxMap;)V", "additionalPointsToFrameForFollowing", "", "Lcom/mapbox/geojson/Point;", "additionalPointsToFrameForOverview", "appliedFollowingPadding", "Lcom/mapbox/maps/EdgeInsets;", "averageIntersectionDistancesOnRoute", "", "completeRoutePoints", "debugger", "Lcom/mapbox/navigation/ui/maps/camera/data/debugger/MapboxNavigationViewportDataSourceDebugger;", "getDebugger$annotations", "()V", "getDebugger", "()Lcom/mapbox/navigation/ui/maps/camera/data/debugger/MapboxNavigationViewportDataSourceDebugger;", "setDebugger", "(Lcom/mapbox/navigation/ui/maps/camera/data/debugger/MapboxNavigationViewportDataSourceDebugger;)V", "followingBearingProperty", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$BearingProperty;", "followingCameraOptions", "Lcom/mapbox/maps/CameraOptions;", "kotlin.jvm.PlatformType", "followingCenterProperty", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$CenterProperty;", "followingPadding", "getFollowingPadding", "()Lcom/mapbox/maps/EdgeInsets;", "setFollowingPadding", "(Lcom/mapbox/maps/EdgeInsets;)V", "followingPitchProperty", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$PitchProperty;", "followingZoomProperty", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportProperty$ZoomProperty;", "navigationRoute", "Lcom/mapbox/navigation/base/route/NavigationRoute;", "options", "Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSourceOptions;", "getOptions", "()Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSourceOptions;", "overviewBearingProperty", "overviewCameraOptions", "overviewCenterProperty", "overviewPadding", "getOverviewPadding", "setOverviewPadding", "overviewPitchProperty", "overviewZoomProperty", "pointsToFrameAfterCurrentStep", "pointsToFrameOnCurrentStep", "postManeuverFramingPoints", "simplifiedCompleteRoutePoints", "simplifiedRemainingPointsOnRoute", "targetLocation", "Landroid/location/Location;", EasyDriveProp.VALUE, "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportData;", "viewportData", "setViewportData", "(Lcom/mapbox/navigation/ui/maps/camera/data/ViewportData;)V", "viewportDataSourceUpdateObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/navigation/ui/maps/camera/data/ViewportDataSourceUpdateObserver;", "", "points", "clearFollowingOverrides", "clearOverviewOverrides", "clearProgressData", "clearRouteData", "evaluate", "followingBearingPropertyOverride", "(Ljava/lang/Double;)V", "followingCenterPropertyOverride", "followingPitchPropertyOverride", "followingZoomPropertyOverride", "getViewportData", "onLocationChanged", EasyDriveProp.LOC, "onRouteChanged", PlaceTypes.ROUTE, "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "onRouteProgressChanged", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "overviewBearingPropertyOverride", "overviewCenterPropertyOverride", "overviewPitchPropertyOverride", "overviewZoomPropertyOverride", "registerUpdateObserver", "viewportDataSourceUpdateObserver", "unregisterUpdateObserver", "updateDebuggerForFollowing", "pointsForFollowing", "updateDebuggerForOverview", "pointsForOverview", "updateFollowingData", "cameraState", "Lcom/mapbox/maps/CameraState;", "updateOverviewData", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxNavigationViewportDataSource implements ViewportDataSource {
    public static final double BEARING_NORTH = 0.0d;

    @NotNull
    private static final String LOG_CATEGORY = "MapboxNavigationViewportDataSource";
    public static final double ZERO_PITCH = 0.0d;

    @NotNull
    private List<Point> additionalPointsToFrameForFollowing;

    @NotNull
    private List<Point> additionalPointsToFrameForOverview;

    @NotNull
    private EdgeInsets appliedFollowingPadding;

    @NotNull
    private List<? extends List<Double>> averageIntersectionDistancesOnRoute;

    @NotNull
    private List<? extends List<? extends List<Point>>> completeRoutePoints;

    @Nullable
    private MapboxNavigationViewportDataSourceDebugger debugger;

    @NotNull
    private final ViewportProperty.BearingProperty followingBearingProperty;
    private CameraOptions followingCameraOptions;

    @NotNull
    private final ViewportProperty.CenterProperty followingCenterProperty;

    @NotNull
    private EdgeInsets followingPadding;

    @NotNull
    private final ViewportProperty.PitchProperty followingPitchProperty;

    @NotNull
    private final ViewportProperty.ZoomProperty followingZoomProperty;

    @NotNull
    private final MapboxMap mapboxMap;

    @Nullable
    private NavigationRoute navigationRoute;

    @NotNull
    private final MapboxNavigationViewportDataSourceOptions options;

    @NotNull
    private final ViewportProperty.BearingProperty overviewBearingProperty;
    private CameraOptions overviewCameraOptions;

    @NotNull
    private final ViewportProperty.CenterProperty overviewCenterProperty;

    @NotNull
    private EdgeInsets overviewPadding;

    @NotNull
    private final ViewportProperty.PitchProperty overviewPitchProperty;

    @NotNull
    private final ViewportProperty.ZoomProperty overviewZoomProperty;

    @NotNull
    private List<Point> pointsToFrameAfterCurrentStep;

    @NotNull
    private List<Point> pointsToFrameOnCurrentStep;

    @NotNull
    private List<? extends List<? extends List<Point>>> postManeuverFramingPoints;

    @NotNull
    private List<? extends List<? extends List<Point>>> simplifiedCompleteRoutePoints;

    @NotNull
    private List<Point> simplifiedRemainingPointsOnRoute;

    @Nullable
    private Location targetLocation;

    @NotNull
    private ViewportData viewportData;

    @NotNull
    private final CopyOnWriteArraySet<ViewportDataSourceUpdateObserver> viewportDataSourceUpdateObservers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final Point NULL_ISLAND_POINT = Point.fromLngLat(0.0d, 0.0d);

    @NotNull
    private static final EdgeInsets EMPTY_EDGE_INSETS = new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource$Companion;", "", "()V", "BEARING_NORTH", "", "EMPTY_EDGE_INSETS", "Lcom/mapbox/maps/EdgeInsets;", "getEMPTY_EDGE_INSETS$libnavui_maps_release", "()Lcom/mapbox/maps/EdgeInsets;", "LOG_CATEGORY", "", "NULL_ISLAND_POINT", "Lcom/mapbox/geojson/Point;", "kotlin.jvm.PlatformType", "getNULL_ISLAND_POINT$libnavui_maps_release", "()Lcom/mapbox/geojson/Point;", "ZERO_PITCH", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final EdgeInsets getEMPTY_EDGE_INSETS$libnavui_maps_release() {
            return MapboxNavigationViewportDataSource.EMPTY_EDGE_INSETS;
        }

        public final Point getNULL_ISLAND_POINT$libnavui_maps_release() {
            return MapboxNavigationViewportDataSource.NULL_ISLAND_POINT;
        }

        private Companion() {
        }
    }

    public MapboxNavigationViewportDataSource(@NotNull MapboxMap mapboxMap) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        this.mapboxMap = mapboxMap;
        MapboxNavigationViewportDataSourceOptions mapboxNavigationViewportDataSourceOptions = new MapboxNavigationViewportDataSourceOptions();
        this.options = mapboxNavigationViewportDataSourceOptions;
        this.completeRoutePoints = f.k();
        this.simplifiedCompleteRoutePoints = f.k();
        this.postManeuverFramingPoints = f.k();
        this.pointsToFrameOnCurrentStep = f.k();
        this.pointsToFrameAfterCurrentStep = f.k();
        this.simplifiedRemainingPointsOnRoute = f.k();
        this.averageIntersectionDistancesOnRoute = f.k();
        this.followingCameraOptions = new CameraOptions.Builder().build();
        this.overviewCameraOptions = new CameraOptions.Builder().build();
        Point NULL_ISLAND_POINT2 = NULL_ISLAND_POINT;
        Intrinsics.i(NULL_ISLAND_POINT2, "NULL_ISLAND_POINT");
        ViewportProperty.CenterProperty centerProperty = new ViewportProperty.CenterProperty(null, NULL_ISLAND_POINT2);
        this.followingCenterProperty = centerProperty;
        ViewportProperty.ZoomProperty zoomProperty = new ViewportProperty.ZoomProperty(null, mapboxNavigationViewportDataSourceOptions.getFollowingFrameOptions().getMaxZoom());
        this.followingZoomProperty = zoomProperty;
        ViewportProperty.BearingProperty bearingProperty = new ViewportProperty.BearingProperty(null, 0.0d);
        this.followingBearingProperty = bearingProperty;
        ViewportProperty.PitchProperty pitchProperty = new ViewportProperty.PitchProperty(null, mapboxNavigationViewportDataSourceOptions.getFollowingFrameOptions().getDefaultPitch());
        this.followingPitchProperty = pitchProperty;
        Intrinsics.i(NULL_ISLAND_POINT2, "NULL_ISLAND_POINT");
        ViewportProperty.CenterProperty centerProperty2 = new ViewportProperty.CenterProperty(null, NULL_ISLAND_POINT2);
        this.overviewCenterProperty = centerProperty2;
        ViewportProperty.ZoomProperty zoomProperty2 = new ViewportProperty.ZoomProperty(null, mapboxNavigationViewportDataSourceOptions.getOverviewFrameOptions().getMaxZoom());
        this.overviewZoomProperty = zoomProperty2;
        ViewportProperty.BearingProperty bearingProperty2 = new ViewportProperty.BearingProperty(null, 0.0d);
        this.overviewBearingProperty = bearingProperty2;
        ViewportProperty.PitchProperty pitchProperty2 = new ViewportProperty.PitchProperty(null, 0.0d);
        this.overviewPitchProperty = pitchProperty2;
        EdgeInsets edgeInsets = EMPTY_EDGE_INSETS;
        this.followingPadding = edgeInsets;
        this.appliedFollowingPadding = edgeInsets;
        this.overviewPadding = edgeInsets;
        this.additionalPointsToFrameForFollowing = f.k();
        this.additionalPointsToFrameForOverview = f.k();
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(centerProperty.get()).zoom(zoomProperty.get()).bearing(bearingProperty.get()).pitch(pitchProperty.get()).padding(this.appliedFollowingPadding).build();
        Intrinsics.i(cameraOptionsBuild, "Builder()\n            .c…ing)\n            .build()");
        CameraOptions cameraOptionsBuild2 = new CameraOptions.Builder().center(centerProperty2.get()).zoom(zoomProperty2.get()).bearing(bearingProperty2.get()).pitch(pitchProperty2.get()).padding(this.overviewPadding).build();
        Intrinsics.i(cameraOptionsBuild2, "Builder()\n            .c…ing)\n            .build()");
        this.viewportData = new ViewportData(cameraOptionsBuild, cameraOptionsBuild2);
        this.viewportDataSourceUpdateObservers = new CopyOnWriteArraySet<>();
    }

    private final void clearProgressData() {
        this.followingPitchProperty.setFallback(Double.valueOf(this.options.getFollowingFrameOptions().getDefaultPitch()));
        this.pointsToFrameOnCurrentStep = f.k();
        this.pointsToFrameAfterCurrentStep = f.k();
        this.simplifiedRemainingPointsOnRoute = g.x(g.x(this.simplifiedCompleteRoutePoints));
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public static /* synthetic */ void getDebugger$annotations() {
    }

    private final void setViewportData(ViewportData viewportData) {
        if (Intrinsics.e(viewportData, this.viewportData)) {
            return;
        }
        this.viewportData = viewportData;
        Iterator<T> it = this.viewportDataSourceUpdateObservers.iterator();
        while (it.hasNext()) {
            ((ViewportDataSourceUpdateObserver) it.next()).viewportDataSourceUpdated(viewportData);
        }
    }

    private final void updateDebuggerForFollowing(List<Point> pointsForFollowing) {
        MapboxNavigationViewportDataSourceDebugger mapboxNavigationViewportDataSourceDebugger = this.debugger;
        if (mapboxNavigationViewportDataSourceDebugger != null) {
            mapboxNavigationViewportDataSourceDebugger.setFollowingPoints$libnavui_maps_release(pointsForFollowing);
        }
        MapboxNavigationViewportDataSourceDebugger mapboxNavigationViewportDataSourceDebugger2 = this.debugger;
        if (mapboxNavigationViewportDataSourceDebugger2 == null) {
            return;
        }
        mapboxNavigationViewportDataSourceDebugger2.setFollowingUserPadding$libnavui_maps_release(this.followingPadding);
    }

    private final void updateDebuggerForOverview(List<Point> pointsForOverview) {
        MapboxNavigationViewportDataSourceDebugger mapboxNavigationViewportDataSourceDebugger = this.debugger;
        if (mapboxNavigationViewportDataSourceDebugger != null) {
            mapboxNavigationViewportDataSourceDebugger.setOverviewPoints$libnavui_maps_release(pointsForOverview);
        }
        MapboxNavigationViewportDataSourceDebugger mapboxNavigationViewportDataSourceDebugger2 = this.debugger;
        if (mapboxNavigationViewportDataSourceDebugger2 == null) {
            return;
        }
        mapboxNavigationViewportDataSourceDebugger2.setOverviewUserPadding$libnavui_maps_release(this.overviewPadding);
    }

    private final void updateFollowingData(CameraState cameraState) {
        CameraOptions fallbackCameraOptions;
        List<Point> listU0 = CollectionsKt___CollectionsKt.U0(this.pointsToFrameOnCurrentStep);
        Location location = this.targetLocation;
        if (location != null) {
            listU0.add(0, ConversionUtilsKt.toPoint(location));
        }
        listU0.addAll(this.additionalPointsToFrameForFollowing);
        if (listU0.isEmpty()) {
            FollowingFrameOptions followingFrameOptions = this.options.getFollowingFrameOptions();
            this.followingBearingProperty.setFallback(Double.valueOf(cameraState.getBearing()));
            this.followingPitchProperty.setFallback(Double.valueOf(followingFrameOptions.getDefaultPitch()));
            ViewportProperty.CenterProperty centerProperty = this.followingCenterProperty;
            Point center = cameraState.getCenter();
            Intrinsics.i(center, "cameraState.center");
            centerProperty.setFallback(center);
            this.followingZoomProperty.setFallback(Double.valueOf(Math.max(Math.min(cameraState.getZoom(), followingFrameOptions.getMaxZoom()), followingFrameOptions.getMinZoom())));
            return;
        }
        FollowingFrameOptions.BearingSmoothing bearingSmoothing = this.options.getFollowingFrameOptions().getBearingSmoothing();
        double bearing = location == null ? 0.0d : location.getBearing();
        ViewportProperty.BearingProperty bearingProperty = this.followingBearingProperty;
        ViewportDataSourceProcessor viewportDataSourceProcessor = ViewportDataSourceProcessor.INSTANCE;
        bearingProperty.setFallback(Double.valueOf(viewportDataSourceProcessor.getSmootherBearingForMap(bearingSmoothing.getEnabled(), bearingSmoothing.getMaxBearingAngleDiff(), cameraState.getBearing(), bearing, listU0)));
        if (this.options.getFollowingFrameOptions().getFrameGeometryAfterManeuver().getEnabled() && this.followingPitchProperty.get().doubleValue() == 0.0d) {
            listU0.addAll(this.pointsToFrameAfterCurrentStep);
        }
        if (listU0.size() > 1 && this.options.getFollowingFrameOptions().getMaximizeViewableGeometryWhenPitchZero() && this.followingPitchProperty.get().doubleValue() == 0.0d) {
            fallbackCameraOptions = this.mapboxMap.cameraForCoordinates(listU0, this.followingPadding, this.followingBearingProperty.get(), this.followingPitchProperty.get());
        } else {
            Size size = this.mapboxMap.getSize();
            ScreenBox screenBoxForFraming = viewportDataSourceProcessor.getScreenBoxForFraming(size, this.followingPadding);
            EdgeInsets mapAnchoredPaddingFromUserPadding = viewportDataSourceProcessor.getMapAnchoredPaddingFromUserPadding(size, this.followingPadding, this.options.getFollowingFrameOptions().getFocalPoint());
            CameraOptions.Builder builder = new CameraOptions.Builder();
            Point center2 = (Point) CollectionsKt___CollectionsKt.i0(listU0);
            if (center2 == null) {
                center2 = cameraState.getCenter();
                Intrinsics.i(center2, "cameraState.center");
            }
            fallbackCameraOptions = builder.center(center2).padding(mapAnchoredPaddingFromUserPadding).bearing(this.followingBearingProperty.get()).pitch(this.followingPitchProperty.get()).zoom(Double.valueOf(cameraState.getZoom())).build();
            if (listU0.size() > 1) {
                MapboxMap mapboxMap = this.mapboxMap;
                Intrinsics.i(fallbackCameraOptions, "fallbackCameraOptions");
                fallbackCameraOptions = mapboxMap.cameraForCoordinates(listU0, fallbackCameraOptions, screenBoxForFraming);
            }
        }
        ViewportProperty.CenterProperty centerProperty2 = this.followingCenterProperty;
        Point center3 = fallbackCameraOptions.getCenter();
        Intrinsics.g(center3);
        Intrinsics.i(center3, "cameraFrame.center!!");
        centerProperty2.setFallback(center3);
        FollowingFrameOptions followingFrameOptions2 = this.options.getFollowingFrameOptions();
        ViewportProperty.ZoomProperty zoomProperty = this.followingZoomProperty;
        Double zoom = fallbackCameraOptions.getZoom();
        Intrinsics.g(zoom);
        Intrinsics.i(zoom, "cameraFrame.zoom!!");
        zoomProperty.setFallback(Double.valueOf(Math.max(Math.min(zoom.doubleValue(), followingFrameOptions2.getMaxZoom()), followingFrameOptions2.getMinZoom())));
        EdgeInsets padding = fallbackCameraOptions.getPadding();
        Intrinsics.g(padding);
        Intrinsics.i(padding, "cameraFrame.padding!!");
        this.appliedFollowingPadding = padding;
        updateDebuggerForFollowing(listU0);
    }

    private final void updateOverviewData(CameraState cameraState) {
        List<Point> listU0 = CollectionsKt___CollectionsKt.U0(this.simplifiedRemainingPointsOnRoute);
        Location location = this.targetLocation;
        if (location != null) {
            listU0.add(0, ConversionUtilsKt.toPoint(location));
        }
        listU0.addAll(this.additionalPointsToFrameForOverview);
        if (listU0.isEmpty()) {
            OverviewFrameOptions overviewFrameOptions = this.options.getOverviewFrameOptions();
            this.overviewBearingProperty.setFallback(Double.valueOf(cameraState.getBearing()));
            this.overviewPitchProperty.setFallback(Double.valueOf(cameraState.getPitch()));
            ViewportProperty.CenterProperty centerProperty = this.overviewCenterProperty;
            Point center = cameraState.getCenter();
            Intrinsics.i(center, "cameraState.center");
            centerProperty.setFallback(center);
            this.overviewZoomProperty.setFallback(Double.valueOf(Math.min(cameraState.getZoom(), overviewFrameOptions.getMaxZoom())));
            return;
        }
        this.overviewBearingProperty.setFallback(Double.valueOf(MapboxNavigationCameraUtilsKt.normalizeBearing(cameraState.getBearing(), 0.0d)));
        CameraOptions cameraOptionsCameraForCoordinates = listU0.isEmpty() ^ true ? this.mapboxMap.cameraForCoordinates(listU0, this.overviewPadding, this.overviewBearingProperty.get(), this.overviewPitchProperty.get()) : ExtensionUtils.toCameraOptions$default(cameraState, null, 1, null);
        ViewportProperty.CenterProperty centerProperty2 = this.overviewCenterProperty;
        Point center2 = cameraOptionsCameraForCoordinates.getCenter();
        Intrinsics.g(center2);
        Intrinsics.i(center2, "cameraFrame.center!!");
        centerProperty2.setFallback(center2);
        ViewportProperty.ZoomProperty zoomProperty = this.overviewZoomProperty;
        Double zoom = cameraOptionsCameraForCoordinates.getZoom();
        Intrinsics.g(zoom);
        Intrinsics.i(zoom, "cameraFrame.zoom!!");
        zoomProperty.setFallback(Double.valueOf(Math.min(zoom.doubleValue(), this.options.getOverviewFrameOptions().getMaxZoom())));
        updateDebuggerForOverview(listU0);
    }

    public final void additionalPointsToFrameForFollowing(@NotNull List<Point> points) {
        Intrinsics.j(points, "points");
        this.additionalPointsToFrameForFollowing = new ArrayList(points);
    }

    public final void additionalPointsToFrameForOverview(@NotNull List<Point> points) {
        Intrinsics.j(points, "points");
        this.additionalPointsToFrameForOverview = new ArrayList(points);
    }

    public final void clearFollowingOverrides() {
        this.followingCenterProperty.setOverride(null);
        this.followingZoomProperty.setOverride(null);
        this.followingBearingProperty.setOverride(null);
        this.followingPitchProperty.setOverride(null);
    }

    public final void clearOverviewOverrides() {
        this.overviewCenterProperty.setOverride(null);
        this.overviewZoomProperty.setOverride(null);
        this.overviewBearingProperty.setOverride(null);
        this.overviewPitchProperty.setOverride(null);
    }

    public final void clearRouteData() {
        this.navigationRoute = null;
        this.completeRoutePoints = f.k();
        this.postManeuverFramingPoints = f.k();
        this.simplifiedCompleteRoutePoints = f.k();
        this.averageIntersectionDistancesOnRoute = f.k();
        clearProgressData();
    }

    public final void evaluate() {
        CameraState cameraState = this.mapboxMap.getCameraState();
        updateFollowingData(cameraState);
        updateOverviewData(cameraState);
        FollowingFrameOptions followingFrameOptions = this.options.getFollowingFrameOptions();
        CameraOptions.Builder builder = new CameraOptions.Builder();
        if (followingFrameOptions.getCenterUpdatesAllowed()) {
            builder.center(this.followingCenterProperty.get());
        }
        if (followingFrameOptions.getZoomUpdatesAllowed()) {
            builder.zoom(this.followingZoomProperty.get());
        }
        if (followingFrameOptions.getBearingUpdatesAllowed()) {
            builder.bearing(this.followingBearingProperty.get());
        }
        if (followingFrameOptions.getPitchUpdatesAllowed()) {
            builder.pitch(this.followingPitchProperty.get());
        }
        if (followingFrameOptions.getPaddingUpdatesAllowed()) {
            builder.padding(this.appliedFollowingPadding);
        }
        Unit unit = Unit.f48771a;
        this.followingCameraOptions = builder.build();
        OverviewFrameOptions overviewFrameOptions = this.options.getOverviewFrameOptions();
        CameraOptions.Builder builder2 = new CameraOptions.Builder();
        if (overviewFrameOptions.getCenterUpdatesAllowed()) {
            builder2.center(this.overviewCenterProperty.get());
        }
        if (overviewFrameOptions.getZoomUpdatesAllowed()) {
            builder2.zoom(this.overviewZoomProperty.get());
        }
        if (overviewFrameOptions.getBearingUpdatesAllowed()) {
            builder2.bearing(this.overviewBearingProperty.get());
        }
        if (overviewFrameOptions.getPitchUpdatesAllowed()) {
            builder2.pitch(this.overviewPitchProperty.get());
        }
        if (overviewFrameOptions.getPaddingUpdatesAllowed()) {
            builder2.padding(getOverviewPadding());
        }
        this.overviewCameraOptions = builder2.build();
        CameraOptions followingCameraOptions = this.followingCameraOptions;
        Intrinsics.i(followingCameraOptions, "followingCameraOptions");
        CameraOptions overviewCameraOptions = this.overviewCameraOptions;
        Intrinsics.i(overviewCameraOptions, "overviewCameraOptions");
        setViewportData(new ViewportData(followingCameraOptions, overviewCameraOptions));
    }

    public final void followingBearingPropertyOverride(@Nullable Double value) {
        this.followingBearingProperty.setOverride(value);
    }

    public final void followingCenterPropertyOverride(@Nullable Point value) {
        this.followingCenterProperty.setOverride(value);
    }

    public final void followingPitchPropertyOverride(@Nullable Double value) {
        this.followingPitchProperty.setOverride(value);
    }

    public final void followingZoomPropertyOverride(@Nullable Double value) {
        this.followingZoomProperty.setOverride(value);
    }

    @Nullable
    public final MapboxNavigationViewportDataSourceDebugger getDebugger() {
        return this.debugger;
    }

    @NotNull
    public final EdgeInsets getFollowingPadding() {
        return this.followingPadding;
    }

    @NotNull
    public final MapboxNavigationViewportDataSourceOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final EdgeInsets getOverviewPadding() {
        return this.overviewPadding;
    }

    @Override // com.mapbox.navigation.ui.maps.camera.data.ViewportDataSource
    @NotNull
    public ViewportData getViewportData() {
        return this.viewportData;
    }

    public final void onLocationChanged(@NotNull Location location) {
        Intrinsics.j(location, "location");
        this.targetLocation = location;
    }

    @Deprecated(message = "use #onRouteChanged(NavigationRoute) instead", replaceWith = @ReplaceWith(expression = "onRouteChanged(route.toNavigationRoute())", imports = {"com.mapbox.navigation.base.route.toNavigationRoute"}))
    public final void onRouteChanged(@NotNull DirectionsRoute route) {
        Intrinsics.j(route, "route");
        onRouteChanged(NavigationRouteEx.toNavigationRoute(route));
    }

    public final void onRouteProgressChanged(@NotNull RouteProgress routeProgress) {
        Intrinsics.j(routeProgress, "routeProgress");
        NavigationRoute navigationRoute = this.navigationRoute;
        if (navigationRoute == null) {
            LoggerProviderKt.logW("You're calling #onRouteProgressChanged but you didn't call #onRouteChanged.", LOG_CATEGORY);
            clearProgressData();
            return;
        }
        if (!DirectionsRouteEx.isSameRoute(navigationRoute.getDirectionsRoute(), routeProgress.getRoute())) {
            LoggerProviderKt.logE("Provided route (#onRouteChanged) and navigated route (#onRouteProgressChanged) are not the same. Aborting framed geometry updates based on route progress.", LOG_CATEGORY);
            clearProgressData();
            return;
        }
        RouteLegProgress currentLegProgress = routeProgress.getCurrentLegProgress();
        RouteLegProgress currentLegProgress2 = routeProgress.getCurrentLegProgress();
        Unit unit = null;
        RouteStepProgress currentStepProgress = currentLegProgress2 == null ? null : currentLegProgress2.getCurrentStepProgress();
        if (currentLegProgress != null && currentStepProgress != null) {
            ViewportProperty.PitchProperty pitchProperty = this.followingPitchProperty;
            ViewportDataSourceProcessor viewportDataSourceProcessor = ViewportDataSourceProcessor.INSTANCE;
            pitchProperty.setFallback(Double.valueOf(viewportDataSourceProcessor.getPitchFallbackFromRouteProgress(routeProgress, getOptions().getFollowingFrameOptions())));
            this.pointsToFrameOnCurrentStep = getOptions().getFollowingFrameOptions().getFramingStrategy().getPointsToFrameOnCurrentStep(routeProgress, getOptions().getFollowingFrameOptions(), this.averageIntersectionDistancesOnRoute);
            this.pointsToFrameAfterCurrentStep = getOptions().getFollowingFrameOptions().getFramingStrategy().getPointsToFrameAfterCurrentManeuver(routeProgress, getOptions().getFollowingFrameOptions(), this.postManeuverFramingPoints);
            this.simplifiedRemainingPointsOnRoute = viewportDataSourceProcessor.getRemainingPointsOnRoute(this.simplifiedCompleteRoutePoints, this.pointsToFrameOnCurrentStep, currentLegProgress, currentStepProgress);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            LoggerProviderKt.logE("You're calling #onRouteProgressChanged with empty leg or step progress.", LOG_CATEGORY);
            clearProgressData();
        }
    }

    public final void overviewBearingPropertyOverride(@Nullable Double value) {
        this.overviewBearingProperty.setOverride(value);
    }

    public final void overviewCenterPropertyOverride(@Nullable Point value) {
        this.overviewCenterProperty.setOverride(value);
    }

    public final void overviewPitchPropertyOverride(@Nullable Double value) {
        this.overviewPitchProperty.setOverride(value);
    }

    public final void overviewZoomPropertyOverride(@Nullable Double value) {
        this.overviewZoomProperty.setOverride(value);
    }

    @Override // com.mapbox.navigation.ui.maps.camera.data.ViewportDataSource
    public void registerUpdateObserver(@NotNull ViewportDataSourceUpdateObserver viewportDataSourceUpdateObserver) {
        Intrinsics.j(viewportDataSourceUpdateObserver, "viewportDataSourceUpdateObserver");
        this.viewportDataSourceUpdateObservers.add(viewportDataSourceUpdateObserver);
        viewportDataSourceUpdateObserver.viewportDataSourceUpdated(this.viewportData);
    }

    public final void setDebugger(@Nullable MapboxNavigationViewportDataSourceDebugger mapboxNavigationViewportDataSourceDebugger) {
        this.debugger = mapboxNavigationViewportDataSourceDebugger;
    }

    public final void setFollowingPadding(@NotNull EdgeInsets edgeInsets) {
        Intrinsics.j(edgeInsets, "<set-?>");
        this.followingPadding = edgeInsets;
    }

    public final void setOverviewPadding(@NotNull EdgeInsets edgeInsets) {
        Intrinsics.j(edgeInsets, "<set-?>");
        this.overviewPadding = edgeInsets;
    }

    @Override // com.mapbox.navigation.ui.maps.camera.data.ViewportDataSource
    public void unregisterUpdateObserver(@NotNull ViewportDataSourceUpdateObserver viewportDataSourceUpdateObserver) {
        Intrinsics.j(viewportDataSourceUpdateObserver, "viewportDataSourceUpdateObserver");
        this.viewportDataSourceUpdateObservers.remove(viewportDataSourceUpdateObserver);
    }

    public final void onRouteChanged(@NotNull NavigationRoute route) {
        Intrinsics.j(route, "route");
        DirectionsRoute directionsRoute = route.getDirectionsRoute();
        NavigationRoute navigationRoute = this.navigationRoute;
        if (DirectionsRouteEx.isSameRoute(directionsRoute, navigationRoute == null ? null : navigationRoute.getDirectionsRoute())) {
            return;
        }
        clearRouteData();
        this.navigationRoute = route;
        ViewportDataSourceProcessor viewportDataSourceProcessor = ViewportDataSourceProcessor.INSTANCE;
        this.completeRoutePoints = viewportDataSourceProcessor.processRoutePoints(route.getDirectionsRoute());
        List<List<List<Point>>> listSimplifyCompleteRoutePoints = viewportDataSourceProcessor.simplifyCompleteRoutePoints(this.options.getOverviewFrameOptions().getGeometrySimplification().getEnabled(), this.options.getOverviewFrameOptions().getGeometrySimplification().getSimplificationFactor(), this.completeRoutePoints);
        this.simplifiedCompleteRoutePoints = listSimplifyCompleteRoutePoints;
        this.simplifiedRemainingPointsOnRoute = g.x(g.x(listSimplifyCompleteRoutePoints));
        FollowingFrameOptions.IntersectionDensityCalculation intersectionDensityCalculation = this.options.getFollowingFrameOptions().getIntersectionDensityCalculation();
        this.averageIntersectionDistancesOnRoute = viewportDataSourceProcessor.processRouteIntersections(intersectionDensityCalculation.getEnabled(), intersectionDensityCalculation.getMinimumDistanceBetweenIntersections(), route.getDirectionsRoute(), this.completeRoutePoints);
        FollowingFrameOptions.FrameGeometryAfterManeuver frameGeometryAfterManeuver = this.options.getFollowingFrameOptions().getFrameGeometryAfterManeuver();
        this.postManeuverFramingPoints = viewportDataSourceProcessor.processRouteForPostManeuverFramingGeometry(frameGeometryAfterManeuver.getEnabled(), frameGeometryAfterManeuver.getDistanceToCoalesceCompoundManeuvers(), frameGeometryAfterManeuver.getDistanceToFrameAfterManeuver(), route.getDirectionsRoute(), this.completeRoutePoints);
    }
}
