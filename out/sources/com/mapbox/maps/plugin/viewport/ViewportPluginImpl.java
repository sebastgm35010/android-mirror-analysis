package com.mapbox.maps.plugin.viewport;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.maps.plugin.animation.CameraAnimationsLifecycleListener;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import com.mapbox.maps.plugin.animation.Cancelable;
import com.mapbox.maps.plugin.animation.MapAnimationOwnerRegistry;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.viewport.data.DefaultViewportTransitionOptions;
import com.mapbox.maps.plugin.viewport.data.FollowPuckViewportStateOptions;
import com.mapbox.maps.plugin.viewport.data.OverviewViewportStateOptions;
import com.mapbox.maps.plugin.viewport.data.ViewportPluginOptions;
import com.mapbox.maps.plugin.viewport.data.ViewportStatusChangeReason;
import com.mapbox.maps.plugin.viewport.state.FollowPuckViewportState;
import com.mapbox.maps.plugin.viewport.state.FollowPuckViewportStateImpl;
import com.mapbox.maps.plugin.viewport.state.OverviewViewportState;
import com.mapbox.maps.plugin.viewport.state.OverviewViewportStateImpl;
import com.mapbox.maps.plugin.viewport.state.ViewportState;
import com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransition;
import com.mapbox.maps.plugin.viewport.transition.DefaultViewportTransitionImpl;
import com.mapbox.maps.plugin.viewport.transition.ImmediateViewportTransition;
import com.mapbox.maps.plugin.viewport.transition.ViewportTransition;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0006\u0018\u0000 @2\u00020\u0001:\u0001@B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020\rH\u0016J\u0010\u0010.\u001a\u00020/2\u0006\u0010\u0014\u001a\u000200H\u0016J \u00101\u001a\u00020#2\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u000205H\u0002J\u0010\u00106\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u00107\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001cH\u0016J$\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\r2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0018\u0010>\u001a\u00020#2\u0006\u0010?\u001a\u00020\u001e2\u0006\u00104\u001a\u000205H\u0002R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006A"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/ViewportPluginImpl;", "Lcom/mapbox/maps/plugin/viewport/ViewportPlugin;", "handler", "Landroid/os/Handler;", "(Landroid/os/Handler;)V", "cameraAnimationsLifecycleListener", "com/mapbox/maps/plugin/viewport/ViewportPluginImpl$cameraAnimationsLifecycleListener$1", "Lcom/mapbox/maps/plugin/viewport/ViewportPluginImpl$cameraAnimationsLifecycleListener$1;", "cameraPlugin", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "currentCancelable", "Lcom/mapbox/maps/plugin/animation/Cancelable;", "defaultTransition", "Lcom/mapbox/maps/plugin/viewport/transition/ViewportTransition;", "getDefaultTransition", "()Lcom/mapbox/maps/plugin/viewport/transition/ViewportTransition;", "setDefaultTransition", "(Lcom/mapbox/maps/plugin/viewport/transition/ViewportTransition;)V", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "options", "Lcom/mapbox/maps/plugin/viewport/data/ViewportOptions;", "getOptions", "()Lcom/mapbox/maps/plugin/viewport/data/ViewportOptions;", "setOptions", "(Lcom/mapbox/maps/plugin/viewport/data/ViewportOptions;)V", "registeredStatusObservers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/viewport/ViewportStatusObserver;", "<set-?>", "Lcom/mapbox/maps/plugin/viewport/ViewportStatus;", "status", "getStatus", "()Lcom/mapbox/maps/plugin/viewport/ViewportStatus;", "addStatusObserver", "", "viewportStatusObserver", "cleanup", "idle", "makeDefaultViewportTransition", "Lcom/mapbox/maps/plugin/viewport/transition/DefaultViewportTransition;", "Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;", "makeFollowPuckViewportState", "Lcom/mapbox/maps/plugin/viewport/state/FollowPuckViewportState;", "Lcom/mapbox/maps/plugin/viewport/data/FollowPuckViewportStateOptions;", "makeImmediateViewportTransition", "makeOverviewViewportState", "Lcom/mapbox/maps/plugin/viewport/state/OverviewViewportState;", "Lcom/mapbox/maps/plugin/viewport/data/OverviewViewportStateOptions;", "notifyStatusChanged", "previousStatus", "currentStatus", "reason", "Lcom/mapbox/maps/plugin/viewport/data/ViewportStatusChangeReason;", "onDelegateProvider", "removeStatusObserver", "transitionTo", "targetState", "Lcom/mapbox/maps/plugin/viewport/state/ViewportState;", "transition", "completionListener", "Lcom/mapbox/maps/plugin/viewport/CompletionListener;", "updateStatus", "targetStatus", "Companion", "plugin-viewport_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ViewportPluginImpl implements ViewportPlugin {

    @NotNull
    public static final String VIEWPORT_CAMERA_OWNER = "VIEWPORT_CAMERA_OWNER";

    @NotNull
    private final ViewportPluginImpl$cameraAnimationsLifecycleListener$1 cameraAnimationsLifecycleListener;
    private CameraAnimationsPlugin cameraPlugin;

    @Nullable
    private Cancelable currentCancelable;
    public ViewportTransition defaultTransition;
    private MapDelegateProvider delegateProvider;

    @NotNull
    private final Handler handler;

    @NotNull
    private ViewportPluginOptions options;

    @NotNull
    private final CopyOnWriteArraySet<ViewportStatusObserver> registeredStatusObservers;

    @NotNull
    private ViewportStatus status;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewportPluginImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void notifyStatusChanged(final ViewportStatus previousStatus, final ViewportStatus currentStatus, final ViewportStatusChangeReason reason) {
        for (final ViewportStatusObserver viewportStatusObserver : this.registeredStatusObservers) {
            this.handler.post(new Runnable() { // from class: com.mapbox.maps.plugin.viewport.c
                @Override // java.lang.Runnable
                public final void run() {
                    ViewportPluginImpl.m1934notifyStatusChanged$lambda4$lambda3(viewportStatusObserver, previousStatus, currentStatus, reason);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notifyStatusChanged$lambda-4$lambda-3, reason: not valid java name */
    public static final void m1934notifyStatusChanged$lambda4$lambda3(ViewportStatusObserver viewportStatusObserver, ViewportStatus previousStatus, ViewportStatus currentStatus, ViewportStatusChangeReason reason) {
        Intrinsics.j(previousStatus, "$previousStatus");
        Intrinsics.j(currentStatus, "$currentStatus");
        Intrinsics.j(reason, "$reason");
        viewportStatusObserver.onViewportStatusChanged(previousStatus, currentStatus, reason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: transitionTo$lambda-2, reason: not valid java name */
    public static final void m1935transitionTo$lambda2(Ref.BooleanRef completionBlockInvoked, final ViewportState targetState, ViewportPluginImpl this$0, CompletionListener completionListener, boolean z6) {
        Intrinsics.j(completionBlockInvoked, "$completionBlockInvoked");
        Intrinsics.j(targetState, "$targetState");
        Intrinsics.j(this$0, "this$0");
        completionBlockInvoked.f49112b = true;
        if (z6) {
            targetState.startUpdatingCamera();
            this$0.currentCancelable = new Cancelable() { // from class: com.mapbox.maps.plugin.viewport.a
                @Override // com.mapbox.maps.plugin.animation.Cancelable
                public final void cancel() {
                    ViewportPluginImpl.m1936transitionTo$lambda2$lambda1(targetState);
                }
            };
            this$0.updateStatus(new ViewportStatus.State(targetState), ViewportStatusChangeReason.TRANSITION_SUCCEEDED);
        } else {
            this$0.currentCancelable = null;
            this$0.updateStatus(ViewportStatus.Idle.INSTANCE, ViewportStatusChangeReason.TRANSITION_FAILED);
        }
        if (completionListener == null) {
            return;
        }
        completionListener.onComplete(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: transitionTo$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1936transitionTo$lambda2$lambda1(ViewportState targetState) {
        Intrinsics.j(targetState, "$targetState");
        targetState.stopUpdatingCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateStatus(ViewportStatus targetStatus, ViewportStatusChangeReason reason) {
        if (Intrinsics.e(targetStatus, getStatus())) {
            return;
        }
        ViewportStatus status = getStatus();
        this.status = targetStatus;
        notifyStatusChanged(status, targetStatus, reason);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void addStatusObserver(@NotNull ViewportStatusObserver viewportStatusObserver) {
        Intrinsics.j(viewportStatusObserver, "viewportStatusObserver");
        this.registeredStatusObservers.add(viewportStatusObserver);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        CameraAnimationsPlugin cameraAnimationsPlugin = this.cameraPlugin;
        if (cameraAnimationsPlugin == null) {
            Intrinsics.B("cameraPlugin");
            cameraAnimationsPlugin = null;
        }
        cameraAnimationsPlugin.removeCameraAnimationsLifecycleListener(this.cameraAnimationsLifecycleListener);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public ViewportTransition getDefaultTransition() {
        ViewportTransition viewportTransition = this.defaultTransition;
        if (viewportTransition != null) {
            return viewportTransition;
        }
        Intrinsics.B("defaultTransition");
        return null;
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public ViewportPluginOptions getOptions() {
        return this.options;
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public ViewportStatus getStatus() {
        return this.status;
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void idle() {
        ViewportStatus status = getStatus();
        ViewportStatus.Idle idle = ViewportStatus.Idle.INSTANCE;
        if (Intrinsics.e(status, idle)) {
            return;
        }
        Cancelable cancelable = this.currentCancelable;
        if (cancelable != null) {
            cancelable.cancel();
        }
        this.currentCancelable = null;
        updateStatus(idle, ViewportStatusChangeReason.IDLE_REQUESTED);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        ViewportPlugin.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public DefaultViewportTransition makeDefaultViewportTransition(@NotNull DefaultViewportTransitionOptions options) {
        Intrinsics.j(options, "options");
        MapDelegateProvider mapDelegateProvider = this.delegateProvider;
        if (mapDelegateProvider == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider = null;
        }
        return new DefaultViewportTransitionImpl(mapDelegateProvider, options, null, 4, null);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public FollowPuckViewportState makeFollowPuckViewportState(@NotNull FollowPuckViewportStateOptions options) {
        Intrinsics.j(options, "options");
        MapDelegateProvider mapDelegateProvider = this.delegateProvider;
        if (mapDelegateProvider == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider = null;
        }
        return new FollowPuckViewportStateImpl(mapDelegateProvider, options, null, 4, null);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public ViewportTransition makeImmediateViewportTransition() {
        MapDelegateProvider mapDelegateProvider = this.delegateProvider;
        if (mapDelegateProvider == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider = null;
        }
        return new ImmediateViewportTransition(mapDelegateProvider);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    @NotNull
    public OverviewViewportState makeOverviewViewportState(@NotNull OverviewViewportStateOptions options) {
        Intrinsics.j(options, "options");
        MapDelegateProvider mapDelegateProvider = this.delegateProvider;
        if (mapDelegateProvider == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider = null;
        }
        return new OverviewViewportStateImpl(mapDelegateProvider, options, null, 4, null);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.delegateProvider = delegateProvider;
        CameraAnimationsPlugin camera = CameraAnimationsUtils.getCamera(delegateProvider.getMapPluginProviderDelegate());
        this.cameraPlugin = camera;
        if (camera == null) {
            Intrinsics.B("cameraPlugin");
            camera = null;
        }
        camera.addCameraAnimationsLifecycleListener(this.cameraAnimationsLifecycleListener);
        setDefaultTransition(new DefaultViewportTransitionImpl(delegateProvider, new DefaultViewportTransitionOptions.Builder().build(), null, 4, null));
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void removeStatusObserver(@NotNull ViewportStatusObserver viewportStatusObserver) {
        Intrinsics.j(viewportStatusObserver, "viewportStatusObserver");
        this.registeredStatusObservers.remove(viewportStatusObserver);
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void setDefaultTransition(@NotNull ViewportTransition viewportTransition) {
        Intrinsics.j(viewportTransition, "<set-?>");
        this.defaultTransition = viewportTransition;
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void setOptions(@NotNull ViewportPluginOptions viewportPluginOptions) {
        Intrinsics.j(viewportPluginOptions, "<set-?>");
        this.options = viewportPluginOptions;
    }

    @Override // com.mapbox.maps.plugin.viewport.ViewportPlugin
    public void transitionTo(@NotNull final ViewportState targetState, @Nullable ViewportTransition transition, @Nullable final CompletionListener completionListener) {
        Intrinsics.j(targetState, "targetState");
        ViewportStatus status = getStatus();
        if (status instanceof ViewportStatus.State) {
            if (((ViewportStatus.State) status).getState() == targetState) {
                if (completionListener == null) {
                    return;
                }
                completionListener.onComplete(true);
                return;
            }
        } else if (!(status instanceof ViewportStatus.Transition)) {
            boolean z6 = status instanceof ViewportStatus.Idle;
        } else if (((ViewportStatus.Transition) status).getToState() == targetState) {
            if (completionListener == null) {
                return;
            }
            completionListener.onComplete(false);
            return;
        }
        Cancelable cancelable = this.currentCancelable;
        if (cancelable != null) {
            cancelable.cancel();
        }
        this.currentCancelable = null;
        if (transition == null) {
            transition = getDefaultTransition();
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Cancelable cancelableRun = transition.run(targetState, new CompletionListener() { // from class: com.mapbox.maps.plugin.viewport.b
            @Override // com.mapbox.maps.plugin.viewport.CompletionListener
            public final void onComplete(boolean z7) {
                ViewportPluginImpl.m1935transitionTo$lambda2(booleanRef, targetState, this, completionListener, z7);
            }
        });
        if (booleanRef.f49112b) {
            return;
        }
        this.currentCancelable = cancelableRun;
        updateStatus(new ViewportStatus.Transition(transition, targetState), ViewportStatusChangeReason.TRANSITION_STARTED);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.mapbox.maps.plugin.viewport.ViewportPluginImpl$cameraAnimationsLifecycleListener$1] */
    public ViewportPluginImpl(@NotNull Handler handler) {
        Intrinsics.j(handler, "handler");
        this.handler = handler;
        this.registeredStatusObservers = new CopyOnWriteArraySet<>();
        this.cameraAnimationsLifecycleListener = new CameraAnimationsLifecycleListener() { // from class: com.mapbox.maps.plugin.viewport.ViewportPluginImpl$cameraAnimationsLifecycleListener$1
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
                if (!Intrinsics.e(owner, ViewportPluginImpl.VIEWPORT_CAMERA_OWNER) && Intrinsics.e(owner, MapAnimationOwnerRegistry.GESTURES) && this.this$0.getOptions().getTransitionsToIdleUponUserInteraction()) {
                    Cancelable cancelable = this.this$0.currentCancelable;
                    if (cancelable != null) {
                        cancelable.cancel();
                    }
                    this.this$0.currentCancelable = null;
                    this.this$0.updateStatus(ViewportStatus.Idle.INSTANCE, ViewportStatusChangeReason.USER_INTERACTION);
                }
            }
        };
        this.status = ViewportStatus.Idle.INSTANCE;
        this.options = new ViewportPluginOptions.Builder().build();
    }

    public /* synthetic */ ViewportPluginImpl(Handler handler, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Handler(Looper.getMainLooper()) : handler);
    }
}
