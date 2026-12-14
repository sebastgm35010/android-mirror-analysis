package com.mapbox.maps.plugin.viewport.state;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.Cancelable;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.viewport.data.OverviewViewportStateOptions;
import com.mapbox.maps.plugin.viewport.transition.MapboxViewportTransitionFactory;
import com.mapbox.maps.threading.AnimationThreadController;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010&\u001a\u00020!H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000fH\u0016J\u0018\u0010*\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u0011H\u0002J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0016J\u001a\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u00020#2\b\b\u0002\u0010+\u001a\u00020\u0011H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/state/OverviewViewportStateImpl;", "Lcom/mapbox/maps/plugin/viewport/state/OverviewViewportState;", "mapDelegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "initialOptions", "Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;", "transitionFactory", "Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;Lcom/mapbox/maps/plugin/viewport/transition/MapboxViewportTransitionFactory;)V", "cameraDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "dataSourceUpdateObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/viewport/state/ViewportStateDataObserver;", "isOverviewStateRunning", "", "isOverviewStateRunning$plugin_viewport_publicRelease$annotations", "()V", "isOverviewStateRunning$plugin_viewport_publicRelease", "()Z", "setOverviewStateRunning$plugin_viewport_publicRelease", "(Z)V", EasyDriveProp.VALUE, "options", "getOptions", "()Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;", "setOptions", "(Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;)V", "runningAnimation", "Landroid/animation/AnimatorSet;", "cancelAnimation", "", "evaluateViewportData", "Lcom/mapbox/maps/CameraOptions;", "finishAnimation", "animatorSet", "handleNewData", "observeDataSource", "Lcom/mapbox/maps/plugin/animation/Cancelable;", "viewportStateDataObserver", "startAnimation", "instant", "startUpdatingCamera", "stopUpdatingCamera", "updateFrame", "cameraOptions", "plugin-viewport_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OverviewViewportStateImpl implements OverviewViewportState {

    @NotNull
    private final MapCameraManagerDelegate cameraDelegate;

    @NotNull
    private final CameraAnimationsPlugin cameraPlugin;

    @NotNull
    private final CopyOnWriteArraySet<ViewportStateDataObserver> dataSourceUpdateObservers;
    private boolean isOverviewStateRunning;

    @NotNull
    private OverviewViewportStateOptions options;

    @Nullable
    private AnimatorSet runningAnimation;

    @NotNull
    private final MapboxViewportTransitionFactory transitionFactory;

    public OverviewViewportStateImpl(@NotNull MapDelegateProvider mapDelegateProvider, @NotNull OverviewViewportStateOptions initialOptions, @NotNull MapboxViewportTransitionFactory transitionFactory) {
        Intrinsics.j(mapDelegateProvider, "mapDelegateProvider");
        Intrinsics.j(initialOptions, "initialOptions");
        Intrinsics.j(transitionFactory, "transitionFactory");
        this.transitionFactory = transitionFactory;
        this.cameraPlugin = CameraAnimationsUtils.getCamera(mapDelegateProvider.getMapPluginProviderDelegate());
        this.cameraDelegate = mapDelegateProvider.getMapCameraManagerDelegate();
        this.dataSourceUpdateObservers = new CopyOnWriteArraySet<>();
        this.options = initialOptions;
    }

    private final void cancelAnimation() {
        final AnimatorSet animatorSet = this.runningAnimation;
        if (animatorSet == null) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.viewport.state.OverviewViewportStateImpl$cancelAnimation$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1943invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1943invoke() {
                animatorSet.cancel();
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                Intrinsics.i(childAnimations, "childAnimations");
                OverviewViewportStateImpl overviewViewportStateImpl = this;
                for (Animator animator : childAnimations) {
                    CameraAnimationsPlugin cameraAnimationsPlugin = overviewViewportStateImpl.cameraPlugin;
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

    private final CameraOptions evaluateViewportData() {
        return this.cameraDelegate.cameraForGeometry(getOptions().getGeometry(), getOptions().getPadding(), getOptions().getBearing(), getOptions().getPitch());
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
    }

    private final void handleNewData() {
        CameraOptions cameraOptionsEvaluateViewportData = evaluateViewportData();
        if (this.isOverviewStateRunning) {
            updateFrame(cameraOptionsEvaluateViewportData, false);
        }
        for (ViewportStateDataObserver viewportStateDataObserver : this.dataSourceUpdateObservers) {
            if (!viewportStateDataObserver.onNewData(cameraOptionsEvaluateViewportData)) {
                this.dataSourceUpdateObservers.remove(viewportStateDataObserver);
            }
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void isOverviewStateRunning$plugin_viewport_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: observeDataSource$lambda-1, reason: not valid java name */
    public static final void m1942observeDataSource$lambda1(OverviewViewportStateImpl this$0, ViewportStateDataObserver viewportStateDataObserver) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(viewportStateDataObserver, "$viewportStateDataObserver");
        this$0.dataSourceUpdateObservers.remove(viewportStateDataObserver);
    }

    private final void startAnimation(final AnimatorSet animatorSet, boolean instant) {
        cancelAnimation();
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
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.viewport.state.OverviewViewportStateImpl.startAnimation.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1944invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1944invoke() {
                animatorSet.start();
                this.runningAnimation = animatorSet;
            }
        });
    }

    private final void updateFrame(CameraOptions cameraOptions, boolean instant) {
        final AnimatorSet animatorSetTransitionLinear = this.transitionFactory.transitionLinear(cameraOptions, getOptions().getAnimationDurationMs());
        animatorSetTransitionLinear.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.viewport.state.OverviewViewportStateImpl$updateFrame$lambda-6$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
                this.this$0.finishAnimation(animatorSetTransitionLinear);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animator) {
                Intrinsics.j(animator, "animator");
            }
        });
        Unit unit = Unit.f48771a;
        startAnimation(animatorSetTransitionLinear, instant);
    }

    static /* synthetic */ void updateFrame$default(OverviewViewportStateImpl overviewViewportStateImpl, CameraOptions cameraOptions, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        overviewViewportStateImpl.updateFrame(cameraOptions, z6);
    }

    @Override // com.mapbox.maps.plugin.viewport.state.OverviewViewportState
    @NotNull
    public OverviewViewportStateOptions getOptions() {
        return this.options;
    }

    /* JADX INFO: renamed from: isOverviewStateRunning$plugin_viewport_publicRelease, reason: from getter */
    public final boolean getIsOverviewStateRunning() {
        return this.isOverviewStateRunning;
    }

    @Override // com.mapbox.maps.plugin.viewport.state.ViewportState
    @NotNull
    public Cancelable observeDataSource(@NotNull final ViewportStateDataObserver viewportStateDataObserver) {
        Intrinsics.j(viewportStateDataObserver, "viewportStateDataObserver");
        if (viewportStateDataObserver.onNewData(evaluateViewportData())) {
            this.dataSourceUpdateObservers.add(viewportStateDataObserver);
        }
        return new Cancelable() { // from class: com.mapbox.maps.plugin.viewport.state.d
            @Override // com.mapbox.maps.plugin.animation.Cancelable
            public final void cancel() {
                OverviewViewportStateImpl.m1942observeDataSource$lambda1(this.f45147a, viewportStateDataObserver);
            }
        };
    }

    @Override // com.mapbox.maps.plugin.viewport.state.OverviewViewportState
    public void setOptions(@NotNull OverviewViewportStateOptions value) {
        Intrinsics.j(value, "value");
        this.options = value;
        handleNewData();
    }

    public final void setOverviewStateRunning$plugin_viewport_publicRelease(boolean z6) {
        this.isOverviewStateRunning = z6;
    }

    @Override // com.mapbox.maps.plugin.viewport.state.ViewportState
    public void startUpdatingCamera() {
        this.isOverviewStateRunning = true;
    }

    @Override // com.mapbox.maps.plugin.viewport.state.ViewportState
    public void stopUpdatingCamera() {
        this.isOverviewStateRunning = false;
        cancelAnimation();
    }

    public /* synthetic */ OverviewViewportStateImpl(MapDelegateProvider mapDelegateProvider, OverviewViewportStateOptions overviewViewportStateOptions, MapboxViewportTransitionFactory mapboxViewportTransitionFactory, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(mapDelegateProvider, overviewViewportStateOptions, (i7 & 4) != 0 ? new MapboxViewportTransitionFactory(mapDelegateProvider) : mapboxViewportTransitionFactory);
    }
}
