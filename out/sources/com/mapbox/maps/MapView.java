package com.mapbox.maps;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.renderer.MapboxRenderer;
import com.mapbox.maps.renderer.MapboxSurfaceHolderRenderer;
import com.mapbox.maps.renderer.MapboxTextureViewRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.egl.EGLCore;
import com.mapbox.maps.renderer.widget.Widget;
import com.mapbox.maps.viewannotation.ViewAnnotationManager;
import com.umeng.analytics.pro.bc;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\\]B\u0019\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eB3\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011B!\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010,\u001a\u00020)2\u0006\u0010-\u001a\u00020.H\u0017J\u000e\u0010/\u001a\u00020)2\u0006\u00100\u001a\u000201J\b\u00102\u001a\u000203H\u0016J!\u00104\u001a\u0004\u0018\u0001H5\"\b\b\u0000\u00105*\u0002062\u0006\u00107\u001a\u000208H\u0016¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020)H\u0014J\b\u0010;\u001a\u00020)H\u0016J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0017H\u0016J\u0010\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0017H\u0016J\b\u0010@\u001a\u00020)H\u0016J\u0018\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0016J(\u0010A\u001a\u00020)2\u0006\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\r2\u0006\u0010E\u001a\u00020\rH\u0016J\b\u0010F\u001a\u00020)H\u0016J\b\u0010G\u001a\u00020)H\u0016J\u0010\u0010H\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0017H\u0017J\u001f\u0010I\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0002\bJJ\u0018\u0010K\u001a\u00020)2\u0006\u0010>\u001a\u00020L2\u0006\u0010M\u001a\u00020=H\u0016J\u0010\u0010N\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010O\u001a\u00020=2\u0006\u0010-\u001a\u00020.H\u0017J\u0012\u0010P\u001a\u00020)2\b\b\u0001\u0010Q\u001a\u00020\rH\u0016J\u0010\u0010R\u001a\u00020)2\u0006\u0010S\u001a\u00020TH\u0016J\u0010\u0010U\u001a\u00020)2\u0006\u0010V\u001a\u00020=H\u0007J\n\u0010W\u001a\u0004\u0018\u00010XH\u0016J\u0010\u0010W\u001a\u00020)2\u0006\u0010S\u001a\u00020YH\u0016J\u001c\u0010Z\u001a\u00020=*\u00020\u00172\u0006\u0010[\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\rH\u0002R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013@BX\u0080.¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010 \u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/mapbox/maps/MapView;", "Landroid/widget/FrameLayout;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "Lcom/mapbox/maps/MapControllable;", "context", "Landroid/content/Context;", "mapInitOptions", "Lcom/mapbox/maps/MapInitOptions;", "(Landroid/content/Context;Lcom/mapbox/maps/MapInitOptions;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "defStyleRes", "initOptions", "(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/mapbox/maps/MapInitOptions;)V", "mapController", "Lcom/mapbox/maps/MapController;", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/mapbox/maps/MapController;)V", "interceptedViewAnnotationEvents", "", "Landroid/view/MotionEvent;", "<set-?>", "getMapController$sdk_publicRelease", "()Lcom/mapbox/maps/MapController;", "touchSlop", "getTouchSlop", "()I", "touchSlop$delegate", "Lkotlin/Lazy;", "viewAnnotationManager", "Lcom/mapbox/maps/viewannotation/ViewAnnotationManager;", "getViewAnnotationManager", "()Lcom/mapbox/maps/viewannotation/ViewAnnotationManager;", "viewAnnotationManager$delegate", "viewAnnotationManagerDelegate", "Lkotlin/Lazy;", "Lcom/mapbox/maps/ViewAnnotationManagerImpl;", "addRendererSetupErrorListener", "", "rendererSetupErrorListener", "Lcom/mapbox/maps/renderer/RendererSetupErrorListener;", "addWidget", "widget", "Lcom/mapbox/maps/renderer/widget/Widget;", "createPlugin", "plugin", "Lcom/mapbox/maps/plugin/Plugin;", "getMapboxMap", "Lcom/mapbox/maps/MapboxMap;", "getPlugin", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/maps/plugin/MapPlugin;", "id", "", "(Ljava/lang/String;)Lcom/mapbox/maps/plugin/MapPlugin;", "onAttachedToWindow", "onDestroy", "onGenericMotionEvent", "", NotificationCompat.CATEGORY_EVENT, "onInterceptTouchEvent", "onLowMemory", "onSizeChanged", "w", bc.aM, "oldw", "oldh", "onStart", "onStop", "onTouchEvent", "parseTypedArray", "parseTypedArray$sdk_publicRelease", "queueEvent", "Ljava/lang/Runnable;", "needRender", "removeRendererSetupErrorListener", "removeWidget", "setMaximumFps", "fps", "setOnFpsChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "setSnapshotLegacyMode", "enabled", "snapshot", "Landroid/graphics/Bitmap;", "Lcom/mapbox/maps/MapView$OnSnapshotReady;", "hypot", "moveEvent", "Companion", "OnSnapshotReady", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class MapView extends FrameLayout implements MapPluginProviderDelegate, MapControllable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_ANTIALIASING_SAMPLE_COUNT = 1;
    public static final int DEFAULT_FPS = 60;

    @NotNull
    private List<MotionEvent> interceptedViewAnnotationEvents;
    private MapController mapController;

    /* JADX INFO: renamed from: touchSlop$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy touchSlop;

    /* JADX INFO: renamed from: viewAnnotationManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewAnnotationManager;

    @NotNull
    private final Lazy<ViewAnnotationManagerImpl> viewAnnotationManagerDelegate;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0007J\b\u0010\b\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/maps/MapView$Companion;", "", "()V", "DEFAULT_ANTIALIASING_SAMPLE_COUNT", "", "DEFAULT_FPS", "isRenderingSupported", "", "isTerrainRenderingSupported", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isRenderingSupported() {
            EGLCore eGLCore = new EGLCore(false, 1, null, 4, null);
            boolean zPrepareEgl = eGLCore.prepareEgl();
            eGLCore.release();
            return zPrepareEgl;
        }

        @JvmStatic
        public final boolean isTerrainRenderingSupported() {
            EGLCore eGLCore = new EGLCore(false, 1, null, 4, null);
            boolean zPrepareEgl = eGLCore.prepareEgl();
            EGLSurface eGLSurfaceCreateOffscreenSurface = eGLCore.createOffscreenSurface(1, 1);
            eGLCore.makeCurrent(eGLSurfaceCreateOffscreenSurface);
            IntBuffer intBufferAllocate = IntBuffer.allocate(1);
            GLES20.glGetIntegerv(35660, intBufferAllocate);
            intBufferAllocate.rewind();
            boolean z6 = intBufferAllocate.get() > 0;
            eGLCore.releaseSurface(eGLSurfaceCreateOffscreenSurface);
            eGLCore.release();
            return zPrepareEgl && z6;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/MapView$OnSnapshotReady;", "", "onSnapshotReady", "", "bitmap", "Landroid/graphics/Bitmap;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnSnapshotReady {
        void onSnapshotReady(@Nullable Bitmap bitmap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MapView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    private final int getTouchSlop() {
        return ((Number) this.touchSlop.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String()).intValue();
    }

    private final boolean hypot(MotionEvent motionEvent, MotionEvent motionEvent2, int i7) {
        int pointerCount = motionEvent2.getPointerCount();
        if (pointerCount > 0) {
            int i8 = 0;
            while (true) {
                int i9 = i8 + 1;
                int pointerId = motionEvent2.getPointerId(i8);
                int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
                int iFindPointerIndex2 = motionEvent2.findPointerIndex(pointerId);
                if (iFindPointerIndex != -1 && iFindPointerIndex2 != -1) {
                    if (((float) Math.hypot(motionEvent.getX(iFindPointerIndex) - motionEvent2.getX(iFindPointerIndex2), motionEvent.getY(iFindPointerIndex) - motionEvent2.getY(iFindPointerIndex2))) > i7) {
                        return true;
                    }
                }
                if (i9 < pointerCount) {
                    i8 = i9;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean isRenderingSupported() {
        return INSTANCE.isRenderingSupported();
    }

    @JvmStatic
    public static final boolean isTerrainRenderingSupported() {
        return INSTANCE.isTerrainRenderingSupported();
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(@NotNull RendererSetupErrorListener rendererSetupErrorListener) {
        Intrinsics.j(rendererSetupErrorListener, "rendererSetupErrorListener");
        getMapController$sdk_publicRelease().addRendererSetupErrorListener(rendererSetupErrorListener);
    }

    @Override // com.mapbox.maps.MapControllable
    @MapboxExperimental
    public void addWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        getMapController$sdk_publicRelease().addWidget(widget);
    }

    public final void createPlugin(@NotNull Plugin plugin) {
        Intrinsics.j(plugin, "plugin");
        getMapController$sdk_publicRelease().createPlugin(this, plugin);
    }

    @NotNull
    public final MapController getMapController$sdk_publicRelease() {
        MapController mapController = this.mapController;
        if (mapController != null) {
            return mapController;
        }
        Intrinsics.B("mapController");
        return null;
    }

    @Override // com.mapbox.maps.MapControllable
    @NotNull
    public MapboxMap getMapboxMap() {
        return getMapController$sdk_publicRelease().getMapboxMap();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate
    @Nullable
    public <T extends MapPlugin> T getPlugin(@NotNull String id) {
        Intrinsics.j(id, "id");
        return (T) getMapController$sdk_publicRelease().getPlugin(id);
    }

    @NotNull
    public final ViewAnnotationManager getViewAnnotationManager() {
        return (ViewAnnotationManager) this.viewAnnotationManager.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        getMapController$sdk_publicRelease().onAttachedToWindow$sdk_publicRelease(this);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        if (this.viewAnnotationManagerDelegate.isInitialized()) {
            ((ViewAnnotationManagerImpl) getViewAnnotationManager()).destroy();
        }
        getMapController$sdk_publicRelease().onDestroy();
    }

    @Override // android.view.View, com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(@NotNull MotionEvent event) {
        Intrinsics.j(event, "event");
        return getMapController$sdk_publicRelease().onGenericMotionEvent(event) || super.onGenericMotionEvent(event);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.j(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    List<MotionEvent> list = this.interceptedViewAnnotationEvents;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return false;
                    }
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (hypot((MotionEvent) it.next(), event, getTouchSlop())) {
                            return true;
                        }
                    }
                    return false;
                }
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return false;
                        }
                        final int pointerId = event.getPointerId(event.getActionIndex());
                        kotlin.collections.k.H(this.interceptedViewAnnotationEvents, new Function1<MotionEvent, Boolean>() { // from class: com.mapbox.maps.MapView.onInterceptTouchEvent.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            @NotNull
                            public final Boolean invoke(@NotNull MotionEvent it2) {
                                Intrinsics.j(it2, "it");
                                return Boolean.valueOf(pointerId == it2.getPointerId(it2.getActionIndex()));
                            }
                        });
                        return false;
                    }
                }
            }
            this.interceptedViewAnnotationEvents.clear();
            return false;
        }
        List<MotionEvent> list2 = this.interceptedViewAnnotationEvents;
        MotionEvent motionEventObtain = MotionEvent.obtain(event);
        Intrinsics.i(motionEventObtain, "obtain(event)");
        list2.add(motionEventObtain);
        return false;
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        getMapController$sdk_publicRelease().onLowMemory();
    }

    @Override // android.view.View
    public void onSizeChanged(int w6, int h7, int oldw, int oldh) {
        super.onSizeChanged(w6, h7, oldw, oldh);
        if (w6 == oldw && h7 == oldh) {
            return;
        }
        onSizeChanged(w6, h7);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        Display display = getDisplay();
        getMapController$sdk_publicRelease().setScreenRefreshRate$sdk_publicRelease(display == null ? 60 : (int) display.getRefreshRate());
        getMapController$sdk_publicRelease().onStart();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        getMapController$sdk_publicRelease().onStop();
    }

    @Override // android.view.View, com.mapbox.maps.MapControllable
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        boolean z6;
        Intrinsics.j(event, "event");
        if (!this.interceptedViewAnnotationEvents.isEmpty()) {
            List<MotionEvent> list = this.interceptedViewAnnotationEvents;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((MotionEvent) it.next()).getEventTime() == event.getEventTime()) {
                            z6 = false;
                        }
                    }
                }
            }
            z6 = false;
            for (MotionEvent motionEvent : this.interceptedViewAnnotationEvents) {
                z6 = getMapController$sdk_publicRelease().onTouchEvent(motionEvent) || z6;
                motionEvent.recycle();
            }
        } else {
            z6 = false;
        }
        this.interceptedViewAnnotationEvents.clear();
        return getMapController$sdk_publicRelease().onTouchEvent(event) || z6;
    }

    @SuppressLint({"CustomViewStyleable"})
    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final MapInitOptions parseTypedArray$sdk_publicRelease(@NotNull Context context, @Nullable AttributeSet attrs) {
        Intrinsics.j(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.mapbox_MapView, 0, 0);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ble.mapbox_MapView, 0, 0)");
        try {
            ResourceOptions resourcesOptions = ResourcesAttributeParser.INSTANCE.parseResourcesOptions(context, typedArrayObtainStyledAttributes);
            MapOptions mapOptions = MapAttributeParser.INSTANCE.parseMapOptions(typedArrayObtainStyledAttributes, context.getResources().getDisplayMetrics().density);
            CameraOptions cameraOptions$default = CameraAttributeParser.parseCameraOptions$default(CameraAttributeParser.INSTANCE, typedArrayObtainStyledAttributes, 0.0f, 2, null);
            boolean z6 = typedArrayObtainStyledAttributes.getInt(R.styleable.mapbox_MapView_mapbox_mapSurface, 0) != 0;
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.mapbox_MapView_mapbox_styleUri);
            if (string == null) {
                string = Style.MAPBOX_STREETS;
            }
            MapInitOptions mapInitOptions = new MapInitOptions(context, resourcesOptions, mapOptions, null, null, false, string.length() == 0 ? null : string, attrs, typedArrayObtainStyledAttributes.getInteger(R.styleable.mapbox_MapView_mapbox_mapAntialiasingSampleCount, 1), 56, null);
            mapInitOptions.setCameraOptions(cameraOptions$default);
            mapInitOptions.setTextureView(z6);
            return mapInitOptions;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(@NotNull Runnable event, boolean needRender) {
        Intrinsics.j(event, "event");
        getMapController$sdk_publicRelease().queueEvent(event, needRender);
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(@NotNull RendererSetupErrorListener rendererSetupErrorListener) {
        Intrinsics.j(rendererSetupErrorListener, "rendererSetupErrorListener");
        getMapController$sdk_publicRelease().removeRendererSetupErrorListener(rendererSetupErrorListener);
    }

    @Override // com.mapbox.maps.MapControllable
    @MapboxExperimental
    public boolean removeWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        return getMapController$sdk_publicRelease().removeWidget(widget);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setMaximumFps(@IntRange(from = 1, to = 2147483647L) int fps) {
        getMapController$sdk_publicRelease().setMaximumFps(fps);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setOnFpsChangedListener(@NotNull OnFpsChangedListener listener) {
        Intrinsics.j(listener, "listener");
        getMapController$sdk_publicRelease().setOnFpsChangedListener(listener);
    }

    @MapboxExperimental
    public final void setSnapshotLegacyMode(boolean enabled) {
        getMapController$sdk_publicRelease().getRenderer().setSnapshotLegacyModeEnabled$sdk_publicRelease(enabled);
    }

    @Override // com.mapbox.maps.MapControllable
    @Nullable
    public Bitmap snapshot() {
        return getMapController$sdk_publicRelease().snapshot();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapView(@NotNull Context context, @NotNull MapInitOptions mapInitOptions) {
        this(context, null, 0, 0, mapInitOptions);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapInitOptions, "mapInitOptions");
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(@NotNull OnSnapshotReady listener) {
        Intrinsics.j(listener, "listener");
        getMapController$sdk_publicRelease().snapshot(listener);
    }

    public /* synthetic */ MapView(Context context, MapInitOptions mapInitOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        MapInitOptions mapInitOptions2;
        if ((i7 & 2) != 0) {
            mapInitOptions2 = new MapInitOptions(context, null, null, null, null, false, null, null, 0, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        } else {
            mapInitOptions2 = mapInitOptions;
        }
        this(context, mapInitOptions2);
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(int w6, int h7) {
        if (isInEditMode()) {
            return;
        }
        getMapController$sdk_publicRelease().onSizeChanged(w6, h7);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, 0, null);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, int i8, @Nullable MapInitOptions mapInitOptions) {
        MapInitOptions mapInitOptions2;
        View surfaceView;
        MapboxRenderer mapboxTextureViewRenderer;
        super(context, attributeSet, i7, i8);
        Intrinsics.j(context, "context");
        this.interceptedViewAnnotationEvents = new ArrayList();
        this.touchSlop = LazyKt__LazyJVMKt.b(new Function0<Integer>() { // from class: com.mapbox.maps.MapView$touchSlop$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ViewConfiguration.get(this.this$0.getContext()).getScaledTouchSlop());
            }
        });
        Lazy<ViewAnnotationManagerImpl> lazyB = LazyKt__LazyJVMKt.b(new Function0<ViewAnnotationManagerImpl>() { // from class: com.mapbox.maps.MapView$viewAnnotationManagerDelegate$1
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewAnnotationManagerImpl invoke() {
                return new ViewAnnotationManagerImpl(this.this$0, null, 2, 0 == true ? 1 : 0);
            }
        });
        this.viewAnnotationManagerDelegate = lazyB;
        this.viewAnnotationManager = lazyB;
        if (attributeSet != null) {
            mapInitOptions2 = parseTypedArray$sdk_publicRelease(context, attributeSet);
        } else if (mapInitOptions == null) {
            mapInitOptions2 = new MapInitOptions(context, null, null, null, null, false, null, null, 0, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        } else {
            mapInitOptions2 = mapInitOptions;
        }
        if (isInEditMode()) {
            return;
        }
        if (mapInitOptions2.getTextureView()) {
            surfaceView = new TextureView(context, attributeSet);
        } else {
            surfaceView = new SurfaceView(context, attributeSet);
        }
        ContextMode contextMode = mapInitOptions2.getMapOptions().getContextMode();
        contextMode = contextMode == null ? ContextMode.UNIQUE : contextMode;
        Intrinsics.i(contextMode, "resolvedMapInitOptions.m…ode ?: ContextMode.UNIQUE");
        if (surfaceView instanceof SurfaceView) {
            SurfaceHolder holder = ((SurfaceView) surfaceView).getHolder();
            Intrinsics.i(holder, "view.holder");
            mapboxTextureViewRenderer = new MapboxSurfaceHolderRenderer(holder, mapInitOptions2.getAntialiasingSampleCount(), contextMode);
        } else if (surfaceView instanceof TextureView) {
            mapboxTextureViewRenderer = new MapboxTextureViewRenderer((TextureView) surfaceView, mapInitOptions2.getAntialiasingSampleCount(), contextMode);
        } else {
            throw new IllegalArgumentException("Provided view has to be a texture or a surface.");
        }
        this.mapController = new MapController(mapboxTextureViewRenderer, mapInitOptions2);
        addView(surfaceView, 0);
        getMapController$sdk_publicRelease().initializePlugins(mapInitOptions2, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    public MapView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull MapController mapController) {
        super(context, attributeSet, 0, 0);
        Intrinsics.j(context, "context");
        Intrinsics.j(mapController, "mapController");
        this.interceptedViewAnnotationEvents = new ArrayList();
        this.touchSlop = LazyKt__LazyJVMKt.b(new Function0<Integer>() { // from class: com.mapbox.maps.MapView$touchSlop$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(ViewConfiguration.get(this.this$0.getContext()).getScaledTouchSlop());
            }
        });
        Lazy<ViewAnnotationManagerImpl> lazyB = LazyKt__LazyJVMKt.b(new Function0<ViewAnnotationManagerImpl>() { // from class: com.mapbox.maps.MapView$viewAnnotationManagerDelegate$1
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewAnnotationManagerImpl invoke() {
                return new ViewAnnotationManagerImpl(this.this$0, null, 2, 0 == true ? 1 : 0);
            }
        });
        this.viewAnnotationManagerDelegate = lazyB;
        this.viewAnnotationManager = lazyB;
        this.mapController = mapController;
    }
}
