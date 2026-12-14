package com.mapbox.maps.plugin.locationcomponent.animators;

import android.animation.TypeEvaluator;
import com.mapbox.geojson.Point;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/animators/Evaluators;", "", "()V", "DOUBLE", "Landroid/animation/TypeEvaluator;", "", "getDOUBLE", "()Landroid/animation/TypeEvaluator;", "POINT", "Lcom/mapbox/geojson/Point;", "getPOINT", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Evaluators {

    @NotNull
    public static final Evaluators INSTANCE = new Evaluators();

    @NotNull
    private static final TypeEvaluator<Point> POINT = new TypeEvaluator() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.a
        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f7, Object obj, Object obj2) {
            return Evaluators.m1927POINT$lambda0(f7, (Point) obj, (Point) obj2);
        }
    };

    @NotNull
    private static final TypeEvaluator<Double> DOUBLE = new TypeEvaluator() { // from class: com.mapbox.maps.plugin.locationcomponent.animators.b
        @Override // android.animation.TypeEvaluator
        public final Object evaluate(float f7, Object obj, Object obj2) {
            return Evaluators.m1926DOUBLE$lambda1(f7, (Double) obj, (Double) obj2);
        }
    };

    private Evaluators() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: DOUBLE$lambda-1, reason: not valid java name */
    public static final Double m1926DOUBLE$lambda1(float f7, Double startValue, Double d7) {
        double dDoubleValue = startValue.doubleValue();
        double dDoubleValue2 = d7.doubleValue();
        Intrinsics.i(startValue, "startValue");
        return Double.valueOf(dDoubleValue + (((double) f7) * (dDoubleValue2 - startValue.doubleValue())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: POINT$lambda-0, reason: not valid java name */
    public static final Point m1927POINT$lambda0(float f7, Point point, Point point2) {
        double d7 = f7;
        double dLongitude = point.longitude() + ((point2.longitude() - point.longitude()) * d7);
        double dLatitude = point.latitude() + ((point2.latitude() - point.latitude()) * d7);
        return (point.hasAltitude() && point2.hasAltitude()) ? Point.fromLngLat(dLongitude, dLatitude, point.altitude() + (d7 * (point2.altitude() - point.altitude()))) : Point.fromLngLat(dLongitude, dLatitude);
    }

    @NotNull
    public final TypeEvaluator<Double> getDOUBLE() {
        return DOUBLE;
    }

    @NotNull
    public final TypeEvaluator<Point> getPOINT() {
        return POINT;
    }
}
