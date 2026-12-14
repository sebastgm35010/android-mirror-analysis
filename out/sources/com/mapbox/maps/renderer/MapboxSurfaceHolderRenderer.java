package com.mapbox.maps.renderer;

import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.ContextMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u000f\b\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ(\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¨\u0006\u0015"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxSurfaceHolderRenderer;", "Lcom/mapbox/maps/renderer/MapboxSurfaceRenderer;", "Landroid/view/SurfaceHolder$Callback;", "surfaceHolder", "Landroid/view/SurfaceHolder;", "antialiasingSampleCount", "", "contextMode", "Lcom/mapbox/maps/ContextMode;", "(Landroid/view/SurfaceHolder;ILcom/mapbox/maps/ContextMode;)V", "renderThread", "Lcom/mapbox/maps/renderer/MapboxRenderThread;", "(Lcom/mapbox/maps/renderer/MapboxRenderThread;)V", "surfaceChanged", "", "holder", "format", "width", "height", "surfaceCreated", "surfaceDestroyed", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSurfaceHolderRenderer extends MapboxSurfaceRenderer implements SurfaceHolder.Callback {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxSurfaceHolderRenderer(@NotNull SurfaceHolder surfaceHolder, int i7, @NotNull ContextMode contextMode) {
        super(i7, contextMode);
        Intrinsics.j(surfaceHolder, "surfaceHolder");
        Intrinsics.j(contextMode, "contextMode");
        surfaceHolder.addCallback(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@NotNull SurfaceHolder holder, int format, int width, int height) {
        Intrinsics.j(holder, "holder");
        Surface surface = holder.getSurface();
        Intrinsics.i(surface, "holder.surface");
        super.surfaceChanged(surface, width, height);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@NotNull SurfaceHolder holder) {
        Intrinsics.j(holder, "holder");
        super.surfaceCreated();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@NotNull SurfaceHolder holder) {
        Intrinsics.j(holder, "holder");
        super.surfaceDestroyed();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting(otherwise = 2)
    public MapboxSurfaceHolderRenderer(@NotNull MapboxRenderThread renderThread) {
        super(renderThread);
        Intrinsics.j(renderThread, "renderThread");
    }
}
