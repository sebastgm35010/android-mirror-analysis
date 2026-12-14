package com.mapbox.maps.plugin.locationcomponent;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.QueryFeaturesCallback;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.delegates.MapFeatureQueryDelegate;
import com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimatorManager;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentAttributeParser;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentAttributeParser2;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings2;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020\u000bH\u0016J\u0010\u0010H\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0010H\u0016J\u0010\u0010I\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0015H\u0016J\b\u0010J\u001a\u00020EH\u0014J\b\u0010K\u001a\u00020EH\u0014J\"\u0010L\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020PH\u0016J7\u0010L\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u00072\b\u0010M\u001a\u0004\u0018\u00010N2\u0006\u0010O\u001a\u00020P2\u0006\u00102\u001a\u0002032\u0006\u00109\u001a\u00020:H\u0001¢\u0006\u0002\bQJ\b\u0010R\u001a\u00020EH\u0002J\n\u0010S\u001a\u0004\u0018\u000103H\u0016J\u0018\u0010T\u001a\u00020E2\u0006\u0010U\u001a\u0002012\u0006\u0010G\u001a\u00020VH\u0016J/\u0010W\u001a\u00020E2\n\u0010X\u001a\u00020Y\"\u00020-2\u0019\u0010Z\u001a\u0015\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E\u0018\u00010[¢\u0006\u0002\b]H\u0016J/\u0010^\u001a\u00020E2\n\u0010_\u001a\u00020Y\"\u00020-2\u0019\u0010Z\u001a\u0015\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E\u0018\u00010[¢\u0006\u0002\b]H\u0016J\u0010\u0010`\u001a\u00020E2\u0006\u0010\b\u001a\u00020\tH\u0016J<\u0010a\u001a\u00020E2\u0012\u0010b\u001a\n\u0012\u0006\b\u0001\u0012\u0002010c\"\u0002012\u0019\u0010Z\u001a\u0015\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E\u0018\u00010[¢\u0006\u0002\b]H\u0016¢\u0006\u0002\u0010dJ!\u0010e\u001a\u00020E2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E0[¢\u0006\u0002\b]H\u0016J!\u0010f\u001a\u00020E2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E0[¢\u0006\u0002\b]H\u0016J!\u0010g\u001a\u00020E2\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020E0[¢\u0006\u0002\b]H\u0016J\b\u0010h\u001a\u00020EH\u0016J\b\u0010i\u001a\u00020EH\u0016J\u0010\u0010j\u001a\u00020E2\u0006\u0010k\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020E2\u0006\u0010G\u001a\u00020\u000bH\u0016J\u0010\u0010n\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0010H\u0016J\u0010\u0010o\u001a\u00020E2\u0006\u0010G\u001a\u00020\u0015H\u0016J\u0010\u0010p\u001a\u00020E2\u0006\u00102\u001a\u000203H\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u00020\u00108\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u00020\u00158\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0094.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020 X\u0094.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u00020&8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0012\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0012\u0010/\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0004\n\u0002\u0010.R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R&\u00102\u001a\u0004\u0018\u0001038\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b4\u0010\u0004\u001a\u0004\b5\u00106\"\u0004\b7\u00108R&\u00109\u001a\u0004\u0018\u00010:8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b;\u0010\u0004\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000b0AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100AX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00150AX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006q"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPluginImpl;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPlugin2;", "Lcom/mapbox/maps/plugin/locationcomponent/LocationConsumer2;", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettingsBase2;", "()V", "context", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "indicatorAccuracyRadiusChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;", "getIndicatorAccuracyRadiusChangedListener$plugin_locationcomponent_publicRelease$annotations", "getIndicatorAccuracyRadiusChangedListener$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;", "indicatorBearingChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "getIndicatorBearingChangedListener$plugin_locationcomponent_publicRelease$annotations", "getIndicatorBearingChangedListener$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "indicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "getIndicatorPositionChangedListener$plugin_locationcomponent_publicRelease$annotations", "getIndicatorPositionChangedListener$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "internalSettings", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "getInternalSettings", "()Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "setInternalSettings", "(Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;)V", "internalSettings2", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "getInternalSettings2", "()Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "setInternalSettings2", "(Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;)V", "isLocationComponentActivated", "", "isLocationComponentActivated$plugin_locationcomponent_publicRelease$annotations", "isLocationComponentActivated$plugin_locationcomponent_publicRelease", "()Z", "setLocationComponentActivated$plugin_locationcomponent_publicRelease", "(Z)V", "lastIndicatorAccuracyRadius", "", "Ljava/lang/Double;", "lastIndicatorBearing", "lastIndicatorPosition", "Lcom/mapbox/geojson/Point;", "locationProvider", "Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "getLocationProvider$plugin_locationcomponent_publicRelease$annotations", "getLocationProvider$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;", "setLocationProvider$plugin_locationcomponent_publicRelease", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationProvider;)V", "locationPuckManager", "Lcom/mapbox/maps/plugin/locationcomponent/LocationPuckManager;", "getLocationPuckManager$plugin_locationcomponent_publicRelease$annotations", "getLocationPuckManager$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationPuckManager;", "setLocationPuckManager$plugin_locationcomponent_publicRelease", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationPuckManager;)V", "onIndicatorAccuracyRadiusChangedListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "onIndicatorBearingChangedListeners", "onIndicatorPositionChangedListeners", "activateLocationComponent", "", "addOnIndicatorAccuracyRadiusChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addOnIndicatorBearingChangedListener", "addOnIndicatorPositionChangedListener", "applySettings", "applySettings2", "bind", "attrs", "Landroid/util/AttributeSet;", "pixelRatio", "", "bind$plugin_locationcomponent_publicRelease", "deactivateLocationComponent", "getLocationProvider", "isLocatedAt", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "Lcom/mapbox/maps/plugin/locationcomponent/PuckLocatedAtPointListener;", "onAccuracyRadiusUpdated", "radius", "", "options", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "Lkotlin/ExtensionFunctionType;", "onBearingUpdated", "bearing", "onDelegateProvider", "onLocationUpdated", EasyDriveProp.LOC, "", "([Lcom/mapbox/geojson/Point;Lkotlin/jvm/functions/Function1;)V", "onPuckAccuracyRadiusAnimatorDefaultOptionsUpdated", "onPuckBearingAnimatorDefaultOptionsUpdated", "onPuckLocationAnimatorDefaultOptionsUpdated", "onStart", "onStop", "onStyleChanged", "styleDelegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "removeOnIndicatorAccuracyRadiusChangedListener", "removeOnIndicatorBearingChangedListener", "removeOnIndicatorPositionChangedListener", "setLocationProvider", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationComponentPluginImpl extends LocationComponentSettingsBase2 implements LocationComponentPlugin2, LocationConsumer2 {
    private WeakReference<Context> context;
    private MapDelegateProvider delegateProvider;
    protected LocationComponentSettings internalSettings;
    protected LocationComponentSettings2 internalSettings2;
    private boolean isLocationComponentActivated;

    @Nullable
    private Double lastIndicatorAccuracyRadius;

    @Nullable
    private Double lastIndicatorBearing;

    @Nullable
    private Point lastIndicatorPosition;

    @Nullable
    private LocationProvider locationProvider;

    @Nullable
    private LocationPuckManager locationPuckManager;

    @NotNull
    private final CopyOnWriteArraySet<OnIndicatorPositionChangedListener> onIndicatorPositionChangedListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<OnIndicatorBearingChangedListener> onIndicatorBearingChangedListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<OnIndicatorAccuracyRadiusChangedListener> onIndicatorAccuracyRadiusChangedListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final OnIndicatorPositionChangedListener indicatorPositionChangedListener = new OnIndicatorPositionChangedListener() { // from class: com.mapbox.maps.plugin.locationcomponent.c
        @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener
        public final void onIndicatorPositionChanged(Point point) {
            LocationComponentPluginImpl.m1924indicatorPositionChangedListener$lambda1(this.f45123a, point);
        }
    };

    @NotNull
    private final OnIndicatorBearingChangedListener indicatorBearingChangedListener = new OnIndicatorBearingChangedListener() { // from class: com.mapbox.maps.plugin.locationcomponent.d
        @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener
        public final void onIndicatorBearingChanged(double d7) {
            LocationComponentPluginImpl.m1923indicatorBearingChangedListener$lambda7(this.f45124a, d7);
        }
    };

    @NotNull
    private final OnIndicatorAccuracyRadiusChangedListener indicatorAccuracyRadiusChangedListener = new OnIndicatorAccuracyRadiusChangedListener() { // from class: com.mapbox.maps.plugin.locationcomponent.e
        @Override // com.mapbox.maps.plugin.locationcomponent.OnIndicatorAccuracyRadiusChangedListener
        public final void onIndicatorAccuracyRadiusChanged(double d7) {
            LocationComponentPluginImpl.m1922indicatorAccuracyRadiusChangedListener$lambda8(this.f45125a, d7);
        }
    };

    private final void activateLocationComponent() {
        if (getInternalSettings().getEnabled()) {
            MapDelegateProvider mapDelegateProvider = this.delegateProvider;
            if (mapDelegateProvider == null) {
                Intrinsics.B("delegateProvider");
                mapDelegateProvider = null;
            }
            mapDelegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationComponentPluginImpl.activateLocationComponent.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((StyleInterface) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull StyleInterface style) {
                    Intrinsics.j(style, "style");
                    LocationPuckManager locationPuckManager = LocationComponentPluginImpl.this.getLocationPuckManager();
                    if (locationPuckManager != null && locationPuckManager.isLayerInitialised() && LocationComponentPluginImpl.this.getIsLocationComponentActivated()) {
                        return;
                    }
                    if (LocationComponentPluginImpl.this.getLocationPuckManager() == null) {
                        LocationComponentPluginImpl locationComponentPluginImpl = LocationComponentPluginImpl.this;
                        LocationComponentSettings internalSettings = LocationComponentPluginImpl.this.getInternalSettings();
                        LocationComponentSettings2 internalSettings2 = LocationComponentPluginImpl.this.getInternalSettings2();
                        MapDelegateProvider mapDelegateProvider2 = LocationComponentPluginImpl.this.delegateProvider;
                        if (mapDelegateProvider2 == null) {
                            Intrinsics.B("delegateProvider");
                            mapDelegateProvider2 = null;
                        }
                        locationComponentPluginImpl.setLocationPuckManager$plugin_locationcomponent_publicRelease(new LocationPuckManager(internalSettings, internalSettings2, mapDelegateProvider2, new LocationComponentPositionManager(style, LocationComponentPluginImpl.this.getInternalSettings().getLayerAbove(), LocationComponentPluginImpl.this.getInternalSettings().getLayerBelow()), new LayerSourceProvider(), new PuckAnimatorManager(LocationComponentPluginImpl.this.getIndicatorPositionChangedListener(), LocationComponentPluginImpl.this.getIndicatorBearingChangedListener(), LocationComponentPluginImpl.this.getIndicatorAccuracyRadiusChangedListener(), style.getPixelRatio())));
                    }
                    LocationPuckManager locationPuckManager2 = LocationComponentPluginImpl.this.getLocationPuckManager();
                    if (locationPuckManager2 != null) {
                        locationPuckManager2.initialize(style);
                    }
                    LocationPuckManager locationPuckManager3 = LocationComponentPluginImpl.this.getLocationPuckManager();
                    if (locationPuckManager3 != null) {
                        locationPuckManager3.onStart();
                    }
                    LocationProvider locationProvider$plugin_locationcomponent_publicRelease = LocationComponentPluginImpl.this.getLocationProvider$plugin_locationcomponent_publicRelease();
                    if (locationProvider$plugin_locationcomponent_publicRelease != null) {
                        locationProvider$plugin_locationcomponent_publicRelease.registerLocationConsumer(LocationComponentPluginImpl.this);
                    }
                    LocationComponentPluginImpl.this.setLocationComponentActivated$plugin_locationcomponent_publicRelease(true);
                }
            });
        }
    }

    private final void deactivateLocationComponent() {
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager != null) {
            locationPuckManager.cleanUp();
        }
        this.locationPuckManager = null;
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider != null) {
            locationProvider.unRegisterLocationConsumer(this);
        }
        this.isLocationComponentActivated = false;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getIndicatorAccuracyRadiusChangedListener$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getIndicatorBearingChangedListener$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getIndicatorPositionChangedListener$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLocationProvider$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLocationPuckManager$plugin_locationcomponent_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: indicatorAccuracyRadiusChangedListener$lambda-8, reason: not valid java name */
    public static final void m1922indicatorAccuracyRadiusChangedListener$lambda8(LocationComponentPluginImpl this$0, double d7) {
        Intrinsics.j(this$0, "this$0");
        this$0.lastIndicatorAccuracyRadius = Double.valueOf(d7);
        Iterator<OnIndicatorAccuracyRadiusChangedListener> it = this$0.onIndicatorAccuracyRadiusChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onIndicatorAccuracyRadiusChanged(d7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: indicatorBearingChangedListener$lambda-7, reason: not valid java name */
    public static final void m1923indicatorBearingChangedListener$lambda7(LocationComponentPluginImpl this$0, double d7) {
        Intrinsics.j(this$0, "this$0");
        this$0.lastIndicatorBearing = Double.valueOf(d7);
        Iterator<OnIndicatorBearingChangedListener> it = this$0.onIndicatorBearingChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().onIndicatorBearingChanged(d7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: indicatorPositionChangedListener$lambda-1, reason: not valid java name */
    public static final void m1924indicatorPositionChangedListener$lambda1(LocationComponentPluginImpl this$0, Point it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.lastIndicatorPosition = it;
        Iterator<OnIndicatorPositionChangedListener> it2 = this$0.onIndicatorPositionChangedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().onIndicatorPositionChanged(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isLocatedAt$lambda-6, reason: not valid java name */
    public static final void m1925isLocatedAt$lambda6(PuckLocatedAtPointListener listener, Expected expected) {
        Intrinsics.j(listener, "$listener");
        Intrinsics.j(expected, "expected");
        List list = (List) expected.getValue();
        if (list != null) {
            if (!list.isEmpty()) {
                listener.onResult(true);
            } else {
                listener.onResult(false);
            }
        }
        String str = (String) expected.getError();
        if (str != null) {
            throw new MapboxLocationComponentException(str);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void isLocationComponentActivated$plugin_locationcomponent_publicRelease$annotations() {
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin2
    public void addOnIndicatorAccuracyRadiusChangedListener(@NotNull OnIndicatorAccuracyRadiusChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorAccuracyRadiusChangedListeners.add(listener);
        Double d7 = this.lastIndicatorAccuracyRadius;
        if (d7 == null) {
            return;
        }
        listener.onIndicatorAccuracyRadiusChanged(d7.doubleValue());
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void addOnIndicatorBearingChangedListener(@NotNull OnIndicatorBearingChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorBearingChangedListeners.add(listener);
        Double d7 = this.lastIndicatorBearing;
        if (d7 == null) {
            return;
        }
        listener.onIndicatorBearingChanged(d7.doubleValue());
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void addOnIndicatorPositionChangedListener(@NotNull OnIndicatorPositionChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorPositionChangedListeners.add(listener);
        Point point = this.lastIndicatorPosition;
        if (point == null) {
            return;
        }
        listener.onIndicatorPositionChanged(point);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase
    protected void applySettings() {
        if (getInternalSettings().getEnabled() && !this.isLocationComponentActivated) {
            WeakReference<Context> weakReference = this.context;
            if (weakReference == null) {
                Intrinsics.B("context");
                weakReference = null;
            }
            Context context = weakReference.get();
            if (context != null) {
                if (getLocationProvider$plugin_locationcomponent_publicRelease() == null) {
                    setLocationProvider$plugin_locationcomponent_publicRelease(new DefaultLocationProvider(context));
                }
                activateLocationComponent();
            }
        }
        if (!getInternalSettings().getEnabled()) {
            deactivateLocationComponent();
            return;
        }
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateSettings(getInternalSettings());
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase2
    protected void applySettings2() {
        if (getInternalSettings().getEnabled()) {
            LocationPuckManager locationPuckManager = this.locationPuckManager;
            if (locationPuckManager != null) {
                locationPuckManager.updateSettings2(getInternalSettings2());
            }
            LocationProvider locationProvider = this.locationProvider;
            DefaultLocationProvider defaultLocationProvider = locationProvider instanceof DefaultLocationProvider ? (DefaultLocationProvider) locationProvider : null;
            if (defaultLocationProvider == null) {
                return;
            }
            defaultLocationProvider.updatePuckBearingSource(getInternalSettings2().getPuckBearingSource());
        }
    }

    @Override // com.mapbox.maps.plugin.ContextBinder
    public void bind(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio) {
        Intrinsics.j(context, "context");
        this.context = new WeakReference<>(context);
        setInternalSettings(LocationComponentAttributeParser.INSTANCE.parseLocationComponentSettings(context, attrs, pixelRatio));
        setInternalSettings2(LocationComponentAttributeParser2.INSTANCE.parseLocationComponentSettings2(context, attrs, pixelRatio));
        if (getInternalSettings().getEnabled() && this.locationProvider == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.i(applicationContext, "context.applicationContext");
            DefaultLocationProvider defaultLocationProvider = new DefaultLocationProvider(applicationContext);
            defaultLocationProvider.updatePuckBearingSource(getInternalSettings2().getPuckBearingSource());
            Unit unit = Unit.f48771a;
            this.locationProvider = defaultLocationProvider;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void bind$plugin_locationcomponent_publicRelease(@NotNull Context context, @Nullable AttributeSet attrs, float pixelRatio, @NotNull LocationProvider locationProvider, @NotNull LocationPuckManager locationPuckManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(locationProvider, "locationProvider");
        Intrinsics.j(locationPuckManager, "locationPuckManager");
        this.context = new WeakReference<>(context);
        setInternalSettings(LocationComponentAttributeParser.INSTANCE.parseLocationComponentSettings(context, attrs, pixelRatio));
        setInternalSettings2(LocationComponentAttributeParser2.INSTANCE.parseLocationComponentSettings2(context, attrs, pixelRatio));
        this.locationProvider = locationProvider;
        this.locationPuckManager = locationPuckManager;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        LocationComponentPlugin2.DefaultImpls.cleanup(this);
    }

    @NotNull
    /* JADX INFO: renamed from: getIndicatorAccuracyRadiusChangedListener$plugin_locationcomponent_publicRelease, reason: from getter */
    public final OnIndicatorAccuracyRadiusChangedListener getIndicatorAccuracyRadiusChangedListener() {
        return this.indicatorAccuracyRadiusChangedListener;
    }

    @NotNull
    /* JADX INFO: renamed from: getIndicatorBearingChangedListener$plugin_locationcomponent_publicRelease, reason: from getter */
    public final OnIndicatorBearingChangedListener getIndicatorBearingChangedListener() {
        return this.indicatorBearingChangedListener;
    }

    @NotNull
    /* JADX INFO: renamed from: getIndicatorPositionChangedListener$plugin_locationcomponent_publicRelease, reason: from getter */
    public final OnIndicatorPositionChangedListener getIndicatorPositionChangedListener() {
        return this.indicatorPositionChangedListener;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase
    @NotNull
    protected LocationComponentSettings getInternalSettings() {
        LocationComponentSettings locationComponentSettings = this.internalSettings;
        if (locationComponentSettings != null) {
            return locationComponentSettings;
        }
        Intrinsics.B("internalSettings");
        return null;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase2
    @NotNull
    protected LocationComponentSettings2 getInternalSettings2() {
        LocationComponentSettings2 locationComponentSettings2 = this.internalSettings2;
        if (locationComponentSettings2 != null) {
            return locationComponentSettings2;
        }
        Intrinsics.B("internalSettings2");
        return null;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    @Nullable
    public LocationProvider getLocationProvider() {
        return this.locationProvider;
    }

    @Nullable
    public final LocationProvider getLocationProvider$plugin_locationcomponent_publicRelease() {
        return this.locationProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: getLocationPuckManager$plugin_locationcomponent_publicRelease, reason: from getter */
    public final LocationPuckManager getLocationPuckManager() {
        return this.locationPuckManager;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        LocationComponentPlugin2.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void isLocatedAt(@NotNull Point point, @NotNull final PuckLocatedAtPointListener listener) {
        Intrinsics.j(point, "point");
        Intrinsics.j(listener, "listener");
        MapDelegateProvider mapDelegateProvider = this.delegateProvider;
        if (mapDelegateProvider == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider = null;
        }
        MapFeatureQueryDelegate mapFeatureQueryDelegate = mapDelegateProvider.getMapFeatureQueryDelegate();
        MapDelegateProvider mapDelegateProvider2 = this.delegateProvider;
        if (mapDelegateProvider2 == null) {
            Intrinsics.B("delegateProvider");
            mapDelegateProvider2 = null;
        }
        mapFeatureQueryDelegate.queryRenderedFeatures(new RenderedQueryGeometry(mapDelegateProvider2.getMapCameraManagerDelegate().pixelForCoordinate(point)), new RenderedQueryOptions(kotlin.collections.f.n(LocationComponentConstants.LOCATION_INDICATOR_LAYER, LocationComponentConstants.MODEL_LAYER), null), new QueryFeaturesCallback() { // from class: com.mapbox.maps.plugin.locationcomponent.f
            @Override // com.mapbox.maps.QueryFeaturesCallback
            public final void run(Expected expected) {
                LocationComponentPluginImpl.m1925isLocatedAt$lambda6(listener, expected);
            }
        });
    }

    /* JADX INFO: renamed from: isLocationComponentActivated$plugin_locationcomponent_publicRelease, reason: from getter */
    public final boolean getIsLocationComponentActivated() {
        return this.isLocationComponentActivated;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer2
    public void onAccuracyRadiusUpdated(@NotNull double[] radius, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(radius, "radius");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateAccuracyRadius(Arrays.copyOf(radius, radius.length), options);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
    public void onBearingUpdated(@NotNull double[] bearing, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(bearing, "bearing");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        LocationPuckManager.updateCurrentBearing$default(locationPuckManager, Arrays.copyOf(bearing, bearing.length), options, false, 4, null);
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.delegateProvider = delegateProvider;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
    public void onLocationUpdated(@NotNull Point[] location, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(location, "location");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateCurrentPosition((Point[]) Arrays.copyOf(location, location.length), options);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer2
    public void onPuckAccuracyRadiusAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(options, "options");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateAccuracyRadiusAnimator(options);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
    public void onPuckBearingAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(options, "options");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateBearingAnimator(options);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationConsumer
    public void onPuckLocationAnimatorDefaultOptionsUpdated(@NotNull Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(options, "options");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateLocationAnimator(options);
    }

    @Override // com.mapbox.maps.plugin.LifecyclePlugin
    public void onStart() {
        activateLocationComponent();
    }

    @Override // com.mapbox.maps.plugin.LifecyclePlugin
    public void onStop() {
        this.isLocationComponentActivated = false;
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager != null) {
            locationPuckManager.onStop();
        }
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider == null) {
            return;
        }
        locationProvider.unRegisterLocationConsumer(this);
    }

    @Override // com.mapbox.maps.plugin.MapStyleObserverPlugin
    public void onStyleChanged(@NotNull StyleInterface styleDelegate) {
        Intrinsics.j(styleDelegate, "styleDelegate");
        LocationPuckManager locationPuckManager = this.locationPuckManager;
        if (locationPuckManager == null) {
            return;
        }
        locationPuckManager.updateStyle(styleDelegate);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin2
    public void removeOnIndicatorAccuracyRadiusChangedListener(@NotNull OnIndicatorAccuracyRadiusChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorAccuracyRadiusChangedListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void removeOnIndicatorBearingChangedListener(@NotNull OnIndicatorBearingChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorBearingChangedListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void removeOnIndicatorPositionChangedListener(@NotNull OnIndicatorPositionChangedListener listener) {
        Intrinsics.j(listener, "listener");
        this.onIndicatorPositionChangedListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase
    protected void setInternalSettings(@NotNull LocationComponentSettings locationComponentSettings) {
        Intrinsics.j(locationComponentSettings, "<set-?>");
        this.internalSettings = locationComponentSettings;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettingsBase2
    protected void setInternalSettings2(@NotNull LocationComponentSettings2 locationComponentSettings2) {
        Intrinsics.j(locationComponentSettings2, "<set-?>");
        this.internalSettings2 = locationComponentSettings2;
    }

    public final void setLocationComponentActivated$plugin_locationcomponent_publicRelease(boolean z6) {
        this.isLocationComponentActivated = z6;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.LocationComponentPlugin
    public void setLocationProvider(@NotNull LocationProvider locationProvider) {
        Intrinsics.j(locationProvider, "locationProvider");
        LocationProvider locationProvider2 = this.locationProvider;
        if (locationProvider2 != null) {
            locationProvider2.unRegisterLocationConsumer(this);
        }
        this.locationProvider = locationProvider;
        if (this.isLocationComponentActivated) {
            locationProvider.registerLocationConsumer(this);
        }
    }

    public final void setLocationProvider$plugin_locationcomponent_publicRelease(@Nullable LocationProvider locationProvider) {
        this.locationProvider = locationProvider;
    }

    public final void setLocationPuckManager$plugin_locationcomponent_publicRelease(@Nullable LocationPuckManager locationPuckManager) {
        this.locationPuckManager = locationPuckManager;
    }
}
