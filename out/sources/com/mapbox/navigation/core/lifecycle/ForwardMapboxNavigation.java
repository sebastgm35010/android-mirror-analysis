package com.mapbox.navigation.core.lifecycle;

import com.mapbox.navigation.core.MapboxNavigation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a.\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¨\u0006\u0007"}, d2 = {"forwardMapboxNavigation", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "attach", "Lkotlin/Function1;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "", "detach", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "ForwardMapboxNavigation")
public final class ForwardMapboxNavigation {
    @NotNull
    public static final MapboxNavigationObserver forwardMapboxNavigation(@NotNull final Function1<? super MapboxNavigation, Unit> attach, @NotNull final Function1<? super MapboxNavigation, Unit> detach) {
        Intrinsics.j(attach, "attach");
        Intrinsics.j(detach, "detach");
        return new MapboxNavigationObserver() { // from class: com.mapbox.navigation.core.lifecycle.ForwardMapboxNavigation.forwardMapboxNavigation.1
            @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
            public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
                Intrinsics.j(mapboxNavigation, "mapboxNavigation");
                attach.invoke(mapboxNavigation);
            }

            @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
            public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
                Intrinsics.j(mapboxNavigation, "mapboxNavigation");
                detach.invoke(mapboxNavigation);
            }
        };
    }
}
