package com.mapbox.navigation.core.internal.extensions;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import com.mapbox.navigation.utils.internal.DefaultLifecycleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a-\u0010\u0000\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00070\t\"\u0002H\u0007¢\u0006\u0002\u0010\n\u001a*\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u001a\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a-\u0010\u000f\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00070\t\"\u0002H\u0007¢\u0006\u0002\u0010\n\u001a\u001a\u0010\u0010\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a-\u0010\u0010\u001a\u00020\u0002\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u00020\u00022\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00070\t\"\u0002H\u0007¢\u0006\u0002\u0010\n¨\u0006\u0011"}, d2 = {"attachCreated", "", "Landroidx/lifecycle/LifecycleOwner;", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "observer", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", ExifInterface.GPS_DIRECTION_TRUE, "observers", "", "(Landroidx/lifecycle/LifecycleOwner;[Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;)Landroidx/lifecycle/LifecycleOwner;", "attachOnLifecycle", "attachEvent", "Landroidx/lifecycle/Lifecycle$Event;", "detachEvent", "attachResumed", "attachStarted", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxLifecycleExtensionsKt {
    @NotNull
    public static final <T extends MapboxNavigationObserver> LifecycleOwner attachCreated(@NotNull LifecycleOwner lifecycleOwner, @NotNull final T... observers) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(observers, "observers");
        lifecycleOwner.getViewLifecycleRegistry().addObserver(new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxLifecycleExtensionsKt$attachCreated$1$1
            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onCreate(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.registerObserver(mapboxNavigationObserver);
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver);
                }
            }
        });
        return lifecycleOwner;
    }

    public static final void attachOnLifecycle(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.Event attachEvent, @NotNull Lifecycle.Event detachEvent, @NotNull MapboxNavigation mapboxNavigation, @NotNull MapboxNavigationObserver observer) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(attachEvent, "attachEvent");
        Intrinsics.j(detachEvent, "detachEvent");
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(observer, "observer");
        lifecycleOwner.getViewLifecycleRegistry().addObserver(new AttachOnLifecycle(attachEvent, detachEvent, mapboxNavigation, observer));
    }

    @NotNull
    public static final <T extends MapboxNavigationObserver> LifecycleOwner attachResumed(@NotNull LifecycleOwner lifecycleOwner, @NotNull final T... observers) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(observers, "observers");
        lifecycleOwner.getViewLifecycleRegistry().addObserver(new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxLifecycleExtensionsKt$attachResumed$1$1
            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver);
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onPause(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver);
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onResume(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.registerObserver(mapboxNavigationObserver);
                }
            }
        });
        return lifecycleOwner;
    }

    @NotNull
    public static final <T extends MapboxNavigationObserver> LifecycleOwner attachStarted(@NotNull LifecycleOwner lifecycleOwner, @NotNull final T... observers) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(observers, "observers");
        lifecycleOwner.getViewLifecycleRegistry().addObserver(new DefaultLifecycleObserver() { // from class: com.mapbox.navigation.core.internal.extensions.MapboxLifecycleExtensionsKt$attachStarted$1$1
            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onDestroy(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver);
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStart(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.registerObserver(mapboxNavigationObserver);
                }
            }

            @Override // com.mapbox.navigation.utils.internal.DefaultLifecycleObserver
            public void onStop(@NotNull LifecycleOwner owner) {
                Intrinsics.j(owner, "owner");
                for (MapboxNavigationObserver mapboxNavigationObserver : observers) {
                    MapboxNavigationApp.unregisterObserver(mapboxNavigationObserver);
                }
            }
        });
        return lifecycleOwner;
    }

    public static final void attachCreated(@NotNull LifecycleOwner lifecycleOwner, @NotNull MapboxNavigation mapboxNavigation, @NotNull MapboxNavigationObserver observer) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(observer, "observer");
        attachOnLifecycle(lifecycleOwner, Lifecycle.Event.ON_CREATE, Lifecycle.Event.ON_DESTROY, mapboxNavigation, observer);
    }

    public static final void attachResumed(@NotNull LifecycleOwner lifecycleOwner, @NotNull MapboxNavigation mapboxNavigation, @NotNull MapboxNavigationObserver observer) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(observer, "observer");
        attachOnLifecycle(lifecycleOwner, Lifecycle.Event.ON_RESUME, Lifecycle.Event.ON_PAUSE, mapboxNavigation, observer);
    }

    public static final void attachStarted(@NotNull LifecycleOwner lifecycleOwner, @NotNull MapboxNavigation mapboxNavigation, @NotNull MapboxNavigationObserver observer) {
        Intrinsics.j(lifecycleOwner, "<this>");
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Intrinsics.j(observer, "observer");
        attachOnLifecycle(lifecycleOwner, Lifecycle.Event.ON_START, Lifecycle.Event.ON_STOP, mapboxNavigation, observer);
    }
}
