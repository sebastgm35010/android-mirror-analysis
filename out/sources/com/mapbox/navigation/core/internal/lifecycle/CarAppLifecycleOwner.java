package com.mapbox.navigation.core.internal.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.google.android.exoplayer2.util.MimeTypes;
import com.mapbox.navigation.utils.internal.DefaultLifecycleObserver;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010$\u001a\u00020%H\u0016J\u0006\u0010&\u001a\u00020'R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u00020\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0004j\b\u0012\u0004\u0012\u00020\u0001`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00010\u0004j\b\u0012\u0004\u0012\u00020\u0001`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0002\u001a\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lcom/mapbox/navigation/core/internal/lifecycle/CarAppLifecycleOwner;", "Landroidx/lifecycle/LifecycleOwner;", "()V", "activitiesCreated", "Ljava/util/HashSet;", "Landroid/app/Activity;", "Lkotlin/collections/HashSet;", "activitiesForegrounded", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "getActivityLifecycleCallbacks$libnavigation_core_release$annotations", "getActivityLifecycleCallbacks$libnavigation_core_release", "()Landroid/app/Application$ActivityLifecycleCallbacks;", "createdChangingConfiguration", "", "foregroundedChangingConfiguration", "lifecycleCreated", "lifecycleForegrounded", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "startedReferenceCounter", "Lcom/mapbox/navigation/utils/internal/DefaultLifecycleObserver;", "getStartedReferenceCounter$libnavigation_core_release$annotations", "getStartedReferenceCounter$libnavigation_core_release", "()Lcom/mapbox/navigation/utils/internal/DefaultLifecycleObserver;", "attach", "", "lifecycleOwner", "attachAllActivities", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "changeState", "state", "Landroidx/lifecycle/Lifecycle$State;", "detach", "detachAllActivities", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "isConfigurationChanging", "", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CarAppLifecycleOwner implements LifecycleOwner {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LOG_CATEGORY = "CarAppLifecycleOwner";

    @NotNull
    private final Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
    private int createdChangingConfiguration;
    private int foregroundedChangingConfiguration;

    @NotNull
    private final LifecycleRegistry lifecycleRegistry;

    @NotNull
    private final DefaultLifecycleObserver startedReferenceCounter;

    @NotNull
    private final HashSet<Activity> activitiesCreated = new HashSet<>();

    @NotNull
    private final HashSet<Activity> activitiesForegrounded = new HashSet<>();

    @NotNull
    private final HashSet<LifecycleOwner> lifecycleCreated = new HashSet<>();

    @NotNull
    private final HashSet<LifecycleOwner> lifecycleForegrounded = new HashSet<>();

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/core/internal/lifecycle/CarAppLifecycleOwner$Companion;", "", "()V", "LOG_CATEGORY", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CarAppLifecycleOwner() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        lifecycleRegistry.setCurrentState(Lifecycle.State.INITIALIZED);
        Unit unit = Unit.f48771a;
        this.lifecycleRegistry = lifecycleRegistry;
        this.startedReferenceCounter = new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.internal.lifecycle.CarAppLifecycleOwner$startedReferenceCounter$1
            /* JADX WARN: Multi-variable type inference failed */
            private final boolean isChangingConfigurations(LifecycleOwner lifecycleOwner) {
                FragmentActivity activity;
                if ((lifecycleOwner instanceof Activity) && ((Activity) lifecycleOwner).isChangingConfigurations()) {
                    return true;
                }
                return (lifecycleOwner instanceof Fragment) && (activity = ((Fragment) lifecycleOwner).getActivity()) != null && activity.isChangingConfigurations();
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onCreate(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                if (this.this$0.lifecycleCreated.add(owner)) {
                    if (this.this$0.createdChangingConfiguration > 0) {
                        this.this$0.createdChangingConfiguration--;
                        return;
                    }
                    LoggerProviderKt.logI("LifecycleOwner (" + owner + ") onCreate", "CarAppLifecycleOwner");
                    if (this.this$0.activitiesCreated.size() == 0 && this.this$0.lifecycleCreated.size() == 1) {
                        this.this$0.changeState(Lifecycle.State.STARTED);
                    }
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                if (this.this$0.lifecycleCreated.remove(owner)) {
                    if (isChangingConfigurations(owner)) {
                        this.this$0.createdChangingConfiguration++;
                        return;
                    }
                    LoggerProviderKt.logI("LifecycleOwner (" + owner + ") onDestroy", "CarAppLifecycleOwner");
                    if (this.this$0.activitiesCreated.size() == 0 && this.this$0.lifecycleCreated.size() == 0 && this.this$0.createdChangingConfiguration == 0) {
                        this.this$0.changeState(Lifecycle.State.CREATED);
                    }
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStart(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                if (this.this$0.lifecycleForegrounded.add(owner)) {
                    if (this.this$0.foregroundedChangingConfiguration > 0) {
                        this.this$0.foregroundedChangingConfiguration--;
                        return;
                    }
                    LoggerProviderKt.logI("LifecycleOwner (" + owner + ") onStart", "CarAppLifecycleOwner");
                    if (this.this$0.activitiesForegrounded.size() == 0 && this.this$0.lifecycleForegrounded.size() == 1) {
                        this.this$0.changeState(Lifecycle.State.RESUMED);
                    }
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStop(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                if (this.this$0.lifecycleForegrounded.remove(owner)) {
                    if (isChangingConfigurations(owner)) {
                        this.this$0.foregroundedChangingConfiguration++;
                        return;
                    }
                    LoggerProviderKt.logI("LifecycleOwner (" + owner + ") onStop", "CarAppLifecycleOwner");
                    if (this.this$0.activitiesForegrounded.size() == 0 && this.this$0.lifecycleForegrounded.size() == 0 && this.this$0.foregroundedChangingConfiguration == 0) {
                        this.this$0.changeState(Lifecycle.State.STARTED);
                    }
                }
            }
        };
        this.activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.mapbox.navigation.core.internal.lifecycle.CarAppLifecycleOwner$activityLifecycleCallbacks$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
                Intrinsics.j(activity, "activity");
                if (this.this$0.activitiesCreated.add(activity)) {
                    if (this.this$0.createdChangingConfiguration > 0) {
                        this.this$0.createdChangingConfiguration--;
                        return;
                    }
                    LoggerProviderKt.logI("app onActivityCreated", "CarAppLifecycleOwner");
                    if (this.this$0.lifecycleCreated.size() == 0 && this.this$0.activitiesCreated.size() == 1) {
                        this.this$0.changeState(Lifecycle.State.STARTED);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Intrinsics.j(activity, "activity");
                if (this.this$0.activitiesCreated.remove(activity)) {
                    if (activity.isChangingConfigurations()) {
                        this.this$0.createdChangingConfiguration++;
                        return;
                    }
                    LoggerProviderKt.logI("app onActivityDestroyed", "CarAppLifecycleOwner");
                    if (this.this$0.lifecycleCreated.size() == 0 && this.this$0.activitiesCreated.size() == 0 && this.this$0.createdChangingConfiguration == 0) {
                        this.this$0.changeState(Lifecycle.State.CREATED);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@NotNull Activity activity) {
                Intrinsics.j(activity, "activity");
                LoggerProviderKt.logI("app onActivityPaused", "CarAppLifecycleOwner");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@NotNull Activity activity) {
                Intrinsics.j(activity, "activity");
                LoggerProviderKt.logI("app onActivityResumed", "CarAppLifecycleOwner");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
                Intrinsics.j(activity, "activity");
                Intrinsics.j(outState, "outState");
                LoggerProviderKt.logI("app onActivitySaveInstanceState", "CarAppLifecycleOwner");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@NotNull Activity activity) {
                Intrinsics.j(activity, "activity");
                if (this.this$0.activitiesForegrounded.add(activity)) {
                    if (this.this$0.foregroundedChangingConfiguration > 0) {
                        this.this$0.foregroundedChangingConfiguration--;
                        return;
                    }
                    LoggerProviderKt.logI("app onActivityStarted", "CarAppLifecycleOwner");
                    if (this.this$0.lifecycleForegrounded.size() == 0 && this.this$0.activitiesForegrounded.size() == 1) {
                        this.this$0.changeState(Lifecycle.State.RESUMED);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@NotNull Activity activity) {
                Intrinsics.j(activity, "activity");
                if (this.this$0.activitiesForegrounded.remove(activity)) {
                    if (activity.isChangingConfigurations()) {
                        this.this$0.foregroundedChangingConfiguration++;
                        return;
                    }
                    LoggerProviderKt.logI("app onActivityStopped", "CarAppLifecycleOwner");
                    if (this.this$0.lifecycleForegrounded.size() == 0 && this.this$0.activitiesForegrounded.size() == 0 && this.this$0.foregroundedChangingConfiguration == 0) {
                        this.this$0.changeState(Lifecycle.State.STARTED);
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeState(Lifecycle.State state) {
        if (this.lifecycleRegistry.getState() != state) {
            this.lifecycleRegistry.setCurrentState(state);
            LoggerProviderKt.logI(Intrinsics.s("changeState ", this.lifecycleRegistry.getState()), LOG_CATEGORY);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getActivityLifecycleCallbacks$libnavigation_core_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getStartedReferenceCounter$libnavigation_core_release$annotations() {
    }

    public final void attach(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        LoggerProviderKt.logI("attach", LOG_CATEGORY);
        lifecycleOwner.getLifecycle().addObserver(this.startedReferenceCounter);
    }

    public final void attachAllActivities(@NotNull Application application) {
        Intrinsics.j(application, "application");
        LoggerProviderKt.logI("attachAllActivities", LOG_CATEGORY);
        application.unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
        application.registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
    }

    public final void detach(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        LoggerProviderKt.logI("detach", LOG_CATEGORY);
        lifecycleOwner.getLifecycle().removeObserver(this.startedReferenceCounter);
        Lifecycle.State state = lifecycleOwner.getLifecycle().getState();
        Intrinsics.i(state, "lifecycleOwner.lifecycle.currentState");
        if (state.isAtLeast(Lifecycle.State.RESUMED)) {
            this.startedReferenceCounter.onPause(lifecycleOwner);
        }
        if (state.isAtLeast(Lifecycle.State.STARTED)) {
            this.startedReferenceCounter.onStop(lifecycleOwner);
        }
        if (state.isAtLeast(Lifecycle.State.CREATED)) {
            this.startedReferenceCounter.onDestroy(lifecycleOwner);
        }
    }

    public final void detachAllActivities(@NotNull Application application) {
        Intrinsics.j(application, "application");
        LoggerProviderKt.logI("detachAllActivities", LOG_CATEGORY);
        application.unregisterActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
    }

    @NotNull
    /* JADX INFO: renamed from: getActivityLifecycleCallbacks$libnavigation_core_release, reason: from getter */
    public final Application.ActivityLifecycleCallbacks getActivityLifecycleCallbacks() {
        return this.activityLifecycleCallbacks;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NotNull
    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    @NotNull
    /* JADX INFO: renamed from: getStartedReferenceCounter$libnavigation_core_release, reason: from getter */
    public final DefaultLifecycleObserver getStartedReferenceCounter() {
        return this.startedReferenceCounter;
    }

    public final boolean isConfigurationChanging() {
        return this.createdChangingConfiguration > 0 || this.foregroundedChangingConfiguration > 0;
    }
}
