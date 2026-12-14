package com.carbit.map.sdk.ui.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.ViewDataBinding;
import com.carbit.map.sdk.CarbitMapSDK;
import com.carbit.map.sdk.R;
import com.carbit.map.sdk.business.NavigationPresenter;
import com.carbit.map.sdk.databinding.ViewHudInfoBinding;
import com.carbit.map.sdk.databinding.ViewNavigationBinding;
import com.carbit.map.sdk.databinding.ViewNavigationLandBinding;
import com.carbit.map.sdk.ui.binding_adapter.MapViewAdapter;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import com.mapbox.api.directions.v5.models.DirectionsRoute;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maneuver.view.MapboxManeuverView;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.data.MapboxNavigationViewportDataSource;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraTransitionOptions;
import com.mapbox.navigation.ui.maps.camera.transition.TransitionEndListener;
import com.mapbox.navigation.ui.maps.location.NavigationLocationProvider;
import com.mapbox.navigation.ui.maps.route.arrow.api.MapboxRouteArrowApi;
import com.mapbox.navigation.ui.maps.route.arrow.api.MapboxRouteArrowView;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineApi;
import com.mapbox.navigation.ui.maps.route.line.api.MapboxRouteLineView;
import com.mapbox.navigation.ui.maps.route.line.model.RouteLine;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016*\u0001#\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001YB3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0014\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?J\b\u0010A\u001a\u00020=H\u0002J\b\u0010B\u001a\u00020=H\u0002J\b\u0010C\u001a\u0004\u0018\u00010DJ\b\u0010E\u001a\u0004\u0018\u00010DJ\b\u0010F\u001a\u0004\u0018\u00010DJ\b\u0010G\u001a\u0004\u0018\u00010DJ\b\u0010H\u001a\u00020=H\u0017J\b\u0010I\u001a\u00020\bH\u0016J\b\u0010J\u001a\u00020=H\u0016J\b\u0010K\u001a\u00020=H\u0016J\b\u0010L\u001a\u00020=H\u0016J\b\u0010M\u001a\u00020=H\u0016J\b\u0010N\u001a\u00020=H\u0016J\u0006\u0010O\u001a\u00020=J\b\u0010P\u001a\u00020=H\u0016J\b\u0010Q\u001a\u00020=H\u0002J\u0006\u0010R\u001a\u00020=J\u0014\u0010S\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?J\u000e\u0010T\u001a\u00020=2\u0006\u0010U\u001a\u00020\bJ\u0010\u0010V\u001a\u00020=2\u0006\u0010U\u001a\u00020\bH\u0016J\u000e\u0010W\u001a\u00020=2\u0006\u0010U\u001a\u00020\bJ\n\u0010X\u001a\u00020=*\u00020\u001fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u000e\u0010%\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R$\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u00103R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/carbit/map/sdk/ui/view/NavigationView;", "Lcom/carbit/map/sdk/ui/view/FloatingView;", "Landroidx/databinding/ViewDataBinding;", "context", "Landroid/content/Context;", "mapView", "Lcom/mapbox/maps/MapView;", "inoperable", "", "land", "mSafeArea", "Landroid/graphics/Rect;", "(Landroid/content/Context;Lcom/mapbox/maps/MapView;ZZLandroid/graphics/Rect;)V", "edgeInsetsLandBottom", "", "edgeInsetsLandLeft", "edgeInsetsLandRight", "edgeInsetsPortBottom", "edgeInsetsPortRight", "edgeInsetsPortTop", "followingPadding", "Lcom/mapbox/maps/EdgeInsets;", "getLand", "()Z", "lastNavigationCameraState", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "getMSafeArea", "()Landroid/graphics/Rect;", "maneuverView", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "navigationLocationProvider", "Lcom/mapbox/navigation/ui/maps/location/NavigationLocationProvider;", "navigationObserver", "com/carbit/map/sdk/ui/view/NavigationView$navigationObserver$1", "Lcom/carbit/map/sdk/ui/view/NavigationView$navigationObserver$1;", "overviewPadding", "ratio", "routeArrowApi", "Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowApi;", "routeArrowView", "Lcom/mapbox/navigation/ui/maps/route/arrow/api/MapboxRouteArrowView;", "routeLineApi", "Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineApi;", "routeLineView", "Lcom/mapbox/navigation/ui/maps/route/line/api/MapboxRouteLineView;", EasyDriveProp.VALUE, "showTopCross", "getShowTopCross", "setShowTopCross", "(Z)V", "vHudInfoBinding", "Lcom/carbit/map/sdk/databinding/ViewHudInfoBinding;", "viewNavigationBinding", "Lcom/carbit/map/sdk/databinding/ViewNavigationBinding;", "viewNavigationLandBinding", "Lcom/carbit/map/sdk/databinding/ViewNavigationLandBinding;", "viewportDataSource", "Lcom/mapbox/navigation/ui/maps/camera/data/MapboxNavigationViewportDataSource;", "addRouteLineOnMap", "", MapExtensionsKt.ROUTES_SOURCE, "", "Lcom/mapbox/api/directions/v5/models/DirectionsRoute;", "cancelCameraState", "clearRouteLineOnMap", "getRemainingDistance", "", "getRemainingDistanceUnit", "getRemainingTime", "getRemainingTimeUnit", "initView", "onBackPressed", "onDestroy", "onPause", "onResume", "onStart", "onStop", "onStyleLoaded", "onThemeUpdate", "resetCameraState", "resetManeuverViewWidth", "setRouteAndStartNavigation", "showGroup", "show", "showHome", "showMirror", "requestNavigationCameraToFollowingEx", "Companion", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationView extends FloatingView<ViewDataBinding> {

    @NotNull
    public static final String ROAD_LABEL = "road-label";

    @NotNull
    public static final String TAG = "NavigationView";
    private final double edgeInsetsLandBottom;
    private final double edgeInsetsLandLeft;
    private final double edgeInsetsLandRight;
    private final double edgeInsetsPortBottom;
    private final double edgeInsetsPortRight;
    private final double edgeInsetsPortTop;
    private EdgeInsets followingPadding;
    private final boolean inoperable;
    private final boolean land;

    @NotNull
    private NavigationCameraState lastNavigationCameraState;

    @NotNull
    private final Rect mSafeArea;

    @Nullable
    private MapboxManeuverView maneuverView;
    private NavigationCamera navigationCamera;

    @NotNull
    private final NavigationLocationProvider navigationLocationProvider;

    @NotNull
    private final NavigationView$navigationObserver$1 navigationObserver;
    private EdgeInsets overviewPadding;
    private final double ratio;

    @NotNull
    private final MapboxRouteArrowApi routeArrowApi;
    private MapboxRouteArrowView routeArrowView;
    private MapboxRouteLineApi routeLineApi;
    private MapboxRouteLineView routeLineView;
    private boolean showTopCross;

    @Nullable
    private ViewHudInfoBinding vHudInfoBinding;

    @Nullable
    private ViewNavigationBinding viewNavigationBinding;

    @Nullable
    private ViewNavigationLandBinding viewNavigationLandBinding;
    private MapboxNavigationViewportDataSource viewportDataSource;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationCameraState.values().length];
            iArr[NavigationCameraState.TRANSITION_TO_FOLLOWING.ordinal()] = 1;
            iArr[NavigationCameraState.FOLLOWING.ordinal()] = 2;
            iArr[NavigationCameraState.TRANSITION_TO_OVERVIEW.ordinal()] = 3;
            iArr[NavigationCameraState.OVERVIEW.ordinal()] = 4;
            iArr[NavigationCameraState.IDLE.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ NavigationView(Context context, MapView mapView, boolean z6, boolean z7, Rect rect, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapView, (i7 & 4) != 0 ? false : z6, (i7 & 8) != 0 ? true : z7, (i7 & 16) != 0 ? new Rect() : rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addRouteLineOnMap$lambda-15, reason: not valid java name */
    public static final void m1459addRouteLineOnMap$lambda15(NavigationView this$0, Expected value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(value, "value");
        Style style = this$0.getMapView().getMapboxMap().getStyle();
        if (style == null) {
            return;
        }
        MapboxRouteLineView mapboxRouteLineView = this$0.routeLineView;
        if (mapboxRouteLineView == null) {
            Intrinsics.B("routeLineView");
            mapboxRouteLineView = null;
        }
        mapboxRouteLineView.renderRouteDrawData(style, value);
    }

    private final void cancelCameraState() {
        NavigationCamera navigationCamera = this.navigationCamera;
        NavigationCamera navigationCamera2 = null;
        if (navigationCamera == null) {
            Intrinsics.B("navigationCamera");
            navigationCamera = null;
        }
        if (navigationCamera.getState() != NavigationCameraState.IDLE) {
            L.d(TAG, "cancelCameraState");
            NavigationCamera navigationCamera3 = this.navigationCamera;
            if (navigationCamera3 == null) {
                Intrinsics.B("navigationCamera");
                navigationCamera3 = null;
            }
            this.lastNavigationCameraState = navigationCamera3.getState();
            NavigationCamera navigationCamera4 = this.navigationCamera;
            if (navigationCamera4 == null) {
                Intrinsics.B("navigationCamera");
            } else {
                navigationCamera2 = navigationCamera4;
            }
            navigationCamera2.requestNavigationCameraToIdle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearRouteLineOnMap() {
        final Style style = getMapView().getMapboxMap().getStyle();
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = null;
        if (style != null) {
            MapboxRouteLineApi mapboxRouteLineApi = this.routeLineApi;
            if (mapboxRouteLineApi == null) {
                Intrinsics.B("routeLineApi");
                mapboxRouteLineApi = null;
            }
            mapboxRouteLineApi.clearRouteLine(new MapboxNavigationConsumer() { // from class: com.carbit.map.sdk.ui.view.u0
                @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
                public final void accept(Object obj) {
                    NavigationView.m1460clearRouteLineOnMap$lambda16(this.f2211a, style, (Expected) obj);
                }
            });
            MapboxRouteArrowView mapboxRouteArrowView = this.routeArrowView;
            if (mapboxRouteArrowView == null) {
                Intrinsics.B("routeArrowView");
                mapboxRouteArrowView = null;
            }
            mapboxRouteArrowView.render(style, this.routeArrowApi.clearArrows());
        }
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource2 = this.viewportDataSource;
        if (mapboxNavigationViewportDataSource2 == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource2 = null;
        }
        mapboxNavigationViewportDataSource2.clearRouteData();
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource3 = this.viewportDataSource;
        if (mapboxNavigationViewportDataSource3 == null) {
            Intrinsics.B("viewportDataSource");
        } else {
            mapboxNavigationViewportDataSource = mapboxNavigationViewportDataSource3;
        }
        mapboxNavigationViewportDataSource.evaluate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clearRouteLineOnMap$lambda-16, reason: not valid java name */
    public static final void m1460clearRouteLineOnMap$lambda16(NavigationView this$0, Style style, Expected value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(value, "value");
        MapboxRouteLineView mapboxRouteLineView = this$0.routeLineView;
        if (mapboxRouteLineView == null) {
            Intrinsics.B("routeLineView");
            mapboxRouteLineView = null;
        }
        mapboxRouteLineView.renderClearRouteLineValue(style, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-1, reason: not valid java name */
    public static final void m1461initView$lambda1(NavigationView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        NavigationCamera navigationCamera = this$0.navigationCamera;
        if (navigationCamera == null) {
            Intrinsics.B("navigationCamera");
            navigationCamera = null;
        }
        this$0.requestNavigationCameraToFollowingEx(navigationCamera);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-10, reason: not valid java name */
    public static final void m1462initView$lambda10(NavigationView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null) {
            return;
        }
        carbitMapView.goSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-2, reason: not valid java name */
    public static final void m1463initView$lambda2(NavigationView this$0, NavigationCameraState navigationCameraState) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(navigationCameraState, "navigationCameraState");
        int i7 = WhenMappings.$EnumSwitchMapping$0[navigationCameraState.ordinal()];
        if (i7 == 1 || i7 == 2) {
            ViewNavigationBinding viewNavigationBinding = this$0.viewNavigationBinding;
            if (viewNavigationBinding != null) {
                viewNavigationBinding.setShowLocation(Boolean.FALSE);
            }
            ViewNavigationLandBinding viewNavigationLandBinding = this$0.viewNavigationLandBinding;
            if (viewNavigationLandBinding == null) {
                return;
            }
            viewNavigationLandBinding.setShowLocation(Boolean.FALSE);
            return;
        }
        if (i7 == 3 || i7 == 4 || i7 == 5) {
            ViewNavigationBinding viewNavigationBinding2 = this$0.viewNavigationBinding;
            if (viewNavigationBinding2 != null) {
                viewNavigationBinding2.setShowLocation(Boolean.valueOf(!this$0.inoperable));
            }
            ViewNavigationLandBinding viewNavigationLandBinding2 = this$0.viewNavigationLandBinding;
            if (viewNavigationLandBinding2 == null) {
                return;
            }
            viewNavigationLandBinding2.setShowLocation(Boolean.valueOf(!this$0.inoperable));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-3, reason: not valid java name */
    public static final void m1464initView$lambda3(ConstraintLayout constraintLayout) {
        View childAt = constraintLayout.getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.width = constraintLayout.getWidth();
        childAt.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-5$lambda-4, reason: not valid java name */
    public static final void m1465initView$lambda5$lambda4(FrameLayout it, NavigationView this$0) {
        double height;
        double d7;
        double height2;
        double d8;
        Intrinsics.j(it, "$it");
        Intrinsics.j(this$0, "this$0");
        ViewGroup.LayoutParams layoutParams = it.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        CarbitMapSDK carbitMapSDK = CarbitMapSDK.INSTANCE;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = carbitMapSDK.getHudLayoutWidth();
        if (this$0.getMSafeArea().top == 0) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = carbitMapSDK.getHudLayoutMargin();
        }
        int i7 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).height;
        Number numberValueOf = this$0.getMSafeArea().top != 0 ? Integer.valueOf(this$0.getMSafeArea().top) : Double.valueOf(i7);
        Number numberValueOf2 = this$0.getMSafeArea().left != 0 ? Integer.valueOf(this$0.getMSafeArea().left) : Double.valueOf(((double) this$0.getMapView().getWidth()) / this$0.ratio);
        if (carbitMapSDK.getCircularMeter()) {
            if (this$0.getMSafeArea().bottom != 0) {
                d7 = this$0.getMSafeArea().bottom;
                height2 = this$0.getMapView().getHeight();
                d8 = this$0.ratio;
                height = d7 + (height2 / d8);
            } else {
                height = ((double) this$0.getMapView().getHeight()) / this$0.ratio;
            }
        } else if (this$0.getMSafeArea().bottom != 0) {
            d7 = this$0.getMSafeArea().bottom;
            height2 = this$0.getMapView().getHeight();
            d8 = this$0.ratio;
            height = d7 + (height2 / d8);
        } else {
            height = i7;
        }
        double d9 = height;
        L.d(TAG, Intrinsics.s("followingPadding.bottom = ", Double.valueOf(d9)));
        Number numberValueOf3 = this$0.getMSafeArea().right != 0 ? Integer.valueOf(this$0.getMSafeArea().right) : Double.valueOf(((double) this$0.getMapView().getWidth()) / this$0.ratio);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = this$0.viewportDataSource;
        if (mapboxNavigationViewportDataSource == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource = null;
        }
        mapboxNavigationViewportDataSource.setFollowingPadding(new EdgeInsets(numberValueOf.doubleValue(), numberValueOf2.doubleValue(), d9, numberValueOf3.doubleValue()));
        it.setVisibility(0);
        it.setElevation(5.0f);
        it.setClipToOutline(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-7$lambda-6, reason: not valid java name */
    public static final void m1466initView$lambda7$lambda6(FrameLayout it, NavigationView this$0) {
        Intrinsics.j(it, "$it");
        Intrinsics.j(this$0, "this$0");
        ViewGroup.LayoutParams layoutParams = it.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).width = CarbitMapSDK.INSTANCE.getHudLayoutWidth();
        Number numberValueOf = this$0.getMSafeArea().top != 0 ? Integer.valueOf(this$0.getMSafeArea().top) : Double.valueOf(this$0.edgeInsetsPortTop + (((((double) this$0.getMapView().getHeight()) - this$0.edgeInsetsPortTop) - this$0.edgeInsetsPortBottom) / this$0.ratio));
        Number numberValueOf2 = this$0.getMSafeArea().left != 0 ? Integer.valueOf(this$0.getMSafeArea().left) : Double.valueOf(((double) this$0.getMapView().getWidth()) / this$0.ratio);
        Number numberValueOf3 = this$0.getMSafeArea().bottom != 0 ? Integer.valueOf(this$0.getMSafeArea().bottom) : Double.valueOf(this$0.edgeInsetsPortBottom + (((((double) this$0.getMapView().getHeight()) - this$0.edgeInsetsPortTop) - this$0.edgeInsetsPortBottom) / 4.0d));
        Number numberValueOf4 = this$0.getMSafeArea().right != 0 ? Integer.valueOf(this$0.getMSafeArea().right) : Double.valueOf(((double) this$0.getMapView().getWidth()) / this$0.ratio);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = this$0.viewportDataSource;
        if (mapboxNavigationViewportDataSource == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource = null;
        }
        mapboxNavigationViewportDataSource.setFollowingPadding(new EdgeInsets(numberValueOf.doubleValue(), numberValueOf2.doubleValue(), (((double) this$0.getMapView().getHeight()) / this$0.ratio) + numberValueOf3.doubleValue(), numberValueOf4.doubleValue()));
        it.setVisibility(0);
        it.setElevation(5.0f);
        it.setClipToOutline(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-8, reason: not valid java name */
    public static final void m1467initView$lambda8(NavigationView this$0, View view) {
        NavigationCamera navigationCamera;
        Intrinsics.j(this$0, "this$0");
        StringBuilder sb = new StringBuilder();
        sb.append("followingPadding= ");
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = this$0.viewportDataSource;
        NavigationCamera navigationCamera2 = null;
        if (mapboxNavigationViewportDataSource == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource = null;
        }
        sb.append(mapboxNavigationViewportDataSource);
        sb.append(".followingPadding}");
        L.d(TAG, sb.toString());
        NavigationCamera navigationCamera3 = this$0.navigationCamera;
        if (navigationCamera3 == null) {
            Intrinsics.B("navigationCamera");
            navigationCamera3 = null;
        }
        if (navigationCamera3.getState() != NavigationCameraState.OVERVIEW) {
            NavigationCamera navigationCamera4 = this$0.navigationCamera;
            if (navigationCamera4 == null) {
                Intrinsics.B("navigationCamera");
                navigationCamera4 = null;
            }
            if (navigationCamera4.getState() != NavigationCameraState.TRANSITION_TO_OVERVIEW) {
                NavigationCamera navigationCamera5 = this$0.navigationCamera;
                if (navigationCamera5 == null) {
                    Intrinsics.B("navigationCamera");
                    navigationCamera = null;
                } else {
                    navigationCamera = navigationCamera5;
                }
                NavigationCamera.requestNavigationCameraToOverview$default(navigationCamera, (NavigationCameraTransitionOptions) null, (NavigationCameraTransitionOptions) null, (TransitionEndListener) null, 7, (Object) null);
                return;
            }
        }
        NavigationCamera navigationCamera6 = this$0.navigationCamera;
        if (navigationCamera6 == null) {
            Intrinsics.B("navigationCamera");
        } else {
            navigationCamera2 = navigationCamera6;
        }
        this$0.requestNavigationCameraToFollowingEx(navigationCamera2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initView$lambda-9, reason: not valid java name */
    public static final void m1468initView$lambda9(View view) {
        NavigationPresenter.stopNavi$default(NavigationPresenter.INSTANCE, false, 1, null);
    }

    private final void resetCameraState() {
        NavigationCamera navigationCamera;
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.lastNavigationCameraState.ordinal()];
        NavigationCamera navigationCamera2 = null;
        if (i7 == 1 || i7 == 2) {
            NavigationCamera navigationCamera3 = this.navigationCamera;
            if (navigationCamera3 == null) {
                Intrinsics.B("navigationCamera");
            } else {
                navigationCamera2 = navigationCamera3;
            }
            requestNavigationCameraToFollowingEx(navigationCamera2);
            return;
        }
        if (i7 == 3 || i7 == 4) {
            NavigationCamera navigationCamera4 = this.navigationCamera;
            if (navigationCamera4 == null) {
                Intrinsics.B("navigationCamera");
                navigationCamera = null;
            } else {
                navigationCamera = navigationCamera4;
            }
            NavigationCamera.requestNavigationCameraToOverview$default(navigationCamera, (NavigationCameraTransitionOptions) null, (NavigationCameraTransitionOptions) null, (TransitionEndListener) null, 7, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showMirror$lambda-17, reason: not valid java name */
    public static final void m1469showMirror$lambda17(NavigationView this$0, View view) {
        Function0<Unit> mirrorButtonEvent;
        Intrinsics.j(this$0, "this$0");
        CarbitMapView carbitMapView = this$0.getCarbitMapView();
        if (carbitMapView == null || (mirrorButtonEvent = carbitMapView.getMirrorButtonEvent()) == null) {
            return;
        }
        mirrorButtonEvent.invoke();
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView, com.carbit.map.sdk.ui.view.CustomView
    public void _$_clearFindViewByIdCache() {
    }

    public final void addRouteLineOnMap(@NotNull List<? extends DirectionsRoute> routes) {
        Intrinsics.j(routes, "routes");
        L.d(TAG, "addRouteLineOnMap");
        DirectionsRoute directionsRoute = (DirectionsRoute) CollectionsKt___CollectionsKt.g0(routes);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource = null;
        List<RouteLine> listE = kotlin.collections.e.e(new RouteLine(directionsRoute, null));
        MapboxRouteLineApi mapboxRouteLineApi = this.routeLineApi;
        if (mapboxRouteLineApi == null) {
            Intrinsics.B("routeLineApi");
            mapboxRouteLineApi = null;
        }
        mapboxRouteLineApi.setRoutes(listE, new MapboxNavigationConsumer() { // from class: com.carbit.map.sdk.ui.view.t0
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(Object obj) {
                NavigationView.m1459addRouteLineOnMap$lambda15(this.f2136a, (Expected) obj);
            }
        });
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource2 = this.viewportDataSource;
        if (mapboxNavigationViewportDataSource2 == null) {
            Intrinsics.B("viewportDataSource");
            mapboxNavigationViewportDataSource2 = null;
        }
        mapboxNavigationViewportDataSource2.onRouteChanged(directionsRoute);
        MapboxNavigationViewportDataSource mapboxNavigationViewportDataSource3 = this.viewportDataSource;
        if (mapboxNavigationViewportDataSource3 == null) {
            Intrinsics.B("viewportDataSource");
        } else {
            mapboxNavigationViewportDataSource = mapboxNavigationViewportDataSource3;
        }
        mapboxNavigationViewportDataSource.evaluate();
    }

    public final boolean getLand() {
        return this.land;
    }

    @NotNull
    public final Rect getMSafeArea() {
        return this.mSafeArea;
    }

    @Nullable
    public final String getRemainingDistance() {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        String remainingDistanceText = viewNavigationBinding == null ? null : viewNavigationBinding.getRemainingDistanceText();
        if (remainingDistanceText != null) {
            return remainingDistanceText;
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null) {
            return null;
        }
        return viewNavigationLandBinding.getRemainingDistanceText();
    }

    @Nullable
    public final String getRemainingDistanceUnit() {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        String distanceUnit = viewNavigationBinding == null ? null : viewNavigationBinding.getDistanceUnit();
        if (distanceUnit != null) {
            return distanceUnit;
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null) {
            return null;
        }
        return viewNavigationLandBinding.getDistanceUnit();
    }

    @Nullable
    public final String getRemainingTime() {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        String remainingTimeText = viewNavigationBinding == null ? null : viewNavigationBinding.getRemainingTimeText();
        if (remainingTimeText != null) {
            return remainingTimeText;
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null) {
            return null;
        }
        return viewNavigationLandBinding.getRemainingTimeText();
    }

    @Nullable
    public final String getRemainingTimeUnit() {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        String remainingTimeUnit = viewNavigationBinding == null ? null : viewNavigationBinding.getRemainingTimeUnit();
        if (remainingTimeUnit != null) {
            return remainingTimeUnit;
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null) {
            return null;
        }
        return viewNavigationLandBinding.getRemainingTimeUnit();
    }

    public final boolean getShowTopCross() {
        return this.showTopCross;
    }

    /* JADX WARN: Code restructure failed: missing block: B:266:0x0586, code lost:
    
        r9 = 0;
     */
    @Override // com.carbit.map.sdk.ui.view.FloatingView
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() {
        /*
            Method dump skipped, instruction units count: 1656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.carbit.map.sdk.ui.view.NavigationView.initView():void");
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public boolean onBackPressed() {
        NavigationCamera navigationCamera = this.navigationCamera;
        if (navigationCamera == null) {
            Intrinsics.B("navigationCamera");
            navigationCamera = null;
        }
        navigationCamera.requestNavigationCameraToIdle();
        return true;
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onDestroy() {
        MapboxRouteLineView mapboxRouteLineView = null;
        CameraAnimationsPlugin.DefaultImpls.cancelAllAnimators$default(CameraAnimationsUtils.getCamera(getMapView()), null, 1, null);
        MapboxRouteLineApi mapboxRouteLineApi = this.routeLineApi;
        if (mapboxRouteLineApi == null) {
            Intrinsics.B("routeLineApi");
            mapboxRouteLineApi = null;
        }
        mapboxRouteLineApi.cancel();
        MapboxRouteLineView mapboxRouteLineView2 = this.routeLineView;
        if (mapboxRouteLineView2 == null) {
            Intrinsics.B("routeLineView");
        } else {
            mapboxRouteLineView = mapboxRouteLineView2;
        }
        mapboxRouteLineView.cancel();
        clearRouteLineOnMap();
        NavigationPresenter.INSTANCE.removeNavigationObserver(this.navigationObserver);
        super.onDestroy();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onPause() {
        cancelCameraState();
        NavigationPresenter.INSTANCE.removeNavigationObserver(this.navigationObserver);
        super.onPause();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onResume() {
        resetCameraState();
        NavigationPresenter.INSTANCE.addNavigationObserver(this.navigationObserver);
        super.onResume();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStart() {
        resetCameraState();
        NavigationPresenter.INSTANCE.addNavigationObserver(this.navigationObserver);
        super.onStart();
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onStop() {
        cancelCameraState();
        NavigationPresenter.INSTANCE.removeNavigationObserver(this.navigationObserver);
        super.onStop();
    }

    public final void onStyleLoaded() {
        NavigationCamera navigationCamera = this.navigationCamera;
        if (navigationCamera == null) {
            Intrinsics.B("navigationCamera");
            navigationCamera = null;
        }
        requestNavigationCameraToFollowingEx(navigationCamera);
    }

    @Override // com.carbit.map.sdk.ui.view.CustomView
    public void onThemeUpdate() {
        super.onThemeUpdate();
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_no_tracking_normal));
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding != null) {
            viewNavigationLandBinding.setTrackingDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_no_tracking_normal));
        }
        ViewNavigationBinding viewNavigationBinding2 = this.viewNavigationBinding;
        if (viewNavigationBinding2 != null) {
            viewNavigationBinding2.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_no_tracking_pressed));
        }
        ViewNavigationLandBinding viewNavigationLandBinding2 = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding2 == null) {
            return;
        }
        viewNavigationLandBinding2.setTrackingPressedDrawable(ContextCompat.getDrawable(getContext(), R.drawable.ic_no_tracking_pressed));
    }

    public final void requestNavigationCameraToFollowingEx(@NotNull NavigationCamera navigationCamera) {
        Intrinsics.j(navigationCamera, "<this>");
        NavigationCamera.requestNavigationCameraToFollowing$default(navigationCamera, new NavigationCameraTransitionOptions.Builder().maxDuration(0L).build(), (NavigationCameraTransitionOptions) null, (TransitionEndListener) null, 6, (Object) null);
    }

    public final void resetManeuverViewWidth() {
        MapboxManeuverView mapboxManeuverView;
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null || (mapboxManeuverView = viewNavigationLandBinding.maneuverView) == null || getMapView().getWidth() <= 0) {
            return;
        }
        if (getLand()) {
            MapViewAdapter.setSubViewWidth(mapboxManeuverView, getContext().getResources().getDisplayMetrics().density * 260.0f);
        } else {
            MapViewAdapter.setSubViewWidth(mapboxManeuverView, (float) (((double) getMapView().getWidth()) * 0.45d));
        }
    }

    public final void setRouteAndStartNavigation(@NotNull List<? extends DirectionsRoute> routes) {
        Intrinsics.j(routes, "routes");
        Point locationPoint = CarbitMapSDK.INSTANCE.getLocationPoint();
        if (locationPoint != null) {
            MapboxMap mapboxMap = getMapView().getMapboxMap();
            CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(locationPoint).build();
            Intrinsics.i(cameraOptionsBuild, "Builder().center(it).build()");
            mapboxMap.setCamera(cameraOptionsBuild);
        }
        NavigationPresenter navigationPresenter = NavigationPresenter.INSTANCE;
        Context context = getContext();
        Intrinsics.i(context, "context");
        navigationPresenter.startNavi(routes, context);
    }

    public final void setShowTopCross(boolean z6) {
        L.e(TAG, Intrinsics.s("terra  showTopCross :  ", Boolean.valueOf(z6)));
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setShowPresentationCross(Boolean.valueOf(z6));
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding != null) {
            viewNavigationLandBinding.setShowPresentationCross(Boolean.valueOf(z6));
        }
        this.showTopCross = z6;
        if (z6) {
            ImageButton btnCompass = getBtnCompass();
            if (btnCompass == null) {
                return;
            }
            btnCompass.setVisibility(4);
            return;
        }
        ImageButton btnCompass2 = getBtnCompass();
        if (btnCompass2 == null) {
            return;
        }
        btnCompass2.setVisibility(0);
    }

    public final void showGroup(boolean show) {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        boolean z6 = false;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setShowGroup(Boolean.valueOf(show && CarbitMapSDK.INSTANCE.getGroupEnable()));
        }
        ViewNavigationLandBinding viewNavigationLandBinding = this.viewNavigationLandBinding;
        if (viewNavigationLandBinding == null) {
            return;
        }
        if (show && CarbitMapSDK.INSTANCE.getGroupEnable()) {
            z6 = true;
        }
        viewNavigationLandBinding.setShowGroup(Boolean.valueOf(z6));
    }

    @Override // com.carbit.map.sdk.ui.view.FloatingView
    public void showHome(boolean show) {
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        if (viewNavigationBinding == null) {
            return;
        }
        viewNavigationBinding.setShowHome(Boolean.valueOf(show));
    }

    public final void showMirror(boolean show) {
        ImageButton imageButton;
        ImageButton imageButton2;
        ViewNavigationBinding viewNavigationBinding = this.viewNavigationBinding;
        if (viewNavigationBinding != null) {
            viewNavigationBinding.setShowMirror(Boolean.valueOf(show));
        }
        if (show) {
            ViewNavigationBinding viewNavigationBinding2 = this.viewNavigationBinding;
            if (viewNavigationBinding2 == null || (imageButton2 = viewNavigationBinding2.btnMirror) == null) {
                return;
            }
            imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.carbit.map.sdk.ui.view.d1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NavigationView.m1469showMirror$lambda17(this.f2006b, view);
                }
            });
            return;
        }
        ViewNavigationBinding viewNavigationBinding3 = this.viewNavigationBinding;
        if (viewNavigationBinding3 == null || (imageButton = viewNavigationBinding3.btnMirror) == null) {
            return;
        }
        imageButton.setOnClickListener(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NavigationView(@NotNull Context context, @NotNull MapView mapView, boolean z6, boolean z7, @NotNull Rect mSafeArea) {
        super(context, mapView);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(mSafeArea, "mSafeArea");
        this.inoperable = z6;
        this.land = z7;
        this.mSafeArea = mSafeArea;
        this.navigationLocationProvider = new NavigationLocationProvider();
        this.routeArrowApi = new MapboxRouteArrowApi();
        this.edgeInsetsLandLeft = (((double) mapView.getWidth()) * 0.45d) + ((double) getResources().getDimensionPixelSize(R.dimen.dp_16));
        this.edgeInsetsLandRight = getResources().getDimensionPixelSize(R.dimen.dp_58);
        this.edgeInsetsLandBottom = getResources().getDimensionPixelSize(R.dimen.dp_58);
        this.edgeInsetsPortTop = getResources().getDimensionPixelSize(R.dimen.dp_116);
        this.edgeInsetsPortBottom = getResources().getDimensionPixelSize(R.dimen.dp_174);
        this.edgeInsetsPortRight = getResources().getDimensionPixelSize(R.dimen.dp_58);
        this.ratio = 10.0d;
        this.navigationObserver = new NavigationView$navigationObserver$1(this, mapView);
        inflate(z7 ? R.layout.view_navigation_land : R.layout.view_navigation);
        if (z7) {
            this.viewNavigationLandBinding = (ViewNavigationLandBinding) getMBinding();
        } else {
            this.viewNavigationBinding = (ViewNavigationBinding) getMBinding();
        }
        init();
        this.lastNavigationCameraState = NavigationCameraState.IDLE;
    }
}
