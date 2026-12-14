package com.mapbox.navigation.ui.utils.internal.lifecycle;

import android.view.View;
import androidx.annotation.UiThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\b\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/lifecycle/ViewLifecycleRegistry;", "Landroidx/lifecycle/LifecycleRegistry;", "view", "Landroid/view/View;", "localLifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/view/View;Landroidx/lifecycle/LifecycleOwner;)V", "attachStateChangeListener", "com/mapbox/navigation/ui/utils/internal/lifecycle/ViewLifecycleRegistry$attachStateChangeListener$1", "Lcom/mapbox/navigation/ui/utils/internal/lifecycle/ViewLifecycleRegistry$attachStateChangeListener$1;", "hostingLifecycleObserver", "Landroidx/lifecycle/LifecycleEventObserver;", "hostingLifecycleOwner", "isAttached", "", "doOnAttached", "", "doOnDetached", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class ViewLifecycleRegistry extends LifecycleRegistry {

    @NotNull
    private final ViewLifecycleRegistry$attachStateChangeListener$1 attachStateChangeListener;

    @NotNull
    private final LifecycleEventObserver hostingLifecycleObserver;

    @Nullable
    private LifecycleOwner hostingLifecycleOwner;
    private boolean isAttached;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View$OnAttachStateChangeListener, com.mapbox.navigation.ui.utils.internal.lifecycle.ViewLifecycleRegistry$attachStateChangeListener$1] */
    public ViewLifecycleRegistry(@NotNull View view, @NotNull LifecycleOwner localLifecycleOwner) {
        super(localLifecycleOwner);
        Intrinsics.j(view, "view");
        Intrinsics.j(localLifecycleOwner, "localLifecycleOwner");
        this.hostingLifecycleObserver = new LifecycleEventObserver() { // from class: com.mapbox.navigation.ui.utils.internal.lifecycle.a
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                ViewLifecycleRegistry.m2279hostingLifecycleObserver$lambda0(this.f45495b, lifecycleOwner, event);
            }
        };
        ?? r6 = new View.OnAttachStateChangeListener() { // from class: com.mapbox.navigation.ui.utils.internal.lifecycle.ViewLifecycleRegistry$attachStateChangeListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull View p6) {
                Intrinsics.j(p6, "p0");
                this.this$0.doOnAttached(p6);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull View p6) {
                Intrinsics.j(p6, "p0");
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
        Lifecycle lifecycle;
        if (this.isAttached) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.hostingLifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this.hostingLifecycleObserver);
        }
        LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(view);
        if (lifecycleOwner2 == null) {
            throw new IllegalStateException("Please ensure that the hosting activity/fragment is a valid LifecycleOwner");
        }
        setCurrentState(lifecycleOwner2.getLifecycle().getState());
        lifecycleOwner2.getLifecycle().addObserver(this.hostingLifecycleObserver);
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
            Lifecycle.State state = lifecycleOwner.getLifecycle().getState();
            Lifecycle.State state2 = Lifecycle.State.CREATED;
            if (state.isAtLeast(state2)) {
                setCurrentState(state2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hostingLifecycleObserver$lambda-0, reason: not valid java name */
    public static final void m2279hostingLifecycleObserver$lambda0(ViewLifecycleRegistry this$0, LifecycleOwner noName_0, Lifecycle.Event event) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(noName_0, "$noName_0");
        Intrinsics.j(event, "event");
        boolean zIsAtLeast = this$0.getState().isAtLeast(Lifecycle.State.CREATED);
        if (this$0.isAttached || (zIsAtLeast && event == Lifecycle.Event.ON_DESTROY)) {
            this$0.handleLifecycleEvent(event);
        }
    }
}
