package com.mapbox.maps;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H&J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u001a\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\fH&J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH'J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0011H&J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020 H&¨\u0006!"}, d2 = {"Lcom/mapbox/maps/MapControllable;", "Lcom/mapbox/maps/MapboxLifecycleObserver;", "addRendererSetupErrorListener", "", "rendererSetupErrorListener", "Lcom/mapbox/maps/renderer/RendererSetupErrorListener;", "addWidget", "widget", "Lcom/mapbox/maps/renderer/widget/Widget;", "getMapboxMap", "Lcom/mapbox/maps/MapboxMap;", "onGenericMotionEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onSizeChanged", "w", "", bc.aM, "onTouchEvent", "queueEvent", "Ljava/lang/Runnable;", "needRender", "removeRendererSetupErrorListener", "removeWidget", "setMaximumFps", "fps", "setOnFpsChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "snapshot", "Landroid/graphics/Bitmap;", "Lcom/mapbox/maps/MapView$OnSnapshotReady;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapControllable extends MapboxLifecycleObserver {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void queueEvent$default(MapControllable mapControllable, Runnable runnable, boolean z6, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: queueEvent");
            }
            if ((i7 & 2) != 0) {
                z6 = true;
            }
            mapControllable.queueEvent(runnable, z6);
        }
    }

    void addRendererSetupErrorListener(@NotNull RendererSetupErrorListener rendererSetupErrorListener);

    @MapboxExperimental
    void addWidget(@NotNull Widget widget);

    @NotNull
    MapboxMap getMapboxMap();

    boolean onGenericMotionEvent(@NotNull MotionEvent event);

    void onSizeChanged(int w6, int h7);

    boolean onTouchEvent(@NotNull MotionEvent event);

    void queueEvent(@NotNull Runnable event, boolean needRender);

    void removeRendererSetupErrorListener(@NotNull RendererSetupErrorListener rendererSetupErrorListener);

    @MapboxExperimental
    boolean removeWidget(@NotNull Widget widget);

    void setMaximumFps(int fps);

    void setOnFpsChangedListener(@NotNull OnFpsChangedListener listener);

    @Nullable
    Bitmap snapshot();

    void snapshot(@NotNull MapView.OnSnapshotReady listener);
}
