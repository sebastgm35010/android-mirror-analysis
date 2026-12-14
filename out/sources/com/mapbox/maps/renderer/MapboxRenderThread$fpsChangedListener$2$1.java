package com.mapbox.maps.renderer;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
final class MapboxRenderThread$fpsChangedListener$2$1 implements Runnable {
    final /* synthetic */ OnFpsChangedListener $new;
    final /* synthetic */ MapboxRenderThread this$0;

    MapboxRenderThread$fpsChangedListener$2$1(MapboxRenderThread mapboxRenderThread, OnFpsChangedListener onFpsChangedListener) {
        this.this$0 = mapboxRenderThread;
        this.$new = onFpsChangedListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.fpsManager.setFpsChangedListener$sdk_publicRelease(this.$new);
    }
}
