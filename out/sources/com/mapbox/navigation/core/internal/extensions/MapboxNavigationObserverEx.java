package com.mapbox.navigation.core.internal.extensions;

import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"navigationListOf", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "elements", "", "([Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;)Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "MapboxNavigationObserverEx")
public final class MapboxNavigationObserverEx {
    @NotNull
    public static final MapboxNavigationObserver navigationListOf(@NotNull MapboxNavigationObserver... elements) {
        Intrinsics.j(elements, "elements");
        MapboxNavigationObserverChain mapboxNavigationObserverChain = new MapboxNavigationObserverChain();
        mapboxNavigationObserverChain.addAll((MapboxNavigationObserver[]) Arrays.copyOf(elements, elements.length));
        return mapboxNavigationObserverChain;
    }
}
