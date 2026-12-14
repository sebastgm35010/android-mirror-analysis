package com.mapbox.navigation.core.lifecycle;

import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.core.MapboxNavigation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001aL\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¨\u0006\f"}, d2 = {"requireMapboxNavigation", "Lkotlin/properties/ReadOnlyProperty;", "", "Lcom/mapbox/navigation/core/MapboxNavigation;", "Landroidx/lifecycle/LifecycleOwner;", "onCreatedObserver", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "onStartedObserver", "onResumedObserver", "onInitialize", "Lkotlin/Function0;", "", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "RequireMapboxNavigation")
public final class RequireMapboxNavigation {
    @NotNull
    public static final ReadOnlyProperty<Object, MapboxNavigation> requireMapboxNavigation(@NotNull LifecycleOwner lifecycleOwner, @Nullable MapboxNavigationObserver mapboxNavigationObserver, @Nullable MapboxNavigationObserver mapboxNavigationObserver2, @Nullable MapboxNavigationObserver mapboxNavigationObserver3, @Nullable Function0<Unit> function0) {
        Intrinsics.j(lifecycleOwner, "<this>");
        return new RequireMapboxNavigationDelegate(lifecycleOwner, mapboxNavigationObserver, mapboxNavigationObserver2, mapboxNavigationObserver3, function0);
    }

    public static /* synthetic */ ReadOnlyProperty requireMapboxNavigation$default(LifecycleOwner lifecycleOwner, MapboxNavigationObserver mapboxNavigationObserver, MapboxNavigationObserver mapboxNavigationObserver2, MapboxNavigationObserver mapboxNavigationObserver3, Function0 function0, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            mapboxNavigationObserver = null;
        }
        if ((i7 & 2) != 0) {
            mapboxNavigationObserver2 = null;
        }
        if ((i7 & 4) != 0) {
            mapboxNavigationObserver3 = null;
        }
        if ((i7 & 8) != 0) {
            function0 = null;
        }
        return requireMapboxNavigation(lifecycleOwner, mapboxNavigationObserver, mapboxNavigationObserver2, mapboxNavigationObserver3, function0);
    }
}
