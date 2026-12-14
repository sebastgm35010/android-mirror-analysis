package com.mapbox.maps.plugin;

import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.Style;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.module.MapTelemetry;
import com.mapbox.maps.plugin.delegates.MapAttributionDelegate;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate;
import com.mapbox.maps.plugin.delegates.MapListenerDelegate;
import com.mapbox.maps.plugin.delegates.MapPluginProviderDelegate;
import com.mapbox.maps.plugin.delegates.MapProjectionDelegate;
import com.mapbox.maps.plugin.delegates.MapStyleStateDelegate;
import com.mapbox.maps.plugin.delegates.MapTransformDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001c\u00104\u001a\u0002052\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020507H\u0016R\u001b\u0010\t\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020$8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u000e\u001a\u0004\b%\u0010&R\u001b\u0010(\u001a\u00020)8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u000e\u001a\u0004\b*\u0010+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001b\u0010/\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u000e\u001a\u0004\b1\u00102¨\u00069"}, d2 = {"Lcom/mapbox/maps/plugin/MapDelegateProviderImpl;", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "mapController", "Lcom/mapbox/maps/MapController;", "telemetry", "Lcom/mapbox/maps/module/MapTelemetry;", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/maps/MapController;Lcom/mapbox/maps/module/MapTelemetry;)V", "mapAttributionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "getMapAttributionDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapAttributionDelegate;", "mapAttributionDelegate$delegate", "Lkotlin/Lazy;", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "getMapCameraManagerDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapCameraManagerDelegate$delegate", "mapFeatureQueryDelegate", "Lcom/mapbox/maps/plugin/delegates/MapFeatureQueryDelegate;", "getMapFeatureQueryDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapFeatureQueryDelegate;", "mapFeatureQueryDelegate$delegate", "mapListenerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapListenerDelegate;", "getMapListenerDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapListenerDelegate;", "mapListenerDelegate$delegate", "mapPluginProviderDelegate", "Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "getMapPluginProviderDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapPluginProviderDelegate;", "mapPluginProviderDelegate$delegate", "mapProjectionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "getMapProjectionDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "mapProjectionDelegate$delegate", "mapTransformDelegate", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "getMapTransformDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "mapTransformDelegate$delegate", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "styleStateDelegate", "Lcom/mapbox/maps/plugin/delegates/MapStyleStateDelegate;", "getStyleStateDelegate", "()Lcom/mapbox/maps/plugin/delegates/MapStyleStateDelegate;", "styleStateDelegate$delegate", "getStyle", "", "callback", "Lkotlin/Function1;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapDelegateProviderImpl implements MapDelegateProvider {

    /* JADX INFO: renamed from: mapAttributionDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapAttributionDelegate;

    /* JADX INFO: renamed from: mapCameraManagerDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapCameraManagerDelegate;

    /* JADX INFO: renamed from: mapFeatureQueryDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapFeatureQueryDelegate;

    /* JADX INFO: renamed from: mapListenerDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapListenerDelegate;

    /* JADX INFO: renamed from: mapPluginProviderDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapPluginProviderDelegate;

    /* JADX INFO: renamed from: mapProjectionDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapProjectionDelegate;

    /* JADX INFO: renamed from: mapTransformDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapTransformDelegate;

    @NotNull
    private final MapboxMap mapboxMap;

    /* JADX INFO: renamed from: styleStateDelegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy styleStateDelegate;

    public MapDelegateProviderImpl(@NotNull MapboxMap mapboxMap, @NotNull final MapController mapController, @NotNull final MapTelemetry telemetry) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(mapController, "mapController");
        Intrinsics.j(telemetry, "telemetry");
        this.mapboxMap = mapboxMap;
        this.mapCameraManagerDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapCameraManagerDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
        this.mapProjectionDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapProjectionDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
        this.mapTransformDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapTransformDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
        this.mapAttributionDelegate = LazyKt__LazyJVMKt.b(new Function0<MapAttributionDelegateImpl>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapAttributionDelegate$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapAttributionDelegateImpl invoke() {
                return new MapAttributionDelegateImpl(this.this$0.getMapboxMap(), telemetry);
            }
        });
        this.mapFeatureQueryDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapFeatureQueryDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
        this.mapPluginProviderDelegate = LazyKt__LazyJVMKt.b(new Function0<MapController>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapPluginProviderDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapController invoke() {
                return mapController;
            }
        });
        this.mapListenerDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$mapListenerDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
        this.styleStateDelegate = LazyKt__LazyJVMKt.b(new Function0<MapboxMap>() { // from class: com.mapbox.maps.plugin.MapDelegateProviderImpl$styleStateDelegate$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MapboxMap invoke() {
                return this.this$0.getMapboxMap();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getStyle$lambda-0, reason: not valid java name */
    public static final void m1859getStyle$lambda0(Function1 callback, Style style) {
        Intrinsics.j(callback, "$callback");
        Intrinsics.j(style, "style");
        callback.invoke(style);
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapAttributionDelegate getMapAttributionDelegate() {
        return (MapAttributionDelegate) this.mapAttributionDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapCameraManagerDelegate getMapCameraManagerDelegate() {
        return (MapCameraManagerDelegate) this.mapCameraManagerDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapFeatureQueryDelegate getMapFeatureQueryDelegate() {
        return (MapFeatureQueryDelegate) this.mapFeatureQueryDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapListenerDelegate getMapListenerDelegate() {
        return (MapListenerDelegate) this.mapListenerDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapPluginProviderDelegate getMapPluginProviderDelegate() {
        return (MapPluginProviderDelegate) this.mapPluginProviderDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapProjectionDelegate getMapProjectionDelegate() {
        return (MapProjectionDelegate) this.mapProjectionDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapTransformDelegate getMapTransformDelegate() {
        return (MapTransformDelegate) this.mapTransformDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final MapboxMap getMapboxMap() {
        return this.mapboxMap;
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    public void getStyle(@NotNull final Function1<? super StyleInterface, Unit> callback) {
        Intrinsics.j(callback, "callback");
        this.mapboxMap.getStyle(new Style.OnStyleLoaded() { // from class: com.mapbox.maps.plugin.a
            @Override // com.mapbox.maps.Style.OnStyleLoaded
            public final void onStyleLoaded(Style style) {
                MapDelegateProviderImpl.m1859getStyle$lambda0(callback, style);
            }
        });
    }

    @Override // com.mapbox.maps.plugin.delegates.MapDelegateProvider
    @NotNull
    public MapStyleStateDelegate getStyleStateDelegate() {
        return (MapStyleStateDelegate) this.styleStateDelegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }
}
