package com.mapbox.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.maps.assets.AssetManagerProvider;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleDataLoadedEventData;
import com.mapbox.maps.extension.observable.model.StyleDataType;
import com.mapbox.maps.plugin.InvalidViewPluginHostException;
import com.mapbox.maps.plugin.MapPlugin;
import com.mapbox.maps.plugin.MapPluginRegistry;
import com.mapbox.maps.plugin.Plugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl;
import com.mapbox.maps.plugin.annotation.AnnotationPluginImpl;
import com.mapbox.maps.plugin.attribution.AttributionViewPlugin;
import com.mapbox.maps.plugin.compass.CompassViewPlugin;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleDataLoadedListener;
import com.mapbox.maps.plugin.gestures.GesturesPlugin;
import com.mapbox.maps.plugin.gestures.GesturesPluginImpl;
import com.mapbox.maps.plugin.lifecycle.MapboxLifecyclePluginImpl;
import com.mapbox.maps.plugin.locationcomponent.LocationComponentPluginImpl;
import com.mapbox.maps.plugin.logo.LogoViewPlugin;
import com.mapbox.maps.plugin.overlay.MapOverlayPluginImpl;
import com.mapbox.maps.plugin.scalebar.ScaleBarPluginImpl;
import com.mapbox.maps.plugin.viewport.ViewportPluginImpl;
import com.mapbox.maps.renderer.MapboxRenderer;
import com.mapbox.maps.renderer.OnFpsChangedListener;
import com.mapbox.maps.renderer.RendererSetupErrorListener;
import com.mapbox.maps.renderer.widget.Widget;
import com.umeng.analytics.pro.bc;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0002[\\B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007BI\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,H\u0016J\u0018\u0010-\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u000201J\b\u00102\u001a\u00020\u000fH\u0016J\u0006\u00103\u001a\u00020\rJ!\u00104\u001a\u0004\u0018\u0001H5\"\b\b\u0000\u00105*\u0002062\u0006\u00107\u001a\u000208H\u0016¢\u0006\u0002\u00109J\u001a\u0010:\u001a\u00020'2\u0006\u0010;\u001a\u00020\u00062\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/J\u0015\u0010<\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0000¢\u0006\u0002\b=J\b\u0010>\u001a\u00020'H\u0016J\u0010\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0016J\b\u0010C\u001a\u00020'H\u0016J\u0018\u0010D\u001a\u00020'2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020FH\u0016J\b\u0010H\u001a\u00020'H\u0016J\b\u0010I\u001a\u00020'H\u0016J\u0010\u0010J\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0016J\u0018\u0010K\u001a\u00020'2\u0006\u0010A\u001a\u00020L2\u0006\u0010M\u001a\u00020@H\u0016J\u0010\u0010N\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010O\u001a\u00020@2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020FH\u0016J\u0010\u0010R\u001a\u00020'2\u0006\u0010S\u001a\u00020TH\u0016J\u0015\u0010U\u001a\u00020'2\u0006\u0010V\u001a\u00020FH\u0000¢\u0006\u0002\bWJ\n\u0010X\u001a\u0004\u0018\u00010YH\u0016J\u0010\u0010X\u001a\u00020'2\u0006\u0010S\u001a\u00020ZH\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/mapbox/maps/MapController;", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "Lcom/mapbox/maps/MapControllable;", "renderer", "Lcom/mapbox/maps/renderer/MapboxRenderer;", "mapInitOptions", "Lcom/mapbox/maps/MapInitOptions;", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/MapInitOptions;)V", "nativeObserver", "Lcom/mapbox/maps/NativeObserver;", "contextMode", "Lcom/mapbox/maps/ContextMode;", "nativeMap", "Lcom/mapbox/maps/MapInterface;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "pluginRegistry", "Lcom/mapbox/maps/plugin/MapPluginRegistry;", "onStyleLoadingFinishedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleDataLoadedListener;", "(Lcom/mapbox/maps/renderer/MapboxRenderer;Lcom/mapbox/maps/NativeObserver;Lcom/mapbox/maps/MapInitOptions;Lcom/mapbox/maps/ContextMode;Lcom/mapbox/maps/MapInterface;Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/plugin/MapPluginRegistry;Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleDataLoadedListener;)V", "lifecycleState", "Lcom/mapbox/maps/MapController$LifecycleState;", "getLifecycleState$sdk_publicRelease$annotations", "()V", "getLifecycleState$sdk_publicRelease", "()Lcom/mapbox/maps/MapController$LifecycleState;", "setLifecycleState$sdk_publicRelease", "(Lcom/mapbox/maps/MapController$LifecycleState;)V", "onCameraChangedListener", "Lcom/mapbox/maps/plugin/delegates/listeners/OnCameraChangeListener;", "onStyleDataLoadedListener", "getPluginRegistry$sdk_publicRelease", "()Lcom/mapbox/maps/plugin/MapPluginRegistry;", "getRenderer$sdk_publicRelease", "()Lcom/mapbox/maps/renderer/MapboxRenderer;", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "addRendererSetupErrorListener", "", "rendererSetupErrorListener", "Lcom/mapbox/maps/renderer/RendererSetupErrorListener;", "addWidget", "widget", "Lcom/mapbox/maps/renderer/widget/Widget;", "createPlugin", "mapView", "Lcom/mapbox/maps/MapView;", "plugin", "Lcom/mapbox/maps/plugin/Plugin;", "getMapboxMap", "getNativeMap", "getPlugin", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/maps/plugin/MapPlugin;", "id", "", "(Ljava/lang/String;)Lcom/mapbox/maps/plugin/MapPlugin;", "initializePlugins", "options", "onAttachedToWindow", "onAttachedToWindow$sdk_publicRelease", "onDestroy", "onGenericMotionEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onLowMemory", "onSizeChanged", "w", "", bc.aM, "onStart", "onStop", "onTouchEvent", "queueEvent", "Ljava/lang/Runnable;", "needRender", "removeRendererSetupErrorListener", "removeWidget", "setMaximumFps", "fps", "setOnFpsChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/mapbox/maps/renderer/OnFpsChangedListener;", "setScreenRefreshRate", "refreshRate", "setScreenRefreshRate$sdk_publicRelease", "snapshot", "Landroid/graphics/Bitmap;", "Lcom/mapbox/maps/MapView$OnSnapshotReady;", "Companion", "LifecycleState", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapController implements MapPluginProviderDelegate, MapControllable {

    @NotNull
    private static final String PLUGIN_MISSING_TEMPLATE = "Add %s plugin dependency to the classpath take automatically load the plugin implementation.";

    @NotNull
    public static final String TAG = "MapController";

    @NotNull
    private static final String VIEW_HIERARCHY_MISSING_TEMPLATE = "%s plugin requires a View hierarchy to be injected, plugin is ignored.";

    @Nullable
    private ContextMode contextMode;

    @NotNull
    private LifecycleState lifecycleState;

    @NotNull
    private final MapInitOptions mapInitOptions;

    @NotNull
    private final MapboxMap mapboxMap;

    @NotNull
    private final MapInterface nativeMap;

    @NotNull
    private final NativeObserver nativeObserver;

    @NotNull
    private final OnCameraChangeListener onCameraChangedListener;

    @NotNull
    private final OnStyleDataLoadedListener onStyleDataLoadedListener;

    @NotNull
    private final MapPluginRegistry pluginRegistry;

    @NotNull
    private final MapboxRenderer renderer;

    @Nullable
    private Style style;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0081\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/MapController$LifecycleState;", "", "(Ljava/lang/String;I)V", "STATE_STOPPED", "STATE_STARTED", "STATE_DESTROYED", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @VisibleForTesting(otherwise = 2)
    public enum LifecycleState {
        STATE_STOPPED,
        STATE_STARTED,
        STATE_DESTROYED
    }

    public MapController(@NotNull MapboxRenderer renderer, @NotNull MapInitOptions mapInitOptions) {
        Intrinsics.j(renderer, "renderer");
        Intrinsics.j(mapInitOptions, "mapInitOptions");
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        this.renderer = renderer;
        this.mapInitOptions = mapInitOptions;
        this.contextMode = mapInitOptions.getMapOptions().getContextMode();
        new AssetManagerProvider().initialize(mapInitOptions.getContext().getAssets());
        MapProvider mapProvider = MapProvider.INSTANCE;
        MapInterface nativeMapWrapper = mapProvider.getNativeMapWrapper(mapInitOptions, renderer);
        this.nativeMap = nativeMapWrapper;
        NativeObserver nativeObserver = new NativeObserver(nativeMapWrapper);
        this.nativeObserver = nativeObserver;
        MapboxMap mapboxMap = mapProvider.getMapboxMap(nativeMapWrapper, nativeObserver, mapInitOptions.getMapOptions().getPixelRatio());
        this.mapboxMap = mapboxMap;
        mapboxMap.setRenderHandler$sdk_publicRelease(renderer.getRenderThread$sdk_publicRelease().getRenderHandlerThread().getHandler());
        Context context = mapInitOptions.getContext();
        String accessToken = mapInitOptions.getResourceOptions().getAccessToken();
        Intrinsics.i(accessToken, "mapInitOptions.resourceOptions.accessToken");
        this.pluginRegistry = mapProvider.getMapPluginRegistry(mapboxMap, this, mapProvider.getMapTelemetryInstance(context, accessToken));
        this.onCameraChangedListener = new OnCameraChangeListener() { // from class: com.mapbox.maps.a
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                MapController.m1817_init_$lambda0(this.f45041a, cameraChangedEventData);
            }
        };
        this.onStyleDataLoadedListener = new OnStyleDataLoadedListener() { // from class: com.mapbox.maps.b
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnStyleDataLoadedListener
            public final void onStyleDataLoaded(StyleDataLoadedEventData styleDataLoadedEventData) {
                MapController.m1818_init_$lambda2(this.f45042a, styleDataLoadedEventData);
            }
        };
        renderer.setMap(nativeMapWrapper);
        CameraOptions cameraOptions = mapInitOptions.getCameraOptions();
        if (cameraOptions == null) {
            return;
        }
        mapboxMap.setCamera(cameraOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m1817_init_$lambda0(MapController this$0, CameraChangedEventData it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        MapPluginRegistry pluginRegistry = this$0.getPluginRegistry();
        CameraState cameraState = this$0.nativeMap.getCameraState();
        Intrinsics.i(cameraState, "nativeMap.cameraState");
        pluginRegistry.onCameraMove(cameraState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m1818_init_$lambda2(final MapController this$0, StyleDataLoadedEventData eventData) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(eventData, "eventData");
        if (eventData.getType() == StyleDataType.STYLE) {
            this$0.mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.mapbox.maps.d
                @Override // com.mapbox.maps.Style.OnStyleLoaded
                public final void onStyleLoaded(Style style) {
                    MapController.m1819_init_$lambda2$lambda1(this.f45048a, style);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2$lambda-1, reason: not valid java name */
    public static final void m1819_init_$lambda2$lambda1(MapController this$0, Style style) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(style, "style");
        this$0.style = style;
        this$0.getPluginRegistry().onStyleChanged(style);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-4, reason: not valid java name */
    public static final void m1820_init_$lambda4(MapPluginRegistry pluginRegistry, MapInterface nativeMap, CameraChangedEventData it) {
        Intrinsics.j(pluginRegistry, "$pluginRegistry");
        Intrinsics.j(nativeMap, "$nativeMap");
        Intrinsics.j(it, "it");
        CameraState cameraState = nativeMap.getCameraState();
        Intrinsics.i(cameraState, "nativeMap.cameraState");
        pluginRegistry.onCameraMove(cameraState);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLifecycleState$sdk_publicRelease$annotations() {
    }

    public static /* synthetic */ void initializePlugins$default(MapController mapController, MapInitOptions mapInitOptions, MapView mapView, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            mapView = null;
        }
        mapController.initializePlugins(mapInitOptions, mapView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onSizeChanged$lambda-9, reason: not valid java name */
    public static final void m1821onSizeChanged$lambda9(MapController this$0, int i7, int i8) {
        Intrinsics.j(this$0, "this$0");
        this$0.getRenderer().onSurfaceChanged(i7, i8);
    }

    @Override // com.mapbox.maps.MapControllable
    public void addRendererSetupErrorListener(@NotNull final RendererSetupErrorListener rendererSetupErrorListener) {
        Intrinsics.j(rendererSetupErrorListener, "rendererSetupErrorListener");
        this.renderer.getRenderThread$sdk_publicRelease().getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.MapController.addRendererSetupErrorListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1822invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1822invoke() {
                MapController.this.getRenderer().getRenderThread$sdk_publicRelease().getEglCore().addRendererStateListener$sdk_publicRelease(rendererSetupErrorListener);
            }
        });
    }

    @Override // com.mapbox.maps.MapControllable
    public void addWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        if (this.contextMode != ContextMode.SHARED) {
            throw new RuntimeException("Map view or map surface must be init with MapInitOptions.mapOptions.contextMode = ContextMode.SHARED when using widgets!");
        }
        widget.setTriggerRepaintAction$sdk_publicRelease(new Function0<Unit>() { // from class: com.mapbox.maps.MapController.addWidget.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1823invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1823invoke() {
                MapController.this.getRenderer().scheduleRepaint();
            }
        });
        this.renderer.getRenderThread$sdk_publicRelease().addWidget(widget);
        this.renderer.scheduleRepaint();
    }

    public final void createPlugin(@Nullable MapView mapView, @NotNull Plugin plugin) {
        Intrinsics.j(plugin, "plugin");
        this.pluginRegistry.createPlugin(mapView, this.mapInitOptions, plugin);
    }

    @NotNull
    /* JADX INFO: renamed from: getLifecycleState$sdk_publicRelease, reason: from getter */
    public final LifecycleState getLifecycleState() {
        return this.lifecycleState;
    }

    @Override // com.mapbox.maps.MapControllable
    @NotNull
    public MapboxMap getMapboxMap() {
        return this.mapboxMap;
    }

    @NotNull
    public final MapInterface getNativeMap() {
        return this.nativeMap;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate
    @Nullable
    public <T extends MapPlugin> T getPlugin(@NotNull String id) {
        Intrinsics.j(id, "id");
        return (T) this.pluginRegistry.getPlugin(id);
    }

    @NotNull
    /* JADX INFO: renamed from: getPluginRegistry$sdk_publicRelease, reason: from getter */
    public final MapPluginRegistry getPluginRegistry() {
        return this.pluginRegistry;
    }

    @NotNull
    /* JADX INFO: renamed from: getRenderer$sdk_publicRelease, reason: from getter */
    public final MapboxRenderer getRenderer() {
        return this.renderer;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0127 A[Catch: InvalidViewPluginHostException -> 0x013c, NoClassDefFoundError -> 0x0152, TryCatch #2 {InvalidViewPluginHostException -> 0x013c, NoClassDefFoundError -> 0x0152, blocks: (B:6:0x001e, B:7:0x0027, B:54:0x0103, B:60:0x0117, B:62:0x0127, B:63:0x012f, B:65:0x0133, B:57:0x010a, B:58:0x0111, B:9:0x002c, B:12:0x0036, B:13:0x003d, B:16:0x0047, B:17:0x004e, B:20:0x0058, B:21:0x005f, B:24:0x0069, B:25:0x0070, B:28:0x007a, B:29:0x0081, B:32:0x008b, B:33:0x0092, B:36:0x009c, B:37:0x00a3, B:40:0x00ac, B:42:0x00b2, B:43:0x00c5, B:44:0x00d7, B:47:0x00e0, B:48:0x00e6, B:51:0x00ef, B:52:0x00fb, B:59:0x0112), top: B:70:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:73:0x010a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void initializePlugins(@NotNull MapInitOptions options, @Nullable MapView mapView) {
        MapPlugin mapboxLifecyclePluginImpl;
        Intrinsics.j(options, "options");
        for (Plugin plugin : options.getPlugins()) {
            int i7 = 1;
            try {
                String id = plugin.getId();
                Function1 function1 = null;
                Object[] objArr = 0;
                Object[] objArr2 = 0;
                Object[] objArr3 = 0;
                Object[] objArr4 = 0;
                Object[] objArr5 = 0;
                switch (id.hashCode()) {
                    case -2043316830:
                        if (id.equals(Plugin.MAPBOX_LIFECYCLE_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new MapboxLifecyclePluginImpl();
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case -1778826934:
                        if (id.equals(Plugin.MAPBOX_COMPASS_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new CompassViewPlugin(null, null, null, 7, null);
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case -1553017881:
                        if (id.equals(Plugin.MAPBOX_ANNOTATION_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new AnnotationPluginImpl();
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case -245209278:
                        if (id.equals(Plugin.MAPBOX_GESTURES_PLUGIN_ID)) {
                            AttributeSet attrs = options.getAttrs();
                            mapboxLifecyclePluginImpl = attrs != null ? new GesturesPluginImpl(options.getContext(), attrs, options.getMapOptions().getPixelRatio()) : new GesturesPluginImpl(options.getContext(), options.getMapOptions().getPixelRatio());
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case -229667997:
                        if (id.equals(Plugin.MAPBOX_LOGO_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new LogoViewPlugin(null, 1, null);
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 571477697:
                        if (id.equals(Plugin.MAPBOX_SCALEBAR_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new ScaleBarPluginImpl(objArr2 == true ? 1 : 0, i7, objArr == true ? 1 : 0);
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 876236958:
                        if (id.equals(Plugin.MAPBOX_VIEWPORT_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new ViewportPluginImpl(objArr4 == true ? 1 : 0, i7, objArr3 == true ? 1 : 0);
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 962011255:
                        if (id.equals(Plugin.MAPBOX_ATTRIBUTION_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new AttributionViewPlugin(function1, i7, objArr5 == true ? 1 : 0);
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 1272100549:
                        if (id.equals(Plugin.MAPBOX_MAP_OVERLAY_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new MapOverlayPluginImpl();
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 1380638813:
                        if (id.equals(Plugin.MAPBOX_CAMERA_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new CameraAnimationsPluginImpl();
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    case 1896827019:
                        if (id.equals(Plugin.MAPBOX_LOCATION_COMPONENT_PLUGIN_ID)) {
                            mapboxLifecyclePluginImpl = new LocationComponentPluginImpl();
                        } else {
                            mapboxLifecyclePluginImpl = plugin.getInstance();
                            if (mapboxLifecyclePluginImpl != null) {
                                throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                            }
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                    default:
                        mapboxLifecyclePluginImpl = plugin.getInstance();
                        if (mapboxLifecyclePluginImpl != null) {
                            throw new MapboxConfigurationException("Custom non Mapbox plugins must have non-null `instance` parameter!");
                        }
                        createPlugin(mapView, new Plugin.Custom(plugin.getId(), mapboxLifecyclePluginImpl));
                        if (mapboxLifecyclePluginImpl instanceof CameraAnimationsPluginImpl) {
                            this.mapboxMap.setCameraAnimationPlugin$sdk_publicRelease((CameraAnimationsPlugin) mapboxLifecyclePluginImpl);
                        }
                        if (mapboxLifecyclePluginImpl instanceof GesturesPluginImpl) {
                            this.mapboxMap.setGesturesAnimationPlugin$sdk_publicRelease((GesturesPlugin) mapboxLifecyclePluginImpl);
                        }
                        break;
                }
            } catch (InvalidViewPluginHostException unused) {
                String str = String.format(VIEW_HIERARCHY_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{plugin}, 1));
                Intrinsics.i(str, "java.lang.String.format(this, *args)");
                MapboxLogger.logI(TAG, str);
            } catch (NoClassDefFoundError unused2) {
                String str2 = String.format(PLUGIN_MISSING_TEMPLATE, Arrays.copyOf(new Object[]{plugin.getId()}, 1));
                Intrinsics.i(str2, "java.lang.String.format(this, *args)");
                MapboxLogger.logI(TAG, str2);
            }
        }
    }

    public final void onAttachedToWindow$sdk_publicRelease(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "mapView");
        this.pluginRegistry.onAttachedToWindow(mapView);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onDestroy() {
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_DESTROYED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        this.pluginRegistry.onDestroy();
        this.nativeObserver.onDestroy();
        this.renderer.onDestroy();
        this.mapboxMap.onDestroy$sdk_publicRelease();
        this.style = null;
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onGenericMotionEvent(@NotNull MotionEvent event) {
        Intrinsics.j(event, "event");
        return this.pluginRegistry.onGenericMotionEvent(event);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onLowMemory() {
        this.mapboxMap.reduceMemoryUse();
    }

    @Override // com.mapbox.maps.MapControllable
    public void onSizeChanged(final int w6, final int h7) {
        this.renderer.queueRenderEvent(new Runnable() { // from class: com.mapbox.maps.c
            @Override // java.lang.Runnable
            public final void run() {
                MapController.m1821onSizeChanged$lambda9(this.f45044b, w6, h7);
            }
        });
        this.pluginRegistry.onSizeChanged(w6, h7);
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStart() {
        String styleUri;
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_STARTED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        Style style = this.mapboxMap.getStyle();
        if (style != null && !Intrinsics.e(style, this.style)) {
            this.style = style;
            getPluginRegistry().onStyleChanged(style);
        }
        NativeObserver nativeObserver = this.nativeObserver;
        nativeObserver.addOnCameraChangeListener(this.onCameraChangedListener);
        nativeObserver.addOnStyleDataLoadedListener(this.onStyleDataLoadedListener);
        this.renderer.onStart();
        if (!this.mapboxMap.getIsStyleLoadInitiated() && (styleUri = this.mapInitOptions.getStyleUri()) != null) {
            this.mapboxMap.loadStyleUri(styleUri);
        }
        this.pluginRegistry.onStart();
    }

    @Override // com.mapbox.maps.MapboxLifecycleObserver
    public void onStop() {
        LifecycleState lifecycleState = this.lifecycleState;
        LifecycleState lifecycleState2 = LifecycleState.STATE_STOPPED;
        if (lifecycleState == lifecycleState2) {
            return;
        }
        this.lifecycleState = lifecycleState2;
        NativeObserver nativeObserver = this.nativeObserver;
        nativeObserver.removeOnCameraChangeListener(this.onCameraChangedListener);
        nativeObserver.removeOnStyleDataLoadedListener(this.onStyleDataLoadedListener);
        this.renderer.onStop();
        this.pluginRegistry.onStop();
        MapProvider mapProvider = MapProvider.INSTANCE;
        String accessToken = this.mapInitOptions.getResourceOptions().getAccessToken();
        Intrinsics.i(accessToken, "mapInitOptions.resourceOptions.accessToken");
        mapProvider.flushPendingEvents(accessToken);
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.j(event, "event");
        return this.pluginRegistry.onTouch(event);
    }

    @Override // com.mapbox.maps.MapControllable
    public void queueEvent(@NotNull Runnable event, boolean needRender) {
        Intrinsics.j(event, "event");
        if (needRender) {
            this.renderer.queueRenderEvent(event);
        } else {
            this.renderer.queueNonRenderEvent(event);
        }
    }

    @Override // com.mapbox.maps.MapControllable
    public void removeRendererSetupErrorListener(@NotNull final RendererSetupErrorListener rendererSetupErrorListener) {
        Intrinsics.j(rendererSetupErrorListener, "rendererSetupErrorListener");
        this.renderer.getRenderThread$sdk_publicRelease().getRenderHandlerThread().post(new Function0<Unit>() { // from class: com.mapbox.maps.MapController.removeRendererSetupErrorListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1824invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1824invoke() {
                MapController.this.getRenderer().getRenderThread$sdk_publicRelease().getEglCore().removeRendererStateListener$sdk_publicRelease(rendererSetupErrorListener);
            }
        });
    }

    @Override // com.mapbox.maps.MapControllable
    public boolean removeWidget(@NotNull Widget widget) {
        Intrinsics.j(widget, "widget");
        boolean zRemoveWidget = this.renderer.getRenderThread$sdk_publicRelease().removeWidget(widget);
        if (zRemoveWidget) {
            this.renderer.scheduleRepaint();
        }
        return zRemoveWidget;
    }

    public final void setLifecycleState$sdk_publicRelease(@NotNull LifecycleState lifecycleState) {
        Intrinsics.j(lifecycleState, "<set-?>");
        this.lifecycleState = lifecycleState;
    }

    @Override // com.mapbox.maps.MapControllable
    public void setMaximumFps(int fps) {
        this.renderer.setMaximumFps(fps);
    }

    @Override // com.mapbox.maps.MapControllable
    public void setOnFpsChangedListener(@NotNull OnFpsChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.renderer.setOnFpsChangedListener(listener);
    }

    public final void setScreenRefreshRate$sdk_publicRelease(int refreshRate) {
        if (refreshRate <= 0) {
            MapboxLogger.logE(TAG, "Screen refresh rate could not be <= 0! Setting max fps and fps counter will not work properly.");
        } else {
            this.renderer.getRenderThread$sdk_publicRelease().setScreenRefreshRate(refreshRate);
        }
    }

    @Override // com.mapbox.maps.MapControllable
    @Nullable
    public Bitmap snapshot() {
        return this.renderer.snapshot();
    }

    @Override // com.mapbox.maps.MapControllable
    public void snapshot(@NotNull MapView.OnSnapshotReady listener) {
        Intrinsics.j(listener, "listener");
        this.renderer.snapshot(listener);
    }

    @VisibleForTesting(otherwise = 5)
    public MapController(@NotNull MapboxRenderer renderer, @NotNull NativeObserver nativeObserver, @NotNull MapInitOptions mapInitOptions, @Nullable ContextMode contextMode, @NotNull final MapInterface nativeMap, @NotNull MapboxMap mapboxMap, @NotNull final MapPluginRegistry pluginRegistry, @NotNull OnStyleDataLoadedListener onStyleLoadingFinishedListener) {
        Intrinsics.j(renderer, "renderer");
        Intrinsics.j(nativeObserver, "nativeObserver");
        Intrinsics.j(mapInitOptions, "mapInitOptions");
        Intrinsics.j(nativeMap, "nativeMap");
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(pluginRegistry, "pluginRegistry");
        Intrinsics.j(onStyleLoadingFinishedListener, "onStyleLoadingFinishedListener");
        this.lifecycleState = LifecycleState.STATE_STOPPED;
        this.renderer = renderer;
        this.nativeObserver = nativeObserver;
        this.mapInitOptions = mapInitOptions;
        this.contextMode = contextMode;
        this.nativeMap = nativeMap;
        this.mapboxMap = mapboxMap;
        this.pluginRegistry = pluginRegistry;
        this.onCameraChangedListener = new OnCameraChangeListener() { // from class: com.mapbox.maps.e
            @Override // com.mapbox.maps.plugin.delegates.listeners.OnCameraChangeListener
            public final void onCameraChanged(CameraChangedEventData cameraChangedEventData) {
                MapController.m1820_init_$lambda4(pluginRegistry, nativeMap, cameraChangedEventData);
            }
        };
        this.onStyleDataLoadedListener = onStyleLoadingFinishedListener;
    }
}
