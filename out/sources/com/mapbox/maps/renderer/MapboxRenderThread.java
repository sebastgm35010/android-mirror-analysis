package com.mapbox.maps.renderer;

import android.app.ActivityManager;
import android.opengl.GLES20;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import androidx.annotation.AnyThread;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.ContextMode;
import com.mapbox.maps.MapInterface;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.renderer.egl.EGLCore;
import com.mapbox.maps.renderer.gl.TextureRenderer;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.viewannotation.ViewAnnotationManager;
import com.mapbox.maps.viewannotation.ViewAnnotationUpdateMode;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u0000 \u009d\u00012\u00020\u0001:\u0002\u009d\u0001B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB7\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\u000e\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020nJ\b\u0010o\u001a\u00020\u0007H\u0002J\b\u0010p\u001a\u00020\u0007H\u0002J\b\u0010q\u001a\u00020\u0007H\u0002J\u0010\u0010r\u001a\u00020\u00072\u0006\u0010`\u001a\u00020aH\u0002J\b\u0010s\u001a\u00020lH\u0002J\b\u0010t\u001a\u00020lH\u0002J\r\u0010u\u001a\u00020lH\u0001¢\u0006\u0002\bvJ\u0010\u0010w\u001a\u00020l2\u0006\u0010x\u001a\u00020yH\u0017J\u0016\u0010z\u001a\u00020l2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020D0CH\u0002J\u0010\u0010|\u001a\u00020l2\u0006\u0010x\u001a\u00020yH\u0002J\b\u0010}\u001a\u00020lH\u0002J \u0010~\u001a\u00020l2\u0006\u0010`\u001a\u00020a2\u0006\u0010j\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0007J\b\u0010\u007f\u001a\u00020lH\u0007J\u0019\u0010\u0080\u0001\u001a\u00020l2\u0006\u0010j\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0007J\t\u0010\u0081\u0001\u001a\u00020lH\u0007J\u001d\u0010\u0082\u0001\u001a\u00020l2\u0007\u0010\u0083\u0001\u001a\u00020D2\t\b\u0002\u0010\u0084\u0001\u001a\u00020yH\u0002J\u0014\u0010\u0085\u0001\u001a\u00020l2\t\b\u0002\u0010\u0084\u0001\u001a\u00020yH\u0002J\u0014\u0010\u0086\u0001\u001a\u00020l2\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u0007H\u0002J'\u0010\u0088\u0001\u001a\u00020l2\u0006\u0010`\u001a\u00020a2\u0006\u0010j\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0001¢\u0006\u0003\b\u0089\u0001J\u0012\u0010\u008a\u0001\u001a\u00020l2\u0007\u0010\u0083\u0001\u001a\u00020DH\u0007J\u0014\u0010\u008b\u0001\u001a\u00020l2\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u0007H\u0002J\t\u0010\u008d\u0001\u001a\u00020lH\u0002J\u000f\u0010\u008e\u0001\u001a\u00020\u00072\u0006\u0010m\u001a\u00020nJ\u001c\u0010\u008f\u0001\u001a\u00020l2\u0010\b\u0004\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020l0\u0091\u0001H\u0082\bJ\t\u0010\u0092\u0001\u001a\u00020lH\u0002J\t\u0010\u0093\u0001\u001a\u00020lH\u0007J\u0012\u0010\u0094\u0001\u001a\u00020l2\u0007\u0010\u0095\u0001\u001a\u00020\tH\u0007J\u0012\u0010\u0096\u0001\u001a\u00020\u00072\u0007\u0010\u0087\u0001\u001a\u00020\u0007H\u0002J\u0012\u0010\u0097\u0001\u001a\u00020l2\u0007\u0010\u0098\u0001\u001a\u00020\tH\u0007J\t\u0010\u0099\u0001\u001a\u00020lH\u0002J$\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u009b\u0001\"\u0005\b\u0000\u0010\u009c\u00012\u000f\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u0003H\u009c\u00010\u0091\u0001H\u0002R$\u0010\u0016\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00078\u0000@@X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010\u001a\"\u0004\b'\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R$\u0010*\u001a\u00020+8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R/\u00103\u001a\u0004\u0018\u0001022\b\u00101\u001a\u0004\u0018\u0001028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010=\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b>\u0010\u001cR\u001a\u0010?\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001a\"\u0004\bA\u0010\u001cR\"\u0010B\u001a\b\u0012\u0004\u0012\u00020D0C8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bE\u0010\u0018\u001a\u0004\bF\u0010GR$\u0010H\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bI\u0010\u0018\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u0010\u001cR\u001a\u0010L\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u001a\"\u0004\bN\u0010\u001cR\"\u0010O\u001a\b\u0012\u0004\u0012\u00020D0C8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bP\u0010\u0018\u001a\u0004\bQ\u0010GR\u0014\u0010R\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u000e\u0010U\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010V\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u001aR\u000e\u0010X\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Y\u001a\u0004\u0018\u00010ZX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u000e\u0010_\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010b\u001a\u00020cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u000e\u0010h\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u009e\u0001"}, d2 = {"Lcom/mapbox/maps/renderer/MapboxRenderThread;", "Landroid/view/Choreographer$FrameCallback;", "mapboxRenderer", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "mapboxWidgetRenderer", "Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;", "translucentSurface", "", "antialiasingSampleCount", "", "contextMode", "Lcom/mapbox/maps/ContextMode;", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;ZILcom/mapbox/maps/ContextMode;)V", "handlerThread", "Lcom/mapbox/maps/renderer/RenderHandlerThread;", "eglCore", "Lcom/mapbox/maps/renderer/egl/EGLCore;", "fpsManager", "Lcom/mapbox/maps/renderer/FpsManager;", "widgetTextureRenderer", "Lcom/mapbox/maps/renderer/gl/TextureRenderer;", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/renderer/MapboxWidgetRenderer;Lcom/mapbox/maps/renderer/RenderHandlerThread;Lcom/mapbox/maps/renderer/egl/EGLCore;Lcom/mapbox/maps/renderer/FpsManager;Lcom/mapbox/maps/renderer/gl/TextureRenderer;)V", "awaitingNextVsync", "getAwaitingNextVsync$sdk_publicRelease$annotations", "()V", "getAwaitingNextVsync$sdk_publicRelease", "()Z", "setAwaitingNextVsync$sdk_publicRelease", "(Z)V", "createCondition", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "destroyCondition", "destroyed", "eglContextCreated", EasyDriveProp.VALUE, "eglContextMadeCurrent", "getEglContextMadeCurrent$sdk_publicRelease$annotations", "getEglContextMadeCurrent$sdk_publicRelease", "setEglContextMadeCurrent$sdk_publicRelease", "getEglCore$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/egl/EGLCore;", "eglSurface", "Ljavax/microedition/khronos/egl/EGLSurface;", "getEglSurface$sdk_publicRelease$annotations", "getEglSurface$sdk_publicRelease", "()Ljavax/microedition/khronos/egl/EGLSurface;", "setEglSurface$sdk_publicRelease", "(Ljavax/microedition/khronos/egl/EGLSurface;)V", "<set-?>", "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "fpsChangedListener", "getFpsChangedListener$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "setFpsChangedListener$sdk_publicRelease", "(Lcom/mapbox/maps/renderer/OnFpsChangedListener;)V", "fpsChangedListener$delegate", "Lkotlin/properties/ReadWriteProperty;", "height", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "nativeRenderCreated", "setNativeRenderCreated", "needViewAnnotationSync", "getNeedViewAnnotationSync$sdk_publicRelease", "setNeedViewAnnotationSync$sdk_publicRelease", "nonRenderEventQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/mapbox/maps/renderer/RenderEvent;", "getNonRenderEventQueue$sdk_publicRelease$annotations", "getNonRenderEventQueue$sdk_publicRelease", "()Ljava/util/concurrent/ConcurrentLinkedQueue;", "paused", "getPaused$sdk_publicRelease$annotations", "getPaused$sdk_publicRelease", "setPaused$sdk_publicRelease", "renderDestroyCallChain", "getRenderDestroyCallChain$sdk_publicRelease", "setRenderDestroyCallChain$sdk_publicRelease", "renderEventQueue", "getRenderEventQueue$sdk_publicRelease$annotations", "getRenderEventQueue$sdk_publicRelease", "renderHandlerThread", "getRenderHandlerThread$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/RenderHandlerThread;", "renderNotSupported", "renderThreadPrepared", "getRenderThreadPrepared", "renderThreadPreparedLock", "renderThreadRecorder", "Lcom/mapbox/maps/renderer/RenderThreadRecorder;", "getRenderThreadRecorder$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/RenderThreadRecorder;", "setRenderThreadRecorder$sdk_publicRelease", "(Lcom/mapbox/maps/renderer/RenderThreadRecorder;)V", "sizeChanged", "surface", "Landroid/view/Surface;", "viewAnnotationMode", "Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;", "getViewAnnotationMode$sdk_publicRelease", "()Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;", "setViewAnnotationMode$sdk_publicRelease", "(Lcom/mapbox/maps/viewannotation/ViewAnnotationUpdateMode;)V", "widgetRenderCreated", "widgetRenderer", "width", "addWidget", "", "widget", "Lcom/mapbox/maps/renderer/widget/Widget;", "checkAndroidSurface", "checkEglConfig", "checkEglContextCurrent", "checkEglSurface", "checkSurfaceSizeChanged", "checkWidgetRender", "destroy", "destroy$sdk_publicRelease", "doFrame", "frameTimeNanos", "", "drainQueue", "originalQueue", "draw", "nativeRender", "onSurfaceCreated", "onSurfaceDestroyed", "onSurfaceSizeChanged", "pause", "postNonRenderEvent", "renderEvent", "delayMillis", "postPrepareRenderFrame", "prepareRenderFrame", "creatingSurface", "processAndroidSurface", "processAndroidSurface$sdk_publicRelease", "queueRenderEvent", "releaseAll", "tryRecreate", "releaseEglSurface", "removeWidget", "renderPreparedGuardedRun", V6FeatureType.BLOCK, "Lkotlin/Function0;", "resetGlState", "resume", "setScreenRefreshRate", "refreshRate", "setUpRenderThread", "setUserRefreshRate", "fps", "swapBuffers", "tryInvoke", "", ExifInterface.GPS_DIRECTION_TRUE, "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRenderThread implements Choreographer.FrameCallback {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.f(new MutablePropertyReference1Impl(MapboxRenderThread.class, "fpsChangedListener", "getFpsChangedListener$sdk_publicRelease()Lcom/mapbox/maps/renderer/OnFpsChangedListener;", 0))};
    public static final long RETRY_DELAY_MS = 50;

    @NotNull
    private static final String TAG = "Mbgl-RenderThread";
    private volatile boolean awaitingNextVsync;

    @NotNull
    private final ContextMode contextMode;
    private final Condition createCondition;
    private final Condition destroyCondition;
    private boolean destroyed;
    private boolean eglContextCreated;
    private boolean eglContextMadeCurrent;

    @NotNull
    private final EGLCore eglCore;

    @NotNull
    private EGLSurface eglSurface;

    /* JADX INFO: renamed from: fpsChangedListener$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty fpsChangedListener;

    @NotNull
    private final FpsManager fpsManager;
    private int height;

    @NotNull
    private final ReentrantLock lock;

    @NotNull
    private final MapboxRenderer mapboxRenderer;
    private boolean nativeRenderCreated;
    private boolean needViewAnnotationSync;

    @NotNull
    private final ConcurrentLinkedQueue<RenderEvent> nonRenderEventQueue;
    private volatile boolean paused;
    private boolean renderDestroyCallChain;

    @NotNull
    private final ConcurrentLinkedQueue<RenderEvent> renderEventQueue;

    @NotNull
    private final RenderHandlerThread renderHandlerThread;
    private boolean renderNotSupported;

    @NotNull
    private final ReentrantLock renderThreadPreparedLock;

    @Nullable
    private RenderThreadRecorder renderThreadRecorder;
    private boolean sizeChanged;

    @Nullable
    private Surface surface;
    private final boolean translucentSurface;

    @NotNull
    private volatile ViewAnnotationUpdateMode viewAnnotationMode;
    private boolean widgetRenderCreated;

    @NotNull
    private final MapboxWidgetRenderer widgetRenderer;

    @NotNull
    private final TextureRenderer widgetTextureRenderer;
    private int width;

    public MapboxRenderThread(@NotNull MapboxRenderer mapboxRenderer, @NotNull MapboxWidgetRenderer mapboxWidgetRenderer, boolean z6, int i7, @NotNull ContextMode contextMode) {
        Intrinsics.j(mapboxRenderer, "mapboxRenderer");
        Intrinsics.j(mapboxWidgetRenderer, "mapboxWidgetRenderer");
        Intrinsics.j(contextMode, "contextMode");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.createCondition = reentrantLock.newCondition();
        this.destroyCondition = reentrantLock.newCondition();
        this.renderEventQueue = new ConcurrentLinkedQueue<>();
        this.nonRenderEventQueue = new ConcurrentLinkedQueue<>();
        this.renderThreadPreparedLock = new ReentrantLock();
        Delegates delegates = Delegates.f49167a;
        final Object obj = null;
        this.fpsChangedListener = new ObservableProperty<OnFpsChangedListener>(obj) { // from class: com.mapbox.maps.renderer.MapboxRenderThread$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, OnFpsChangedListener oldValue, OnFpsChangedListener newValue) {
                Intrinsics.j(property, "property");
                OnFpsChangedListener onFpsChangedListener = newValue;
                if (Intrinsics.e(oldValue, onFpsChangedListener)) {
                    return;
                }
                MapboxRenderThread mapboxRenderThread = this;
                MapboxRenderThread.postNonRenderEvent$default(mapboxRenderThread, new RenderEvent(new MapboxRenderThread$fpsChangedListener$2$1(mapboxRenderThread, onFpsChangedListener), false, EventType.DEFAULT), 0L, 2, null);
            }
        };
        this.viewAnnotationMode = ViewAnnotationManager.DEFAULT_UPDATE_MODE;
        this.translucentSurface = z6;
        this.mapboxRenderer = mapboxRenderer;
        this.widgetRenderer = mapboxWidgetRenderer;
        EGLCore eGLCore = new EGLCore(z6, i7, null, 4, null);
        this.eglCore = eGLCore;
        this.eglSurface = eGLCore.getEglNoSurface();
        this.widgetTextureRenderer = new TextureRenderer(0.0f, 1, null);
        this.contextMode = contextMode;
        RenderHandlerThread renderHandlerThread = new RenderHandlerThread();
        this.renderHandlerThread = renderHandlerThread;
        this.fpsManager = new FpsManager(renderHandlerThread.start());
    }

    private final boolean checkAndroidSurface() {
        Surface surface = this.surface;
        if (surface != null && surface.isValid()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("EGL was configured but Android surface.isValid=");
        Surface surface2 = this.surface;
        sb.append(surface2 == null ? null : Boolean.valueOf(surface2.isValid()));
        sb.append(", waiting for a new one...");
        MapboxLogger.logW(TAG, sb.toString());
        postPrepareRenderFrame(50L);
        return false;
    }

    private final boolean checkEglConfig() {
        if (!this.eglContextCreated) {
            if (!this.eglCore.prepareEgl()) {
                MapboxLogger.logE(TAG, "EGL was not configured, please check logs above.");
                this.renderNotSupported = true;
                return false;
            }
            this.eglContextCreated = true;
        }
        return true;
    }

    private final boolean checkEglContextCurrent() {
        if (this.eglCore.makeCurrent(this.eglSurface)) {
            return true;
        }
        MapboxLogger.logW(TAG, "EGL was configured but context could not be made current. Trying again in a moment...");
        postPrepareRenderFrame(50L);
        return false;
    }

    private final boolean checkEglSurface(Surface surface) {
        if (!Intrinsics.e(this.eglSurface, this.eglCore.getEglNoSurface())) {
            return true;
        }
        EGLSurface eGLSurfaceCreateWindowSurface = this.eglCore.createWindowSurface(surface);
        this.eglSurface = eGLSurfaceCreateWindowSurface;
        if (!Intrinsics.e(eGLSurfaceCreateWindowSurface, this.eglCore.getEglNoSurface())) {
            return true;
        }
        MapboxLogger.logW(TAG, "Could not create EGL surface although Android surface was valid, retrying in 50 ms...");
        postPrepareRenderFrame(50L);
        return false;
    }

    private final void checkSurfaceSizeChanged() {
        if (this.sizeChanged) {
            this.mapboxRenderer.onSurfaceChanged(this.width, this.height);
            this.widgetRenderer.onSurfaceChanged(this.width, this.height);
            this.sizeChanged = false;
        }
    }

    private final void checkWidgetRender() {
        if (this.eglContextCreated && !this.widgetRenderCreated && this.widgetRenderer.hasWidgets()) {
            this.widgetRenderer.setSharedContext(this.eglCore.getEglContext());
            this.widgetRenderCreated = true;
        }
    }

    private final void drainQueue(ConcurrentLinkedQueue<RenderEvent> originalQueue) {
        RenderEvent renderEventPoll = originalQueue.poll();
        while (renderEventPoll != null) {
            Runnable runnable = renderEventPoll.getRunnable();
            if (runnable != null) {
                runnable.run();
            }
            renderEventPoll = originalQueue.poll();
        }
    }

    private final void draw(long frameTimeNanos) {
        FpsManager fpsManager = this.fpsManager;
        RenderThreadRecorder renderThreadRecorder = this.renderThreadRecorder;
        if (!fpsManager.preRender(frameTimeNanos, renderThreadRecorder != null && renderThreadRecorder.getRecording())) {
            postPrepareRenderFrame$default(this, 0L, 1, null);
            return;
        }
        if (this.contextMode == ContextMode.SHARED) {
            GLES20.glClear(17664);
        }
        if (this.widgetRenderer.hasWidgets()) {
            if (this.widgetRenderer.getNeedRender()) {
                this.widgetRenderer.renderToFrameBuffer();
                this.eglCore.makeCurrent(this.eglSurface);
            }
            nativeRender();
            resetGlState();
            if (this.widgetRenderer.hasTexture()) {
                this.widgetTextureRenderer.render(this.widgetRenderer.getTexture());
            }
        } else {
            nativeRender();
        }
        drainQueue(this.renderEventQueue);
        this.fpsManager.postRender();
        if (this.needViewAnnotationSync && Intrinsics.e(this.viewAnnotationMode, ViewAnnotationUpdateMode.MAP_SYNCHRONIZED)) {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: com.mapbox.maps.renderer.a
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j7) {
                    MapboxRenderThread.m1950draw$lambda5(this.f45163b, j7);
                }
            });
            GLES20.glFlush();
        } else {
            swapBuffers();
        }
        this.needViewAnnotationSync = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: draw$lambda-5, reason: not valid java name */
    public static final void m1950draw$lambda5(MapboxRenderThread this$0, long j7) {
        Intrinsics.j(this$0, "this$0");
        this$0.swapBuffers();
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getAwaitingNextVsync$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getEglContextMadeCurrent$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getEglSurface$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getNonRenderEventQueue$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getPaused$sdk_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getRenderEventQueue$sdk_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getRenderThreadPrepared() {
        ReentrantLock reentrantLock = this.renderThreadPreparedLock;
        reentrantLock.lock();
        try {
            return getEglContextMadeCurrent() && this.nativeRenderCreated;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void nativeRender() {
        String str;
        try {
            this.mapboxRenderer.render();
        } catch (Error e7) {
            StringBuilder sb = new StringBuilder();
            sb.append((Object) e7.getMessage());
            sb.append(" happened at ");
            sb.append((Object) tryInvoke(new Function0<CameraState>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$nativeRender$errorMessage$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final CameraState invoke() {
                    MapInterface map = this.this$0.mapboxRenderer.getMap();
                    if (map == null) {
                        return null;
                    }
                    return map.getCameraState();
                }
            }));
            sb.append("; GLES20 error code: ");
            sb.append((Object) tryInvoke(new Function0<Integer>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$nativeRender$errorMessage$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Integer invoke() {
                    return Integer.valueOf(GLES20.glGetError());
                }
            }));
            sb.append("; Activity is ");
            if (this.destroyed) {
                str = "destroyed";
            } else {
                str = this.paused ? "paused" : "started";
            }
            sb.append(str);
            sb.append("; Native renderer is created: ");
            sb.append(this.nativeRenderCreated);
            sb.append("; Render thread prepared: ");
            sb.append(getRenderThreadPrepared());
            sb.append("; Android surface isValid: ");
            Surface surface = this.surface;
            sb.append(surface == null ? null : Boolean.valueOf(surface.isValid()));
            sb.append("; Viewport size: w=");
            sb.append(this.width);
            sb.append(", h=");
            sb.append(this.height);
            sb.append("; isGestureInProgress: ");
            sb.append((Object) tryInvoke(new Function0<Boolean>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$nativeRender$errorMessage$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Boolean invoke() {
                    MapInterface map = this.this$0.mapboxRenderer.getMap();
                    if (map == null) {
                        return null;
                    }
                    return Boolean.valueOf(map.isGestureInProgress());
                }
            }));
            sb.append("; isUserAnimationInProgress: ");
            sb.append((Object) tryInvoke(new Function0<Boolean>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$nativeRender$errorMessage$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Boolean invoke() {
                    MapInterface map = this.this$0.mapboxRenderer.getMap();
                    if (map == null) {
                        return null;
                    }
                    return Boolean.valueOf(map.isUserAnimationInProgress());
                }
            }));
            sb.append("; Memory stats: " + ((Object) tryInvoke(new Function0<Map<String, String>>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$nativeRender$errorMessage$5
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Map<String, String> invoke() {
                    Debug.MemoryInfo[] processMemoryInfo;
                    Debug.MemoryInfo memoryInfo;
                    Object systemService = MapboxSDKCommon.INSTANCE.getContext().getSystemService(EasyDriveProp.ACTIVITY);
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if (activityManager == null || (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})) == null || (memoryInfo = (Debug.MemoryInfo) ArraysKt___ArraysKt.K(processMemoryInfo)) == null) {
                        return null;
                    }
                    return memoryInfo.getMemoryStats();
                }
            })) + '.');
            throw new Error(sb.toString(), e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postNonRenderEvent(final RenderEvent renderEvent, long delayMillis) {
        if (this.awaitingNextVsync) {
            this.nonRenderEventQueue.add(renderEvent);
        } else {
            this.renderHandlerThread.postDelayed(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.postNonRenderEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1955invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1955invoke() {
                    if (MapboxRenderThread.this.getRenderThreadPrepared() || renderEvent.getEventType() == EventType.DESTROY_RENDERER) {
                        Runnable runnable = renderEvent.getRunnable();
                        if (runnable == null) {
                            return;
                        }
                        runnable.run();
                        return;
                    }
                    if (MapboxRenderThread.this.getPaused()) {
                        MapboxRenderThread.this.getNonRenderEventQueue$sdk_publicRelease().add(renderEvent);
                    } else {
                        MapboxLogger.logW(MapboxRenderThread.TAG, "Non-render event could not be run, retrying in 50 ms...");
                        MapboxRenderThread.this.postNonRenderEvent(renderEvent, 50L);
                    }
                }
            }, delayMillis, renderEvent.getEventType());
        }
    }

    static /* synthetic */ void postNonRenderEvent$default(MapboxRenderThread mapboxRenderThread, RenderEvent renderEvent, long j7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            j7 = 0;
        }
        mapboxRenderThread.postNonRenderEvent(renderEvent, j7);
    }

    private final void postPrepareRenderFrame(long delayMillis) {
        RenderHandlerThread.postDelayed$default(this.renderHandlerThread, new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.postPrepareRenderFrame.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1956invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1956invoke() {
                MapboxRenderThread.prepareRenderFrame$default(MapboxRenderThread.this, false, 1, null);
            }
        }, delayMillis, null, 4, null);
    }

    static /* synthetic */ void postPrepareRenderFrame$default(MapboxRenderThread mapboxRenderThread, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 0;
        }
        mapboxRenderThread.postPrepareRenderFrame(j7);
    }

    private final void prepareRenderFrame(boolean creatingSurface) {
        if (!this.awaitingNextVsync || creatingSurface) {
            if ((this.renderNotSupported || this.paused) && !creatingSurface) {
                MapboxLogger.logI(TAG, "Skip render frame - NOT creating surface although renderNotSupported (" + this.renderNotSupported + ") || paused (" + this.paused + ')');
                return;
            }
            if ((!creatingSurface && getRenderThreadPrepared()) || setUpRenderThread(creatingSurface)) {
                checkWidgetRender();
                checkSurfaceSizeChanged();
                Choreographer.getInstance().postFrameCallback(this);
                this.awaitingNextVsync = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Skip render frame - render thread NOT prepared although creatingSurface (");
            sb.append(creatingSurface);
            sb.append(") || !renderThreadPrepared (");
            sb.append(!getRenderThreadPrepared());
            sb.append(')');
            MapboxLogger.logI(TAG, sb.toString());
        }
    }

    static /* synthetic */ void prepareRenderFrame$default(MapboxRenderThread mapboxRenderThread, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        mapboxRenderThread.prepareRenderFrame(z6);
    }

    private final void releaseAll(boolean tryRecreate) {
        this.renderDestroyCallChain = true;
        this.mapboxRenderer.destroyRenderer();
        MapboxLogger.logI(TAG, "Native renderer destroyed.");
        this.renderDestroyCallChain = false;
        this.renderEventQueue.clear();
        this.nonRenderEventQueue.clear();
        setNativeRenderCreated(false);
        releaseEglSurface();
        if (this.eglContextCreated) {
            this.eglCore.release();
        }
        this.eglContextCreated = false;
        if (tryRecreate) {
            setUpRenderThread(true);
            return;
        }
        Surface surface = this.surface;
        if (surface == null) {
            return;
        }
        surface.release();
    }

    static /* synthetic */ void releaseAll$default(MapboxRenderThread mapboxRenderThread, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        mapboxRenderThread.releaseAll(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void releaseEglSurface() {
        this.widgetTextureRenderer.release();
        this.eglCore.releaseSurface(this.eglSurface);
        setEglContextMadeCurrent$sdk_publicRelease(false);
        this.eglSurface = this.eglCore.getEglNoSurface();
        this.widgetRenderCreated = false;
        this.widgetRenderer.release();
    }

    private final void renderPreparedGuardedRun(final Function0<Unit> block) {
        if (getRenderThreadPrepared()) {
            block.invoke();
            return;
        }
        Surface surface = this.surface;
        if (surface != null && surface.isValid()) {
            MapboxLogger.logI(TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
            getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.renderPreparedGuardedRun.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1958invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1958invoke() {
                    if (!MapboxRenderThread.this.setUpRenderThread(true)) {
                        MapboxLogger.logI(MapboxRenderThread.TAG, "Setting up render thread failed, check logs above.");
                    } else {
                        block.invoke();
                        MapboxLogger.logI(MapboxRenderThread.TAG, "Setting up render thread was OK, map should render again!");
                    }
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface surface2 = this.surface;
        sb.append(surface2 == null ? null : Boolean.valueOf(surface2.isValid()));
        sb.append("). Waiting for new one.");
        MapboxLogger.logI(TAG, sb.toString());
    }

    private final void resetGlState() {
        GLES20.glEnable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
        GLES20.glBlendFunc(1, 771);
        GLES20.glBlendEquation(com.umeng.commonsdk.internal.a.f46865k);
        GLES20.glDisable(2960);
        GLES20.glDisable(2929);
        GLES20.glUseProgram(0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    private final void setNativeRenderCreated(boolean z6) {
        ReentrantLock reentrantLock = this.renderThreadPreparedLock;
        reentrantLock.lock();
        try {
            this.nativeRenderCreated = z6;
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setUpRenderThread(boolean creatingSurface) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            try {
                MapboxLogger.logI(TAG, "Setting up render thread, flags: creatingSurface=" + creatingSurface + ", nativeRenderCreated=" + this.nativeRenderCreated + ", eglContextMadeCurrent=" + getEglContextMadeCurrent() + ", eglContextCreated=" + this.eglContextCreated + ", paused=" + getPaused());
                boolean zCheckEglConfig = checkEglConfig();
                boolean zCheckAndroidSurface = checkAndroidSurface();
                if (zCheckEglConfig && zCheckAndroidSurface) {
                    if (creatingSurface) {
                        getEglCore().makeNothingCurrent();
                    }
                    Surface surface = this.surface;
                    Intrinsics.g(surface);
                    if (checkEglSurface(surface)) {
                        setEglContextMadeCurrent$sdk_publicRelease(checkEglContextCurrent());
                        if (getEglContextMadeCurrent()) {
                            if (!this.nativeRenderCreated) {
                                setNativeRenderCreated(true);
                                this.mapboxRenderer.createRenderer();
                                MapboxLogger.logI(TAG, "Native renderer created.");
                                this.mapboxRenderer.onSurfaceChanged(this.width, this.height);
                            }
                            this.createCondition.signal();
                            reentrantLock.unlock();
                            return true;
                        }
                    }
                }
                this.createCondition.signal();
                reentrantLock.unlock();
                return false;
            } catch (Throwable th) {
                this.createCondition.signal();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    private final void swapBuffers() {
        int iSwapBuffers = this.eglCore.swapBuffers(this.eglSurface);
        if (iSwapBuffers != 12288) {
            if (iSwapBuffers == 12302) {
                MapboxLogger.logW(TAG, "Context lost. Waiting for re-acquire");
                releaseAll(true);
                return;
            }
            MapboxLogger.logW(TAG, "eglSwapBuffer error: " + iSwapBuffers + ". Waiting for new surface");
            releaseEglSurface();
        }
    }

    private final <T> String tryInvoke(Function0<? extends T> block) {
        try {
            return String.valueOf(block.invoke());
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public final void addWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        this.widgetRenderer.addWidget(widget);
    }

    @UiThread
    public final void destroy$sdk_publicRelease() {
        MapboxLogger.logI(TAG, "destroy");
        this.destroyed = true;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (getRenderHandlerThread().isRunning$sdk_publicRelease()) {
                getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$destroy$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1951invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1951invoke() {
                        ReentrantLock reentrantLock2 = this.this$0.lock;
                        MapboxRenderThread mapboxRenderThread = this.this$0;
                        reentrantLock2.lock();
                        try {
                            if (mapboxRenderThread.nativeRenderCreated) {
                                MapboxRenderThread.releaseAll$default(mapboxRenderThread, false, 1, null);
                            }
                            mapboxRenderThread.getRenderHandlerThread().clearDefaultMessages();
                            mapboxRenderThread.fpsManager.destroy();
                            mapboxRenderThread.getEglCore().clearRendererStateListeners$sdk_publicRelease();
                            mapboxRenderThread.destroyCondition.signal();
                            Unit unit = Unit.f48771a;
                        } finally {
                            reentrantLock2.unlock();
                        }
                    }
                });
                MapboxLogger.logI(TAG, "destroy: waiting until all resources will be cleaned up...");
                this.destroyCondition.await();
                MapboxLogger.logI(TAG, "destroy: all resources were cleaned up.");
            }
            Unit unit = Unit.f48771a;
            reentrantLock.unlock();
            this.renderHandlerThread.stop();
            this.mapboxRenderer.setMap$sdk_publicRelease(null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    @WorkerThread
    public void doFrame(long frameTimeNanos) {
        RenderThreadRecorder renderThreadRecorder;
        RenderThreadRecorder renderThreadRecorder2 = this.renderThreadRecorder;
        long jElapsedRealtimeNanos = (renderThreadRecorder2 != null && renderThreadRecorder2.getRecording()) ? SystemClock.elapsedRealtimeNanos() : 0L;
        if (getRenderThreadPrepared() && !this.paused) {
            draw(frameTimeNanos);
        }
        this.awaitingNextVsync = false;
        drainQueue(this.nonRenderEventQueue);
        RenderThreadRecorder renderThreadRecorder3 = this.renderThreadRecorder;
        long jElapsedRealtimeNanos2 = (renderThreadRecorder3 != null && renderThreadRecorder3.getRecording()) ? SystemClock.elapsedRealtimeNanos() : 0L;
        if (jElapsedRealtimeNanos == 0 || jElapsedRealtimeNanos2 == 0 || (renderThreadRecorder = this.renderThreadRecorder) == null) {
            return;
        }
        renderThreadRecorder.addFrameStats$sdk_publicRelease((jElapsedRealtimeNanos2 - jElapsedRealtimeNanos) / 1000000.0d, this.fpsManager.getSkippedNow());
    }

    /* JADX INFO: renamed from: getAwaitingNextVsync$sdk_publicRelease, reason: from getter */
    public final boolean getAwaitingNextVsync() {
        return this.awaitingNextVsync;
    }

    /* JADX INFO: renamed from: getEglContextMadeCurrent$sdk_publicRelease, reason: from getter */
    public final boolean getEglContextMadeCurrent() {
        return this.eglContextMadeCurrent;
    }

    @NotNull
    /* JADX INFO: renamed from: getEglCore$sdk_publicRelease, reason: from getter */
    public final EGLCore getEglCore() {
        return this.eglCore;
    }

    @NotNull
    /* JADX INFO: renamed from: getEglSurface$sdk_publicRelease, reason: from getter */
    public final EGLSurface getEglSurface() {
        return this.eglSurface;
    }

    @Nullable
    public final OnFpsChangedListener getFpsChangedListener$sdk_publicRelease() {
        return (OnFpsChangedListener) this.fpsChangedListener.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: renamed from: getNeedViewAnnotationSync$sdk_publicRelease, reason: from getter */
    public final boolean getNeedViewAnnotationSync() {
        return this.needViewAnnotationSync;
    }

    @NotNull
    public final ConcurrentLinkedQueue<RenderEvent> getNonRenderEventQueue$sdk_publicRelease() {
        return this.nonRenderEventQueue;
    }

    /* JADX INFO: renamed from: getPaused$sdk_publicRelease, reason: from getter */
    public final boolean getPaused() {
        return this.paused;
    }

    /* JADX INFO: renamed from: getRenderDestroyCallChain$sdk_publicRelease, reason: from getter */
    public final boolean getRenderDestroyCallChain() {
        return this.renderDestroyCallChain;
    }

    @NotNull
    public final ConcurrentLinkedQueue<RenderEvent> getRenderEventQueue$sdk_publicRelease() {
        return this.renderEventQueue;
    }

    @NotNull
    /* JADX INFO: renamed from: getRenderHandlerThread$sdk_publicRelease, reason: from getter */
    public final RenderHandlerThread getRenderHandlerThread() {
        return this.renderHandlerThread;
    }

    @Nullable
    /* JADX INFO: renamed from: getRenderThreadRecorder$sdk_publicRelease, reason: from getter */
    public final RenderThreadRecorder getRenderThreadRecorder() {
        return this.renderThreadRecorder;
    }

    @NotNull
    /* JADX INFO: renamed from: getViewAnnotationMode$sdk_publicRelease, reason: from getter */
    public final ViewAnnotationUpdateMode getViewAnnotationMode() {
        return this.viewAnnotationMode;
    }

    @UiThread
    public final void onSurfaceCreated(@NotNull final Surface surface, final int width, final int height) {
        Intrinsics.j(surface, "surface");
        MapboxLogger.logI(TAG, "onSurfaceCreated");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (getRenderHandlerThread().isRunning$sdk_publicRelease()) {
                getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$onSurfaceCreated$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1952invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1952invoke() {
                        this.this$0.processAndroidSurface$sdk_publicRelease(surface, width, height);
                    }
                });
                MapboxLogger.logI(TAG, "onSurfaceCreated: waiting Android surface to be processed...");
                this.createCondition.await();
                MapboxLogger.logI(TAG, "onSurfaceCreated: Android surface was processed.");
            }
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @UiThread
    public final void onSurfaceDestroyed() {
        MapboxLogger.logI(TAG, "onSurfaceDestroyed");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (getRenderHandlerThread().isRunning$sdk_publicRelease()) {
                getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$onSurfaceDestroyed$1$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1953invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1953invoke() {
                        this.this$0.setAwaitingNextVsync$sdk_publicRelease(false);
                        Choreographer.getInstance().removeFrameCallback(this.this$0);
                        ReentrantLock reentrantLock2 = this.this$0.lock;
                        MapboxRenderThread mapboxRenderThread = this.this$0;
                        reentrantLock2.lock();
                        try {
                            if (mapboxRenderThread.nativeRenderCreated && (mapboxRenderThread.mapboxRenderer instanceof MapboxTextureViewRenderer)) {
                                MapboxRenderThread.releaseAll$default(mapboxRenderThread, false, 1, null);
                                mapboxRenderThread.getRenderHandlerThread().clearDefaultMessages();
                            } else {
                                mapboxRenderThread.releaseEglSurface();
                            }
                            mapboxRenderThread.fpsManager.onSurfaceDestroyed();
                            mapboxRenderThread.destroyCondition.signal();
                            Unit unit = Unit.f48771a;
                        } finally {
                            reentrantLock2.unlock();
                        }
                    }
                });
                MapboxLogger.logI(TAG, "onSurfaceDestroyed: waiting until EGL will be cleaned up...");
                this.destroyCondition.await();
                MapboxLogger.logI(TAG, "onSurfaceDestroyed: EGL resources were cleaned up.");
            }
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @UiThread
    public final void onSurfaceSizeChanged(final int width, final int height) {
        if (this.width == width && this.height == height) {
            return;
        }
        this.renderHandlerThread.post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.onSurfaceSizeChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1954invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1954invoke() {
                MapboxRenderThread.this.width = width;
                MapboxRenderThread.this.height = height;
                MapboxRenderThread.this.sizeChanged = true;
                MapboxRenderThread.prepareRenderFrame$default(MapboxRenderThread.this, false, 1, null);
            }
        });
    }

    @UiThread
    public final void pause() {
        this.paused = true;
        MapboxLogger.logI(TAG, "Renderer paused");
    }

    @WorkerThread
    public final void processAndroidSurface$sdk_publicRelease(@NotNull Surface surface, int width, int height) {
        Intrinsics.j(surface, "surface");
        if (!Intrinsics.e(this.surface, surface)) {
            if (this.surface != null) {
                MapboxLogger.logI(TAG, "Processing new android surface while current is not null, releasing current EGL and recreating native renderer.");
                releaseAll$default(this, false, 1, null);
            }
            this.surface = surface;
        }
        this.width = width;
        this.height = height;
        this.widgetRenderer.onSurfaceChanged(width, height);
        prepareRenderFrame(true);
    }

    @AnyThread
    public final void queueRenderEvent(@NotNull RenderEvent renderEvent) {
        Intrinsics.j(renderEvent, "renderEvent");
        if (!renderEvent.getNeedRender()) {
            postNonRenderEvent$default(this, renderEvent, 0L, 2, null);
            return;
        }
        if (renderEvent.getRunnable() != null) {
            getRenderEventQueue$sdk_publicRelease().add(renderEvent);
        }
        if (getRenderThreadPrepared()) {
            postPrepareRenderFrame$default(this, 0L, 1, null);
            return;
        }
        Surface surface = this.surface;
        if (surface != null && surface.isValid()) {
            MapboxLogger.logI(TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
            getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$queueRenderEvent$$inlined$renderPreparedGuardedRun$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1957invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1957invoke() {
                    if (!this.this$0$inline_fun.setUpRenderThread(true)) {
                        MapboxLogger.logI("Mbgl-RenderThread", "Setting up render thread failed, check logs above.");
                    } else {
                        MapboxRenderThread.postPrepareRenderFrame$default(this, 0L, 1, null);
                        MapboxLogger.logI("Mbgl-RenderThread", "Setting up render thread was OK, map should render again!");
                    }
                }
            });
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface surface2 = this.surface;
        sb.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        sb.append("). Waiting for new one.");
        MapboxLogger.logI(TAG, sb.toString());
    }

    public final boolean removeWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        return this.widgetRenderer.removeWidget(widget);
    }

    @UiThread
    public final void resume() {
        this.paused = false;
        StringBuilder sb = new StringBuilder();
        sb.append("Renderer resumed, renderThreadPrepared=");
        sb.append(getRenderThreadPrepared());
        sb.append(", surface.isValid=");
        Surface surface = this.surface;
        sb.append(surface == null ? null : Boolean.valueOf(surface.isValid()));
        MapboxLogger.logI(TAG, sb.toString());
        if (getRenderThreadPrepared()) {
            postPrepareRenderFrame$default(this, 0L, 1, null);
            return;
        }
        Surface surface2 = this.surface;
        if (surface2 != null && surface2.isValid()) {
            MapboxLogger.logI(TAG, "renderThreadPrepared=false but Android surface is valid, trying to recreate EGL...");
            getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread$resume$$inlined$renderPreparedGuardedRun$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1959invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1959invoke() {
                    if (!this.this$0$inline_fun.setUpRenderThread(true)) {
                        MapboxLogger.logI("Mbgl-RenderThread", "Setting up render thread failed, check logs above.");
                    } else {
                        MapboxRenderThread.postPrepareRenderFrame$default(this, 0L, 1, null);
                        MapboxLogger.logI("Mbgl-RenderThread", "Setting up render thread was OK, map should render again!");
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("renderThreadPrepared=false and Android surface is not valid (isValid=");
        Surface surface3 = this.surface;
        sb2.append(surface3 != null ? Boolean.valueOf(surface3.isValid()) : null);
        sb2.append("). Waiting for new one.");
        MapboxLogger.logI(TAG, sb2.toString());
    }

    public final void setAwaitingNextVsync$sdk_publicRelease(boolean z6) {
        this.awaitingNextVsync = z6;
    }

    public final void setEglContextMadeCurrent$sdk_publicRelease(boolean z6) {
        ReentrantLock reentrantLock = this.renderThreadPreparedLock;
        reentrantLock.lock();
        try {
            this.eglContextMadeCurrent = z6;
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void setEglSurface$sdk_publicRelease(@NotNull EGLSurface eGLSurface) {
        Intrinsics.j(eGLSurface, "<set-?>");
        this.eglSurface = eGLSurface;
    }

    public final void setFpsChangedListener$sdk_publicRelease(@Nullable OnFpsChangedListener onFpsChangedListener) {
        this.fpsChangedListener.setValue(this, $$delegatedProperties[0], onFpsChangedListener);
    }

    public final void setNeedViewAnnotationSync$sdk_publicRelease(boolean z6) {
        this.needViewAnnotationSync = z6;
    }

    public final void setPaused$sdk_publicRelease(boolean z6) {
        this.paused = z6;
    }

    public final void setRenderDestroyCallChain$sdk_publicRelease(boolean z6) {
        this.renderDestroyCallChain = z6;
    }

    public final void setRenderThreadRecorder$sdk_publicRelease(@Nullable RenderThreadRecorder renderThreadRecorder) {
        this.renderThreadRecorder = renderThreadRecorder;
    }

    @UiThread
    public final void setScreenRefreshRate(final int refreshRate) {
        this.renderHandlerThread.post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.setScreenRefreshRate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1960invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1960invoke() {
                MapboxRenderThread.this.fpsManager.setScreenRefreshRate(refreshRate);
            }
        });
    }

    @AnyThread
    public final void setUserRefreshRate(final int fps) {
        this.renderHandlerThread.post(new Function0<Unit>() { // from class: com.mapbox.maps.renderer.MapboxRenderThread.setUserRefreshRate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1961invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1961invoke() {
                MapboxRenderThread.this.fpsManager.setUserRefreshRate(fps);
            }
        });
    }

    public final void setViewAnnotationMode$sdk_publicRelease(@NotNull ViewAnnotationUpdateMode viewAnnotationUpdateMode) {
        Intrinsics.j(viewAnnotationUpdateMode, "<set-?>");
        this.viewAnnotationMode = viewAnnotationUpdateMode;
    }

    @VisibleForTesting(otherwise = 2)
    public MapboxRenderThread(@NotNull MapboxRenderer mapboxRenderer, @NotNull MapboxWidgetRenderer mapboxWidgetRenderer, @NotNull RenderHandlerThread handlerThread, @NotNull EGLCore eglCore, @NotNull FpsManager fpsManager, @NotNull TextureRenderer widgetTextureRenderer) {
        Intrinsics.j(mapboxRenderer, "mapboxRenderer");
        Intrinsics.j(mapboxWidgetRenderer, "mapboxWidgetRenderer");
        Intrinsics.j(handlerThread, "handlerThread");
        Intrinsics.j(eglCore, "eglCore");
        Intrinsics.j(fpsManager, "fpsManager");
        Intrinsics.j(widgetTextureRenderer, "widgetTextureRenderer");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.createCondition = reentrantLock.newCondition();
        this.destroyCondition = reentrantLock.newCondition();
        this.renderEventQueue = new ConcurrentLinkedQueue<>();
        this.nonRenderEventQueue = new ConcurrentLinkedQueue<>();
        this.renderThreadPreparedLock = new ReentrantLock();
        Delegates delegates = Delegates.f49167a;
        final Object obj = null;
        this.fpsChangedListener = new ObservableProperty<OnFpsChangedListener>(obj) { // from class: com.mapbox.maps.renderer.MapboxRenderThread$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, OnFpsChangedListener oldValue, OnFpsChangedListener newValue) {
                Intrinsics.j(property, "property");
                OnFpsChangedListener onFpsChangedListener = newValue;
                if (Intrinsics.e(oldValue, onFpsChangedListener)) {
                    return;
                }
                MapboxRenderThread mapboxRenderThread = this;
                MapboxRenderThread.postNonRenderEvent$default(mapboxRenderThread, new RenderEvent(new MapboxRenderThread$fpsChangedListener$2$1(mapboxRenderThread, onFpsChangedListener), false, EventType.DEFAULT), 0L, 2, null);
            }
        };
        this.viewAnnotationMode = ViewAnnotationManager.DEFAULT_UPDATE_MODE;
        this.translucentSurface = false;
        this.mapboxRenderer = mapboxRenderer;
        this.widgetRenderer = mapboxWidgetRenderer;
        this.renderHandlerThread = handlerThread;
        this.eglCore = eglCore;
        this.fpsManager = fpsManager;
        this.widgetTextureRenderer = widgetTextureRenderer;
        this.eglSurface = eglCore.getEglNoSurface();
        this.contextMode = ContextMode.UNIQUE;
    }
}
