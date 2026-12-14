package com.mapbox.navigation.ui.maps.camera.lifecycle;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import androidx.annotation.UiThread;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import com.mapbox.maps.plugin.animation.MapAnimationOwnerRegistry;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.maps.plugin.gestures.GesturesPlugin;
import com.mapbox.maps.plugin.gestures.OnMoveListener;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraStateChangedObserver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020$H\u0002J\u0010\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020&H\u0007J\b\u0010,\u001a\u00020&H\u0007J\"\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016J\"\u00104\u001a\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016J4\u00105\u001a\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u00106\u001a\u0002012\b\u00107\u001a\u0004\u0018\u0001032\u0006\u00108\u001a\u0002012\b\u00109\u001a\u0004\u0018\u000103H\u0016J\"\u0010:\u001a\u00020&2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0018@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandler;", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsLifecycleListener;", "context", "Landroid/content/Context;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "gesturesPlugin", "Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;", "locationPlugin", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;", "scaleActionListener", "Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureActionListener;", "options", "Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions;", "(Landroid/content/Context;Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/plugin/gestures/GesturesPlugin;Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin;Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureActionListener;Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions;)V", "customGesturesManager", "Lcom/mapbox/android/gestures/AndroidGesturesManager;", "getCustomGesturesManager", "()Lcom/mapbox/android/gestures/AndroidGesturesManager;", "initialGesturesManager", "getInitialGesturesManager", "<set-?>", "", "isInitialized", "()Z", "navigationCameraStateChangedObserver", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraStateChangedObserver;", "onCameraChangedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnCameraChangeListener;", "onIndicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "onMoveListener", "Lcom/mapbox/maps/plugin/gestures/OnMoveListener;", "puckScreenPosition", "Lcom/mapbox/geojson/Point;", "adjustFocalPoint", "", "puckPosition", "adjustGesturesThresholds", "moveGestureDetector", "Lcom/mapbox/android/gestures/MoveGestureDetector;", "cleanup", "initialize", "onAnimatorCancelling", "type", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "animator", "Landroid/animation/ValueAnimator;", "owner", "", "onAnimatorEnding", "onAnimatorInterrupting", "runningAnimator", "runningAnimatorOwner", "newAnimator", "newAnimatorOwner", "onAnimatorStarting", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationScaleGestureHandler implements CameraAnimationsLifecycleListener {

    @NotNull
    private final AndroidGesturesManager customGesturesManager;

    @NotNull
    private final GesturesPlugin gesturesPlugin;

    @NotNull
    private final AndroidGesturesManager initialGesturesManager;
    private boolean isInitialized;

    @NotNull
    private final LocationComponentPlugin locationPlugin;

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private final NavigationCamera navigationCamera;

    @NotNull
    private final NavigationCameraStateChangedObserver navigationCameraStateChangedObserver;

    @NotNull
    private final OnCameraChangeListener onCameraChangedListener;

    @NotNull
    private final OnIndicatorPositionChangedListener onIndicatorPositionChangedListener;

    @NotNull
    private final OnMoveListener onMoveListener;

    @NotNull
    private final NavigationScaleGestureHandlerOptions options;

    @Nullable
    private Point puckScreenPosition;

    @Nullable
    private final NavigationScaleGestureActionListener scaleActionListener;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraAnimatorType.values().length];
            iArr[CameraAnimatorType.ZOOM.ordinal()] = 1;
            iArr[CameraAnimatorType.ANCHOR.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public NavigationScaleGestureHandler(@NotNull Context context, @NotNull NavigationCamera navigationCamera, @NotNull MapboxMap mapboxMap, @NotNull GesturesPlugin gesturesPlugin, @NotNull LocationComponentPlugin locationPlugin, @Nullable NavigationScaleGestureActionListener navigationScaleGestureActionListener, @NotNull NavigationScaleGestureHandlerOptions options) {
        Intrinsics.j(context, "context");
        Intrinsics.j(navigationCamera, "navigationCamera");
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(gesturesPlugin, "gesturesPlugin");
        Intrinsics.j(locationPlugin, "locationPlugin");
        Intrinsics.j(options, "options");
        this.navigationCamera = navigationCamera;
        this.mapboxMap = mapboxMap;
        this.gesturesPlugin = gesturesPlugin;
        this.locationPlugin = locationPlugin;
        this.scaleActionListener = navigationScaleGestureActionListener;
        this.options = options;
        this.initialGesturesManager = gesturesPlugin.getGesturesManager();
        this.customGesturesManager = NavigationCameraLifecycleProvider.INSTANCE.getCustomGesturesManager(context, new Function1<AndroidGesturesManager, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationScaleGestureHandler$customGesturesManager$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AndroidGesturesManager) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull AndroidGesturesManager gesturesManager) {
                Intrinsics.j(gesturesManager, "gesturesManager");
                NavigationScaleGestureHandler navigationScaleGestureHandler = this.this$0;
                MoveGestureDetector moveGestureDetector = gesturesManager.getMoveGestureDetector();
                Intrinsics.i(moveGestureDetector, "gesturesManager.moveGestureDetector");
                navigationScaleGestureHandler.adjustGesturesThresholds(moveGestureDetector);
            }
        });
        this.onMoveListener = new OnMoveListener() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationScaleGestureHandler$onMoveListener$1
            private boolean interrupt;

            private final void applyMultiFingerMoveThreshold(MoveGestureDetector detector) {
                if (detector.getMoveThreshold() == this.this$0.options.getFollowingMultiFingerMoveThreshold()) {
                    return;
                }
                detector.setMoveThreshold(this.this$0.options.getFollowingMultiFingerMoveThreshold());
                this.interrupt = true;
            }

            private final void applyMultiFingerThresholdArea(MoveGestureDetector detector) {
                RectF moveThresholdRect = detector.getMoveThresholdRect();
                if (moveThresholdRect != null && !Intrinsics.e(moveThresholdRect, this.this$0.options.getFollowingMultiFingerProtectedMoveArea())) {
                    detector.setMoveThresholdRect(this.this$0.options.getFollowingMultiFingerProtectedMoveArea());
                    this.interrupt = true;
                } else {
                    if (moveThresholdRect != null || this.this$0.options.getFollowingMultiFingerProtectedMoveArea() == null) {
                        return;
                    }
                    detector.setMoveThresholdRect(this.this$0.options.getFollowingMultiFingerProtectedMoveArea());
                    this.interrupt = true;
                }
            }

            private final void applySingleFingerMoveThreshold(MoveGestureDetector detector) {
                if (detector.getMoveThreshold() == this.this$0.options.getFollowingInitialMoveThreshold()) {
                    return;
                }
                detector.setMoveThreshold(this.this$0.options.getFollowingInitialMoveThreshold());
                this.interrupt = true;
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public boolean onMove(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                if (this.interrupt) {
                    detector.interrupt();
                    return false;
                }
                if (this.this$0.navigationCamera.getState() == NavigationCameraState.FOLLOWING) {
                    this.this$0.navigationCamera.requestNavigationCameraToIdle();
                    detector.interrupt();
                }
                return false;
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveBegin(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                if (this.this$0.navigationCamera.getState() != NavigationCameraState.FOLLOWING) {
                    this.this$0.navigationCamera.requestNavigationCameraToIdle();
                } else if (detector.getPointersCount() <= 1) {
                    applySingleFingerMoveThreshold(detector);
                } else {
                    applyMultiFingerThresholdArea(detector);
                    applyMultiFingerMoveThreshold(detector);
                }
            }

            @Override // com.mapbox.maps.plugin.gestures.OnMoveListener
            public void onMoveEnd(@NotNull MoveGestureDetector detector) {
                Intrinsics.j(detector, "detector");
                if (!this.interrupt && this.this$0.navigationCamera.getState() == NavigationCameraState.FOLLOWING) {
                    detector.setMoveThreshold(this.this$0.options.getFollowingInitialMoveThreshold());
                    detector.setMoveThresholdRect(null);
                }
                this.interrupt = false;
            }
        };
        this.onIndicatorPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.a
            @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
            public final void onIndicatorPositionChanged(Point point) {
                NavigationScaleGestureHandler.m2106onIndicatorPositionChangedListener$lambda1(this.f45335a, point);
            }
        };
        this.onCameraChangedListener = new OnCameraChangeListener() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.b
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                NavigationScaleGestureHandler.m2105onCameraChangedListener$lambda3(this.f45336a, cameraChangedEventData);
            }
        };
        this.navigationCameraStateChangedObserver = new NavigationCameraStateChangedObserver() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.c
            @Override // com.mapbox.navigation.ui.maps.camera.state.NavigationCameraStateChangedObserver
            public final void onNavigationCameraStateChanged(NavigationCameraState navigationCameraState) {
                NavigationScaleGestureHandler.m2104navigationCameraStateChangedObserver$lambda4(this.f45337a, navigationCameraState);
            }
        };
    }

    private final void adjustFocalPoint(Point puckPosition) {
        if (this.navigationCamera.getState() != NavigationCameraState.FOLLOWING) {
            this.gesturesPlugin.updateSettings(new Function1<GesturesSettings, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationScaleGestureHandler.adjustFocalPoint.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GesturesSettings) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GesturesSettings updateSettings) {
                    Intrinsics.j(updateSettings, "$this$updateSettings");
                    updateSettings.setFocalPoint(null);
                }
            });
        } else {
            final ScreenCoordinate screenCoordinatePixelForCoordinate = this.mapboxMap.pixelForCoordinate(puckPosition);
            this.gesturesPlugin.updateSettings(new Function1<GesturesSettings, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationScaleGestureHandler.adjustFocalPoint.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((GesturesSettings) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull GesturesSettings updateSettings) {
                    Intrinsics.j(updateSettings, "$this$updateSettings");
                    updateSettings.setFocalPoint(screenCoordinatePixelForCoordinate);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustGesturesThresholds(MoveGestureDetector moveGestureDetector) {
        if (this.navigationCamera.getState() == NavigationCameraState.FOLLOWING) {
            moveGestureDetector.setMoveThreshold(this.options.getFollowingInitialMoveThreshold());
        } else {
            moveGestureDetector.setMoveThreshold(0.0f);
            moveGestureDetector.setMoveThresholdRect(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: navigationCameraStateChangedObserver$lambda-4, reason: not valid java name */
    public static final void m2104navigationCameraStateChangedObserver$lambda4(NavigationScaleGestureHandler this$0, NavigationCameraState it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        MoveGestureDetector moveGestureDetector = this$0.getCustomGesturesManager().getMoveGestureDetector();
        Intrinsics.i(moveGestureDetector, "customGesturesManager.moveGestureDetector");
        this$0.adjustGesturesThresholds(moveGestureDetector);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCameraChangedListener$lambda-3, reason: not valid java name */
    public static final void m2105onCameraChangedListener$lambda3(NavigationScaleGestureHandler this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        Point point = this$0.puckScreenPosition;
        if (point == null) {
            return;
        }
        this$0.adjustFocalPoint(point);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onIndicatorPositionChangedListener$lambda-1, reason: not valid java name */
    public static final void m2106onIndicatorPositionChangedListener$lambda1(NavigationScaleGestureHandler this$0, Point point) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(point, "point");
        this$0.adjustFocalPoint(point);
        Unit unit = Unit.f48771a;
        this$0.puckScreenPosition = point;
    }

    @UiThread
    public final void cleanup() {
        this.gesturesPlugin.setGesturesManager(this.initialGesturesManager, true, true);
        this.gesturesPlugin.removeOnMoveListener(this.onMoveListener);
        this.gesturesPlugin.removeProtectedAnimationOwner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
        this.locationPlugin.removeOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
        this.mapboxMap.removeOnCameraChangeListener(this.onCameraChangedListener);
        this.navigationCamera.unregisterNavigationCameraStateChangeObserver(this.navigationCameraStateChangedObserver);
        this.isInitialized = false;
    }

    @NotNull
    public final AndroidGesturesManager getCustomGesturesManager() {
        return this.customGesturesManager;
    }

    @NotNull
    public final AndroidGesturesManager getInitialGesturesManager() {
        return this.initialGesturesManager;
    }

    @UiThread
    public final void initialize() {
        this.gesturesPlugin.setGesturesManager(this.customGesturesManager, true, true);
        this.gesturesPlugin.addOnMoveListener(this.onMoveListener);
        this.gesturesPlugin.addProtectedAnimationOwner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
        this.locationPlugin.addOnIndicatorPositionChangedListener(this.onIndicatorPositionChangedListener);
        this.mapboxMap.addOnCameraChangeListener(this.onCameraChangedListener);
        this.navigationCamera.registerNavigationCameraStateChangeObserver(this.navigationCameraStateChangedObserver);
        this.isInitialized = true;
    }

    /* JADX INFO: renamed from: isInitialized, reason: from getter */
    public final boolean getIsInitialized() {
        return this.isInitialized;
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorCancelling(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorEnding(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorInterrupting(@NotNull CameraAnimatorType type, @NotNull ValueAnimator runningAnimator, @Nullable String runningAnimatorOwner, @NotNull ValueAnimator newAnimator, @Nullable String newAnimatorOwner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(runningAnimator, "runningAnimator");
        Intrinsics.j(newAnimator, "newAnimator");
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener
    public void onAnimatorStarting(@NotNull CameraAnimatorType type, @NotNull ValueAnimator animator, @Nullable String owner) {
        Intrinsics.j(type, "type");
        Intrinsics.j(animator, "animator");
        if (this.isInitialized) {
            if (!Intrinsics.e(owner, NavigationCamera.NAVIGATION_CAMERA_OWNER) && !Intrinsics.e(owner, MapAnimationOwnerRegistry.GESTURES)) {
                this.navigationCamera.requestNavigationCameraToIdle();
                return;
            }
            if (Intrinsics.e(owner, MapAnimationOwnerRegistry.GESTURES)) {
                int i7 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i7 != 1) {
                    if (i7 != 2) {
                        this.navigationCamera.requestNavigationCameraToIdle();
                    }
                } else {
                    NavigationScaleGestureActionListener navigationScaleGestureActionListener = this.scaleActionListener;
                    if (navigationScaleGestureActionListener == null) {
                        return;
                    }
                    navigationScaleGestureActionListener.onNavigationScaleGestureAction();
                }
            }
        }
    }

    public /* synthetic */ NavigationScaleGestureHandler(Context context, NavigationCamera navigationCamera, MapboxMap mapboxMap, GesturesPlugin gesturesPlugin, LocationComponentPlugin locationComponentPlugin, NavigationScaleGestureActionListener navigationScaleGestureActionListener, NavigationScaleGestureHandlerOptions navigationScaleGestureHandlerOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, navigationCamera, mapboxMap, gesturesPlugin, locationComponentPlugin, (i7 & 32) != 0 ? null : navigationScaleGestureActionListener, (i7 & 64) != 0 ? new NavigationScaleGestureHandlerOptions.Builder(context).build() : navigationScaleGestureHandlerOptions);
    }
}
