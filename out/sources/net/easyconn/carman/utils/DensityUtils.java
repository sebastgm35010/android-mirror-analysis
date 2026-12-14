package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes8.dex */
public class DensityUtils {
    public static float RATIO = 1.0f;

    public static int dimenToInt(Context context, int i7) {
        return context.getResources().getDimensionPixelSize(i7);
    }

    public static int dip2px(Context context, float f7) {
        return (int) ((f7 * getScreenDendity(context)) + 0.5f);
    }

    public static int dip2pxRatio(Context context, float f7) {
        return (int) ((f7 * getScreenDendity(context) * RATIO) + 0.5f);
    }

    public static int dipTopx(Context context, float f7) {
        return (int) ((context.getResources().getDisplayMetrics().density * f7) + ((f7 >= 0.0f ? 1 : -1) * 0.5f));
    }

    public static int dpToPx(Context context, int i7) {
        return Math.round(i7 * getPixelScaleFactor(context));
    }

    public static int getNavigationBarHeight(Context context) {
        if (!hasNavigationBar(context)) {
            return 0;
        }
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    public static float getPixelScaleFactor(Context context) {
        return context.getResources().getDisplayMetrics().xdpi / 160.0f;
    }

    public static float getScreenDendity(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    public static int getScreenHeight(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenHeightDp(Context context) {
        return (int) (context.getResources().getDisplayMetrics().heightPixels / getScreenDendity(context));
    }

    @SuppressLint({"NewApi"})
    public static int[] getScreenSize(Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return new int[]{point.x, point.y};
    }

    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int getScreenWidthDp(Context context) {
        return (int) (context.getResources().getDisplayMetrics().widthPixels / getScreenDendity(context));
    }

    public static int getStatusBarHeight(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e7) {
            e7.printStackTrace();
            return -1;
        }
    }

    public static WindowManager getWindowManager(Context context) {
        if (context == null) {
            return null;
        }
        return (WindowManager) context.getSystemService("window");
    }

    public static boolean hasNavigationBar(Context context) {
        Display defaultDisplay = getWindowManager(context).getDefaultDisplay();
        Point point = new Point();
        Point point2 = new Point();
        defaultDisplay.getSize(point);
        defaultDisplay.getRealSize(point2);
        return (point2.x == point.x && point2.y == point.y) ? false : true;
    }

    public static int px2dip(Context context, float f7) {
        return (int) ((f7 / getScreenDendity(context)) + 0.5f);
    }

    public static int px2dipRatio(Context context, float f7) {
        return (int) ((f7 / (getScreenDendity(context) * RATIO)) + 0.5f);
    }

    public static int pxToDp(Context context, int i7) {
        return Math.round(i7 / getPixelScaleFactor(context));
    }

    public static int pxTodip(Context context, float f7) {
        return (int) ((f7 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int pxTosp(Context context, float f7, float f8) {
        return (int) ((f7 / f8) + 0.5f);
    }

    public static float sp2px(Context context, float f7) {
        return TypedValue.applyDimension(2, f7, context.getResources().getDisplayMetrics());
    }

    public static int spTopx(float f7, float f8) {
        return (int) ((f7 * f8) + 0.5f);
    }

    public static int getScreenHeight(Context context, boolean z6) {
        if (context == null) {
            return 0;
        }
        int screenHeight = getScreenHeight(context);
        return z6 ? screenHeight : screenHeight - getNavigationBarHeight(context);
    }
}
