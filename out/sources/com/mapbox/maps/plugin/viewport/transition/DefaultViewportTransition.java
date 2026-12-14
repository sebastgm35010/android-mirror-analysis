package com.mapbox.maps.plugin.viewport.transition;

import com.mapbox.maps.plugin.viewport.data.DefaultViewportTransitionOptions;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/plugin/viewport/transition/DefaultViewportTransition;", "Lcom/mapbox/maps/plugin/viewport/transition/ViewportTransition;", "options", "Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;", "getOptions", "()Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;", "setOptions", "(Lcom/mapbox/maps/plugin/viewport/data/DefaultViewportTransitionOptions;)V", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface DefaultViewportTransition extends ViewportTransition {
    @NotNull
    DefaultViewportTransitionOptions getOptions();

    void setOptions(@NotNull DefaultViewportTransitionOptions defaultViewportTransitionOptions);
}
