package com.mapbox.android.gestures;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    public static PointF determineFocalPoint(@NonNull MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        float x6 = 0.0f;
        float y6 = 0.0f;
        for (int i7 = 0; i7 < pointerCount; i7++) {
            x6 += motionEvent.getX(i7);
            y6 += motionEvent.getY(i7);
        }
        float f7 = pointerCount;
        return new PointF(x6 / f7, y6 / f7);
    }

    public static float dpToPx(float f7) {
        return f7 * Resources.getSystem().getDisplayMetrics().density;
    }

    public static float getRawX(MotionEvent motionEvent, int i7) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        if (i7 < motionEvent.getPointerCount()) {
            return motionEvent.getX(i7) + rawX;
        }
        return 0.0f;
    }

    public static float getRawY(MotionEvent motionEvent, int i7) {
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        if (i7 < motionEvent.getPointerCount()) {
            return motionEvent.getY(i7) + rawY;
        }
        return 0.0f;
    }

    public static float pxToDp(float f7) {
        return f7 / Resources.getSystem().getDisplayMetrics().density;
    }

    public static float pxToMm(float f7, Context context) {
        return f7 / TypedValue.applyDimension(5, 1.0f, context.getResources().getDisplayMetrics());
    }
}
