package com.mapbox.navigation.core.navigator;

import com.mapbox.navigation.core.RoadGraphDataUpdateCallback;
import com.mapbox.navigator.CacheHandleInterface;
import com.mapbox.navigator.RoadGraphUpdateAvailabilityCallback;
import com.mapbox.navigator.RoadGraphVersionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/core/navigator/CacheHandleWrapper;", "", "()V", "requestRoadGraphDataUpdate", "", "cache", "Lcom/mapbox/navigator/CacheHandleInterface;", "callback", "Lcom/mapbox/navigation/core/RoadGraphDataUpdateCallback;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CacheHandleWrapper {

    @NotNull
    public static final CacheHandleWrapper INSTANCE = new CacheHandleWrapper();

    private CacheHandleWrapper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestRoadGraphDataUpdate$lambda-1, reason: not valid java name */
    public static final void m2016requestRoadGraphDataUpdate$lambda1(RoadGraphDataUpdateCallback callback, boolean z6, RoadGraphVersionInfo roadGraphVersionInfo) {
        com.mapbox.navigation.core.RoadGraphVersionInfo roadGraphVersionInfo2;
        Intrinsics.j(callback, "$callback");
        if (roadGraphVersionInfo == null) {
            roadGraphVersionInfo2 = null;
        } else {
            String dataset = roadGraphVersionInfo.getDataset();
            Intrinsics.i(dataset, "it.dataset");
            String version = roadGraphVersionInfo.getVersion();
            Intrinsics.i(version, "it.version");
            roadGraphVersionInfo2 = new com.mapbox.navigation.core.RoadGraphVersionInfo(dataset, version);
        }
        callback.onRoadGraphDataUpdateInfoAvailable(z6, roadGraphVersionInfo2);
    }

    public final void requestRoadGraphDataUpdate(@NotNull CacheHandleInterface cache, @NotNull final RoadGraphDataUpdateCallback callback) {
        Intrinsics.j(cache, "cache");
        Intrinsics.j(callback, "callback");
        cache.isRoadGraphDataUpdateAvailable(new RoadGraphUpdateAvailabilityCallback() { // from class: com.mapbox.navigation.core.navigator.a
            @Override // com.mapbox.navigator.RoadGraphUpdateAvailabilityCallback
            public final void run(boolean z6, RoadGraphVersionInfo roadGraphVersionInfo) {
                CacheHandleWrapper.m2016requestRoadGraphDataUpdate$lambda1(callback, z6, roadGraphVersionInfo);
            }
        });
    }
}
