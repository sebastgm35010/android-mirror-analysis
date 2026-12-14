package net.easyconn.carman.utils;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.DimenRes;

/* JADX INFO: loaded from: classes8.dex */
public class DimenUtil {
    private static final String TAG = "DimenUtil";

    public static float dp2Pixel(Context context, float f7) {
        if (context != null) {
            return TypedValue.applyDimension(1, f7, context.getResources().getDisplayMetrics());
        }
        L.e(TAG, "dp2Pixel() context null");
        return 0.0f;
    }

    public static int dp2PixelSize(Context context, float f7) {
        float fDp2Pixel = dp2Pixel(context, f7);
        return (int) (fDp2Pixel >= 0.0f ? fDp2Pixel + 0.5f : fDp2Pixel - 0.5f);
    }

    public static int dp2PixelSizeOffset(Context context, float f7) {
        return (int) dp2Pixel(context, f7);
    }

    public static float getDimension(Context context, @DimenRes int i7) {
        if (context != null) {
            return context.getResources().getDimension(i7);
        }
        L.e(TAG, "getDimension() context null");
        return 0.0f;
    }

    public static int getDimensionPixelOffset(Context context, @DimenRes int i7) {
        if (context != null) {
            return context.getResources().getDimensionPixelOffset(i7);
        }
        L.e(TAG, "getDimensionPixelOffset() context null");
        return 0;
    }

    public static int getDimensionPixelSize(Context context, @DimenRes int i7) {
        if (context != null) {
            return context.getResources().getDimensionPixelSize(i7);
        }
        L.e(TAG, "getDimensionPixelSize() context null");
        return 0;
    }

    public static boolean isTouchPointInView(View view, int i7, int i8) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i9 = iArr[0];
        int i10 = iArr[1];
        return i8 >= i10 && i8 <= view.getMeasuredHeight() + i10 && i7 >= i9 && i7 <= view.getMeasuredWidth() + i9;
    }
}
