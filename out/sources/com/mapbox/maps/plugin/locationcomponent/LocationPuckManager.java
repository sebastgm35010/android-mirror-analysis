package com.mapbox.maps.plugin.locationcomponent;

import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.LocationPuck;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.LocationPuck3D;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimatorManager;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.DoubleSpreadBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\n\b\u0000\u0018\u0000 h2\u00020\u0001:\u0001hB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ5\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020A2\u001b\b\u0002\u0010B\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u000204\u0018\u000103¢\u0006\u0002\bD2\u0006\u0010E\u001a\u00020\u0010H\u0007J\u0006\u0010F\u001a\u000204J\u0018\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0018H\u0002J\u0006\u0010L\u001a\u000204J\u000e\u0010M\u001a\u0002042\u0006\u0010N\u001a\u00020OJ\u0006\u0010P\u001a\u00020\u0010J\u0010\u0010K\u001a\u00020\u00182\u0006\u0010Q\u001a\u00020\u0018H\u0002J\u0006\u0010R\u001a\u000204J\u0006\u0010S\u001a\u000204J\u0010\u0010T\u001a\u0002042\b\b\u0002\u0010E\u001a\u00020\u0010J\u0015\u0010U\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\bVJ/\u0010W\u001a\u0002042\n\u0010X\u001a\u00020A\"\u00020\u00182\u001b\b\u0002\u0010B\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u000204\u0018\u000103¢\u0006\u0002\bDJ\u001f\u0010Y\u001a\u0002042\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020403¢\u0006\u0002\bDJ\u001f\u0010[\u001a\u0002042\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020403¢\u0006\u0002\bDJ9\u0010\\\u001a\u0002042\n\u0010@\u001a\u00020A\"\u00020\u00182\u001b\b\u0002\u0010B\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u000204\u0018\u000103¢\u0006\u0002\bD2\b\b\u0002\u0010E\u001a\u00020\u0010J<\u0010]\u001a\u0002042\u0012\u0010^\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0_\"\u00020 2\u001b\b\u0002\u0010B\u001a\u0015\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u000204\u0018\u000103¢\u0006\u0002\bD¢\u0006\u0002\u0010`J\u001f\u0010a\u001a\u0002042\u0017\u0010Z\u001a\u0013\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020403¢\u0006\u0002\bDJ\u0015\u0010b\u001a\u0002042\u0006\u0010X\u001a\u00020\u0018H\u0001¢\u0006\u0002\bcJ\u000e\u0010d\u001a\u0002042\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010e\u001a\u0002042\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010f\u001a\u0002042\u0006\u0010N\u001a\u00020OJ\f\u0010g\u001a\u00020\u0010*\u00020OH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00108\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00188\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR&\u0010\u001f\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R,\u0010'\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00188\u0000@@X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b(\u0010\u0012\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010+\u001a\u00020,8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00106\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020403X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006i"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationPuckManager;", "", "settings", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "settings2", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "delegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "positionManager", "Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPositionManager;", "layerSourceProvider", "Lcom/mapbox/maps/plugin/locationcomponent/LayerSourceProvider;", "animationManager", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimatorManager;", "(Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;Lcom/mapbox/maps/plugin/locationcomponent/LocationComponentPositionManager;Lcom/mapbox/maps/plugin/locationcomponent/LayerSourceProvider;Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimatorManager;)V", "isHidden", "", "isHidden$plugin_locationcomponent_publicRelease$annotations", "()V", "isHidden$plugin_locationcomponent_publicRelease", "()Z", "setHidden$plugin_locationcomponent_publicRelease", "(Z)V", "lastAccuracyRadius", "", "lastBearing", "getLastBearing$plugin_locationcomponent_publicRelease$annotations", "getLastBearing$plugin_locationcomponent_publicRelease", "()D", "setLastBearing$plugin_locationcomponent_publicRelease", "(D)V", "lastLocation", "Lcom/mapbox/geojson/Point;", "getLastLocation$plugin_locationcomponent_publicRelease$annotations", "getLastLocation$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/geojson/Point;", "setLastLocation$plugin_locationcomponent_publicRelease", "(Lcom/mapbox/geojson/Point;)V", EasyDriveProp.VALUE, "lastMercatorScale", "getLastMercatorScale$plugin_locationcomponent_publicRelease$annotations", "getLastMercatorScale$plugin_locationcomponent_publicRelease", "setLastMercatorScale$plugin_locationcomponent_publicRelease", "locationLayerRenderer", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "getLocationLayerRenderer$plugin_locationcomponent_publicRelease$annotations", "getLocationLayerRenderer$plugin_locationcomponent_publicRelease", "()Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "setLocationLayerRenderer$plugin_locationcomponent_publicRelease", "(Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;)V", "onAccuracyRadiusUpdated", "Lkotlin/Function1;", "", "onBearingUpdated", "onLocationUpdated", "getSettings", "()Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "setSettings", "(Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;)V", "getSettings2", "()Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "setSettings2", "(Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;)V", "animateToBearing", "bearings", "", "options", "Landroid/animation/ValueAnimator;", "Lkotlin/ExtensionFunctionType;", "forceUpdate", "cleanUp", "get3DPuckScaleExpression", "Lcom/mapbox/bindgen/Value;", "puck", "Lcom/mapbox/maps/plugin/LocationPuck3D;", "mercatorScale", "hide", "initialize", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/extension/style/StyleInterface;", "isLayerInitialised", com.umeng.analytics.pro.f.C, "onStart", "onStop", "show", "styleScaling", "styleScaling$plugin_locationcomponent_publicRelease", "updateAccuracyRadius", "radius", "updateAccuracyRadiusAnimator", V6FeatureType.BLOCK, "updateBearingAnimator", "updateCurrentBearing", "updateCurrentPosition", "points", "", "([Lcom/mapbox/geojson/Point;Lkotlin/jvm/functions/Function1;)V", "updateLocationAnimator", "updateMaxPulsingRadiusToFollowAccuracyRing", "updateMaxPulsingRadiusToFollowAccuracyRing$plugin_locationcomponent_publicRelease", "updateSettings", "updateSettings2", "updateStyle", "isGlobeProjection", "Companion", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LocationPuckManager {

    @Deprecated
    public static final double BEARING_UPDATE_THRESHOLD = 0.01d;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final double LATITUDE_MAX = 85.0511287798066d;

    @Deprecated
    public static final double MAX_ZOOM = 22.0d;

    @Deprecated
    public static final double MERCATOR_SCALE_THRESHOLD = 0.01d;

    @Deprecated
    public static final double MIN_ZOOM = 0.5d;

    @Deprecated
    public static final double PUCK_3D_EXPONENTIAL_EXPRESSION_BASE = 0.5d;

    @NotNull
    private final PuckAnimatorManager animationManager;

    @NotNull
    private final MapDelegateProvider delegateProvider;
    private boolean isHidden;
    private double lastAccuracyRadius;
    private double lastBearing;

    @Nullable
    private Point lastLocation;
    private double lastMercatorScale;

    @NotNull
    private final LayerSourceProvider layerSourceProvider;

    @NotNull
    private LocationLayerRenderer locationLayerRenderer;

    @NotNull
    private final Function1<Double, Unit> onAccuracyRadiusUpdated;

    @NotNull
    private final Function1<Double, Unit> onBearingUpdated;

    @NotNull
    private final Function1<Point, Unit> onLocationUpdated;

    @NotNull
    private final LocationComponentPositionManager positionManager;

    @NotNull
    private LocationComponentSettings settings;

    @NotNull
    private LocationComponentSettings2 settings2;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/LocationPuckManager$Companion;", "", "()V", "BEARING_UPDATE_THRESHOLD", "", "LATITUDE_MAX", "MAX_ZOOM", "MERCATOR_SCALE_THRESHOLD", "MIN_ZOOM", "PUCK_3D_EXPONENTIAL_EXPRESSION_BASE", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public LocationPuckManager(@NotNull LocationComponentSettings settings, @NotNull LocationComponentSettings2 settings2, @NotNull MapDelegateProvider delegateProvider, @NotNull LocationComponentPositionManager positionManager, @NotNull LayerSourceProvider layerSourceProvider, @NotNull PuckAnimatorManager animationManager) {
        LocationLayerRenderer modelLayerRenderer;
        Intrinsics.j(settings, "settings");
        Intrinsics.j(settings2, "settings2");
        Intrinsics.j(delegateProvider, "delegateProvider");
        Intrinsics.j(positionManager, "positionManager");
        Intrinsics.j(layerSourceProvider, "layerSourceProvider");
        Intrinsics.j(animationManager, "animationManager");
        this.settings = settings;
        this.settings2 = settings2;
        this.delegateProvider = delegateProvider;
        this.positionManager = positionManager;
        this.layerSourceProvider = layerSourceProvider;
        this.animationManager = animationManager;
        this.isHidden = true;
        this.lastMercatorScale = 1.0d;
        this.onLocationUpdated = new Function1<Point, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager$onLocationUpdated$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Point) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull final Point it) {
                Intrinsics.j(it, "it");
                this.this$0.setLastLocation$plugin_locationcomponent_publicRelease(it);
                if (this.this$0.getSettings().getLocationPuck() instanceof LocationPuck3D) {
                    MapDelegateProvider mapDelegateProvider = this.this$0.delegateProvider;
                    final LocationPuckManager locationPuckManager = this.this$0;
                    mapDelegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager$onLocationUpdated$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            double dLatitude = locationPuckManager.isGlobeProjection(style) ? locationPuckManager.delegateProvider.getMapCameraManagerDelegate().getCameraState().getCenter().latitude() : it.latitude();
                            LocationPuckManager locationPuckManager2 = locationPuckManager;
                            locationPuckManager2.setLastMercatorScale$plugin_locationcomponent_publicRelease(locationPuckManager2.mercatorScale(dLatitude));
                        }
                    });
                }
            }
        };
        this.lastBearing = delegateProvider.getMapCameraManagerDelegate().getCameraState().getBearing();
        this.onBearingUpdated = new Function1<Double, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager$onBearingUpdated$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).doubleValue());
                return Unit.f48771a;
            }

            public final void invoke(double d7) {
                this.this$0.setLastBearing$plugin_locationcomponent_publicRelease(d7);
            }
        };
        this.onAccuracyRadiusUpdated = new Function1<Double, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager$onAccuracyRadiusUpdated$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).doubleValue());
                return Unit.f48771a;
            }

            public final void invoke(double d7) {
                this.this$0.lastAccuracyRadius = d7;
            }
        };
        LocationPuck locationPuck = this.settings.getLocationPuck();
        if (locationPuck instanceof LocationPuck2D) {
            modelLayerRenderer = layerSourceProvider.getLocationIndicatorLayerRenderer((LocationPuck2D) locationPuck);
        } else {
            if (!(locationPuck instanceof LocationPuck3D)) {
                throw new NoWhenBranchMatchedException();
            }
            modelLayerRenderer = layerSourceProvider.getModelLayerRenderer((LocationPuck3D) locationPuck);
        }
        this.locationLayerRenderer = modelLayerRenderer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void animateToBearing$default(LocationPuckManager locationPuckManager, double[] dArr, Function1 function1, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        locationPuckManager.animateToBearing(dArr, function1, z6);
    }

    private final Value get3DPuckScaleExpression(LocationPuck3D puck, double mercatorScale) {
        double dPow = Math.pow(2.0d, 21.5d);
        String modelScaleExpression = puck.getModelScaleExpression();
        if (modelScaleExpression == null) {
            return new Value((List<Value>) kotlin.collections.f.g(new Value("interpolate"), new Value((List<Value>) kotlin.collections.f.g(new Value("exponential"), new Value(0.5d))), new Value((List<Value>) kotlin.collections.f.g(new Value("zoom"))), new Value(0.5d), new Value((List<Value>) kotlin.collections.f.g(new Value("literal"), new Value((List<Value>) kotlin.collections.f.g(new Value(((double) puck.getModelScale().get(0).floatValue()) * dPow * mercatorScale), new Value(((double) puck.getModelScale().get(1).floatValue()) * dPow * mercatorScale), new Value(dPow * ((double) puck.getModelScale().get(2).floatValue()) * mercatorScale))))), new Value(22.0d), new Value((List<Value>) kotlin.collections.f.g(new Value("literal"), new Value((List<Value>) kotlin.collections.f.g(new Value(((double) puck.getModelScale().get(0).floatValue()) * mercatorScale), new Value(((double) puck.getModelScale().get(1).floatValue()) * mercatorScale), new Value(((double) puck.getModelScale().get(2).floatValue()) * mercatorScale)))))));
        }
        Expected<String, Value> expectedFromJson = Value.fromJson(modelScaleExpression);
        Intrinsics.i(expectedFromJson, "fromJson(modelScaleExpression)");
        String error = expectedFromJson.getError();
        if (error != null) {
            throw new MapboxLocationComponentException(error);
        }
        Value value = expectedFromJson.getValue();
        if (value != null) {
            return value;
        }
        throw new MapboxLocationComponentException("Error in parsing expression.");
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLastBearing$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLastLocation$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLastMercatorScale$plugin_locationcomponent_publicRelease$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getLocationLayerRenderer$plugin_locationcomponent_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isGlobeProjection(StyleInterface styleInterface) {
        StylePropertyValue styleProjectionProperty = styleInterface.getStyleProjectionProperty("name");
        Intrinsics.i(styleProjectionProperty, "getStyleProjectionProperty(\"name\")");
        if (styleProjectionProperty.getKind() == StylePropertyValueKind.CONSTANT) {
            Object contents = styleProjectionProperty.getValue().getContents();
            if (contents == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            String upperCase = ((String) contents).toUpperCase(Locale.ROOT);
            Intrinsics.i(upperCase, "(this as java.lang.Strin….toUpperCase(Locale.ROOT)");
            if (Intrinsics.e(upperCase, "GLOBE")) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void isHidden$plugin_locationcomponent_publicRelease$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double mercatorScale(double lat) {
        return Math.cos((kotlin.ranges.d.l(lat, -85.0511287798066d, 85.0511287798066d) * 3.141592653589793d) / 180.0d);
    }

    public static /* synthetic */ void show$default(LocationPuckManager locationPuckManager, boolean z6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        locationPuckManager.show(z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateAccuracyRadius$default(LocationPuckManager locationPuckManager, double[] dArr, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        locationPuckManager.updateAccuracyRadius(dArr, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateCurrentBearing$default(LocationPuckManager locationPuckManager, double[] dArr, Function1 function1, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        locationPuckManager.updateCurrentBearing(dArr, function1, z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateCurrentPosition$default(LocationPuckManager locationPuckManager, Point[] pointArr, Function1 function1, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            function1 = null;
        }
        locationPuckManager.updateCurrentPosition(pointArr, function1);
    }

    @VisibleForTesting(otherwise = 2)
    public final void animateToBearing(@NotNull double[] bearings, @Nullable Function1<? super ValueAnimator, Unit> options, boolean forceUpdate) {
        Intrinsics.j(bearings, "bearings");
        if (forceUpdate || Math.abs(ArraysKt___ArraysKt.b0(bearings) - this.lastBearing) >= 0.01d) {
            DoubleSpreadBuilder doubleSpreadBuilder = new DoubleSpreadBuilder(2);
            doubleSpreadBuilder.g(this.lastBearing);
            doubleSpreadBuilder.a(bearings);
            double[] dArrI = doubleSpreadBuilder.i();
            this.animationManager.animateBearing(Arrays.copyOf(dArrI, dArrI.length), options);
        }
    }

    public final void cleanUp() {
        hide();
        this.animationManager.onStop();
        this.locationLayerRenderer.clearBitmaps();
        this.locationLayerRenderer.removeLayers();
    }

    /* JADX INFO: renamed from: getLastBearing$plugin_locationcomponent_publicRelease, reason: from getter */
    public final double getLastBearing() {
        return this.lastBearing;
    }

    @Nullable
    /* JADX INFO: renamed from: getLastLocation$plugin_locationcomponent_publicRelease, reason: from getter */
    public final Point getLastLocation() {
        return this.lastLocation;
    }

    /* JADX INFO: renamed from: getLastMercatorScale$plugin_locationcomponent_publicRelease, reason: from getter */
    public final double getLastMercatorScale() {
        return this.lastMercatorScale;
    }

    @NotNull
    /* JADX INFO: renamed from: getLocationLayerRenderer$plugin_locationcomponent_publicRelease, reason: from getter */
    public final LocationLayerRenderer getLocationLayerRenderer() {
        return this.locationLayerRenderer;
    }

    @NotNull
    public final LocationComponentSettings getSettings() {
        return this.settings;
    }

    @NotNull
    public final LocationComponentSettings2 getSettings2() {
        return this.settings2;
    }

    public final void hide() {
        this.isHidden = true;
        this.locationLayerRenderer.hide();
    }

    public final void initialize(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        if (this.locationLayerRenderer.isRendererInitialised()) {
            return;
        }
        this.animationManager.setUpdateListeners(this.onLocationUpdated, this.onBearingUpdated, this.onAccuracyRadiusUpdated);
        this.animationManager.setLocationLayerRenderer(this.locationLayerRenderer);
        this.animationManager.applyPulsingAnimationSettings(this.settings);
        this.animationManager.applySettings2(this.settings2);
        Point point = this.lastLocation;
        if (point != null) {
            updateCurrentPosition$default(this, new Point[]{point}, null, 2, null);
        }
        updateCurrentBearing$default(this, new double[]{this.lastBearing}, null, true, 2, null);
        this.locationLayerRenderer.addLayers(this.positionManager);
        this.locationLayerRenderer.initializeComponents(style);
        styleScaling$plugin_locationcomponent_publicRelease(this.settings);
        if (this.lastLocation == null || !this.settings.getEnabled()) {
            hide();
        } else {
            show(true);
        }
    }

    /* JADX INFO: renamed from: isHidden$plugin_locationcomponent_publicRelease, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    public final boolean isLayerInitialised() {
        return this.locationLayerRenderer.isRendererInitialised();
    }

    public final void onStart() {
        this.animationManager.onStart();
    }

    public final void onStop() {
        this.animationManager.onStop();
    }

    public final void setHidden$plugin_locationcomponent_publicRelease(boolean z6) {
        this.isHidden = z6;
    }

    public final void setLastBearing$plugin_locationcomponent_publicRelease(double d7) {
        this.lastBearing = d7;
    }

    public final void setLastLocation$plugin_locationcomponent_publicRelease(@Nullable Point point) {
        this.lastLocation = point;
    }

    public final void setLastMercatorScale$plugin_locationcomponent_publicRelease(double d7) {
        if (Math.abs(d7 - this.lastMercatorScale) > 0.01d) {
            this.lastMercatorScale = d7;
            LocationPuck locationPuck = this.settings.getLocationPuck();
            LocationPuck3D locationPuck3D = locationPuck instanceof LocationPuck3D ? (LocationPuck3D) locationPuck : null;
            if (locationPuck3D == null) {
                return;
            }
            getLocationLayerRenderer().styleScaling(get3DPuckScaleExpression(locationPuck3D, this.lastMercatorScale));
        }
    }

    public final void setLocationLayerRenderer$plugin_locationcomponent_publicRelease(@NotNull LocationLayerRenderer locationLayerRenderer) {
        Intrinsics.j(locationLayerRenderer, "<set-?>");
        this.locationLayerRenderer = locationLayerRenderer;
    }

    public final void setSettings(@NotNull LocationComponentSettings locationComponentSettings) {
        Intrinsics.j(locationComponentSettings, "<set-?>");
        this.settings = locationComponentSettings;
    }

    public final void setSettings2(@NotNull LocationComponentSettings2 locationComponentSettings2) {
        Intrinsics.j(locationComponentSettings2, "<set-?>");
        this.settings2 = locationComponentSettings2;
    }

    public final void show(boolean forceUpdate) {
        if (forceUpdate || this.isHidden) {
            this.isHidden = false;
            this.locationLayerRenderer.show();
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void styleScaling$plugin_locationcomponent_publicRelease(@NotNull LocationComponentSettings settings) {
        Intrinsics.j(settings, "settings");
        LocationPuck locationPuck = settings.getLocationPuck();
        if (!(locationPuck instanceof LocationPuck2D)) {
            if (locationPuck instanceof LocationPuck3D) {
                this.locationLayerRenderer.styleScaling(get3DPuckScaleExpression((LocationPuck3D) locationPuck, this.lastMercatorScale));
                return;
            }
            return;
        }
        String scaleExpression = ((LocationPuck2D) locationPuck).getScaleExpression();
        if (scaleExpression != null) {
            LocationLayerRenderer locationLayerRenderer = this.locationLayerRenderer;
            Expected<String, Value> expectedFromJson = Value.fromJson(scaleExpression);
            Intrinsics.i(expectedFromJson, "fromJson(scaleExpression)");
            String error = expectedFromJson.getError();
            if (error != null) {
                throw new MapboxLocationComponentException(error);
            }
            Value value = expectedFromJson.getValue();
            if (value == null) {
                throw new MapboxLocationComponentException("Error in parsing expression.");
            }
            locationLayerRenderer.styleScaling(value);
        }
    }

    public final void updateAccuracyRadius(@NotNull double[] radius, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(radius, "radius");
        DoubleSpreadBuilder doubleSpreadBuilder = new DoubleSpreadBuilder(2);
        doubleSpreadBuilder.g(this.lastAccuracyRadius);
        doubleSpreadBuilder.a(radius);
        double[] dArrI = doubleSpreadBuilder.i();
        this.animationManager.animateAccuracyRadius(Arrays.copyOf(dArrI, dArrI.length), options);
        updateMaxPulsingRadiusToFollowAccuracyRing$plugin_locationcomponent_publicRelease(ArraysKt___ArraysKt.b0(radius));
    }

    public final void updateAccuracyRadiusAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.animationManager.updateAccuracyRadiusAnimator(block);
    }

    public final void updateBearingAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.animationManager.updateBearingAnimator(block);
    }

    public final void updateCurrentBearing(@NotNull double[] bearings, @Nullable Function1<? super ValueAnimator, Unit> options, boolean forceUpdate) {
        Intrinsics.j(bearings, "bearings");
        if (this.settings2.getPuckBearingEnabled()) {
            this.animationManager.setPuckAnimationEnabled$plugin_locationcomponent_publicRelease(true);
            animateToBearing(bearings, options, forceUpdate);
        } else if (this.animationManager.getPuckAnimationEnabled$plugin_locationcomponent_publicRelease()) {
            animateToBearing(new double[]{0.0d}, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager.updateCurrentBearing.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((ValueAnimator) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull ValueAnimator animateToBearing) {
                    Intrinsics.j(animateToBearing, "$this$animateToBearing");
                    animateToBearing.setDuration(0L);
                    final LocationPuckManager locationPuckManager = LocationPuckManager.this;
                    animateToBearing.addListener(new Animator.AnimatorListener() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager$updateCurrentBearing$1$invoke$$inlined$doOnEnd$1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(@NotNull Animator animator) {
                            Intrinsics.j(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(@NotNull Animator animator) {
                            Intrinsics.j(animator, "animator");
                            locationPuckManager.animationManager.setPuckAnimationEnabled$plugin_locationcomponent_publicRelease(false);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(@NotNull Animator animator) {
                            Intrinsics.j(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(@NotNull Animator animator) {
                            Intrinsics.j(animator, "animator");
                        }
                    });
                }
            }, forceUpdate);
        }
    }

    public final void updateCurrentPosition(@NotNull Point[] points, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(points, "points");
        Point[] pointArr = null;
        if (this.settings.getEnabled()) {
            show$default(this, false, 1, null);
        }
        Point point = this.lastLocation;
        if (point != null) {
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.a(point);
            spreadBuilder.b(points);
            pointArr = (Point[]) spreadBuilder.d(new Point[spreadBuilder.c()]);
        }
        if (pointArr == null) {
            SpreadBuilder spreadBuilder2 = new SpreadBuilder(2);
            spreadBuilder2.b(points);
            spreadBuilder2.b(points);
            pointArr = (Point[]) spreadBuilder2.d(new Point[spreadBuilder2.c()]);
        }
        this.animationManager.animatePosition((Point[]) Arrays.copyOf(pointArr, pointArr.length), options);
    }

    public final void updateLocationAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.animationManager.updatePositionAnimator(block);
    }

    @VisibleForTesting(otherwise = 2)
    public final void updateMaxPulsingRadiusToFollowAccuracyRing$plugin_locationcomponent_publicRelease(double radius) {
        if (((int) this.settings.getPulsingMaxRadius()) == -1) {
            this.animationManager.updatePulsingRadius(radius / this.delegateProvider.getMapProjectionDelegate().getMetersPerPixelAtLatitude(this.delegateProvider.getMapCameraManagerDelegate().getCameraState().getCenter().latitude(), this.delegateProvider.getMapCameraManagerDelegate().getCameraState().getZoom()), this.settings);
        }
    }

    public final void updateSettings(@NotNull LocationComponentSettings settings) {
        LocationLayerRenderer modelLayerRenderer;
        Intrinsics.j(settings, "settings");
        this.settings = settings;
        this.positionManager.setLayerAbove$plugin_locationcomponent_publicRelease(settings.getLayerAbove());
        this.positionManager.setLayerBelow$plugin_locationcomponent_publicRelease(settings.getLayerBelow());
        this.locationLayerRenderer.clearBitmaps();
        this.locationLayerRenderer.removeLayers();
        LocationPuck locationPuck = settings.getLocationPuck();
        if (locationPuck instanceof LocationPuck2D) {
            modelLayerRenderer = this.layerSourceProvider.getLocationIndicatorLayerRenderer((LocationPuck2D) locationPuck);
        } else {
            if (!(locationPuck instanceof LocationPuck3D)) {
                throw new NoWhenBranchMatchedException();
            }
            modelLayerRenderer = this.layerSourceProvider.getModelLayerRenderer((LocationPuck3D) locationPuck);
        }
        this.locationLayerRenderer = modelLayerRenderer;
        this.delegateProvider.getStyle(new Function1<StyleInterface, Unit>() { // from class: com.mapbox.maps.plugin.locationcomponent.LocationPuckManager.updateSettings.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((StyleInterface) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull StyleInterface it) {
                Intrinsics.j(it, "it");
                LocationPuckManager.this.initialize(it);
            }
        });
    }

    public final void updateSettings2(@NotNull LocationComponentSettings2 settings2) {
        Intrinsics.j(settings2, "settings2");
        this.settings2 = settings2;
        this.animationManager.applySettings2(settings2);
    }

    public final void updateStyle(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.locationLayerRenderer.updateStyle(style);
        this.positionManager.updateStyle(style);
    }
}
