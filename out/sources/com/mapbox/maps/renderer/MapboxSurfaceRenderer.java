package com.mapbox.maps.renderer;

import android.view.Surface;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.ContextMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0011\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxSurfaceRenderer;", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "antialiasingSampleCount", "", "contextMode", "Lcom/mapbox/maps/ContextMode;", "(ILcom/mapbox/maps/ContextMode;)V", "renderThread", "Lcom/mapbox/maps/renderer/MapboxRenderThread;", "(Lcom/mapbox/maps/renderer/MapboxRenderThread;)V", "createSurface", "", "widgetRenderer", "Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "getWidgetRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "surfaceChanged", "", "surface", "Landroid/view/Surface;", "width", "height", "surfaceCreated", "surfaceDestroyed", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class MapboxSurfaceRenderer extends MapboxRenderer {
    private boolean createSurface;

    @NotNull
    private final MapboxWidgetRenderer widgetRenderer;

    public MapboxSurfaceRenderer(int i7, @NotNull ContextMode contextMode) {
        Intrinsics.j(contextMode, "contextMode");
        this.widgetRenderer = new MapboxWidgetRenderer(i7);
        setRenderThread$sdk_publicRelease(new MapboxRenderThread(this, getWidgetRenderer(), false, i7, contextMode));
    }

    @Override // com.mapbox.maps.renderer.MapboxRenderer
    @NotNull
    /* JADX INFO: renamed from: getWidgetRenderer$sdk_publicRelease, reason: from getter */
    public MapboxWidgetRenderer getWidgetRenderer() {
        return this.widgetRenderer;
    }

    public final void surfaceChanged(@NotNull Surface surface, int width, int height) {
        Intrinsics.j(surface, "surface");
        if (this.createSurface) {
            getRenderThread$sdk_publicRelease().onSurfaceCreated(surface, width, height);
            this.createSurface = false;
        }
        getRenderThread$sdk_publicRelease().onSurfaceSizeChanged(width, height);
    }

    public final void surfaceCreated() {
        this.createSurface = true;
    }

    public final void surfaceDestroyed() {
        getRenderThread$sdk_publicRelease().onSurfaceDestroyed();
    }

    @VisibleForTesting(otherwise = 2)
    public MapboxSurfaceRenderer(@NotNull MapboxRenderThread renderThread) {
        Intrinsics.j(renderThread, "renderThread");
        this.widgetRenderer = new MapboxWidgetRenderer(1);
        setRenderThread$sdk_publicRelease(renderThread);
    }
}
