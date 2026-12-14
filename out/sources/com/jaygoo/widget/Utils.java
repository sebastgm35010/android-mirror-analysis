package com.jaygoo.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    private static final String TAG = "RangeSeekBar";

    public static int compareFloat(float f7, float f8) {
        int iRound = Math.round(f7 * 1000000.0f);
        int iRound2 = Math.round(f8 * 1000000.0f);
        if (iRound > iRound2) {
            return 1;
        }
        return iRound < iRound2 ? -1 : 0;
    }

    public static int dp2px(Context context, float f7) {
        if (context == null || compareFloat(0.0f, f7) == 0) {
            return 0;
        }
        return (int) ((f7 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void drawBitmap(Canvas canvas, Paint paint, Bitmap bitmap, Rect rect) {
        try {
            if (NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk())) {
                drawNinePath(canvas, bitmap, rect);
                return;
            }
        } catch (Exception unused) {
        }
        canvas.drawBitmap(bitmap, rect.left, rect.top, paint);
    }

    public static void drawNinePath(Canvas canvas, Bitmap bitmap, Rect rect) {
        NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk());
        new NinePatch(bitmap, bitmap.getNinePatchChunk(), null).draw(canvas, rect);
    }

    public static Bitmap drawableToBitmap(Context context, int i7, int i8, int i9) {
        if (context == null || i7 <= 0 || i8 <= 0 || i9 == 0) {
            return null;
        }
        return drawableToBitmap(i7, i8, context.getResources().getDrawable(i9, null));
    }

    public static int getColor(Context context, @ColorRes int i7) {
        if (context != null) {
            return ContextCompat.getColor(context.getApplicationContext(), i7);
        }
        return -1;
    }

    public static Rect measureText(String str, float f7) {
        Paint paint = new Paint();
        Rect rect = new Rect();
        paint.setTextSize(f7);
        paint.getTextBounds(str, 0, str.length(), rect);
        paint.reset();
        return rect;
    }

    public static float parseFloat(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return 0.0f;
        }
    }

    public static void print(String str) {
        Log.d(TAG, str);
    }

    public static boolean verifyBitmap(Bitmap bitmap) {
        return bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0;
    }

    public static Bitmap drawableToBitmap(int i7, int i8, Drawable drawable) {
        Bitmap bitmap;
        try {
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && bitmap.getHeight() > 0) {
                Matrix matrix = new Matrix();
                matrix.postScale((i7 * 1.0f) / bitmap.getWidth(), (i8 * 1.0f) / bitmap.getHeight());
                return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static void print(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(obj);
        }
        Log.d(TAG, sb.toString());
    }

    public static int compareFloat(float f7, float f8, int i7) {
        if (Math.abs(f7 - f8) < Math.pow(0.1d, i7)) {
            return 0;
        }
        return f7 < f8 ? -1 : 1;
    }
}
