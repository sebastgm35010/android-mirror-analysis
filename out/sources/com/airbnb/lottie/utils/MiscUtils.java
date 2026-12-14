package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.FloatRange;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MiscUtils {
    private static final PointF pathFromDataCurrentPoint = new PointF();

    public static PointF addPoints(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static int clamp(int i7, int i8, int i9) {
        return Math.max(i8, Math.min(i9, i7));
    }

    public static boolean contains(float f7, float f8, float f9) {
        return f7 >= f8 && f7 <= f9;
    }

    private static int floorDiv(int i7, int i8) {
        int i9 = i7 / i8;
        return (((i7 ^ i8) >= 0) || i7 % i8 == 0) ? i9 : i9 - 1;
    }

    static int floorMod(float f7, float f8) {
        return floorMod((int) f7, (int) f8);
    }

    public static void getPathFromData(ShapeData shapeData, Path path) {
        path.reset();
        PointF initialPoint = shapeData.getInitialPoint();
        path.moveTo(initialPoint.x, initialPoint.y);
        pathFromDataCurrentPoint.set(initialPoint.x, initialPoint.y);
        for (int i7 = 0; i7 < shapeData.getCurves().size(); i7++) {
            CubicCurveData cubicCurveData = shapeData.getCurves().get(i7);
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF controlPoint2 = cubicCurveData.getControlPoint2();
            PointF vertex = cubicCurveData.getVertex();
            PointF pointF = pathFromDataCurrentPoint;
            if (controlPoint1.equals(pointF) && controlPoint2.equals(vertex)) {
                path.lineTo(vertex.x, vertex.y);
            } else {
                path.cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, vertex.x, vertex.y);
            }
            pointF.set(vertex.x, vertex.y);
        }
        if (shapeData.isClosed()) {
            path.close();
        }
    }

    public static double lerp(double d7, double d8, @FloatRange(from = 0.0d, to = 1.0d) double d9) {
        return d7 + (d9 * (d8 - d7));
    }

    public static void resolveKeyPath(KeyPath keyPath, int i7, List<KeyPath> list, KeyPath keyPath2, KeyPathElementContent keyPathElementContent) {
        if (keyPath.fullyResolvesTo(keyPathElementContent.getName(), i7)) {
            list.add(keyPath2.addKey(keyPathElementContent.getName()).resolve(keyPathElementContent));
        }
    }

    public static float clamp(float f7, float f8, float f9) {
        return Math.max(f8, Math.min(f9, f7));
    }

    private static int floorMod(int i7, int i8) {
        return i7 - (i8 * floorDiv(i7, i8));
    }

    public static float lerp(float f7, float f8, @FloatRange(from = 0.0d, to = 1.0d) float f9) {
        return f7 + (f9 * (f8 - f7));
    }

    public static double clamp(double d7, double d8, double d9) {
        return Math.max(d8, Math.min(d9, d7));
    }

    public static int lerp(int i7, int i8, @FloatRange(from = 0.0d, to = 1.0d) float f7) {
        return (int) (i7 + (f7 * (i8 - i7)));
    }
}
