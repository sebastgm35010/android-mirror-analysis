package com.mapbox.maps;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mapbox.annotation.module.MapboxModuleType;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.FlushOperationResultCallback;
import com.mapbox.common.TelemetryService;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.maps.module.MapTelemetry;
import com.mapbox.maps.plugin.MapDelegateProviderImpl;
import com.mapbox.maps.plugin.MapPluginRegistry;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J+\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010%\u001a\u00020&H\u0002¢\u0006\u0002\u0010'J\f\u0010(\u001a\u00020\u000e*\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mapbox/maps/MapProvider;", "", "()V", "mapTelemetry", "Lcom/mapbox/maps/module/MapTelemetry;", "flushPendingEvents", "", "accessToken", "", "getMapPluginRegistry", "Lcom/mapbox/maps/plugin/MapPluginRegistry;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "mapController", "Lcom/mapbox/maps/MapController;", "telemetry", "getMapTelemetryInstance", "context", "Landroid/content/Context;", "getMapboxMap", "nativeMap", "Lcom/mapbox/maps/MapInterface;", "nativeObserver", "Lcom/mapbox/maps/NativeObserver;", "pixelRatio", "", "getNativeMapCore", "mapView", "Lcom/mapbox/maps/MapView;", "getNativeMapWrapper", "mapInitOptions", "Lcom/mapbox/maps/MapInitOptions;", "mapClient", "Lcom/mapbox/maps/MapClient;", "paramsProvider", "", "Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "type", "Lcom/mapbox/annotation/module/MapboxModuleType;", "(Landroid/content/Context;Ljava/lang/String;Lcom/mapbox/annotation/module/MapboxModuleType;)[Lcom/mapbox/common/module/provider/ModuleProviderArgument;", "getController", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapProvider {

    @NotNull
    public static final MapProvider INSTANCE = new MapProvider();
    private static MapTelemetry mapTelemetry;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapboxModuleType.values().length];
            iArr[MapboxModuleType.MapTelemetry.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private MapProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: flushPendingEvents$lambda-2, reason: not valid java name */
    public static final void m1825flushPendingEvents$lambda2(Expected expected) {
        Intrinsics.j(expected, "expected");
        String str = (String) expected.getError();
        if (str == null) {
            return;
        }
        MapboxLogger.logE(MapController.TAG, Intrinsics.s("EventsService flush error: ", str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: flushPendingEvents$lambda-4, reason: not valid java name */
    public static final void m1826flushPendingEvents$lambda4(Expected expected) {
        Intrinsics.j(expected, "expected");
        String str = (String) expected.getError();
        if (str == null) {
            return;
        }
        MapboxLogger.logE(MapController.TAG, Intrinsics.s("TelemetryService flush error: ", str));
    }

    private final MapController getController(MapView mapView) {
        return mapView.getMapController$sdk_publicRelease();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getMapTelemetryInstance$lambda-0, reason: not valid java name */
    public static final void m1827getMapTelemetryInstance$lambda0() {
        MapTelemetry mapTelemetry2 = mapTelemetry;
        if (mapTelemetry2 == null) {
            Intrinsics.B("mapTelemetry");
            mapTelemetry2 = null;
        }
        mapTelemetry2.onAppUserTurnstileEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ModuleProviderArgument[] paramsProvider(Context context, String accessToken, MapboxModuleType type) {
        if (WhenMappings.$EnumSwitchMapping$0[type.ordinal()] == 1) {
            return new ModuleProviderArgument[]{new ModuleProviderArgument(Context.class, context.getApplicationContext()), new ModuleProviderArgument(String.class, accessToken)};
        }
        throw new IllegalArgumentException(Intrinsics.s(type.name(), " module is not supported by the Maps SDK"));
    }

    public final void flushPendingEvents(@NotNull String accessToken) {
        Intrinsics.j(accessToken, "accessToken");
        EventsServerOptions eventsServerOptions = new EventsServerOptions(accessToken, com.mapbox.maps.base.BuildConfig.MAPBOX_EVENTS_USER_AGENT, null);
        EventsService.getOrCreate(eventsServerOptions).flush(new FlushOperationResultCallback() { // from class: com.mapbox.maps.f
            @Override // com.mapbox.common.FlushOperationResultCallback
            public final void run(Expected expected) {
                MapProvider.m1825flushPendingEvents$lambda2(expected);
            }
        });
        TelemetryService.getOrCreate(eventsServerOptions).flush(new FlushOperationResultCallback() { // from class: com.mapbox.maps.g
            @Override // com.mapbox.common.FlushOperationResultCallback
            public final void run(Expected expected) {
                MapProvider.m1826flushPendingEvents$lambda4(expected);
            }
        });
    }

    @NotNull
    public final MapPluginRegistry getMapPluginRegistry(@NotNull MapboxMap mapboxMap, @NotNull MapController mapController, @NotNull MapTelemetry telemetry) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(mapController, "mapController");
        Intrinsics.j(telemetry, "telemetry");
        return new MapPluginRegistry(new MapDelegateProviderImpl(mapboxMap, mapController, telemetry));
    }

    @NotNull
    public final MapTelemetry getMapTelemetryInstance(@NotNull final Context context, @NotNull final String accessToken) {
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        if (mapTelemetry == null) {
            mapTelemetry = (MapTelemetry) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.MapTelemetry, new Function1<MapboxModuleType, ModuleProviderArgument[]>() { // from class: com.mapbox.maps.MapProvider.getMapTelemetryInstance.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType it) {
                    Intrinsics.j(it, "it");
                    return MapProvider.INSTANCE.paramsProvider(context, accessToken, MapboxModuleType.MapTelemetry);
                }
            });
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mapbox.maps.h
            @Override // java.lang.Runnable
            public final void run() {
                MapProvider.m1827getMapTelemetryInstance$lambda0();
            }
        });
        MapTelemetry mapTelemetry2 = mapTelemetry;
        if (mapTelemetry2 != null) {
            return mapTelemetry2;
        }
        Intrinsics.B("mapTelemetry");
        return null;
    }

    @NotNull
    public final MapboxMap getMapboxMap(@NotNull MapInterface nativeMap, @NotNull NativeObserver nativeObserver, float pixelRatio) {
        Intrinsics.j(nativeMap, "nativeMap");
        Intrinsics.j(nativeObserver, "nativeObserver");
        return new MapboxMap(nativeMap, nativeObserver, pixelRatio);
    }

    @NotNull
    public final MapInterface getNativeMapCore(@NotNull MapView mapView) {
        Intrinsics.j(mapView, "mapView");
        return ((NativeMapImpl) getController(mapView).getNativeMap()).getMap();
    }

    @NotNull
    public final MapInterface getNativeMapWrapper(@NotNull MapInitOptions mapInitOptions, @NotNull MapClient mapClient) {
        Intrinsics.j(mapInitOptions, "mapInitOptions");
        Intrinsics.j(mapClient, "mapClient");
        return new NativeMapImpl(new Map(mapClient, mapInitOptions.getMapOptions(), mapInitOptions.getResourceOptions()));
    }
}
