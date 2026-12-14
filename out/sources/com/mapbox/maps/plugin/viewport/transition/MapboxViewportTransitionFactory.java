package com.mapbox.maps.plugin.viewport.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.CameraAnimatorOptions;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.viewport.ViewportPluginImpl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J,\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u0016\u0010!\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000eJ\u0016\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory;", "", "mapDelegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;)V", "cameraManager", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "createBearingAnimator", "Landroid/animation/Animator;", Key.ROTATION, "", "startDelay", "", "duration", "interpolator", "Landroid/view/animation/Interpolator;", "createCenterAnimator", TtmlNode.CENTER, "Lcom/mapbox/geojson/Point;", "createPaddingAnimator", "padding", "Lcom/mapbox/maps/EdgeInsets;", "createPitchAnimator", "pitch", "createZoomAnimator", "zoom", "transitionFromHighZoomToLowZoom", "Landroid/animation/AnimatorSet;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "transitionMaxDurationMs", "transitionFromLowZoomToHighZoom", "transitionLinear", "transitionDurationMs", "Companion", "plugin-viewport_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxViewportTransitionFactory {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final long LINEAR_ANIMATION_DURATION_MS = 1000;

    @Deprecated
    @NotNull
    private static final Interpolator LINEAR_INTERPOLATOR;

    @Deprecated
    private static final long MAXIMUM_LOW_TO_HIGH_DURATION_MS = 3000;

    @Deprecated
    @NotNull
    private static final Interpolator SLOW_OUT_SLOW_IN_INTERPOLATOR;

    @NotNull
    private final MapCameraManagerDelegate cameraManager;

    @NotNull
    private final CameraAnimationsPlugin cameraPlugin;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory$Companion;", "", "()V", "LINEAR_ANIMATION_DURATION_MS", "", "LINEAR_INTERPOLATOR", "Landroid/view/animation/Interpolator;", "MAXIMUM_LOW_TO_HIGH_DURATION_MS", "SLOW_OUT_SLOW_IN_INTERPOLATOR", "plugin-viewport_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
        Intrinsics.i(interpolatorCreate, "create(0f, 0f, 1f, 1f)");
        LINEAR_INTERPOLATOR = interpolatorCreate;
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.4f, 0.0f, 0.4f, 1.0f);
        Intrinsics.i(interpolatorCreate2, "create(0.4f, 0f, 0.4f, 1f)");
        SLOW_OUT_SLOW_IN_INTERPOLATOR = interpolatorCreate2;
    }

    public MapboxViewportTransitionFactory(@NotNull MapDelegateProvider mapDelegateProvider) {
        Intrinsics.j(mapDelegateProvider, "mapDelegateProvider");
        this.cameraManager = mapDelegateProvider.getMapCameraManagerDelegate();
        this.cameraPlugin = CameraAnimationsUtils.getCamera(mapDelegateProvider.getMapPluginProviderDelegate());
    }

    private final Animator createBearingAnimator(double rotation, final long startDelay, final long duration, final Interpolator interpolator) {
        return CameraAnimationsPlugin.DefaultImpls.createBearingAnimator$default(this.cameraPlugin, CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(rotation)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createBearingAnimator.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(ViewportPluginImpl.VIEWPORT_CAMERA_OWNER);
            }
        }), false, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createBearingAnimator.2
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
                createBearingAnimator.setStartDelay(startDelay);
                createBearingAnimator.setDuration(duration);
                createBearingAnimator.setInterpolator(interpolator);
            }
        }, 2, null);
    }

    static /* synthetic */ Animator createBearingAnimator$default(MapboxViewportTransitionFactory mapboxViewportTransitionFactory, double d7, long j7, long j8, Interpolator interpolator, int i7, Object obj) {
        return mapboxViewportTransitionFactory.createBearingAnimator(d7, (i7 & 2) != 0 ? 0L : j7, j8, (i7 & 8) != 0 ? SLOW_OUT_SLOW_IN_INTERPOLATOR : interpolator);
    }

    private final Animator createCenterAnimator(Point center, final long startDelay, final long duration, final Interpolator interpolator) {
        return this.cameraPlugin.createCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{center}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createCenterAnimator.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Point>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(ViewportPluginImpl.VIEWPORT_CAMERA_OWNER);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createCenterAnimator.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                createCenterAnimator.setStartDelay(startDelay);
                createCenterAnimator.setDuration(duration);
                createCenterAnimator.setInterpolator(interpolator);
            }
        });
    }

    static /* synthetic */ Animator createCenterAnimator$default(MapboxViewportTransitionFactory mapboxViewportTransitionFactory, Point point, long j7, long j8, Interpolator interpolator, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        long j9 = j7;
        if ((i7 & 8) != 0) {
            interpolator = SLOW_OUT_SLOW_IN_INTERPOLATOR;
        }
        return mapboxViewportTransitionFactory.createCenterAnimator(point, j9, j8, interpolator);
    }

    private final Animator createPaddingAnimator(EdgeInsets padding, final long startDelay, final long duration, final Interpolator interpolator) {
        return this.cameraPlugin.createPaddingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new EdgeInsets[]{padding}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createPaddingAnimator.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(ViewportPluginImpl.VIEWPORT_CAMERA_OWNER);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createPaddingAnimator.2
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
                createPaddingAnimator.setStartDelay(startDelay);
                createPaddingAnimator.setDuration(duration);
                createPaddingAnimator.setInterpolator(interpolator);
            }
        });
    }

    static /* synthetic */ Animator createPaddingAnimator$default(MapboxViewportTransitionFactory mapboxViewportTransitionFactory, EdgeInsets edgeInsets, long j7, long j8, Interpolator interpolator, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        long j9 = j7;
        if ((i7 & 8) != 0) {
            interpolator = SLOW_OUT_SLOW_IN_INTERPOLATOR;
        }
        return mapboxViewportTransitionFactory.createPaddingAnimator(edgeInsets, j9, j8, interpolator);
    }

    private final Animator createPitchAnimator(double pitch, final long startDelay, final long duration, final Interpolator interpolator) {
        return this.cameraPlugin.createPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(pitch)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createPitchAnimator.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(ViewportPluginImpl.VIEWPORT_CAMERA_OWNER);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createPitchAnimator.2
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
                createPitchAnimator.setStartDelay(startDelay);
                createPitchAnimator.setDuration(duration);
                createPitchAnimator.setInterpolator(interpolator);
            }
        });
    }

    static /* synthetic */ Animator createPitchAnimator$default(MapboxViewportTransitionFactory mapboxViewportTransitionFactory, double d7, long j7, long j8, Interpolator interpolator, int i7, Object obj) {
        return mapboxViewportTransitionFactory.createPitchAnimator(d7, (i7 & 2) != 0 ? 0L : j7, j8, (i7 & 8) != 0 ? SLOW_OUT_SLOW_IN_INTERPOLATOR : interpolator);
    }

    private final Animator createZoomAnimator(double zoom, final long startDelay, final long duration, final Interpolator interpolator) {
        return this.cameraPlugin.createZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(zoom)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createZoomAnimator.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.owner(ViewportPluginImpl.VIEWPORT_CAMERA_OWNER);
            }
        }), new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory.createZoomAnimator.2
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
                createZoomAnimator.setStartDelay(startDelay);
                createZoomAnimator.setDuration(duration);
                createZoomAnimator.setInterpolator(interpolator);
            }
        });
    }

    static /* synthetic */ Animator createZoomAnimator$default(MapboxViewportTransitionFactory mapboxViewportTransitionFactory, double d7, long j7, long j8, Interpolator interpolator, int i7, Object obj) {
        return mapboxViewportTransitionFactory.createZoomAnimator(d7, (i7 & 2) != 0 ? 0L : j7, j8, (i7 & 8) != 0 ? SLOW_OUT_SLOW_IN_INTERPOLATOR : interpolator);
    }

    @NotNull
    public final AnimatorSet transitionFromHighZoomToLowZoom(@NotNull CameraOptions cameraOptions, long transitionMaxDurationMs) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        ArrayList arrayList = new ArrayList();
        CameraState cameraState = this.cameraManager.getCameraState();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            arrayList.add(createCenterAnimator$default(this, center, 800L, 1000L, null, 8, null));
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            arrayList.add(createZoomAnimator$default(this, zoom.doubleValue(), 0L, 1800L, null, 10, null));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            arrayList.add(createBearingAnimator$default(this, TransitionUtilsKt.normalizeBearing(cameraState.getBearing(), bearing.doubleValue()), 600L, 1200L, null, 8, null));
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(createPitchAnimator$default(this, pitch.doubleValue(), 0L, 1000L, null, 10, null));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(createPaddingAnimator$default(this, padding, 0L, 1200L, null, 10, null));
        }
        return TransitionUtilsKt.constrainDurationTo(TransitionUtilsKt.createAnimatorSet(arrayList), transitionMaxDurationMs);
    }

    @NotNull
    public final AnimatorSet transitionFromLowZoomToHighZoom(@NotNull CameraOptions cameraOptions, long transitionMaxDurationMs) {
        long j7;
        long jK;
        Intrinsics.j(cameraOptions, "cameraOptions");
        ArrayList arrayList = new ArrayList();
        CameraState cameraState = this.cameraManager.getCameraState();
        Point center = cameraOptions.getCenter();
        long j8 = 0;
        if (center != null) {
            MapCameraManagerDelegate mapCameraManagerDelegate = this.cameraManager;
            Point center2 = cameraState.getCenter();
            Intrinsics.i(center2, "currentMapCameraState.center");
            long jK2 = d.k((long) ((TransitionUtilsKt.screenDistanceFromMapCenterToTarget(mapCameraManagerDelegate, center2, center) / 500) * 1000), 3000L);
            arrayList.add(createCenterAnimator$default(this, center, 0L, jK2, null, 10, null));
            j8 = jK2;
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom == null) {
            jK = 0;
            j7 = 0;
        } else {
            j7 = j8 / 2;
            jK = d.k((long) ((Math.abs(zoom.doubleValue() - cameraState.getZoom()) / 2.2d) * ((double) 1000)), 3000L);
            arrayList.add(createZoomAnimator$default(this, zoom.doubleValue(), j7, jK, null, 8, null));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            arrayList.add(createBearingAnimator$default(this, TransitionUtilsKt.normalizeBearing(cameraState.getBearing(), bearing.doubleValue()), d.g((j7 + jK) - 1800, 0L), 1800L, null, 8, null));
        }
        long jG = d.g((j7 + jK) - 1100, 0L);
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(createPitchAnimator$default(this, pitch.doubleValue(), jG, 1200L, null, 8, null));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(createPaddingAnimator$default(this, padding, jG, 1200L, null, 8, null));
        }
        return TransitionUtilsKt.constrainDurationTo(TransitionUtilsKt.createAnimatorSet(arrayList), transitionMaxDurationMs);
    }

    @NotNull
    public final AnimatorSet transitionLinear(@NotNull CameraOptions cameraOptions, long transitionDurationMs) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        ArrayList arrayList = new ArrayList();
        CameraState cameraState = this.cameraManager.getCameraState();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            arrayList.add(createCenterAnimator$default(this, center, 0L, transitionDurationMs, LINEAR_INTERPOLATOR, 2, null));
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            arrayList.add(createZoomAnimator$default(this, zoom.doubleValue(), 0L, transitionDurationMs, LINEAR_INTERPOLATOR, 2, null));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            arrayList.add(createBearingAnimator$default(this, TransitionUtilsKt.normalizeBearing(cameraState.getBearing(), bearing.doubleValue()), 0L, 1000L, LINEAR_INTERPOLATOR, 2, null));
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            arrayList.add(createPitchAnimator$default(this, pitch.doubleValue(), 0L, transitionDurationMs, LINEAR_INTERPOLATOR, 2, null));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            arrayList.add(createPaddingAnimator$default(this, padding, 0L, transitionDurationMs, LINEAR_INTERPOLATOR, 2, null));
        }
        return TransitionUtilsKt.createAnimatorSet(arrayList);
    }
}
