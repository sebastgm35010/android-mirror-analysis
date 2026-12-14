package com.mapbox.maps.renderer;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.ContextMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u000f\b\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0014H\u0016J \u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0014H\u0016R\u0014\u0010\r\u001a\u00020\u000eX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxTextureViewRenderer;", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "Landroid/view/TextureView$SurfaceTextureListener;", "textureView", "Landroid/view/TextureView;", "antialiasingSampleCount", "", "contextMode", "Lcom/mapbox/maps/ContextMode;", "(Landroid/view/TextureView;ILcom/mapbox/maps/ContextMode;)V", "renderThread", "Lcom/mapbox/maps/renderer/MapboxRenderThread;", "(Lcom/mapbox/maps/renderer/MapboxRenderThread;)V", "widgetRenderer", "Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "getWidgetRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "onSurfaceTextureAvailable", "", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "width", "height", "onSurfaceTextureDestroyed", "", "surface", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxTextureViewRenderer extends MapboxRenderer implements TextureView.SurfaceTextureListener {

    @NotNull
    private final MapboxWidgetRenderer widgetRenderer;

    public MapboxTextureViewRenderer(@NotNull TextureView textureView, int i7, @NotNull ContextMode contextMode) {
        Intrinsics.j(textureView, "textureView");
        Intrinsics.j(contextMode, "contextMode");
        MapboxWidgetRenderer mapboxWidgetRenderer = new MapboxWidgetRenderer(i7);
        this.widgetRenderer = mapboxWidgetRenderer;
        setRenderThread$sdk_publicRelease(new MapboxRenderThread(this, mapboxWidgetRenderer, true, i7, contextMode));
        textureView.setOpaque(false);
        textureView.setSurfaceTextureListener(this);
    }

    @Override // com.mapbox.maps.renderer.MapboxRenderer
    @NotNull
    /* JADX INFO: renamed from: getWidgetRenderer$sdk_publicRelease, reason: from getter */
    public MapboxWidgetRenderer getWidgetRenderer() {
        return this.widgetRenderer;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@NotNull SurfaceTexture surfaceTexture, int width, int height) {
        Intrinsics.j(surfaceTexture, "surfaceTexture");
        getRenderThread$sdk_publicRelease().onSurfaceCreated(new Surface(surfaceTexture), width, height);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@NotNull SurfaceTexture surface) {
        Intrinsics.j(surface, "surface");
        getRenderThread$sdk_publicRelease().onSurfaceDestroyed();
        surface.release();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@NotNull SurfaceTexture surface, int width, int height) {
        Intrinsics.j(surface, "surface");
        getRenderThread$sdk_publicRelease().onSurfaceSizeChanged(width, height);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@NotNull SurfaceTexture surface) {
        Intrinsics.j(surface, "surface");
    }

    @VisibleForTesting(otherwise = 2)
    public MapboxTextureViewRenderer(@NotNull MapboxRenderThread renderThread) {
        Intrinsics.j(renderThread, "renderThread");
        this.widgetRenderer = new MapboxWidgetRenderer(1);
        setRenderThread$sdk_publicRelease(renderThread);
    }
}
