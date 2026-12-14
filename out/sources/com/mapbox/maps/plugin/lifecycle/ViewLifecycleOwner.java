package com.mapbox.maps.plugin.lifecycle;

import android.view.View;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0006\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0016R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00030\u00030\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/mapbox/maps/plugin/lifecycle/ViewLifecycleOwner;", "Landroidx/lifecycle/LifecycleOwner;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "attachStateChangeListener", "com/mapbox/maps/plugin/lifecycle/ViewLifecycleOwner$attachStateChangeListener$1", "Lcom/mapbox/maps/plugin/lifecycle/ViewLifecycleOwner$attachStateChangeListener$1;", "hostingLifecycleObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "hostingLifecycleOwner", "isAttached", "", "viewLifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getViewLifecycleRegistry$plugin_lifecycle_publicRelease$annotations", "()V", "getViewLifecycleRegistry$plugin_lifecycle_publicRelease", "()Landroidx/lifecycle/LifecycleRegistry;", "viewWeakReference", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "cleanUp", "", "doOnAttached", "doOnDetached", "getLifecycle", "plugin-lifecycle_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class ViewLifecycleOwner implements LifecycleOwner {

    @NotNull
    private final ViewLifecycleOwner$attachStateChangeListener$1 attachStateChangeListener;

    @NotNull
    private final LifecycleEventObserver hostingLifecycleObserver;

    @Nullable
    private LifecycleOwner hostingLifecycleOwner;
    private boolean isAttached;

    @NotNull
    private final LifecycleRegistry viewLifecycleRegistry;

    @NotNull
    private final WeakReference<View> viewWeakReference;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View$OnAttachStateChangeListener, com.mapbox.maps.plugin.lifecycle.ViewLifecycleOwner$attachStateChangeListener$1] */
    public ViewLifecycleOwner(@NotNull View view) {
        Intrinsics.j(view, "view");
        this.viewWeakReference = new WeakReference<>(view);
        this.viewLifecycleRegistry = new LifecycleRegistry(this);
        this.hostingLifecycleObserver = new LifecycleEventObserver() { // from class: com.mapbox.maps.plugin.lifecycle.a
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ViewLifecycleOwner.m1919hostingLifecycleObserver$lambda0(this.f45118b, lifecycleOwner, event);
            }
        };
        ?? r6 = new View.OnAttachStateChangeListener() { // from class: com.mapbox.maps.plugin.lifecycle.ViewLifecycleOwner$attachStateChangeListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View view2) {
                Intrinsics.j(view2, "view");
                this.this$0.doOnAttached(view2);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View view2) {
                Intrinsics.j(view2, "view");
                this.this$0.doOnDetached();
            }
        };
        this.attachStateChangeListener = r6;
        view.addOnAttachStateChangeListener(r6);
        if (view.isAttachedToWindow()) {
            doOnAttached(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnAttached(View view) {
        Lifecycle viewLifecycleRegistry;
        if (this.isAttached) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.hostingLifecycleOwner;
        if (lifecycleOwner != null && (viewLifecycleRegistry = lifecycleOwner.getViewLifecycleRegistry()) != null) {
            viewLifecycleRegistry.removeObserver(this.hostingLifecycleObserver);
        }
        LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(view);
        if (lifecycleOwner2 == null) {
            throw new IllegalStateException("Please ensure that the hosting activity/fragment is a valid LifecycleOwner");
        }
        this.viewLifecycleRegistry.setCurrentState(lifecycleOwner2.getViewLifecycleRegistry().getState());
        lifecycleOwner2.getViewLifecycleRegistry().addObserver(this.hostingLifecycleObserver);
        this.hostingLifecycleOwner = lifecycleOwner2;
        this.isAttached = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doOnDetached() {
        if (this.isAttached) {
            this.isAttached = false;
            LifecycleOwner lifecycleOwner = this.hostingLifecycleOwner;
            if (lifecycleOwner == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Lifecycle.State state = lifecycleOwner.getViewLifecycleRegistry().getState();
            Lifecycle.State state2 = Lifecycle.State.CREATED;
            if (state.isAtLeast(state2)) {
                this.viewLifecycleRegistry.setCurrentState(state2);
            }
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getViewLifecycleRegistry$plugin_lifecycle_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hostingLifecycleObserver$lambda-0, reason: not valid java name */
    public static final void m1919hostingLifecycleObserver$lambda0(ViewLifecycleOwner this$0, LifecycleOwner noName_0, Lifecycle.Event event) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(event, "event");
        boolean zIsAtLeast = this$0.getViewLifecycleRegistry$plugin_lifecycle_publicRelease().getState().isAtLeast(Lifecycle.State.CREATED);
        if (this$0.isAttached || (zIsAtLeast && event == Lifecycle.Event.ON_DESTROY)) {
            this$0.getViewLifecycleRegistry$plugin_lifecycle_publicRelease().handleLifecycleEvent(event);
        }
    }

    public final void cleanUp() {
        Lifecycle viewLifecycleRegistry;
        LifecycleOwner lifecycleOwner = this.hostingLifecycleOwner;
        if (lifecycleOwner != null && (viewLifecycleRegistry = lifecycleOwner.getViewLifecycleRegistry()) != null) {
            viewLifecycleRegistry.removeObserver(this.hostingLifecycleObserver);
        }
        View view = this.viewWeakReference.get();
        if (view == null) {
            return;
        }
        view.removeOnAttachStateChangeListener(this.attachStateChangeListener);
    }

    @NotNull
    public final LifecycleRegistry getViewLifecycleRegistry$plugin_lifecycle_publicRelease() {
        return this.viewLifecycleRegistry;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NotNull
    /* JADX INFO: renamed from: getLifecycle, reason: from getter */
    public LifecycleRegistry getViewLifecycleRegistry() {
        return this.viewLifecycleRegistry;
    }
}
