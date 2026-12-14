package com.mapbox.navigation.ui.maps.camera.transition;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl;
import com.mapbox.maps.plugin.animation.CameraAnimatorOptions;
import com.mapbox.maps.plugin.animation.animator.CameraAnimator;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.utils.MapboxNavigationCameraUtilsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/transition/MapboxNavigationCameraTransition;", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransition;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;)V", "flyFromLowZoomToHighZoom", "Landroid/animation/AnimatorSet;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "pluginImpl", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPluginImpl;", "transitionOptions", "Lcom/mapbox/navigation/ui/maps/camera/transition/NavigationCameraTransitionOptions;", "fromLowZoomToHighZoom", "transitionFromHighZoomToLowZoom", "transitionFromLowZoomToHighZoom", "transitionLinear", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationCameraTransition implements NavigationCameraTransition {

    @NotNull
    private final CameraAnimationsPlugin cameraPlugin;

    @NotNull
    private final MapboxMap mapboxMap;

    public MapboxNavigationCameraTransition(@NotNull MapboxMap mapboxMap, @NotNull CameraAnimationsPlugin cameraPlugin) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(cameraPlugin, "cameraPlugin");
        this.mapboxMap = mapboxMap;
        this.cameraPlugin = cameraPlugin;
    }

    private final AnimatorSet flyFromLowZoomToHighZoom(CameraOptions cameraOptions, CameraAnimationsPluginImpl pluginImpl, NavigationCameraTransitionOptions transitionOptions) {
        long jNormalizeProjection;
        CameraState cameraState = this.mapboxMap.getCameraState();
        Point center = cameraState.getCenter();
        Intrinsics.i(center, "currentMapCameraState.center");
        double zoom = cameraState.getZoom();
        Point center2 = cameraOptions.getCenter();
        Double zoom2 = cameraOptions.getZoom();
        CameraAnimator<?>[] flyTo = pluginImpl.getCameraAnimationsFactory().getFlyTo(cameraOptions, NavigationCamera.NAVIGATION_CAMERA_OWNER);
        if (center2 == null || zoom2 == null) {
            jNormalizeProjection = 0;
        } else {
            double dDoubleValue = zoom2.doubleValue();
            jNormalizeProjection = (long) MapboxNavigationCameraUtilsKt.normalizeProjection(MapboxNavigationCameraUtilsKt.projectedDistance(this.mapboxMap, center, center2, dDoubleValue) + (Math.abs(zoom - dDoubleValue) * ((double) 80)));
        }
        AnimatorSet duration = MapboxNavigationCameraUtilsKt.createAnimatorSetWith(flyTo).setDuration(Math.min(jNormalizeProjection, transitionOptions.getMaxDuration()));
        Intrinsics.i(duration, "createAnimatorSetWith(an…   .setDuration(duration)");
        return duration;
    }

    private final AnimatorSet fromLowZoomToHighZoom(CameraOptions cameraOptions, NavigationCameraTransitionOptions transitionOptions) {
        ArrayList arrayList = new ArrayList();
        CameraState cameraState = this.mapboxMap.getCameraState();
        final Ref.LongRef longRef = new Ref.LongRef();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            MapboxMap mapboxMap = this.mapboxMap;
            Point center2 = cameraState.getCenter();
            Intrinsics.i(center2, "currentMapCameraState.center");
            longRef.f49118b = d.k((long) ((MapboxNavigationCameraUtilsKt.screenDistanceFromMapCenterToTarget(mapboxMap, center2, center) / 500.0d) * 1000.0d), 3000L);
            arrayList.add(this.cameraPlugin.createCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{center}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$1$centerAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Point>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$1$centerAnimator$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createCenterAnimator) {
                    Intrinsics.j(createCenterAnimator, "$this$createCenterAnimator");
                    createCenterAnimator.setDuration(longRef.f49118b);
                    createCenterAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        final Ref.DoubleRef doubleRef = new Ref.DoubleRef();
        final Ref.LongRef longRef2 = new Ref.LongRef();
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            double dAbs = Math.abs(zoom.doubleValue() - cameraState.getZoom());
            doubleRef.f49115b = longRef.f49118b * 0.5d;
            longRef2.f49118b = d.k((long) ((dAbs / 2.2d) * 1000.0d), 3000L);
            arrayList.add(this.cameraPlugin.createZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{zoom}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$2$zoomAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$2$zoomAnimator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createZoomAnimator) {
                    Intrinsics.j(createZoomAnimator, "$this$createZoomAnimator");
                    createZoomAnimator.setStartDelay((long) doubleRef.f49115b);
                    createZoomAnimator.setDuration(longRef2.f49118b);
                    createZoomAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            double dNormalizeBearing = MapboxNavigationCameraUtilsKt.normalizeBearing(cameraState.getBearing(), bearing.doubleValue());
            final double d7 = 1800.0d;
            final double d8 = d.d((doubleRef.f49115b + longRef2.f49118b) - 1800.0d, 0.0d);
            arrayList.add(CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(this.cameraPlugin, CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(dNormalizeBearing)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$3$bearingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$3$bearingAnimator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createBearingAnimator) {
                    Intrinsics.j(createBearingAnimator, "$this$createBearingAnimator");
                    createBearingAnimator.setStartDelay((long) d8);
                    createBearingAnimator.setDuration((long) d7);
                    createBearingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }, 2, null));
        }
        final double d9 = 1200.0d;
        final double d10 = d.d(((doubleRef.f49115b + longRef2.f49118b) - 1200.0d) + ((double) 100), 0.0d);
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(this.cameraPlugin.createPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{pitch}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$4$pitchAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$4$pitchAnimator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPitchAnimator) {
                    Intrinsics.j(createPitchAnimator, "$this$createPitchAnimator");
                    createPitchAnimator.setStartDelay((long) d10);
                    createPitchAnimator.setDuration((long) d9);
                    createPitchAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(this.cameraPlugin.createPaddingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new EdgeInsets[]{padding}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$5$paddingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$fromLowZoomToHighZoom$5$paddingAnimator$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPaddingAnimator) {
                    Intrinsics.j(createPaddingAnimator, "$this$createPaddingAnimator");
                    createPaddingAnimator.setStartDelay((long) d10);
                    createPaddingAnimator.setDuration((long) d9);
                    createPaddingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        return MapboxNavigationCameraUtilsKt.constraintDurationTo(MapboxNavigationCameraUtilsKt.createAnimatorSet(arrayList), transitionOptions.getMaxDuration());
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraTransition
    @NotNull
    public AnimatorSet transitionFromHighZoomToLowZoom(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        ArrayList arrayList = new ArrayList();
        CameraState cameraState = this.mapboxMap.getCameraState();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            arrayList.add(this.cameraPlugin.createCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{center}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$1$centerAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Point>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$1$centerAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createCenterAnimator) {
                    Intrinsics.j(createCenterAnimator, "$this$createCenterAnimator");
                    createCenterAnimator.setStartDelay(800L);
                    createCenterAnimator.setDuration(1000L);
                    createCenterAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            arrayList.add(this.cameraPlugin.createZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{zoom}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$2$zoomAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$2$zoomAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createZoomAnimator) {
                    Intrinsics.j(createZoomAnimator, "$this$createZoomAnimator");
                    createZoomAnimator.setStartDelay(0L);
                    createZoomAnimator.setDuration(1800L);
                    createZoomAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            arrayList.add(CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(this.cameraPlugin, CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(MapboxNavigationCameraUtilsKt.normalizeBearing(cameraState.getBearing(), bearing.doubleValue()))}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$3$bearingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$3$bearingAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createBearingAnimator) {
                    Intrinsics.j(createBearingAnimator, "$this$createBearingAnimator");
                    createBearingAnimator.setStartDelay(600L);
                    createBearingAnimator.setDuration(1200L);
                    createBearingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }, 2, null));
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(this.cameraPlugin.createPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{pitch}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$4$pitchAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$4$pitchAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPitchAnimator) {
                    Intrinsics.j(createPitchAnimator, "$this$createPitchAnimator");
                    createPitchAnimator.setStartDelay(0L);
                    createPitchAnimator.setDuration(1000L);
                    createPitchAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(this.cameraPlugin.createPaddingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new EdgeInsets[]{padding}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$5$paddingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionFromHighZoomToLowZoom$5$paddingAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPaddingAnimator) {
                    Intrinsics.j(createPaddingAnimator, "$this$createPaddingAnimator");
                    createPaddingAnimator.setStartDelay(0L);
                    createPaddingAnimator.setDuration(1200L);
                    createPaddingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.SLOW_OUT_SLOW_IN_INTERPOLATOR);
                }
            }));
        }
        return MapboxNavigationCameraUtilsKt.constraintDurationTo(MapboxNavigationCameraUtilsKt.createAnimatorSet(arrayList), transitionOptions.getMaxDuration());
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraTransition
    @NotNull
    public AnimatorSet transitionFromLowZoomToHighZoom(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraPlugin;
        CameraAnimationsPluginImpl cameraAnimationsPluginImpl = cameraAnimationsPlugin instanceof CameraAnimationsPluginImpl ? (CameraAnimationsPluginImpl) cameraAnimationsPlugin : null;
        AnimatorSet animatorSetFlyFromLowZoomToHighZoom = cameraAnimationsPluginImpl != null ? flyFromLowZoomToHighZoom(cameraOptions, cameraAnimationsPluginImpl, transitionOptions) : null;
        return animatorSetFlyFromLowZoomToHighZoom == null ? fromLowZoomToHighZoom(cameraOptions, transitionOptions) : animatorSetFlyFromLowZoomToHighZoom;
    }

    @Override // com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraTransition
    @NotNull
    public AnimatorSet transitionLinear(@NotNull CameraOptions cameraOptions, @NotNull NavigationCameraTransitionOptions transitionOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        Intrinsics.j(transitionOptions, "transitionOptions");
        ArrayList arrayList = new ArrayList();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            arrayList.add(this.cameraPlugin.createCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{center}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$1$centerAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Point>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$1$centerAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createCenterAnimator) {
                    Intrinsics.j(createCenterAnimator, "$this$createCenterAnimator");
                    createCenterAnimator.setDuration(1000L);
                    createCenterAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.LINEAR_INTERPOLATOR);
                }
            }));
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            arrayList.add(this.cameraPlugin.createZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{zoom}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$2$zoomAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$2$zoomAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createZoomAnimator) {
                    Intrinsics.j(createZoomAnimator, "$this$createZoomAnimator");
                    createZoomAnimator.setDuration(1000L);
                    createZoomAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.LINEAR_INTERPOLATOR);
                }
            }));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            arrayList.add(CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(this.cameraPlugin, CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(MapboxNavigationCameraUtilsKt.normalizeBearing(this.mapboxMap.getCameraState().getBearing(), bearing.doubleValue()))}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$3$bearingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$3$bearingAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createBearingAnimator) {
                    Intrinsics.j(createBearingAnimator, "$this$createBearingAnimator");
                    createBearingAnimator.setDuration(1000L);
                    createBearingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.LINEAR_INTERPOLATOR);
                }
            }, 2, null));
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(this.cameraPlugin.createPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{pitch}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$4$pitchAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$4$pitchAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPitchAnimator) {
                    Intrinsics.j(createPitchAnimator, "$this$createPitchAnimator");
                    createPitchAnimator.setDuration(1000L);
                    createPitchAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.LINEAR_INTERPOLATOR);
                }
            }));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(this.cameraPlugin.createPaddingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new EdgeInsets[]{padding}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$5$paddingAnimator$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.owner(NavigationCamera.NAVIGATION_CAMERA_OWNER);
                }
            }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.navigation.ui.maps.camera.transition.MapboxNavigationCameraTransition$transitionLinear$5$paddingAnimator$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator createPaddingAnimator) {
                    Intrinsics.j(createPaddingAnimator, "$this$createPaddingAnimator");
                    createPaddingAnimator.setDuration(1000L);
                    createPaddingAnimator.setInterpolator(MapboxNavigationCameraTransitionKt.LINEAR_INTERPOLATOR);
                }
            }));
        }
        return MapboxNavigationCameraUtilsKt.constraintDurationTo(MapboxNavigationCameraUtilsKt.createAnimatorSet(arrayList), transitionOptions.getMaxDuration());
    }
}
