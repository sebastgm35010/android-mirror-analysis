package com.mapbox.maps.plugin.locationcomponent.animators;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.animation.Interpolator;
import androidx.annotation.ColorInt;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.mapbox.maps.plugin.locationcomponent.LocationLayerRenderer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.d;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0002H\u0016R\u001a\u0010\u0006\u001a\u00020\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckPulsingAnimator;", "Lcom/mapbox/maps/plugin/locationcomponent/animators/PuckAnimator;", "", "pixelRatio", "", "(F)V", "maxRadius", "getMaxRadius", "()D", "setMaxRadius", "(D)V", "pulseFadeEnabled", "", "getPulseFadeEnabled", "()Z", "setPulseFadeEnabled", "(Z)V", "pulsingColor", "", "getPulsingColor", "()I", "setPulsingColor", "(I)V", "animateInfinite", "", "updateLayer", "fraction", EasyDriveProp.VALUE, "Companion", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PuckPulsingAnimator extends PuckAnimator<Double> {
    public static final double DEFAULT_RADIUS_DP = 10.0d;
    public static final long PULSING_DEFAULT_DURATION = 3000;
    private double maxRadius;
    private final float pixelRatio;
    private boolean pulseFadeEnabled;

    @ColorInt
    private int pulsingColor;
    private static final Interpolator PULSING_DEFAULT_INTERPOLATOR = PathInterpolatorCompat.create(0.0f, 0.0f, 0.25f, 1.0f);

    public PuckPulsingAnimator() {
        this(0.0f, 1, null);
    }

    public final void animateInfinite() {
        if (this.maxRadius <= 0.0d) {
            this.maxRadius = ((double) this.pixelRatio) * 10.0d;
        }
        if (!isRunning()) {
            PuckAnimator.animate$default(this, new Double[]{Double.valueOf(0.0d), Double.valueOf(this.maxRadius)}, null, 2, null);
        }
        addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.PuckPulsingAnimator.animateInfinite.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@Nullable Animator animation) {
                super.onAnimationRepeat(animation);
                PuckPulsingAnimator.this.setObjectValues(Double.valueOf(0.0d), Double.valueOf(PuckPulsingAnimator.this.getMaxRadius()));
            }
        });
    }

    public final double getMaxRadius() {
        return this.maxRadius;
    }

    public final boolean getPulseFadeEnabled() {
        return this.pulseFadeEnabled;
    }

    public final int getPulsingColor() {
        return this.pulsingColor;
    }

    public final void setMaxRadius(double d7) {
        this.maxRadius = d7;
    }

    public final void setPulseFadeEnabled(boolean z6) {
        this.pulseFadeEnabled = z6;
    }

    public final void setPulsingColor(int i7) {
        this.pulsingColor = i7;
    }

    @Override // com.mapbox.maps.plugin.locationcomponent.animators.PuckAnimator
    public /* bridge */ /* synthetic */ void updateLayer(float f7, Double d7) {
        updateLayer(f7, d7.doubleValue());
    }

    public /* synthetic */ PuckPulsingAnimator(float f7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 1.0f : f7);
    }

    public void updateLayer(float fraction, double value) {
        float fM = this.pulseFadeEnabled ? d.m(1.0f - ((float) (value / this.maxRadius)), 0.0f, 1.0f) : 1.0f;
        LocationLayerRenderer locationRenderer = getLocationRenderer();
        if (locationRenderer == null) {
            return;
        }
        locationRenderer.updatePulsingUi(this.pulsingColor, (float) value, Float.valueOf(fraction > 0.1f ? fM : 0.0f));
    }

    public PuckPulsingAnimator(float f7) {
        super(Evaluators.INSTANCE.getDOUBLE());
        this.pixelRatio = f7;
        this.maxRadius = ((double) f7) * 10.0d;
        this.pulsingColor = -16776961;
        this.pulseFadeEnabled = true;
        setDuration(3000L);
        setRepeatMode(1);
        setRepeatCount(-1);
        setInterpolator(PULSING_DEFAULT_INTERPOLATOR);
    }
}
