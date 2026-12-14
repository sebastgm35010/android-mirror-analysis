package com.mapbox.navigation.ui.maps.camera.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.animation.animator.CameraAnimator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u001a\u001f\u0010\u0005\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006H\u0000¢\u0006\u0002\u0010\b\u001a\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0000\u001a\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0000\u001a(\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0000\u001a \u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0000\u001a\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u001a\u0014\u0010\u001e\u001a\u00020\n*\u00020\n2\u0006\u0010\u001f\u001a\u00020 H\u0002¨\u0006!"}, d2 = {"createAnimatorSet", "Landroid/animation/AnimatorSet;", "animators", "", "Landroid/animation/Animator;", "createAnimatorSetWith", "", "Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "([Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;)Landroid/animation/AnimatorSet;", "normalizeBearing", "", "currentBearing", "targetBearing", "normalizeProjection", "projectedDistance", "mapboxMap", "Lcom/mapbox/maps/MapboxMap;", "currentPoint", "Lcom/mapbox/geojson/Point;", "targetPoint", "targetZL", "screenDistanceFromMapCenterToTarget", "currentCenter", "targetCenter", "shortestRotation", TypedValues.TransitionType.S_FROM, TypedValues.TransitionType.S_TO, "constraintDurationTo", "maxDuration", "", "roundTo", "numFractionDigits", "", "libnavui-maps_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxNavigationCameraUtilsKt {
    @NotNull
    public static final AnimatorSet constraintDurationTo(@NotNull AnimatorSet animatorSet, long j7) {
        Object obj;
        Intrinsics.j(animatorSet, "<this>");
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        Intrinsics.i(childAnimations, "childAnimations");
        Iterator<T> it = childAnimations.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Animator animator = (Animator) next;
                long startDelay = animator.getStartDelay() + animator.getDuration();
                do {
                    Object next2 = it.next();
                    Animator animator2 = (Animator) next2;
                    long startDelay2 = animator2.getStartDelay() + animator2.getDuration();
                    if (startDelay < startDelay2) {
                        next = next2;
                        startDelay = startDelay2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Animator animator3 = (Animator) obj;
        if (animator3 != null) {
            long startDelay3 = animator3.getStartDelay() + animator3.getDuration();
            if (startDelay3 > j7) {
                double d7 = j7 / startDelay3;
                ArrayList<Animator> childAnimations2 = animatorSet.getChildAnimations();
                Intrinsics.i(childAnimations2, "childAnimations");
                for (Animator animator4 : childAnimations2) {
                    animator4.setStartDelay((long) (animator4.getStartDelay() * d7));
                    animator4.setDuration((long) (animator4.getDuration() * d7));
                }
            }
        }
        return animatorSet;
    }

    @NotNull
    public static final AnimatorSet createAnimatorSet(@NotNull List<? extends Animator> animators) {
        Intrinsics.j(animators, "animators");
        AnimatorSet animatorSet = new AnimatorSet();
        Object[] array = animators.toArray(new Animator[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        Animator[] animatorArr = (Animator[]) array;
        animatorSet.playTogether((Animator[]) Arrays.copyOf(animatorArr, animatorArr.length));
        return animatorSet;
    }

    @NotNull
    public static final AnimatorSet createAnimatorSetWith(@NotNull CameraAnimator<?>[] animators) {
        Intrinsics.j(animators, "animators");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator[]) Arrays.copyOf(animators, animators.length));
        return animatorSet;
    }

    public static final double normalizeBearing(double d7, double d8) {
        return roundTo(d7 + shortestRotation(d7, d8), 6);
    }

    public static final double normalizeProjection(double d7) {
        return (Math.log((d7 / 1000.0d) + 0.24d) + 2.1d) * 1000.0d;
    }

    public static final double projectedDistance(@NotNull MapboxMap mapboxMap, @NotNull Point currentPoint, @NotNull Point targetPoint, double d7) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(currentPoint, "currentPoint");
        Intrinsics.j(targetPoint, "targetPoint");
        return Math.hypot(mapboxMap.project(currentPoint, d7).getX() - mapboxMap.project(targetPoint, d7).getX(), mapboxMap.project(targetPoint, d7).getY() - mapboxMap.project(targetPoint, d7).getY());
    }

    private static final double roundTo(double d7, int i7) {
        double dPow = Math.pow(10.0d, i7);
        return ((double) c.b(d7 * dPow)) / dPow;
    }

    public static final double screenDistanceFromMapCenterToTarget(@NotNull MapboxMap mapboxMap, @NotNull Point currentCenter, @NotNull Point targetCenter) {
        Intrinsics.j(mapboxMap, "mapboxMap");
        Intrinsics.j(currentCenter, "currentCenter");
        Intrinsics.j(targetCenter, "targetCenter");
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(currentCenter);
        ScreenCoordinate screenCoordinatePixelForCoordinate2 = mapboxMap.pixelForCoordinate(targetCenter);
        return Math.hypot(screenCoordinatePixelForCoordinate.getX() - screenCoordinatePixelForCoordinate2.getX(), screenCoordinatePixelForCoordinate.getY() - screenCoordinatePixelForCoordinate2.getY());
    }

    private static final double shortestRotation(double d7, double d8) {
        return (((d8 - d7) + ((double) 540)) % ((double) 360)) - ((double) 180);
    }
}
