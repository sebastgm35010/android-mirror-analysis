package com.mapbox.navigation.ui.maps.internal.location;

import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.ui.maps.internal.location.PuckAnimationEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0015B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/location/PuckAnimationEvaluator;", "Landroid/animation/TimeInterpolator;", "Landroid/animation/TypeEvaluator;", "Lcom/mapbox/geojson/Point;", "keyPoints", "", "([Lcom/mapbox/geojson/Point;)V", "interpolator", "[Lcom/mapbox/geojson/Point;", "evaluate", "fraction", "", "startValue", "endValue", "getInterpolation", "input", "installIn", "", "animator", "Landroid/animation/ValueAnimator;", "reset", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PuckAnimationEvaluator implements TimeInterpolator, TypeEvaluator<Point> {

    @NotNull
    private static final TypeEvaluator<Point> POINT = new TypeEvaluator() { // from class: b0.b
        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f7, Object obj, Object obj2) {
            return PuckAnimationEvaluator.m2128POINT$lambda0(f7, (Point) obj, (Point) obj2);
        }
    };

    @Nullable
    private TimeInterpolator interpolator;

    @NotNull
    private final Point[] keyPoints;

    public PuckAnimationEvaluator(@NotNull Point[] keyPoints) {
        Intrinsics.j(keyPoints, "keyPoints");
        this.keyPoints = keyPoints;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: POINT$lambda-0, reason: not valid java name */
    public static final Point m2128POINT$lambda0(float f7, Point point, Point point2) {
        double d7 = f7;
        return Point.fromLngLat(point.longitude() + ((point2.longitude() - point.longitude()) * d7), point.latitude() + (d7 * (point2.latitude() - point.latitude())));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        TimeInterpolator timeInterpolator = this.interpolator;
        return timeInterpolator == null ? input : timeInterpolator.getInterpolation(input);
    }

    public final void installIn(@NotNull ValueAnimator animator) {
        Intrinsics.j(animator, "animator");
        reset();
        animator.setInterpolator(this);
        animator.setEvaluator(this);
    }

    public final void reset() {
        this.interpolator = null;
    }

    @Override // android.animation.TypeEvaluator
    @NotNull
    public Point evaluate(float fraction, @NotNull Point startValue, @NotNull Point endValue) {
        Intrinsics.j(startValue, "startValue");
        Intrinsics.j(endValue, "endValue");
        if (this.interpolator == null) {
            this.interpolator = new ConstantVelocityInterpolator(startValue, this.keyPoints);
        }
        Point pointEvaluate = POINT.evaluate(fraction, startValue, endValue);
        Intrinsics.i(pointEvaluate, "POINT.evaluate(fraction, startValue, endValue)");
        return pointEvaluate;
    }
}
