package com.mapbox.maps.plugin.animation;

import android.animation.ValueAnimator;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0013\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0011H&J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H&J\u0016\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0016\u0010\u0017\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015H&J\u0016\u0010\u0019\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015H&J\u0016\u0010\u001b\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0016\u0010\u001c\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0018\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0016H&J\u0018\u0010 \u001a\u00020\u000f2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H&J3\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030'2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J=\u0010+\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160'2\b\b\u0002\u0010,\u001a\u00020\t2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J3\u0010-\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180'2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J3\u0010.\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0'2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J3\u0010/\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160'2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J3\u00100\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160'2\u001b\b\u0002\u0010(\u001a\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000f\u0018\u00010)¢\u0006\u0002\b*H&J\u001c\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J\u001c\u00107\u001a\u0002022\u0006\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J\u001c\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J\u001c\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020\u00162\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J!\u0010<\u001a\u00020\u000f2\u0012\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0>\"\u00020%H&¢\u0006\u0002\u0010?J!\u0010@\u001a\u00020\u000f2\u0012\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0>\"\u00020%H&¢\u0006\u0002\u0010?J!\u0010A\u001a\u00020\u000f2\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0>\"\u00020%H&¢\u0006\u0002\u0010?J\u0018\u0010C\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0011H&J\u0010\u0010D\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H&J\u0016\u0010E\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0016\u0010F\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015H&J\u0016\u0010G\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0015H&J\u0016\u0010H\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\u0016\u0010I\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J$\u0010J\u001a\u0002022\u0006\u0010K\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J&\u0010M\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00105\u001a\u0004\u0018\u000106H&J+\u0010N\u001a\u00020\u000f2\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0>\"\u00020%2\b\b\u0002\u0010O\u001a\u00020\tH&¢\u0006\u0002\u0010PR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006Q"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "Lcom/mapbox/maps/plugin/MapPlugin;", "anchor", "Lcom/mapbox/maps/ScreenCoordinate;", "getAnchor", "()Lcom/mapbox/maps/ScreenCoordinate;", "setAnchor", "(Lcom/mapbox/maps/ScreenCoordinate;)V", "debugMode", "", "getDebugMode", "()Z", "setDebugMode", "(Z)V", "addCameraAnchorChangeListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/plugin/animation/CameraAnimatorNullableChangeListener;", "addCameraAnimationsLifecycleListener", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsLifecycleListener;", "addCameraBearingChangeListener", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorChangeListener;", "", "addCameraCenterChangeListener", "Lcom/mapbox/geojson/Point;", "addCameraPaddingChangeListener", "Lcom/mapbox/maps/EdgeInsets;", "addCameraPitchChangeListener", "addCameraZoomChangeListener", "calculateScaleBy", "amount", "currentZoom", "cancelAllAnimators", "exceptOwnerList", "", "", "createAnchorAnimator", "Landroid/animation/ValueAnimator;", "options", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "createBearingAnimator", "useShortestPath", "createCenterAnimator", "createPaddingAnimator", "createPitchAnimator", "createZoomAnimator", "easeTo", "Lcom/mapbox/maps/plugin/animation/Cancelable;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "animationOptions", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "flyTo", "moveBy", "screenCoordinate", "pitchBy", "pitch", "playAnimatorsSequentially", "animators", "", "([Landroid/animation/ValueAnimator;)V", "playAnimatorsTogether", "registerAnimators", "cameraAnimators", "removeCameraAnchorChangeListener", "removeCameraAnimationsLifecycleListener", "removeCameraBearingChangeListener", "removeCameraCenterChangeListener", "removeCameraPaddingChangeListener", "removeCameraPitchChangeListener", "removeCameraZoomChangeListener", "rotateBy", DirectionsCriteria.SOURCE_FIRST, "second", "scaleBy", "unregisterAnimators", "cancelAnimators", "([Landroid/animation/ValueAnimator;Z)V", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface CameraAnimationsPlugin extends MapPlugin {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void cancelAllAnimators$default(CameraAnimationsPlugin cameraAnimationsPlugin, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancelAllAnimators");
            }
            if ((i7 & 1) != 0) {
                list = f.k();
            }
            cameraAnimationsPlugin.cancelAllAnimators(list);
        }

        public static void cleanup(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
            Intrinsics.j(cameraAnimationsPlugin, "this");
            MapPlugin.DefaultImpls.cleanup(cameraAnimationsPlugin);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createAnchorAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAnchorAnimator");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createAnchorAnimator(cameraAnimatorOptions, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createBearingAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, boolean z6, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBearingAnimator");
            }
            if ((i7 & 2) != 0) {
                z6 = true;
            }
            if ((i7 & 4) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createBearingAnimator(cameraAnimatorOptions, z6, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createCenterAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCenterAnimator");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createCenterAnimator(cameraAnimatorOptions, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createPaddingAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPaddingAnimator");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createPaddingAnimator(cameraAnimatorOptions, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createPitchAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPitchAnimator");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createPitchAnimator(cameraAnimatorOptions, function1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ValueAnimator createZoomAnimator$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createZoomAnimator");
            }
            if ((i7 & 2) != 0) {
                function1 = null;
            }
            return cameraAnimationsPlugin.createZoomAnimator(cameraAnimatorOptions, function1);
        }

        public static /* synthetic */ Cancelable easeTo$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraOptions cameraOptions, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: easeTo");
            }
            if ((i7 & 2) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.easeTo(cameraOptions, mapAnimationOptions);
        }

        public static /* synthetic */ Cancelable flyTo$default(CameraAnimationsPlugin cameraAnimationsPlugin, CameraOptions cameraOptions, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flyTo");
            }
            if ((i7 & 2) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.flyTo(cameraOptions, mapAnimationOptions);
        }

        public static void initialize(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin) {
            Intrinsics.j(cameraAnimationsPlugin, "this");
            MapPlugin.DefaultImpls.initialize(cameraAnimationsPlugin);
        }

        public static /* synthetic */ Cancelable moveBy$default(CameraAnimationsPlugin cameraAnimationsPlugin, ScreenCoordinate screenCoordinate, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: moveBy");
            }
            if ((i7 & 2) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.moveBy(screenCoordinate, mapAnimationOptions);
        }

        public static void onDelegateProvider(@NotNull CameraAnimationsPlugin cameraAnimationsPlugin, @NotNull MapDelegateProvider delegateProvider) {
            Intrinsics.j(cameraAnimationsPlugin, "this");
            Intrinsics.j(delegateProvider, "delegateProvider");
            MapPlugin.DefaultImpls.onDelegateProvider(cameraAnimationsPlugin, delegateProvider);
        }

        public static /* synthetic */ Cancelable pitchBy$default(CameraAnimationsPlugin cameraAnimationsPlugin, double d7, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pitchBy");
            }
            if ((i7 & 2) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.pitchBy(d7, mapAnimationOptions);
        }

        public static /* synthetic */ Cancelable rotateBy$default(CameraAnimationsPlugin cameraAnimationsPlugin, ScreenCoordinate screenCoordinate, ScreenCoordinate screenCoordinate2, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotateBy");
            }
            if ((i7 & 4) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.rotateBy(screenCoordinate, screenCoordinate2, mapAnimationOptions);
        }

        public static /* synthetic */ Cancelable scaleBy$default(CameraAnimationsPlugin cameraAnimationsPlugin, double d7, ScreenCoordinate screenCoordinate, MapAnimationOptions mapAnimationOptions, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scaleBy");
            }
            if ((i7 & 4) != 0) {
                mapAnimationOptions = null;
            }
            return cameraAnimationsPlugin.scaleBy(d7, screenCoordinate, mapAnimationOptions);
        }

        public static /* synthetic */ void unregisterAnimators$default(CameraAnimationsPlugin cameraAnimationsPlugin, ValueAnimator[] valueAnimatorArr, boolean z6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unregisterAnimators");
            }
            if ((i7 & 2) != 0) {
                z6 = true;
            }
            cameraAnimationsPlugin.unregisterAnimators(valueAnimatorArr, z6);
        }
    }

    void addCameraAnchorChangeListener(@NotNull CameraAnimatorNullableChangeListener<ScreenCoordinate> listener);

    void addCameraAnimationsLifecycleListener(@NotNull CameraAnimationsLifecycleListener listener);

    void addCameraBearingChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    void addCameraCenterChangeListener(@NotNull CameraAnimatorChangeListener<Point> listener);

    void addCameraPaddingChangeListener(@NotNull CameraAnimatorChangeListener<EdgeInsets> listener);

    void addCameraPitchChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    void addCameraZoomChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    double calculateScaleBy(double amount, double currentZoom);

    void cancelAllAnimators(@NotNull List<String> exceptOwnerList);

    @NotNull
    ValueAnimator createAnchorAnimator(@NotNull CameraAnimatorOptions<ScreenCoordinate> options, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    ValueAnimator createBearingAnimator(@NotNull CameraAnimatorOptions<Double> options, boolean useShortestPath, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    ValueAnimator createCenterAnimator(@NotNull CameraAnimatorOptions<Point> options, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    ValueAnimator createPaddingAnimator(@NotNull CameraAnimatorOptions<EdgeInsets> options, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    ValueAnimator createPitchAnimator(@NotNull CameraAnimatorOptions<Double> options, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    ValueAnimator createZoomAnimator(@NotNull CameraAnimatorOptions<Double> options, @Nullable Function1<? super ValueAnimator, Unit> block);

    @NotNull
    Cancelable easeTo(@NotNull CameraOptions cameraOptions, @Nullable MapAnimationOptions animationOptions);

    @NotNull
    Cancelable flyTo(@NotNull CameraOptions cameraOptions, @Nullable MapAnimationOptions animationOptions);

    @Nullable
    ScreenCoordinate getAnchor();

    boolean getDebugMode();

    @NotNull
    Cancelable moveBy(@NotNull ScreenCoordinate screenCoordinate, @Nullable MapAnimationOptions animationOptions);

    @NotNull
    Cancelable pitchBy(double pitch, @Nullable MapAnimationOptions animationOptions);

    void playAnimatorsSequentially(@NotNull ValueAnimator... animators);

    void playAnimatorsTogether(@NotNull ValueAnimator... animators);

    void registerAnimators(@NotNull ValueAnimator... cameraAnimators);

    void removeCameraAnchorChangeListener(@NotNull CameraAnimatorNullableChangeListener<ScreenCoordinate> listener);

    void removeCameraAnimationsLifecycleListener(@NotNull CameraAnimationsLifecycleListener listener);

    void removeCameraBearingChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    void removeCameraCenterChangeListener(@NotNull CameraAnimatorChangeListener<Point> listener);

    void removeCameraPaddingChangeListener(@NotNull CameraAnimatorChangeListener<EdgeInsets> listener);

    void removeCameraPitchChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    void removeCameraZoomChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener);

    @NotNull
    Cancelable rotateBy(@NotNull ScreenCoordinate first, @NotNull ScreenCoordinate second, @Nullable MapAnimationOptions animationOptions);

    @NotNull
    Cancelable scaleBy(double amount, @Nullable ScreenCoordinate screenCoordinate, @Nullable MapAnimationOptions animationOptions);

    void setAnchor(@Nullable ScreenCoordinate screenCoordinate);

    void setDebugMode(boolean z6);

    void unregisterAnimators(@NotNull ValueAnimator[] cameraAnimators, boolean cancelAnimators);
}
