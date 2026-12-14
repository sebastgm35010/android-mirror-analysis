package com.mapbox.navigation.copilot.internal;

import com.mapbox.navigation.copilot.MapboxCopilot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0007"}, d2 = {"registerPushStatusObserver", "", "Lcom/mapbox/navigation/copilot/MapboxCopilot;", "pushStatusObserver", "Lcom/mapbox/navigation/copilot/internal/PushStatusObserver;", "unregisterAllPushStatusObservers", "unregisterPushStatusObserver", "libnavigation-copilot_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxCopilotExtensionsKt {
    public static final void registerPushStatusObserver(@NotNull MapboxCopilot mapboxCopilot, @NotNull PushStatusObserver pushStatusObserver) {
        Intrinsics.j(mapboxCopilot, "<this>");
        Intrinsics.j(pushStatusObserver, "pushStatusObserver");
        mapboxCopilot.getPushStatusObservers$libnavigation_copilot_release().add(pushStatusObserver);
    }

    public static final void unregisterAllPushStatusObservers(@NotNull MapboxCopilot mapboxCopilot) {
        Intrinsics.j(mapboxCopilot, "<this>");
        mapboxCopilot.getPushStatusObservers$libnavigation_copilot_release().clear();
    }

    public static final void unregisterPushStatusObserver(@NotNull MapboxCopilot mapboxCopilot, @NotNull PushStatusObserver pushStatusObserver) {
        Intrinsics.j(mapboxCopilot, "<this>");
        Intrinsics.j(pushStatusObserver, "pushStatusObserver");
        mapboxCopilot.getPushStatusObservers$libnavigation_copilot_release().remove(pushStatusObserver);
    }
}
