package com.mapbox.maps.plugin.locationcomponent.animators;

import android.animation.ValueAnimator;
import androidx.annotation.VisibleForTesting;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorAccuracyRadiusChangedListener;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorBearingChangedListener;
import com.mapbox.maps.plugin.locationcomponent.OnIndicatorPositionChangedListener;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings2;
import com.mapbox.maps.util.MathUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BG\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0013J-\u0010\u001c\u001a\u00020\u001d2\n\u0010\u001e\u001a\u00020\u001f\"\u00020 2\u0019\u0010!\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b$J-\u0010%\u001a\u00020\u001d2\n\u0010\u001e\u001a\u00020\u001f\"\u00020 2\u0019\u0010!\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b$J:\u0010&\u001a\u00020\u001d2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020(0'\"\u00020(2\u0019\u0010!\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d\u0018\u00010\"¢\u0006\u0002\b$¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,J\u000e\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020\u001dJ\u0006\u00101\u001a\u00020\u001dJ\u000e\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u000204JB\u00105\u001a\u00020\u001d2\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u001d0\"2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001d0\"2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001d0\"J\u001f\u00109\u001a\u00020\u001d2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b$J\u001f\u0010;\u001a\u00020\u001d2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b$J\u001f\u0010<\u001a\u00020\u001d2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b$J\u0016\u0010=\u001a\u00020\u001d2\u0006\u0010>\u001a\u00020 2\u0006\u0010+\u001a\u00020,R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00168@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimatorManager;", "", "indicatorPositionChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;", "indicatorBearingChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;", "indicatorAccuracyRadiusChangedListener", "Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;", "bearingAnimator", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckBearingAnimator;", "positionAnimator", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPositionAnimator;", "pulsingAnimator", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPulsingAnimator;", "radiusAnimator", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAccuracyRadiusAnimator;", "pixelRatio", "", "(Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckBearingAnimator;Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPositionAnimator;Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPulsingAnimator;Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAccuracyRadiusAnimator;F)V", "(Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorPositionChangedListener;Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorBearingChangedListener;Lcom/mapbox/maps/plugin/locationcomponent/OnIndicatorAccuracyRadiusChangedListener;F)V", "accuracyRadiusAnimator", EasyDriveProp.VALUE, "", "puckAnimationEnabled", "getPuckAnimationEnabled$plugin_locationcomponent_publicRelease", "()Z", "setPuckAnimationEnabled$plugin_locationcomponent_publicRelease", "(Z)V", "animateAccuracyRadius", "", "targets", "", "", "options", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "Lkotlin/ExtensionFunctionType;", "animateBearing", "animatePosition", "", "Lcom/mapbox/geojson/Point;", "([Lcom/mapbox/geojson/Point;Lkotlin/jvm/functions/Function1;)V", "applyPulsingAnimationSettings", "settings", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "applySettings2", "settings2", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings2;", "onStart", "onStop", "setLocationLayerRenderer", "renderer", "Lcom/mapbox/maps/plugin/locationcomponent/LocationLayerRenderer;", "setUpdateListeners", "onLocationUpdated", "onBearingUpdated", "onAccuracyRadiusUpdated", "updateAccuracyRadiusAnimator", V6FeatureType.BLOCK, "updateBearingAnimator", "updatePositionAnimator", "updatePulsingRadius", "target", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PuckAnimatorManager {

    @NotNull
    private PuckAccuracyRadiusAnimator accuracyRadiusAnimator;

    @NotNull
    private PuckBearingAnimator bearingAnimator;

    @NotNull
    private PuckPositionAnimator positionAnimator;

    @NotNull
    private PuckPulsingAnimator pulsingAnimator;

    public PuckAnimatorManager(@NotNull OnIndicatorPositionChangedListener indicatorPositionChangedListener, @NotNull OnIndicatorBearingChangedListener indicatorBearingChangedListener, @NotNull OnIndicatorAccuracyRadiusChangedListener indicatorAccuracyRadiusChangedListener, float f7) {
        Intrinsics.j(indicatorPositionChangedListener, "indicatorPositionChangedListener");
        Intrinsics.j(indicatorBearingChangedListener, "indicatorBearingChangedListener");
        Intrinsics.j(indicatorAccuracyRadiusChangedListener, "indicatorAccuracyRadiusChangedListener");
        this.bearingAnimator = new PuckBearingAnimator(indicatorBearingChangedListener);
        this.positionAnimator = new PuckPositionAnimator(indicatorPositionChangedListener);
        this.accuracyRadiusAnimator = new PuckAccuracyRadiusAnimator(indicatorAccuracyRadiusChangedListener);
        this.pulsingAnimator = new PuckPulsingAnimator(f7);
    }

    public final void animateAccuracyRadius(@NotNull double[] targets, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(targets, "targets");
        PuckAccuracyRadiusAnimator puckAccuracyRadiusAnimator = this.accuracyRadiusAnimator;
        Double[] dArrW = ArraysKt___ArraysJvmKt.w(targets);
        puckAccuracyRadiusAnimator.animate(Arrays.copyOf(dArrW, dArrW.length), options);
    }

    public final void animateBearing(@NotNull double[] targets, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(targets, "targets");
        PuckBearingAnimator puckBearingAnimator = this.bearingAnimator;
        Double[] dArrW = ArraysKt___ArraysJvmKt.w(MathUtils.INSTANCE.prepareOptimalBearingPath(targets));
        puckBearingAnimator.animate(Arrays.copyOf(dArrW, dArrW.length), options);
    }

    public final void animatePosition(@NotNull Point[] targets, @Nullable Function1<? super ValueAnimator, Unit> options) {
        Intrinsics.j(targets, "targets");
        this.positionAnimator.animate(Arrays.copyOf(targets, targets.length), options);
    }

    public final void applyPulsingAnimationSettings(@NotNull LocationComponentSettings settings) {
        Intrinsics.j(settings, "settings");
        PuckPulsingAnimator puckPulsingAnimator = this.pulsingAnimator;
        puckPulsingAnimator.setEnabled$plugin_locationcomponent_publicRelease(settings.getPulsingEnabled());
        puckPulsingAnimator.setMaxRadius(settings.getPulsingMaxRadius());
        puckPulsingAnimator.setPulsingColor(settings.getPulsingColor());
        if (settings.getPulsingEnabled()) {
            puckPulsingAnimator.animateInfinite();
        } else {
            puckPulsingAnimator.cancelRunning();
        }
    }

    public final void applySettings2(@NotNull LocationComponentSettings2 settings2) {
        Intrinsics.j(settings2, "settings2");
        PuckAccuracyRadiusAnimator puckAccuracyRadiusAnimator = this.accuracyRadiusAnimator;
        puckAccuracyRadiusAnimator.setEnabled$plugin_locationcomponent_publicRelease(settings2.getShowAccuracyRing());
        puckAccuracyRadiusAnimator.setAccuracyCircleColor$plugin_locationcomponent_publicRelease(settings2.getAccuracyRingColor());
        puckAccuracyRadiusAnimator.setAccuracyCircleBorderColor$plugin_locationcomponent_publicRelease(settings2.getAccuracyRingBorderColor());
    }

    public final boolean getPuckAnimationEnabled$plugin_locationcomponent_publicRelease() {
        return this.bearingAnimator.getEnabled();
    }

    public final void onStart() {
        if (this.pulsingAnimator.getEnabled()) {
            this.pulsingAnimator.animateInfinite();
        }
    }

    public final void onStop() {
        this.bearingAnimator.cancelRunning();
        this.positionAnimator.cancelRunning();
        this.pulsingAnimator.cancelRunning();
        this.accuracyRadiusAnimator.cancelRunning();
    }

    public final void setLocationLayerRenderer(@NotNull LocationLayerRenderer renderer) {
        Intrinsics.j(renderer, "renderer");
        this.bearingAnimator.setLocationLayerRenderer(renderer);
        this.positionAnimator.setLocationLayerRenderer(renderer);
        this.pulsingAnimator.setLocationLayerRenderer(renderer);
        this.accuracyRadiusAnimator.setLocationLayerRenderer(renderer);
    }

    public final void setPuckAnimationEnabled$plugin_locationcomponent_publicRelease(boolean z6) {
        this.bearingAnimator.setEnabled$plugin_locationcomponent_publicRelease(z6);
    }

    public final void setUpdateListeners(@NotNull Function1<? super Point, Unit> onLocationUpdated, @NotNull Function1<? super Double, Unit> onBearingUpdated, @NotNull Function1<? super Double, Unit> onAccuracyRadiusUpdated) {
        Intrinsics.j(onLocationUpdated, "onLocationUpdated");
        Intrinsics.j(onBearingUpdated, "onBearingUpdated");
        Intrinsics.j(onAccuracyRadiusUpdated, "onAccuracyRadiusUpdated");
        this.positionAnimator.setUpdateListener(onLocationUpdated);
        this.bearingAnimator.setUpdateListener(onBearingUpdated);
        this.accuracyRadiusAnimator.setUpdateListener(onAccuracyRadiusUpdated);
    }

    public final void updateAccuracyRadiusAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.accuracyRadiusAnimator.updateOptions(block);
    }

    public final void updateBearingAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.bearingAnimator.updateOptions(block);
    }

    public final void updatePositionAnimator(@NotNull Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(block, "block");
        this.positionAnimator.updateOptions(block);
    }

    public final void updatePulsingRadius(double target, @NotNull LocationComponentSettings settings) {
        Intrinsics.j(settings, "settings");
        PuckPulsingAnimator puckPulsingAnimator = this.pulsingAnimator;
        puckPulsingAnimator.setEnabled$plugin_locationcomponent_publicRelease(settings.getPulsingEnabled());
        if (!settings.getPulsingEnabled()) {
            puckPulsingAnimator.cancelRunning();
        } else {
            puckPulsingAnimator.setMaxRadius(target);
            puckPulsingAnimator.animateInfinite();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting(otherwise = 2)
    public PuckAnimatorManager(@NotNull OnIndicatorPositionChangedListener indicatorPositionChangedListener, @NotNull OnIndicatorBearingChangedListener indicatorBearingChangedListener, @NotNull OnIndicatorAccuracyRadiusChangedListener indicatorAccuracyRadiusChangedListener, @NotNull PuckBearingAnimator bearingAnimator, @NotNull PuckPositionAnimator positionAnimator, @NotNull PuckPulsingAnimator pulsingAnimator, @NotNull PuckAccuracyRadiusAnimator radiusAnimator, float f7) {
        this(indicatorPositionChangedListener, indicatorBearingChangedListener, indicatorAccuracyRadiusChangedListener, f7);
        Intrinsics.j(indicatorPositionChangedListener, "indicatorPositionChangedListener");
        Intrinsics.j(indicatorBearingChangedListener, "indicatorBearingChangedListener");
        Intrinsics.j(indicatorAccuracyRadiusChangedListener, "indicatorAccuracyRadiusChangedListener");
        Intrinsics.j(bearingAnimator, "bearingAnimator");
        Intrinsics.j(positionAnimator, "positionAnimator");
        Intrinsics.j(pulsingAnimator, "pulsingAnimator");
        Intrinsics.j(radiusAnimator, "radiusAnimator");
        this.bearingAnimator = bearingAnimator;
        this.positionAnimator = positionAnimator;
        this.pulsingAnimator = pulsingAnimator;
        this.accuracyRadiusAnimator = radiusAnimator;
    }
}
