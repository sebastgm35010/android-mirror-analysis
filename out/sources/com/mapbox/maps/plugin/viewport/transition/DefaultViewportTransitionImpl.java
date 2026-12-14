package com.mapbox.maps.plugin.viewport.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import com.mapbox.maps.plugin.animation.Cancelable;
import com.mapbox.maps.plugin.animation.animator.CameraAnimator;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.viewport.CompletionListener;
import com.mapbox.maps.plugin.viewport.data.DefaultViewportTransitionOptions;
import com.mapbox.maps.plugin.viewport.state.ViewportState;
import com.mapbox.maps.plugin.viewport.state.ViewportStateDataObserver;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.MathUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0018\u0010$\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0002J*\u0010'\u001a\u00020\u0016*\u00020\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0019H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/mapbox/maps/plugin/viewport/transition/DefaultViewportTransitionImpl;", "Lcom/mapbox/maps/plugin/viewport/transition/DefaultViewportTransition;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "options", "Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;", "transitionFactory", "Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory;)V", "cachedAnchor", "Lcom/mapbox/maps/ScreenCoordinate;", "cameraDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "getOptions", "()Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;", "setOptions", "(Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;)V", "runningAnimation", "Landroid/animation/AnimatorSet;", "cancelAnimation", "", "createAnimatorSet", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "maxDurationMs", "", "finishAnimation", "animatorSet", "run", "Lcom/mapbox/maps/plugin/animation/Cancelable;", TypedValues.TransitionType.S_TO, "Lcom/mapbox/maps/plugin/viewport/state/ViewportState;", "completionListener", "Lcom/mapbox/maps/plugin/viewport/CompletionListener;", "startAnimation", "instant", "", "updateTargetCameraOptions", "completedChildAnimators", "", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "startCamera", "Lcom/mapbox/maps/CameraState;", "targetCamera", "plugin-viewport_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultViewportTransitionImpl implements DefaultViewportTransition {

    @Nullable
    private ScreenCoordinate cachedAnchor;

    @NotNull
    private final MapCameraManagerDelegate cameraDelegate;

    @NotNull
    private final CameraAnimationsPlugin cameraPlugin;

    @NotNull
    private DefaultViewportTransitionOptions options;

    @Nullable
    private AnimatorSet runningAnimation;

    @NotNull
    private final MapboxViewportTransitionFactory transitionFactory;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraAnimatorType.values().length];
            iArr[CameraAnimatorType.ANCHOR.ordinal()] = 1;
            iArr[CameraAnimatorType.BEARING.ordinal()] = 2;
            iArr[CameraAnimatorType.CENTER.ordinal()] = 3;
            iArr[CameraAnimatorType.ZOOM.ordinal()] = 4;
            iArr[CameraAnimatorType.PITCH.ordinal()] = 5;
            iArr[CameraAnimatorType.PADDING.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DefaultViewportTransitionImpl(@NotNull MapDelegateProvider delegateProvider, @NotNull DefaultViewportTransitionOptions options, @NotNull MapboxViewportTransitionFactory transitionFactory) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        Intrinsics.j(options, "options");
        Intrinsics.j(transitionFactory, "transitionFactory");
        this.options = options;
        this.transitionFactory = transitionFactory;
        this.cameraPlugin = CameraAnimationsUtils.getCamera(delegateProvider.getMapPluginProviderDelegate());
        this.cameraDelegate = delegateProvider.getMapCameraManagerDelegate();
    }

    private final void cancelAnimation() {
        final AnimatorSet animatorSet = this.runningAnimation;
        if (animatorSet == null) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransitionImpl$cancelAnimation$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1947invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1947invoke() {
                animatorSet.cancel();
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                Intrinsics.i(childAnimations, "childAnimations");
                DefaultViewportTransitionImpl defaultViewportTransitionImpl = this;
                for (Animator animator : childAnimations) {
                    CameraAnimationsPlugin cameraAnimationsPlugin = defaultViewportTransitionImpl.cameraPlugin;
                    ValueAnimator[] valueAnimatorArr = new ValueAnimator[1];
                    if (animator == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.animation.ValueAnimator");
                    }
                    valueAnimatorArr[0] = (ValueAnimator) animator;
                    CameraAnimationsPlugin.DefaultImpls.unregisterAnimators$default(cameraAnimationsPlugin, valueAnimatorArr, false, 2, null);
                }
            }
        });
        this.runningAnimation = null;
    }

    private final AnimatorSet createAnimatorSet(CameraOptions cameraOptions, long maxDurationMs) {
        double zoom = this.cameraDelegate.getCameraState().getZoom();
        MapboxViewportTransitionFactory mapboxViewportTransitionFactory = this.transitionFactory;
        Double zoom2 = cameraOptions.getZoom();
        if (zoom2 == null) {
            zoom2 = Double.valueOf(zoom);
        }
        return zoom < zoom2.doubleValue() ? mapboxViewportTransitionFactory.transitionFromLowZoomToHighZoom(cameraOptions, maxDurationMs) : mapboxViewportTransitionFactory.transitionFromHighZoomToLowZoom(cameraOptions, maxDurationMs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAnimation(AnimatorSet animatorSet) {
        ArrayList<Animator> childAnimations;
        if (animatorSet != null && (childAnimations = animatorSet.getChildAnimations()) != null) {
            for (Animator animator : childAnimations) {
                CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraPlugin;
                ValueAnimator[] valueAnimatorArr = new ValueAnimator[1];
                if (animator == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.animation.ValueAnimator");
                }
                valueAnimatorArr[0] = (ValueAnimator) animator;
                CameraAnimationsPlugin.DefaultImpls.unregisterAnimators$default(cameraAnimationsPlugin, valueAnimatorArr, false, 2, null);
            }
        }
        if (Intrinsics.e(this.runningAnimation, animatorSet)) {
            this.runningAnimation = null;
        }
        this.cameraPlugin.setAnchor(this.cachedAnchor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-3, reason: not valid java name */
    public static final boolean m1945run$lambda3(Ref.ObjectRef animatorSet, final DefaultViewportTransitionImpl this$0, final Set completedChildAnimators, CameraState startCamera, final Ref.BooleanRef keepObserving, final Ref.BooleanRef isCancelableCalled, final CompletionListener completionListener, CameraOptions cameraOptions) {
        Intrinsics.j(animatorSet, "$animatorSet");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(completedChildAnimators, "$completedChildAnimators");
        Intrinsics.j(startCamera, "$startCamera");
        Intrinsics.j(keepObserving, "$keepObserving");
        Intrinsics.j(isCancelableCalled, "$isCancelableCalled");
        Intrinsics.j(completionListener, "$completionListener");
        Intrinsics.j(cameraOptions, "cameraOptions");
        AnimatorSet animatorSet2 = (AnimatorSet) animatorSet.f49119b;
        if (animatorSet2 == null) {
            final AnimatorSet animatorSetCreateAnimatorSet = this$0.createAnimatorSet(cameraOptions, this$0.getOptions().getMaxDurationMs());
            animatorSetCreateAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransitionImpl$run$cancelable$1$1$initialAnimatorSet$1$1
                private boolean isCanceled;

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull Animator animation) {
                    Intrinsics.j(animation, "animation");
                    this.isCanceled = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull Animator animation) {
                    Intrinsics.j(animation, "animation");
                    keepObserving.f49112b = false;
                    if (!isCancelableCalled.f49112b) {
                        completionListener.onComplete(!this.isCanceled);
                    }
                    this$0.finishAnimation(animatorSetCreateAnimatorSet);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animation) {
                    Intrinsics.j(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull Animator animation) {
                    Intrinsics.j(animation, "animation");
                }
            });
            ArrayList<Animator> childAnimations = animatorSetCreateAnimatorSet.getChildAnimations();
            Intrinsics.i(childAnimations, "initialAnimatorSet.childAnimations");
            for (Animator animator : childAnimations) {
                if (animator == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.plugin.animation.animator.CameraAnimator<*>");
                }
                final CameraAnimator cameraAnimator = (CameraAnimator) animator;
                cameraAnimator.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransitionImpl$run$cancelable$1$1$1$1
                    private boolean isCanceled;

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NotNull Animator p6) {
                        Intrinsics.j(p6, "p0");
                        this.isCanceled = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NotNull Animator p6) {
                        Intrinsics.j(p6, "p0");
                        if (this.isCanceled) {
                            return;
                        }
                        completedChildAnimators.add(cameraAnimator.getType());
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NotNull Animator p6) {
                        Intrinsics.j(p6, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NotNull Animator p6) {
                        Intrinsics.j(p6, "p0");
                    }
                });
            }
            this$0.startAnimation(animatorSetCreateAnimatorSet, false);
            animatorSet.f49119b = animatorSetCreateAnimatorSet;
        } else {
            this$0.updateTargetCameraOptions(animatorSet2, completedChildAnimators, startCamera, cameraOptions);
        }
        return keepObserving.f49112b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: run$lambda-4, reason: not valid java name */
    public static final void m1946run$lambda4(Ref.BooleanRef isCancelableCalled, Ref.BooleanRef keepObserving, DefaultViewportTransitionImpl this$0, Cancelable cancelable) {
        Intrinsics.j(isCancelableCalled, "$isCancelableCalled");
        Intrinsics.j(keepObserving, "$keepObserving");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(cancelable, "$cancelable");
        isCancelableCalled.f49112b = true;
        keepObserving.f49112b = false;
        this$0.cancelAnimation();
        cancelable.cancel();
    }

    private final void startAnimation(final AnimatorSet animatorSet, boolean instant) {
        cancelAnimation();
        this.cachedAnchor = this.cameraPlugin.getAnchor();
        this.cameraPlugin.setAnchor(null);
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        Intrinsics.i(childAnimations, "animatorSet.childAnimations");
        for (Animator animator : childAnimations) {
            CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraPlugin;
            ValueAnimator[] valueAnimatorArr = new ValueAnimator[1];
            if (animator == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.animation.ValueAnimator");
            }
            valueAnimatorArr[0] = (ValueAnimator) animator;
            cameraAnimationsPlugin.registerAnimators(valueAnimatorArr);
        }
        if (instant) {
            animatorSet.setDuration(0L);
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransitionImpl.startAnimation.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1948invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1948invoke() {
                animatorSet.start();
                this.runningAnimation = animatorSet;
            }
        });
    }

    private final void updateTargetCameraOptions(AnimatorSet animatorSet, Set<? extends CameraAnimatorType> set, CameraState cameraState, CameraOptions cameraOptions) {
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        Intrinsics.i(childAnimations, "childAnimations");
        for (Animator animator : childAnimations) {
            if (animator == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.plugin.animation.animator.CameraAnimator<*>");
            }
            CameraAnimator cameraAnimator = (CameraAnimator) animator;
            switch (WhenMappings.$EnumSwitchMapping$0[cameraAnimator.getType().ordinal()]) {
                case 2:
                    if (set.contains(CameraAnimatorType.BEARING)) {
                        MapCameraManagerDelegate mapCameraManagerDelegate = this.cameraDelegate;
                        CameraOptions.Builder builder = new CameraOptions.Builder();
                        builder.bearing(cameraOptions.getBearing());
                        Unit unit = Unit.f48771a;
                        CameraOptions cameraOptionsBuild = builder.build();
                        Intrinsics.i(cameraOptionsBuild, "Builder().apply(block).build()");
                        mapCameraManagerDelegate.setCamera(cameraOptionsBuild);
                    } else {
                        Double bearing = cameraOptions.getBearing();
                        if (bearing != null) {
                            Double[] dArrW = ArraysKt___ArraysJvmKt.w(MathUtils.INSTANCE.prepareOptimalBearingPath(new double[]{cameraState.getBearing(), bearing.doubleValue()}));
                            cameraAnimator.setObjectValues(Arrays.copyOf(dArrW, dArrW.length));
                        }
                    }
                    break;
                case 3:
                    if (set.contains(CameraAnimatorType.CENTER)) {
                        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.cameraDelegate;
                        CameraOptions.Builder builder2 = new CameraOptions.Builder();
                        builder2.center(cameraOptions.getCenter());
                        Unit unit2 = Unit.f48771a;
                        CameraOptions cameraOptionsBuild2 = builder2.build();
                        Intrinsics.i(cameraOptionsBuild2, "Builder().apply(block).build()");
                        mapCameraManagerDelegate2.setCamera(cameraOptionsBuild2);
                    } else {
                        cameraAnimator.setObjectValues(cameraState.getCenter(), cameraOptions.getCenter());
                    }
                    break;
                case 4:
                    if (set.contains(CameraAnimatorType.ZOOM)) {
                        MapCameraManagerDelegate mapCameraManagerDelegate3 = this.cameraDelegate;
                        CameraOptions.Builder builder3 = new CameraOptions.Builder();
                        builder3.zoom(cameraOptions.getZoom());
                        Unit unit3 = Unit.f48771a;
                        CameraOptions cameraOptionsBuild3 = builder3.build();
                        Intrinsics.i(cameraOptionsBuild3, "Builder().apply(block).build()");
                        mapCameraManagerDelegate3.setCamera(cameraOptionsBuild3);
                    } else {
                        cameraAnimator.setObjectValues(Double.valueOf(cameraState.getZoom()), cameraOptions.getZoom());
                    }
                    break;
                case 5:
                    if (set.contains(CameraAnimatorType.PITCH)) {
                        MapCameraManagerDelegate mapCameraManagerDelegate4 = this.cameraDelegate;
                        CameraOptions.Builder builder4 = new CameraOptions.Builder();
                        builder4.pitch(cameraOptions.getPitch());
                        Unit unit4 = Unit.f48771a;
                        CameraOptions cameraOptionsBuild4 = builder4.build();
                        Intrinsics.i(cameraOptionsBuild4, "Builder().apply(block).build()");
                        mapCameraManagerDelegate4.setCamera(cameraOptionsBuild4);
                    } else {
                        cameraAnimator.setObjectValues(Double.valueOf(cameraState.getPitch()), cameraOptions.getPitch());
                    }
                    break;
                case 6:
                    if (set.contains(CameraAnimatorType.PADDING)) {
                        MapCameraManagerDelegate mapCameraManagerDelegate5 = this.cameraDelegate;
                        CameraOptions.Builder builder5 = new CameraOptions.Builder();
                        builder5.padding(cameraOptions.getPadding());
                        Unit unit5 = Unit.f48771a;
                        CameraOptions cameraOptionsBuild5 = builder5.build();
                        Intrinsics.i(cameraOptionsBuild5, "Builder().apply(block).build()");
                        mapCameraManagerDelegate5.setCamera(cameraOptionsBuild5);
                    } else {
                        cameraAnimator.setObjectValues(cameraState.getPadding(), cameraOptions.getPadding());
                    }
                    break;
            }
        }
    }

    @Override // com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransition
    @NotNull
    public DefaultViewportTransitionOptions getOptions() {
        return this.options;
    }

    @Override // com.mapbox.maps.plugin.viewport.transition.ViewportTransition
    @NotNull
    public Cancelable run(@NotNull ViewportState to, @NotNull final CompletionListener completionListener) {
        Intrinsics.j(to, "to");
        Intrinsics.j(completionListener, "completionListener");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final CameraState cameraState = this.cameraDelegate.getCameraState();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        booleanRef2.f49112b = true;
        final Cancelable cancelableObserveDataSource = to.observeDataSource(new ViewportStateDataObserver() { // from class: com.mapbox.maps.plugin.viewport.transition.a
            @Override // com.mapbox.maps.plugin.viewport.state.ViewportStateDataObserver
            public final boolean onNewData(CameraOptions cameraOptions) {
                return DefaultViewportTransitionImpl.m1945run$lambda3(objectRef, this, linkedHashSet, cameraState, booleanRef2, booleanRef, completionListener, cameraOptions);
            }
        });
        return new Cancelable() { // from class: com.mapbox.maps.plugin.viewport.transition.b
            @Override // com.mapbox.maps.plugin.animation.Cancelable
            public final void cancel() {
                DefaultViewportTransitionImpl.m1946run$lambda4(booleanRef, booleanRef2, this, cancelableObserveDataSource);
            }
        };
    }

    @Override // com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransition
    public void setOptions(@NotNull DefaultViewportTransitionOptions defaultViewportTransitionOptions) {
        Intrinsics.j(defaultViewportTransitionOptions, "<set-?>");
        this.options = defaultViewportTransitionOptions;
    }

    public /* synthetic */ DefaultViewportTransitionImpl(MapDelegateProvider mapDelegateProvider, DefaultViewportTransitionOptions defaultViewportTransitionOptions, MapboxViewportTransitionFactory mapboxViewportTransitionFactory, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapDelegateProvider, defaultViewportTransitionOptions, (i7 & 4) != 0 ? new MapboxViewportTransitionFactory(mapDelegateProvider) : mapboxViewportTransitionFactory);
    }
}
