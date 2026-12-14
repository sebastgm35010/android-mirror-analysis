package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadProgress;
import com.mapbox.common.ResourceLoadResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadObserver;", "", "onFinish", "", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "result", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "onProgress", "progress", "Lcom/mapbox/common/ResourceLoadProgress;", "onStart", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ResourceLoadObserver {
    void onFinish(@NotNull ResourceLoadRequest request, @NotNull Expected<ResourceLoadError, ResourceLoadResult> result);

    void onProgress(@NotNull ResourceLoadRequest request, @NotNull ResourceLoadProgress progress);

    void onStart(@NotNull ResourceLoadRequest request);
}
