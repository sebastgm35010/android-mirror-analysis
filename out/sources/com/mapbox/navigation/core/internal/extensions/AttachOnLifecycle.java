package com.mapbox.navigation.core.internal.extensions;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/core/internal/extensions/AttachOnLifecycle;", "Landroidx/lifecycle/LifecycleEventObserver;", "attachEvent", "Landroidx/lifecycle/Lifecycle$Event;", "detachEvent", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "observer", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "(Landroidx/lifecycle/Lifecycle$Event;Landroidx/lifecycle/Lifecycle$Event;Lcom/mapbox/navigation/core/MapboxNavigation;Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;)V", "attached", "", "attach", "", "detach", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", NotificationCompat.CATEGORY_EVENT, "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AttachOnLifecycle implements LifecycleEventObserver {

    @NotNull
    private final Lifecycle.Event attachEvent;
    private boolean attached;

    @NotNull
    private final Lifecycle.Event detachEvent;

    @NotNull
    private final MapboxNavigation mapboxNavigation;

    @NotNull
    private final MapboxNavigationObserver observer;

    public AttachOnLifecycle(@NotNull Lifecycle.Event attachEvent, @NotNull Lifecycle.Event detachEvent, @NotNull MapboxNavigation mapboxNavigation, @NotNull MapboxNavigationObserver observer) {
        Intrinsics.j(attachEvent, "attachEvent");
        Intrinsics.j(detachEvent, "detachEvent");
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(observer, "observer");
        this.attachEvent = attachEvent;
        this.detachEvent = detachEvent;
        this.mapboxNavigation = mapboxNavigation;
        this.observer = observer;
    }

    private final void attach() {
        if (this.attached) {
            return;
        }
        this.attached = true;
        this.observer.onAttached(this.mapboxNavigation);
    }

    private final void detach() {
        if (this.attached) {
            this.attached = false;
            this.observer.onDetached(this.mapboxNavigation);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.j(source, "source");
        Intrinsics.j(event, "event");
        if (event == this.attachEvent) {
            attach();
        }
        if (event == this.detachEvent || event == Lifecycle.Event.ON_DESTROY) {
            detach();
        }
    }
}
