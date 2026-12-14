package com.mapbox.maps.renderer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.Event;
import com.mapbox.maps.MapClient;
import com.mapbox.maps.MapEvents;
import com.mapbox.maps.MapInterface;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.Observer;
import com.mapbox.maps.Size;
import com.mapbox.maps.Task;
import com.mapbox.maps.extension.observable.ObservableExtensionKt;
import com.mapbox.maps.extension.observable.model.RenderMode;
import com.mapbox.maps.renderer.gl.PixelReader;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\f\b \u0018\u0000 I2\u00020\u0001:\u0001IB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010.\u001a\u00020/H\u0007J\b\u00100\u001a\u00020/H\u0007J\b\u00101\u001a\u00020/H\u0007J\b\u00102\u001a\u00020/H\u0007J\b\u00103\u001a\u00020/H\u0007J\u0018\u00104\u001a\u00020/2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004H\u0007J\u0012\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u00020#H\u0003J\u0010\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020:H\u0007J\u0010\u0010;\u001a\u00020/2\u0006\u00109\u001a\u00020:H\u0007J\b\u0010<\u001a\u00020/H\u0007J\b\u0010=\u001a\u00020/H\u0017J\u0010\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020@H\u0017J\u0010\u0010A\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010B\u001a\u00020/2\u0006\u0010C\u001a\u00020\u0004H\u0007J\u0010\u0010D\u001a\u00020/2\u0006\u0010E\u001a\u00020FH\u0007J\n\u0010G\u001a\u0004\u0018\u000106H\u0007J\u0010\u0010G\u001a\u00020/2\u0006\u0010E\u001a\u00020HH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR&\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0002\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R&\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020#8A@AX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0012\u0010)\u001a\u00020*X \u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxRenderer;", "Lcom/mapbox/maps/MapClient;", "()V", "height", "", "map", "Lcom/mapbox/maps/MapInterface;", "getMap$sdk_publicRelease", "()Lcom/mapbox/maps/MapInterface;", "setMap$sdk_publicRelease", "(Lcom/mapbox/maps/MapInterface;)V", "observer", "com/mapbox/maps/renderer/MapboxRenderer$observer$1", "Lcom/mapbox/maps/renderer/MapboxRenderer$observer$1;", "pixelReader", "Lcom/mapbox/maps/renderer/gl/PixelReader;", "getPixelReader$sdk_publicRelease$annotations", "getPixelReader$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/gl/PixelReader;", "setPixelReader$sdk_publicRelease", "(Lcom/mapbox/maps/renderer/gl/PixelReader;)V", "readyForSnapshot", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getReadyForSnapshot$sdk_publicRelease$annotations", "getReadyForSnapshot$sdk_publicRelease", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setReadyForSnapshot$sdk_publicRelease", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "renderThread", "Lcom/mapbox/maps/renderer/MapboxRenderThread;", "getRenderThread$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/MapboxRenderThread;", "setRenderThread$sdk_publicRelease", "(Lcom/mapbox/maps/renderer/MapboxRenderThread;)V", "<set-?>", "", "snapshotLegacyModeEnabled", "getSnapshotLegacyModeEnabled$sdk_publicRelease", "()Z", "setSnapshotLegacyModeEnabled$sdk_publicRelease", "(Z)V", "widgetRenderer", "Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "getWidgetRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "width", "createRenderer", "", "destroyRenderer", "onDestroy", "onStart", "onStop", "onSurfaceChanged", "performSnapshot", "Landroid/graphics/Bitmap;", "legacyMode", "queueNonRenderEvent", "runnable", "Ljava/lang/Runnable;", "queueRenderEvent", "render", "scheduleRepaint", "scheduleTask", "task", "Lcom/mapbox/maps/Task;", "setMap", "setMaximumFps", "fps", "setOnFpsChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "snapshot", "Lcom/mapbox/maps/MapView$OnSnapshotReady;", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class MapboxRenderer implements MapClient {

    @NotNull
    private static final String TAG = "Mbgl-Renderer";
    private int height;

    @Nullable
    private MapInterface map;

    @Nullable
    private PixelReader pixelReader;
    public MapboxRenderThread renderThread;
    private boolean snapshotLegacyModeEnabled;
    private int width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final RenderEvent repaintRenderEvent = new RenderEvent(null, true, EventType.DEFAULT);

    @NotNull
    private AtomicBoolean readyForSnapshot = new AtomicBoolean(false);

    @NotNull
    private final MapboxRenderer$observer$1 observer = new Observer() { // from class: com.mapbox.maps.renderer.MapboxRenderer$observer$1
        @Override // com.mapbox.maps.Observer
        public void notify(@NotNull Event event) {
            Intrinsics.j(event, "event");
            if (Intrinsics.e(event.getType(), MapEvents.RENDER_FRAME_FINISHED) && ObservableExtensionKt.getRenderFrameFinishedEventData(event).getRenderMode() == RenderMode.FULL) {
                this.this$0.getReadyForSnapshot().set(true);
                MapInterface map = this.this$0.getMap();
                if (map == null) {
                    return;
                }
                map.unsubscribe(this);
            }
        }
    };

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u00020\u00068\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxRenderer$Companion;", "", "()V", "TAG", "", "repaintRenderEvent", "Lcom/mapbox/maps/renderer/RenderEvent;", "getRepaintRenderEvent$sdk_publicRelease$annotations", "getRepaintRenderEvent$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/RenderEvent;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void getRepaintRenderEvent$sdk_publicRelease$annotations() {
        }

        @NotNull
        public final RenderEvent getRepaintRenderEvent$sdk_publicRelease() {
            return MapboxRenderer.repaintRenderEvent;
        }

        private Companion() {
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getPixelReader$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getReadyForSnapshot$sdk_publicRelease$annotations() {
    }

    @WorkerThread
    private final Bitmap performSnapshot(boolean legacyMode) {
        PixelReader pixelReader;
        PixelReader pixelReader2;
        if (this.width == 0 && this.height == 0) {
            MapboxLogger.logE(TAG, "Could not take map snapshot because map is not ready yet.");
            return null;
        }
        PixelReader pixelReader3 = this.pixelReader;
        if (pixelReader3 == null || pixelReader3 == null || pixelReader3.getWidth() != this.width || (pixelReader = this.pixelReader) == null || pixelReader.getHeight() != this.height || (pixelReader2 = this.pixelReader) == null || pixelReader2.getLegacyMode() != legacyMode) {
            PixelReader pixelReader4 = this.pixelReader;
            if (pixelReader4 != null) {
                pixelReader4.release();
            }
            this.pixelReader = new PixelReader(this.width, this.height, legacyMode);
        }
        PixelReader pixelReader5 = this.pixelReader;
        Intrinsics.g(pixelReader5);
        try {
            ByteBuffer pixels = pixelReader5.readPixels();
            pixels.rewind();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.copyPixelsFromBuffer(pixels);
            int i7 = this.width;
            float f7 = i7 / 2.0f;
            int i8 = this.height;
            float f8 = i8 / 2.0f;
            try {
                Matrix matrix = new Matrix();
                matrix.postScale(1.0f, -1.0f, f7, f8);
                Unit unit = Unit.f48771a;
                return Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i7, i8, matrix, true);
            } finally {
                bitmapCreateBitmap.recycle();
            }
        } catch (Throwable th) {
            MapboxLogger.logW(TAG, "Exception " + ((Object) th.getLocalizedMessage()) + " happened when reading pixels");
            if (pixelReader5.getLegacyMode()) {
                return null;
            }
            MapboxLogger.logW(TAG, "Re-creating PixelReader with no PBO support and making snapshot again");
            pixelReader5.release();
            this.pixelReader = new PixelReader(pixelReader5.getWidth(), pixelReader5.getHeight(), true);
            return performSnapshot(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: scheduleTask$lambda-0, reason: not valid java name */
    public static final void m1962scheduleTask$lambda0(Task task) {
        Intrinsics.j(task, "$task");
        task.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-3$lambda-2, reason: not valid java name */
    public static final void m1963snapshot$lambda3$lambda2(ReentrantLock lock, Ref.ObjectRef snapshot, MapboxRenderer this$0, boolean z6, Condition condition) {
        Intrinsics.j(lock, "$lock");
        Intrinsics.j(snapshot, "$snapshot");
        Intrinsics.j(this$0, "this$0");
        lock.lock();
        try {
            snapshot.f49119b = this$0.performSnapshot(z6);
            condition.signal();
            Unit unit = Unit.f48771a;
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: snapshot$lambda-4, reason: not valid java name */
    public static final void m1964snapshot$lambda4(MapView.OnSnapshotReady listener, MapboxRenderer this$0, boolean z6) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.j(this$0, "this$0");
        listener.onSnapshotReady(this$0.performSnapshot(z6));
    }

    @WorkerThread
    public final void createRenderer() {
        MapInterface mapInterface = this.map;
        if (mapInterface == null) {
            return;
        }
        mapInterface.createRenderer();
    }

    @WorkerThread
    public final void destroyRenderer() {
        MapInterface mapInterface = this.map;
        if (mapInterface != null) {
            mapInterface.destroyRenderer();
        }
        PixelReader pixelReader = this.pixelReader;
        if (pixelReader != null) {
            pixelReader.release();
        }
        this.pixelReader = null;
    }

    @Nullable
    /* JADX INFO: renamed from: getMap$sdk_publicRelease, reason: from getter */
    public final MapInterface getMap() {
        return this.map;
    }

    @Nullable
    /* JADX INFO: renamed from: getPixelReader$sdk_publicRelease, reason: from getter */
    public final PixelReader getPixelReader() {
        return this.pixelReader;
    }

    @NotNull
    /* JADX INFO: renamed from: getReadyForSnapshot$sdk_publicRelease, reason: from getter */
    public final AtomicBoolean getReadyForSnapshot() {
        return this.readyForSnapshot;
    }

    @NotNull
    public final MapboxRenderThread getRenderThread$sdk_publicRelease() {
        MapboxRenderThread mapboxRenderThread = this.renderThread;
        if (mapboxRenderThread != null) {
            return mapboxRenderThread;
        }
        Intrinsics.B("renderThread");
        return null;
    }

    @MainThread
    /* JADX INFO: renamed from: getSnapshotLegacyModeEnabled$sdk_publicRelease, reason: from getter */
    public final boolean getSnapshotLegacyModeEnabled() {
        return this.snapshotLegacyModeEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: getWidgetRenderer$sdk_publicRelease */
    public abstract MapboxWidgetRenderer getWidgetRenderer();

    @UiThread
    public final void onDestroy() {
        getWidgetRenderer().cleanUpAllWidgets();
        getRenderThread$sdk_publicRelease().destroy$sdk_publicRelease();
        getRenderThread$sdk_publicRelease().setFpsChangedListener$sdk_publicRelease(null);
    }

    @UiThread
    public final void onStart() {
        getRenderThread$sdk_publicRelease().resume();
        MapInterface mapInterface = this.map;
        if (mapInterface == null) {
            return;
        }
        mapInterface.subscribe(this.observer, kotlin.collections.e.e(MapEvents.RENDER_FRAME_FINISHED));
    }

    @UiThread
    public final void onStop() {
        getRenderThread$sdk_publicRelease().pause();
        MapInterface mapInterface = this.map;
        if (mapInterface != null) {
            mapInterface.unsubscribe(this.observer);
        }
        this.readyForSnapshot.set(false);
    }

    @WorkerThread
    public final void onSurfaceChanged(int width, int height) {
        if (width == this.width && height == this.height) {
            return;
        }
        this.width = width;
        this.height = height;
        GLES20.glViewport(0, 0, width, height);
        MapInterface mapInterface = this.map;
        if (mapInterface == null) {
            return;
        }
        mapInterface.setSize(new Size(width, height));
    }

    @AnyThread
    public final void queueNonRenderEvent(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        getRenderThread$sdk_publicRelease().queueRenderEvent(new RenderEvent(runnable, false, EventType.DEFAULT));
    }

    @AnyThread
    public final void queueRenderEvent(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "runnable");
        getRenderThread$sdk_publicRelease().queueRenderEvent(new RenderEvent(runnable, true, EventType.DEFAULT));
    }

    @WorkerThread
    public final void render() {
        MapInterface mapInterface = this.map;
        if (mapInterface == null) {
            return;
        }
        mapInterface.render();
    }

    @Override // com.mapbox.maps.MapClient
    @AnyThread
    public void scheduleRepaint() {
        getRenderThread$sdk_publicRelease().queueRenderEvent(repaintRenderEvent);
    }

    @Override // com.mapbox.maps.MapClient
    @AnyThread
    public void scheduleTask(@NotNull final Task task) {
        Intrinsics.j(task, "task");
        getRenderThread$sdk_publicRelease().queueRenderEvent(new RenderEvent(new Runnable() { // from class: com.mapbox.maps.renderer.c
            @Override // java.lang.Runnable
            public final void run() {
                MapboxRenderer.m1962scheduleTask$lambda0(task);
            }
        }, false, getRenderThread$sdk_publicRelease().getRenderDestroyCallChain() ? EventType.DESTROY_RENDERER : EventType.DEFAULT));
    }

    @AnyThread
    public final synchronized void setMap(@NotNull MapInterface map) {
        Intrinsics.j(map, "map");
        this.map = map;
    }

    public final void setMap$sdk_publicRelease(@Nullable MapInterface mapInterface) {
        this.map = mapInterface;
    }

    @AnyThread
    public final void setMaximumFps(int fps) {
        if (fps > 0) {
            getRenderThread$sdk_publicRelease().setUserRefreshRate(fps);
            return;
        }
        MapboxLogger.logE(TAG, "Maximum FPS could not be <= 0, ignoring " + fps + " value.");
    }

    @AnyThread
    public final synchronized void setOnFpsChangedListener(@NotNull OnFpsChangedListener listener) {
        Intrinsics.j(listener, "listener");
        getRenderThread$sdk_publicRelease().setFpsChangedListener$sdk_publicRelease(listener);
    }

    public final void setPixelReader$sdk_publicRelease(@Nullable PixelReader pixelReader) {
        this.pixelReader = pixelReader;
    }

    public final void setReadyForSnapshot$sdk_publicRelease(@NotNull AtomicBoolean atomicBoolean) {
        Intrinsics.j(atomicBoolean, "<set-?>");
        this.readyForSnapshot = atomicBoolean;
    }

    public final void setRenderThread$sdk_publicRelease(@NotNull MapboxRenderThread mapboxRenderThread) {
        Intrinsics.j(mapboxRenderThread, "<set-?>");
        this.renderThread = mapboxRenderThread;
    }

    @MainThread
    public final void setSnapshotLegacyModeEnabled$sdk_publicRelease(boolean z6) {
        this.snapshotLegacyModeEnabled = z6;
    }

    @WorkerThread
    @Nullable
    public final Bitmap snapshot() {
        if (!this.readyForSnapshot.get()) {
            MapboxLogger.logE(TAG, "Could not take map snapshot because map is not ready yet.");
            return null;
        }
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        final boolean z6 = this.snapshotLegacyModeEnabled;
        reentrantLock.lock();
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            getRenderThread$sdk_publicRelease().queueRenderEvent(new RenderEvent(new Runnable() { // from class: com.mapbox.maps.renderer.b
                @Override // java.lang.Runnable
                public final void run() {
                    MapboxRenderer.m1963snapshot$lambda3$lambda2(reentrantLock, objectRef, this, z6, conditionNewCondition);
                }
            }, true, EventType.DEFAULT));
            conditionNewCondition.await(1L, TimeUnit.SECONDS);
            return (Bitmap) objectRef.f49119b;
        } finally {
            reentrantLock.unlock();
        }
    }

    @AnyThread
    public final void snapshot(@NotNull final MapView.OnSnapshotReady listener) {
        Intrinsics.j(listener, "listener");
        if (!this.readyForSnapshot.get()) {
            MapboxLogger.logE(TAG, "Could not take map snapshot because map is not ready yet.");
            listener.onSnapshotReady(null);
        }
        final boolean z6 = this.snapshotLegacyModeEnabled;
        getRenderThread$sdk_publicRelease().queueRenderEvent(new RenderEvent(new Runnable() { // from class: com.mapbox.maps.renderer.d
            @Override // java.lang.Runnable
            public final void run() {
                MapboxRenderer.m1964snapshot$lambda4(listener, this, z6);
            }
        }, true, EventType.DEFAULT));
    }
}
