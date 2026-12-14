package com.mapbox.navigation.ui.maps.internal.offline;

import com.mapbox.maps.OfflineManager;
import com.mapbox.maps.OfflineManagerInterface;
import com.mapbox.maps.ResourceOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/offline/OfflineManagerProvider;", "", "()V", "provideOfflineManager", "Lcom/mapbox/maps/OfflineManagerInterface;", "resourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OfflineManagerProvider {

    @NotNull
    public static final OfflineManagerProvider INSTANCE = new OfflineManagerProvider();

    private OfflineManagerProvider() {
    }

    @NotNull
    public final OfflineManagerInterface provideOfflineManager(@NotNull ResourceOptions resourceOptions) {
        Intrinsics.j(resourceOptions, "resourceOptions");
        return new OfflineManager(resourceOptions);
    }
}
