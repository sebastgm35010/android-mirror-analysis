package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.common.TileStore;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "", "()V", "cancel", "", "requestId", "", "load", "tileStore", "Lcom/mapbox/common/TileStore;", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "callback", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadCallback;", "registerObserver", "observer", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadObserver;", "unregisterObserver", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ResourceLoader {
    public abstract void cancel(long requestId);

    public abstract long load(@NotNull TileStore tileStore, @NotNull ResourceLoadRequest request, @NotNull ResourceLoadCallback callback);

    public abstract long load(@NotNull ResourceLoadRequest request, @NotNull ResourceLoadCallback callback);

    public abstract void registerObserver(@NotNull ResourceLoadObserver observer);

    public abstract void unregisterObserver(@NotNull ResourceLoadObserver observer);
}
